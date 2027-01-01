package androidx.viewpager.widget;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import defpackage.l4;
import defpackage.r3;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends r3 {
    public final /* synthetic */ ViewPager d;

    public a(ViewPager viewPager) {
        this.d = viewPager;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    @Override // defpackage.r3
    public final void d(View view, AccessibilityEvent accessibilityEvent) {
        boolean z;
        PagerAdapter pagerAdapter;
        super.d(view, accessibilityEvent);
        accessibilityEvent.setClassName(ViewPager.class.getName());
        ViewPager viewPager = this.d;
        PagerAdapter pagerAdapter2 = viewPager.mAdapter;
        if (pagerAdapter2 != null) {
            z = pagerAdapter2.getCount() > 1;
        }
        accessibilityEvent.setScrollable(z);
        if (accessibilityEvent.getEventType() != 4096 || (pagerAdapter = viewPager.mAdapter) == null) {
            return;
        }
        accessibilityEvent.setItemCount(pagerAdapter.getCount());
        accessibilityEvent.setFromIndex(viewPager.mCurItem);
        accessibilityEvent.setToIndex(viewPager.mCurItem);
    }

    @Override // defpackage.r3
    public final void e(View view, l4 l4Var) {
        this.a.onInitializeAccessibilityNodeInfo(view, l4Var.a);
        l4Var.q(ViewPager.class.getName());
        ViewPager viewPager = this.d;
        PagerAdapter pagerAdapter = viewPager.mAdapter;
        l4Var.A(pagerAdapter != null && pagerAdapter.getCount() > 1);
        if (viewPager.canScrollHorizontally(1)) {
            l4Var.a(4096);
        }
        if (viewPager.canScrollHorizontally(-1)) {
            l4Var.a(8192);
        }
    }

    @Override // defpackage.r3
    public final boolean h(View view, int i2, Bundle bundle) {
        if (super.h(view, i2, bundle)) {
            return true;
        }
        ViewPager viewPager = this.d;
        if (i2 == 4096) {
            if (!viewPager.canScrollHorizontally(1)) {
                return false;
            }
            viewPager.setCurrentItem(viewPager.mCurItem + 1);
            return true;
        }
        if (i2 != 8192 || !viewPager.canScrollHorizontally(-1)) {
            return false;
        }
        viewPager.setCurrentItem(viewPager.mCurItem - 1);
        return true;
    }
}
