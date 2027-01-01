package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import defpackage.cp;
import defpackage.cq3;
import defpackage.d7b;
import defpackage.dq3;
import defpackage.dv9;
import defpackage.ec2;
import defpackage.j2b;
import defpackage.ne8;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class FlexboxLayout extends ViewGroup implements cq3 {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public Drawable g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f986h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f987i;
    public int j;
    public int k;
    public int l;
    public int[] m;
    public SparseIntArray n;
    public final b o;
    public List p;
    public final ec2 q;

    public FlexboxLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f = -1;
        this.o = new b(this);
        this.p = new ArrayList();
        this.q = new ec2();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ne8.a, i2, 0);
        this.a = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.b = typedArrayObtainStyledAttributes.getInt(6, 0);
        this.c = typedArrayObtainStyledAttributes.getInt(7, 0);
        this.d = typedArrayObtainStyledAttributes.getInt(1, 4);
        this.e = typedArrayObtainStyledAttributes.getInt(0, 5);
        this.f = typedArrayObtainStyledAttributes.getInt(8, -1);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(2);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(3);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(4);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i3 = typedArrayObtainStyledAttributes.getInt(9, 0);
        if (i3 != 0) {
            this.j = i3;
            this.f987i = i3;
        }
        int i4 = typedArrayObtainStyledAttributes.getInt(11, 0);
        if (i4 != 0) {
            this.j = i4;
        }
        int i5 = typedArrayObtainStyledAttributes.getInt(10, 0);
        if (i5 != 0) {
            this.f987i = i5;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // defpackage.cq3
    public final void a(View view, int i2, int i3, a aVar) {
        if (p(i2, i3)) {
            boolean zJ = j();
            int i4 = aVar.e;
            if (zJ) {
                int i5 = this.l;
                aVar.e = i4 + i5;
                aVar.f += i5;
            } else {
                int i6 = this.k;
                aVar.e = i4 + i6;
                aVar.f += i6;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (this.n == null) {
            this.n = new SparseIntArray(getChildCount());
        }
        SparseIntArray sparseIntArray = this.n;
        b bVar = this.o;
        cq3 cq3Var = bVar.a;
        int flexItemCount = cq3Var.getFlexItemCount();
        ArrayList arrayListF = bVar.f(flexItemCount);
        dq3 dq3Var = new dq3();
        if (view == null || !(layoutParams instanceof FlexItem)) {
            dq3Var.b = 1;
        } else {
            dq3Var.b = ((FlexItem) layoutParams).getOrder();
        }
        if (i2 == -1 || i2 == flexItemCount || i2 >= cq3Var.getFlexItemCount()) {
            dq3Var.a = flexItemCount;
        } else {
            dq3Var.a = i2;
            for (int i3 = i2; i3 < flexItemCount; i3++) {
                ((dq3) arrayListF.get(i3)).a++;
            }
        }
        arrayListF.add(dq3Var);
        this.m = b.r(flexItemCount + 1, arrayListF, sparseIntArray);
        super.addView(view, i2, layoutParams);
    }

    @Override // defpackage.cq3
    public final View b(int i2) {
        return getChildAt(i2);
    }

    @Override // defpackage.cq3
    public final int c(int i2, int i3, int i4) {
        return ViewGroup.getChildMeasureSpec(i2, i3, i4);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // defpackage.cq3
    public final int d(View view) {
        return 0;
    }

    @Override // defpackage.cq3
    public final View e(int i2) {
        return o(i2);
    }

    @Override // defpackage.cq3
    public final int f(View view, int i2, int i3) {
        int i4;
        int i5;
        if (j()) {
            i4 = p(i2, i3) ? this.l : 0;
            if ((this.j & 4) <= 0) {
                return i4;
            }
            i5 = this.l;
        } else {
            i4 = p(i2, i3) ? this.k : 0;
            if ((this.f987i & 4) <= 0) {
                return i4;
            }
            i5 = this.k;
        }
        return i4 + i5;
    }

    @Override // defpackage.cq3
    public final int g(int i2, int i3, int i4) {
        return ViewGroup.getChildMeasureSpec(i2, i3, i4);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @Override // defpackage.cq3
    public int getAlignContent() {
        return this.e;
    }

    @Override // defpackage.cq3
    public int getAlignItems() {
        return this.d;
    }

    @Nullable
    public Drawable getDividerDrawableHorizontal() {
        return this.g;
    }

    @Nullable
    public Drawable getDividerDrawableVertical() {
        return this.f986h;
    }

    @Override // defpackage.cq3
    public int getFlexDirection() {
        return this.a;
    }

    @Override // defpackage.cq3
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<a> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.p.size());
        for (a aVar : this.p) {
            if (aVar.a() != 0) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    @Override // defpackage.cq3
    public List<a> getFlexLinesInternal() {
        return this.p;
    }

    @Override // defpackage.cq3
    public int getFlexWrap() {
        return this.b;
    }

    public int getJustifyContent() {
        return this.c;
    }

    @Override // defpackage.cq3
    public int getLargestMainSize() {
        Iterator it = this.p.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, ((a) it.next()).e);
        }
        return iMax;
    }

    @Override // defpackage.cq3
    public int getMaxLine() {
        return this.f;
    }

    public int getShowDividerHorizontal() {
        return this.f987i;
    }

    public int getShowDividerVertical() {
        return this.j;
    }

    @Override // defpackage.cq3
    public int getSumOfCrossSize() {
        int size = this.p.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            a aVar = (a) this.p.get(i3);
            if (q(i3)) {
                i2 += j() ? this.k : this.l;
            }
            if (r(i3)) {
                i2 += j() ? this.k : this.l;
            }
            i2 += aVar.g;
        }
        return i2;
    }

    @Override // defpackage.cq3
    public final void h(a aVar) {
        if (j()) {
            if ((this.j & 4) > 0) {
                int i2 = aVar.e;
                int i3 = this.l;
                aVar.e = i2 + i3;
                aVar.f += i3;
                return;
            }
            return;
        }
        if ((this.f987i & 4) > 0) {
            int i4 = aVar.e;
            int i5 = this.k;
            aVar.e = i4 + i5;
            aVar.f += i5;
        }
    }

    @Override // defpackage.cq3
    public final boolean j() {
        int i2 = this.a;
        return i2 == 0 || i2 == 1;
    }

    public final void k(Canvas canvas, boolean z, boolean z2) {
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.p.size();
        for (int i2 = 0; i2 < size; i2++) {
            a aVar = (a) this.p.get(i2);
            for (int i3 = 0; i3 < aVar.f990h; i3++) {
                int i4 = aVar.o + i3;
                View viewO = o(i4);
                if (viewO != null && viewO.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) viewO.getLayoutParams();
                    if (p(i4, i3)) {
                        n(canvas, z ? viewO.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : (viewO.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.l, aVar.b, aVar.g);
                    }
                    if (i3 == aVar.f990h - 1 && (this.j & 4) > 0) {
                        n(canvas, z ? (viewO.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.l : viewO.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, aVar.b, aVar.g);
                    }
                }
            }
            if (q(i2)) {
                m(canvas, paddingLeft, z2 ? aVar.d : aVar.b - this.k, iMax);
            }
            if (r(i2) && (this.f987i & 4) > 0) {
                m(canvas, paddingLeft, z2 ? aVar.b - this.k : aVar.d, iMax);
            }
        }
    }

    public final void l(Canvas canvas, boolean z, boolean z2) {
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.p.size();
        for (int i2 = 0; i2 < size; i2++) {
            a aVar = (a) this.p.get(i2);
            for (int i3 = 0; i3 < aVar.f990h; i3++) {
                int i4 = aVar.o + i3;
                View viewO = o(i4);
                if (viewO != null && viewO.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) viewO.getLayoutParams();
                    if (p(i4, i3)) {
                        m(canvas, aVar.a, z2 ? viewO.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : (viewO.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.k, aVar.g);
                    }
                    if (i3 == aVar.f990h - 1 && (this.f987i & 4) > 0) {
                        m(canvas, aVar.a, z2 ? (viewO.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.k : viewO.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, aVar.g);
                    }
                }
            }
            if (q(i2)) {
                n(canvas, z ? aVar.c : aVar.a - this.l, paddingTop, iMax);
            }
            if (r(i2) && (this.j & 4) > 0) {
                n(canvas, z ? aVar.a - this.l : aVar.c, paddingTop, iMax);
            }
        }
    }

    public final void m(Canvas canvas, int i2, int i3, int i4) {
        Drawable drawable = this.g;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i2, i3, i4 + i2, this.k + i3);
        this.g.draw(canvas);
    }

    public final void n(Canvas canvas, int i2, int i3, int i4) {
        Drawable drawable = this.f986h;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i2, i3, this.l + i2, i4 + i3);
        this.f986h.draw(canvas);
    }

    public final View o(int i2) {
        if (i2 < 0) {
            return null;
        }
        int[] iArr = this.m;
        if (i2 >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i2]);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f986h == null && this.g == null) {
            return;
        }
        if (this.f987i == 0 && this.j == 0) {
            return;
        }
        WeakHashMap weakHashMap = d7b.a;
        int layoutDirection = getLayoutDirection();
        int i2 = this.a;
        if (i2 == 0) {
            k(canvas, layoutDirection == 1, this.b == 2);
            return;
        }
        if (i2 == 1) {
            k(canvas, layoutDirection != 1, this.b == 2);
            return;
        }
        if (i2 == 2) {
            boolean z = layoutDirection == 1;
            if (this.b == 2) {
                z = !z;
            }
            l(canvas, z, false);
            return;
        }
        if (i2 != 3) {
            return;
        }
        boolean z2 = layoutDirection == 1;
        if (this.b == 2) {
            z2 = !z2;
        }
        l(canvas, z2, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        WeakHashMap weakHashMap = d7b.a;
        int layoutDirection = getLayoutDirection();
        int i6 = this.a;
        if (i6 == 0) {
            boolean z2 = false;
            if (layoutDirection == 1) {
                z2 = true;
            }
            s(i2, i3, i4, i5, z2);
            return;
        }
        if (i6 == 1) {
            boolean z3 = false;
            if (layoutDirection != 1) {
                z3 = true;
            }
            s(i2, i3, i4, i5, z3);
            return;
        }
        if (i6 == 2) {
            boolean z4 = false;
            if (layoutDirection == 1) {
                z4 = true;
            }
            if (this.b == 2) {
                z4 = !z4;
            }
            t(i2, i3, i4, i5, z4, false);
            return;
        }
        if (i6 != 3) {
            cp.h(this.a, "Invalid flex direction is set: ");
            return;
        }
        boolean z5 = layoutDirection == 1;
        if (this.b == 2) {
            z5 = !z5;
        }
        t(i2, i3, i4, i5, z5, true);
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        if (this.n == null) {
            this.n = new SparseIntArray(getChildCount());
        }
        SparseIntArray sparseIntArray = this.n;
        b bVar = this.o;
        cq3 cq3Var = bVar.a;
        int flexItemCount = cq3Var.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            SparseIntArray sparseIntArray2 = this.n;
            int flexItemCount2 = bVar.a.getFlexItemCount();
            this.m = b.r(flexItemCount2, bVar.f(flexItemCount2), sparseIntArray2);
            break;
        }
        for (int i4 = 0; i4 < flexItemCount; i4++) {
            View viewB = cq3Var.b(i4);
            if (viewB != null && ((FlexItem) viewB.getLayoutParams()).getOrder() != sparseIntArray.get(i4)) {
                SparseIntArray sparseIntArray3 = this.n;
                int flexItemCount3 = bVar.a.getFlexItemCount();
                this.m = b.r(flexItemCount3, bVar.f(flexItemCount3), sparseIntArray3);
                break;
            }
        }
        int i5 = this.a;
        ec2 ec2Var = this.q;
        if (i5 != 0 && i5 != 1) {
            if (i5 != 2 && i5 != 3) {
                cp.h(this.a, "Invalid value for the flex direction is set: ");
                return;
            }
            this.p.clear();
            ec2Var.a = null;
            ec2Var.b = 0;
            this.o.b(this.q, i3, i2, Integer.MAX_VALUE, 0, -1, null);
            this.p = ec2Var.a;
            bVar.h(i2, i3, 0);
            bVar.g(i2, i3, getPaddingRight() + getPaddingLeft());
            bVar.u(0);
            u(this.a, i2, i3, ec2Var.b);
            return;
        }
        this.p.clear();
        ec2Var.a = null;
        ec2Var.b = 0;
        this.o.b(this.q, i2, i3, Integer.MAX_VALUE, 0, -1, null);
        this.p = ec2Var.a;
        bVar.h(i2, i3, 0);
        if (this.d == 3) {
            for (a aVar : this.p) {
                int iMax = Integer.MIN_VALUE;
                for (int i6 = 0; i6 < aVar.f990h; i6++) {
                    View viewO = o(aVar.o + i6);
                    if (viewO != null && viewO.getVisibility() != 8) {
                        LayoutParams layoutParams = (LayoutParams) viewO.getLayoutParams();
                        int i7 = this.b;
                        int i8 = aVar.l;
                        iMax = i7 != 2 ? Math.max(iMax, viewO.getMeasuredHeight() + Math.max(i8 - viewO.getBaseline(), ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) : Math.max(iMax, viewO.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + Math.max(viewO.getBaseline() + (i8 - viewO.getMeasuredHeight()), ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin));
                    }
                }
                aVar.g = iMax;
            }
        }
        bVar.g(i2, i3, getPaddingBottom() + getPaddingTop());
        bVar.u(0);
        u(this.a, i2, i3, ec2Var.b);
    }

    public final boolean p(int i2, int i3) {
        for (int i4 = 1; i4 <= i3; i4++) {
            View viewO = o(i2 - i4);
            if (viewO != null && viewO.getVisibility() != 8) {
                if (j()) {
                    return (this.j & 2) != 0;
                }
                return (this.f987i & 2) != 0;
            }
        }
        if (j()) {
            return (this.j & 1) != 0;
        }
        return (this.f987i & 1) != 0;
    }

    public final boolean q(int i2) {
        if (i2 >= 0 && i2 < this.p.size()) {
            for (int i3 = 0; i3 < i2; i3++) {
                if (((a) this.p.get(i3)).a() > 0) {
                    if (j()) {
                        return (this.f987i & 2) != 0;
                    }
                    return (this.j & 2) != 0;
                }
            }
            if (j()) {
                return (this.f987i & 1) != 0;
            }
            if ((this.j & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean r(int i2) {
        if (i2 >= 0 && i2 < this.p.size()) {
            for (int i3 = i2 + 1; i3 < this.p.size(); i3++) {
                if (((a) this.p.get(i3)).a() > 0) {
                    return false;
                }
            }
            if (j()) {
                return (this.f987i & 4) != 0;
            }
            if ((this.j & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00db  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:51:0x0103  */
    /* JADX WARN: Code duplicated, block: B:57:0x0117  */
    /* JADX WARN: Code duplicated, block: B:60:0x011d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0122  */
    /* JADX WARN: Code duplicated, block: B:64:0x0147  */
    /* JADX WARN: Code duplicated, block: B:65:0x0169  */
    /* JADX WARN: Code duplicated, block: B:67:0x0179  */
    /* JADX WARN: Code duplicated, block: B:68:0x0191  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x01df  */
    public final void s(int i2, int i3, int i4, int i5, boolean z) {
        float measuredWidth;
        float f;
        float f2;
        float fMax;
        int i6;
        int i7;
        View viewO;
        boolean z2;
        int i8;
        int i9;
        float f3;
        float f4;
        int i10;
        float f5;
        int i11;
        View view;
        b bVar;
        a aVar;
        b bVar2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i12 = i4 - i2;
        int paddingBottom = (i5 - i3) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        int size = this.p.size();
        for (int i13 = 0; i13 < size; i13++) {
            a aVar2 = (a) this.p.get(i13);
            if (q(i13)) {
                int i14 = this.k;
                paddingBottom -= i14;
                paddingTop += i14;
            }
            int i15 = paddingBottom;
            int i16 = this.c;
            char c = 4;
            int i17 = 2;
            boolean z3 = true;
            if (i16 == 0) {
                measuredWidth = paddingLeft;
                f = i12 - paddingRight;
            } else if (i16 != 1) {
                if (i16 == 2) {
                    int i18 = aVar2.e;
                    measuredWidth = paddingLeft + ((i12 - i18) / 2.0f);
                    f = (i12 - paddingRight) - ((i12 - i18) / 2.0f);
                } else if (i16 == 3) {
                    measuredWidth = paddingLeft;
                    int iA = aVar2.a();
                    f2 = (i12 - aVar2.e) / (iA != 1 ? iA - 1 : 1.0f);
                    f = i12 - paddingRight;
                } else if (i16 == 4) {
                    int iA2 = aVar2.a();
                    float f6 = iA2 != 0 ? (i12 - aVar2.e) / iA2 : 0.0f;
                    float f7 = f6 / 2.0f;
                    measuredWidth = paddingLeft + f7;
                    float f8 = (i12 - paddingRight) - f7;
                    f2 = f6;
                    f = f8;
                } else {
                    if (i16 != 5) {
                        cp.h(this.c, "Invalid justifyContent is set: ");
                        return;
                    }
                    int iA3 = aVar2.a();
                    f2 = iA3 != 0 ? (i12 - aVar2.e) / (iA3 + 1) : 0.0f;
                    measuredWidth = paddingLeft + f2;
                    f = (i12 - paddingRight) - f2;
                }
                fMax = Math.max(f2, 0.0f);
                i6 = 0;
                while (i6 < aVar2.f990h) {
                    i7 = aVar2.o + i6;
                    viewO = o(i7);
                    char c2 = c;
                    if (viewO != null) {
                        z2 = z3;
                        if (viewO.getVisibility() == 8) {
                            z2 = z2;
                        } else {
                            LayoutParams layoutParams = (LayoutParams) viewO.getLayoutParams();
                            f3 = measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                            f4 = f - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                            if (p(i7, i6)) {
                                int i19 = this.l;
                                float f9 = i19;
                                f3 += f9;
                                f4 -= f9;
                                i10 = i19;
                            } else {
                                i10 = 0;
                            }
                            f5 = f4;
                            if (i6 == aVar2.f990h - 1 || (this.j & 4) <= 0) {
                                i11 = 0;
                            } else {
                                i11 = this.l;
                            }
                            if (this.b == i17) {
                                i9 = i17;
                                bVar2 = this.o;
                                if (z) {
                                    view = viewO;
                                    bVar2.o(view, aVar2, Math.round(f5) - viewO.getMeasuredWidth(), i15 - viewO.getMeasuredHeight(), Math.round(f5), i15);
                                } else {
                                    view = viewO;
                                    bVar2.o(view, aVar2, Math.round(f3), i15 - view.getMeasuredHeight(), view.getMeasuredWidth() + Math.round(f3), i15);
                                }
                                i8 = i15;
                            } else {
                                i6 = i6;
                                view = viewO;
                                z2 = z2;
                                i9 = i17;
                                i8 = i15;
                                bVar = this.o;
                                if (z) {
                                    bVar.o(view, aVar2, Math.round(f5) - view.getMeasuredWidth(), paddingTop, Math.round(f5), view.getMeasuredHeight() + paddingTop);
                                } else {
                                    int i20 = paddingTop;
                                    bVar.o(view, aVar2, Math.round(f3), i20, view.getMeasuredWidth() + Math.round(f3), view.getMeasuredHeight() + i20);
                                    paddingTop = i20;
                                }
                            }
                            measuredWidth = f3 + view.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                            float measuredWidth2 = f5 - ((view.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
                            if (z) {
                                aVar = aVar2;
                                aVar.b(view, i11, 0, i10, 0);
                            } else {
                                aVar = aVar2;
                                aVar.b(view, i10, 0, i11, 0);
                            }
                            aVar2 = aVar;
                            f = measuredWidth2;
                        }
                        i6++;
                        c = c2;
                        i17 = i9;
                        z3 = z2;
                        i15 = i8;
                    } else {
                        z2 = z3;
                    }
                    i9 = i17;
                    i6 = i6;
                    i8 = i15;
                    i6++;
                    c = c2;
                    i17 = i9;
                    z3 = z2;
                    i15 = i8;
                }
                int i21 = aVar2.g;
                paddingTop += i21;
                paddingBottom = i15 - i21;
            } else {
                int i22 = aVar2.e;
                f = i22 - paddingLeft;
                measuredWidth = (i12 - i22) + paddingRight;
            }
            f2 = 0.0f;
            fMax = Math.max(f2, 0.0f);
            i6 = 0;
            while (i6 < aVar2.f990h) {
                i7 = aVar2.o + i6;
                viewO = o(i7);
                char c3 = c;
                if (viewO != null) {
                    z2 = z3;
                    if (viewO.getVisibility() == 8) {
                        z2 = z2;
                    } else {
                        LayoutParams layoutParams2 = (LayoutParams) viewO.getLayoutParams();
                        f3 = measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                        f4 = f - ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                        if (p(i7, i6)) {
                            int i110 = this.l;
                            float f10 = i110;
                            f3 += f10;
                            f4 -= f10;
                            i10 = i110;
                        } else {
                            i10 = 0;
                        }
                        f5 = f4;
                        if (i6 == aVar2.f990h - 1) {
                            i11 = 0;
                        } else {
                            i11 = 0;
                        }
                        if (this.b == i17) {
                            i9 = i17;
                            bVar2 = this.o;
                            if (z) {
                                view = viewO;
                                bVar2.o(view, aVar2, Math.round(f5) - viewO.getMeasuredWidth(), i15 - viewO.getMeasuredHeight(), Math.round(f5), i15);
                            } else {
                                view = viewO;
                                bVar2.o(view, aVar2, Math.round(f3), i15 - view.getMeasuredHeight(), view.getMeasuredWidth() + Math.round(f3), i15);
                            }
                            i8 = i15;
                        } else {
                            i6 = i6;
                            view = viewO;
                            z2 = z2;
                            i9 = i17;
                            i8 = i15;
                            bVar = this.o;
                            if (z) {
                                bVar.o(view, aVar2, Math.round(f5) - view.getMeasuredWidth(), paddingTop, Math.round(f5), view.getMeasuredHeight() + paddingTop);
                            } else {
                                int i23 = paddingTop;
                                bVar.o(view, aVar2, Math.round(f3), i23, view.getMeasuredWidth() + Math.round(f3), view.getMeasuredHeight() + i23);
                                paddingTop = i23;
                            }
                        }
                        measuredWidth = f3 + view.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                        float measuredWidth3 = f5 - ((view.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin);
                        if (z) {
                            aVar = aVar2;
                            aVar.b(view, i11, 0, i10, 0);
                        } else {
                            aVar = aVar2;
                            aVar.b(view, i10, 0, i11, 0);
                        }
                        aVar2 = aVar;
                        f = measuredWidth3;
                    }
                    i6++;
                    c = c3;
                    i17 = i9;
                    z3 = z2;
                    i15 = i8;
                } else {
                    z2 = z3;
                }
                i9 = i17;
                i6 = i6;
                i8 = i15;
                i6++;
                c = c3;
                i17 = i9;
                z3 = z2;
                i15 = i8;
            }
            int i24 = aVar2.g;
            paddingTop += i24;
            paddingBottom = i15 - i24;
        }
    }

    public void setAlignContent(int i2) {
        if (this.e != i2) {
            this.e = i2;
            requestLayout();
        }
    }

    public void setAlignItems(int i2) {
        if (this.d != i2) {
            this.d = i2;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(@Nullable Drawable drawable) {
        if (drawable == this.g) {
            return;
        }
        this.g = drawable;
        if (drawable != null) {
            this.k = drawable.getIntrinsicHeight();
        } else {
            this.k = 0;
        }
        if (this.g == null && this.f986h == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
        requestLayout();
    }

    public void setDividerDrawableVertical(@Nullable Drawable drawable) {
        if (drawable == this.f986h) {
            return;
        }
        this.f986h = drawable;
        if (drawable != null) {
            this.l = drawable.getIntrinsicWidth();
        } else {
            this.l = 0;
        }
        if (this.g == null && this.f986h == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
        requestLayout();
    }

    public void setFlexDirection(int i2) {
        if (this.a != i2) {
            this.a = i2;
            requestLayout();
        }
    }

    @Override // defpackage.cq3
    public void setFlexLines(List<a> list) {
        this.p = list;
    }

    public void setFlexWrap(int i2) {
        if (this.b != i2) {
            this.b = i2;
            requestLayout();
        }
    }

    public void setJustifyContent(int i2) {
        if (this.c != i2) {
            this.c = i2;
            requestLayout();
        }
    }

    public void setMaxLine(int i2) {
        if (this.f != i2) {
            this.f = i2;
            requestLayout();
        }
    }

    public void setShowDivider(int i2) {
        setShowDividerVertical(i2);
        setShowDividerHorizontal(i2);
    }

    public void setShowDividerHorizontal(int i2) {
        if (i2 != this.f987i) {
            this.f987i = i2;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i2) {
        if (i2 != this.j) {
            this.j = i2;
            requestLayout();
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:46:0x00de  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:57:0x010d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0114 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0116  */
    /* JADX WARN: Code duplicated, block: B:63:0x0137  */
    /* JADX WARN: Code duplicated, block: B:64:0x0154  */
    /* JADX WARN: Code duplicated, block: B:66:0x015c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0176  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c3  */
    public final void t(int i2, int i3, int i4, int i5, boolean z, boolean z2) {
        float measuredHeight;
        float f;
        float f2;
        float fMax;
        int i6;
        int i7;
        int i8;
        View viewO;
        char c;
        int i9;
        int i10;
        float f3;
        float f4;
        int i11;
        float f5;
        int i12;
        b bVar;
        a aVar;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i13 = i5 - i3;
        int i14 = (i4 - i2) - paddingRight;
        int size = this.p.size();
        for (int i15 = 0; i15 < size; i15++) {
            a aVar2 = (a) this.p.get(i15);
            if (q(i15)) {
                int i16 = this.l;
                paddingLeft += i16;
                i14 -= i16;
            }
            int i17 = i14;
            int i18 = this.c;
            char c2 = 4;
            int i19 = 1;
            if (i18 == 0) {
                measuredHeight = paddingTop;
                f = i13 - paddingBottom;
            } else if (i18 != 1) {
                if (i18 == 2) {
                    float f6 = (i13 - aVar2.e) / 2.0f;
                    measuredHeight = paddingTop + f6;
                    f = (i13 - paddingBottom) - f6;
                } else if (i18 == 3) {
                    measuredHeight = paddingTop;
                    int iA = aVar2.a();
                    f2 = (i13 - aVar2.e) / (iA != 1 ? iA - 1 : 1.0f);
                    f = i13 - paddingBottom;
                } else if (i18 == 4) {
                    int iA2 = aVar2.a();
                    f2 = iA2 != 0 ? (i13 - aVar2.e) / iA2 : 0.0f;
                    float f7 = f2 / 2.0f;
                    measuredHeight = paddingTop + f7;
                    f = (i13 - paddingBottom) - f7;
                } else {
                    if (i18 != 5) {
                        cp.h(this.c, "Invalid justifyContent is set: ");
                        return;
                    }
                    int iA3 = aVar2.a();
                    f2 = iA3 != 0 ? (i13 - aVar2.e) / (iA3 + 1) : 0.0f;
                    measuredHeight = paddingTop + f2;
                    f = (i13 - paddingBottom) - f2;
                }
                fMax = Math.max(f2, 0.0f);
                i6 = 0;
                while (i6 < aVar2.f990h) {
                    i7 = aVar2.o + i6;
                    i8 = i19;
                    viewO = o(i7);
                    if (viewO != null) {
                        c = c2;
                        if (viewO.getVisibility() == 8) {
                            LayoutParams layoutParams = (LayoutParams) viewO.getLayoutParams();
                            f3 = measuredHeight + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                            f4 = f - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                            if (p(i7, i6)) {
                                i11 = this.k;
                                float f8 = i11;
                                f3 += f8;
                                f4 -= f8;
                            } else {
                                i11 = 0;
                            }
                            f5 = f4;
                            if (i6 == aVar2.f990h - i8 || (this.f987i & 4) <= 0) {
                                i12 = 0;
                            } else {
                                i12 = this.k;
                            }
                            i10 = i6;
                            bVar = this.o;
                            if (z) {
                                if (z2) {
                                    bVar.p(viewO, aVar2, true, i17 - viewO.getMeasuredWidth(), Math.round(f5) - viewO.getMeasuredHeight(), i17, Math.round(f5));
                                } else {
                                    bVar.p(viewO, aVar2, true, i17 - viewO.getMeasuredWidth(), Math.round(f3), i17, viewO.getMeasuredHeight() + Math.round(f3));
                                }
                                i9 = i17;
                            } else {
                                i10 = i10;
                                i8 = i8;
                                i9 = i17;
                                if (z2) {
                                    bVar.p(viewO, aVar2, false, paddingLeft, Math.round(f5) - viewO.getMeasuredHeight(), viewO.getMeasuredWidth() + paddingLeft, Math.round(f5));
                                } else {
                                    int i20 = paddingLeft;
                                    bVar.p(viewO, aVar2, false, i20, Math.round(f3), viewO.getMeasuredWidth() + i20, viewO.getMeasuredHeight() + Math.round(f3));
                                    paddingLeft = i20;
                                }
                            }
                            measuredHeight = f3 + viewO.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                            float measuredHeight2 = f5 - ((viewO.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin);
                            if (z2) {
                                aVar = aVar2;
                                aVar.b(viewO, 0, i12, 0, i11);
                            } else {
                                aVar = aVar2;
                                aVar.b(viewO, 0, i11, 0, i12);
                            }
                            aVar2 = aVar;
                            f = measuredHeight2;
                        }
                        i6 = i10 + 1;
                        c2 = c;
                        i19 = i8;
                        i17 = i9;
                    } else {
                        c = c2;
                    }
                    i10 = i6;
                    i8 = i8;
                    i9 = i17;
                    i6 = i10 + 1;
                    c2 = c;
                    i19 = i8;
                    i17 = i9;
                }
                int i21 = aVar2.g;
                paddingLeft += i21;
                i14 = i17 - i21;
            } else {
                int i22 = aVar2.e;
                f = i22 - paddingTop;
                measuredHeight = (i13 - i22) + paddingBottom;
            }
            f2 = 0.0f;
            fMax = Math.max(f2, 0.0f);
            i6 = 0;
            while (i6 < aVar2.f990h) {
                i7 = aVar2.o + i6;
                i8 = i19;
                viewO = o(i7);
                if (viewO != null) {
                    c = c2;
                    if (viewO.getVisibility() == 8) {
                        LayoutParams layoutParams2 = (LayoutParams) viewO.getLayoutParams();
                        f3 = measuredHeight + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                        f4 = f - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        if (p(i7, i6)) {
                            i11 = this.k;
                            float f9 = i11;
                            f3 += f9;
                            f4 -= f9;
                        } else {
                            i11 = 0;
                        }
                        f5 = f4;
                        if (i6 == aVar2.f990h - i8) {
                            i12 = 0;
                        } else {
                            i12 = 0;
                        }
                        i10 = i6;
                        bVar = this.o;
                        if (z) {
                            if (z2) {
                                bVar.p(viewO, aVar2, true, i17 - viewO.getMeasuredWidth(), Math.round(f5) - viewO.getMeasuredHeight(), i17, Math.round(f5));
                            } else {
                                bVar.p(viewO, aVar2, true, i17 - viewO.getMeasuredWidth(), Math.round(f3), i17, viewO.getMeasuredHeight() + Math.round(f3));
                            }
                            i9 = i17;
                        } else {
                            i10 = i10;
                            i8 = i8;
                            i9 = i17;
                            if (z2) {
                                bVar.p(viewO, aVar2, false, paddingLeft, Math.round(f5) - viewO.getMeasuredHeight(), viewO.getMeasuredWidth() + paddingLeft, Math.round(f5));
                            } else {
                                int i23 = paddingLeft;
                                bVar.p(viewO, aVar2, false, i23, Math.round(f3), viewO.getMeasuredWidth() + i23, viewO.getMeasuredHeight() + Math.round(f3));
                                paddingLeft = i23;
                            }
                        }
                        measuredHeight = f3 + viewO.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        float measuredHeight3 = f5 - ((viewO.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin);
                        if (z2) {
                            aVar = aVar2;
                            aVar.b(viewO, 0, i12, 0, i11);
                        } else {
                            aVar = aVar2;
                            aVar.b(viewO, 0, i11, 0, i12);
                        }
                        aVar2 = aVar;
                        f = measuredHeight3;
                    }
                    i6 = i10 + 1;
                    c2 = c;
                    i19 = i8;
                    i17 = i9;
                } else {
                    c = c2;
                }
                i10 = i6;
                i8 = i8;
                i9 = i17;
                i6 = i10 + 1;
                c2 = c;
                i19 = i8;
                i17 = i9;
            }
            int i24 = aVar2.g;
            paddingLeft += i24;
            i14 = i17 - i24;
        }
    }

    public final void u(int i2, int i3, int i4, int i5) {
        int paddingBottom;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int size2 = View.MeasureSpec.getSize(i4);
        if (i2 == 0 || i2 == 1) {
            paddingBottom = getPaddingBottom() + getPaddingTop() + getSumOfCrossSize();
            largestMainSize = getLargestMainSize();
        } else {
            if (i2 != 2 && i2 != 3) {
                zg0.p(dv9.h("Invalid flex direction: ", i2));
                return;
            }
            paddingBottom = getLargestMainSize();
            largestMainSize = getPaddingRight() + getPaddingLeft() + getSumOfCrossSize();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i5 = View.combineMeasuredStates(i5, 16777216);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i3, i5);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i3, i5);
        } else if (mode != 1073741824) {
            j2b.h(dv9.h("Unknown width mode is set: ", mode));
            return;
        } else {
            if (size < largestMainSize) {
                i5 = View.combineMeasuredStates(i5, 16777216);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i3, i5);
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < paddingBottom) {
                i5 = View.combineMeasuredStates(i5, 256);
            } else {
                size2 = paddingBottom;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i4, i5);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(paddingBottom, i4, i5);
        } else if (mode2 != 1073741824) {
            j2b.h(dv9.h("Unknown height mode is set: ", mode2));
            return;
        } else {
            if (size2 < paddingBottom) {
                i5 = View.combineMeasuredStates(i5, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i4, i5);
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // defpackage.cq3
    public final void i(int i2, View view) {
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new c();
        private int mAlignSelf;
        private float mFlexBasisPercent;
        private float mFlexGrow;
        private float mFlexShrink;
        private int mMaxHeight;
        private int mMaxWidth;
        private int mMinHeight;
        private int mMinWidth;
        private int mOrder;
        private boolean mWrapBefore;

        public LayoutParams(Parcel parcel) {
            super(0, 0);
            this.mOrder = 1;
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
            this.mOrder = parcel.readInt();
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
            return this.mOrder;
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
            this.mOrder = i2;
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
            parcel.writeInt(this.mOrder);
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

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.mOrder = 1;
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
            this.mOrder = layoutParams.mOrder;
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

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.mOrder = 1;
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
        }

        public LayoutParams(int i2, int i3) {
            super(new ViewGroup.LayoutParams(i2, i3));
            this.mOrder = 1;
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.mOrder = 1;
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.mOrder = 1;
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ne8.b);
            this.mOrder = typedArrayObtainStyledAttributes.getInt(8, 1);
            this.mFlexGrow = typedArrayObtainStyledAttributes.getFloat(2, 0.0f);
            this.mFlexShrink = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
            this.mAlignSelf = typedArrayObtainStyledAttributes.getInt(0, -1);
            this.mFlexBasisPercent = typedArrayObtainStyledAttributes.getFraction(1, 1, 1, -1.0f);
            this.mMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
            this.mMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
            this.mMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, FlexItem.MAX_SIZE);
            this.mMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, FlexItem.MAX_SIZE);
            this.mWrapBefore = typedArrayObtainStyledAttributes.getBoolean(9, false);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
