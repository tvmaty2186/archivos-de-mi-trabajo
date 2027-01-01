package com.newleaf.app.android.victor.hall.seeall;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import defpackage.lf0;
import defpackage.mr6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a extends com.newleaf.app.android.victor.base.mvvm.a {
    public int k;
    public int l;
    public int m;
    public int r;
    public volatile boolean t;
    public final mr6 g = new mr6();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f2064h = new mr6();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableArrayList f2065i = new ObservableArrayList();
    public final int j = 24;
    public String n = "";
    public int o = -1;
    public String p = "";
    public String q = "";
    public int s = 1;

    public final void j(boolean z) {
        if (z) {
            this.g.setValue(UIStatus.STATE_SHOW_LOADING);
        }
        if (this.t) {
            return;
        }
        this.t = true;
        h("api/ms/hall/bookShelfPageV4", new lf0(z, this, 21), new SeeAllViewModel$getSeeAllNetDataNew$2(this, z, null));
    }
}
