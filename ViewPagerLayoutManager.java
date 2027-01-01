package com.newleaf.app.android.victor.manager;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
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
public abstract class ViewPagerLayoutManager extends LinearLayoutManager {
    public final SparseArray a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ve f2140h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2141i;
    public boolean j;
    public boolean k;
    public int l;
    public SavedState m;
    public float n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public int s;
    public View t;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new n();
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

    public ViewPagerLayoutManager(Context context) {
        super(context);
        this.a = new SparseArray();
        this.f2141i = false;
        this.j = false;
        this.k = true;
        this.l = -1;
        this.m = null;
        this.r = -1;
        this.s = Integer.MAX_VALUE;
        setOrientation(0);
        setReverseLayout(false);
        setAutoMeasureEnabled(true);
        setItemPrefetchEnabled(false);
    }

    public int B(float f) {
        if (this.d == 1) {
            return 0;
        }
        return (int) f;
    }

    public int C(float f) {
        if (this.d == 1) {
            return (int) f;
        }
        return 0;
    }

    public final int D() {
        if (getChildCount() == 0) {
            return 0;
        }
        if (!this.k) {
            return !this.j ? E() : (getItemCount() - E()) - 1;
        }
        float f = this.g;
        return !this.j ? (int) f : (int) (((getItemCount() - 1) * this.n) + f);
    }

    public int E() {
        if (getItemCount() == 0) {
            return 0;
        }
        return Math.abs(F());
    }

    public int F() {
        float f = this.n;
        if (f == 0.0f) {
            return 0;
        }
        return Math.round(this.g / f);
    }

    public float G() {
        return 1.0f;
    }

    public float H() {
        if (this.j) {
            return 0.0f;
        }
        return (getItemCount() - 1) * this.n;
    }

    public float I() {
        if (this.j) {
            return (-(getItemCount() - 1)) * this.n;
        }
        return 0.0f;
    }

    public int J(int i2) {
        float f = i2;
        boolean z = this.j;
        float f2 = this.n;
        if (z) {
            f2 = -f2;
        }
        return (int) (G() * ((f * f2) - this.g));
    }

    public abstract boolean K();

