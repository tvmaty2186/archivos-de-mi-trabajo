package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall;

import com.moloco.sdk.internal.MolocoLogger;
import defpackage.l2c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class f implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ g b;

    public /* synthetic */ f(g gVar, int i2) {
        this.a = i2;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        i iVar = i.a;
        h hVar = h.a;
        j jVar = j.a;
        g gVar = this.b;
        switch (i2) {
            case 0:
                k kVar = (k) obj;
                kVar.getClass();
                if (!kVar.equals(jVar)) {
                    if (kVar.equals(hVar)) {
                        MolocoLogger.info$default(MolocoLogger.INSTANCE, "InlineInstallLauncher", "auto_fullsheet_shown", null, false, 12, null);
                        com.moloco.sdk.acm.recorder.b bVar = gVar.f;
                        if (bVar != null) {
                            com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.StoreLaunchComplete.c());
                            dVar.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "auto_fullsheet_shown");
                            ((com.moloco.sdk.acm.recorder.c) bVar).a(dVar);
                        }
                    } else {
                        if (!kVar.equals(iVar)) {
                            l2c.g();
                            return null;
                        }
                        MolocoLogger.info$default(MolocoLogger.INSTANCE, "InlineInstallLauncher", "auto_fallback_shown", null, false, 12, null);
                        com.moloco.sdk.acm.recorder.b bVar2 = gVar.f;
                        if (bVar2 != null) {
                            com.moloco.sdk.acm.d dVar2 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.StoreLaunchComplete.c());
                            dVar2.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "auto_fallback_shown");
                            ((com.moloco.sdk.acm.recorder.c) bVar2).a(dVar2);
                        }
                    }
                }
                return Unit.a;
            default:
                com.moloco.sdk.acm.recorder.b bVar3 = gVar.f;
                k kVar2 = (k) obj;
                kVar2.getClass();
                if (kVar2.equals(jVar)) {
                    MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                    MolocoLogger.info$default(molocoLogger, "InlineInstallLauncher", "click_inline_halfsheet_shown", null, false, 12, null);
                    if (bVar3 != null) {
                        com.moloco.sdk.acm.d dVar3 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.StoreLaunchComplete.c());
                        dVar3.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "click_inline_halfsheet_shown");
                        ((com.moloco.sdk.acm.recorder.c) bVar3).a(dVar3);
                    }
                    if (gVar.g.compareAndSet(false, true)) {
                        String str = gVar.d.b;
                        if (str != null) {
                            com.moloco.sdk.service_locator.j.b().a(str);
                            MolocoLogger.info$default(molocoLogger, "InlineInstallLauncher", "inline_install_success fire this event once: ".concat(str), null, false, 12, null);
                        }
                    } else {
                        MolocoLogger.info$default(molocoLogger, "InlineInstallLauncher", "inline_install_success already fired", null, false, 12, null);
                    }
                } else if (kVar2.equals(hVar)) {
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "InlineInstallLauncher", "click_inline_fullsheet_shown", null, false, 12, null);
                    if (bVar3 != null) {
                        com.moloco.sdk.acm.d dVar4 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.StoreLaunchComplete.c());
                        dVar4.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "click_inline_fullsheet_shown");
                        ((com.moloco.sdk.acm.recorder.c) bVar3).a(dVar4);
                    }
                } else {
                    if (!kVar2.equals(iVar)) {
                        l2c.g();
                        return null;
                    }
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "InlineInstallLauncher", "click_inline_fallback_shown", null, false, 12, null);
                    if (bVar3 != null) {
                        com.moloco.sdk.acm.d dVar5 = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.StoreLaunchComplete.c());
                        dVar5.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "click_inline_fallback_shown");
                        ((com.moloco.sdk.acm.recorder.c) bVar3).a(dVar5);
                    }
                }
                return Unit.a;
        }
    }
}
