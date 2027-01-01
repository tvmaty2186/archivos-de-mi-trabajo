package com.newleaf.app.android.victor.manager;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.w;
import defpackage.dv9;
import defpackage.qh7;
import defpackage.rh7;
import defpackage.ve;
import defpackage.wp8;
import defpackage.zg0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class HallRollShelfLayoutManager extends ViewPagerLayoutManager {
    public int A;
    public SavedState B;
    public boolean C;
    public int u;
    public float v;
    public ve w;
    public boolean x;
    public boolean y;
    public boolean z;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new f();
        public int a;
        public float b;
        public boolean c;

        public SavedState(SavedState savedState) {
            this.a = savedState.a;
            this.b = savedState.b;
            this.c = savedState.c;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.a);
            parcel.writeFloat(this.b);
            parcel.writeInt(this.c ? 1 : 0);
        }
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager
    public final int B(float f) {
        if (this.u == 1) {
            return 0;
        }
        return (int) f;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager
    public final int C(float f) {
        if (this.u == 1) {
            return (int) f;
        }
        return 0;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager
    public final int E() {
        if (getItemCount() == 0) {
            return 0;
        }
        return Math.abs(0);
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager
    public final int F() {
        return 0;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager
    public final float G() {
        return Float.MAX_VALUE;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager
    public final float H() {
        if (this.y) {
            return 0.0f;
        }
        return (getItemCount() - 1) * 0.0f;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager
    public final float I() {
        if (this.y) {
            return (-(getItemCount() - 1)) * 0.0f;
        }
        return 0.0f;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager
    public final int J(int i2) {
        return (int) (((i2 * (!this.y ? 0.0f : -0.0f)) - this.v) * Float.MAX_VALUE);
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager
    public final boolean K() {
        return true;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager
    public final float M() {
        this.w.s();
        throw null;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager
    public final float N() {
        throw null;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager
    public final float P() {
        throw null;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager
    public final void Q(View view, float f) {
        throw null;
    }

    public final int R() {
        if (getChildCount() == 0) {
            return 0;
        }
        if (!this.z) {
            return !this.y ? E() : (getItemCount() - E()) - 1;
        }
        float f = this.v;
        return !this.y ? (int) f : (int) (((getItemCount() - 1) * 0.0f) + f);
    }

    public final void S(int i2, w wVar) {
        if (getChildCount() == 0 || i2 == 0) {
            return;
        }
        ensureLayoutState();
        float f = i2;
        float f2 = f / Float.MAX_VALUE;
        if (Math.abs(f2) < 1.0E-8f) {
            return;
        }
        float f3 = this.v + f2;
        if (f3 < I()) {
            i2 = (int) (f - ((f3 - I()) * Float.MAX_VALUE));
        } else if (f3 > H()) {
            i2 = (int) ((H() - this.v) * Float.MAX_VALUE);
        }
        this.v += i2 / Float.MAX_VALUE;
        detachAndScrapAttachedViews(wVar);
        throw null;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final boolean canScrollHorizontally() {
        return this.u == 0;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final boolean canScrollVertically() {
        return this.u == 1;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final int computeHorizontalScrollExtent(wp8 wp8Var) {
        return (getChildCount() == 0 || this.z) ? 0 : 1;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final int computeHorizontalScrollOffset(wp8 wp8Var) {
        return R();
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final int computeHorizontalScrollRange(wp8 wp8Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        return !this.z ? getItemCount() : (int) (getItemCount() * 0.0f);
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final int computeVerticalScrollExtent(wp8 wp8Var) {
        return (getChildCount() == 0 || this.z) ? 0 : 1;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final int computeVerticalScrollOffset(wp8 wp8Var) {
        return R();
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final int computeVerticalScrollRange(wp8 wp8Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        return !this.z ? getItemCount() : (int) (getItemCount() * 0.0f);
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager
    public final void ensureLayoutState() {
        ve qh7Var;
        if (this.w == null) {
            int i2 = this.u;
            if (i2 == 0) {
                qh7Var = new qh7(this);
            } else {
                if (i2 != 1) {
                    zg0.p("invalid orientation");
                    return;
                }
                qh7Var = new rh7(this);
            }
            this.w = qh7Var;
        }
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final View findViewByPosition(int i2) {
        if (getItemCount() == 0) {
            return null;
        }
        throw null;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager
    public final int getOrientation() {
        return this.u;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager
    public final boolean getRecycleChildrenOnDetach() {
        return this.C;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager
    public final boolean getReverseLayout() {
        return this.x;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.v
    public final void onAdapterChanged(androidx.recyclerview.widget.q qVar, androidx.recyclerview.widget.q qVar2) {
        removeAllViews();
        this.v = 0.0f;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.v
    public final boolean onAddFocusables(RecyclerView recyclerView, ArrayList arrayList, int i2, int i3) {
        findViewByPosition(E());
        return true;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final void onDetachedFromWindow(RecyclerView recyclerView, w wVar) {
        super.onDetachedFromWindow(recyclerView, wVar);
        if (this.C) {
            removeAndRecycleAllViews(wVar);
            wVar.b();
        }
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final View onFocusSearchFailed(View view, int i2, w wVar, wp8 wp8Var) {
        return null;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final void onLayoutChildren(w wVar, wp8 wp8Var) {
        if (wp8Var.b() == 0) {
            removeAndRecycleAllViews(wVar);
            this.v = 0.0f;
            return;
        }
        ensureLayoutState();
        if (this.u == 1 || !isLayoutRTL()) {
            this.y = this.x;
        } else {
            this.y = !this.x;
        }
        throw null;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final void onLayoutCompleted(wp8 wp8Var) {
        super.onLayoutCompleted(wp8Var);
        this.B = null;
        this.A = -1;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.B = new SavedState((SavedState) parcelable);
            requestLayout();
        }
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = this.B;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        savedState2.a = this.A;
        savedState2.b = this.v;
        savedState2.c = this.y;
        return savedState2;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final int scrollHorizontallyBy(int i2, w wVar, wp8 wp8Var) {
        if (this.u == 1) {
            return 0;
        }
        S(i2, wVar);
        return 0;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final void scrollToPosition(int i2) {
        if (i2 < 0 || i2 >= getItemCount()) {
            return;
        }
        this.A = i2;
        this.v = i2 * (this.y ? -0.0f : 0.0f);
        requestLayout();
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final int scrollVerticallyBy(int i2, w wVar, wp8 wp8Var) {
        if (this.u == 0) {
            return 0;
        }
        S(i2, wVar);
        return 0;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager
    public final void setOrientation(int i2) {
        if (i2 != 0 && i2 != 1) {
            zg0.p(dv9.h("invalid orientation:", i2));
            return;
        }
        assertNotInLayoutOrScroll(null);
        if (i2 == this.u) {
            return;
        }
        this.u = i2;
        this.w = null;
        removeAllViews();
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager
    public final void setRecycleChildrenOnDetach(boolean z) {
        this.C = z;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager
    public final void setReverseLayout(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (z == this.x) {
            return;
        }
        this.x = z;
        removeAllViews();
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager
    public final void setSmoothScrollbarEnabled(boolean z) {
        this.z = z;
    }

    @Override // com.newleaf.app.android.victor.manager.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final void smoothScrollToPosition(RecyclerView recyclerView, wp8 wp8Var, int i2) {
        int iJ = J(i2);
        if (this.u == 0) {
            recyclerView.smoothScrollBy(iJ, 0, null);
        }
    }
}
