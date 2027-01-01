package com.newleaf.app.android.victor.login.phone.viewmodel;

import com.newleaf.app.android.victor.base.UIStatus;
import defpackage.hb;
import defpackage.mr6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b extends a {
    public static final /* synthetic */ int v = 0;
    public final String r = "BindPhoneViewModel";
    public final mr6 s = new mr6();
    public int t = 1;
    public final int u = 1;

    @Override // com.newleaf.app.android.victor.login.phone.viewmodel.a
    public final int j() {
        return this.u;
    }

    public final void p(String str, String str2) {
        this.l.postValue(UIStatus.STATE_SHOW_LOADING);
        h("api/video/user/phoneBind", new hb(11, this, str), new BindPhoneViewModel$bindPhone$2(str, str2, this, null));
    }
}
