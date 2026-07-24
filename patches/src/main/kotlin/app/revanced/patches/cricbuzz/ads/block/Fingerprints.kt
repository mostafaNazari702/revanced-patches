package app.revanced.patches.cricbuzz.ads.block

import app.revanced.patcher.*
import app.revanced.patcher.patch.BytecodePatchContext
import com.android.tools.smali.dexlib2.AccessFlags

// --- Taboola ---
private const val TABOOLA = "Lcom/taboola/android/Taboola;"

internal val BytecodePatchContext.taboolaInitMethod by gettingFirstMethodDeclaratively {
    definingClass(TABOOLA)
    name("init")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.STATIC)
    returnType("V")
    parameterTypes("Lcom/taboola/android/TBLPublisherInfo;")
}

internal val BytecodePatchContext.taboolaInternalGlobalInitMethod by gettingFirstMethodDeclaratively {
    definingClass(TABOOLA)
    name("internalGlobalInit")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.STATIC)
    returnType("V")
    parameterTypes("Landroid/content/Context;")
}

internal val BytecodePatchContext.taboolaGetClassicPageMethod by gettingFirstMethodDeclaratively {
    definingClass(TABOOLA)
    name("getClassicPage")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.STATIC)
    returnType("Lcom/taboola/android/TBLClassicPage;")
    parameterTypes("Ljava/lang/String;", "Ljava/lang/String;")
}

internal val BytecodePatchContext.taboolaGetNativePageMethod by gettingFirstMethodDeclaratively {
    definingClass(TABOOLA)
    name("getNativePage")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.STATIC)
    returnType("Lcom/taboola/android/tblnative/TBLNativePage;")
    parameterTypes("Ljava/lang/String;", "Ljava/lang/String;")
}

internal val BytecodePatchContext.taboolaGetHomePageMethod by gettingFirstMethodDeclaratively {
    definingClass(TABOOLA)
    name("getHomePage")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.STATIC)
    returnType("Lcom/taboola/android/homepage/TBLHomePage;")
    parameterTypes("Lcom/taboola/android/homepage/TBLHomePageSettings;", "Lcom/taboola/android/listeners/TBLHomePageListener;")
}

internal val BytecodePatchContext.taboolaGetWebPageMethod by gettingFirstMethodDeclaratively {
    definingClass(TABOOLA)
    name("getWebPage")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.STATIC)
    returnType("Lcom/taboola/android/tblweb/TBLWebPage;")
    parameterTypes()
}

internal val BytecodePatchContext.taboolaGetTBLImplMethod by gettingFirstMethodDeclaratively {
    definingClass(TABOOLA)
    name("getTBLImpl")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.STATIC)
    returnType("Lcom/taboola/android/ITBLImpl;")
    parameterTypes()
}

// --- Facebook Audience Network ---
private const val AUDIENCE_NETWORK_ADS = "Lcom/facebook/ads/AudienceNetworkAds;"

internal val BytecodePatchContext.audienceNetworkInitializeMethod by gettingFirstMethodDeclaratively {
    definingClass(AUDIENCE_NETWORK_ADS)
    name("initialize")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.STATIC)
    returnType("V")
    parameterTypes("Landroid/content/Context;")
}

internal val BytecodePatchContext.audienceNetworkBuildInitSettingsMethod by gettingFirstMethodDeclaratively {
    definingClass(AUDIENCE_NETWORK_ADS)
    name("buildInitSettings")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.STATIC)
    returnType("Lcom/facebook/ads/AudienceNetworkAds${'$'}InitSettingsBuilder;")
    parameterTypes("Landroid/content/Context;")
}

internal val BytecodePatchContext.audienceNetworkGetAdFormatMethod by gettingFirstMethodDeclaratively {
    definingClass(AUDIENCE_NETWORK_ADS)
    name("getAdFormatForPlacement")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.STATIC)
    returnType("I")
    parameterTypes("Landroid/content/Context;", "Ljava/lang/String;")
}

// --- Google Mobile Ads ---
private const val MOBILE_ADS = "Lcom/google/android/gms/ads/MobileAds;"

internal val BytecodePatchContext.mobileAdsInitializeMethod by gettingFirstMethodDeclaratively {
    definingClass(MOBILE_ADS)
    name("initialize")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.STATIC)
    returnType("V")
    parameterTypes("Landroid/content/Context;")
}

