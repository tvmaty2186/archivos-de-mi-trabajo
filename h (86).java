package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.bean.HallSecondChannelDetail;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import defpackage.cp3;
import defpackage.kp2;
import defpackage.mr6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h extends com.newleaf.app.android.victor.base.mvvm.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HallSecondChannelDetail f2032h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f2033i;
    public f j;
    public boolean k;
    public final cp3 m;
    public final cp3 n;
    public int g = -1;
    public final mr6 l = new mr6();

    public h() {
        cp3 cp3Var = new cp3(1);
        this.m = cp3Var;
        this.n = cp3Var;
    }

    public static /* synthetic */ void k(h hVar, RefreshScene refreshScene, int i2) {
        if ((i2 & 1) != 0) {
            refreshScene = RefreshScene.OTHER;
        }
        hVar.j(refreshScene, true);
    }

    public final void j(RefreshScene refreshScene, boolean z) {
        if (z) {
            this.l.setValue(UIStatus.STATE_SHOW_LOADING);
        }
        h("api/ms/hall/infoV4", new kp2(this, 7), new DiscoverWebViewModel$getFirstNetData$2(this, refreshScene, null));
    }
}
