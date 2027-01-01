package com.newleaf.app.android.victor.profile;

import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import defpackage.a98;
import defpackage.gd7;
import defpackage.nc8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b implements nc8 {
    public final /* synthetic */ ProfileFragment a;

    public b(ProfileFragment profileFragment) {
        this.a = profileFragment;
    }

    @Override // defpackage.nc8
    public final void r(int i2, int i3, int i4, int i5, boolean z, Object obj, boolean z2, boolean z3) {
        a98 a98Var = (a98) this.a.l();
        a98Var.h("api/video/user/getUserInfo", new gd7(19), new ProfileViewModel$refreshUserInfo$2(a98Var, null));
    }

    @Override // defpackage.nc8
    public final void G(WebPayConfig webPayConfig) {
    }

    @Override // defpackage.nc8
    public final void N(int i2, String str, Integer num, WebPayConfig webPayConfig) {
    }
}