internal val BytecodePatchContext.mobileAdsInitializeWithListenerMethod by gettingFirstMethodDeclaratively {
    definingClass(MOBILE_ADS)
    name("initialize")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.STATIC)
    returnType("V")
    parameterTypes("Landroid/content/Context;", "Lcom/google/android/gms/ads/initialization/OnInitializationCompleteListener;")
}

internal val BytecodePatchContext.mobileAdsDisableMediationInitMethod by gettingFirstMethodDeclaratively {
    definingClass(MOBILE_ADS)
    name("disableMediationAdapterInitialization")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.STATIC)
    returnType("V")
    parameterTypes("Landroid/content/Context;")
}

internal val BytecodePatchContext.mobileAdsGetInitializationStatusMethod by gettingFirstMethodDeclaratively {
    definingClass(MOBILE_ADS)
    name("getInitializationStatus")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.STATIC)
    returnType("Lcom/google/android/gms/ads/initialization/InitializationStatus;")
    parameterTypes()
}

internal val BytecodePatchContext.mobileAdsSetRequestConfigurationMethod by gettingFirstMethodDeclaratively {
    definingClass(MOBILE_ADS)
    name("setRequestConfiguration")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.STATIC)
    returnType("V")
    parameterTypes("Lcom/google/android/gms/ads/RequestConfiguration;")
}

// --- Amazon APS (DTB) ---
private const val DTB_AD_REQUEST = "Lcom/amazon/device/ads/DTBAdRequest;"

internal val BytecodePatchContext.dtbAdRequestLoadAdMethod by gettingFirstMethodDeclaratively {
    definingClass(DTB_AD_REQUEST)
    name("loadAd")
    accessFlags(AccessFlags.PUBLIC)
    returnType("V")
    parameterTypes("Lcom/amazon/device/ads/DTBAdCallback;")
}

internal val BytecodePatchContext.dtbAdRequestLoadSmartBannerMethod by gettingFirstMethodDeclaratively {
    definingClass(DTB_AD_REQUEST)
    name("loadSmartBanner")
    accessFlags(AccessFlags.PUBLIC)
    returnType("V")
    parameterTypes("Lcom/amazon/device/ads/DTBAdCallback;")
}

// --- Vungle ---
private const val VUNGLE_ADS = "Lcom/vungle/ads/VungleAds;"

internal val BytecodePatchContext.vungleInitMethod by gettingFirstMethodDeclaratively {
    definingClass(VUNGLE_ADS)
    name("init")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.STATIC, AccessFlags.FINAL)
    returnType("V")
    parameterTypes("Landroid/content/Context;", "Ljava/lang/String;", "Lcom/vungle/ads/InitializationListener;")
}

internal val BytecodePatchContext.vungleGetBiddingTokenMethod by gettingFirstMethodDeclaratively {
    definingClass(VUNGLE_ADS)
    name("getBiddingToken")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.STATIC, AccessFlags.FINAL)
    returnType("V")
    parameterTypes("Landroid/content/Context;", "Lcom/vungle/ads/BidTokenCallback;")
}

// --- CleverTap (public API + deeper network pipeline) ---
private const val CLEVERTAP_API = "Lcom/clevertap/android/sdk/CleverTapAPI;"

internal val BytecodePatchContext.cleverTapGetInstanceMethod by gettingFirstMethodDeclaratively {
    definingClass(CLEVERTAP_API)
    name("i")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.STATIC)
    returnType("Lcom/clevertap/android/sdk/CleverTapAPI;")
    parameterTypes("Landroid/content/Context;")
}

internal val BytecodePatchContext.cleverTapFlushMethod by gettingFirstMethodDeclaratively {
    definingClass(CLEVERTAP_API)
    name("b")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returnType("V")
    parameterTypes()
}

internal val BytecodePatchContext.cleverTapPushEventMethod by gettingFirstMethodDeclaratively {
    definingClass(CLEVERTAP_API)
    name("n")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returnType("V")
    parameterTypes("Ljava/lang/String;", "Ljava/util/HashMap;")
}