    /* JADX WARN: Code duplicated, block: B:41:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x008f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0093  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:68:0x0110  */
    /* JADX WARN: Code duplicated, block: B:69:0x0126  */
    /* JADX WARN: Code duplicated, block: B:72:0x013f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0143  */
    /* JADX WARN: Code duplicated, block: B:75:0x0148  */
    public final void L(w wVar) {
        int i2;
        int i3;
        int i4;
        View viewE;
        boolean z;
        float f;
        float f2;
        int iB;
        int iC;
        View view;
        float f3;
        float f4;
        int i5;
        int i6;
        detachAndScrapAttachedViews(wVar);
        SparseArray sparseArray = this.a;
        sparseArray.clear();
        int itemCount = getItemCount();
        if (itemCount == 0) {
            return;
        }
        int iF = this.j ? -F() : F();
        int i7 = iF - this.p;
        int i8 = this.q + iF;
        int i9 = this.r;
        int i10 = -1;
        int i11 = 1;
        if (i9 != -1) {
            if (i9 % 2 == 0) {
                i5 = i9 / 2;
                i6 = (iF - i5) + 1;
            } else {
                i5 = (i9 - 1) / 2;
                i6 = iF - i5;
            }
            int i12 = i6;
            i8 = i5 + iF + 1;
            i7 = i12;
        }
        if (i7 < 0) {
            if (i9 == -1) {
                i9 = i8;
            }
            i7 = 0;
        } else {
            i9 = i8;
        }
        int i13 = i9 > itemCount ? itemCount : i9;
        int i14 = i7;
        float f5 = Float.MIN_VALUE;
        while (i14 < i13) {
            if (this.r != i10) {
                if (i14 >= itemCount) {
                    i4 = i14 % itemCount;
                } else {
                    if (i14 < 0) {
                        i3 = (-i14) % itemCount;
                        if (i3 == 0) {
                            i3 = itemCount;
                        }
                        i4 = itemCount - i3;
                    } else {
                        i2 = i14;
                    }
                    viewE = wVar.e(i2);
                    measureChildWithMargins(viewE, 0, 0);
                    this.b = this.f2140h.m(viewE);
                    this.c = this.f2140h.o(viewE);
                    if (K() && this.e == 0) {
                        this.e = (this.f2140h.s() - this.b) / 2;
                    }
                    if (this.f == 0) {
                        if (this.s == Integer.MAX_VALUE) {
                            this.f = 0;
                        } else {
                            this.f = (this.f2140h.t() - this.c) - this.s;
                        }
                    }
                    viewE.setRotation(0.0f);
                    viewE.setRotationY(0.0f);
                    viewE.setRotationX(0.0f);
                    viewE.setScaleX(1.0f);
                    viewE.setScaleY(1.0f);
                    viewE.setAlpha(1.0f);
                    z = this.j;
                    f = this.n;
                    if (z) {
                        f2 = i14;
                        f = -f;
                    } else {
                        f2 = i14;
                    }
                    float f6 = (f2 * f) - this.g;
                    iB = B(f6);
                    iC = C(f6);
                    if (this.d == i11) {
                        int i15 = this.f + iB;
                        int i16 = this.e + iC;
                        view = viewE;
                        layoutDecorated(view, i15, i16, this.c + i15, this.b + i16);
                    } else {
                        view = viewE;
                        int i17 = this.e + iB;
                        int i18 = this.f + iC;
                        layoutDecorated(view, i17, i18, this.b + i17, this.c + i18);
                    }
                    Q(view, f6);
                    f3 = i2;
                    if (f3 > f5) {
                        addView(view);
                    } else {
                        addView(view, 0);
                    }
                    if (i14 == iF) {
                        this.t = view;
                    }
                    sparseArray.put(i14, view);
                    f5 = f3;
                }
                i2 = i4;
                viewE = wVar.e(i2);
                measureChildWithMargins(viewE, 0, 0);
                this.b = this.f2140h.m(viewE);
                this.c = this.f2140h.o(viewE);
                if (K()) {
                    this.e = (this.f2140h.s() - this.b) / 2;
                }
                if (this.f == 0) {
                    if (this.s == Integer.MAX_VALUE) {
                        this.f = 0;
                    } else {
                        this.f = (this.f2140h.t() - this.c) - this.s;
                    }
                }
                viewE.setRotation(0.0f);
                viewE.setRotationY(0.0f);
                viewE.setRotationX(0.0f);
                viewE.setScaleX(1.0f);
                viewE.setScaleY(1.0f);
                viewE.setAlpha(1.0f);
                z = this.j;
                f = this.n;
                if (z) {
                    f2 = i14;
                    f = -f;
                } else {
                    f2 = i14;
                }
                float f7 = (f2 * f) - this.g;
                iB = B(f7);
                iC = C(f7);
                if (this.d == i11) {
                    int i19 = this.f + iB;
                    int i110 = this.e + iC;
                    view = viewE;
                    layoutDecorated(view, i19, i110, this.c + i19, this.b + i110);
                } else {
                    view = viewE;
                    int i111 = this.e + iB;
                    int i112 = this.f + iC;
                    layoutDecorated(view, i111, i112, this.b + i111, this.c + i112);
                }
                Q(view, f7);
                f3 = i2;
                if (f3 > f5) {
                    addView(view);
                } else {
                    addView(view, 0);
                }
                if (i14 == iF) {
                    this.t = view;
                }
                sparseArray.put(i14, view);
                f5 = f3;
            } else {
                boolean z2 = this.j;
                float f8 = this.n;
                if (z2) {
                    f4 = i14;
                    f8 = -f8;
                } else {
                    f4 = i14;
                }
                float f9 = (f4 * f8) - this.g;
                if (f9 <= M() && f9 >= N()) {
                    if (i14 >= itemCount) {
                        i4 = i14 % itemCount;
                    } else {
                        if (i14 < 0) {
                            i3 = (-i14) % itemCount;
                            if (i3 == 0) {
                                i3 = itemCount;
                            }
                            i4 = itemCount - i3;
                        } else {
                            i2 = i14;
                        }
                        viewE = wVar.e(i2);
                        measureChildWithMargins(viewE, 0, 0);
                        this.b = this.f2140h.m(viewE);
                        this.c = this.f2140h.o(viewE);
                        if (K()) {
                            this.e = (this.f2140h.s() - this.b) / 2;
                        }
                        if (this.f == 0) {
                            if (this.s == Integer.MAX_VALUE) {
                                this.f = 0;
                            } else {
                                this.f = (this.f2140h.t() - this.c) - this.s;
                            }
                        }
                        viewE.setRotation(0.0f);
                        viewE.setRotationY(0.0f);
                        viewE.setRotationX(0.0f);
                        viewE.setScaleX(1.0f);
                        viewE.setScaleY(1.0f);
                        viewE.setAlpha(1.0f);
                        z = this.j;
                        f = this.n;
                        if (z) {
                            f2 = i14;
                            f = -f;
                        } else {
                            f2 = i14;
                        }
                        float f10 = (f2 * f) - this.g;
                        iB = B(f10);
                        iC = C(f10);
                        if (this.d == i11) {
                            int i113 = this.f + iB;
                            int i114 = this.e + iC;
                            view = viewE;
                            layoutDecorated(view, i113, i114, this.c + i113, this.b + i114);
                        } else {
                            view = viewE;
                            int i115 = this.e + iB;
                            int i116 = this.f + iC;
                            layoutDecorated(view, i115, i116, this.b + i115, this.c + i116);
                        }
                        Q(view, f10);
                        f3 = i2;
                        if (f3 > f5) {
                            addView(view);
                        } else {
                            addView(view, 0);
                        }
                        if (i14 == iF) {
                            this.t = view;
                        }
                        sparseArray.put(i14, view);
                        f5 = f3;
                    }
                    i2 = i4;
                    viewE = wVar.e(i2);
                    measureChildWithMargins(viewE, 0, 0);
                    this.b = this.f2140h.m(viewE);
                    this.c = this.f2140h.o(viewE);
                    if (K()) {
                        this.e = (this.f2140h.s() - this.b) / 2;
                    }
                    if (this.f == 0) {
                        if (this.s == Integer.MAX_VALUE) {
                            this.f = 0;
                        } else {
                            this.f = (this.f2140h.t() - this.c) - this.s;
                        }
                    }
                    viewE.setRotation(0.0f);
                    viewE.setRotationY(0.0f);
                    viewE.setRotationX(0.0f);
                    viewE.setScaleX(1.0f);
                    viewE.setScaleY(1.0f);
                    viewE.setAlpha(1.0f);
                    z = this.j;
                    f = this.n;
                    if (z) {
                        f2 = i14;
                        f = -f;
                    } else {
                        f2 = i14;
                    }
                    float f11 = (f2 * f) - this.g;
                    iB = B(f11);
                    iC = C(f11);
                    if (this.d == i11) {
                        int i117 = this.f + iB;
                        int i118 = this.e + iC;
                        view = viewE;
                        layoutDecorated(view, i117, i118, this.c + i117, this.b + i118);
                    } else {
                        view = viewE;
                        int i119 = this.e + iB;
                        int i1110 = this.f + iC;
                        layoutDecorated(view, i119, i1110, this.b + i119, this.c + i1110);
                    }
                    Q(view, f11);
                    f3 = i2;
                    if (f3 > f5) {
                        addView(view);
                    } else {
                        addView(view, 0);
                    }
                    if (i14 == iF) {
                        this.t = view;
                    }
                    sparseArray.put(i14, view);
                    f5 = f3;
                }
            }
            i14++;
            i10 = -1;
            i11 = 1;
        }
        View view2 = this.t;
        if (view2 != null) {
            view2.requestFocus();
        }
    }

