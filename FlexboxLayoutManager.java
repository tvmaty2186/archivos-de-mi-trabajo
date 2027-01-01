package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$LayoutManager$Properties;
import androidx.recyclerview.widget.l;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.n;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import androidx.recyclerview.widget.w;
import defpackage.cq3;
import defpackage.ec2;
import defpackage.eq3;
import defpackage.fq3;
import defpackage.sh7;
import defpackage.v10;
import defpackage.vp8;
import defpackage.wp8;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class FlexboxLayoutManager extends v implements cq3, vp8 {
    public static final Rect y = new Rect();
    public int a;
    public int b;
    public int c;
    public boolean e;
    public boolean f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public w f989i;
    public wp8 j;
    public fq3 k;
    public sh7 m;
    public sh7 n;
    public SavedState o;
    public final Context u;
    public View v;
    public final int d = -1;
    public List g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f988h = new b(this);
    public final eq3 l = new eq3(this);
    public int p = -1;
    public int q = Integer.MIN_VALUE;
    public int r = Integer.MIN_VALUE;
    public int s = Integer.MIN_VALUE;
    public final SparseArray t = new SparseArray();
    public int w = -1;
    public final ec2 x = new ec2();

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i2, int i3) {
        RecyclerView$LayoutManager$Properties properties = v.getProperties(context, attributeSet, i2, i3);
        int i4 = properties.orientation;
        if (i4 != 0) {
            if (i4 == 1) {
                if (properties.reverseLayout) {
                    F(3);
                } else {
                    F(2);
                }
            }
        } else if (properties.reverseLayout) {
            F(1);
        } else {
            F(0);
        }
        G(1);
        E(4);
        setAutoMeasureEnabled(true);
        this.u = context;
    }

    public static boolean l(int i2, int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (i4 > 0 && i2 != i4) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i2;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i2;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:76:0x01e3  */
    public final int A(int i2, w wVar, wp8 wp8Var) {
        int i3;
        if (getChildCount() != 0 && i2 != 0) {
            q();
            this.k.f2785i = true;
            boolean z = !j() && this.e;
            int i4 = (!z ? i2 > 0 : i2 < 0) ? -1 : 1;
            int iAbs = Math.abs(i2);
            this.k.f2784h = i4;
            boolean zJ = j();
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
            boolean z2 = !zJ && this.e;
            b bVar = this.f988h;
            if (i4 == 1) {
                View childAt = getChildAt(getChildCount() - 1);
                this.k.e = this.m.b(childAt);
                int position = getPosition(childAt);
                View viewV = v(childAt, (a) this.g.get(bVar.c[position]));
                fq3 fq3Var = this.k;
                fq3Var.getClass();
                int i5 = position + 1;
                fq3Var.d = i5;
                int[] iArr = bVar.c;
                if (iArr.length <= i5) {
                    fq3Var.c = -1;
                } else {
                    fq3Var.c = iArr[i5];
                }
                sh7 sh7Var = this.m;
                if (z2) {
                    fq3Var.e = sh7Var.e(viewV);
                    this.k.f = this.m.k() + (-this.m.e(viewV));
                    fq3 fq3Var2 = this.k;
                    int i6 = fq3Var2.f;
                    if (i6 < 0) {
                        i6 = 0;
                    }
                    fq3Var2.f = i6;
                } else {
                    fq3Var.e = sh7Var.b(viewV);
                    this.k.f = this.m.b(viewV) - this.m.g();
                }
                int i7 = this.k.c;
                if ((i7 == -1 || i7 > this.g.size() - 1) && this.k.d <= this.j.b()) {
                    fq3 fq3Var3 = this.k;
                    int i8 = iAbs - fq3Var3.f;
                    ec2 ec2Var = this.x;
                    ec2Var.a = null;
                    ec2Var.b = 0;
                    if (i8 > 0) {
                        b bVar2 = this.f988h;
                        if (zJ) {
                            bVar2.b(ec2Var, iMakeMeasureSpec, iMakeMeasureSpec2, i8, fq3Var3.d, -1, this.g);
                        } else {
                            bVar2.b(ec2Var, iMakeMeasureSpec2, iMakeMeasureSpec, i8, fq3Var3.d, -1, this.g);
                            iMakeMeasureSpec2 = iMakeMeasureSpec2;
                            iMakeMeasureSpec = iMakeMeasureSpec;
                        }
                        bVar.h(iMakeMeasureSpec, iMakeMeasureSpec2, this.k.d);
                        bVar.u(this.k.d);
                    }
                }
            } else {
                View childAt2 = getChildAt(0);
                this.k.e = this.m.e(childAt2);
                int position2 = getPosition(childAt2);
                View viewT = t(childAt2, (a) this.g.get(bVar.c[position2]));
                fq3 fq3Var4 = this.k;
                fq3Var4.getClass();
                int i9 = bVar.c[position2];
                if (i9 == -1) {
                    i9 = 0;
                }
                if (i9 > 0) {
                    this.k.d = position2 - ((a) this.g.get(i9 - 1)).f990h;
                } else {
                    fq3Var4.d = -1;
                }
                fq3 fq3Var5 = this.k;
                fq3Var5.c = i9 > 0 ? i9 - 1 : 0;
                sh7 sh7Var2 = this.m;
                if (z2) {
                    fq3Var5.e = sh7Var2.b(viewT);
                    this.k.f = this.m.b(viewT) - this.m.g();
                    fq3 fq3Var6 = this.k;
                    int i10 = fq3Var6.f;
                    if (i10 < 0) {
                        i10 = 0;
                    }
                    fq3Var6.f = i10;
                } else {
                    fq3Var5.e = sh7Var2.e(viewT);
                    this.k.f = this.m.k() + (-this.m.e(viewT));
                }
            }
            fq3 fq3Var7 = this.k;
            int i11 = fq3Var7.f;
            fq3Var7.a = iAbs - i11;
            int iR = r(wVar, wp8Var, fq3Var7) + i11;
            if (iR >= 0) {
                if (z) {
                    if (iAbs > iR) {
                        i3 = (-i4) * iR;
                    } else {
                        i3 = i2;
                    }
                } else if (iAbs > iR) {
                    i3 = i4 * iR;
                } else {
                    i3 = i2;
                }
                this.m.p(-i3);
                this.k.g = i3;
                return i3;
            }
        }
        return 0;
    }

    public final int B(int i2) {
        if (getChildCount() == 0 || i2 == 0) {
            return 0;
        }
        q();
        boolean zJ = j();
        View view = this.v;
        int width = zJ ? view.getWidth() : view.getHeight();
        int width2 = zJ ? getWidth() : getHeight();
        int layoutDirection = getLayoutDirection();
        eq3 eq3Var = this.l;
        if (layoutDirection == 1) {
            int iAbs = Math.abs(i2);
            if (i2 < 0) {
                return -Math.min((width2 + eq3Var.d) - width, iAbs);
            }
            int i3 = eq3Var.d;
            if (i3 + i2 > 0) {
                return -i3;
            }
        } else {
            if (i2 > 0) {
                return Math.min((width2 - eq3Var.d) - width, i2);
            }
            int i4 = eq3Var.d;
            if (i4 + i2 < 0) {
                return -i4;
            }
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0065  */
    /* JADX WARN: Code duplicated, block: B:28:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0071  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00df  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:67:0x006f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00fb A[EDGE_INSN: B:75:0x00fb->B:79:? BREAK  A[LOOP:2: B:43:0x00ad->B:59:0x00f7], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00f7 A[SYNTHETIC] */
    public final void C(w wVar, fq3 fq3Var) {
        int childCount;
        if (fq3Var.f2785i) {
            int i2 = fq3Var.f2784h;
            int i3 = fq3Var.f;
            b bVar = this.f988h;
            int i4 = -1;
            if (i2 != -1) {
                if (i3 >= 0 && (childCount = getChildCount()) != 0) {
                    int i5 = 0;
                    int i6 = bVar.c[getPosition(getChildAt(0))];
                    if (i6 == -1) {
                        return;
                    }
                    a aVar = (a) this.g.get(i6);
                    while (true) {
                        if (i5 < childCount) {
                            View childAt = getChildAt(i5);
                            int i7 = fq3Var.f;
                            if (j() || !this.e) {
                                if (this.m.b(childAt) <= i7) {
                                    if (aVar.p != getPosition(childAt)) {
                                        if (i6 >= this.g.size() - 1) {
                                            break;
                                        }
                                        i6 += fq3Var.f2784h;
                                        aVar = (a) this.g.get(i6);
                                        i4 = i5;
                                    }
                                    i5++;
                                }
                            } else if (this.m.f() - this.m.e(childAt) <= i7) {
                                if (aVar.p != getPosition(childAt)) {
                                    if (i6 >= this.g.size() - 1) {
                                        break;
                                        break;
                                    } else {
                                        i6 += fq3Var.f2784h;
                                        aVar = (a) this.g.get(i6);
                                        i4 = i5;
                                    }
                                }
                                i5++;
                            }
                        }
                        i5 = i4;
                        break;
                    }
                    while (i5 >= 0) {
                        removeAndRecycleViewAt(i5, wVar);
                        i5--;
                    }
                    return;
                }
                return;
            }
            if (i3 < 0) {
                return;
            }
            this.m.f();
            int childCount2 = getChildCount();
            if (childCount2 == 0) {
                return;
            }
            int i8 = childCount2 - 1;
            int i9 = bVar.c[getPosition(getChildAt(i8))];
            if (i9 == -1) {
                return;
            }
            a aVar2 = (a) this.g.get(i9);
            for (int i10 = i8; i10 >= 0; i10--) {
                View childAt2 = getChildAt(i10);
                int i11 = fq3Var.f;
                if (!j() && this.e) {
                    if (this.m.b(childAt2) > i11) {
                        break;
                    }
                    if (aVar2.o != getPosition(childAt2)) {
                        if (i9 <= 0) {
                            childCount2 = i10;
                            break;
                        } else {
                            i9 += fq3Var.f2784h;
                            aVar2 = (a) this.g.get(i9);
                            childCount2 = i10;
                        }
                    }
                } else {
                    if (this.m.e(childAt2) < this.m.f() - i11) {
                        break;
                    }
                    if (aVar2.o != getPosition(childAt2)) {
                        if (i9 <= 0) {
                            childCount2 = i10;
                            break;
                        } else {
                            i9 += fq3Var.f2784h;
                            aVar2 = (a) this.g.get(i9);
                            childCount2 = i10;
                        }
                    }
                }
            }
            while (i8 >= childCount2) {
                removeAndRecycleViewAt(i8, wVar);
                i8--;
            }
        }
    }

    public final void D() {
        int heightMode = j() ? getHeightMode() : getWidthMode();
        this.k.b = heightMode == 0 || heightMode == Integer.MIN_VALUE;
    }

    public final void E(int i2) {
        int i3 = this.c;
        if (i3 != i2) {
            if (i3 == 4 || i2 == 4) {
                removeAllViews();
                this.g.clear();
                eq3 eq3Var = this.l;
                eq3.b(eq3Var);
                eq3Var.d = 0;
            }
            this.c = i2;
            requestLayout();
        }
    }

    public final void F(int i2) {
        if (this.a != i2) {
            removeAllViews();
            this.a = i2;
            this.m = null;
            this.n = null;
            this.g.clear();
            eq3 eq3Var = this.l;
            eq3.b(eq3Var);
            eq3Var.d = 0;
            requestLayout();
        }
    }

    public final void G(int i2) {
        int i3 = this.b;
        if (i3 != 1) {
            if (i3 == 0) {
                removeAllViews();
                this.g.clear();
                eq3 eq3Var = this.l;
                eq3.b(eq3Var);
                eq3Var.d = 0;
            }
            this.b = 1;
            this.m = null;
            this.n = null;
            requestLayout();
        }
    }

    public final boolean H(View view, int i2, int i3, LayoutParams layoutParams) {
        return (!view.isLayoutRequested() && isMeasurementCacheEnabled() && l(view.getWidth(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).width) && l(view.getHeight(), i3, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
    }

    public final void I(int i2) {
        View viewW = w(getChildCount() - 1, -1);
        if (i2 >= (viewW != null ? getPosition(viewW) : -1)) {
            return;
        }
        int childCount = getChildCount();
        b bVar = this.f988h;
        bVar.j(childCount);
        bVar.k(childCount);
        bVar.i(childCount);
        if (i2 >= bVar.c.length) {
            return;
        }
        this.w = i2;
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        this.p = getPosition(childAt);
        if (j() || !this.e) {
            this.q = this.m.e(childAt) - this.m.k();
        } else {
            this.q = this.m.h() + this.m.b(childAt);
        }
    }

    public final void J(eq3 eq3Var, boolean z, boolean z2) {
        int i2;
        if (z2) {
            D();
        } else {
            this.k.b = false;
        }
        if (j() || !this.e) {
            this.k.a = this.m.g() - eq3Var.c;
        } else {
            this.k.a = eq3Var.c - getPaddingRight();
        }
        fq3 fq3Var = this.k;
        fq3Var.d = eq3Var.a;
        fq3Var.f2784h = 1;
        fq3Var.e = eq3Var.c;
        fq3Var.f = Integer.MIN_VALUE;
        fq3Var.c = eq3Var.b;
        if (!z || this.g.size() <= 1 || (i2 = eq3Var.b) < 0 || i2 >= this.g.size() - 1) {
            return;
        }
        a aVar = (a) this.g.get(eq3Var.b);
        fq3 fq3Var2 = this.k;
        fq3Var2.c++;
        fq3Var2.d += aVar.f990h;
    }

    public final void K(eq3 eq3Var, boolean z, boolean z2) {
        if (z2) {
            D();
        } else {
            this.k.b = false;
        }
        if (j() || !this.e) {
            this.k.a = eq3Var.c - this.m.k();
        } else {
            this.k.a = (this.v.getWidth() - eq3Var.c) - this.m.k();
        }
        fq3 fq3Var = this.k;
        fq3Var.d = eq3Var.a;
        fq3Var.f2784h = -1;
        fq3Var.e = eq3Var.c;
        fq3Var.f = Integer.MIN_VALUE;
        int i2 = eq3Var.b;
        fq3Var.c = i2;
        if (!z || i2 <= 0) {
            return;
        }
        int size = this.g.size();
        int i3 = eq3Var.b;
        if (size > i3) {
            a aVar = (a) this.g.get(i3);
            fq3 fq3Var2 = this.k;
            fq3Var2.c--;
            fq3Var2.d -= aVar.f990h;
        }
    }

    @Override // defpackage.cq3
    public final void a(View view, int i2, int i3, a aVar) {
        calculateItemDecorationsForChild(view, y);
        if (j()) {
            int rightDecorationWidth = getRightDecorationWidth(view) + getLeftDecorationWidth(view);
            aVar.e += rightDecorationWidth;
            aVar.f += rightDecorationWidth;
            return;
        }
        int bottomDecorationHeight = getBottomDecorationHeight(view) + getTopDecorationHeight(view);
        aVar.e += bottomDecorationHeight;
        aVar.f += bottomDecorationHeight;
    }

    @Override // defpackage.cq3
    public final View b(int i2) {
        View view = (View) this.t.get(i2);
        return view != null ? view : this.f989i.e(i2);
    }

    @Override // defpackage.cq3
    public final int c(int i2, int i3, int i4) {
        return v.getChildMeasureSpec(getHeight(), getHeightMode(), i3, i4, canScrollVertically());
    }

    @Override // androidx.recyclerview.widget.v
    public final boolean canScrollHorizontally() {
        if (this.b == 0) {
            return j();
        }
        if (!j()) {
            return true;
        }
        int width = getWidth();
        View view = this.v;
        return width > (view != null ? view.getWidth() : 0);
    }

    @Override // androidx.recyclerview.widget.v
    public final boolean canScrollVertically() {
        if (this.b == 0) {
            return !j();
        }
        if (!j()) {
            int height = getHeight();
            View view = this.v;
            if (height <= (view != null ? view.getHeight() : 0)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.v
    public final boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.v
    public final int computeHorizontalScrollExtent(wp8 wp8Var) {
        return n(wp8Var);
    }

    @Override // androidx.recyclerview.widget.v
    public final int computeHorizontalScrollOffset(wp8 wp8Var) {
        return o(wp8Var);
    }

    @Override // androidx.recyclerview.widget.v
    public final int computeHorizontalScrollRange(wp8 wp8Var) {
        return p(wp8Var);
    }

    @Override // defpackage.vp8
    public final PointF computeScrollVectorForPosition(int i2) {
        if (getChildCount() == 0) {
            return null;
        }
        int i3 = i2 < getPosition(getChildAt(0)) ? -1 : 1;
        return j() ? new PointF(0.0f, i3) : new PointF(i3, 0.0f);
    }

    @Override // androidx.recyclerview.widget.v
    public final int computeVerticalScrollExtent(wp8 wp8Var) {
        return n(wp8Var);
    }

    @Override // androidx.recyclerview.widget.v
    public final int computeVerticalScrollOffset(wp8 wp8Var) {
        return o(wp8Var);
    }

    @Override // androidx.recyclerview.widget.v
    public final int computeVerticalScrollRange(wp8 wp8Var) {
        return p(wp8Var);
    }

    @Override // defpackage.cq3
    public final int d(View view) {
        int leftDecorationWidth;
        int rightDecorationWidth;
        if (j()) {
            leftDecorationWidth = getTopDecorationHeight(view);
            rightDecorationWidth = getBottomDecorationHeight(view);
        } else {
            leftDecorationWidth = getLeftDecorationWidth(view);
            rightDecorationWidth = getRightDecorationWidth(view);
        }
        return rightDecorationWidth + leftDecorationWidth;
    }

    @Override // defpackage.cq3
    public final View e(int i2) {
        return b(i2);
    }

    @Override // defpackage.cq3
    public final int f(View view, int i2, int i3) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        if (j()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        return bottomDecorationHeight + topDecorationHeight;
    }

    @Override // defpackage.cq3
    public final int g(int i2, int i3, int i4) {
        return v.getChildMeasureSpec(getWidth(), getWidthMode(), i3, i4, canScrollHorizontally());
    }

    @Override // androidx.recyclerview.widget.v
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.v
    public final RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // defpackage.cq3
    public final int getAlignContent() {
        return 5;
    }

    @Override // defpackage.cq3
    public final int getAlignItems() {
        return this.c;
    }

    @Override // defpackage.cq3
    public final int getFlexDirection() {
        return this.a;
    }

    @Override // defpackage.cq3
    public final int getFlexItemCount() {
        return this.j.b();
    }

    @Override // defpackage.cq3
    public final List getFlexLinesInternal() {
        return this.g;
    }

    @Override // defpackage.cq3
    public final int getFlexWrap() {
        return this.b;
    }

    @Override // defpackage.cq3
    public final int getLargestMainSize() {
        if (this.g.size() == 0) {
            return 0;
        }
        int size = this.g.size();
        int iMax = Integer.MIN_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            iMax = Math.max(iMax, ((a) this.g.get(i2)).e);
        }
        return iMax;
    }

    @Override // defpackage.cq3
    public final int getMaxLine() {
        return this.d;
    }

    @Override // defpackage.cq3
    public final int getSumOfCrossSize() {
        int size = this.g.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += ((a) this.g.get(i3)).g;
        }
        return i2;
    }

    @Override // defpackage.cq3
    public final void i(int i2, View view) {
        this.t.put(i2, view);
    }

    @Override // defpackage.cq3
    public final boolean j() {
        int i2 = this.a;
        return i2 == 0 || i2 == 1;
    }

    public final int n(wp8 wp8Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        int iB = wp8Var.b();
        q();
        View viewS = s(iB);
        View viewU = u(iB);
        if (wp8Var.b() == 0 || viewS == null || viewU == null) {
            return 0;
        }
        return Math.min(this.m.l(), this.m.b(viewU) - this.m.e(viewS));
    }

    public final int o(wp8 wp8Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        int iB = wp8Var.b();
        View viewS = s(iB);
        View viewU = u(iB);
        if (wp8Var.b() == 0 || viewS == null || viewU == null) {
            return 0;
        }
        int position = getPosition(viewS);
        int position2 = getPosition(viewU);
        int iAbs = Math.abs(this.m.b(viewU) - this.m.e(viewS));
        int[] iArr = this.f988h.c;
        int i2 = iArr[position];
        if (i2 == 0 || i2 == -1) {
            return 0;
        }
        return Math.round((i2 * (iAbs / ((iArr[position2] - i2) + 1))) + (this.m.k() - this.m.e(viewS)));
    }

    @Override // androidx.recyclerview.widget.v
    public final void onAdapterChanged(q qVar, q qVar2) {
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.v
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.v = (View) recyclerView.getParent();
    }

    @Override // androidx.recyclerview.widget.v
    public final void onDetachedFromWindow(RecyclerView recyclerView, w wVar) {
        onDetachedFromWindow(recyclerView);
    }

    @Override // androidx.recyclerview.widget.v
    public final void onItemsAdded(RecyclerView recyclerView, int i2, int i3) {
        super.onItemsAdded(recyclerView, i2, i3);
        I(i2);
    }

    @Override // androidx.recyclerview.widget.v
    public final void onItemsMoved(RecyclerView recyclerView, int i2, int i3, int i4) {
        super.onItemsMoved(recyclerView, i2, i3, i4);
        I(Math.min(i2, i3));
    }

    @Override // androidx.recyclerview.widget.v
    public final void onItemsRemoved(RecyclerView recyclerView, int i2, int i3) {
        super.onItemsRemoved(recyclerView, i2, i3);
        I(i2);
    }

    @Override // androidx.recyclerview.widget.v
    public final void onItemsUpdated(RecyclerView recyclerView, int i2, int i3, Object obj) {
        super.onItemsUpdated(recyclerView, i2, i3, obj);
        I(i2);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01af  */
    /* JADX WARN: Code duplicated, block: B:110:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:111:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:113:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:115:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:116:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:125:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:127:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:128:0x0202  */
    /* JADX WARN: Code duplicated, block: B:132:0x0217  */
    /* JADX WARN: Code duplicated, block: B:136:0x021d  */
    /* JADX WARN: Code duplicated, block: B:139:0x022a  */
    /* JADX WARN: Code duplicated, block: B:140:0x0237  */
    @Override // androidx.recyclerview.widget.v
    public final void onLayoutChildren(w wVar, wp8 wp8Var) {
        View viewS;
        FlexboxLayoutManager flexboxLayoutManager;
        sh7 sh7Var;
        int position;
        int i2;
        int size;
        int i3;
        int i4;
        boolean z;
        int i5;
        boolean z2;
        int i6;
        int i7;
        this.f989i = wVar;
        this.j = wp8Var;
        int iB = wp8Var.b();
        if (iB == 0 && wp8Var.g) {
            return;
        }
        int layoutDirection = getLayoutDirection();
        int i8 = this.a;
        if (i8 == 0) {
            this.e = layoutDirection == 1;
            this.f = this.b == 2;
        } else if (i8 == 1) {
            this.e = layoutDirection != 1;
            this.f = this.b == 2;
        } else if (i8 == 2) {
            boolean z3 = layoutDirection == 1;
            this.e = z3;
            if (this.b == 2) {
                this.e = !z3;
            }
            this.f = false;
        } else if (i8 != 3) {
            this.e = false;
            this.f = false;
        } else {
            boolean z4 = layoutDirection == 1;
            this.e = z4;
            if (this.b == 2) {
                this.e = !z4;
            }
            this.f = true;
        }
        q();
        if (this.k == null) {
            fq3 fq3Var = new fq3();
            fq3Var.f2784h = 1;
            this.k = fq3Var;
        }
        b bVar = this.f988h;
        bVar.j(iB);
        bVar.k(iB);
        bVar.i(iB);
        this.k.f2785i = false;
        SavedState savedState = this.o;
        if (savedState != null && savedState.hasValidAnchor(iB)) {
            this.p = this.o.mAnchorPosition;
        }
        eq3 eq3Var = this.l;
        if (!eq3Var.f || this.p != -1 || this.o != null) {
            eq3.b(eq3Var);
            SavedState savedState2 = this.o;
            if (wp8Var.g || (i4 = this.p) == -1) {
                if (getChildCount() != 0) {
                    if (eq3Var.e) {
                        viewS = u(wp8Var.b());
                    } else {
                        viewS = s(wp8Var.b());
                    }
                    if (viewS != null) {
                        flexboxLayoutManager = eq3Var.f2709h;
                        if (flexboxLayoutManager.b == 0) {
                            sh7Var = flexboxLayoutManager.n;
                        } else {
                            sh7Var = flexboxLayoutManager.m;
                        }
                        if (flexboxLayoutManager.j() && flexboxLayoutManager.e) {
                            if (eq3Var.e) {
                                eq3Var.c = sh7Var.m() + sh7Var.e(viewS);
                            } else {
                                eq3Var.c = sh7Var.b(viewS);
                            }
                        } else if (eq3Var.e) {
                            eq3Var.c = sh7Var.m() + sh7Var.b(viewS);
                        } else {
                            eq3Var.c = sh7Var.e(viewS);
                        }
                        position = flexboxLayoutManager.getPosition(viewS);
                        eq3Var.a = position;
                        eq3Var.g = false;
                        int[] iArr = flexboxLayoutManager.f988h.c;
                        if (position == -1) {
                            position = 0;
                        }
                        i2 = iArr[position];
                        if (i2 == -1) {
                            i2 = 0;
                        }
                        eq3Var.b = i2;
                        size = flexboxLayoutManager.g.size();
                        i3 = eq3Var.b;
                        if (size > i3) {
                            eq3Var.a = ((a) flexboxLayoutManager.g.get(i3)).o;
                        }
                    } else {
                        eq3.a(eq3Var);
                        eq3Var.a = 0;
                        eq3Var.b = 0;
                    }
                } else {
                    eq3.a(eq3Var);
                    eq3Var.a = 0;
                    eq3Var.b = 0;
                }
            } else if (i4 < 0 || i4 >= wp8Var.b()) {
                this.p = -1;
                this.q = Integer.MIN_VALUE;
                if (getChildCount() != 0) {
                    if (eq3Var.e) {
                        viewS = u(wp8Var.b());
                    } else {
                        viewS = s(wp8Var.b());
                    }
                    if (viewS != null) {
                        flexboxLayoutManager = eq3Var.f2709h;
                        if (flexboxLayoutManager.b == 0) {
                            sh7Var = flexboxLayoutManager.n;
                        } else {
                            sh7Var = flexboxLayoutManager.m;
                        }
                        if (flexboxLayoutManager.j()) {
                            if (eq3Var.e) {
                                eq3Var.c = sh7Var.m() + sh7Var.b(viewS);
                            } else {
                                eq3Var.c = sh7Var.e(viewS);
                            }
                        } else if (eq3Var.e) {
                            eq3Var.c = sh7Var.m() + sh7Var.b(viewS);
                        } else {
                            eq3Var.c = sh7Var.e(viewS);
                        }
                        position = flexboxLayoutManager.getPosition(viewS);
                        eq3Var.a = position;
                        eq3Var.g = false;
                        int[] iArr2 = flexboxLayoutManager.f988h.c;
                        if (position == -1) {
                            position = 0;
                        }
                        i2 = iArr2[position];
                        if (i2 == -1) {
                            i2 = 0;
                        }
                        eq3Var.b = i2;
                        size = flexboxLayoutManager.g.size();
                        i3 = eq3Var.b;
                        if (size > i3) {
                            eq3Var.a = ((a) flexboxLayoutManager.g.get(i3)).o;
                        }
                    } else {
                        eq3.a(eq3Var);
                        eq3Var.a = 0;
                        eq3Var.b = 0;
                    }
                } else {
                    eq3.a(eq3Var);
                    eq3Var.a = 0;
                    eq3Var.b = 0;
                }
            } else {
                int i9 = this.p;
                eq3Var.a = i9;
                eq3Var.b = bVar.c[i9];
                SavedState savedState3 = this.o;
                if (savedState3 != null && savedState3.hasValidAnchor(wp8Var.b())) {
                    eq3Var.c = this.m.k() + savedState2.mAnchorOffset;
                    eq3Var.g = true;
                    eq3Var.b = -1;
                } else if (this.q == Integer.MIN_VALUE) {
                    View viewFindViewByPosition = findViewByPosition(this.p);
                    if (viewFindViewByPosition == null) {
                        if (getChildCount() > 0) {
                            eq3Var.e = this.p < getPosition(getChildAt(0));
                        }
                        eq3.a(eq3Var);
                    } else if (this.m.c(viewFindViewByPosition) > this.m.l()) {
                        eq3.a(eq3Var);
                    } else {
                        int iE = this.m.e(viewFindViewByPosition) - this.m.k();
                        sh7 sh7Var2 = this.m;
                        if (iE < 0) {
                            eq3Var.c = sh7Var2.k();
                            eq3Var.e = false;
                        } else if (sh7Var2.g() - this.m.b(viewFindViewByPosition) < 0) {
                            eq3Var.c = this.m.g();
                            eq3Var.e = true;
                        } else {
                            boolean z5 = eq3Var.e;
                            sh7 sh7Var3 = this.m;
                            eq3Var.c = z5 ? this.m.m() + sh7Var3.b(viewFindViewByPosition) : sh7Var3.e(viewFindViewByPosition);
                        }
                    }
                } else if (j() || !this.e) {
                    eq3Var.c = this.m.k() + this.q;
                } else {
                    eq3Var.c = this.q - this.m.h();
                }
            }
            eq3Var.f = true;
        }
        detachAndScrapAttachedViews(wVar);
        if (eq3Var.e) {
            K(eq3Var, false, true);
        } else {
            J(eq3Var, false, true);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int width = getWidth();
        int height = getHeight();
        boolean zJ = j();
        Context context = this.u;
        if (zJ) {
            int i10 = this.r;
            z = (i10 == Integer.MIN_VALUE || i10 == width) ? false : true;
            fq3 fq3Var2 = this.k;
            i5 = fq3Var2.b ? context.getResources().getDisplayMetrics().heightPixels : fq3Var2.a;
        } else {
            int i11 = this.s;
            z = (i11 == Integer.MIN_VALUE || i11 == height) ? false : true;
            fq3 fq3Var3 = this.k;
            i5 = fq3Var3.b ? context.getResources().getDisplayMetrics().widthPixels : fq3Var3.a;
        }
        int i12 = i5;
        this.r = width;
        this.s = height;
        int i13 = this.w;
        ec2 ec2Var = this.x;
        if (i13 != -1 || (this.p == -1 && !z)) {
            int iMin = eq3Var.a;
            if (i13 != -1) {
                iMin = Math.min(i13, iMin);
            }
            ec2Var.a = null;
            ec2Var.b = 0;
            boolean zJ2 = j();
            List list = this.g;
            if (zJ2) {
                if (list.size() > 0) {
                    bVar.d(iMin, this.g);
                    this.f988h.b(this.x, iMakeMeasureSpec, iMakeMeasureSpec2, i12, iMin, eq3Var.a, this.g);
                } else {
                    bVar.i(iB);
                    this.f988h.b(this.x, iMakeMeasureSpec, iMakeMeasureSpec2, i12, 0, -1, this.g);
                }
            } else if (list.size() > 0) {
                bVar.d(iMin, this.g);
                int i14 = iMin;
                this.f988h.b(this.x, iMakeMeasureSpec2, iMakeMeasureSpec, i12, i14, eq3Var.a, this.g);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
                iMin = i14;
            } else {
                bVar.i(iB);
                this.f988h.b(this.x, iMakeMeasureSpec2, iMakeMeasureSpec, i12, 0, -1, this.g);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
            }
            this.g = ec2Var.a;
            bVar.h(iMakeMeasureSpec, iMakeMeasureSpec2, iMin);
            bVar.u(iMin);
        } else if (!eq3Var.e) {
            this.g.clear();
            ec2Var.a = null;
            ec2Var.b = 0;
            boolean zJ3 = j();
            int i15 = eq3Var.a;
            b bVar2 = this.f988h;
            ec2 ec2Var2 = this.x;
            if (zJ3) {
                bVar2.b(ec2Var2, iMakeMeasureSpec, iMakeMeasureSpec2, i12, 0, i15, this.g);
            } else {
                bVar2.b(ec2Var2, iMakeMeasureSpec2, iMakeMeasureSpec, i12, 0, i15, this.g);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
            }
            this.g = ec2Var.a;
            bVar.h(iMakeMeasureSpec, iMakeMeasureSpec2, 0);
            bVar.u(0);
            int i16 = bVar.c[eq3Var.a];
            eq3Var.b = i16;
            this.k.c = i16;
        }
        boolean z6 = eq3Var.e;
        fq3 fq3Var4 = this.k;
        if (z6) {
            r(wVar, wp8Var, fq3Var4);
            i7 = this.k.e;
            z2 = true;
            J(eq3Var, true, false);
            r(wVar, wp8Var, this.k);
            i6 = this.k.e;
        } else {
            z2 = true;
            r(wVar, wp8Var, fq3Var4);
            i6 = this.k.e;
            K(eq3Var, true, false);
            r(wVar, wp8Var, this.k);
            i7 = this.k.e;
        }
        if (getChildCount() > 0) {
            if (eq3Var.e) {
                z(y(i6, wVar, wp8Var, z2) + i7, wVar, wp8Var, false);
            } else {
                y(z(i7, wVar, wp8Var, z2) + i6, wVar, wp8Var, false);
            }
        }
    }

    @Override // androidx.recyclerview.widget.v
    public final void onLayoutCompleted(wp8 wp8Var) {
        this.o = null;
        this.p = -1;
        this.q = Integer.MIN_VALUE;
        this.w = -1;
        eq3.b(this.l);
        this.t.clear();
    }

    @Override // androidx.recyclerview.widget.v
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.o = (SavedState) parcelable;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.v
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = this.o;
        int i2 = 0;
        if (savedState != null) {
            return new SavedState(savedState, i2);
        }
        SavedState savedState2 = new SavedState();
        if (getChildCount() <= 0) {
            savedState2.invalidateAnchor();
            return savedState2;
        }
        View childAt = getChildAt(0);
        savedState2.mAnchorPosition = getPosition(childAt);
        savedState2.mAnchorOffset = this.m.e(childAt) - this.m.k();
        return savedState2;
    }

    public final int p(wp8 wp8Var) {
        if (getChildCount() != 0) {
            int iB = wp8Var.b();
            View viewS = s(iB);
            View viewU = u(iB);
            if (wp8Var.b() != 0 && viewS != null && viewU != null) {
                View viewW = w(0, getChildCount());
                int position = viewW == null ? -1 : getPosition(viewW);
                View viewW2 = w(getChildCount() - 1, -1);
                return (int) ((Math.abs(this.m.b(viewU) - this.m.e(viewS)) / (((viewW2 != null ? getPosition(viewW2) : -1) - position) + 1)) * wp8Var.b());
            }
        }
        return 0;
    }

    public final void q() {
        if (this.m != null) {
            return;
        }
        boolean zJ = j();
        int i2 = this.b;
        if (zJ) {
            if (i2 == 0) {
                this.m = new m(this);
                this.n = new n(this);
                return;
            } else {
                this.m = new n(this);
                this.n = new m(this);
                return;
            }
        }
        if (i2 == 0) {
            this.m = new n(this);
            this.n = new m(this);
        } else {
            this.m = new m(this);
            this.n = new n(this);
        }
    }

    public final int r(w wVar, wp8 wp8Var, fq3 fq3Var) {
        int i2;
        boolean z;
        int i3;
        int i4;
        Rect rect;
        int i5;
        int i6;
        int i7;
        int i8;
        Rect rect2;
        int i9 = fq3Var.f;
        if (i9 != Integer.MIN_VALUE) {
            int i10 = fq3Var.a;
            if (i10 < 0) {
                fq3Var.f = i9 + i10;
            }
            C(wVar, fq3Var);
        }
        int i11 = fq3Var.a;
        boolean zJ = j();
        int i12 = i11;
        int i13 = 0;
        while (true) {
            if (i12 <= 0 && !this.k.b) {
                break;
            }
            List list = this.g;
            int i14 = fq3Var.d;
            if (i14 < 0 || i14 >= wp8Var.b() || (i2 = fq3Var.c) < 0 || i2 >= list.size()) {
                break;
            }
            a aVar = (a) this.g.get(fq3Var.c);
            fq3Var.d = aVar.o;
            boolean zJ2 = j();
            eq3 eq3Var = this.l;
            Rect rect3 = y;
            b bVar = this.f988h;
            if (zJ2) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int width = getWidth();
                int i15 = fq3Var.e;
                if (fq3Var.f2784h == -1) {
                    i15 -= aVar.g;
                }
                int i16 = fq3Var.d;
                float f = eq3Var.d;
                float f2 = paddingLeft - f;
                float leftDecorationWidth = (width - paddingRight) - f;
                float fMax = Math.max(0.0f, 0.0f);
                int i17 = aVar.f990h;
                int i18 = i15;
                int i19 = i16;
                int i20 = 0;
                while (i19 < i16 + i17) {
                    int i21 = i19;
                    View viewB = b(i21);
                    if (viewB == null) {
                        i20 = i20;
                        i7 = i21;
                        i8 = i16;
                        rect2 = rect3;
                    } else {
                        i7 = i21;
                        if (fq3Var.f2784h == 1) {
                            calculateItemDecorationsForChild(viewB, rect3);
                            addView(viewB);
                        } else {
                            calculateItemDecorationsForChild(viewB, rect3);
                            addView(viewB, i20);
                            i20++;
                        }
                        long j = bVar.d[i7];
                        int i22 = (int) j;
                        int i23 = (int) (j >> 32);
                        LayoutParams layoutParams = (LayoutParams) viewB.getLayoutParams();
                        if (H(viewB, i22, i23, layoutParams)) {
                            viewB.measure(i22, i23);
                        }
                        float leftDecorationWidth2 = f2 + getLeftDecorationWidth(viewB) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                        float rightDecorationWidth = leftDecorationWidth - (getRightDecorationWidth(viewB) + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
                        int topDecorationHeight = getTopDecorationHeight(viewB) + i18;
                        boolean z2 = this.e;
                        b bVar2 = this.f988h;
                        if (z2) {
                            i8 = i16;
                            rect2 = rect3;
                            bVar2.o(viewB, aVar, Math.round(rightDecorationWidth) - viewB.getMeasuredWidth(), topDecorationHeight, Math.round(rightDecorationWidth), viewB.getMeasuredHeight() + topDecorationHeight);
                        } else {
                            i8 = i16;
                            rect2 = rect3;
                            bVar2.o(viewB, aVar, Math.round(leftDecorationWidth2), topDecorationHeight, viewB.getMeasuredWidth() + Math.round(leftDecorationWidth2), viewB.getMeasuredHeight() + topDecorationHeight);
                        }
                        float rightDecorationWidth2 = getRightDecorationWidth(viewB) + viewB.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + fMax + leftDecorationWidth2;
                        leftDecorationWidth = rightDecorationWidth - ((getLeftDecorationWidth(viewB) + (viewB.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin)) + fMax);
                        f2 = rightDecorationWidth2;
                    }
                    i19 = i7 + 1;
                    i16 = i8;
                    bVar = bVar;
                    zJ = zJ;
                    i17 = i17;
                    i20 = i20;
                    rect3 = rect2;
                }
                z = zJ;
                fq3Var.c += this.k.f2784h;
                i4 = aVar.g;
            } else {
                z = zJ;
                Rect rect4 = rect3;
                int paddingTop = getPaddingTop();
                int paddingBottom = getPaddingBottom();
                int height = getHeight();
                int i24 = fq3Var.e;
                if (fq3Var.f2784h == -1) {
                    int i25 = aVar.g;
                    i3 = i24 + i25;
                    i24 -= i25;
                } else {
                    i3 = i24;
                }
                int i26 = fq3Var.d;
                float f3 = height - paddingBottom;
                float f4 = eq3Var.d;
                float f5 = paddingTop - f4;
                float topDecorationHeight2 = f3 - f4;
                float fMax2 = Math.max(0.0f, 0.0f);
                int i27 = aVar.f990h;
                int i28 = i26;
                int i29 = 0;
                while (i28 < i26 + i27) {
                    int i30 = i28;
                    View viewB2 = b(i30);
                    if (viewB2 == null) {
                        i6 = i26;
                        i5 = i30;
                        rect = rect4;
                    } else {
                        float f6 = f5;
                        long j2 = bVar.d[i30];
                        float f7 = topDecorationHeight2;
                        int i31 = (int) j2;
                        int i32 = (int) (j2 >> 32);
                        LayoutParams layoutParams2 = (LayoutParams) viewB2.getLayoutParams();
                        if (H(viewB2, i31, i32, layoutParams2)) {
                            viewB2.measure(i31, i32);
                        }
                        float topDecorationHeight3 = f6 + getTopDecorationHeight(viewB2) + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                        float bottomDecorationHeight = f7 - (getBottomDecorationHeight(viewB2) + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin);
                        if (fq3Var.f2784h == 1) {
                            rect = rect4;
                            calculateItemDecorationsForChild(viewB2, rect);
                            addView(viewB2);
                        } else {
                            rect = rect4;
                            calculateItemDecorationsForChild(viewB2, rect);
                            addView(viewB2, i29);
                            i29++;
                        }
                        int i33 = i29;
                        int leftDecorationWidth3 = getLeftDecorationWidth(viewB2) + i24;
                        int rightDecorationWidth3 = i3 - getRightDecorationWidth(viewB2);
                        int i34 = i26;
                        boolean z3 = this.e;
                        boolean z4 = this.f;
                        b bVar3 = this.f988h;
                        if (!z3) {
                            i5 = i30;
                            i6 = i34;
                            if (z4) {
                                bVar3.p(viewB2, aVar, z3, leftDecorationWidth3, Math.round(bottomDecorationHeight) - viewB2.getMeasuredHeight(), viewB2.getMeasuredWidth() + leftDecorationWidth3, Math.round(bottomDecorationHeight));
                            } else {
                                bVar3.p(viewB2, aVar, z3, leftDecorationWidth3, Math.round(topDecorationHeight3), viewB2.getMeasuredWidth() + leftDecorationWidth3, viewB2.getMeasuredHeight() + Math.round(topDecorationHeight3));
                            }
                        } else if (z4) {
                            i6 = i34;
                            i5 = i30;
                            bVar3.p(viewB2, aVar, z3, rightDecorationWidth3 - viewB2.getMeasuredWidth(), Math.round(bottomDecorationHeight) - viewB2.getMeasuredHeight(), rightDecorationWidth3, Math.round(bottomDecorationHeight));
                        } else {
                            i5 = i30;
                            i6 = i34;
                            bVar3.p(viewB2, aVar, z3, rightDecorationWidth3 - viewB2.getMeasuredWidth(), Math.round(topDecorationHeight3), rightDecorationWidth3, viewB2.getMeasuredHeight() + Math.round(topDecorationHeight3));
                        }
                        float bottomDecorationHeight2 = getBottomDecorationHeight(viewB2) + viewB2.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + fMax2 + topDecorationHeight3;
                        topDecorationHeight2 = bottomDecorationHeight - ((getTopDecorationHeight(viewB2) + (viewB2.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin)) + fMax2);
                        f5 = bottomDecorationHeight2;
                        i29 = i33;
                    }
                    i28 = i5 + 1;
                    i27 = i27;
                    i26 = i6;
                    rect4 = rect;
                }
                fq3Var.c += this.k.f2784h;
                i4 = aVar.g;
            }
            i13 += i4;
            if (z || !this.e) {
                fq3Var.e = (aVar.g * fq3Var.f2784h) + fq3Var.e;
            } else {
                fq3Var.e -= aVar.g * fq3Var.f2784h;
            }
            i12 -= aVar.g;
            i11 = i11;
            zJ = z;
        }
        int i35 = i11;
        int i36 = fq3Var.a - i13;
        fq3Var.a = i36;
        int i37 = fq3Var.f;
        if (i37 != Integer.MIN_VALUE) {
            int i38 = i37 + i13;
            fq3Var.f = i38;
            if (i36 < 0) {
                fq3Var.f = i38 + i36;
            }
            C(wVar, fq3Var);
        }
        return i35 - fq3Var.a;
    }

    public final View s(int i2) {
        View viewX = x(0, getChildCount(), i2);
        if (viewX == null) {
            return null;
        }
        int i3 = this.f988h.c[getPosition(viewX)];
        if (i3 == -1) {
            return null;
        }
        return t(viewX, (a) this.g.get(i3));
    }

    @Override // androidx.recyclerview.widget.v
    public final int scrollHorizontallyBy(int i2, w wVar, wp8 wp8Var) {
        if (!j() || (this.b == 0 && j())) {
            int iA = A(i2, wVar, wp8Var);
            this.t.clear();
            return iA;
        }
        int iB = B(i2);
        this.l.d += iB;
        this.n.p(-iB);
        return iB;
    }

    @Override // androidx.recyclerview.widget.v
    public final void scrollToPosition(int i2) {
        this.p = i2;
        this.q = Integer.MIN_VALUE;
        SavedState savedState = this.o;
        if (savedState != null) {
            savedState.invalidateAnchor();
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.v
    public final int scrollVerticallyBy(int i2, w wVar, wp8 wp8Var) {
        if (j() || (this.b == 0 && !j())) {
            int iA = A(i2, wVar, wp8Var);
            this.t.clear();
            return iA;
        }
        int iB = B(i2);
        this.l.d += iB;
        this.n.p(-iB);
        return iB;
    }

    @Override // defpackage.cq3
    public final void setFlexLines(List list) {
        this.g = list;
    }

    @Override // androidx.recyclerview.widget.v
    public final void smoothScrollToPosition(RecyclerView recyclerView, wp8 wp8Var, int i2) {
        l lVar = new l(recyclerView.getContext());
        lVar.setTargetPosition(i2);
        startSmoothScroll(lVar);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    public final View t(View view, a aVar) {
        boolean zJ = j();
        int i2 = aVar.f990h;
        for (int i3 = 1; i3 < i2; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (!this.e || zJ) {
                    if (this.m.e(view) > this.m.e(childAt)) {
                        view = childAt;
                    }
                } else if (this.m.b(view) < this.m.b(childAt)) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public final View u(int i2) {
        View viewX = x(getChildCount() - 1, -1, i2);
        if (viewX == null) {
            return null;
        }
        return v(viewX, (a) this.g.get(this.f988h.c[getPosition(viewX)]));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    public final View v(View view, a aVar) {
        boolean zJ = j();
        int childCount = (getChildCount() - aVar.f990h) - 1;
        for (int childCount2 = getChildCount() - 2; childCount2 > childCount; childCount2--) {
            View childAt = getChildAt(childCount2);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (!this.e || zJ) {
                    if (this.m.b(view) < this.m.b(childAt)) {
                        view = childAt;
                    }
                } else if (this.m.e(view) > this.m.e(childAt)) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public final View w(int i2, int i3) {
        int i4 = i3 > i2 ? 1 : -1;
        while (i2 != i3) {
            View childAt = getChildAt(i2);
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            int decoratedLeft = getDecoratedLeft(childAt) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).leftMargin;
            int decoratedTop = getDecoratedTop(childAt) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).topMargin;
            int decoratedRight = getDecoratedRight(childAt) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).rightMargin;
            int decoratedBottom = getDecoratedBottom(childAt) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).bottomMargin;
            boolean z = decoratedLeft >= width || decoratedRight >= paddingLeft;
            boolean z2 = decoratedTop >= height || decoratedBottom >= paddingTop;
            if (z && z2) {
                return childAt;
            }
            i2 += i4;
        }
        return null;
    }

    public final View x(int i2, int i3, int i4) {
        q();
        if (this.k == null) {
            fq3 fq3Var = new fq3();
            fq3Var.f2784h = 1;
            this.k = fq3Var;
        }
        int iK = this.m.k();
        int iG = this.m.g();
        int i5 = i3 <= i2 ? -1 : 1;
        View view = null;
        View view2 = null;
        while (i2 != i3) {
            View childAt = getChildAt(i2);
            int position = getPosition(childAt);
            if (position >= 0 && position < i4) {
                if (((RecyclerView.LayoutParams) childAt.getLayoutParams()).isItemRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.m.e(childAt) >= iK && this.m.b(childAt) <= iG) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i2 += i5;
        }
        return view != null ? view : view2;
    }

    public final int y(int i2, w wVar, wp8 wp8Var, boolean z) {
        int iA;
        int iG;
        if (j() || !this.e) {
            int iG2 = this.m.g() - i2;
            if (iG2 <= 0) {
                return 0;
            }
            iA = -A(-iG2, wVar, wp8Var);
        } else {
            int iK = i2 - this.m.k();
            if (iK <= 0) {
                return 0;
            }
            iA = A(iK, wVar, wp8Var);
        }
        int i3 = i2 + iA;
        if (!z || (iG = this.m.g() - i3) <= 0) {
            return iA;
        }
        this.m.p(iG);
        return iG + iA;
    }

    public final int z(int i2, w wVar, wp8 wp8Var, boolean z) {
        int iA;
        int iK;
        if (j() || !this.e) {
            int iK2 = i2 - this.m.k();
            if (iK2 <= 0) {
                return 0;
            }
            iA = -A(iK2, wVar, wp8Var);
        } else {
            int iG = this.m.g() - i2;
            if (iG <= 0) {
                return 0;
            }
            iA = A(-iG, wVar, wp8Var);
        }
        int i3 = i2 + iA;
        if (!z || (iK = i3 - this.m.k()) <= 0) {
            return iA;
        }
        this.m.p(-iK);
        return iA - iK;
    }

    @Override // androidx.recyclerview.widget.v
    public final void onItemsUpdated(RecyclerView recyclerView, int i2, int i3) {
        super.onItemsUpdated(recyclerView, i2, i3);
        I(i2);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new e();
        private int mAnchorOffset;
        private int mAnchorPosition;

        private SavedState(Parcel parcel) {
            this.mAnchorPosition = parcel.readInt();
            this.mAnchorOffset = parcel.readInt();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean hasValidAnchor(int i2) {
            int i3 = this.mAnchorPosition;
            return i3 >= 0 && i3 < i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void invalidateAnchor() {
            this.mAnchorPosition = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("SavedState{mAnchorPosition=");
            sb.append(this.mAnchorPosition);
            sb.append(", mAnchorOffset=");
            return v10.g(sb, this.mAnchorOffset, '}');
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.mAnchorPosition);
            parcel.writeInt(this.mAnchorOffset);
        }

        public /* synthetic */ SavedState(SavedState savedState, int i2) {
            this(savedState);
        }

        public /* synthetic */ SavedState(int i2, Parcel parcel) {
            this(parcel);
        }

        private SavedState(SavedState savedState) {
            this.mAnchorPosition = savedState.mAnchorPosition;
            this.mAnchorOffset = savedState.mAnchorOffset;
        }
    }

    @Override // defpackage.cq3
    public final void h(a aVar) {
    }

    public FlexboxLayoutManager(Context context) {
        F(0);
        G(1);
        E(4);
        setAutoMeasureEnabled(true);
        this.u = context;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes5.dex */
    public static class LayoutParams extends RecyclerView.LayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new d();
        private int mAlignSelf;
        private float mFlexBasisPercent;
        private float mFlexGrow;
        private float mFlexShrink;
        private int mMaxHeight;
        private int mMaxWidth;
        private int mMinHeight;
        private int mMinWidth;
        private boolean mWrapBefore;

        public LayoutParams(Parcel parcel) {
            super(-2, -2);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
            this.mFlexGrow = parcel.readFloat();
            this.mFlexShrink = parcel.readFloat();
            this.mAlignSelf = parcel.readInt();
            this.mFlexBasisPercent = parcel.readFloat();
            this.mMinWidth = parcel.readInt();
            this.mMinHeight = parcel.readInt();
            this.mMaxWidth = parcel.readInt();
            this.mMaxHeight = parcel.readInt();
            this.mWrapBefore = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getAlignSelf() {
            return this.mAlignSelf;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexBasisPercent() {
            return this.mFlexBasisPercent;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexGrow() {
            return this.mFlexGrow;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexShrink() {
            return this.mFlexShrink;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginBottom() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginLeft() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginRight() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMarginTop() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMaxHeight() {
            return this.mMaxHeight;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMaxWidth() {
            return this.mMaxWidth;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMinHeight() {
            return this.mMinHeight;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMinWidth() {
            return this.mMinWidth;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return 1;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        public boolean isWrapBefore() {
            return this.mWrapBefore;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setAlignSelf(int i2) {
            this.mAlignSelf = i2;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setFlexBasisPercent(float f) {
            this.mFlexBasisPercent = f;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setFlexGrow(float f) {
            this.mFlexGrow = f;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setFlexShrink(float f) {
            this.mFlexShrink = f;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setHeight(int i2) {
            ((ViewGroup.MarginLayoutParams) this).height = i2;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setMaxHeight(int i2) {
            this.mMaxHeight = i2;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setMaxWidth(int i2) {
            this.mMaxWidth = i2;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setMinHeight(int i2) {
            this.mMinHeight = i2;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setMinWidth(int i2) {
            this.mMinWidth = i2;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setOrder(int i2) {
            throw new UnsupportedOperationException("Setting the order in the FlexboxLayoutManager is not supported. Use FlexboxLayout if you need to reorder using the attribute.");
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setWidth(int i2) {
            ((ViewGroup.MarginLayoutParams) this).width = i2;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setWrapBefore(boolean z) {
            this.mWrapBefore = z;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeFloat(this.mFlexGrow);
            parcel.writeFloat(this.mFlexShrink);
            parcel.writeInt(this.mAlignSelf);
            parcel.writeFloat(this.mFlexBasisPercent);
            parcel.writeInt(this.mMinWidth);
            parcel.writeInt(this.mMinHeight);
            parcel.writeInt(this.mMaxWidth);
            parcel.writeInt(this.mMaxHeight);
            parcel.writeByte(this.mWrapBefore ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        public LayoutParams(int i2, int i3) {
            super(i2, i3);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
        }

        public LayoutParams(RecyclerView.LayoutParams layoutParams) {
            super(layoutParams);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((RecyclerView.LayoutParams) layoutParams);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
            this.mFlexGrow = layoutParams.mFlexGrow;
            this.mFlexShrink = layoutParams.mFlexShrink;
            this.mAlignSelf = layoutParams.mAlignSelf;
            this.mFlexBasisPercent = layoutParams.mFlexBasisPercent;
            this.mMinWidth = layoutParams.mMinWidth;
            this.mMinHeight = layoutParams.mMinHeight;
            this.mMaxWidth = layoutParams.mMaxWidth;
            this.mMaxHeight = layoutParams.mMaxHeight;
            this.mWrapBefore = layoutParams.mWrapBefore;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
        }
    }
}
