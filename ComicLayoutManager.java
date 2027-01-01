package androidx.recyclerview.widget;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.ImageView;
import com.crazymaple.reelshort.comic.view.ComicImageView;
import com.newleaf.app.android.victor.R;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.cp8;
import defpackage.dt;
import defpackage.dv9;
import defpackage.lb0;
import defpackage.np8;
import defpackage.sh7;
import defpackage.ve5;
import defpackage.vp8;
import defpackage.wp8;
import defpackage.xf1;
import defpackage.zg0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ComicLayoutManager extends v implements ve5, vp8 {
    public int a;
    public e b;
    public sh7 c;
    public boolean d;
    public final boolean e;
    public boolean f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f249h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f250i;
    public int j;
    public SavedState k;
    public final d l;
    public final xf1 m;
    public final int n;
    public final int[] o;
    public int p;
    public int q;
    public final Rect r;
    public float s;
    public float t;
    public final Matrix u;
    public final RectF v;
    public ValueAnimator w;
    public cp8 x;

    public ComicLayoutManager(Context context, AttributeSet attributeSet, int i2, int i3) {
        this.a = 1;
        this.e = false;
        this.f = false;
        this.g = false;
        this.f249h = true;
        this.f250i = -1;
        this.j = Integer.MIN_VALUE;
        this.k = null;
        this.l = new d();
        this.m = new xf1();
        this.n = 2;
        this.o = new int[2];
        this.p = 0;
        this.q = 0;
        this.r = new Rect();
        this.s = -1.0f;
        this.t = -1.0f;
        this.u = new Matrix();
        this.v = new RectF();
        RecyclerView$LayoutManager$Properties properties = v.getProperties(context, attributeSet, i2, i3);
        setOrientation(properties.orientation);
        boolean z = properties.reverseLayout;
        assertNotInLayoutOrScroll(null);
        if (z != this.e) {
            this.e = z;
            requestLayout();
        }
        boolean z2 = properties.stackFromEnd;
        assertNotInLayoutOrScroll(null);
        if (this.g == z2) {
            return;
        }
        this.g = z2;
        requestLayout();
    }

    public static float y(View view) {
        Object tag = view.getTag(R.id.comic_key_tag_image_rate_value);
        if (tag instanceof Float) {
            return ((Float) tag).floatValue();
        }
        return 1.0f;
    }

    public final void A(ComicImageView comicImageView, int i2, int i3, int i4, int i5) {
        this.r.set(i2, i3, i4, i5);
        int position = getPosition(comicImageView);
        View childAt = getChildAt(0);
        View childAt2 = getChildAt(getChildCount() - 1);
        int position2 = (childAt != null ? getPosition(childAt) : position) - position;
        int position3 = (childAt2 != null ? getPosition(childAt2) : position) - position;
        layoutDecoratedWithMargins(comicImageView, i2, i3, i4, i5);
        if (position2 == 0) {
            z(i2, i3, true, i4, i5, 1, getChildCount());
        } else if (position3 == 0) {
            z(i2, i3, false, i4, i5, Math.abs(position2) - 1, 0);
        } else {
            z(i2, i3, false, i4, i5, Math.abs(position2) - 1, 0);
            z(i2, i3, true, i4, i5, ((getChildCount() - 1) - position3) + 1, getChildCount());
        }
    }

    public final void B(w wVar, e eVar) {
        if (!eVar.a || eVar.l) {
            return;
        }
        int i2 = eVar.g;
        int i3 = eVar.f257i;
        if (eVar.f == -1) {
            int childCount = getChildCount();
            if (i2 < 0) {
                return;
            }
            int iF = (this.c.f() - i2) + i3;
            if (this.f) {
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = getChildAt(i4);
                    if (this.c.e(childAt) < iF || this.c.o(childAt) < iF) {
                        C(wVar, 0, i4);
                        return;
                    }
                }
                return;
            }
            int i5 = childCount - 1;
            for (int i6 = i5; i6 >= 0; i6--) {
                View childAt2 = getChildAt(i6);
                if (this.c.e(childAt2) < iF || this.c.o(childAt2) < iF) {
                    C(wVar, i5, i6);
                    return;
                }
            }
            return;
        }
        if (i2 < 0) {
            return;
        }
        int i7 = i2 - i3;
        int childCount2 = getChildCount();
        if (!this.f) {
            for (int i8 = 0; i8 < childCount2; i8++) {
                View childAt3 = getChildAt(i8);
                if (this.c.b(childAt3) > i7 || this.c.n(childAt3) > i7) {
                    C(wVar, 0, i8);
                    return;
                }
            }
            return;
        }
        int i9 = childCount2 - 1;
        for (int i10 = i9; i10 >= 0; i10--) {
            View childAt4 = getChildAt(i10);
            if (this.c.b(childAt4) > i7 || this.c.n(childAt4) > i7) {
                C(wVar, i9, i10);
                return;
            }
        }
    }

    public final void C(w wVar, int i2, int i3) {
        if (i2 == i3) {
            return;
        }
        if (i3 <= i2) {
            while (i2 > i3) {
                removeAndRecycleViewAt(i2, wVar);
                i2--;
            }
        } else {
            for (int i4 = i3 - 1; i4 >= i2; i4--) {
                removeAndRecycleViewAt(i4, wVar);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    public final void D(boolean z) {
        boolean z2;
        View viewW;
        int iX;
        float fX;
        int iRound;
        int iRound2;
        int iX2;
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            if (getChildCount() > 0) {
                int iRound3 = 0;
                if (z) {
                    z2 = true;
                    viewW = null;
                } else {
                    if (getChildCount() == 0) {
                        viewW = null;
                    } else {
                        viewW = getChildAt(0);
                        if (!(viewW instanceof ComicImageView) || getPosition(viewW) != 0) {
                            viewW = null;
                        }
                    }
                    if (viewW == null) {
                        int childCount = getChildCount();
                        if (childCount == 0) {
                            viewW = null;
                        } else {
                            viewW = getChildAt(childCount - 1);
                            if (!(viewW instanceof ComicImageView) || getPosition(viewW) != getItemCount() - 1) {
                                viewW = null;
                            }
                        }
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                }
                Rect rect = this.r;
                RectF rectF = this.v;
                if (viewW != null) {
                    int iRound4 = Math.round(x() * y(viewW));
                    rect.set(viewW.getLeft(), viewW.getTop(), viewW.getRight(), viewW.getBottom());
                    if (z2) {
                        rectF.set(0.0f, 0.0f, x(), iRound4);
                    } else {
                        rectF.set(0.0f, ((getHeight() - getPaddingBottom()) - getPaddingTop()) - iRound4, x(), (getHeight() - getPaddingBottom()) - getPaddingTop());
                    }
                } else {
                    viewW = w((int) this.s, (int) this.t);
                    if (viewW == null) {
                        return;
                    }
                    rect.set(viewW.getLeft(), viewW.getTop(), viewW.getRight(), viewW.getBottom());
                    int i2 = (int) this.t;
                    if (z) {
                        fX = (x() * 2.0f) / rect.width();
                        iX = (int) this.s;
                    } else {
                        float fX2 = x() / rect.width();
                        iX = x() >> 1;
                        fX = fX2;
                    }
                    rectF.set(rect);
                    Matrix matrix = this.u;
                    matrix.setScale(fX, fX, iX, i2);
                    matrix.mapRect(rectF);
                }
                ValueAnimator valueAnimator2 = this.w;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                    this.w.removeAllUpdateListeners();
                    this.w.removeAllListeners();
                    this.w = null;
                }
                if (z) {
                    iRound3 = Math.round(rectF.left);
                    iRound = Math.round(rectF.top);
                    iX2 = Math.round(rectF.right);
                    iRound2 = Math.round(rectF.bottom);
                } else {
                    iRound = getPosition(viewW) == 0 ? 0 : Math.round(rectF.top);
                    iRound2 = Math.round(x() * y(viewW)) + iRound;
                    iX2 = x();
                }
                Rect rect2 = new Rect(iRound3, iRound, iX2, iRound2);
                Rect rect3 = new Rect(rect);
                int i3 = 2;
                if (this.x == null) {
                    this.x = new cp8(2);
                }
                ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(this.x, rect3, rect2);
                this.w = valueAnimatorOfObject;
                valueAnimatorOfObject.setDuration(300L);
                this.w.addUpdateListener(new dt(i3, this, (ComicImageView) viewW));
                ValueAnimator valueAnimator3 = this.w;
                valueAnimator3.addListener(new c(this, valueAnimator3));
                this.w.start();
            }
            if (z) {
                return;
            }
            this.t = -1.0f;
            this.s = -1.0f;
        }
    }

    public final void E() {
        if (this.a == 1 || getLayoutDirection() != 1) {
            this.f = this.e;
        } else {
            this.f = !this.e;
        }
    }

    public final void F(int i2, int i3, boolean z, wp8 wp8Var) {
        int iK;
        this.b.l = this.c.i() == 0 && this.c.f() == 0;
        this.b.f = i2;
        int[] iArr = this.o;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(wp8Var, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z2 = i2 == 1;
        e eVar = this.b;
        int i4 = z2 ? iMax2 : iMax;
        eVar.f256h = i4;
        if (!z2) {
            iMax = iMax2;
        }
        eVar.f257i = iMax;
        if (z2) {
            eVar.f256h = this.c.h() + i4;
            View viewU = u();
            e eVar2 = this.b;
            eVar2.e = this.f ? -1 : 1;
            int position = getPosition(viewU);
            e eVar3 = this.b;
            eVar2.d = position + eVar3.e;
            eVar3.b = this.c.b(viewU);
            iK = this.c.b(viewU) - this.c.g();
        } else {
            View viewV = v();
            e eVar4 = this.b;
            eVar4.f256h = this.c.k() + eVar4.f256h;
            e eVar5 = this.b;
            eVar5.e = this.f ? 1 : -1;
            int position2 = getPosition(viewV);
            e eVar6 = this.b;
            eVar5.d = position2 + eVar6.e;
            eVar6.b = this.c.e(viewV);
            iK = (-this.c.e(viewV)) + this.c.k();
        }
        e eVar7 = this.b;
        eVar7.c = i3;
        if (z) {
            eVar7.c = i3 - iK;
        }
        eVar7.g = iK;
    }

    public final void G(int i2, int i3) {
        this.b.c = this.c.g() - i3;
        e eVar = this.b;
        eVar.e = this.f ? -1 : 1;
        eVar.d = i2;
        eVar.f = 1;
        eVar.b = i3;
        eVar.g = Integer.MIN_VALUE;
    }

    public final void H(int i2, int i3) {
        this.b.c = i3 - this.c.k();
        e eVar = this.b;
        eVar.d = i2;
        eVar.e = this.f ? 1 : -1;
        eVar.f = -1;
        eVar.b = i3;
        eVar.g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.v
    public final void assertNotInLayoutOrScroll(String str) {
        if (this.k == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    public final void calculateExtraLayoutSpace(wp8 wp8Var, int[] iArr) {
        int iL;
        int iL2 = wp8Var.a != -1 ? this.c.l() : 0;
        if (this.b.f == -1) {
            iL = 0;
        } else {
            iL = iL2;
            iL2 = 0;
        }
        if (this.r.width() > x()) {
            iL2 += this.c.l();
            iL += this.c.l();
        }
        iArr[0] = iL2;
        iArr[1] = iL;
    }

    @Override // androidx.recyclerview.widget.v
    public final boolean canScrollHorizontally() {
        return canScrollVertically();
    }

    @Override // androidx.recyclerview.widget.v
    public final boolean canScrollVertically() {
        return this.a == 1;
    }

    @Override // androidx.recyclerview.widget.v
    public final void collectAdjacentPrefetchPositions(int i2, int i3, wp8 wp8Var, np8 np8Var) {
        if (this.a != 0) {
            i2 = i3;
        }
        if (getChildCount() == 0 || i2 == 0) {
            return;
        }
        ensureLayoutState();
        F(i2 > 0 ? 1 : -1, Math.abs(i2), true, wp8Var);
        e eVar = this.b;
        int i4 = eVar.d;
        if (i4 < 0 || i4 >= wp8Var.b()) {
            return;
        }
        ((g) np8Var).a(i4, Math.max(0, eVar.g));
    }

    @Override // androidx.recyclerview.widget.v
    public final void collectInitialPrefetchPositions(int i2, np8 np8Var) {
        boolean z;
        int i3;
        SavedState savedState = this.k;
        if (savedState == null || (i3 = savedState.a) < 0) {
            E();
            z = this.f;
            i3 = this.f250i;
            if (i3 == -1) {
                i3 = z ? i2 - 1 : 0;
            }
        } else {
            z = savedState.c;
        }
        int i4 = z ? -1 : 1;
        for (int i5 = 0; i5 < this.n && i3 >= 0 && i3 < i2; i5++) {
            ((g) np8Var).a(i3, 0);
            i3 += i4;
        }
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
        int i3 = (i2 < getPosition(getChildAt(0))) != this.f ? -1 : 1;
        return this.a == 0 ? new PointF(i3, 0.0f) : new PointF(0.0f, i3);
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

    public final void ensureLayoutState() {
        if (this.b == null) {
            e eVar = new e();
            eVar.a = true;
            eVar.f256h = 0;
            eVar.f257i = 0;
            eVar.k = null;
            this.b = eVar;
        }
    }

    public final View findFirstVisibleChildClosestToEnd(boolean z, boolean z2) {
        return this.f ? findOneVisibleChild(0, getChildCount(), z, true) : findOneVisibleChild(getChildCount() - 1, -1, z, true);
    }

    public final View findFirstVisibleChildClosestToStart(boolean z, boolean z2) {
        return this.f ? findOneVisibleChild(getChildCount() - 1, -1, z, true) : findOneVisibleChild(0, getChildCount(), z, true);
    }

    public final int findFirstVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(0, getChildCount(), false, true);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public final View findOnePartiallyOrCompletelyInvisibleChild(int i2, int i3) {
        int i4;
        int i5;
        ensureLayoutState();
        if (i3 <= i2 && i3 >= i2) {
            return getChildAt(i2);
        }
        if (this.c.e(getChildAt(i2)) < this.c.k()) {
            i4 = 16644;
            i5 = 16388;
        } else {
            i4 = 4161;
            i5 = 4097;
        }
        return this.a == 0 ? this.mHorizontalBoundCheck.a(i2, i3, i4, i5) : this.mVerticalBoundCheck.a(i2, i3, i4, i5);
    }

    public final View findOneVisibleChild(int i2, int i3, boolean z, boolean z2) {
        ensureLayoutState();
        int i4 = z ? 24579 : 320;
        return this.a == 0 ? this.mHorizontalBoundCheck.a(i2, i3, i4, Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE) : this.mVerticalBoundCheck.a(i2, i3, i4, Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE);
    }

    @Override // androidx.recyclerview.widget.v
    public final View findViewByPosition(int i2) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return null;
        }
        int position = i2 - getPosition(getChildAt(0));
        if (position >= 0 && position < childCount) {
            View childAt = getChildAt(position);
            if (getPosition(childAt) == i2) {
                return childAt;
            }
        }
        return super.findViewByPosition(i2);
    }

    @Override // androidx.recyclerview.widget.v
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.v
    public final boolean isAutoMeasureEnabled() {
        return true;
    }

    public final int n(wp8 wp8Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        sh7 sh7Var = this.c;
        boolean z = !this.f249h;
        return lb0.k(wp8Var, sh7Var, findFirstVisibleChildClosestToStart(z, true), findFirstVisibleChildClosestToEnd(z, true), this, this.f249h);
    }

    public final int o(wp8 wp8Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        sh7 sh7Var = this.c;
        boolean z = !this.f249h;
        return lb0.l(wp8Var, sh7Var, findFirstVisibleChildClosestToStart(z, true), findFirstVisibleChildClosestToEnd(z, true), this, this.f249h, this.f);
    }

    @Override // androidx.recyclerview.widget.v
    public final void onDetachedFromWindow(RecyclerView recyclerView, w wVar) {
        onDetachedFromWindow(recyclerView);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0035  */
    @Override // androidx.recyclerview.widget.v
    public final View onFocusSearchFailed(View view, int i2, w wVar, wp8 wp8Var) {
        int i3;
        View viewFindOnePartiallyOrCompletelyInvisibleChild;
        E();
        if (getChildCount() != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 17) {
                        if (i2 != 33) {
                            if (i2 == 66 ? this.a == 0 : !(i2 != 130 || this.a != 1)) {
                                i3 = 1;
                            }
                        } else if (this.a == 1) {
                            i3 = -1;
                        }
                        i3 = Integer.MIN_VALUE;
                    } else if (this.a == 0) {
                        i3 = -1;
                    } else {
                        i3 = Integer.MIN_VALUE;
                    }
                } else if (this.a != 1 && getLayoutDirection() == 1) {
                    i3 = -1;
                } else {
                    i3 = 1;
                }
            } else if (this.a != 1 && getLayoutDirection() == 1) {
                i3 = 1;
            } else {
                i3 = -1;
            }
            if (i3 != Integer.MIN_VALUE) {
                ensureLayoutState();
                F(i3, (int) (this.c.l() * 0.33333334f), false, wp8Var);
                e eVar = this.b;
                eVar.g = Integer.MIN_VALUE;
                eVar.a = false;
                q(wVar, eVar, wp8Var, true);
                boolean z = this.f;
                if (i3 == -1) {
                    viewFindOnePartiallyOrCompletelyInvisibleChild = z ? findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1) : findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount());
                } else {
                    viewFindOnePartiallyOrCompletelyInvisibleChild = z ? findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount()) : findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1);
                }
                View viewV = i3 == -1 ? v() : u();
                if (!viewV.hasFocusable()) {
                    return viewFindOnePartiallyOrCompletelyInvisibleChild;
                }
                if (viewFindOnePartiallyOrCompletelyInvisibleChild != null) {
                    return viewV;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.v
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(findFirstVisibleItemPosition());
            View viewFindOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, false, true);
            accessibilityEvent.setToIndex(viewFindOneVisibleChild != null ? getPosition(viewFindOneVisibleChild) : -1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:103:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:115:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:117:0x020b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x020d  */
    /* JADX WARN: Code duplicated, block: B:119:0x021c  */
    /* JADX WARN: Code duplicated, block: B:121:0x022b  */
    /* JADX WARN: Code duplicated, block: B:123:0x0235  */
    /* JADX WARN: Code duplicated, block: B:124:0x0243  */
    /* JADX WARN: Code duplicated, block: B:135:0x0277  */
    /* JADX WARN: Code duplicated, block: B:136:0x027c  */
    /* JADX WARN: Code duplicated, block: B:141:0x028a  */
    /* JADX WARN: Code duplicated, block: B:142:0x0291  */
    /* JADX WARN: Code duplicated, block: B:235:0x01e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x0229 A[EDGE_INSN: B:236:0x0229->B:120:0x0229 BREAK  A[LOOP:1: B:101:0x01ad->B:109:0x01d9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x01d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x016c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0170  */
    /* JADX WARN: Code duplicated, block: B:88:0x0176  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [androidx.recyclerview.widget.ComicLayoutManager, androidx.recyclerview.widget.v] */
    /* JADX WARN: Type inference failed for: r3v123 */
    /* JADX WARN: Type inference failed for: r3v126 */
    /* JADX WARN: Type inference failed for: r3v69 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [int] */
    @Override // androidx.recyclerview.widget.v
    public final void onLayoutChildren(w wVar, wp8 wp8Var) {
        View focusedChild;
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        View viewR;
        View childAt;
        boolean z4;
        sh7 sh7Var;
        boolean z5;
        sh7 sh7Var2;
        int iK;
        int i2;
        int i3;
        int i4;
        RecyclerView.LayoutParams layoutParams;
        boolean z6;
        int iB;
        int i5;
        ?? r3;
        int i6;
        int i7;
        d dVar;
        ?? r4;
        List list;
        d dVar2;
        int i8;
        int i9;
        int iS;
        int i10;
        View viewFindViewByPosition;
        int iE;
        int iG;
        int i11;
        if (!(this.k == null && this.f250i == -1) && wp8Var.b() == 0) {
            removeAndRecycleAllViews(wVar);
            return;
        }
        SavedState savedState = this.k;
        if (savedState != null && (i11 = savedState.a) >= 0) {
            this.f250i = i11;
        }
        ensureLayoutState();
        boolean z7 = false;
        this.b.a = false;
        E();
        View focusedChild2 = getFocusedChild();
        d dVar3 = this.l;
        boolean z8 = dVar3.e;
        boolean z9 = this.g;
        boolean z10 = true;
        if (z8 && this.f250i == -1 && this.k == null) {
            if (focusedChild2 != null && (this.c.e(focusedChild2) >= this.c.g() || this.c.b(focusedChild2) <= this.c.k())) {
                dVar3.b(getPosition(focusedChild2), focusedChild2);
            }
            r3 = 1;
        } else {
            dVar3.c();
            dVar3.d = this.f ^ z9;
            if (wp8Var.g || (i5 = this.f250i) == -1) {
                if (getChildCount() != 0) {
                    focusedChild = getFocusedChild();
                    if (focusedChild != null) {
                        layoutParams = (RecyclerView.LayoutParams) focusedChild.getLayoutParams();
                        if (!layoutParams.isItemRemoved() && layoutParams.getViewLayoutPosition() >= 0 && layoutParams.getViewLayoutPosition() < wp8Var.b()) {
                            dVar3.b(getPosition(focusedChild), focusedChild);
                            z6 = true;
                        }
                    }
                    if (this.d != z9) {
                        z = true;
                    } else {
                        f = this.s;
                        if (f != -1.0f) {
                            i2 = (int) f;
                            i3 = (int) this.t;
                            i4 = 0;
                            while (true) {
                                if (i4 < getChildCount()) {
                                    z = z10;
                                    childAt = null;
                                    break;
                                }
                                childAt = getChildAt(i4);
                                if (childAt != null) {
                                    z = z10;
                                    if (new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()).contains(i2, i3)) {
                                        break;
                                    }
                                } else {
                                    z = z10;
                                }
                                i4++;
                                z10 = z;
                            }
                        } else {
                            z = true;
                            z2 = dVar3.d;
                            z3 = this.f;
                            if (z2) {
                                if (z3) {
                                    viewR = r(0, getChildCount(), wp8Var.b());
                                } else {
                                    viewR = r(getChildCount() - 1, -1, wp8Var.b());
                                }
                            } else if (z3) {
                                viewR = r(getChildCount() - 1, -1, wp8Var.b());
                            } else {
                                viewR = r(0, getChildCount(), wp8Var.b());
                            }
                            childAt = viewR;
                        }
                        if (childAt != null) {
                            int position = getPosition(childAt);
                            z4 = dVar3.d;
                            sh7Var = dVar3.a;
                            if (z4) {
                                dVar3.c = dVar3.a.m() + sh7Var.b(childAt);
                            } else {
                                dVar3.c = sh7Var.e(childAt);
                            }
                            dVar3.b = position;
                            if (!wp8Var.g && supportsPredictiveItemAnimations() && (this.c.e(childAt) >= this.c.g() || this.c.b(childAt) < this.c.k())) {
                                z5 = dVar3.d;
                                sh7Var2 = this.c;
                                if (z5) {
                                    iK = sh7Var2.g();
                                } else {
                                    iK = sh7Var2.k();
                                }
                                dVar3.c = iK;
                            }
                        }
                    }
                    dVar3.a();
                    if (z9) {
                        iB = wp8Var.b() - 1;
                    } else {
                        iB = 0;
                    }
                    dVar3.b = iB;
                } else {
                    z = true;
                    dVar3.a();
                    if (z9) {
                        iB = wp8Var.b() - 1;
                    } else {
                        iB = 0;
                    }
                    dVar3.b = iB;
                }
                z6 = z;
            } else {
                if (i5 < 0 || i5 >= wp8Var.b()) {
                    this.f250i = -1;
                    this.j = Integer.MIN_VALUE;
                    if (getChildCount() != 0) {
                        focusedChild = getFocusedChild();
                        if (focusedChild != null) {
                            layoutParams = (RecyclerView.LayoutParams) focusedChild.getLayoutParams();
                            if (!layoutParams.isItemRemoved()) {
                                dVar3.b(getPosition(focusedChild), focusedChild);
                            }
                        }
                        if (this.d != z9) {
                            z = true;
                        } else {
                            f = this.s;
                            if (f != -1.0f) {
                                i2 = (int) f;
                                i3 = (int) this.t;
                                i4 = 0;
                                while (true) {
                                    if (i4 < getChildCount()) {
                                        z = z10;
                                        childAt = null;
                                        break;
                                    }
                                    childAt = getChildAt(i4);
                                    if (childAt != null) {
                                        z = z10;
                                        if (new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()).contains(i2, i3)) {
                                            break;
                                            break;
                                        }
                                    } else {
                                        z = z10;
                                    }
                                    i4++;
                                    z10 = z;
                                }
                            } else {
                                z = true;
                                z2 = dVar3.d;
                                z3 = this.f;
                                if (z2) {
                                    if (z3) {
                                        viewR = r(0, getChildCount(), wp8Var.b());
                                    } else {
                                        viewR = r(getChildCount() - 1, -1, wp8Var.b());
                                    }
                                } else if (z3) {
                                    viewR = r(getChildCount() - 1, -1, wp8Var.b());
                                } else {
                                    viewR = r(0, getChildCount(), wp8Var.b());
                                }
                                childAt = viewR;
                            }
                            if (childAt != null) {
                                int position2 = getPosition(childAt);
                                z4 = dVar3.d;
                                sh7Var = dVar3.a;
                                if (z4) {
                                    dVar3.c = dVar3.a.m() + sh7Var.b(childAt);
                                } else {
                                    dVar3.c = sh7Var.e(childAt);
                                }
                                dVar3.b = position2;
                                if (!wp8Var.g) {
                                    z5 = dVar3.d;
                                    sh7Var2 = this.c;
                                    if (z5) {
                                        iK = sh7Var2.g();
                                    } else {
                                        iK = sh7Var2.k();
                                    }
                                    dVar3.c = iK;
                                }
                            }
                        }
                        dVar3.a();
                        if (z9) {
                            iB = wp8Var.b() - 1;
                        } else {
                            iB = 0;
                        }
                        dVar3.b = iB;
                    } else {
                        z = true;
                        dVar3.a();
                        if (z9) {
                            iB = wp8Var.b() - 1;
                        } else {
                            iB = 0;
                        }
                        dVar3.b = iB;
                    }
                    z6 = z;
                } else {
                    int i12 = this.f250i;
                    dVar3.b = i12;
                    SavedState savedState2 = this.k;
                    if (savedState2 != null && savedState2.a >= 0) {
                        boolean z11 = savedState2.c;
                        dVar3.d = z11;
                        sh7 sh7Var3 = this.c;
                        if (z11) {
                            dVar3.c = sh7Var3.g() - this.k.b;
                        } else {
                            dVar3.c = sh7Var3.k() + this.k.b;
                        }
                    } else if (this.j == Integer.MIN_VALUE) {
                        View viewFindViewByPosition2 = findViewByPosition(i12);
                        if (viewFindViewByPosition2 == null) {
                            if (getChildCount() > 0) {
                                dVar3.d = (this.f250i < getPosition(getChildAt(0))) == this.f;
                            }
                            dVar3.a();
                        } else if (this.c.c(viewFindViewByPosition2) > this.c.l()) {
                            dVar3.a();
                        } else {
                            int iE2 = this.c.e(viewFindViewByPosition2) - this.c.k();
                            sh7 sh7Var4 = this.c;
                            if (iE2 < 0) {
                                dVar3.c = sh7Var4.k();
                                dVar3.d = false;
                            } else if (sh7Var4.g() - this.c.b(viewFindViewByPosition2) < 0) {
                                dVar3.c = this.c.g();
                                dVar3.d = true;
                            } else {
                                boolean z12 = dVar3.d;
                                sh7 sh7Var5 = this.c;
                                dVar3.c = z12 ? this.c.m() + sh7Var5.b(viewFindViewByPosition2) : sh7Var5.e(viewFindViewByPosition2);
                            }
                        }
                    } else {
                        boolean z13 = this.f;
                        dVar3.d = z13;
                        sh7 sh7Var6 = this.c;
                        if (z13) {
                            dVar3.c = sh7Var6.g() - this.j;
                        } else {
                            dVar3.c = sh7Var6.k() + this.j;
                        }
                    }
                }
                z6 = true;
            }
            dVar3.e = z6;
            r3 = z6;
        }
        e eVar = this.b;
        eVar.f = eVar.j >= 0 ? r3 : -1;
        int[] iArr = this.o;
        iArr[0] = 0;
        iArr[r3] = 0;
        calculateExtraLayoutSpace(wp8Var, iArr);
        int iK2 = this.c.k() + Math.max(0, iArr[0]);
        int iH = this.c.h() + Math.max(0, iArr[r3]);
        if (wp8Var.g && (i10 = this.f250i) != -1 && this.j != Integer.MIN_VALUE && (viewFindViewByPosition = findViewByPosition(i10)) != null) {
            boolean z14 = this.f;
            sh7 sh7Var7 = this.c;
            if (z14) {
                iG = sh7Var7.g() - this.c.b(viewFindViewByPosition);
                iE = this.j;
            } else {
                iE = sh7Var7.e(viewFindViewByPosition) - this.c.k();
                iG = this.j;
            }
            int i13 = iG - iE;
            if (i13 > 0) {
                iK2 += i13;
            } else {
                iH -= i13;
            }
        }
        detachAndScrapAttachedViews(wVar);
        this.b.l = this.c.i() == 0 && this.c.f() == 0;
        this.b.getClass();
        this.b.f257i = 0;
        boolean z15 = dVar3.d;
        int i14 = dVar3.b;
        if (z15) {
            H(i14, dVar3.c);
            e eVar2 = this.b;
            eVar2.f256h = iK2;
            q(wVar, eVar2, wp8Var, false);
            e eVar3 = this.b;
            i7 = eVar3.b;
            int i15 = eVar3.d;
            int i16 = eVar3.c;
            if (i16 > 0) {
                iH += i16;
            }
            G(dVar3.b, dVar3.c);
            e eVar4 = this.b;
            eVar4.f256h = iH;
            eVar4.d += eVar4.e;
            q(wVar, eVar4, wp8Var, false);
            e eVar5 = this.b;
            i6 = eVar5.b;
            int i17 = eVar5.c;
            if (i17 > 0) {
                H(i15, i7);
                e eVar6 = this.b;
                eVar6.f256h = i17;
                q(wVar, eVar6, wp8Var, false);
                i7 = this.b.b;
            }
        } else {
            G(i14, dVar3.c);
            e eVar7 = this.b;
            eVar7.f256h = iH;
            q(wVar, eVar7, wp8Var, false);
            e eVar8 = this.b;
            i6 = eVar8.b;
            int i18 = eVar8.d;
            int i19 = eVar8.c;
            if (i19 > 0) {
                iK2 += i19;
            }
            H(dVar3.b, dVar3.c);
            e eVar9 = this.b;
            eVar9.f256h = iK2;
            eVar9.d += eVar9.e;
            q(wVar, eVar9, wp8Var, false);
            e eVar10 = this.b;
            int i20 = eVar10.b;
            int i21 = eVar10.c;
            if (i21 > 0) {
                G(i18, i6);
                e eVar11 = this.b;
                eVar11.f256h = i21;
                q(wVar, eVar11, wp8Var, false);
                i6 = this.b.b;
            }
            i7 = i20;
        }
        if (getChildCount() > 0) {
            if (this.f ^ z9) {
                int iS2 = s(i6, wVar, wp8Var, true);
                i8 = i7 + iS2;
                i9 = i6 + iS2;
                iS = t(i8, wVar, wp8Var, false);
            } else {
                int iT = t(i7, wVar, wp8Var, true);
                i8 = i7 + iT;
                i9 = i6 + iT;
                iS = s(i9, wVar, wp8Var, false);
            }
            i7 = i8 + iS;
            i6 = i9 + iS;
        }
        if (!wp8Var.k || getChildCount() == 0 || wp8Var.g || !supportsPredictiveItemAnimations()) {
            dVar = dVar3;
        } else {
            List list2 = wVar.d;
            int size = list2.size();
            int position3 = getPosition(getChildAt(0));
            int i22 = 0;
            int iC = 0;
            int iC2 = 0;
            while (i22 < size) {
                c0 c0Var = (c0) list2.get(i22);
                if (c0Var.isRemoved()) {
                    dVar2 = dVar3;
                } else {
                    boolean z16 = c0Var.getLayoutPosition() < position3 ? true : z7;
                    boolean z17 = this.f;
                    dVar2 = dVar3;
                    sh7 sh7Var8 = this.c;
                    View view = c0Var.itemView;
                    if (z16 != z17) {
                        iC += sh7Var8.c(view);
                    } else {
                        iC2 += sh7Var8.c(view);
                    }
                }
                i22++;
                dVar3 = dVar2;
                z7 = false;
            }
            dVar = dVar3;
            this.b.k = list2;
            if (iC > 0) {
                H(getPosition(v()), i7);
                e eVar12 = this.b;
                eVar12.f256h = iC;
                r4 = 0;
                eVar12.c = 0;
                eVar12.a(null);
                q(wVar, this.b, wp8Var, false);
            } else {
                r4 = 0;
            }
            if (iC2 > 0) {
                G(getPosition(u()), i6);
                e eVar13 = this.b;
                eVar13.f256h = iC2;
                eVar13.c = r4;
                list = null;
                eVar13.a(null);
                q(wVar, this.b, wp8Var, r4);
            } else {
                list = null;
            }
            this.b.k = list;
        }
        if (wp8Var.g) {
            dVar.c();
        } else {
            sh7 sh7Var9 = this.c;
            sh7Var9.b = sh7Var9.l();
        }
        this.d = z9;
    }

    @Override // androidx.recyclerview.widget.v
    public final void onLayoutCompleted(wp8 wp8Var) {
        this.k = null;
        this.f250i = -1;
        this.j = Integer.MIN_VALUE;
        this.l.c();
    }

    @Override // androidx.recyclerview.widget.v
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.k = (SavedState) parcelable;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.v
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = this.k;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        if (getChildCount() <= 0) {
            savedState2.a = -1;
            return savedState2;
        }
        ensureLayoutState();
        boolean z = this.d ^ this.f;
        savedState2.c = z;
        if (z) {
            View viewU = u();
            savedState2.b = this.c.g() - this.c.b(viewU);
            savedState2.a = getPosition(viewU);
            return savedState2;
        }
        View viewV = v();
        savedState2.a = getPosition(viewV);
        savedState2.b = this.c.e(viewV) - this.c.k();
        return savedState2;
    }

    @Override // androidx.recyclerview.widget.v
    public final void onScrollStateChanged(int i2) {
        super.onScrollStateChanged(i2);
        this.q = i2;
    }

    public final int p(wp8 wp8Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        sh7 sh7Var = this.c;
        boolean z = !this.f249h;
        return lb0.m(wp8Var, sh7Var, findFirstVisibleChildClosestToStart(z, true), findFirstVisibleChildClosestToEnd(z, true), this, this.f249h);
    }

    @Override // defpackage.ve5
    public final void prepareForDrop(View view, View view2, int i2, int i3) {
        assertNotInLayoutOrScroll("Cannot drop a view during a scroll or layout calculation");
        ensureLayoutState();
        E();
        int position = getPosition(view);
        int position2 = getPosition(view2);
        byte b = position < position2 ? (byte) 1 : (byte) -1;
        boolean z = this.f;
        sh7 sh7Var = this.c;
        if (z) {
            if (b == 1) {
                scrollToPositionWithOffset(position2, sh7Var.g() - (this.c.c(view) + this.c.e(view2)));
                return;
            } else {
                scrollToPositionWithOffset(position2, sh7Var.g() - this.c.b(view2));
                return;
            }
        }
        if (b == -1) {
            scrollToPositionWithOffset(position2, sh7Var.e(view2));
        } else {
            scrollToPositionWithOffset(position2, sh7Var.b(view2) - this.c.c(view));
        }
    }

    /* JADX WARN: Code duplicated, block: B:92:0x0194  */
    /* JADX WARN: Code duplicated, block: B:94:0x019b  */
    public final int q(w wVar, e eVar, wp8 wp8Var, boolean z) {
        int i2;
        View viewE;
        int iD;
        int i3;
        int i4;
        int i5;
        int paddingLeft;
        int iD2;
        int i6;
        int i7;
        int i8;
        int i9 = eVar.c;
        int i10 = eVar.g;
        if (i10 != Integer.MIN_VALUE) {
            if (i9 < 0) {
                eVar.g = i10 + i9;
            }
            B(wVar, eVar);
        }
        int i11 = eVar.c + eVar.f256h;
        while (true) {
            if ((!eVar.l && i11 <= 0) || (i2 = eVar.d) < 0 || i2 >= wp8Var.b()) {
                break;
            }
            xf1 xf1Var = this.m;
            xf1Var.a = 0;
            xf1Var.b = false;
            xf1Var.c = false;
            xf1Var.d = false;
            List list = eVar.k;
            if (list != null) {
                int size = list.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size) {
                        viewE = null;
                        break;
                    }
                    viewE = ((c0) eVar.k.get(i12)).itemView;
                    RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewE.getLayoutParams();
                    if (!layoutParams.isItemRemoved() && eVar.d == layoutParams.getViewLayoutPosition()) {
                        eVar.a(viewE);
                        break;
                    }
                    i12++;
                }
            } else {
                viewE = wVar.e(eVar.d);
                eVar.d += eVar.e;
            }
            if (viewE == null) {
                xf1Var.b = true;
            } else {
                RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) viewE.getLayoutParams();
                List list2 = eVar.k;
                boolean z2 = this.f;
                int i13 = eVar.f;
                if (list2 == null) {
                    if (z2 == (i13 == -1)) {
                        addView(viewE);
                    } else {
                        addView(viewE, 0);
                    }
                } else {
                    if (z2 == (i13 == -1)) {
                        addDisappearingView(viewE);
                    } else {
                        addDisappearingView(viewE, 0);
                    }
                }
                measureChildWithMargins(viewE, 0, 0);
                xf1Var.a = this.c.c(viewE);
                int i14 = this.a;
                Rect rect = this.r;
                if (i14 == 1) {
                    if (!rect.isEmpty() && (viewE instanceof ImageView)) {
                        paddingLeft = rect.left;
                        iD2 = rect.right;
                        xf1Var.a = Math.round(rect.width() * y(viewE));
                    } else if (getLayoutDirection() == 1) {
                        iD2 = getWidth() - getPaddingRight();
                        paddingLeft = iD2 - this.c.d(viewE);
                    } else {
                        paddingLeft = getPaddingLeft();
                        iD2 = this.c.d(viewE) + paddingLeft;
                    }
                    int i15 = eVar.f;
                    iD = eVar.b;
                    int i16 = xf1Var.a;
                    if (i15 == -1) {
                        i5 = iD - i16;
                        int i17 = iD2;
                        i4 = paddingLeft;
                        viewE = viewE;
                        i3 = i17;
                    } else {
                        int i18 = iD2;
                        i4 = paddingLeft;
                        viewE = viewE;
                        i3 = i18;
                        i5 = iD;
                        iD = i16 + iD;
                    }
                } else {
                    int paddingTop = getPaddingTop();
                    iD = this.c.d(viewE) + paddingTop;
                    int i19 = eVar.f;
                    int i20 = eVar.b;
                    int i21 = xf1Var.a;
                    if (i19 == -1) {
                        i4 = i20 - i21;
                        i3 = i20;
                    } else {
                        i3 = i20 + i21;
                        i4 = i20;
                    }
                    i5 = paddingTop;
                }
                layoutDecoratedWithMargins(viewE, i4, i5, i3, iD);
                int i22 = iD;
                int i23 = i5;
                int i24 = i3;
                if (rect.isEmpty() && (viewE instanceof ImageView)) {
                    rect.set(i4, i23, i24, i22);
                }
                if (layoutParams2.isItemRemoved() || layoutParams2.isItemChanged()) {
                    xf1Var.c = true;
                }
                xf1Var.d = viewE.hasFocusable();
            }
            if (xf1Var.b) {
                break;
            }
            int i25 = eVar.b;
            int i26 = xf1Var.a;
            eVar.b = (eVar.f * i26) + i25;
            if (xf1Var.c && eVar.k == null) {
                if (!wp8Var.g) {
                }
                i6 = eVar.g;
                if (i6 != Integer.MIN_VALUE) {
                    i7 = i6 + i26;
                    eVar.g = i7;
                    i8 = eVar.c;
                    if (i8 < 0) {
                        eVar.g = i7 + i8;
                    }
                    B(wVar, eVar);
                }
                if (!z && xf1Var.d) {
                    break;
                }
            }
            eVar.c -= i26;
            i11 -= i26;
            i6 = eVar.g;
            if (i6 != Integer.MIN_VALUE) {
                i7 = i6 + i26;
                eVar.g = i7;
                i8 = eVar.c;
                if (i8 < 0) {
                    eVar.g = i7 + i8;
                }
                B(wVar, eVar);
            }
            if (!z) {
            }
        }
        return i9 - eVar.c;
    }

    public final View r(int i2, int i3, int i4) {
        ensureLayoutState();
        int iK = this.c.k();
        int iG = this.c.g();
        int i5 = i3 > i2 ? 1 : -1;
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
                    if (this.c.e(childAt) < iG && this.c.b(childAt) >= iK) {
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

    public final int s(int i2, w wVar, wp8 wp8Var, boolean z) {
        int iG;
        int iG2 = this.c.g() - i2;
        if (iG2 <= 0) {
            return 0;
        }
        int i3 = -scrollBy(-iG2, wVar, wp8Var);
        int i4 = i2 + i3;
        if (!z || (iG = this.c.g() - i4) <= 0) {
            return i3;
        }
        this.c.p(iG);
        return iG + i3;
    }

    public final int scrollBy(int i2, w wVar, wp8 wp8Var) {
        if (getChildCount() == 0 || i2 == 0) {
            return 0;
        }
        ensureLayoutState();
        this.b.a = true;
        int i3 = i2 > 0 ? 1 : -1;
        int iAbs = Math.abs(i2);
        F(i3, iAbs, true, wp8Var);
        e eVar = this.b;
        int iQ = q(wVar, eVar, wp8Var, false) + eVar.g;
        if (iQ < 0) {
            return 0;
        }
        if (iAbs > iQ) {
            i2 = i3 * iQ;
        }
        this.c.p(-i2);
        this.b.j = i2;
        return i2;
    }

    @Override // androidx.recyclerview.widget.v
    public final int scrollHorizontallyBy(int i2, w wVar, wp8 wp8Var) {
        if (this.a != 1) {
            return scrollBy(i2, wVar, wp8Var);
        }
        Rect rect = this.r;
        if (rect.isEmpty()) {
            return 0;
        }
        int i3 = rect.left;
        int i4 = i3 - i2;
        int i5 = rect.right;
        int iX = i5 - i2;
        if (i4 > 0) {
            iX = i5 - i3;
            i2 = i3;
            i4 = 0;
        } else if (iX < x()) {
            i2 = rect.right - x();
            i4 = rect.left - i2;
            iX = x();
        }
        if (i2 == 0) {
            return 0;
        }
        rect.left = i4;
        rect.right = iX;
        offsetChildrenHorizontal(-i2);
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt != null && !(childAt instanceof ImageView)) {
                childAt.offsetLeftAndRight(i2);
            }
        }
        return i2;
    }

    @Override // androidx.recyclerview.widget.v
    public final void scrollToPosition(int i2) {
        this.r.setEmpty();
        this.t = -1.0f;
        this.s = -1.0f;
        this.f250i = i2;
        this.j = Integer.MIN_VALUE;
        SavedState savedState = this.k;
        if (savedState != null) {
            savedState.a = -1;
        }
        requestLayout();
    }

    public final void scrollToPositionWithOffset(int i2, int i3) {
        this.r.setEmpty();
        this.t = -1.0f;
        this.s = -1.0f;
        this.f250i = i2;
        this.j = i3;
        SavedState savedState = this.k;
        if (savedState != null) {
            savedState.a = -1;
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.v
    public final int scrollVerticallyBy(int i2, w wVar, wp8 wp8Var) {
        if (this.a == 0) {
            return 0;
        }
        int iScrollBy = scrollBy(i2, wVar, wp8Var);
        int i3 = this.q;
        int i4 = this.p;
        if (i3 == 2) {
            this.p = 0;
            return iScrollBy;
        }
        this.p = i4 + i2;
        return iScrollBy;
    }

    public final void setOrientation(int i2) {
        if (i2 != 0 && i2 != 1) {
            zg0.p(dv9.h("invalid orientation:", i2));
            return;
        }
        assertNotInLayoutOrScroll(null);
        if (i2 != this.a || this.c == null) {
            sh7 sh7VarA = sh7.a(this, i2);
            this.c = sh7VarA;
            this.l.a = sh7VarA;
            this.a = i2;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.v
    public final boolean shouldMeasureTwice() {
        return (getHeightMode() == 1073741824 || getWidthMode() == 1073741824 || !hasFlexibleChildInBothOrientations()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.v
    public final void smoothScrollToPosition(RecyclerView recyclerView, wp8 wp8Var, int i2) {
        l lVar = new l(recyclerView.getContext());
        lVar.setTargetPosition(i2);
        startSmoothScroll(lVar);
    }

    @Override // androidx.recyclerview.widget.v
    public final boolean supportsPredictiveItemAnimations() {
        return this.k == null && this.d == this.g;
    }

    public final int t(int i2, w wVar, wp8 wp8Var, boolean z) {
        int iK;
        int iK2 = i2 - this.c.k();
        if (iK2 <= 0) {
            return 0;
        }
        int i3 = -scrollBy(iK2, wVar, wp8Var);
        int i4 = i2 + i3;
        if (!z || (iK = i4 - this.c.k()) <= 0) {
            return i3;
        }
        this.c.p(-iK);
        return i3 - iK;
    }

    public final View u() {
        return getChildAt(this.f ? 0 : getChildCount() - 1);
    }

    public final View v() {
        return getChildAt(this.f ? getChildCount() - 1 : 0);
    }

    public final ComicImageView w(int i2, int i3) {
        View view = null;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof ComicImageView) {
                if (new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()).contains(i2, i3)) {
                    return (ComicImageView) childAt;
                }
                view = childAt;
            }
        }
        return (ComicImageView) view;
    }

    public final int x() {
        return (getWidth() - getPaddingRight()) - getPaddingLeft();
    }

    public final void z(int i2, int i3, boolean z, int i4, int i5, int i6, int i7) {
        int iC;
        int iC2;
        int i8 = i4 - i2;
        if (z) {
            int i9 = i5;
            while (i6 < i7) {
                int i10 = i2;
                View childAt = getChildAt(i6);
                if (childAt != null) {
                    if (childAt instanceof ImageView) {
                        iC2 = Math.round(i8 * y(childAt)) + i9;
                        layoutDecoratedWithMargins(childAt, i10, i9, i4, iC2);
                    } else {
                        iC2 = this.c.c(childAt) + i9;
                        layoutDecoratedWithMargins(childAt, childAt.getLeft(), i9, childAt.getRight(), iC2);
                    }
                    i9 = iC2;
                } else {
                    i10 = i10;
                    i4 = i4;
                }
                i6++;
                i2 = i10;
                i4 = i4;
            }
            return;
        }
        int i11 = i2;
        int i12 = i3;
        while (true) {
            i4 = i4;
            if (i6 < i7) {
                return;
            }
            View childAt2 = getChildAt(i6);
            if (childAt2 != null) {
                if (childAt2 instanceof ImageView) {
                    iC = i12 - Math.round(i8 * y(childAt2));
                    layoutDecoratedWithMargins(childAt2, i11, iC, i4, i12);
                } else {
                    iC = i12 - this.c.c(childAt2);
                    layoutDecoratedWithMargins(childAt2, childAt2.getLeft(), iC, childAt2.getRight(), i12);
                }
                i12 = iC;
            } else {
                i11 = i11;
                i4 = i4;
            }
            i6--;
            i11 = i11;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new f();
        public int a;
        public int b;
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
            parcel.writeInt(this.b);
            parcel.writeInt(this.c ? 1 : 0);
        }

        public SavedState() {
        }
    }

    public ComicLayoutManager() {
        this.a = 1;
        this.e = false;
        this.f = false;
        this.g = false;
        this.f249h = true;
        this.f250i = -1;
        this.j = Integer.MIN_VALUE;
        this.k = null;
        this.l = new d();
        this.m = new xf1();
        this.n = 2;
        this.o = new int[2];
        this.p = 0;
        this.q = 0;
        this.r = new Rect();
        this.s = -1.0f;
        this.t = -1.0f;
        this.u = new Matrix();
        this.v = new RectF();
        setOrientation(1);
        assertNotInLayoutOrScroll(null);
        if (this.e) {
            this.e = false;
            requestLayout();
        }
    }
}
