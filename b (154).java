package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import defpackage.e61;
import defpackage.iy4;
import defpackage.j2b;
import defpackage.yz0;
import defpackage.zg0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public final iy4 a;
    public View e;
    public int d = 0;
    public final e61 b = new e61();
    public final ArrayList c = new ArrayList();

    public b(iy4 iy4Var) {
        this.a = iy4Var;
    }

    public final void a(View view, int i2, boolean z) {
        RecyclerView recyclerView = (RecyclerView) this.a.a;
        int childCount = i2 < 0 ? recyclerView.getChildCount() : f(i2);
        this.b.q(childCount, z);
        if (z) {
            i(view);
        }
        recyclerView.addView(view, childCount);
        recyclerView.dispatchChildAttached(view);
    }

    public final void b(View view, int i2, ViewGroup.LayoutParams layoutParams, boolean z) {
        RecyclerView recyclerView = (RecyclerView) this.a.a;
        int childCount = i2 < 0 ? recyclerView.getChildCount() : f(i2);
        this.b.q(childCount, z);
        if (z) {
            i(view);
        }
        c0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            if (!childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                StringBuilder sb = new StringBuilder("Called attach on a child which is not detached: ");
                sb.append(childViewHolderInt);
                zg0.p(yz0.g(recyclerView, sb));
                return;
            } else {
                if (RecyclerView.sVerboseLoggingEnabled) {
                    childViewHolderInt.toString();
                }
                childViewHolderInt.clearTmpDetachFlag();
            }
        } else if (RecyclerView.sDebugAssertionsEnabled) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            sb2.append(", index: ");
            sb2.append(childCount);
            zg0.p(yz0.g(recyclerView, sb2));
            return;
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public final void c(int i2) {
        int iF = f(i2);
        this.b.r(iF);
        RecyclerView recyclerView = (RecyclerView) this.a.a;
        View childAt = recyclerView.getChildAt(iF);
        if (childAt != null) {
            c0 childViewHolderInt = RecyclerView.getChildViewHolderInt(childAt);
            if (childViewHolderInt != null) {
                if (childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                    StringBuilder sb = new StringBuilder("called detach on an already detached child ");
                    sb.append(childViewHolderInt);
                    zg0.p(yz0.g(recyclerView, sb));
                    return;
                } else {
                    if (RecyclerView.sVerboseLoggingEnabled) {
                        childViewHolderInt.toString();
                    }
                    childViewHolderInt.addFlags(256);
                }
            }
        } else if (RecyclerView.sDebugAssertionsEnabled) {
            StringBuilder sb2 = new StringBuilder("No view at offset ");
            sb2.append(iF);
            zg0.p(yz0.g(recyclerView, sb2));
            return;
        }
        recyclerView.detachViewFromParent(iF);
    }

    public final View d(int i2) {
        return ((RecyclerView) this.a.a).getChildAt(f(i2));
    }

    public final int e() {
        return ((RecyclerView) this.a.a).getChildCount() - this.c.size();
    }

    public final int f(int i2) {
        if (i2 < 0) {
            return -1;
        }
        int childCount = ((RecyclerView) this.a.a).getChildCount();
        int i3 = i2;
        while (i3 < childCount) {
            e61 e61Var = this.b;
            int iM = i2 - (i3 - e61Var.m(i3));
            if (iM == 0) {
                while (e61Var.p(i3)) {
                    i3++;
                }
                return i3;
            }
            i3 += iM;
        }
        return -1;
    }

    public final View g(int i2) {
        return ((RecyclerView) this.a.a).getChildAt(i2);
    }

    public final int h() {
        return ((RecyclerView) this.a.a).getChildCount();
    }

    public final void i(View view) {
        this.c.add(view);
        c0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            childViewHolderInt.onEnteredHiddenState((RecyclerView) this.a.a);
        }
    }

    public final int j(View view) {
        int iIndexOfChild = ((RecyclerView) this.a.a).indexOfChild(view);
        if (iIndexOfChild != -1) {
            e61 e61Var = this.b;
            if (!e61Var.p(iIndexOfChild)) {
                return iIndexOfChild - e61Var.m(iIndexOfChild);
            }
        }
        return -1;
    }

    public final void k(int i2) {
        iy4 iy4Var = this.a;
        int i3 = this.d;
        if (i3 == 1) {
            j2b.h("Cannot call removeView(At) within removeView(At)");
            return;
        }
        if (i3 == 2) {
            j2b.h("Cannot call removeView(At) within removeViewIfHidden");
            return;
        }
        try {
            int iF = f(i2);
            View childAt = ((RecyclerView) iy4Var.a).getChildAt(iF);
            if (childAt == null) {
                return;
            }
            this.d = 1;
            this.e = childAt;
            if (this.b.r(iF)) {
                l(childAt);
            }
            iy4Var.g0(iF);
        } finally {
            this.d = 0;
            this.e = null;
        }
    }

    public final void l(View view) {
        c0 childViewHolderInt;
        if (!this.c.remove(view) || (childViewHolderInt = RecyclerView.getChildViewHolderInt(view)) == null) {
            return;
        }
        childViewHolderInt.onLeftHiddenState((RecyclerView) this.a.a);
    }

    public final String toString() {
        return this.b.toString() + ", hidden list:" + this.c.size();
    }
}
