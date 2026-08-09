package app.revanced.patches.instagram.misc.disableAnalytics

import app.revanced.patcher.gettingFirstMethodDeclaratively
import app.revanced.patcher.gettingFirstMethodDeclarativelyOrNull
import app.revanced.patcher.patch.BytecodePatchContext
import app.revanced.patcher.strings

internal const val FACEBOOK_ANALYTICS_URL = "https://graph.facebook.com/logging_client_events"

internal val BytecodePatchContext.instagramAnalyticsUrlBuilderMethod by gettingFirstMethodDeclaratively {
    strings("/logging_client_events")
}

internal val BytecodePatchContext.facebookAnalyticsUrlInitMethodOrNull by gettingFirstMethodDeclarativelyOrNull(
    "analytics_endpoint",
    FACEBOOK_ANALYTICS_URL,
)
