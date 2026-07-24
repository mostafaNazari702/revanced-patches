package app.revanced.patches.cricbuzz.privacy

import app.revanced.patcher.*
import app.revanced.patcher.patch.BytecodePatchContext
import com.android.tools.smali.dexlib2.AccessFlags

private const val MOBILE_AD_INITIALIZER =
    "Lcom/cricbuzz/android/lithium/app/appStartup/MobileAdInitializer;"
private const val ANALYTICS_INITIALIZER =
    "Lcom/cricbuzz/android/lithium/app/appStartup/AnalyticsInitializer;"
private const val CRASHLYTICS_INITIALIZER =
    "Lcom/cricbuzz/android/lithium/app/appStartup/CrashlyticsInitializer;"
private const val COMMON_INITIALIZER_IMP =
    "Lcom/cricbuzz/android/lithium/app/appStartup/common/data/CommonInitializerImp;"
private const val CLEVERTAP_ADAPTER =
    "Lcom/cricbuzz/android/lithium/analytics/CleverTapTrackingAdapter;"

internal val BytecodePatchContext.commonInitializerImpInstallPushTemplatesMethod by gettingFirstMethodDeclaratively {
    definingClass(COMMON_INITIALIZER_IMP)
    name("c")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.STATIC)
    returnType("V")
    parameterTypes()
}

internal val BytecodePatchContext.mobileAdInitializerCreateMethod by gettingFirstMethodDeclaratively {
    definingClass(MOBILE_AD_INITIALIZER)
    name("create")
    returnType("Ljava/lang/Object;")
    parameterTypes("Landroid/content/Context;")
}

internal val BytecodePatchContext.analyticsInitializerCreateMethod by gettingFirstMethodDeclaratively {
    definingClass(ANALYTICS_INITIALIZER)
    name("create")
    returnType("Ljava/lang/Object;")
    parameterTypes("Landroid/content/Context;")
}

internal val BytecodePatchContext.crashlyticsInitializerCreateMethod by gettingFirstMethodDeclaratively {
    definingClass(CRASHLYTICS_INITIALIZER)
    name("create")
    returnType("Ljava/lang/Object;")
    parameterTypes("Landroid/content/Context;")
}

internal val BytecodePatchContext.initCleverTapPropertiesMethod by gettingFirstMethodDeclaratively {
    definingClass(COMMON_INITIALIZER_IMP)
    name("b")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returnType("V")
    parameterTypes()
}

internal val BytecodePatchContext.initSecurePrivacySdkMethod by gettingFirstMethodDeclaratively {
    definingClass(COMMON_INITIALIZER_IMP)
    name("d")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returnType("V")
    parameterTypes()
}

internal val BytecodePatchContext.initUserPropertiesMethod by gettingFirstMethodDeclaratively {
    definingClass(COMMON_INITIALIZER_IMP)
    name("e")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returnType("V")
    parameterTypes()
}

internal val BytecodePatchContext.trackEventMethod by gettingFirstMethodDeclaratively {
    definingClass(CLEVERTAP_ADAPTER)
    name("l")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returnType("V")
    parameterTypes("Ljava/lang/String;", "Ljava/util/Map;")
}

internal val BytecodePatchContext.setUserPropertiesMethod by gettingFirstMethodDeclaratively {
    definingClass(CLEVERTAP_ADAPTER)
    name("h")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returnType("V")
    parameterTypes("Ljava/util/HashMap;")
}

internal val BytecodePatchContext.setLoginPropertiesMethod by gettingFirstMethodDeclaratively {
    definingClass(CLEVERTAP_ADAPTER)
    name("j")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returnType("V")
    parameterTypes("Ljava/util/HashMap;")
}

internal val BytecodePatchContext.setUserPropertyMethod by gettingFirstMethodDeclaratively {
    definingClass(CLEVERTAP_ADAPTER)
    name("k")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returnType("V")
    parameterTypes("Ljava/util/HashMap;")
}
internal val BytecodePatchContext.cleverTapEnableAnalyticsMethod by gettingFirstMethodDeclaratively {
    definingClass(CLEVERTAP_ADAPTER)
    name("c")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returnType("V")
    parameterTypes("Z")
}

internal val BytecodePatchContext.cleverTapSetTokenMethod by gettingFirstMethodDeclaratively {
    definingClass(CLEVERTAP_ADAPTER)
    name("d")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returnType("V")
    parameterTypes("Ljava/lang/String;")
}

internal val BytecodePatchContext.cleverTapRemovePropertiesMethod by gettingFirstMethodDeclaratively {
    definingClass(CLEVERTAP_ADAPTER)
    name("e")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returnType("V")
    parameterTypes("Ljava/util/ArrayList;")
}

internal val BytecodePatchContext.cleverTapRemovePropertyMethod by gettingFirstMethodDeclaratively {
    definingClass(CLEVERTAP_ADAPTER)
    name("f")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returnType("V")
    parameterTypes("Ljava/lang/String;")
}

internal val BytecodePatchContext.cleverTapResumeMethod by gettingFirstMethodDeclaratively {
    definingClass(CLEVERTAP_ADAPTER)
    name("g")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returnType("V")
    parameterTypes()
}

internal val BytecodePatchContext.cleverTapAddPropertiesMethod by gettingFirstMethodDeclaratively {
    definingClass(CLEVERTAP_ADAPTER)
    name("i")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returnType("V")
    parameterTypes("Ljava/util/ArrayList;")
}
