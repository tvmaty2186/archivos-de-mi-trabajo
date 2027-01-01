package com.newleaf.app.android.victor.player.view;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.w;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.manager.ScaleLayoutManager;
import defpackage.df7;
import defpackage.fj7;
import defpackage.hj7;
import defpackage.ob;
import defpackage.rv;
import defpackage.wp8;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/newleaf/app/android/victor/player/view/PlayerExitRecommendLayoutManager;", "Lcom/newleaf/app/android/victor/manager/ScaleLayoutManager;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlayerExitRecommendLayoutManager extends ScaleLayoutManager {
    public final hj7 A;
    public df7 B;
    public Function1 C;
    public int D;
    public boolean E;
    public final fj7 F;
    public final Context z;

    public PlayerExitRecommendLayoutManager(Context context, hj7 hj7Var) {
        super(context);
        this.y = true;
        assertNotInLayoutOrScroll(null);
        if (this.s != Integer.MAX_VALUE) {
            this.s = Integer.MAX_VALUE;
            removeAllViews();
        }
        assertNotInLayoutOrScroll(null);
        if (this.r != -1) {
            this.r = -1;
            removeAllViews();
        }
        this.u = 0.8f;
        this.v = 1.0f;
        this.w = 1.0f;
        this.x = 1.0f;
        this.z = context;
        this.A = hj7Var;
        S();
        assertNotInLayoutOrScroll(null);
        if (this.w != 1.0f) {
            this.w = 1.0f;
            requestLayout();
        }
        R(0.66f);
        this.F = new fj7(this, 2);
    }

    @Override // androidx.recyclerview.widget.v
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        if (recyclerView != null) {
            recyclerView.addOnChildAttachStateChangeListener(this.F);
        }
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new ob(this, 28));
        }
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final void onLayoutChildren(w wVar, wp8 wp8Var) {
        try {
            super.onLayoutChildren(wVar, wp8Var);
        } catch (Exception e) {
            rv.C("--000--", "-- onLayoutChildren Exception " + e.getMessage() + " --");
        }
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final int scrollVerticallyBy(int i2, w wVar, wp8 wp8Var) {
        try {
            return super.scrollVerticallyBy(i2, wVar, wp8Var);
        } catch (Exception unused) {
            return 0;
        }
    }
}
