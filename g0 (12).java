package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.moloco.sdk.acm.recorder.c;
import com.newleaf.app.android.victor.config.ModuleConfig;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class g0 {
    public static final Regex a;
    public static final Regex b;

    static {
        RegexOption regexOption = RegexOption.IGNORE_CASE;
        a = new Regex("<meta\\s+name=[\"']templateName[\"']\\s+content=[\"']([^\"']+)[\"']", regexOption);
        b = new Regex("<!DOCTYPE\\b[^>]*>|<!--[\\s\\S]*?-->|<!\\[CDATA\\[[\\s\\S]*?]]>|</?[a-z][a-z0-9-]*\\b[^>]*>", regexOption);
    }

    public static com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j a(String str) {
        String str2;
        str.getClass();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j jVar = null;
        MatchResult matchResultFind$default = Regex.find$default(a, str, 0, 2, null);
        if (matchResultFind$default != null && (str2 = (String) matchResultFind$default.c().get(1)) != null) {
            if (kotlin.text.d.y(str2, "video", true)) {
                jVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.TEMPLATE_VAST;
            } else if (str2.equalsIgnoreCase(CampaignEx.JSON_KEY_MRAID)) {
                jVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.TEMPLATE_MRAID;
            } else if (str2.equalsIgnoreCase(ModuleConfig.STATIC)) {
                jVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.TEMPLATE_STATIC;
            } else {
                com.moloco.sdk.acm.recorder.b.Companion.getClass();
                c cVarB = com.moloco.sdk.acm.recorder.a.b();
                com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.UnknownCreativeType.c());
                dVar.a("template_name", str2);
                cVarB.a(dVar);
                jVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.TEMPLATE_STATIC;
            }
        }
        if (jVar != null) {
            return jVar;
        }
        if (StringsKt.M(str, "<VAST", true)) {
            return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.VAST;
        }
        return StringsKt.M(str, "mraid.js", true) ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.MRAID : com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.STATIC;
    }
}