    public float M() {
        return this.f2140h.s() - this.e;
    }

    public float N() {
        return ((-this.b) - this.f2140h.p()) - this.e;
    }

    public final int O(int i2, w wVar) {
        float fG;
        if (getChildCount() == 0 || i2 == 0) {
            return 0;
        }
        ensureLayoutState();
        float f = i2;
        float fG2 = f / G();
        if (Math.abs(fG2) < 1.0E-8f) {
            return 0;
        }
        float f2 = this.g + fG2;
        if (f2 >= I()) {
            if (f2 > H()) {
                fG = G() * (H() - this.g);
            }
            this.g += i2 / G();
            L(wVar);
            return i2;
        }
        fG = f - (G() * (f2 - I()));
        i2 = (int) fG;
        this.g += i2 / G();
        L(wVar);
        return i2;
    }

    public abstract float P();

    public abstract void Q(View view, float f);

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public boolean canScrollHorizontally() {
        return this.d == 0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public boolean canScrollVertically() {
        return this.d == 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public int computeHorizontalScrollExtent(wp8 wp8Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        if (this.k) {
            return (int) this.n;
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public int computeHorizontalScrollOffset(wp8 wp8Var) {
        return D();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public int computeHorizontalScrollRange(wp8 wp8Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        return !this.k ? getItemCount() : (int) (getItemCount() * this.n);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public int computeVerticalScrollExtent(wp8 wp8Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        if (this.k) {
            return (int) this.n;
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public int computeVerticalScrollOffset(wp8 wp8Var) {
        return D();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public int computeVerticalScrollRange(wp8 wp8Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        return !this.k ? getItemCount() : (int) (getItemCount() * this.n);
    }

    public void ensureLayoutState() {
        ve qh7Var;
        if (this.f2140h == null) {
            int i2 = this.d;
            if (i2 == 0) {
                qh7Var = new qh7(this);
            } else {
                if (i2 != 1) {
                    zg0.p("invalid orientation");
                    return;
                }
                qh7Var = new rh7(this);
            }
            this.f2140h = qh7Var;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public View findViewByPosition(int i2) {
        int itemCount = getItemCount();
        if (itemCount == 0) {
            return null;
        }
        int i3 = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i3 >= sparseArray.size()) {
                return null;
            }
            int iKeyAt = sparseArray.keyAt(i3);
            if (iKeyAt < 0) {
                int i4 = iKeyAt % itemCount;
                if (i4 == 0) {
                    i4 = -itemCount;
                }
                if (i4 + itemCount == i2) {
                    return (View) sparseArray.valueAt(i3);
                }
            } else if (i2 == iKeyAt % itemCount) {
                return (View) sparseArray.valueAt(i3);
            }
            i3++;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int getOrientation() {
        return this.d;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public boolean getRecycleChildrenOnDetach() {
        return this.o;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public boolean getReverseLayout() {
        return this.f2141i;
    }

    @Override // androidx.recyclerview.widget.v
    public void onAdapterChanged(androidx.recyclerview.widget.q qVar, androidx.recyclerview.widget.q qVar2) {
        removeAllViews();
        this.g = 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0026  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.v
    public boolean onAddFocusables(RecyclerView recyclerView, ArrayList arrayList, int i2, int i3) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int iE = E();
        View viewFindViewByPosition = findViewByPosition(iE);
        if (viewFindViewByPosition != null) {
            if (!recyclerView.hasFocus()) {
                viewFindViewByPosition.addFocusables(arrayList, i2, i3);
                return true;
            }
            if (this.d == 1) {
                if (i2 == 33) {
                    z3 = this.j;
                    z2 = !z3;
                } else if (i2 == 130) {
                    z4 = this.j;
                } else {
                    z2 = -1;
                }
            } else if (i2 == 17) {
                z3 = this.j;
                z2 = !z3;
            } else if (i2 == 66) {
                z = this.j;
            } else {
                z2 = -1;
            }
            if (z2 != -1) {
                int iJ = J(z2 == 1 ? iE - 1 : iE + 1);
                if (getOrientation() == 1) {
                    recyclerView.smoothScrollBy(0, iJ);
                    return true;
                }
                recyclerView.smoothScrollBy(iJ, 0);
            }
        }
        z2 = z;
        z2 = z4;
        return true;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public void onDetachedFromWindow(RecyclerView recyclerView, w wVar) {
        super.onDetachedFromWindow(recyclerView, wVar);
        if (this.o) {
            removeAndRecycleAllViews(wVar);
            wVar.b();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public View onFocusSearchFailed(View view, int i2, w wVar, wp8 wp8Var) {
        return null;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public void onLayoutChildren(w wVar, wp8 wp8Var) {
        if (wp8Var.b() == 0) {
            removeAndRecycleAllViews(wVar);
            this.g = 0.0f;
            return;
        }
        ensureLayoutState();
        if (this.d == 1 || !isLayoutRTL()) {
            this.j = this.f2141i;
        } else {
            this.j = !this.f2141i;
        }
        float fP = P();
        this.n = fP;
        if (fP == 0.0f) {
            this.p = 1;
            this.q = 1;
        } else {
            this.p = ((int) Math.abs(N() / this.n)) + 1;
            this.q = ((int) Math.abs(M() / this.n)) + 1;
        }
        SavedState savedState = this.m;
        if (savedState != null) {
            this.j = savedState.c;
            this.l = savedState.a;
            this.g = savedState.b;
        }
        int i2 = this.l;
        if (i2 != -1) {
            boolean z = this.j;
            float f = this.n;
            this.g = z ? i2 * (-f) : i2 * f;
        }
        L(wVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public void onLayoutCompleted(wp8 wp8Var) {
        super.onLayoutCompleted(wp8Var);
        this.m = null;
        this.l = -1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.m = new SavedState((SavedState) parcelable);
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public Parcelable onSaveInstanceState() {
        SavedState savedState = this.m;
        if (savedState != null) {
            return new SavedState(savedState);
        }
        SavedState savedState2 = new SavedState();
        savedState2.a = this.l;
        savedState2.b = this.g;
        savedState2.c = this.j;
        return savedState2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public int scrollHorizontallyBy(int i2, w wVar, wp8 wp8Var) {
        if (this.d == 1) {
            return 0;
        }
        return O(i2, wVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public void scrollToPosition(int i2) {
        if (i2 < 0 || i2 >= getItemCount()) {
            return;
        }
        this.l = i2;
        boolean z = this.j;
        float f = this.n;
        float f2 = i2;
        this.g = z ? f2 * (-f) : f2 * f;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public int scrollVerticallyBy(int i2, w wVar, wp8 wp8Var) {
        if (this.d == 0) {
            return 0;
        }
        return O(i2, wVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setOrientation(int i2) {
        if (i2 != 0 && i2 != 1) {
            zg0.p(dv9.h("invalid orientation:", i2));
            return;
        }
        assertNotInLayoutOrScroll(null);
        if (i2 == this.d) {
            return;
        }
        this.d = i2;
        this.f2140h = null;
        this.s = Integer.MAX_VALUE;
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setRecycleChildrenOnDetach(boolean z) {
        this.o = z;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setReverseLayout(boolean z) {
        assertNotInLayoutOrScroll(null);
        if (z == this.f2141i) {
            return;
        }
        this.f2141i = z;
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setSmoothScrollbarEnabled(boolean z) {
        this.k = z;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public void smoothScrollToPosition(RecyclerView recyclerView, wp8 wp8Var, int i2) {
        int iJ = J(i2);
        if (this.d == 1) {
            recyclerView.smoothScrollBy(0, iJ, null);
        } else {
            recyclerView.smoothScrollBy(iJ, 0, null);
        }
    }
}
