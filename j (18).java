package io.bidmachine.iab.vast.activity;

import defpackage.a0b;
import defpackage.dp6;
import defpackage.h78;
import defpackage.uq4;
import defpackage.uza;
import defpackage.yq4;
import defpackage.yza;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class j implements dp6 {
    public final /* synthetic */ VastView a;

    public j(VastView vastView) {
        this.a = vastView;
    }

    @Override // defpackage.dp6
    public final void c(io.bidmachine.iab.mraid.d dVar) {
        VastView vastView = this.a;
        if (vastView.u.j) {
            vastView.setLoadingViewVisibility(false);
            dVar.a(null, vastView, false);
        }
    }

    @Override // defpackage.dp6
    public final void i(io.bidmachine.iab.mraid.d dVar, String str, uq4 uq4Var) {
        uq4Var.a();
        VastView vastView = this.a;
        VastView.f(vastView, vastView.q, str);
    }

    @Override // defpackage.dp6
    public final void m(io.bidmachine.iab.mraid.d dVar) {
        int i2 = VastView.i0;
        this.a.v();
    }

    @Override // defpackage.dp6
    public final void n(io.bidmachine.iab.mraid.d dVar, yq4 yq4Var) {
        VastView vastView = this.a;
        uza.b(vastView.a, "handleCompanionExpired - %s", yq4Var);
        yza yzaVar = vastView.t;
        if (yzaVar != null) {
            yzaVar.i(a0b.k);
        }
        if (vastView.q != null) {
            vastView.F();
            vastView.i(true);
        }
    }

    @Override // defpackage.dp6
    public final void o(io.bidmachine.iab.mraid.d dVar, yq4 yq4Var) {
        int i2 = VastView.i0;
        this.a.l(yq4Var);
    }

    @Override // defpackage.dp6
    public final void p(io.bidmachine.iab.mraid.d dVar, yq4 yq4Var) {
        int i2 = VastView.i0;
        this.a.l(yq4Var);
    }

    @Override // defpackage.dp6
    public final void k(io.bidmachine.iab.mraid.d dVar) {
    }

    @Override // defpackage.dp6
    public final void u(io.bidmachine.iab.mraid.d dVar, h78 h78Var) {
    }

    @Override // defpackage.dp6
    public final void v(io.bidmachine.iab.mraid.d dVar, String str) {
    }

    @Override // defpackage.dp6
    public final void h(io.bidmachine.iab.mraid.d dVar, String str, uq4 uq4Var) {
    }

    @Override // defpackage.dp6
    public final void q(io.bidmachine.iab.mraid.d dVar, String str, uq4 uq4Var) {
    }
}
