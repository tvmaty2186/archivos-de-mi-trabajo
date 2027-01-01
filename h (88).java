package com.newleaf.app.android.victor.hall.foryou.viewmodel;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import defpackage.lf0;
import defpackage.mr6;
import defpackage.sp4;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h extends com.newleaf.app.android.victor.base.mvvm.a {
    public int l;
    public TagBean m;
    public Integer r;
    public sp4 u;
    public volatile boolean v;
    public final mr6 g = new mr6();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f2057h = new mr6();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableArrayList f2058i = new ObservableArrayList();
    public final int j = 20;
    public final int k = 50006;
    public String n = "";
    public String o = "";
    public String p = "";
    public String q = "";
    public final int s = -1;
    public int t = 1;

    public final void j(boolean z) {
        if (z) {
            this.g.setValue(UIStatus.STATE_SHOW_LOADING);
        }
        if (this.v) {
            return;
        }
        this.v = true;
        if (z) {
            this.t = 1;
        }
        h("api/video/hall/bookShelfPageByTag", new lf0(z, this, 19), new SameTagViewModel$getNetData$2(this, z, null));
    }
}