// --- CleverTap network pipeline (deep stubs to block *.clmbtech.com) ---
private const val CLEVERTAP_NETWORK_MANAGER = "Lcom/clevertap/android/sdk/network/NetworkManager;"
private const val CLEVERTAP_EVENT_QUEUE_MANAGER = "Lcom/clevertap/android/sdk/events/EventQueueManager;"
private const val CLEVERTAP_ANALYTICS_MANAGER = "Lcom/clevertap/android/sdk/AnalyticsManager;"
private const val CLEVERTAP_ARP_RESPONSE = "Lcom/clevertap/android/sdk/response/ARPResponse;"

internal val BytecodePatchContext.cleverTapNetworkQueueFlushMethod by gettingFirstMethodDeclaratively {
    definingClass(CLEVERTAP_NETWORK_MANAGER)
    name("b")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returnType("V")
    parameterTypes("Landroid/content/Context;", "Lcom/clevertap/android/sdk/events/EventGroup;", "Ljava/lang/String;", "Z")
}

internal val BytecodePatchContext.cleverTapNetworkSendBatchMethod by gettingFirstMethodDeclaratively {
    definingClass(CLEVERTAP_NETWORK_MANAGER)
    name("k")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returnType("Z")
    parameterTypes("Landroid/content/Context;", "Lcom/clevertap/android/sdk/events/EventGroup;", "Lorg/json/JSONArray;", "Ljava/lang/String;", "Z")
}

internal val BytecodePatchContext.cleverTapNetworkEnqueueMethod by gettingFirstMethodDeclaratively {
    definingClass(CLEVERTAP_NETWORK_MANAGER)
    name("f")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returnType("V")
    parameterTypes("Lcom/clevertap/android/sdk/events/EventGroup;", "Ljava/lang/Runnable;")
}

internal val BytecodePatchContext.cleverTapEventQueueProcessMethod by gettingFirstMethodDeclaratively {
    definingClass(CLEVERTAP_EVENT_QUEUE_MANAGER)
    name("c")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returnType("V")
    parameterTypes("Landroid/content/Context;", "Lcom/clevertap/android/sdk/events/EventGroup;")
}

internal val BytecodePatchContext.cleverTapEventQueueSendMethod by gettingFirstMethodDeclaratively {
    definingClass(CLEVERTAP_EVENT_QUEUE_MANAGER)
    name("d")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returnType("V")
    parameterTypes("Landroid/content/Context;", "Lcom/clevertap/android/sdk/events/EventGroup;", "Ljava/lang/String;", "Z")
}

internal val BytecodePatchContext.cleverTapEventQueueRunMethod by gettingFirstMethodDeclaratively {
    definingClass(CLEVERTAP_EVENT_QUEUE_MANAGER)
    name("g")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returnType("V")
    parameterTypes()
}

internal val BytecodePatchContext.cleverTapEventQueuePushMethod by gettingFirstMethodDeclaratively {
    definingClass(CLEVERTAP_EVENT_QUEUE_MANAGER)
    name("e")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returnType("V")
    parameterTypes("Landroid/content/Context;", "Lorg/json/JSONObject;", "I")
}

internal val BytecodePatchContext.cleverTapAnalyticsManagerPushUserPropertiesMethod by gettingFirstMethodDeclaratively {
    definingClass(CLEVERTAP_ANALYTICS_MANAGER)
    name("l")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returnType("V")
    parameterTypes("Ljava/util/Map;")
}

internal val BytecodePatchContext.cleverTapArpResponseFetchMethod by gettingFirstMethodDeclaratively {
    definingClass(CLEVERTAP_ARP_RESPONSE)
    name("a")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returnType("V")
    parameterTypes("Landroid/content/Context;", "Ljava/lang/String;", "Lorg/json/JSONObject;")
}

// --- Cricbuzz InMobi mediation entry ---
private const val INMOBI_AD_SUBSCRIBER = "Lcom/cricbuzz/android/lithium/features/ads/subscriber/InmobiAdSubscriber;"

internal val BytecodePatchContext.inmobiAdSubscriberEmitMethod by gettingFirstMethodDeclaratively {
    definingClass(INMOBI_AD_SUBSCRIBER)
    name("e")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returnType("V")
    parameterTypes("Lio/reactivex/ObservableEmitter;")
}
