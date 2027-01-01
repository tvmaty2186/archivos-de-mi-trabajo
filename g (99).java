package com.newleaf.app.android.victor.hall.foryou.viewmodel;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import defpackage.lf0;
import defpackage.mr6;
import defpackage.sp4;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g extends com.newleaf.app.android.victor.base.mvvm.a {
    public int j;
    public List l;
    public sp4 q;
    public String s;
    public final mr6 g = new mr6();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableArrayList f2055h = new ObservableArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2056i = 50005;
    public String k = "";
    public final int m = -1;
    public String n = "";
    public String o = "";
    public String p = "";
    public String r = "";

    public final void j(boolean z) {
        if (z) {
            this.g.setValue(UIStatus.STATE_SHOW_LOADING);
        }
        h("api/video/book/getActorRelated", new lf0(z, this, 18), new SameCastViewModel$getSeeAllNetData$2(this, z, null));
    }
}
