package com.newleaf.app.android.victor.hall.tag;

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
    public Integer u;
    public String v;
    public volatile boolean w;
    public final mr6 g = new mr6();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f2077h = new mr6();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableArrayList f2078i = new ObservableArrayList();
    public final int j = 20;
    public String n = "";
    public int o = -1;
    public int p = -1;
    public String q = "";
    public boolean r = true;
    public int s = 1;
    public String t = "";

    public final void j(boolean z) {
        if (this.w) {
            return;
        }
        this.w = true;
        if (z) {
            this.g.setValue(UIStatus.STATE_SHOW_LOADING);
        }
        h(null, new lf0(z, this, 5), new FilterTagBookViewModel$getNetData$2(z, this, null));
    }
}
