package com.newleaf.app.android.victor.player.view;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.w;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.ee6;
import defpackage.fj7;
import defpackage.hj7;
import defpackage.ob;
import defpackage.wp8;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/newleaf/app/android/victor/player/view/PagerLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PagerLayoutManager extends LinearLayoutManager {
    public final hj7 a;
    public ee6 b;
    public int c;
    public boolean d;
    public int e;
    public final fj7 f;

    public PagerLayoutManager(Context context) {
        super(context);
        this.d = true;
        this.f = new fj7(this, 0);
        this.a = new hj7();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final boolean canScrollVertically() {
        return this.d && super.canScrollVertically();
    }

    @Override // androidx.recyclerview.widget.v
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        recyclerView.getClass();
        super.onAttachedToWindow(recyclerView);
        if (recyclerView.getOnFlingListener() == null) {
            hj7 hj7Var = this.a;
            hj7Var.getClass();
            hj7Var.attachToRecyclerView(recyclerView);
        }
        recyclerView.addOnChildAttachStateChangeListener(this.f);
        recyclerView.addOnScrollListener(new ob(this, 24));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final void onLayoutChildren(w wVar, wp8 wp8Var) {
        wVar.getClass();
        wp8Var.getClass();
        try {
            super.onLayoutChildren(wVar, wp8Var);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final int scrollHorizontallyBy(int i2, w wVar, wp8 wp8Var) {
        wVar.getClass();
        wp8Var.getClass();
        this.e = i2;
        return super.scrollHorizontallyBy(i2, wVar, wp8Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final void scrollToPosition(int i2) {
        this.c = i2;
        super.scrollToPosition(i2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final int scrollVerticallyBy(int i2, w wVar, wp8 wp8Var) {
        wVar.getClass();
        wp8Var.getClass();
        try {
            this.e = i2;
            return super.scrollVerticallyBy(i2, wVar, wp8Var);
        } catch (Exception unused) {
            return 0;
        }
    }
}
