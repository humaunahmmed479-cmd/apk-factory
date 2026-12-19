-keepattributes Signature
-keepattributes *Annotation*
-keepclassmembers class * {
    @android.webkit.JavascriptInterface <methods>;
}
-keep class com.bnx.plan.AutomationBridge { *; }
-keep class com.bnx.plan.FloatingAiOverlayService { *; }
-dontwarn okhttp3.**
-dontwarn javax.annotation.**
