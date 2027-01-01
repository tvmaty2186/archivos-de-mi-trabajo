package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import defpackage.ct5;
import defpackage.dv9;
import defpackage.jl5;
import defpackage.js1;
import defpackage.k4;
import defpackage.l4;
import defpackage.np8;
import defpackage.wp8;
import defpackage.x3;
import defpackage.yb4;
import defpackage.zg0;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public boolean a;
    public int b;
    public int[] c;
    public View[] d;
    public final SparseIntArray e;
    public final SparseIntArray f;
    public x3 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f251h;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.a = false;
        this.b = -1;
        this.e = new SparseIntArray();
        this.f = new SparseIntArray();
        this.g = new yb4(5, false);
        this.f251h = new Rect();
        I(v.getProperties(context, attributeSet, i2, i3).spanCount);
    }

    public final void B(int i2) {
        int i3;
        int[] iArr = this.c;
        int i4 = this.b;
        if (iArr == null || iArr.length != i4 + 1 || iArr[iArr.length - 1] != i2) {
            iArr = new int[i4 + 1];
        }
        int i5 = 0;
        iArr[0] = 0;
        int i6 = i2 / i4;
        int i7 = i2 % i4;
        int i8 = 0;
        for (int i9 = 1; i9 <= i4; i9++) {
            i5 += i7;
            if (i5 <= 0 || i4 - i5 >= i7) {
                i3 = i6;
            } else {
                i3 = i6 + 1;
                i5 -= i4;
            }
            i8 += i3;
            iArr[i9] = i8;
        }
        this.c = iArr;
    }

    public final void C() {
        View[] viewArr = this.d;
        if (viewArr == null || viewArr.length != this.b) {
            this.d = new View[this.b];
        }
    }

    public final int D(int i2, int i3) {
        if (this.mOrientation != 1 || !isLayoutRTL()) {
            int[] iArr = this.c;
            return iArr[i3 + i2] - iArr[i2];
        }
        int[] iArr2 = this.c;
        int i4 = this.b;
        return iArr2[i4 - i2] - iArr2[(i4 - i2) - i3];
    }

    public final int E(int i2, w wVar, wp8 wp8Var) {
        if (!wp8Var.g) {
            return this.g.m(i2, this.b);
        }
        int iC = wVar.c(i2);
        if (iC == -1) {
            return 0;
        }
        return this.g.m(iC, this.b);
    }

    public final int F(int i2, w wVar, wp8 wp8Var) {
        if (!wp8Var.g) {
            return this.g.n(i2, this.b);
        }
        int i3 = this.f.get(i2, -1);
        if (i3 != -1) {
            return i3;
        }
        int iC = wVar.c(i2);
        if (iC == -1) {
            return 0;
        }
        return this.g.n(iC, this.b);
    }

    public final int G(int i2, w wVar, wp8 wp8Var) {
        if (!wp8Var.g) {
            return this.g.o(i2);
        }
        int i3 = this.e.get(i2, -1);
        if (i3 != -1) {
            return i3;
        }
        int iC = wVar.c(i2);
        if (iC == -1) {
            return 1;
        }
        return this.g.o(iC);
    }

    public final void H(View view, int i2, boolean z) {
        int childMeasureSpec;
        int childMeasureSpec2;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect = layoutParams.b;
        int i3 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        int i4 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        int iD = D(layoutParams.e, layoutParams.f);
        if (this.mOrientation == 1) {
            childMeasureSpec2 = v.getChildMeasureSpec(iD, i2, i4, ((ViewGroup.MarginLayoutParams) layoutParams).width, false);
            childMeasureSpec = v.getChildMeasureSpec(this.mOrientationHelper.l(), getHeightMode(), i3, ((ViewGroup.MarginLayoutParams) layoutParams).height, true);
        } else {
            int childMeasureSpec3 = v.getChildMeasureSpec(iD, i2, i3, ((ViewGroup.MarginLayoutParams) layoutParams).height, false);
            int childMeasureSpec4 = v.getChildMeasureSpec(this.mOrientationHelper.l(), getWidthMode(), i4, ((ViewGroup.MarginLayoutParams) layoutParams).width, true);
            childMeasureSpec = childMeasureSpec3;
            childMeasureSpec2 = childMeasureSpec4;
        }
        RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) view.getLayoutParams();
        if (z ? shouldReMeasureChild(view, childMeasureSpec2, childMeasureSpec, layoutParams2) : shouldMeasureChild(view, childMeasureSpec2, childMeasureSpec, layoutParams2)) {
            view.measure(childMeasureSpec2, childMeasureSpec);
        }
    }

    public final void I(int i2) {
        if (i2 == this.b) {
            return;
        }
        this.a = true;
        if (i2 < 1) {
            zg0.p(dv9.h("Span count should be at least 1. Provided ", i2));
            return;
        }
        this.b = i2;
        this.g.r();
        requestLayout();
    }

    public final void J() {
        int height;
        int paddingTop;
        if (getOrientation() == 1) {
            height = getWidth() - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        B(height - paddingTop);
    }

    @Override // androidx.recyclerview.widget.v
    public final boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void collectPrefetchPositionsForLayoutState(wp8 wp8Var, j jVar, np8 np8Var) {
        int i2;
        int iO = this.b;
        for (int i3 = 0; i3 < this.b && (i2 = jVar.d) >= 0 && i2 < wp8Var.b() && iO > 0; i3++) {
            int i4 = jVar.d;
            ((g) np8Var).a(i4, Math.max(0, jVar.g));
            iO -= this.g.o(i4);
            jVar.d += jVar.e;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View findReferenceChild(w wVar, wp8 wp8Var, boolean z, boolean z2) {
        int i2;
        int childCount;
        int childCount2 = getChildCount();
        int i3 = 1;
        if (z2) {
            childCount = getChildCount() - 1;
            i2 = -1;
            i3 = -1;
        } else {
            i2 = childCount2;
            childCount = 0;
        }
        int iB = wp8Var.b();
        ensureLayoutState();
        int iK = this.mOrientationHelper.k();
        int iG = this.mOrientationHelper.g();
        View view = null;
        View view2 = null;
        while (childCount != i2) {
            View childAt = getChildAt(childCount);
            int position = getPosition(childAt);
            if (position >= 0 && position < iB && F(position, wVar, wp8Var) == 0) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).isItemRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.mOrientationHelper.e(childAt) < iG && this.mOrientationHelper.b(childAt) >= iK) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            childCount += i3;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return this.mOrientation == 0 ? new LayoutParams(-2, -1) : new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.v
    public final RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            LayoutParams layoutParams2 = new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
            layoutParams2.e = -1;
            layoutParams2.f = 0;
            return layoutParams2;
        }
        LayoutParams layoutParams3 = new LayoutParams(layoutParams);
        layoutParams3.e = -1;
        layoutParams3.f = 0;
        return layoutParams3;
    }

    @Override // androidx.recyclerview.widget.v
    public final int getColumnCountForAccessibility(w wVar, wp8 wp8Var) {
        if (this.mOrientation == 1) {
            return this.b;
        }
        if (wp8Var.b() < 1) {
            return 0;
        }
        return E(wp8Var.b() - 1, wVar, wp8Var) + 1;
    }

    @Override // androidx.recyclerview.widget.v
    public final int getRowCountForAccessibility(w wVar, wp8 wp8Var) {
        if (this.mOrientation == 0) {
            return this.b;
        }
        if (wp8Var.b() < 1) {
            return 0;
        }
        return E(wp8Var.b() - 1, wVar, wp8Var) + 1;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0239  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void layoutChunk(w wVar, wp8 wp8Var, j jVar, ct5 ct5Var) {
        int i2;
        int i3;
        int i4;
        int paddingLeft;
        int i5;
        int paddingTop;
        int iD;
        int paddingLeft2;
        int childMeasureSpec;
        int childMeasureSpec2;
        boolean z;
        int i6;
        View viewB;
        GridLayoutManager gridLayoutManager = this;
        int iJ = gridLayoutManager.mOrientationHelper.j();
        boolean z2 = iJ != 1073741824;
        int i7 = gridLayoutManager.getChildCount() > 0 ? gridLayoutManager.c[gridLayoutManager.b] : 0;
        if (z2) {
            gridLayoutManager.J();
        }
        boolean z3 = jVar.e == 1;
        int iF = gridLayoutManager.b;
        if (!z3) {
            iF = gridLayoutManager.F(jVar.d, wVar, wp8Var) + gridLayoutManager.G(jVar.d, wVar, wp8Var);
        }
        int i8 = 0;
        while (i8 < gridLayoutManager.b && (i6 = jVar.d) >= 0 && i6 < wp8Var.b() && iF > 0) {
            int i9 = jVar.d;
            int iG = gridLayoutManager.G(i9, wVar, wp8Var);
            if (iG > gridLayoutManager.b) {
                zg0.p(js1.k(jl5.m(i9, iG, "Item at position ", " requires ", " spans but GridLayoutManager has only "), " spans.", gridLayoutManager.b));
                return;
            }
            iF -= iG;
            if (iF < 0 || (viewB = jVar.b(wVar)) == null) {
                break;
            }
            gridLayoutManager.d[i8] = viewB;
            i8++;
        }
        if (i8 == 0) {
            ct5Var.b = true;
            return;
        }
        if (z3) {
            i4 = 1;
            i3 = i8;
            i2 = 0;
        } else {
            i2 = i8 - 1;
            i3 = -1;
            i4 = -1;
        }
        int i10 = 0;
        while (i2 != i3) {
            View view = gridLayoutManager.d[i2];
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int iG2 = gridLayoutManager.G(gridLayoutManager.getPosition(view), wVar, wp8Var);
            layoutParams.f = iG2;
            layoutParams.e = i10;
            i10 += iG2;
            i2 += i4;
        }
        float f = 0.0f;
        int i11 = 0;
        for (int i12 = 0; i12 < i8; i12++) {
            View view2 = gridLayoutManager.d[i12];
            if (jVar.k != null) {
                z = false;
                if (z3) {
                    gridLayoutManager.addDisappearingView(view2);
                } else {
                    gridLayoutManager.addDisappearingView(view2, 0);
                }
            } else if (z3) {
                gridLayoutManager.addView(view2);
                z = false;
            } else {
                z = false;
                gridLayoutManager.addView(view2, 0);
            }
            gridLayoutManager.calculateItemDecorationsForChild(view2, gridLayoutManager.f251h);
            gridLayoutManager.H(view2, iJ, z);
            int iC = gridLayoutManager.mOrientationHelper.c(view2);
            if (iC > i11) {
                i11 = iC;
            }
            float fD = (gridLayoutManager.mOrientationHelper.d(view2) * 1.0f) / ((LayoutParams) view2.getLayoutParams()).f;
            if (fD > f) {
                f = fD;
            }
        }
        if (z2) {
            gridLayoutManager.B(Math.max(Math.round(f * gridLayoutManager.b), i7));
            i11 = 0;
            for (int i13 = 0; i13 < i8; i13++) {
                View view3 = gridLayoutManager.d[i13];
                gridLayoutManager.H(view3, 1073741824, true);
                int iC2 = gridLayoutManager.mOrientationHelper.c(view3);
                if (iC2 > i11) {
                    i11 = iC2;
                }
            }
        }
        for (int i14 = 0; i14 < i8; i14++) {
            View view4 = gridLayoutManager.d[i14];
            if (gridLayoutManager.mOrientationHelper.c(view4) != i11) {
                LayoutParams layoutParams2 = (LayoutParams) view4.getLayoutParams();
                Rect rect = layoutParams2.b;
                int i15 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                int i16 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                int iD2 = gridLayoutManager.D(layoutParams2.e, layoutParams2.f);
                if (gridLayoutManager.mOrientation == 1) {
                    childMeasureSpec2 = v.getChildMeasureSpec(iD2, 1073741824, i16, ((ViewGroup.MarginLayoutParams) layoutParams2).width, false);
                    childMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11 - i15, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11 - i16, 1073741824);
                    childMeasureSpec = v.getChildMeasureSpec(iD2, 1073741824, i15, ((ViewGroup.MarginLayoutParams) layoutParams2).height, false);
                    childMeasureSpec2 = iMakeMeasureSpec;
                }
                if (gridLayoutManager.shouldReMeasureChild(view4, childMeasureSpec2, childMeasureSpec, (RecyclerView.LayoutParams) view4.getLayoutParams())) {
                    view4.measure(childMeasureSpec2, childMeasureSpec);
                }
            }
        }
        int i17 = 0;
        ct5Var.a = i11;
        int i18 = gridLayoutManager.mOrientation;
        int i19 = jVar.f;
        int iD3 = jVar.b;
        if (i18 != 1) {
            if (i19 == -1) {
                i5 = iD3 - i11;
                paddingLeft = iD3;
            } else {
                paddingLeft = iD3 + i11;
                i5 = iD3;
            }
            paddingTop = 0;
            iD3 = 0;
        } else if (i19 == -1) {
            paddingTop = iD3 - i11;
            i5 = 0;
            paddingLeft = 0;
        } else {
            paddingTop = iD3;
            paddingLeft = 0;
            iD3 += i11;
            i5 = 0;
        }
        while (true) {
            View[] viewArr = gridLayoutManager.d;
            if (i17 >= i8) {
                Arrays.fill(viewArr, (Object) null);
                return;
            }
            int iD4 = i5;
            View view5 = viewArr[i17];
            LayoutParams layoutParams3 = (LayoutParams) view5.getLayoutParams();
            if (gridLayoutManager.mOrientation == 1) {
                if (gridLayoutManager.isLayoutRTL()) {
                    paddingLeft = gridLayoutManager.getPaddingLeft() + gridLayoutManager.c[gridLayoutManager.b - layoutParams3.e];
                    iD4 = paddingLeft - gridLayoutManager.mOrientationHelper.d(view5);
                } else {
                    paddingLeft2 = gridLayoutManager.getPaddingLeft() + gridLayoutManager.c[layoutParams3.e];
                    iD = gridLayoutManager.mOrientationHelper.d(view5) + paddingLeft2;
                }
                int i20 = iD3;
                gridLayoutManager.layoutDecoratedWithMargins(view5, paddingLeft2, paddingTop, iD, i20);
                i5 = paddingLeft2;
                paddingLeft = iD;
                iD3 = i20;
                if (layoutParams3.isItemRemoved() || layoutParams3.isItemChanged()) {
                    ct5Var.c = true;
                }
                ct5Var.d = view5.hasFocusable() | ct5Var.d;
                i17++;
                gridLayoutManager = this;
            } else {
                paddingTop = gridLayoutManager.getPaddingTop() + gridLayoutManager.c[layoutParams3.e];
                iD3 = gridLayoutManager.mOrientationHelper.d(view5) + paddingTop;
            }
            iD = paddingLeft;
            paddingLeft2 = iD4;
            int i21 = iD3;
            gridLayoutManager.layoutDecoratedWithMargins(view5, paddingLeft2, paddingTop, iD, i21);
            i5 = paddingLeft2;
            paddingLeft = iD;
            iD3 = i21;
            if (layoutParams3.isItemRemoved()) {
                ct5Var.c = true;
            } else {
                ct5Var.c = true;
            }
            ct5Var.d = view5.hasFocusable() | ct5Var.d;
            i17++;
            gridLayoutManager = this;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void onAnchorReady(w wVar, wp8 wp8Var, i iVar, int i2) {
        super.onAnchorReady(wVar, wp8Var, iVar, i2);
        J();
        if (wp8Var.b() > 0 && !wp8Var.g) {
            boolean z = i2 == 1;
            int iF = F(iVar.b, wVar, wp8Var);
            if (z) {
                while (iF > 0) {
                    int i3 = iVar.b;
                    if (i3 <= 0) {
                        break;
                    }
                    int i4 = i3 - 1;
                    iVar.b = i4;
                    iF = F(i4, wVar, wp8Var);
                }
            } else {
                int iB = wp8Var.b() - 1;
                int i5 = iVar.b;
                while (i5 < iB) {
                    int i6 = i5 + 1;
                    int iF2 = F(i6, wVar, wp8Var);
                    if (iF2 <= iF) {
                        break;
                    }
                    i5 = i6;
                    iF = iF2;
                }
                iVar.b = i5;
            }
        }
        C();
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:73:0x0110  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d3, code lost:
    
        if (r13 == (r2 > r15)) goto L47;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View onFocusSearchFailed(android.view.View r24, int r25, androidx.recyclerview.widget.w r26, defpackage.wp8 r27) {
        /*
            Method dump skipped, instruction units count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.w, wp8):android.view.View");
    }

    @Override // androidx.recyclerview.widget.v
    public final void onInitializeAccessibilityNodeInfo(w wVar, wp8 wp8Var, l4 l4Var) {
        super.onInitializeAccessibilityNodeInfo(wVar, wp8Var, l4Var);
        l4Var.q(GridView.class.getName());
    }

    @Override // androidx.recyclerview.widget.v
    public final void onInitializeAccessibilityNodeInfoForItem(w wVar, wp8 wp8Var, View view, l4 l4Var) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof LayoutParams)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, l4Var);
            return;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        int iE = E(layoutParams2.getViewLayoutPosition(), wVar, wp8Var);
        int i2 = this.mOrientation;
        int i3 = layoutParams2.e;
        int i4 = layoutParams2.f;
        if (i2 == 0) {
            l4Var.t(k4.a(i3, i4, iE, 1, false, false));
        } else {
            l4Var.t(k4.a(iE, 1, i3, i4, false, false));
        }
    }

    @Override // androidx.recyclerview.widget.v
    public final void onItemsAdded(RecyclerView recyclerView, int i2, int i3) {
        this.g.r();
        ((SparseIntArray) this.g.b).clear();
    }

    @Override // androidx.recyclerview.widget.v
    public final void onItemsChanged(RecyclerView recyclerView) {
        this.g.r();
        ((SparseIntArray) this.g.b).clear();
    }

    @Override // androidx.recyclerview.widget.v
    public final void onItemsMoved(RecyclerView recyclerView, int i2, int i3, int i4) {
        this.g.r();
        ((SparseIntArray) this.g.b).clear();
    }

    @Override // androidx.recyclerview.widget.v
    public final void onItemsRemoved(RecyclerView recyclerView, int i2, int i3) {
        this.g.r();
        ((SparseIntArray) this.g.b).clear();
    }

    @Override // androidx.recyclerview.widget.v
    public final void onItemsUpdated(RecyclerView recyclerView, int i2, int i3, Object obj) {
        this.g.r();
        ((SparseIntArray) this.g.b).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public void onLayoutChildren(w wVar, wp8 wp8Var) {
        boolean z = wp8Var.g;
        SparseIntArray sparseIntArray = this.f;
        SparseIntArray sparseIntArray2 = this.e;
        if (z) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i2).getLayoutParams();
                int viewLayoutPosition = layoutParams.getViewLayoutPosition();
                sparseIntArray2.put(viewLayoutPosition, layoutParams.f);
                sparseIntArray.put(viewLayoutPosition, layoutParams.e);
            }
        }
        super.onLayoutChildren(wVar, wp8Var);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final void onLayoutCompleted(wp8 wp8Var) {
        super.onLayoutCompleted(wp8Var);
        this.a = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public int scrollHorizontallyBy(int i2, w wVar, wp8 wp8Var) {
        J();
        C();
        return super.scrollHorizontallyBy(i2, wVar, wp8Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public int scrollVerticallyBy(int i2, w wVar, wp8 wp8Var) {
        J();
        C();
        return super.scrollVerticallyBy(i2, wVar, wp8Var);
    }

    @Override // androidx.recyclerview.widget.v
    public final void setMeasuredDimension(Rect rect, int i2, int i3) {
        int iChooseSize;
        int iChooseSize2;
        if (this.c == null) {
            super.setMeasuredDimension(rect, i2, i3);
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.mOrientation == 1) {
            iChooseSize2 = v.chooseSize(i3, rect.height() + paddingBottom, getMinimumHeight());
            int[] iArr = this.c;
            iChooseSize = v.chooseSize(i2, iArr[iArr.length - 1] + paddingRight, getMinimumWidth());
        } else {
            iChooseSize = v.chooseSize(i2, rect.width() + paddingRight, getMinimumWidth());
            int[] iArr2 = this.c;
            iChooseSize2 = v.chooseSize(i3, iArr2[iArr2.length - 1] + paddingBottom, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void setStackFromEnd(boolean z) {
        if (z) {
            zg0.v("GridLayoutManager does not support stack from end. Consider using reverse layout");
        } else {
            super.setStackFromEnd(false);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && !this.a;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class LayoutParams extends RecyclerView.LayoutParams {
        public int e;
        public int f;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.e = -1;
            this.f = 0;
        }

        public LayoutParams(int i2, int i3) {
            super(i2, i3);
            this.e = -1;
            this.f = 0;
        }
    }

    @Override // androidx.recyclerview.widget.v
    public final RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    public GridLayoutManager(Context context, int i2) {
        super(context);
        this.a = false;
        this.b = -1;
        this.e = new SparseIntArray();
        this.f = new SparseIntArray();
        this.g = new yb4(5, false);
        this.f251h = new Rect();
        I(i2);
    }

    public GridLayoutManager(Context context, int i2, int i3) {
        super(context, 1, false);
        this.a = false;
        this.b = -1;
        this.e = new SparseIntArray();
        this.f = new SparseIntArray();
        this.g = new yb4(5, false);
        this.f251h = new Rect();
        I(i2);
    }
}
