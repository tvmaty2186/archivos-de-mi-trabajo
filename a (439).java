package com.newleaf.app.android.victor.profile.actor;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import defpackage.lf0;
import defpackage.mr6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a extends com.newleaf.app.android.victor.base.mvvm.a {
    public final ObservableArrayList g = new ObservableArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f2261h = new mr6();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mr6 f2262i = new mr6();
    public final int j = 20;
    public int k = 1;
    public volatile boolean l;

    public final void j(boolean z) {
        if (z) {
            this.f2261h.setValue(UIStatus.STATE_SHOW_LOADING);
        }
        if (this.l) {
            return;
        }
        this.l = true;
        h(null, new lf0(z, this, 11), new MyFollowedActorViewModel$getNetData$2(z, this, null));
    }
}
