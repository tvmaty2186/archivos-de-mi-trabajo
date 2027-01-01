package com.newleaf.app.android.victor.hall.ranking;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.ItemPageList;
import defpackage.lf0;
import defpackage.mr6;
import defpackage.o57;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b extends com.newleaf.app.android.victor.base.mvvm.a {
    public int n;
    public int o;
    public int p;
    public int w;
    public volatile boolean y;
    public final ObservableArrayList g = new ObservableArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashMap f2062h = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2063i = 1;
    public final mr6 j = new mr6();
    public final mr6 k = new mr6();
    public final mr6 l = new mr6();
    public final int m = 24;
    public int q = -1;
    public boolean r = true;
    public int s = -1;
    public String t = "-1";
    public int u = 87;
    public String v = "";
    public String x = "";

    public final void j(ItemPageList itemPageList) {
        int iIsFinished = itemPageList.isFinished();
        mr6 mr6Var = this.k;
        if (iIsFinished != 1) {
            mr6Var.setValue(UIStatus.STATE_ENABLE_LOADMORE);
            return;
        }
        ObservableArrayList observableArrayList = this.g;
        if (!(CollectionsKt.V(observableArrayList) instanceof o57)) {
            observableArrayList.add(new o57(null, 3));
        }
        mr6Var.setValue(UIStatus.STATE_CLOSE_LOADMORE);
    }

    public final void k(boolean z) {
        if (this.y) {
            return;
        }
        this.y = true;
        if (z) {
            this.j.setValue(UIStatus.STATE_SHOW_LOADING);
        }
        h("api/ms/hall/getLeaderboardPageV4", new lf0(z, this, 4), new FilterRankingBookViewModel$getNetData$2(z, this, null));
    }

    public final int l() {
        return this.p == 5 ? 50017 : 50003;
    }
}
