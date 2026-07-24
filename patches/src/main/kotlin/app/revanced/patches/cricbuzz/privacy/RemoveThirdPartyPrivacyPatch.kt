package app.revanced.patches.cricbuzz.privacy

import app.revanced.patcher.patch.bytecodePatch
import app.revanced.patcher.patch.resourcePatch
import app.revanced.util.returnEarly
import org.w3c.dom.Element

private val privacyManifestPatch = resourcePatch(
    name = "Remove third-party privacy components",
    description = "Removes unrelated advertising, attribution, and analytics components from the manifest.",
) {
    compatibleWith("com.cricbuzz.android"("16.05.01"))

    apply {
        document("AndroidManifest.xml").use { document ->
            val componentNames = setOf(
                "com.adster.sdk.mediation.adster.AdSterInterstitialAd${'$'}AdSterInterstitialActivity",
                "com.amazon.aps.ads.activity.ApsInterstitialActivity",
                "com.amazon.device.ads.DTBInterstitialActivity",
                "com.facebook.ads.AudienceNetworkActivity",
                "com.facebook.ads.AudienceNetworkContentProvider",
                "com.facebook.internal.FacebookInitProvider",
                "com.inmobi.ads.rendering.InMobiAdActivity",
                "com.taboola.android.TBLContextProvider",
                "com.vungle.ads.internal.p073ui.VungleActivity",
                "com.vungle.ads.VungleProvider",
                "com.clevertap.android.sdk.CleverTapFileProvider",
                "com.clevertap.android.sdk.InAppNotificationActivity",
                "com.clevertap.android.sdk.inbox.CTInboxActivity",
                "com.clevertap.android.sdk.pushnotification.CTPushNotificationReceiver",
                "com.clevertap.android.sdk.pushnotification.fcm.CTFirebaseMessagingReceiver",
                "com.clevertap.android.pushtemplates.PTPushNotificationReceiver",
                "com.clevertap.android.pushtemplates.PushTemplateReceiver",
                "com.google.android.gms.ads.MobileAdsInitProvider",
                "com.google.android.gms.ads.NotificationHandlerActivity",
                "com.google.android.gms.ads.OutOfContextTestingActivity",
                "com.google.android.gms.ads.AdService",
                "com.til.colombia.dmp.android.PsA",
                "com.cricbuzz.android.lithium.app.receiver.InstallTrackingReceiver",
            )
            val metadataNames = setOf(
                "com.google.android.gms.ads.APPLICATION_ID",
                "com.google.android.gms.ads.AD_MANAGER_APP",
                "com.google.android.gms.ads.ADAPTER_SCOPE",
                "com.google.android.gms.ads.ADAPTERS",
                "com.google.android.gms.ads.customevent.ADAPTER_NAME",
                "com.google.android.gms.ads.flag.NATIVE_AD_DEBUGGER_ENABLED",
                "com.google.android.gms.ads.flag.OPTIMIZE_INITIALIZATION",
                "com.google.android.gms.ads.flag.OPTIMIZE_AD_LOADING",
                "CLEVERTAP_ACCOUNT_ID",
                "CLEVERTAP_TOKEN",
                "CLEVERTAP_REGION",
                "CLEVERTAP_USE_GOOGLE_AD_ID",
                "CLEVERTAP_BACKGROUND_SYNC",
                "CLEVERTAP_INAPP_EXCLUDE",
                "CLEVERTAP_NOTIFICATION_ICON",
                "firebase_performance_collection_enabled",
                "com.google.android.gms.measurement.module.Analytics",
            )
            val firebaseComponentPrefixes = setOf(
                "com.google.firebase.components:com.google.firebase.perf.",
                "com.google.firebase.components:com.google.firebase.crashlytics.",
                "com.google.firebase.components:com.google.firebase.analytics.",
                "com.google.firebase.components:com.google.firebase.sessions.",
                "com.google.firebase.components:com.google.firebase.remoteconfig.",
                "com.google.firebase.components:com.google.firebase.abt.",
            )
            val removedPermissions = setOf(
                "com.google.android.gms.permission.AD_ID",
                "android.permission.ACCESS_ADSERVICES_ATTRIBUTION",
                "android.permission.ACCESS_ADSERVICES_AD_ID",
                "android.permission.ACCESS_ADSERVICES_TOPICS",
                "android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE",
                "android.permission.AD_SERVICES_CONFIG",
                "com.google.android.finsky.permission.BIND_GET_INSTALL_REFERRER_SERVICE",
            )
            val removedQueryPackages = setOf(
                "com.facebook.katana",
                "com.taboola.taboolasdkmonitor",
            )

            val nodes = document.getElementsByTagName("*")
            val removed = mutableListOf<org.w3c.dom.Node>()
            for (index in 0 until nodes.length) {
                val element = nodes.item(index) as? Element ?: continue
                val name = element.getAttribute("android:name")
                val tag = element.tagName
                val removeComponent = tag in setOf("activity", "service", "receiver", "provider") &&
                    name in componentNames
                val removeMetadata = tag == "meta-data" &&
                    (name in metadataNames || firebaseComponentPrefixes.any(name::startsWith) || name.startsWith("CLEVERTAP_"))
                val removePermission = tag == "uses-permission" && name in removedPermissions
                val removeQueryPackage = tag == "package" && name in removedQueryPackages
                if (removeComponent || removeMetadata || removePermission || removeQueryPackage) {
                    removed += element
                }
            }
            removed.asReversed().forEach { node ->
                node.parentNode?.removeChild(node)
            }

            // Remove split-related attributes so the universal APK installs standalone.
            val manifestElement = document.getDocumentElement()
            val androidNs = "http://schemas.android.com/apk/res/android"
            manifestElement.removeAttributeNS(androidNs, "isSplitRequired")
            manifestElement.removeAttributeNS(androidNs, "requiredSplitTypes")
            manifestElement.removeAttributeNS(androidNs, "splitTypes")
        }
    }
}
 
@Suppress("unused")
val removeThirdPartyPrivacyPatch = bytecodePatch(
    name = "Remove third-party privacy tracking",
    description = "Disables unrelated ad, attribution, analytics, and consent SDK initialization while preserving Cricbuzz authentication and playback.",
) {
    compatibleWith("com.cricbuzz.android"("16.05.01"))
    dependsOn(privacyManifestPatch)

    apply {
        mobileAdInitializerCreateMethod.returnEarly()
        analyticsInitializerCreateMethod.returnEarly()
        crashlyticsInitializerCreateMethod.returnEarly()
        commonInitializerImpInstallPushTemplatesMethod.returnEarly()
        initCleverTapPropertiesMethod.returnEarly()
        initSecurePrivacySdkMethod.returnEarly()
        initUserPropertiesMethod.returnEarly()
        trackEventMethod.returnEarly()
        setUserPropertiesMethod.returnEarly()
        setLoginPropertiesMethod.returnEarly()
        setUserPropertyMethod.returnEarly()
        cleverTapEnableAnalyticsMethod.returnEarly()
        cleverTapSetTokenMethod.returnEarly()
        cleverTapRemovePropertiesMethod.returnEarly()
        cleverTapRemovePropertyMethod.returnEarly()
        cleverTapAddPropertiesMethod.returnEarly()
    }
}
