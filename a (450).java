package com.newleaf.app.android.victor.profile.myprops.interactivelist;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import defpackage.lf0;
import defpackage.mr6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a extends com.newleaf.app.android.victor.base.mvvm.a {
    public final ObservableArrayList g = new ObservableArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f2270h = new mr6();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mr6 f2271i = new mr6();
    public final mr6 j = new mr6();
    public int k = 1;
    public final int l = 24;

    public final void j(boolean z) {
        if (z) {
            this.k = 1;
            this.f2270h.setValue(UIStatus.STATE_SHOW_LOADING);
        }
        h("api/video/earn-reward/getInteractiveList", new lf0(this, z, 9), new InteractiveListViewModel$getList$2(this, z, null));
    }
}
