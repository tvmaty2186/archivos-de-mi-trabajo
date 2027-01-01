package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.p0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d implements l {
    public final g a;
    public final p0 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f1766h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.moloco.sdk.acm.recorder.b f1767i;

    public d(g gVar, p0 p0Var, boolean z, boolean z2, boolean z3, boolean z4, String str, String str2, com.moloco.sdk.acm.recorder.b bVar) {
        this.a = gVar;
        this.b = p0Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = str;
        this.f1766h = str2;
        this.f1767i = bVar;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.l
    public final void a(String str) {
        str.getClass();
        boolean z = this.c;
        p0 p0Var = this.b;
        if (!z) {
            p0Var.a(str);
            return;
        }
        g gVar = this.a;
        c cVar = gVar.d;
        if (cVar == null || !cVar.a) {
            p0Var.a(str);
            return;
        }
        com.moloco.sdk.acm.recorder.b bVar = gVar.f;
        if (bVar != null) {
            com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.StoreLaunchStarted.c());
            dVar.a(com.moloco.sdk.internal.client_metrics_data.d.Step.c(), "android_inline");
            ((com.moloco.sdk.acm.recorder.c) bVar).a(dVar);
        }
        gVar.a(p0Var, str, new f(gVar, 1));
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.l
    public final void b(String str) {
        boolean z = this.d;
        p0 p0Var = this.b;
        boolean z2 = this.f;
        if (z && !z2) {
            this.a.b(str, p0Var);
            return;
        }
        if (z2) {
            String str2 = this.g;
            if (str2 != null) {
                str = str2;
            }
            if (str != null) {
                p0Var.a(str);
                com.moloco.sdk.acm.recorder.b bVar = this.f1767i;
                if (bVar != null) {
                    com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.StoreLaunchComplete.c());
                    dVar.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "auto_fullsheet_shown_complete");
                    ((com.moloco.sdk.acm.recorder.c) bVar).a(dVar);
                }
                String str3 = this.f1766h;
                if (str3 != null) {
                    com.moloco.sdk.service_locator.j.b().a(str3);
                }
            }
        }
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.l
    public final void c(String str) {
        boolean z = this.e;
        p0 p0Var = this.b;
        boolean z2 = this.f;
        if (z && !z2) {
            this.a.b(str, p0Var);
            return;
        }
        if (z2) {
            String str2 = this.g;
            if (str2 != null) {
                str = str2;
            }
            if (str != null) {
                p0Var.a(str);
                com.moloco.sdk.acm.recorder.b bVar = this.f1767i;
                if (bVar != null) {
                    com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.StoreLaunchComplete.c());
                    dVar.a(com.moloco.sdk.internal.client_metrics_data.d.Result.c(), "auto_fullsheet_shown_skip");
                    ((com.moloco.sdk.acm.recorder.c) bVar).a(dVar);
                }
                String str3 = this.f1766h;
                if (str3 != null) {
                    com.moloco.sdk.service_locator.j.b().a(str3);
                }
            }
        }
    }
}
