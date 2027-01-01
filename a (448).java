package com.newleaf.app.android.victor.profile.myprops.coupons;

import com.newleaf.app.android.victor.base.UIStatus;
import defpackage.ed8;
import defpackage.h63;
import defpackage.mr6;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a extends com.newleaf.app.android.victor.base.mvvm.a {
    public final int g = 10;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2266h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f2267i = new ArrayList();
    public final mr6 j = new mr6();
    public final mr6 k = new mr6();
    public final mr6 l = new mr6();
    public final mr6 m = new mr6();

    public final void j(String str) {
        str.getClass();
        if (str.equals("")) {
            this.l.setValue(UIStatus.STATE_SHOW_LOADING);
        }
        h("/api/video/user/myWatchCouponList", new h63(20, this, str), new MyCouponsViewModel$getNetData$2(str, this, null));
    }

    public final boolean k() {
        ArrayList arrayList = this.f2267i;
        return arrayList.isEmpty() || (arrayList.size() == 1 && (arrayList.get(0) instanceof ed8));
    }
}
