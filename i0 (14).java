package com.moloco.sdk.internal.publisher;

import android.content.Context;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.AdShowListener;
import com.moloco.sdk.publisher.FullscreenAd;
import com.moloco.sdk.publisher.MolocoAdKt;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.p0;
import defpackage.abc;
import defpackage.b46;
import defpackage.cv9;
import defpackage.e62;
import defpackage.ki1;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.t3b;
import defpackage.uq1;
import defpackage.yt9;
import java.util.Locale;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i0 implements FullscreenAd, e0 {
    public final Context a;
    public final com.moloco.sdk.internal.services.p b;
    public final com.moloco.sdk.internal.services.events.a c;
    public final String d;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f e;
    public final p0 f;
    public final Function1 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.facebook.react.d f1666h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AdFormatType f1667i;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b j;
    public final e62 k;
    public final com.moloco.sdk.acm.recorder.b l;
    public final uq1 m;
    public final com.moloco.sdk.acm.i n;
    public com.moloco.sdk.acm.i o;
    public final o p;
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.n q;
    public com.moloco.sdk.internal.ortb.model.u r;
    public t3b s;
    public f t;
    public f u;

    public i0(Context context, com.moloco.sdk.internal.services.p pVar, com.moloco.sdk.internal.services.events.a aVar, String str, com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f fVar, p0 p0Var, Function1 function1, com.facebook.react.d dVar, AdFormatType adFormatType, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar, e62 e62Var, com.moloco.sdk.acm.recorder.b bVar2) {
        str.getClass();
        adFormatType.getClass();
        bVar2.getClass();
        this.a = context;
        this.b = pVar;
        this.c = aVar;
        this.d = str;
        this.e = fVar;
        this.f = p0Var;
        this.g = function1;
        this.f1666h = dVar;
        this.f1667i = adFormatType;
        this.j = bVar;
        this.k = e62Var;
        this.l = bVar2;
        pa2 pa2Var = ow2.a;
        uq1 uq1VarB = abc.b(b46.a);
        this.m = uq1VarB;
        com.moloco.sdk.acm.recorder.c cVar = (com.moloco.sdk.acm.recorder.c) bVar2;
        com.moloco.sdk.acm.i iVarC = cVar.c(com.moloco.sdk.internal.client_metrics_data.e.CreateToLoad.c());
        String strC = com.moloco.sdk.internal.client_metrics_data.d.AdType.c();
        String lowerCase = adFormatType.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        iVarC.a(strC, lowerCase);
        this.n = iVarC;
        this.p = p.a(uq1VarB, new com.moloco.sdk.acm.db.b(this, 3), str, new w.b(this), adFormatType, (com.moloco.sdk.internal.services.i) com.moloco.sdk.service_locator.a.a.getValue(), cVar, new f0(this, 0));
        this.q = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.n) function1.invoke(null);
    }

    @Override // com.moloco.sdk.internal.publisher.e0
    public final void a(long j, long j2) {
        this.k.a(j, j2);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    public final void b(com.moloco.sdk.internal.e0 e0Var) {
        boolean z;
        cv9 cv9VarL;
        com.facebook.react.d dVar = this.f1666h;
        yt9 yt9Var = (yt9) dVar.d;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        dVar.d = null;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q qVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q) dVar.a;
        if (qVar != null && (cv9VarL = qVar.l()) != null) {
            z = ((Boolean) cv9VarL.getValue()).booleanValue();
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q qVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q) dVar.a;
        if (qVar2 != null) {
            qVar2.destroy();
        }
        dVar.a = null;
        com.facebook.d dVar2 = (com.facebook.d) dVar.e;
        dVar.e = null;
        if (e0Var != null && dVar2 != null) {
            ((b) dVar2.b).b(e0Var);
        }
        if (z && dVar2 != null) {
            dVar2.onAdHidden(MolocoAdKt.createAdInfo$default(this.d, null, null, 6, null));
        }
        dVar.b = null;
        dVar.c = null;
    }

    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j c() {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q qVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q) this.f1666h.a;
        if (qVar != null) {
            return qVar.getCreativeType();
        }
        return null;
    }

    @Override // com.moloco.sdk.publisher.Destroyable
    public final void destroy() {
        abc.m(this.m, null);
        b(null);
        this.s = null;
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public final boolean isLoaded() {
        return this.p.k;
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public final void load(String str, AdLoad.Listener listener) {
        str.getClass();
        com.moloco.sdk.acm.recorder.c cVar = (com.moloco.sdk.acm.recorder.c) this.l;
        cVar.b(this.n);
        this.o = cVar.c(com.moloco.sdk.internal.client_metrics_data.e.LoadToShow.c());
        ki1.C(this.m, null, null, new w.d(this, str, listener, null), 3);
    }

    @Override // com.moloco.sdk.publisher.FullscreenAd
    public final void show(AdShowListener adShowListener) {
        String string;
        com.moloco.sdk.acm.i iVar = this.o;
        AdFormatType adFormatType = this.f1667i;
        com.moloco.sdk.acm.recorder.b bVar = this.l;
        if (iVar != null) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j jVarC = c();
            if (jVarC == null || (string = jVarC.name()) == null) {
                string = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j.UNKNOWN.toString();
            }
            String lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            String strC = com.moloco.sdk.internal.client_metrics_data.d.AdType.c();
            String lowerCase2 = adFormatType.name().toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            iVar.a(strC, lowerCase2);
            iVar.a(com.moloco.sdk.internal.client_metrics_data.d.CreativeType.c(), lowerCase);
            ((com.moloco.sdk.acm.recorder.c) bVar).b(iVar);
        }
        com.moloco.sdk.acm.d dVar = new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.ShowAdAttempt.c());
        String strC2 = com.moloco.sdk.internal.client_metrics_data.d.AdType.c();
        String lowerCase3 = adFormatType.name().toLowerCase(Locale.ROOT);
        lowerCase3.getClass();
        dVar.a(strC2, lowerCase3);
        ((com.moloco.sdk.acm.recorder.c) bVar).a(dVar);
        ki1.C(this.m, null, null, new w.g(adShowListener, this, null), 3);
    }
}
