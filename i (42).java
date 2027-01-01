package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import com.moloco.sdk.acm.recorder.c;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.g;
import defpackage.abc;
import defpackage.cv9;
import defpackage.ki1;
import defpackage.uq1;
import defpackage.ws1;
import java.util.Locale;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h {
    public final String a;
    public final ws1 b;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a c;
    public final C d;
    public final com.moloco.sdk.acm.recorder.b e;
    public final String f;
    public final kotlinx.coroutines.flow.f0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlinx.coroutines.flow.f0 f1725h;

    public i(String str, uq1 uq1Var, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.a aVar, C c, int i2) {
        c = (i2 & 8) != 0 ? C.IGNORE : c;
        com.moloco.sdk.acm.recorder.b.Companion.getClass();
        c cVarB = com.moloco.sdk.acm.recorder.a.b();
        str.getClass();
        uq1Var.getClass();
        c.getClass();
        this.a = str;
        this.b = uq1Var;
        this.c = aVar;
        this.d = c;
        this.e = cVarB;
        this.f = "StaticAdLoad";
        kotlinx.coroutines.flow.f0 f0VarD = abc.d(Boolean.FALSE);
        this.g = f0VarD;
        this.f1725h = f0VarD;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h
    public final void a(long j, g gVar) {
        C c = C.IGNORE;
        C c2 = this.d;
        if (c2 != c) {
            Regex regex = g0.a;
            String str = this.a;
            str.getClass();
            if (!g0.b.containsMatchIn(str)) {
                boolean z = c2 == C.ENFORCE;
                MolocoLogger.error$default(MolocoLogger.INSTANCE, this.f, "Static banner ADM is not HTML (policy=" + c2 + ')', null, false, 12, null);
                com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.BannerNonHtmlAdm.c());
                String strC = com.moloco.sdk.internal.client_metrics_data.d.CreativeType.c();
                String lowerCase = "STATIC".toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                dVar.a(strC, lowerCase);
                dVar.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), z ? "enforced" : "measured");
                ((c) this.e).a(dVar);
                if (z) {
                    if (gVar != null) {
                        gVar.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.g.STATIC_AD_NON_HTML_ADM_ERROR);
                        return;
                    }
                    return;
                }
            }
        }
        ki1.C(this.b, null, null, new F$a(this, j, gVar, null), 3);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h
    public final cv9 isLoaded() {
        return this.f1725h;
    }
}
