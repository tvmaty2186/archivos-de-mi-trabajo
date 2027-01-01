package com.newleaf.app.android.victor.player.view;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.w;
import defpackage.ow3;
import defpackage.wp8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class ForYouPagerLayoutManager extends LinearLayoutManager {
    @Override // androidx.recyclerview.widget.v
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        recyclerView.getOnFlingListener().getClass();
        recyclerView.addOnChildAttachStateChangeListener(null);
        recyclerView.addOnScrollListener(new ow3(this, 0));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final void onLayoutChildren(w wVar, wp8 wp8Var) {
        try {
            super.onLayoutChildren(wVar, wp8Var);
        } catch (Exception unused) {
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final int scrollVerticallyBy(int i2, w wVar, wp8 wp8Var) {
        try {
            return super.scrollVerticallyBy(i2, wVar, wp8Var);
        } catch (Exception unused) {
            return 0;
        }
    }
}
