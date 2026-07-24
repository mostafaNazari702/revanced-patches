package app.revanced.patches.cricbuzz.ads.block

import app.revanced.patcher.patch.bytecodePatch
import app.revanced.util.returnEarly

@Suppress("unused")
val blockAdNetworkCallsPatch = bytecodePatch(
    name = "Block ad network calls",
    description = "Disables third-party ad SDK init, ad requests, and event reporting across the bundled SDKs (Taboola, Facebook Audience Network, Google Mobile Ads, Amazon APS, Vungle, CleverTap).",
) {
    compatibleWith("com.cricbuzz.android"("16.05.01"))

    apply {
        // Taboola: every public entry point that produces a network call.
        taboolaInitMethod.returnEarly()
        taboolaInternalGlobalInitMethod.returnEarly()
        taboolaGetClassicPageMethod.returnEarly()
        taboolaGetNativePageMethod.returnEarly()
        taboolaGetHomePageMethod.returnEarly()
        taboolaGetWebPageMethod.returnEarly()
        taboolaGetTBLImplMethod.returnEarly()

        // Facebook Audience Network.
        audienceNetworkInitializeMethod.returnEarly()
        audienceNetworkBuildInitSettingsMethod.returnEarly()
        audienceNetworkGetAdFormatMethod.returnEarly()

        // Google Mobile Ads: stop init, mediation, and status reads.
        mobileAdsInitializeMethod.returnEarly()
        mobileAdsInitializeWithListenerMethod.returnEarly()
        mobileAdsDisableMediationInitMethod.returnEarly()
        mobileAdsGetInitializationStatusMethod.returnEarly()
        mobileAdsSetRequestConfigurationMethod.returnEarly()

        // Amazon APS / DTB: stop ad loads.
        dtbAdRequestLoadAdMethod.returnEarly()
        dtbAdRequestLoadSmartBannerMethod.returnEarly()

        // Vungle: stop init and bidding token.
        vungleInitMethod.returnEarly()
        vungleGetBiddingTokenMethod.returnEarly()

        // CleverTap: stop getInstance, flush, and push events.
        cleverTapGetInstanceMethod.returnEarly()
        cleverTapFlushMethod.returnEarly()
        cleverTapPushEventMethod.returnEarly()

        // CleverTap deeper network pipeline: short-circuit the queue flush,
        // single-send paths, user property push, and App Inbox poll so
        // *.clmbtech.com never receives a request.
        cleverTapNetworkQueueFlushMethod.returnEarly()
        cleverTapNetworkSendBatchMethod.returnEarly()
        cleverTapNetworkEnqueueMethod.returnEarly()
        cleverTapEventQueueProcessMethod.returnEarly()
        cleverTapEventQueueSendMethod.returnEarly()
        cleverTapEventQueueRunMethod.returnEarly()
        cleverTapEventQueuePushMethod.returnEarly()
        cleverTapAnalyticsManagerPushUserPropertiesMethod.returnEarly()
        cleverTapArpResponseFetchMethod.returnEarly()

        // Cricbuzz InMobi mediation subscriber.
        inmobiAdSubscriberEmitMethod.returnEarly()
    }
}
