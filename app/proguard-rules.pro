# ProGuard / R8 Rules for Cubu Application
# AGP 9.0+ applies default optimization rules automatically.

# ------------------------------------------------------------------------------------
# 1. Gson Serialization & TypeTokens
# Retain only fields explicitly annotated with @SerializedName
# ------------------------------------------------------------------------------------
-keepclassmembers class * {
    @com.google.gson.annotations.SerializedName <fields>;
}

# Preserve generic type signatures for TypeToken generic parameter resolution (e.g., List<VideoCard>)
-keepattributes Signature, *Annotation*, EnclosingMethod, InnerClasses

# Preserve Enum values() and valueOf() methods for string-based serialization
-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

# ------------------------------------------------------------------------------------
# 2. Line numbers and debugging attributes for stacktraces in release builds
# ------------------------------------------------------------------------------------
-keepattributes SourceFile, LineNumberTable
-renamesourcefileattribute SourceFile

# ------------------------------------------------------------------------------------
# 3. PrettyTime (ResourceBundle dynamic localization classes)
# ------------------------------------------------------------------------------------
-keep class org.ocpsoft.prettytime.i18n.** { *; }
-keep class org.ocpsoft.prettytime.** { *; }

