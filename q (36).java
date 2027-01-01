package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.o0;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class q implements k0 {
    public final AdLoad.Listener a;
    public final o0 b;
    public final com.moloco.sdk.acm.i c;
    public final AdFormatType d;
    public final com.moloco.sdk.acm.recorder.b e;
    public final Function0 f;

    public q(AdLoad.Listener listener, o0 o0Var, com.moloco.sdk.acm.i iVar, AdFormatType adFormatType, com.moloco.sdk.acm.recorder.b bVar, Function0 function0) {
        o0Var.getClass();
        iVar.getClass();
        adFormatType.getClass();
        bVar.getClass();
        this.a = listener;
        this.b = o0Var;
        this.c = iVar;
        this.d = adFormatType;
        this.e = bVar;
        this.f = function0;
    }

    public final void a(com.moloco.sdk.internal.e0 e0Var, com.moloco.sdk.internal.ortb.model.i iVar) {
        String str;
        e0Var.getClass();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdLoadListenerTrackerImpl", "onAdLoadFailed: " + e0Var, null, false, 12, null);
        if (iVar != null && (str = iVar.b) != null) {
            this.b.a(str, System.currentTimeMillis(), e0Var);
        }
        Map map = e0Var.c;
        MolocoAdError molocoAdError = e0Var.a;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c cVar = e0Var.b;
        String str2 = (String) map.get("missing_fields");
        String strC = com.moloco.sdk.internal.client_metrics_data.d.Result.c();
        com.moloco.sdk.acm.i iVar2 = this.c;
        iVar2.a(strC, "failure");
        com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.Reason;
        iVar2.a(dVar.c(), cVar.a());
        com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.AdType;
        String strC2 = dVar2.c();
        AdFormatType adFormatType = this.d;
        String strName = adFormatType.name();
        Locale locale = Locale.ROOT;
        String lowerCase = strName.toLowerCase(locale);
        lowerCase.getClass();
        iVar2.a(strC2, lowerCase);
        com.moloco.sdk.acm.recorder.c cVar2 = (com.moloco.sdk.acm.recorder.c) this.e;
        cVar2.b(iVar2);
        com.moloco.sdk.acm.d dVar3 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.LoadAdFailed.c());
        dVar3.a("network", molocoAdError.getNetworkName());
        dVar3.a(dVar.c(), cVar.a());
        String strC3 = dVar2.c();
        String lowerCase2 = adFormatType.name().toLowerCase(locale);
        lowerCase2.getClass();
        dVar3.a(strC3, lowerCase2);
        h1.g(dVar3, this.f);
        if (str2 != null && !StringsKt.V(str2)) {
            dVar3.a(com.moloco.sdk.internal.client_metrics_data.d.MissingFields.c(), str2);
        }
        cVar2.a(dVar3);
        AdLoad.Listener listener = this.a;
        if (listener != null) {
            listener.onAdLoadFailed(molocoAdError);
        }
    }

    public final void b(MolocoAd molocoAd, long j, com.moloco.sdk.internal.ortb.model.i iVar) {
        String str;
        molocoAd.getClass();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdLoadListenerTrackerImpl", "onAdLoadStarted: " + molocoAd + ", " + j, null, false, 12, null);
        if (iVar == null || (str = iVar.a) == null) {
            return;
        }
        this.b.a(str, j, null);
    }

    public final void c(MolocoAd molocoAd, com.moloco.sdk.internal.ortb.model.i iVar) {
        String str;
        molocoAd.getClass();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdLoadListenerTrackerImpl", "onAdLoadSuccess: " + molocoAd, null, false, 12, null);
        if (iVar != null && (str = iVar.c) != null) {
            this.b.a(str, System.currentTimeMillis(), null);
        }
        String strC = com.moloco.sdk.internal.client_metrics_data.d.Result.c();
        com.moloco.sdk.acm.i iVar2 = this.c;
        iVar2.a(strC, "success");
        com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.AdType;
        String strC2 = dVar.c();
        AdFormatType adFormatType = this.d;
        String strName = adFormatType.name();
        Locale locale = Locale.ROOT;
        String lowerCase = strName.toLowerCase(locale);
        lowerCase.getClass();
        iVar2.a(strC2, lowerCase);
        Function0 function0 = this.f;
        String strJ = h1.j(function0);
        if (strJ != null) {
            iVar2.a(com.moloco.sdk.internal.client_metrics_data.d.CreativeType.c(), strJ);
        }
        com.moloco.sdk.acm.recorder.c cVar = (com.moloco.sdk.acm.recorder.c) this.e;
        cVar.b(iVar2);
        com.moloco.sdk.acm.d dVar2 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.LoadAdSuccess.c());
        String strC3 = dVar.c();
        String lowerCase2 = adFormatType.name().toLowerCase(locale);
        lowerCase2.getClass();
        dVar2.a(strC3, lowerCase2);
        h1.g(dVar2, function0);
        cVar.a(dVar2);
        AdLoad.Listener listener = this.a;
        if (listener != null) {
            listener.onAdLoadSuccess(molocoAd);
        }
    }
}
