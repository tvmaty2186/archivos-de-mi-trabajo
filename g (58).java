package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer;

import com.moloco.sdk.internal.MolocoLogger;
import defpackage.ir3;
import defpackage.yt9;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g implements ir3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ h b;

    public /* synthetic */ g(h hVar, int i2) {
        this.a = i2;
        this.b = hVar;
    }

    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        int i2 = this.a;
        h hVar = this.b;
        switch (i2) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebViewClientImpl", "Webview page pending error resolution: " + zBooleanValue, null, false, 12, null);
                if (!zBooleanValue) {
                    int i3 = h.s;
                    hVar.c();
                }
                break;
            default:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebViewClientImpl", "Content loaded event received, isSuccess: " + zBooleanValue2, null, false, 12, null);
                f0 f0Var = hVar.e;
                com.moloco.sdk.acm.recorder.b bVar = hVar.b;
                f0Var.j(Boxing.boxBoolean(zBooleanValue2));
                yt9 yt9Var = hVar.o;
                if (yt9Var != null) {
                    yt9Var.h(null);
                }
                com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.WebviewRequiredContentLoaded.c());
                com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.Result;
                dVar.a(dVar2.c(), zBooleanValue2 ? "success" : "failure");
                com.moloco.sdk.acm.recorder.c cVar = (com.moloco.sdk.acm.recorder.c) bVar;
                cVar.a(dVar);
                com.moloco.sdk.acm.i iVar = hVar.q;
                if (iVar != null) {
                    iVar.a(dVar2.c(), zBooleanValue2 ? "success" : "failure");
                    cVar.b(iVar);
                }
                if (zBooleanValue2) {
                    yt9 yt9Var2 = hVar.l;
                    if (yt9Var2 != null) {
                        yt9Var2.h(null);
                    }
                    hVar.l = null;
                    hVar.k = 0;
                }
                break;
        }
        return Unit.a;
    }
}
