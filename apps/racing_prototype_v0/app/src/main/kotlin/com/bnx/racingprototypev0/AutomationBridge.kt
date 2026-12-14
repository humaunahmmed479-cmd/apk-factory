package com.bnx.racingprototypev0

import android.content.ClipData
import android.content.ClipboardManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import android.webkit.JavascriptInterface
import org.json.JSONObject

class AutomationBridge(private val context: Context) {

    fun isAccessibilityEnabled(): Boolean {
        val enabledServices = Settings.Secure.getString(
            context.contentResolver,
            Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
        ) ?: return false
        val expected = ComponentName(context, BnxAccessibilityService::class.java).flattenToString()
        return enabledServices.split(':').any { it.equals(expected, ignoreCase = true) }
    }

    fun canDrawOverlay(): Boolean = Settings.canDrawOverlays(context)

    fun launchAccessibilitySettings() {
        val intent = Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    }

    fun launchOverlaySettings() {
        val intent = Intent(
            Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
            Uri.parse("package:${context.packageName}")
        ).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    }

    @JavascriptInterface
    fun getPermissionStatus(): String {
        return JSONObject().apply {
            put("accessibility", isAccessibilityEnabled())
            put("overlay", canDrawOverlay())
            put("intentLauncher", true)
        }.toString()
    }

    @JavascriptInterface
    fun openAccessibilitySettings() {
        launchAccessibilitySettings()
    }

    @JavascriptInterface
    fun requestOverlaySettings() {
        launchOverlaySettings()
    }

    @JavascriptInterface
    fun executeAppAction(payloadJson: String): String {
        return try {
            val obj = JSONObject(payloadJson)
            val targetApp = obj.optString("targetApp", "Browser")
            val command = obj.optString("command", "")
            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            clipboard.setPrimaryClip(ClipData.newPlainText("BNX Automation", command))

            val launched = when (targetApp) {
                "YouTube" -> {
                    val uri = Uri.parse("https://www.youtube.com/results?search_query=${Uri.encode(command)}")
                    val ytIntent = Intent(Intent.ACTION_VIEW, uri).apply {
                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    }
                    context.startActivity(ytIntent)
                    true
                }
                "Termux" -> {
                    val pkgIntent = context.packageManager.getLaunchIntentForPackage("com.termux")?.apply {
                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    }
                    if (pkgIntent != null) {
                        context.startActivity(pkgIntent)
                        if (isAccessibilityEnabled()) {
                            Handler(Looper.getMainLooper()).postDelayed({
                                BnxAccessibilityService.instance?.fillEditableNode(command)
                            }, 900L)
                        }
                        true
                    } else false
                }
                "Code Editor" -> {
                    val editorPkg = listOf("com.foxdebug.acode", "io.spck").firstOrNull {
                        context.packageManager.getLaunchIntentForPackage(it) != null
                    }
                    val launch = editorPkg?.let { context.packageManager.getLaunchIntentForPackage(it) }?.apply {
                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    }
                    if (launch != null) {
                        context.startActivity(launch)
                        true
                    } else false
                }
                else -> {
                    val queryUri = if (command.startsWith("http")) Uri.parse(command)
                    else Uri.parse("https://www.google.com/search?q=${Uri.encode(command)}")
                    context.startActivity(Intent(Intent.ACTION_VIEW, queryUri).apply {
                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    })
                    true
                }
            }

            JSONObject().apply {
                put("ok", launched)
                put("message", if (launched) "$targetApp launched with automation payload." else "$targetApp not installed; payload copied to clipboard.")
            }.toString()
        } catch (e: Exception) {
            JSONObject().apply {
                put("ok", false)
                put("message", e.message ?: "Automation error")
            }.toString()
        }
    }
}
