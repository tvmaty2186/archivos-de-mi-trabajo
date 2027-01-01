package androidx.viewpager2.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.r;
import com.facebook.g0;
import defpackage.bj0;
import defpackage.c6;
import defpackage.d7b;
import defpackage.df8;
import defpackage.do3;
import defpackage.ej7;
import defpackage.h79;
import defpackage.i79;
import defpackage.j2b;
import defpackage.j4;
import defpackage.mcb;
import defpackage.ncb;
import defpackage.ocb;
import defpackage.opb;
import defpackage.pcb;
import defpackage.q14;
import defpackage.qcb;
import defpackage.qw3;
import defpackage.rcb;
import defpackage.rv9;
import defpackage.scb;
import defpackage.sy0;
import defpackage.tcb;
import defpackage.ve9;
import defpackage.w06;
import defpackage.y02;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewPager2 extends ViewGroup {
    public final Rect a;
    public final Rect b;
    public final bj0 c;
    public int d;
    public boolean e;
    public final mcb f;
    public pcb g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f277h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Parcelable f278i;
    public tcb j;
    public scb k;
    public i79 l;
    public bj0 m;
    public opb n;
    public ej7 o;
    public r p;
    public boolean q;
    public boolean r;
    public int s;
    public ve9 t;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int a;
        public int b;
        public Parcelable c;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            readValues(parcel, classLoader);
        }

        private void readValues(Parcel parcel, ClassLoader classLoader) {
            this.a = parcel.readInt();
            this.b = parcel.readInt();
            this.c = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeParcelable(this.c, i2);
        }
    }

    public ViewPager2(Context context) {
        super(context);
        this.a = new Rect();
        this.b = new Rect();
        this.c = new bj0();
        this.e = false;
        this.f = new mcb(this, 0);
        this.f277h = -1;
        this.p = null;
        this.q = false;
        this.r = true;
        this.s = -1;
        a(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        this.t = new ve9(this);
        tcb tcbVar = new tcb(this, context);
        this.j = tcbVar;
        WeakHashMap weakHashMap = d7b.a;
        tcbVar.setId(View.generateViewId());
        this.j.setDescendantFocusability(131072);
        pcb pcbVar = new pcb(this, context);
        this.g = pcbVar;
        this.j.setLayoutManager(pcbVar);
        int i2 = 1;
        this.j.setScrollingTouchSlop(1);
        int[] iArr = df8.a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        d7b.n(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        int i3 = 0;
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
            this.j.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.j.addOnChildAttachStateChangeListener(new ocb());
            i79 i79Var = new i79(this);
            this.l = i79Var;
            this.n = new opb(i79Var, 25);
            scb scbVar = new scb(this);
            this.k = scbVar;
            scbVar.attachToRecyclerView(this.j);
            this.j.addOnScrollListener(this.l);
            bj0 bj0Var = new bj0();
            this.m = bj0Var;
            this.l.a = bj0Var;
            ncb ncbVar = new ncb(this, i3);
            ncb ncbVar2 = new ncb(this, i2);
            ((ArrayList) bj0Var.b).add(ncbVar);
            ((ArrayList) this.m.b).add(ncbVar2);
            ve9 ve9Var = this.t;
            tcb tcbVar2 = this.j;
            ve9Var.getClass();
            tcbVar2.setImportantForAccessibility(2);
            ve9Var.d = new mcb(ve9Var, i2);
            ViewPager2 viewPager2 = (ViewPager2) ve9Var.e;
            if (viewPager2.getImportantForAccessibility() == 0) {
                viewPager2.setImportantForAccessibility(1);
            }
            ((ArrayList) this.m.b).add(this.c);
            ej7 ej7Var = new ej7();
            this.o = ej7Var;
            ((ArrayList) this.m.b).add(ej7Var);
            tcb tcbVar3 = this.j;
            attachViewToParent(tcbVar3, 0, tcbVar3.getLayoutParams());
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void b(qcb qcbVar) {
        ((ArrayList) this.c.b).add(qcbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        q adapter;
        Fragment fragmentB;
        if (this.f277h == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.f278i;
        if (parcelable != null) {
            if (adapter instanceof rv9) {
                q14 q14Var = (q14) ((rv9) adapter);
                w06 w06Var = q14Var.k;
                w06 w06Var2 = q14Var.l;
                if (w06Var2.g() != 0 || w06Var.g() != 0) {
                    j2b.h("Expected the adapter to be 'fresh' while restoring state.");
                    return;
                }
                Bundle bundle = (Bundle) parcelable;
                if (bundle.getClassLoader() == null) {
                    bundle.setClassLoader(q14Var.getClass().getClassLoader());
                }
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    int i2 = 2;
                    if (!it.hasNext()) {
                        if (w06Var.g() == 0) {
                            break;
                        }
                        q14Var.q = true;
                        q14Var.p = true;
                        q14Var.d();
                        Handler handler = new Handler(Looper.getMainLooper());
                        c6 c6Var = new c6(q14Var, 25);
                        q14Var.f3929i.a(new qw3(i2, handler, c6Var));
                        handler.postDelayed(c6Var, 10000L);
                        break;
                    }
                    String next = it.next();
                    if (next.startsWith("f#") && next.length() > 2) {
                        long j = Long.parseLong(next.substring(2));
                        w wVar = q14Var.j;
                        wVar.getClass();
                        String string = bundle.getString(next);
                        if (string == null) {
                            fragmentB = null;
                        } else {
                            fragmentB = wVar.c.b(string);
                            if (fragmentB == null) {
                                wVar.g0(new IllegalStateException(do3.j("Fragment no longer exists for key ", next, ": unique id ", string)));
                                throw null;
                            }
                        }
                        w06Var.e(j, fragmentB);
                    } else {
                        if (!next.startsWith("s#") || next.length() <= 2) {
                            zg0.p("Unexpected key in savedState: ".concat(next));
                            return;
                        }
                        long j2 = Long.parseLong(next.substring(2));
                        Fragment.SavedState savedState = (Fragment.SavedState) bundle.getParcelable(next);
                        if (q14Var.b(j2)) {
                            w06Var2.e(j2, savedState);
                        }
                    }
                }
            }
            this.f278i = null;
        }
        int iMax = Math.max(0, Math.min(this.f277h, adapter.getItemCount() - 1));
        this.d = iMax;
        this.f277h = -1;
        this.j.scrollToPosition(iMax);
        this.t.g0();
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i2) {
        return this.j.canScrollHorizontally(i2);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i2) {
        return this.j.canScrollVertically(i2);
    }

    public final void d(int i2, boolean z) {
        Object obj = this.n.b;
        e(i2, z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i2 = ((SavedState) parcelable).a;
            sparseArray.put(this.j.getId(), (Parcelable) sparseArray.get(i2));
            sparseArray.remove(i2);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        c();
    }

    public final void e(int i2, boolean z) {
        bj0 bj0Var;
        q adapter = getAdapter();
        if (adapter == null) {
            if (this.f277h != -1) {
                this.f277h = Math.max(i2, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i2, 0), adapter.getItemCount() - 1);
        int i3 = this.d;
        if (iMin == i3 && this.l.f == 0) {
            return;
        }
        if (iMin == i3 && z) {
            return;
        }
        double d = i3;
        this.d = iMin;
        this.t.g0();
        i79 i79Var = this.l;
        if (i79Var.f != 0) {
            i79Var.c();
            h79 h79Var = i79Var.g;
            d = ((double) h79Var.b) + ((double) h79Var.a);
        }
        i79 i79Var2 = this.l;
        i79Var2.getClass();
        i79Var2.e = z ? 2 : 3;
        boolean z2 = i79Var2.f2999i != iMin;
        i79Var2.f2999i = iMin;
        i79Var2.a(2);
        if (z2 && (bj0Var = i79Var2.a) != null) {
            bj0Var.c(iMin);
        }
        if (!z) {
            this.j.scrollToPosition(iMin);
            return;
        }
        double d2 = iMin;
        double dAbs = Math.abs(d2 - d);
        tcb tcbVar = this.j;
        if (dAbs <= 3.0d) {
            tcbVar.smoothScrollToPosition(iMin);
            return;
        }
        tcbVar.scrollToPosition(d2 > d ? iMin - 3 : iMin + 3);
        tcb tcbVar2 = this.j;
        tcbVar2.post(new sy0((View) tcbVar2, iMin, 7));
    }

    public final void f(qcb qcbVar) {
        ((ArrayList) this.c.b).remove(qcbVar);
    }

    public final void g() {
        scb scbVar = this.k;
        if (scbVar == null) {
            j2b.h("Design assumption violated.");
            return;
        }
        View viewFindSnapView = scbVar.findSnapView(this.g);
        if (viewFindSnapView == null) {
            return;
        }
        int position = this.g.getPosition(viewFindSnapView);
        if (position != this.d && getScrollState() == 0) {
            this.m.c(position);
        }
        this.e = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        this.t.getClass();
        this.t.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    @Nullable
    public q getAdapter() {
        return this.j.getAdapter();
    }

    public int getCurrentItem() {
        return this.d;
    }

    public int getItemDecorationCount() {
        return this.j.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.s;
    }

    public int getOrientation() {
        return this.g.getOrientation() == 1 ? 1 : 0;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        tcb tcbVar = this.j;
        if (getOrientation() == 0) {
            height = tcbVar.getWidth() - tcbVar.getPaddingLeft();
            paddingBottom = tcbVar.getPaddingRight();
        } else {
            height = tcbVar.getHeight() - tcbVar.getPaddingTop();
            paddingBottom = tcbVar.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.l.f;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int itemCount;
        int itemCount2;
        int itemCount3;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ViewPager2 viewPager2 = (ViewPager2) this.t.e;
        if (viewPager2.getAdapter() == null) {
            itemCount = 0;
            itemCount2 = 0;
        } else if (viewPager2.getOrientation() == 1) {
            itemCount = viewPager2.getAdapter().getItemCount();
            itemCount2 = 1;
        } else {
            itemCount2 = viewPager2.getAdapter().getItemCount();
            itemCount = 1;
        }
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) j4.a(itemCount, itemCount2, 0, false).a);
        q adapter = viewPager2.getAdapter();
        if (adapter == null || (itemCount3 = adapter.getItemCount()) == 0 || !viewPager2.r) {
            return;
        }
        if (viewPager2.d > 0) {
            accessibilityNodeInfo.addAction(8192);
        }
        if (viewPager2.d < itemCount3 - 1) {
            accessibilityNodeInfo.addAction(4096);
        }
        accessibilityNodeInfo.setScrollable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int measuredWidth = this.j.getMeasuredWidth();
        int measuredHeight = this.j.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        Rect rect = this.a;
        rect.left = paddingLeft;
        rect.right = (i4 - i2) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i5 - i3) - getPaddingBottom();
        Rect rect2 = this.b;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.j.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (this.e) {
            g();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        measureChild(this.j, i2, i3);
        int measuredWidth = this.j.getMeasuredWidth();
        int measuredHeight = this.j.getMeasuredHeight();
        int measuredState = this.j.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + measuredHeight;
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i2, measuredState), View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i3, measuredState << 16));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f277h = savedState.b;
        this.f278i = savedState.c;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.j.getId();
        int i2 = this.f277h;
        if (i2 == -1) {
            i2 = this.d;
        }
        savedState.b = i2;
        Parcelable parcelable = this.f278i;
        if (parcelable != null) {
            savedState.c = parcelable;
            return savedState;
        }
        Object adapter = this.j.getAdapter();
        if (adapter instanceof rv9) {
            q14 q14Var = (q14) ((rv9) adapter);
            q14Var.getClass();
            w06 w06Var = q14Var.k;
            int iG = w06Var.g();
            w06 w06Var2 = q14Var.l;
            Bundle bundle = new Bundle(w06Var2.g() + iG);
            for (int i3 = 0; i3 < w06Var.g(); i3++) {
                long jD = w06Var.d(i3);
                Fragment fragment = (Fragment) w06Var.b(jD);
                if (fragment != null && fragment.isAdded()) {
                    q14Var.j.T(bundle, y02.i(jD, "f#"), fragment);
                }
            }
            for (int i4 = 0; i4 < w06Var2.g(); i4++) {
                long jD2 = w06Var2.d(i4);
                if (q14Var.b(jD2)) {
                    bundle.putParcelable(y02.i(jD2, "s#"), (Parcelable) w06Var2.b(jD2));
                }
            }
            savedState.c = bundle;
        }
        return savedState;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        throw new IllegalStateException("ViewPager2 does not support direct child views");
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i2, Bundle bundle) {
        this.t.getClass();
        if (i2 != 8192 && i2 != 4096) {
            return super.performAccessibilityAction(i2, bundle);
        }
        ve9 ve9Var = this.t;
        ve9Var.getClass();
        ViewPager2 viewPager2 = (ViewPager2) ve9Var.e;
        if (i2 != 8192 && i2 != 4096) {
            g0.e();
            return false;
        }
        int currentItem = i2 == 8192 ? viewPager2.getCurrentItem() - 1 : viewPager2.getCurrentItem() + 1;
        if (viewPager2.r) {
            viewPager2.e(currentItem, true);
        }
        return true;
    }

    public void setAdapter(@Nullable q qVar) {
        q adapter = this.j.getAdapter();
        ve9 ve9Var = this.t;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver((mcb) ve9Var.d);
        } else {
            ve9Var.getClass();
        }
        mcb mcbVar = this.f;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(mcbVar);
        }
        this.j.setAdapter(qVar);
        this.d = 0;
        c();
        ve9 ve9Var2 = this.t;
        ve9Var2.g0();
        if (qVar != null) {
            qVar.registerAdapterDataObserver((mcb) ve9Var2.d);
        }
        if (qVar != null) {
            qVar.registerAdapterDataObserver(mcbVar);
        }
    }

    public void setCurrentItem(int i2) {
        d(i2, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i2) {
        super.setLayoutDirection(i2);
        this.t.g0();
    }

    public void setOffscreenPageLimit(int i2) {
        if (i2 < 1 && i2 != -1) {
            zg0.p("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        } else {
            this.s = i2;
            this.j.requestLayout();
        }
    }

    public void setOrientation(int i2) {
        this.g.setOrientation(i2);
        this.t.g0();
    }

    public void setPageTransformer(@Nullable rcb rcbVar) {
        boolean z = this.q;
        if (rcbVar != null) {
            if (!z) {
                this.p = this.j.getItemAnimator();
                this.q = true;
            }
            this.j.setItemAnimator(null);
        } else if (z) {
            this.j.setItemAnimator(this.p);
            this.p = null;
            this.q = false;
        }
        this.o.getClass();
        if (rcbVar == null) {
            return;
        }
        this.o.getClass();
        this.o.getClass();
    }

    public void setUserInputEnabled(boolean z) {
        this.r = z;
        this.t.g0();
    }

    public ViewPager2(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new Rect();
        this.b = new Rect();
        this.c = new bj0();
        this.e = false;
        this.f = new mcb(this, 0);
        this.f277h = -1;
        this.p = null;
        this.q = false;
        this.r = true;
        this.s = -1;
        a(context, attributeSet);
    }

    public ViewPager2(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.a = new Rect();
        this.b = new Rect();
        this.c = new bj0();
        this.e = false;
        this.f = new mcb(this, 0);
        this.f277h = -1;
        this.p = null;
        this.q = false;
        this.r = true;
        this.s = -1;
        a(context, attributeSet);
    }

    public ViewPager2(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.a = new Rect();
        this.b = new Rect();
        this.c = new bj0();
        this.e = false;
        this.f = new mcb(this, 0);
        this.f277h = -1;
        this.p = null;
        this.q = false;
        this.r = true;
        this.s = -1;
        a(context, attributeSet);
    }
}
