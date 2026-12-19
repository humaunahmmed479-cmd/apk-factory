-keepattributes Signature
-keepattributes *Annotation*
-keepclassmembers class * {
    @android.webkit.JavascriptInterface <methods>;
}
-keep class com.bnx.completehighperforma.AutomationBridge { *; }
-keep class com.bnx.completehighperforma.FloatingAiOverlayService { *; }
-dontwarn okhttp3.**
-dontwarn javax.annotation.**
