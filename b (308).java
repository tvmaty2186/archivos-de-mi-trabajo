package com.newleaf.app.android.victor.appchannel;

import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import defpackage.b0;
import defpackage.mr6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b extends com.newleaf.app.android.victor.base.mvvm.a {
    public final ObservableArrayList g = new ObservableArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableArrayList f1915h = new ObservableArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableArrayList f1916i = new ObservableArrayList();
    public final mr6 j = new mr6();

    public final void j(String str) {
        str.getClass();
        this.b.setValue(1);
        h("api/video/trafficGuidance/index", new b0(this, 16), new AppChannelViewModel$getAppDetailInfo$2(str, this, null));
    }
}
