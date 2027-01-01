package com.newleaf.app.android.victor.player.dialog.beforeComplete;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import defpackage.l7a;
import defpackage.mr6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a extends com.newleaf.app.android.victor.base.mvvm.a {
    public final mr6 g = new mr6();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableArrayList f2205h = new ObservableArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f2206i;

    public final void j(String str, String str2) {
        this.g.setValue(UIStatus.STATE_SHOW_LOADING);
        if (this.f2206i) {
            return;
        }
        this.f2206i = true;
        h("api/video/hall/BooksByTagForRecommend", new l7a(this, 0), new TagRecommendViewModel$getNetData$2(str, str2, this, null));
    }
}
