package com.newleaf.app.android.victor.player.view;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.w;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.df7;
import defpackage.fj7;
import defpackage.hj7;
import defpackage.np8;
import defpackage.ob;
import defpackage.wp8;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/newleaf/app/android/victor/player/view/PagerLayoutWithCacheManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PagerLayoutWithCacheManager extends LinearLayoutManager {
    public final hj7 a;
    public df7 b;
    public int c;
    public int d;
    public boolean e;
    public int f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2245h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final fj7 f2246i;

    public PagerLayoutWithCacheManager(Context context) {
        super(context);
        this.e = true;
        this.f = 1;
        this.f2246i = new fj7(this, 1);
        this.a = new hj7();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void calculateExtraLayoutSpace(wp8 wp8Var, int[] iArr) {
        int i2;
        wp8Var.getClass();
        iArr.getClass();
        super.calculateExtraLayoutSpace(wp8Var, iArr);
        boolean z = this.g;
        int i3 = this.f;
        if (z) {
            i2 = 0;
        } else {
            i2 = i3;
            i3 = 0;
        }
        iArr[0] = i3;
        iArr[1] = i2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final boolean canScrollVertically() {
        return this.e && super.canScrollVertically();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final void collectAdjacentPrefetchPositions(int i2, int i3, wp8 wp8Var, np8 np8Var) {
        super.collectAdjacentPrefetchPositions(i2, i3, wp8Var, np8Var);
        this.g = i3 < 0;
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
        recyclerView.addOnChildAttachStateChangeListener(this.f2246i);
        recyclerView.addOnScrollListener(new ob(this, 25));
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
        this.f2245h = i2;
        return super.scrollHorizontallyBy(i2, wVar, wp8Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final void scrollToPosition(int i2) {
        this.d = i2;
        super.scrollToPosition(i2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final int scrollVerticallyBy(int i2, w wVar, wp8 wp8Var) {
        wVar.getClass();
        wp8Var.getClass();
        try {
            this.f2245h = i2;
            return super.scrollVerticallyBy(i2, wVar, wp8Var);
        } catch (Exception unused) {
            return 0;
        }
    }
}
