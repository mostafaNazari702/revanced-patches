package app.revanced.patches.brave.layout.flicker

import app.revanced.patcher.*
import app.revanced.patcher.patch.BytecodePatchContext
import com.android.tools.smali.dexlib2.Opcode

internal val BytecodePatchContext.bindPromoCardMatch by composingFirstMethod {
    definingClass("Lorg/chromium/chrome/browser/ui/settings_promo_card/SettingsPromoCardPreference;")
    returnType("V")
    parameterTypes("L")
    instructions(
        allOf(
            Opcode.INVOKE_VIRTUAL(),
            method {
                definingClass == "Landroidx/preference/Preference;" &&
                    returnType == "V" &&
                    parameterTypes.size == 1 && parameterTypes[0] == "Z"
            },
        ),
    )
}

internal val BytecodePatchContext.promoCardConstructorMethod by gettingFirstMethodDeclaratively {
    definingClass("Lorg/chromium/chrome/browser/ui/settings_promo_card/SettingsPromoCardPreference;")
    name("<init>")
}
