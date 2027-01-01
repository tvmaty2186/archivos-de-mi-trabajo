package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import defpackage.gi5;
import defpackage.lb0;
import defpackage.np5;
import defpackage.np8;
import defpackage.sh7;
import defpackage.vp8;
import defpackage.vt9;
import defpackage.wp8;
import defpackage.yz0;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class StaggeredGridLayoutManager extends v implements vp8 {
    public int a;
    public g0[] b;
    public final sh7 c;
    public final sh7 d;
    public final int e;
    public int f;
    public final np5 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f252h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f253i;
    public BitSet j;
    public int k;
    public int l;
    public final e0 m;
    public final int n;
    public boolean o;
    public boolean p;
    public SavedState q;
    public int r;
    public final Rect s;
    public final vt9 t;
    public boolean u;
    public final boolean v;
    public int[] w;
    public final gi5 x;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class LayoutParams extends RecyclerView.LayoutParams {
        public g0 e;
        public boolean f;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public final int a() {
            g0 g0Var = this.e;
            if (g0Var == null) {
                return -1;
            }
            return g0Var.e;
        }

        public final void c() {
            this.f = true;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i2, int i3) {
        this.a = -1;
        this.f252h = false;
        this.f253i = false;
        this.k = -1;
        this.l = Integer.MIN_VALUE;
        this.m = new e0();
        this.n = 2;
        this.s = new Rect();
        this.t = new vt9(this);
        this.u = false;
        this.v = true;
        this.x = new gi5(this, 25);
        RecyclerView$LayoutManager$Properties properties = v.getProperties(context, attributeSet, i2, i3);
        int i4 = properties.orientation;
        if (i4 != 0 && i4 != 1) {
            zg0.p("invalid orientation.");
            throw null;
        }
        assertNotInLayoutOrScroll(null);
        if (i4 != this.e) {
            this.e = i4;
            sh7 sh7Var = this.c;
            this.c = this.d;
            this.d = sh7Var;
            requestLayout();
        }
        L(properties.spanCount);
        boolean z = properties.reverseLayout;
        assertNotInLayoutOrScroll(null);
        SavedState savedState = this.q;
        if (savedState != null && savedState.f254h != z) {
            savedState.f254h = z;
        }
        this.f252h = z;
        requestLayout();
        this.g = new np5();
        this.c = sh7.a(this, this.e);
        this.d = sh7.a(this, 1 - this.e);
    }

    public static int P(int i2, int i3, int i4) {
        int mode;
        return (!(i3 == 0 && i4 == 0) && ((mode = View.MeasureSpec.getMode(i2)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - i3) - i4), mode) : i2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0033  */
    /* JADX WARN: Code duplicated, block: B:21:0x0037  */
    /* JADX WARN: Code duplicated, block: B:24:0x003d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0041  */
    /* JADX WARN: Code duplicated, block: B:27:0x0046  */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    public final void A(int i2, int i3, int i4) {
        int i5;
        int i6;
        e0 e0Var;
        int iX;
        int iX2 = this.f253i ? x() : w();
        if (i4 == 8) {
            if (i2 < i3) {
                i5 = i3 + 1;
            } else {
                i5 = i2 + 1;
                i6 = i3;
            }
            e0Var = this.m;
            e0Var.g(i6);
            if (i4 != 1) {
                e0Var.h(i2, i3);
            } else if (i4 != 2) {
                e0Var.i(i2, i3);
            } else if (i4 == 8) {
                e0Var.i(i2, 1);
                e0Var.h(i3, 1);
            }
            if (i5 <= iX2) {
                return;
            }
            if (this.f253i) {
                iX = w();
            } else {
                iX = x();
            }
            if (i6 <= iX) {
                requestLayout();
            }
        }
        i5 = i2 + i3;
        i6 = i2;
        e0Var = this.m;
        e0Var.g(i6);
        if (i4 != 1) {
            e0Var.h(i2, i3);
        } else if (i4 != 2) {
            e0Var.i(i2, i3);
        } else if (i4 == 8) {
            e0Var.i(i2, 1);
            e0Var.h(i3, 1);
        }
        if (i5 <= iX2) {
            return;
        }
        if (this.f253i) {
            iX = w();
        } else {
            iX = x();
        }
        if (i6 <= iX) {
            requestLayout();
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008f  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:60:0x00de  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00e2 A[SYNTHETIC] */
    public final View B() {
        int i2;
        View childAt;
        int iE;
        int iE2;
        boolean z;
        boolean z2;
        int iB;
        int iB2;
        boolean z3;
        boolean z4;
        int childCount = getChildCount();
        int i3 = childCount - 1;
        BitSet bitSet = new BitSet(this.a);
        bitSet.set(0, this.a, true);
        byte b = (this.e == 1 && isLayoutRTL()) ? (byte) 1 : (byte) -1;
        if (this.f253i) {
            childCount = -1;
        } else {
            i3 = 0;
        }
        int i4 = i3 < childCount ? 1 : -1;
        while (i3 != childCount) {
            View childAt2 = getChildAt(i3);
            LayoutParams layoutParams = (LayoutParams) childAt2.getLayoutParams();
            boolean z5 = bitSet.get(layoutParams.e.e);
            sh7 sh7Var = this.c;
            if (z5) {
                g0 g0Var = layoutParams.e;
                if (this.f253i) {
                    int i5 = g0Var.c;
                    if (i5 == Integer.MIN_VALUE) {
                        g0Var.b();
                        i5 = g0Var.c;
                    }
                    if (i5 < sh7Var.g()) {
                        z3 = ((LayoutParams) ((View) yz0.e(1, g0Var.a)).getLayoutParams()).f;
                        z4 = !z3;
                    } else {
                        z4 = false;
                    }
                } else {
                    int i6 = g0Var.b;
                    if (i6 == Integer.MIN_VALUE) {
                        g0Var.c();
                        i6 = g0Var.b;
                    }
                    if (i6 > sh7Var.k()) {
                        z3 = ((LayoutParams) ((View) g0Var.a.get(0)).getLayoutParams()).f;
                        z4 = !z3;
                    } else {
                        z4 = false;
                    }
                }
                if (!z4) {
                    bitSet.clear(layoutParams.e.e);
                    if (!layoutParams.f && (i2 = i3 + i4) != childCount) {
                        childAt = getChildAt(i2);
                        if (this.f253i) {
                            iB = sh7Var.b(childAt2);
                            iB2 = sh7Var.b(childAt);
                            if (iB >= iB2) {
                                if (iB == iB2) {
                                    if (layoutParams.e.e - ((LayoutParams) childAt.getLayoutParams()).e.e < 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (b < 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z != z2) {
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else {
                            iE = sh7Var.e(childAt2);
                            iE2 = sh7Var.e(childAt);
                            if (iE <= iE2) {
                                if (iE == iE2) {
                                    if (layoutParams.e.e - ((LayoutParams) childAt.getLayoutParams()).e.e < 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (b < 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z != z2) {
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                    i3 += i4;
                }
            } else {
                if (!layoutParams.f) {
                    childAt = getChildAt(i2);
                    if (this.f253i) {
                        iB = sh7Var.b(childAt2);
                        iB2 = sh7Var.b(childAt);
                        if (iB >= iB2) {
                            if (iB == iB2) {
                                if (layoutParams.e.e - ((LayoutParams) childAt.getLayoutParams()).e.e < 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (b < 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z != z2) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iE = sh7Var.e(childAt2);
                        iE2 = sh7Var.e(childAt);
                        if (iE <= iE2) {
                            if (iE == iE2) {
                                if (layoutParams.e.e - ((LayoutParams) childAt.getLayoutParams()).e.e < 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (b < 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z != z2) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i3 += i4;
            }
            return childAt2;
        }
        return null;
    }

    public final void C(View view, int i2, int i3) {
        Rect rect = this.s;
        calculateItemDecorationsForChild(view, rect);
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int iP = P(i2, ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + rect.right);
        int iP2 = P(i3, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + rect.bottom);
        if (shouldMeasureChild(view, iP, iP2, layoutParams)) {
            view.measure(iP, iP2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x018e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0190  */
    /* JADX WARN: Code duplicated, block: B:123:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:131:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:133:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:258:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:269:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x01de A[SYNTHETIC] */
    public final void D(w wVar, wp8 wp8Var, boolean z) {
        boolean z2;
        SavedState savedState;
        g0[] g0VarArr;
        int childCount;
        int i2;
        int position;
        int position2;
        int childCount2;
        int i3;
        boolean z3;
        SavedState savedState2 = this.q;
        vt9 vt9Var = this.t;
        if (!(savedState2 == null && this.k == -1) && wp8Var.b() == 0) {
            removeAndRecycleAllViews(wVar);
            vt9Var.a();
            return;
        }
        boolean z4 = vt9Var.e;
        StaggeredGridLayoutManager staggeredGridLayoutManager = vt9Var.g;
        boolean z5 = (z4 && this.k == -1 && this.q == null) ? false : true;
        e0 e0Var = this.m;
        if (z5) {
            vt9Var.a();
            SavedState savedState3 = this.q;
            sh7 sh7Var = this.c;
            if (savedState3 != null) {
                int i4 = savedState3.c;
                if (i4 > 0) {
                    if (i4 == this.a) {
                        for (int i5 = 0; i5 < this.a; i5++) {
                            this.b[i5].d();
                            SavedState savedState4 = this.q;
                            int iG = savedState4.d[i5];
                            if (iG != Integer.MIN_VALUE) {
                                iG += savedState4.f255i ? sh7Var.g() : sh7Var.k();
                            }
                            g0 g0Var = this.b[i5];
                            g0Var.b = iG;
                            g0Var.c = iG;
                        }
                    } else {
                        savedState3.d = null;
                        savedState3.c = 0;
                        savedState3.e = 0;
                        savedState3.f = null;
                        savedState3.g = null;
                        savedState3.a = savedState3.b;
                    }
                }
                SavedState savedState5 = this.q;
                this.p = savedState5.j;
                boolean z6 = savedState5.f254h;
                assertNotInLayoutOrScroll(null);
                SavedState savedState6 = this.q;
                if (savedState6 != null && savedState6.f254h != z6) {
                    savedState6.f254h = z6;
                }
                this.f252h = z6;
                requestLayout();
                J();
                SavedState savedState7 = this.q;
                int i6 = savedState7.a;
                if (i6 != -1) {
                    this.k = i6;
                    vt9Var.c = savedState7.f255i;
                } else {
                    vt9Var.c = this.f253i;
                }
                if (savedState7.e > 1) {
                    e0Var.a = savedState7.f;
                    e0Var.b = savedState7.g;
                }
            } else {
                J();
                vt9Var.c = this.f253i;
            }
            if (wp8Var.g || (i3 = this.k) == -1) {
                if (this.o) {
                    int iB = wp8Var.b();
                    childCount2 = getChildCount() - 1;
                    while (true) {
                        if (childCount2 < 0) {
                            position2 = 0;
                            break;
                        }
                        position2 = getPosition(getChildAt(childCount2));
                        if (position2 < 0 && position2 < iB) {
                            break;
                        } else {
                            childCount2--;
                        }
                    }
                } else {
                    int iB2 = wp8Var.b();
                    childCount = getChildCount();
                    i2 = 0;
                    while (true) {
                        if (i2 >= childCount) {
                            position2 = 0;
                            break;
                        }
                        position = getPosition(getChildAt(i2));
                        if (position < 0 && position < iB2) {
                            position2 = position;
                            break;
                        }
                        i2++;
                    }
                }
                vt9Var.a = position2;
                vt9Var.b = Integer.MIN_VALUE;
            } else if (i3 < 0 || i3 >= wp8Var.b()) {
                this.k = -1;
                this.l = Integer.MIN_VALUE;
                if (this.o) {
                    int iB3 = wp8Var.b();
                    childCount2 = getChildCount() - 1;
                    while (true) {
                        if (childCount2 < 0) {
                            position2 = 0;
                            break;
                        } else {
                            position2 = getPosition(getChildAt(childCount2));
                            if (position2 < 0) {
                            }
                            childCount2--;
                        }
                    }
                } else {
                    int iB4 = wp8Var.b();
                    childCount = getChildCount();
                    i2 = 0;
                    while (true) {
                        if (i2 >= childCount) {
                            position2 = 0;
                            break;
                        } else {
                            position = getPosition(getChildAt(i2));
                            if (position < 0) {
                            }
                            i2++;
                        }
                    }
                }
                vt9Var.a = position2;
                vt9Var.b = Integer.MIN_VALUE;
            } else {
                SavedState savedState8 = this.q;
                if (savedState8 == null || savedState8.a == -1 || savedState8.c < 1) {
                    View viewFindViewByPosition = findViewByPosition(this.k);
                    if (viewFindViewByPosition != null) {
                        vt9Var.a = this.f253i ? x() : w();
                        if (this.l != Integer.MIN_VALUE) {
                            if (vt9Var.c) {
                                vt9Var.b = (sh7Var.g() - this.l) - sh7Var.b(viewFindViewByPosition);
                            } else {
                                vt9Var.b = (sh7Var.k() + this.l) - sh7Var.e(viewFindViewByPosition);
                            }
                        } else if (sh7Var.c(viewFindViewByPosition) > sh7Var.l()) {
                            vt9Var.b = vt9Var.c ? sh7Var.g() : sh7Var.k();
                        } else {
                            int iE = sh7Var.e(viewFindViewByPosition) - sh7Var.k();
                            if (iE < 0) {
                                vt9Var.b = -iE;
                            } else {
                                int iG2 = sh7Var.g() - sh7Var.b(viewFindViewByPosition);
                                if (iG2 < 0) {
                                    vt9Var.b = iG2;
                                } else {
                                    vt9Var.b = Integer.MIN_VALUE;
                                }
                            }
                        }
                    } else {
                        int i7 = this.k;
                        vt9Var.a = i7;
                        int i8 = this.l;
                        if (i8 == Integer.MIN_VALUE) {
                            if (getChildCount() != 0) {
                                if ((i7 < w()) != this.f253i) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                            } else if (this.f253i) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            vt9Var.c = z3;
                            sh7 sh7Var2 = staggeredGridLayoutManager.c;
                            vt9Var.b = z3 ? sh7Var2.g() : sh7Var2.k();
                        } else {
                            boolean z7 = vt9Var.c;
                            sh7 sh7Var3 = staggeredGridLayoutManager.c;
                            if (z7) {
                                vt9Var.b = sh7Var3.g() - i8;
                            } else {
                                vt9Var.b = sh7Var3.k() + i8;
                            }
                        }
                        vt9Var.d = true;
                    }
                } else {
                    vt9Var.b = Integer.MIN_VALUE;
                    vt9Var.a = this.k;
                }
            }
            vt9Var.e = true;
        }
        if (this.q == null && this.k == -1 && (vt9Var.c != this.o || isLayoutRTL() != this.p)) {
            e0Var.b();
            vt9Var.d = true;
        }
        if (getChildCount() > 0 && ((savedState = this.q) == null || savedState.c < 1)) {
            if (vt9Var.d) {
                for (int i9 = 0; i9 < this.a; i9++) {
                    this.b[i9].d();
                    int i10 = vt9Var.b;
                    if (i10 != Integer.MIN_VALUE) {
                        g0 g0Var2 = this.b[i9];
                        g0Var2.b = i10;
                        g0Var2.c = i10;
                    }
                }
            } else if (z5 || vt9Var.f == null) {
                int i11 = 0;
                while (true) {
                    int i12 = this.a;
                    g0VarArr = this.b;
                    if (i11 >= i12) {
                        break;
                    }
                    g0 g0Var3 = g0VarArr[i11];
                    boolean z8 = this.f253i;
                    int i13 = vt9Var.b;
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = g0Var3.f;
                    int iH = z8 ? g0Var3.h(Integer.MIN_VALUE) : g0Var3.j(Integer.MIN_VALUE);
                    g0Var3.d();
                    if (iH != Integer.MIN_VALUE && ((!z8 || iH >= staggeredGridLayoutManager2.c.g()) && (z8 || iH <= staggeredGridLayoutManager2.c.k()))) {
                        if (i13 != Integer.MIN_VALUE) {
                            iH += i13;
                        }
                        g0Var3.c = iH;
                        g0Var3.b = iH;
                    }
                    i11++;
                }
                int length = g0VarArr.length;
                int[] iArr = vt9Var.f;
                if (iArr == null || iArr.length < length) {
                    vt9Var.f = new int[staggeredGridLayoutManager.b.length];
                }
                for (int i14 = 0; i14 < length; i14++) {
                    vt9Var.f[i14] = g0VarArr[i14].j(Integer.MIN_VALUE);
                }
            } else {
                for (int i15 = 0; i15 < this.a; i15++) {
                    g0 g0Var4 = this.b[i15];
                    g0Var4.d();
                    int i16 = vt9Var.f[i15];
                    g0Var4.b = i16;
                    g0Var4.c = i16;
                }
            }
        }
        detachAndScrapAttachedViews(wVar);
        np5 np5Var = this.g;
        np5Var.a = false;
        this.u = false;
        sh7 sh7Var4 = this.d;
        int iL = sh7Var4.l();
        this.f = iL / this.a;
        this.r = View.MeasureSpec.makeMeasureSpec(iL, sh7Var4.i());
        N(vt9Var.a, wp8Var);
        if (vt9Var.c) {
            K(-1);
            p(wVar, np5Var, wp8Var);
            K(1);
            np5Var.c = vt9Var.a + np5Var.d;
            p(wVar, np5Var, wp8Var);
        } else {
            K(1);
            p(wVar, np5Var, wp8Var);
            K(-1);
            np5Var.c = vt9Var.a + np5Var.d;
            p(wVar, np5Var, wp8Var);
        }
        if (sh7Var4.i() != 1073741824) {
            int childCount3 = getChildCount();
            float fMax = 0.0f;
            for (int i17 = 0; i17 < childCount3; i17++) {
                View childAt = getChildAt(i17);
                float fC = sh7Var4.c(childAt);
                if (fC >= fMax) {
                    if (((LayoutParams) childAt.getLayoutParams()).f) {
                        fC = (fC * 1.0f) / this.a;
                    }
                    fMax = Math.max(fMax, fC);
                }
            }
            int i18 = this.f;
            int iRound = Math.round(fMax * this.a);
            if (sh7Var4.i() == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, sh7Var4.l());
            }
            this.f = iRound / this.a;
            this.r = View.MeasureSpec.makeMeasureSpec(iRound, sh7Var4.i());
            if (this.f != i18) {
                for (int i19 = 0; i19 < childCount3; i19++) {
                    View childAt2 = getChildAt(i19);
                    LayoutParams layoutParams = (LayoutParams) childAt2.getLayoutParams();
                    if (!layoutParams.f) {
                        boolean zIsLayoutRTL = isLayoutRTL();
                        int i20 = this.e;
                        if (zIsLayoutRTL && i20 == 1) {
                            int i21 = -((this.a - 1) - layoutParams.e.e);
                            childAt2.offsetLeftAndRight((this.f * i21) - (i21 * i18));
                        } else {
                            int i22 = layoutParams.e.e;
                            int i23 = this.f * i22;
                            int i24 = i22 * i18;
                            if (i20 == 1) {
                                childAt2.offsetLeftAndRight(i23 - i24);
                            } else {
                                childAt2.offsetTopAndBottom(i23 - i24);
                            }
                        }
                    }
                }
            }
        }
        if (getChildCount() > 0) {
            if (this.f253i) {
                u(wVar, wp8Var, true);
                v(wVar, wp8Var, false);
            } else {
                v(wVar, wp8Var, true);
                u(wVar, wp8Var, false);
            }
        }
        if (z && !wp8Var.g && this.n != 0 && getChildCount() > 0 && (this.u || B() != null)) {
            removeCallbacks(this.x);
            z2 = n();
        }
        if (wp8Var.g) {
            vt9Var.a();
        }
        this.o = vt9Var.c;
        this.p = isLayoutRTL();
        if (z2) {
            vt9Var.a();
            D(wVar, wp8Var, false);
        }
    }

    public final boolean E(int i2) {
        if (this.e == 0) {
            return (i2 == -1) != this.f253i;
        }
        return ((i2 == -1) == this.f253i) == isLayoutRTL();
    }

    public final void F(int i2, wp8 wp8Var) {
        int iW;
        int i3;
        if (i2 > 0) {
            iW = x();
            i3 = 1;
        } else {
            iW = w();
            i3 = -1;
        }
        np5 np5Var = this.g;
        np5Var.a = true;
        N(iW, wp8Var);
        K(i3);
        np5Var.c = iW + np5Var.d;
        np5Var.b = Math.abs(i2);
    }

    public final void G(w wVar, np5 np5Var) {
        if (!np5Var.a || np5Var.f3747i) {
            return;
        }
        int i2 = np5Var.b;
        int i3 = np5Var.e;
        if (i2 == 0) {
            if (i3 == -1) {
                H(np5Var.g, wVar);
                return;
            } else {
                I(np5Var.f, wVar);
                return;
            }
        }
        int i4 = 1;
        if (i3 == -1) {
            int i5 = np5Var.f;
            int iJ = this.b[0].j(i5);
            while (i4 < this.a) {
                int iJ2 = this.b[i4].j(i5);
                if (iJ2 > iJ) {
                    iJ = iJ2;
                }
                i4++;
            }
            int i6 = i5 - iJ;
            int iMin = np5Var.g;
            if (i6 >= 0) {
                iMin -= Math.min(i6, np5Var.b);
            }
            H(iMin, wVar);
            return;
        }
        int i7 = np5Var.g;
        int iH = this.b[0].h(i7);
        while (i4 < this.a) {
            int iH2 = this.b[i4].h(i7);
            if (iH2 < iH) {
                iH = iH2;
            }
            i4++;
        }
        int i8 = iH - np5Var.g;
        int iMin2 = np5Var.f;
        if (i8 >= 0) {
            iMin2 += Math.min(i8, np5Var.b);
        }
        I(iMin2, wVar);
    }

    public final void H(int i2, w wVar) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            sh7 sh7Var = this.c;
            if (sh7Var.e(childAt) < i2 || sh7Var.o(childAt) < i2) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (layoutParams.f) {
                for (int i3 = 0; i3 < this.a; i3++) {
                    if (this.b[i3].a.size() == 1) {
                        return;
                    }
                }
                for (int i4 = 0; i4 < this.a; i4++) {
                    this.b[i4].k();
                }
            } else if (layoutParams.e.a.size() == 1) {
                return;
            } else {
                layoutParams.e.k();
            }
            removeAndRecycleView(childAt, wVar);
        }
    }

    public final void I(int i2, w wVar) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            sh7 sh7Var = this.c;
            if (sh7Var.b(childAt) > i2 || sh7Var.n(childAt) > i2) {
                return;
            }
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (layoutParams.f) {
                for (int i3 = 0; i3 < this.a; i3++) {
                    if (this.b[i3].a.size() == 1) {
                        return;
                    }
                }
                for (int i4 = 0; i4 < this.a; i4++) {
                    this.b[i4].l();
                }
            } else if (layoutParams.e.a.size() == 1) {
                return;
            } else {
                layoutParams.e.l();
            }
            removeAndRecycleView(childAt, wVar);
        }
    }

    public final void J() {
        if (this.e == 1 || !isLayoutRTL()) {
            this.f253i = this.f252h;
        } else {
            this.f253i = !this.f252h;
        }
    }

    public final void K(int i2) {
        np5 np5Var = this.g;
        np5Var.e = i2;
        np5Var.d = this.f253i != (i2 == -1) ? -1 : 1;
    }

    public final void L(int i2) {
        assertNotInLayoutOrScroll(null);
        if (i2 != this.a) {
            this.m.b();
            requestLayout();
            this.a = i2;
            this.j = new BitSet(this.a);
            this.b = new g0[this.a];
            for (int i3 = 0; i3 < this.a; i3++) {
                this.b[i3] = new g0(this, i3);
            }
            requestLayout();
        }
    }

    public final void M(int i2, int i3) {
        for (int i4 = 0; i4 < this.a; i4++) {
            if (!this.b[i4].a.isEmpty()) {
                O(this.b[i4], i2, i3);
            }
        }
    }

    public final void N(int i2, wp8 wp8Var) {
        int iL;
        int iL2;
        int i3;
        np5 np5Var = this.g;
        boolean z = false;
        np5Var.b = 0;
        np5Var.c = i2;
        if (!isSmoothScrolling() || (i3 = wp8Var.a) == -1) {
            iL = 0;
            iL2 = 0;
        } else {
            boolean z2 = this.f253i;
            boolean z3 = i3 < i2;
            sh7 sh7Var = this.c;
            if (z2 == z3) {
                iL = sh7Var.l();
                iL2 = 0;
            } else {
                iL2 = sh7Var.l();
                iL = 0;
            }
        }
        if (getClipToPadding()) {
            np5Var.f = this.c.k() - iL2;
            np5Var.g = this.c.g() + iL;
        } else {
            np5Var.g = this.c.f() + iL;
            np5Var.f = -iL2;
        }
        np5Var.f3746h = false;
        np5Var.a = true;
        if (this.c.i() == 0 && this.c.f() == 0) {
            z = true;
        }
        np5Var.f3747i = z;
    }

    public final void O(g0 g0Var, int i2, int i3) {
        int i4 = g0Var.d;
        int i5 = g0Var.e;
        if (i2 == -1) {
            int i6 = g0Var.b;
            if (i6 == Integer.MIN_VALUE) {
                g0Var.c();
                i6 = g0Var.b;
            }
            if (i6 + i4 <= i3) {
                this.j.set(i5, false);
                return;
            }
            return;
        }
        int i7 = g0Var.c;
        if (i7 == Integer.MIN_VALUE) {
            g0Var.b();
            i7 = g0Var.c;
        }
        if (i7 - i4 >= i3) {
            this.j.set(i5, false);
        }
    }

    @Override // androidx.recyclerview.widget.v
    public final void assertNotInLayoutOrScroll(String str) {
        if (this.q == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    @Override // androidx.recyclerview.widget.v
    public final boolean canScrollHorizontally() {
        return this.e == 0;
    }

    @Override // androidx.recyclerview.widget.v
    public final boolean canScrollVertically() {
        return this.e == 1;
    }

    @Override // androidx.recyclerview.widget.v
    public final boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.v
    public final void collectAdjacentPrefetchPositions(int i2, int i3, wp8 wp8Var, np8 np8Var) {
        np5 np5Var;
        int iH;
        int iJ;
        if (this.e != 0) {
            i2 = i3;
        }
        if (getChildCount() == 0 || i2 == 0) {
            return;
        }
        F(i2, wp8Var);
        int[] iArr = this.w;
        if (iArr == null || iArr.length < this.a) {
            this.w = new int[this.a];
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int i6 = this.a;
            np5Var = this.g;
            if (i4 >= i6) {
                break;
            }
            if (np5Var.d == -1) {
                iH = np5Var.f;
                iJ = this.b[i4].j(iH);
            } else {
                iH = this.b[i4].h(np5Var.g);
                iJ = np5Var.g;
            }
            int i7 = iH - iJ;
            if (i7 >= 0) {
                this.w[i5] = i7;
                i5++;
            }
            i4++;
        }
        Arrays.sort(this.w, 0, i5);
        for (int i8 = 0; i8 < i5; i8++) {
            int i9 = np5Var.c;
            if (i9 < 0 || i9 >= wp8Var.b()) {
                return;
            }
            ((g) np8Var).a(np5Var.c, this.w[i8]);
            np5Var.c += np5Var.d;
        }
    }

    @Override // androidx.recyclerview.widget.v
    public final int computeHorizontalScrollExtent(wp8 wp8Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        boolean z = !this.v;
        return lb0.k(wp8Var, this.c, r(z), q(z), this, this.v);
    }

    @Override // androidx.recyclerview.widget.v
    public final int computeHorizontalScrollOffset(wp8 wp8Var) {
        return o(wp8Var);
    }

    @Override // androidx.recyclerview.widget.v
    public final int computeHorizontalScrollRange(wp8 wp8Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        boolean z = !this.v;
        return lb0.m(wp8Var, this.c, r(z), q(z), this, this.v);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000c  */
    @Override // defpackage.vp8
    public final PointF computeScrollVectorForPosition(int i2) {
        int i3 = -1;
        if (getChildCount() != 0) {
            if ((i2 < w()) == this.f253i) {
                i3 = 1;
            }
        } else if (this.f253i) {
            i3 = 1;
        }
        PointF pointF = new PointF();
        if (i3 == 0) {
            return null;
        }
        if (this.e == 0) {
            pointF.x = i3;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = i3;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.v
    public final int computeVerticalScrollExtent(wp8 wp8Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        boolean z = !this.v;
        return lb0.k(wp8Var, this.c, r(z), q(z), this, this.v);
    }

    @Override // androidx.recyclerview.widget.v
    public final int computeVerticalScrollOffset(wp8 wp8Var) {
        return o(wp8Var);
    }

    @Override // androidx.recyclerview.widget.v
    public final int computeVerticalScrollRange(wp8 wp8Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        boolean z = !this.v;
        return lb0.m(wp8Var, this.c, r(z), q(z), this, this.v);
    }

    @Override // androidx.recyclerview.widget.v
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return this.e == 0 ? new LayoutParams(-2, -1) : new LayoutParams(-1, -2);
    }

    @Override // androidx.recyclerview.widget.v
    public final RecyclerView.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @Override // androidx.recyclerview.widget.v
    public final boolean isAutoMeasureEnabled() {
        return this.n != 0;
    }

    public final boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    public final boolean n() {
        int iW;
        int iX;
        if (getChildCount() != 0 && this.n != 0 && isAttachedToWindow()) {
            if (this.f253i) {
                iW = x();
                iX = w();
            } else {
                iW = w();
                iX = x();
            }
            e0 e0Var = this.m;
            if (iW == 0 && B() != null) {
                e0Var.b();
                requestSimpleAnimationsInNextLayout();
                requestLayout();
                return true;
            }
            if (this.u) {
                int i2 = this.f253i ? -1 : 1;
                int i3 = iX + 1;
                StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItemE = e0Var.e(iW, i3, i2);
                if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItemE == null) {
                    this.u = false;
                    e0Var.d(i3);
                    return false;
                }
                StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItemE2 = e0Var.e(iW, staggeredGridLayoutManager$LazySpanLookup$FullSpanItemE.a, i2 * (-1));
                if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItemE2 == null) {
                    e0Var.d(staggeredGridLayoutManager$LazySpanLookup$FullSpanItemE.a);
                } else {
                    e0Var.d(staggeredGridLayoutManager$LazySpanLookup$FullSpanItemE2.a + 1);
                }
                requestSimpleAnimationsInNextLayout();
                requestLayout();
                return true;
            }
        }
        return false;
    }

    public final int o(wp8 wp8Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        boolean z = !this.v;
        return lb0.l(wp8Var, this.c, r(z), q(z), this, this.v, this.f253i);
    }

    @Override // androidx.recyclerview.widget.v
    public final void offsetChildrenHorizontal(int i2) {
        super.offsetChildrenHorizontal(i2);
        for (int i3 = 0; i3 < this.a; i3++) {
            g0 g0Var = this.b[i3];
            int i4 = g0Var.b;
            if (i4 != Integer.MIN_VALUE) {
                g0Var.b = i4 + i2;
            }
            int i5 = g0Var.c;
            if (i5 != Integer.MIN_VALUE) {
                g0Var.c = i5 + i2;
            }
        }
    }

    @Override // androidx.recyclerview.widget.v
    public final void offsetChildrenVertical(int i2) {
        super.offsetChildrenVertical(i2);
        for (int i3 = 0; i3 < this.a; i3++) {
            g0 g0Var = this.b[i3];
            int i4 = g0Var.b;
            if (i4 != Integer.MIN_VALUE) {
                g0Var.b = i4 + i2;
            }
            int i5 = g0Var.c;
            if (i5 != Integer.MIN_VALUE) {
                g0Var.c = i5 + i2;
            }
        }
    }

    @Override // androidx.recyclerview.widget.v
    public final void onAdapterChanged(q qVar, q qVar2) {
        this.m.b();
        for (int i2 = 0; i2 < this.a; i2++) {
            this.b[i2].d();
        }
    }

    @Override // androidx.recyclerview.widget.v
    public final void onDetachedFromWindow(RecyclerView recyclerView, w wVar) {
        onDetachedFromWindow(recyclerView);
        removeCallbacks(this.x);
        for (int i2 = 0; i2 < this.a; i2++) {
            this.b[i2].d();
        }
        recyclerView.requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0032  */
    /* JADX WARN: Code duplicated, block: B:26:0x0039  */
    @Override // androidx.recyclerview.widget.v
    public final View onFocusSearchFailed(View view, int i2, w wVar, wp8 wp8Var) {
        View viewFindContainingItemView;
        int i3;
        View viewI;
        if (getChildCount() == 0 || (viewFindContainingItemView = findContainingItemView(view)) == null) {
            return null;
        }
        J();
        int i4 = this.e;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 17) {
                    if (i2 != 33) {
                        if (i2 == 66 ? i4 == 0 : !(i2 != 130 || i4 != 1)) {
                            i3 = 1;
                        }
                    } else if (i4 == 1) {
                        i3 = -1;
                    }
                    i3 = Integer.MIN_VALUE;
                } else if (i4 == 0) {
                    i3 = -1;
                } else {
                    i3 = Integer.MIN_VALUE;
                }
            } else if (i4 != 1 && isLayoutRTL()) {
                i3 = -1;
            } else {
                i3 = 1;
            }
        } else if (i4 != 1 && isLayoutRTL()) {
            i3 = 1;
        } else {
            i3 = -1;
        }
        if (i3 == Integer.MIN_VALUE) {
            return null;
        }
        LayoutParams layoutParams = (LayoutParams) viewFindContainingItemView.getLayoutParams();
        boolean z = layoutParams.f;
        g0 g0Var = layoutParams.e;
        int iX = i3 == 1 ? x() : w();
        N(iX, wp8Var);
        K(i3);
        np5 np5Var = this.g;
        np5Var.c = np5Var.d + iX;
        np5Var.b = (int) (this.c.l() * 0.33333334f);
        np5Var.f3746h = true;
        np5Var.a = false;
        p(wVar, np5Var, wp8Var);
        this.o = this.f253i;
        if (!z && (viewI = g0Var.i(iX, i3)) != null && viewI != viewFindContainingItemView) {
            return viewI;
        }
        if (E(i3)) {
            for (int i5 = this.a - 1; i5 >= 0; i5--) {
                View viewI2 = this.b[i5].i(iX, i3);
                if (viewI2 != null && viewI2 != viewFindContainingItemView) {
                    return viewI2;
                }
            }
        } else {
            for (int i6 = 0; i6 < this.a; i6++) {
                View viewI3 = this.b[i6].i(iX, i3);
                if (viewI3 != null && viewI3 != viewFindContainingItemView) {
                    return viewI3;
                }
            }
        }
        boolean z2 = (this.f252h ^ true) == (i3 == -1);
        if (!z) {
            View viewFindViewByPosition = findViewByPosition(z2 ? g0Var.e() : g0Var.f());
            if (viewFindViewByPosition != null && viewFindViewByPosition != viewFindContainingItemView) {
                return viewFindViewByPosition;
            }
        }
        if (!E(i3)) {
            for (int i7 = 0; i7 < this.a; i7++) {
                g0[] g0VarArr = this.b;
                View viewFindViewByPosition2 = findViewByPosition(z2 ? g0VarArr[i7].e() : g0VarArr[i7].f());
                if (viewFindViewByPosition2 != null && viewFindViewByPosition2 != viewFindContainingItemView) {
                    return viewFindViewByPosition2;
                }
            }
            return null;
        }
        for (int i8 = this.a - 1; i8 >= 0; i8--) {
            if (i8 != g0Var.e) {
                g0[] g0VarArr2 = this.b;
                View viewFindViewByPosition3 = findViewByPosition(z2 ? g0VarArr2[i8].e() : g0VarArr2[i8].f());
                if (viewFindViewByPosition3 != null && viewFindViewByPosition3 != viewFindContainingItemView) {
                    return viewFindViewByPosition3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.v
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View viewR = r(false);
            View viewQ = q(false);
            if (viewR == null || viewQ == null) {
                return;
            }
            int position = getPosition(viewR);
            int position2 = getPosition(viewQ);
            if (position < position2) {
                accessibilityEvent.setFromIndex(position);
                accessibilityEvent.setToIndex(position2);
            } else {
                accessibilityEvent.setFromIndex(position2);
                accessibilityEvent.setToIndex(position);
            }
        }
    }

    @Override // androidx.recyclerview.widget.v
    public final void onItemsAdded(RecyclerView recyclerView, int i2, int i3) {
        A(i2, i3, 1);
    }

    @Override // androidx.recyclerview.widget.v
    public final void onItemsChanged(RecyclerView recyclerView) {
        this.m.b();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.v
    public final void onItemsMoved(RecyclerView recyclerView, int i2, int i3, int i4) {
        A(i2, i3, 8);
    }

    @Override // androidx.recyclerview.widget.v
    public final void onItemsRemoved(RecyclerView recyclerView, int i2, int i3) {
        A(i2, i3, 2);
    }

    @Override // androidx.recyclerview.widget.v
    public final void onItemsUpdated(RecyclerView recyclerView, int i2, int i3, Object obj) {
        A(i2, i3, 4);
    }

    @Override // androidx.recyclerview.widget.v
    public final void onLayoutChildren(w wVar, wp8 wp8Var) {
        D(wVar, wp8Var, true);
    }

    @Override // androidx.recyclerview.widget.v
    public final void onLayoutCompleted(wp8 wp8Var) {
        this.k = -1;
        this.l = Integer.MIN_VALUE;
        this.q = null;
        this.t.a();
    }

    @Override // androidx.recyclerview.widget.v
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.q = savedState;
            if (this.k != -1) {
                savedState.a = -1;
                savedState.b = -1;
                savedState.d = null;
                savedState.c = 0;
                savedState.e = 0;
                savedState.f = null;
                savedState.g = null;
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.v
    public final Parcelable onSaveInstanceState() {
        int iJ;
        int iK;
        int[] iArr;
        SavedState savedState = this.q;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        savedState2.f254h = this.f252h;
        savedState2.f255i = this.o;
        savedState2.j = this.p;
        e0 e0Var = this.m;
        if (e0Var == null || (iArr = e0Var.a) == null) {
            savedState2.e = 0;
        } else {
            savedState2.f = iArr;
            savedState2.e = iArr.length;
            savedState2.g = e0Var.b;
        }
        if (getChildCount() <= 0) {
            savedState2.a = -1;
            savedState2.b = -1;
            savedState2.c = 0;
            return savedState2;
        }
        savedState2.a = this.o ? x() : w();
        View viewQ = this.f253i ? q(true) : r(true);
        savedState2.b = viewQ != null ? getPosition(viewQ) : -1;
        int i2 = this.a;
        savedState2.c = i2;
        savedState2.d = new int[i2];
        for (int i3 = 0; i3 < this.a; i3++) {
            boolean z = this.o;
            g0[] g0VarArr = this.b;
            sh7 sh7Var = this.c;
            if (z) {
                iJ = g0VarArr[i3].h(Integer.MIN_VALUE);
                if (iJ != Integer.MIN_VALUE) {
                    iK = sh7Var.g();
                    iJ -= iK;
                }
            } else {
                iJ = g0VarArr[i3].j(Integer.MIN_VALUE);
                if (iJ != Integer.MIN_VALUE) {
                    iK = sh7Var.k();
                    iJ -= iK;
                }
            }
            savedState2.d[i3] = iJ;
        }
        return savedState2;
    }

    @Override // androidx.recyclerview.widget.v
    public void onScrollStateChanged(int i2) {
        if (i2 == 0) {
            n();
        }
    }

    /* JADX WARN: Code duplicated, block: B:140:0x02b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:143:0x02bc A[LOOP:2: B:142:0x02ba->B:143:0x02bc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:144:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:145:0x02cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:146:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:148:0x02d6 A[LOOP:3: B:147:0x02d4->B:148:0x02d6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:149:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:160:0x030f  */
    /* JADX WARN: Code duplicated, block: B:162:0x0313  */
    /* JADX WARN: Code duplicated, block: B:163:0x0318  */
    /* JADX WARN: Code duplicated, block: B:166:0x032e  */
    /* JADX WARN: Code duplicated, block: B:167:0x033a  */
    /* JADX WARN: Code duplicated, block: B:170:0x034d  */
    /* JADX WARN: Code duplicated, block: B:172:0x0355  */
    public final int p(w wVar, np5 np5Var, wp8 wp8Var) {
        int i2;
        g0 g0Var;
        np5 np5Var2;
        int i3;
        int i4;
        int iZ;
        int iC;
        int i5;
        int i6;
        boolean z;
        int i7;
        boolean zIsLayoutRTL;
        sh7 sh7Var;
        int iK;
        int iC2;
        int iG;
        boolean z2;
        np5 np5Var3;
        int i8;
        int i9;
        int i10;
        boolean z3;
        int i11;
        int i12;
        int i13;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this;
        w wVar2 = wVar;
        int i14 = 0;
        int i15 = 1;
        staggeredGridLayoutManager.j.set(0, staggeredGridLayoutManager.a, true);
        np5 np5Var4 = staggeredGridLayoutManager.g;
        int i16 = np5Var4.f3747i ? np5Var.e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE : np5Var.e == 1 ? np5Var.g + np5Var.b : np5Var.f - np5Var.b;
        staggeredGridLayoutManager.M(np5Var.e, i16);
        boolean z4 = staggeredGridLayoutManager.f253i;
        sh7 sh7Var2 = staggeredGridLayoutManager.c;
        int iG2 = z4 ? sh7Var2.g() : sh7Var2.k();
        boolean z5 = false;
        while (true) {
            int i17 = np5Var.c;
            if (i17 < 0 || i17 >= wp8Var.b() || (!np5Var4.f3747i && staggeredGridLayoutManager.j.isEmpty())) {
                break;
            }
            View viewE = wVar2.e(np5Var.c);
            np5Var.c += np5Var.d;
            LayoutParams layoutParams = (LayoutParams) viewE.getLayoutParams();
            int viewLayoutPosition = layoutParams.getViewLayoutPosition();
            e0 e0Var = staggeredGridLayoutManager.m;
            int[] iArr = e0Var.a;
            int i18 = (iArr == null || viewLayoutPosition >= iArr.length) ? -1 : iArr[viewLayoutPosition];
            int i19 = i18 == -1 ? i15 : i14;
            if (i19 != 0) {
                if (layoutParams.f) {
                    g0Var = staggeredGridLayoutManager.b[i14];
                    i2 = i19;
                } else {
                    boolean zE = staggeredGridLayoutManager.E(np5Var.e);
                    int i20 = staggeredGridLayoutManager.a;
                    if (zE) {
                        i12 = i20 - 1;
                        i11 = -1;
                        i13 = -1;
                    } else {
                        i11 = i20;
                        i12 = i14;
                        i13 = i15;
                    }
                    g0 g0Var2 = null;
                    if (np5Var.e == i15) {
                        int iK2 = sh7Var2.k();
                        int i21 = Integer.MAX_VALUE;
                        while (i12 != i11) {
                            int i22 = i12;
                            g0 g0Var3 = staggeredGridLayoutManager.b[i22];
                            int i23 = i19;
                            int iH = g0Var3.h(iK2);
                            if (iH < i21) {
                                g0Var2 = g0Var3;
                                i21 = iH;
                            }
                            i12 = i22 + i13;
                            i19 = i23;
                        }
                        i2 = i19;
                    } else {
                        i2 = i19;
                        int iG3 = sh7Var2.g();
                        int i24 = Integer.MIN_VALUE;
                        while (i12 != i11) {
                            g0 g0Var4 = staggeredGridLayoutManager.b[i12];
                            int i25 = i12;
                            int iJ = g0Var4.j(iG3);
                            if (iJ > i24) {
                                i24 = iJ;
                                g0Var2 = g0Var4;
                            }
                            i12 = i25 + i13;
                        }
                    }
                    g0Var = g0Var2;
                }
                e0Var.c(viewLayoutPosition);
                e0Var.a[viewLayoutPosition] = g0Var.e;
            } else {
                i2 = i19;
                g0Var = staggeredGridLayoutManager.b[i18];
            }
            layoutParams.e = g0Var;
            if (np5Var.e == 1) {
                staggeredGridLayoutManager.addView(viewE);
            } else {
                staggeredGridLayoutManager.addView(viewE, 0);
            }
            boolean z6 = layoutParams.f;
            int i26 = staggeredGridLayoutManager.e;
            if (!z6) {
                np5Var2 = np5Var4;
                i3 = i16;
                i4 = 1;
                if (i26 == 1) {
                    staggeredGridLayoutManager.C(viewE, v.getChildMeasureSpec(staggeredGridLayoutManager.f, staggeredGridLayoutManager.getWidthMode(), 0, ((ViewGroup.MarginLayoutParams) layoutParams).width, false), v.getChildMeasureSpec(staggeredGridLayoutManager.getHeight(), staggeredGridLayoutManager.getHeightMode(), staggeredGridLayoutManager.getPaddingBottom() + staggeredGridLayoutManager.getPaddingTop(), ((ViewGroup.MarginLayoutParams) layoutParams).height, true));
                } else {
                    staggeredGridLayoutManager.C(viewE, v.getChildMeasureSpec(staggeredGridLayoutManager.getWidth(), staggeredGridLayoutManager.getWidthMode(), staggeredGridLayoutManager.getPaddingRight() + staggeredGridLayoutManager.getPaddingLeft(), ((ViewGroup.MarginLayoutParams) layoutParams).width, true), v.getChildMeasureSpec(staggeredGridLayoutManager.f, staggeredGridLayoutManager.getHeightMode(), 0, ((ViewGroup.MarginLayoutParams) layoutParams).height, false));
                }
            } else if (i26 == 1) {
                i3 = i16;
                np5Var2 = np5Var4;
                i4 = 1;
                staggeredGridLayoutManager.C(viewE, staggeredGridLayoutManager.r, v.getChildMeasureSpec(staggeredGridLayoutManager.getHeight(), staggeredGridLayoutManager.getHeightMode(), staggeredGridLayoutManager.getPaddingBottom() + staggeredGridLayoutManager.getPaddingTop(), ((ViewGroup.MarginLayoutParams) layoutParams).height, true));
            } else {
                np5Var2 = np5Var4;
                i3 = i16;
                i4 = 1;
                staggeredGridLayoutManager.C(viewE, v.getChildMeasureSpec(staggeredGridLayoutManager.getWidth(), staggeredGridLayoutManager.getWidthMode(), staggeredGridLayoutManager.getPaddingRight() + staggeredGridLayoutManager.getPaddingLeft(), ((ViewGroup.MarginLayoutParams) layoutParams).width, true), staggeredGridLayoutManager.r);
            }
            int i27 = np5Var.e;
            boolean z7 = layoutParams.f;
            if (i27 == i4) {
                iC = z7 ? staggeredGridLayoutManager.y(iG2) : g0Var.h(iG2);
                iZ = sh7Var2.c(viewE) + iC;
                if (i2 != 0 && layoutParams.f) {
                    StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = new StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem();
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.c = new int[staggeredGridLayoutManager.a];
                    for (int i28 = 0; i28 < staggeredGridLayoutManager.a; i28++) {
                        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.c[i28] = iC - staggeredGridLayoutManager.b[i28].h(iC);
                    }
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.b = -1;
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.a = viewLayoutPosition;
                    e0Var.a(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem);
                }
            } else {
                iZ = z7 ? staggeredGridLayoutManager.z(iG2) : g0Var.j(iG2);
                iC = iZ - sh7Var2.c(viewE);
                if (i2 != 0 && layoutParams.f) {
                    StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2 = new StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem();
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2.c = new int[staggeredGridLayoutManager.a];
                    for (int i29 = 0; i29 < staggeredGridLayoutManager.a; i29++) {
                        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2.c[i29] = staggeredGridLayoutManager.b[i29].j(iZ) - iZ;
                    }
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2.b = 1;
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2.a = viewLayoutPosition;
                    e0Var.a(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2);
                }
            }
            if (layoutParams.f && np5Var.d == -1) {
                if (i2 != 0) {
                    staggeredGridLayoutManager.u = true;
                    i5 = 1;
                } else {
                    int i30 = np5Var.e;
                    g0[] g0VarArr = staggeredGridLayoutManager.b;
                    if (i30 != 1) {
                        int iJ2 = g0VarArr[0].j(Integer.MIN_VALUE);
                        int i31 = 1;
                        while (true) {
                            if (i31 >= staggeredGridLayoutManager.a) {
                                z3 = true;
                                break;
                            }
                            if (staggeredGridLayoutManager.b[i31].j(Integer.MIN_VALUE) != iJ2) {
                                z3 = false;
                                break;
                            }
                            i31++;
                        }
                    } else {
                        int iH2 = g0VarArr[0].h(Integer.MIN_VALUE);
                        int i32 = 1;
                        while (true) {
                            if (i32 >= staggeredGridLayoutManager.a) {
                                z3 = true;
                                break;
                            }
                            if (staggeredGridLayoutManager.b[i32].h(Integer.MIN_VALUE) != iH2) {
                                z3 = false;
                                break;
                            }
                            i32++;
                        }
                    }
                    i5 = 1;
                    if (!z3) {
                        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItemF = e0Var.f(viewLayoutPosition);
                        if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItemF != null) {
                            staggeredGridLayoutManager$LazySpanLookup$FullSpanItemF.d = true;
                        }
                        staggeredGridLayoutManager.u = true;
                    }
                }
                i6 = np5Var.e;
                z = layoutParams.f;
                if (i6 == i5) {
                    if (z) {
                        for (i10 = staggeredGridLayoutManager.a - i5; i10 >= 0; i10--) {
                            staggeredGridLayoutManager.b[i10].a(viewE);
                        }
                    } else {
                        layoutParams.e.a(viewE);
                    }
                } else if (z) {
                    for (i7 = staggeredGridLayoutManager.a - 1; i7 >= 0; i7--) {
                        staggeredGridLayoutManager.b[i7].m(viewE);
                    }
                } else {
                    layoutParams.e.m(viewE);
                }
                zIsLayoutRTL = staggeredGridLayoutManager.isLayoutRTL();
                sh7Var = staggeredGridLayoutManager.d;
                if (zIsLayoutRTL || i26 != 1) {
                    if (layoutParams.f) {
                        iK = sh7Var.k();
                    } else {
                        iK = sh7Var.k() + (g0Var.e * staggeredGridLayoutManager.f);
                    }
                    int iC3 = sh7Var.c(viewE) + iK;
                    iC2 = iK;
                    iG = iC3;
                } else {
                    iG = layoutParams.f ? sh7Var.g() : sh7Var.g() - (((staggeredGridLayoutManager.a - 1) - g0Var.e) * staggeredGridLayoutManager.f);
                    iC2 = iG - sh7Var.c(viewE);
                }
                if (i26 == 1) {
                    staggeredGridLayoutManager.layoutDecoratedWithMargins(viewE, iC2, iC, iG, iZ);
                    staggeredGridLayoutManager = this;
                } else {
                    staggeredGridLayoutManager.layoutDecoratedWithMargins(viewE, iC, iC2, iZ, iG);
                }
                z2 = layoutParams.f;
                np5Var3 = np5Var2;
                i8 = np5Var3.e;
                if (z2) {
                    i9 = i3;
                    staggeredGridLayoutManager.M(i8, i9);
                } else {
                    i9 = i3;
                    staggeredGridLayoutManager.O(g0Var, i8, i9);
                }
                staggeredGridLayoutManager.G(wVar, np5Var3);
                if (!np5Var3.f3746h && viewE.hasFocusable()) {
                    boolean z8 = layoutParams.f;
                    BitSet bitSet = staggeredGridLayoutManager.j;
                    if (z8) {
                        bitSet.clear();
                    } else {
                        bitSet.set(g0Var.e, false);
                    }
                }
                wVar2 = wVar;
                np5Var4 = np5Var3;
                z5 = true;
                i15 = 1;
                i16 = i9;
                i14 = 0;
            } else {
                i5 = 1;
            }
            i6 = np5Var.e;
            z = layoutParams.f;
            if (i6 == i5) {
                if (z) {
                    while (i10 >= 0) {
                        staggeredGridLayoutManager.b[i10].a(viewE);
                    }
                } else {
                    layoutParams.e.a(viewE);
                }
            } else if (z) {
                while (i7 >= 0) {
                    staggeredGridLayoutManager.b[i7].m(viewE);
                }
            } else {
                layoutParams.e.m(viewE);
            }
            zIsLayoutRTL = staggeredGridLayoutManager.isLayoutRTL();
            sh7Var = staggeredGridLayoutManager.d;
            if (zIsLayoutRTL) {
                if (layoutParams.f) {
                    iK = sh7Var.k();
                } else {
                    iK = sh7Var.k() + (g0Var.e * staggeredGridLayoutManager.f);
                }
                int iC4 = sh7Var.c(viewE) + iK;
                iC2 = iK;
                iG = iC4;
            } else {
                if (layoutParams.f) {
                    iK = sh7Var.k();
                } else {
                    iK = sh7Var.k() + (g0Var.e * staggeredGridLayoutManager.f);
                }
                int iC5 = sh7Var.c(viewE) + iK;
                iC2 = iK;
                iG = iC5;
            }
            if (i26 == 1) {
                staggeredGridLayoutManager.layoutDecoratedWithMargins(viewE, iC2, iC, iG, iZ);
                staggeredGridLayoutManager = this;
            } else {
                staggeredGridLayoutManager.layoutDecoratedWithMargins(viewE, iC, iC2, iZ, iG);
            }
            z2 = layoutParams.f;
            np5Var3 = np5Var2;
            i8 = np5Var3.e;
            if (z2) {
                i9 = i3;
                staggeredGridLayoutManager.M(i8, i9);
            } else {
                i9 = i3;
                staggeredGridLayoutManager.O(g0Var, i8, i9);
            }
            staggeredGridLayoutManager.G(wVar, np5Var3);
            if (!np5Var3.f3746h) {
            }
            wVar2 = wVar;
            np5Var4 = np5Var3;
            z5 = true;
            i15 = 1;
            i16 = i9;
            i14 = 0;
        }
        w wVar3 = wVar2;
        np5 np5Var5 = np5Var4;
        if (!z5) {
            staggeredGridLayoutManager.G(wVar3, np5Var5);
        }
        int iK3 = np5Var5.e == -1 ? sh7Var2.k() - staggeredGridLayoutManager.z(sh7Var2.k()) : staggeredGridLayoutManager.y(sh7Var2.g()) - sh7Var2.g();
        if (iK3 > 0) {
            return Math.min(np5Var.b, iK3);
        }
        return 0;
    }

    public final View q(boolean z) {
        sh7 sh7Var = this.c;
        int iK = sh7Var.k();
        int iG = sh7Var.g();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int iE = sh7Var.e(childAt);
            int iB = sh7Var.b(childAt);
            if (iB > iK && iE < iG) {
                if (iB <= iG || !z) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public final View r(boolean z) {
        sh7 sh7Var = this.c;
        int iK = sh7Var.k();
        int iG = sh7Var.g();
        int childCount = getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int iE = sh7Var.e(childAt);
            if (sh7Var.b(childAt) > iK && iE < iG) {
                if (iE >= iK || !z) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public final int[] s() {
        int[] iArr = new int[this.a];
        for (int i2 = 0; i2 < this.a; i2++) {
            g0 g0Var = this.b[i2];
            boolean z = g0Var.f.f252h;
            ArrayList arrayList = g0Var.a;
            iArr[i2] = z ? g0Var.g(arrayList.size() - 1, -1, true, false) : g0Var.g(0, arrayList.size(), true, false);
        }
        return iArr;
    }

    public final int scrollBy(int i2, w wVar, wp8 wp8Var) {
        if (getChildCount() == 0 || i2 == 0) {
            return 0;
        }
        F(i2, wp8Var);
        np5 np5Var = this.g;
        int iP = p(wVar, np5Var, wp8Var);
        if (np5Var.b >= iP) {
            i2 = i2 < 0 ? -iP : iP;
        }
        this.c.p(-i2);
        this.o = this.f253i;
        np5Var.b = 0;
        G(wVar, np5Var);
        return i2;
    }

    @Override // androidx.recyclerview.widget.v
    public final int scrollHorizontallyBy(int i2, w wVar, wp8 wp8Var) {
        return scrollBy(i2, wVar, wp8Var);
    }

    @Override // androidx.recyclerview.widget.v
    public final void scrollToPosition(int i2) {
        SavedState savedState = this.q;
        if (savedState != null && savedState.a != i2) {
            savedState.d = null;
            savedState.c = 0;
            savedState.a = -1;
            savedState.b = -1;
        }
        this.k = i2;
        this.l = Integer.MIN_VALUE;
        requestLayout();
    }

    public final void scrollToPositionWithOffset(int i2, int i3) {
        SavedState savedState = this.q;
        if (savedState != null) {
            savedState.d = null;
            savedState.c = 0;
            savedState.a = -1;
            savedState.b = -1;
        }
        this.k = i2;
        this.l = i3;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.v
    public int scrollVerticallyBy(int i2, w wVar, wp8 wp8Var) {
        return scrollBy(i2, wVar, wp8Var);
    }

    @Override // androidx.recyclerview.widget.v
    public final void setMeasuredDimension(Rect rect, int i2, int i3) {
        int iChooseSize;
        int iChooseSize2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.e == 1) {
            iChooseSize2 = v.chooseSize(i3, rect.height() + paddingBottom, getMinimumHeight());
            iChooseSize = v.chooseSize(i2, (this.f * this.a) + paddingRight, getMinimumWidth());
        } else {
            iChooseSize = v.chooseSize(i2, rect.width() + paddingRight, getMinimumWidth());
            iChooseSize2 = v.chooseSize(i3, (this.f * this.a) + paddingBottom, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    @Override // androidx.recyclerview.widget.v
    public final void smoothScrollToPosition(RecyclerView recyclerView, wp8 wp8Var, int i2) {
        l lVar = new l(recyclerView.getContext());
        lVar.setTargetPosition(i2);
        startSmoothScroll(lVar);
    }

    @Override // androidx.recyclerview.widget.v
    public final boolean supportsPredictiveItemAnimations() {
        return this.q == null;
    }

    public final int[] t() {
        int[] iArr = new int[this.a];
        for (int i2 = 0; i2 < this.a; i2++) {
            g0 g0Var = this.b[i2];
            boolean z = g0Var.f.f252h;
            ArrayList arrayList = g0Var.a;
            iArr[i2] = z ? g0Var.g(0, arrayList.size(), true, false) : g0Var.g(arrayList.size() - 1, -1, true, false);
        }
        return iArr;
    }

    public final void u(w wVar, wp8 wp8Var, boolean z) {
        int iG;
        int iY = y(Integer.MIN_VALUE);
        if (iY != Integer.MIN_VALUE && (iG = this.c.g() - iY) > 0) {
            int i2 = iG - (-scrollBy(-iG, wVar, wp8Var));
            if (!z || i2 <= 0) {
                return;
            }
            this.c.p(i2);
        }
    }

    public final void v(w wVar, wp8 wp8Var, boolean z) {
        int iK;
        int iZ = z(Integer.MAX_VALUE);
        if (iZ != Integer.MAX_VALUE && (iK = iZ - this.c.k()) > 0) {
            int iScrollBy = iK - scrollBy(iK, wVar, wp8Var);
            if (!z || iScrollBy <= 0) {
                return;
            }
            this.c.p(-iScrollBy);
        }
    }

    public final int w() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    public final int x() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }

    public final int y(int i2) {
        int iH = this.b[0].h(i2);
        for (int i3 = 1; i3 < this.a; i3++) {
            int iH2 = this.b[i3].h(i2);
            if (iH2 > iH) {
                iH = iH2;
            }
        }
        return iH;
    }

    public final int z(int i2) {
        int iJ = this.b[0].j(i2);
        for (int i3 = 1; i3 < this.a; i3++) {
            int iJ2 = this.b[i3].j(i2);
            if (iJ2 < iJ) {
                iJ = iJ2;
            }
        }
        return iJ;
    }

    @Override // androidx.recyclerview.widget.v
    public final RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new f0();
        public int a;
        public int b;
        public int c;
        public int[] d;
        public int e;
        public int[] f;
        public ArrayList g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f254h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f255i;
        public boolean j;

        public SavedState(SavedState savedState) {
            this.c = savedState.c;
            this.a = savedState.a;
            this.b = savedState.b;
            this.d = savedState.d;
            this.e = savedState.e;
            this.f = savedState.f;
            this.f254h = savedState.f254h;
            this.f255i = savedState.f255i;
            this.j = savedState.j;
            this.g = savedState.g;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.c);
            if (this.c > 0) {
                parcel.writeIntArray(this.d);
            }
            parcel.writeInt(this.e);
            if (this.e > 0) {
                parcel.writeIntArray(this.f);
            }
            parcel.writeInt(this.f254h ? 1 : 0);
            parcel.writeInt(this.f255i ? 1 : 0);
            parcel.writeInt(this.j ? 1 : 0);
            parcel.writeList(this.g);
        }

        public SavedState() {
        }
    }

    public StaggeredGridLayoutManager(int i2) {
        this.a = -1;
        this.f252h = false;
        this.f253i = false;
        this.k = -1;
        this.l = Integer.MIN_VALUE;
        this.m = new e0();
        this.n = 2;
        this.s = new Rect();
        this.t = new vt9(this);
        this.u = false;
        this.v = true;
        this.x = new gi5(this, 25);
        this.e = 1;
        L(i2);
        this.g = new np5();
        this.c = sh7.a(this, this.e);
        this.d = sh7.a(this, 1 - this.e);
    }
}
