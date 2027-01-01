package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.w;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class pcb extends LinearLayoutManager {
    public final /* synthetic */ ViewPager2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pcb(ViewPager2 viewPager2, Context context) {
        super(context);
        this.a = viewPager2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void calculateExtraLayoutSpace(wp8 wp8Var, int[] iArr) {
        ViewPager2 viewPager2 = this.a;
        int offscreenPageLimit = viewPager2.getOffscreenPageLimit();
        if (offscreenPageLimit == -1) {
            super.calculateExtraLayoutSpace(wp8Var, iArr);
            return;
        }
        int pageSize = viewPager2.getPageSize() * offscreenPageLimit;
        iArr[0] = pageSize;
        iArr[1] = pageSize;
    }

    @Override // androidx.recyclerview.widget.v
    public final void onInitializeAccessibilityNodeInfo(w wVar, wp8 wp8Var, l4 l4Var) {
        super.onInitializeAccessibilityNodeInfo(wVar, wp8Var, l4Var);
        this.a.t.getClass();
    }

    @Override // androidx.recyclerview.widget.v
    public final void onInitializeAccessibilityNodeInfoForItem(w wVar, wp8 wp8Var, View view, l4 l4Var) {
        ViewPager2 viewPager2 = (ViewPager2) this.a.t.e;
        l4Var.t(k4.a(viewPager2.getOrientation() == 1 ? viewPager2.g.getPosition(view) : 0, 1, viewPager2.getOrientation() == 0 ? viewPager2.g.getPosition(view) : 0, 1, false, false));
    }

    @Override // androidx.recyclerview.widget.v
    public final boolean performAccessibilityAction(w wVar, wp8 wp8Var, int i2, Bundle bundle) {
        this.a.t.getClass();
        return super.performAccessibilityAction(wVar, wp8Var, i2, bundle);
    }

    @Override // androidx.recyclerview.widget.v
    public final boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        return false;
    }
}
