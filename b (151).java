package androidx.constraintlayout.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import defpackage.bib;
import defpackage.bxb;
import defpackage.ci0;
import defpackage.di0;
import defpackage.lo1;
import defpackage.mo1;
import defpackage.tn1;
import defpackage.xn1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements di0 {
    public final ConstraintLayout a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ConstraintLayout f200h;

    public b(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.f200h = constraintLayout;
        this.a = constraintLayout2;
    }

    public static boolean b(int i2, int i3, int i4) {
        if (i2 == i3) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i2);
        View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (mode2 == 1073741824) {
            return (mode == Integer.MIN_VALUE || mode == 0) && i4 == size;
        }
        return false;
    }

    public final void a(int i2, int i3, int i4, int i5, int i6, int i7) {
        this.b = i4;
        this.c = i5;
        this.d = i6;
        this.e = i7;
        this.f = i2;
        this.g = i3;
    }

    public final void c(lo1 lo1Var, ci0 ci0Var) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int baseline;
        int iMax;
        int iMax2;
        boolean z;
        int i2;
        int childMeasureSpec;
        if (lo1Var == null) {
            return;
        }
        tn1 tn1Var = lo1Var.L;
        tn1 tn1Var2 = lo1Var.J;
        if (lo1Var.i0 == 8 && !lo1Var.F) {
            ci0Var.e = 0;
            ci0Var.f = 0;
            ci0Var.g = 0;
            return;
        }
        if (lo1Var.V == null) {
            return;
        }
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ci0Var.a;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ci0Var.b;
        int i3 = ci0Var.c;
        int i4 = ci0Var.d;
        int i5 = this.b + this.c;
        int i6 = this.d;
        View view = (View) lo1Var.h0;
        int[] iArr = xn1.a;
        int i7 = iArr[constraintWidget$DimensionBehaviour.ordinal()];
        if (i7 != 1) {
            if (i7 == 2) {
                childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i6, -2);
            } else if (i7 == 3) {
                int i8 = this.f;
                int i9 = tn1Var2 != null ? tn1Var2.g : 0;
                if (tn1Var != null) {
                    i9 += tn1Var.g;
                }
                childMeasureSpec = ViewGroup.getChildMeasureSpec(i8, i6 + i9, -1);
            } else if (i7 != 4) {
                iMakeMeasureSpec = 0;
            } else {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i6, -2);
                boolean z2 = lo1Var.r == 1;
                int i10 = ci0Var.j;
                if (i10 == 1 || i10 == 2) {
                    boolean z3 = view.getMeasuredHeight() == lo1Var.o();
                    if (ci0Var.j == 2 || !z2 || ((z2 && z3) || (view instanceof Placeholder) || lo1Var.E())) {
                        childMeasureSpec = View.MeasureSpec.makeMeasureSpec(lo1Var.u(), 1073741824);
                    }
                }
            }
            iMakeMeasureSpec = childMeasureSpec;
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        int i11 = iArr[constraintWidget$DimensionBehaviour2.ordinal()];
        if (i11 == 1) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        } else if (i11 == 2) {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i5, -2);
        } else if (i11 == 3) {
            int i12 = this.g;
            int i13 = tn1Var2 != null ? lo1Var.K.g : 0;
            if (tn1Var != null) {
                i13 += lo1Var.M.g;
            }
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, i5 + i13, -1);
        } else if (i11 != 4) {
            iMakeMeasureSpec2 = 0;
        } else {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i5, -2);
            boolean z4 = lo1Var.s == 1;
            int i14 = ci0Var.j;
            if (i14 == 1 || i14 == 2) {
                boolean z5 = view.getMeasuredWidth() == lo1Var.u();
                if (ci0Var.j == 2 || !z4 || ((z4 && z5) || (view instanceof Placeholder) || lo1Var.F())) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(lo1Var.o(), 1073741824);
                }
            }
        }
        mo1 mo1Var = (mo1) lo1Var.V;
        ConstraintLayout constraintLayout = this.f200h;
        if (mo1Var != null && bxb.v(constraintLayout.f196i, 256) && view.getMeasuredWidth() == lo1Var.u() && view.getMeasuredWidth() < mo1Var.u() && view.getMeasuredHeight() == lo1Var.o() && view.getMeasuredHeight() < mo1Var.o() && view.getBaseline() == lo1Var.c0 && !lo1Var.D() && b(lo1Var.H, iMakeMeasureSpec, lo1Var.u()) && b(lo1Var.I, iMakeMeasureSpec2, lo1Var.o())) {
            ci0Var.e = lo1Var.u();
            ci0Var.f = lo1Var.o();
            ci0Var.g = lo1Var.c0;
            return;
        }
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z6 = constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour3;
        boolean z7 = constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
        boolean z8 = constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour4 || constraintWidget$DimensionBehaviour2 == ConstraintWidget$DimensionBehaviour.FIXED;
        boolean z9 = constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour4 || constraintWidget$DimensionBehaviour == ConstraintWidget$DimensionBehaviour.FIXED;
        boolean z10 = z6 && lo1Var.Y > 0.0f;
        boolean z11 = z7 && lo1Var.Y > 0.0f;
        if (view == null) {
            return;
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) view.getLayoutParams();
        int i15 = ci0Var.j;
        if (i15 != 1 && i15 != 2 && z6 && lo1Var.r == 0 && z7 && lo1Var.s == 0) {
            i2 = -1;
            z = false;
            baseline = 0;
            iMax = 0;
            iMax2 = 0;
        } else {
            if ((view instanceof VirtualLayout) && (lo1Var instanceof bib)) {
                ((VirtualLayout) view).s((bib) lo1Var, iMakeMeasureSpec, iMakeMeasureSpec2);
            } else {
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            }
            lo1Var.H = iMakeMeasureSpec;
            lo1Var.I = iMakeMeasureSpec2;
            lo1Var.g = false;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            baseline = view.getBaseline();
            int i16 = lo1Var.u;
            iMax = i16 > 0 ? Math.max(i16, measuredWidth) : measuredWidth;
            int i17 = lo1Var.v;
            if (i17 > 0) {
                iMax = Math.min(i17, iMax);
            }
            int i18 = lo1Var.x;
            iMax2 = i18 > 0 ? Math.max(i18, measuredHeight) : measuredHeight;
            int i19 = iMakeMeasureSpec2;
            int i20 = lo1Var.y;
            if (i20 > 0) {
                iMax2 = Math.min(i20, iMax2);
            }
            if (!bxb.v(constraintLayout.f196i, 1)) {
                if (z10 && z8) {
                    iMax = (int) ((iMax2 * lo1Var.Y) + 0.5f);
                } else if (z11 && z9) {
                    iMax2 = (int) ((iMax / lo1Var.Y) + 0.5f);
                }
            }
            if (measuredWidth == iMax && measuredHeight == iMax2) {
                i2 = -1;
                z = false;
            } else {
                if (measuredWidth != iMax) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                }
                int iMakeMeasureSpec3 = measuredHeight != iMax2 ? View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824) : i19;
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec3);
                lo1Var.H = iMakeMeasureSpec;
                lo1Var.I = iMakeMeasureSpec3;
                z = false;
                lo1Var.g = false;
                iMax = view.getMeasuredWidth();
                iMax2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
                i2 = -1;
            }
        }
        boolean z12 = baseline != i2 ? true : z;
        ci0Var.f448i = (iMax == ci0Var.c && iMax2 == ci0Var.d) ? z : true;
        if (layoutParams.c0) {
            z12 = true;
        }
        if (z12 && baseline != -1 && lo1Var.c0 != baseline) {
            ci0Var.f448i = true;
        }
        ci0Var.e = iMax;
        ci0Var.f = iMax2;
        ci0Var.f447h = z12;
        ci0Var.g = baseline;
    }
}
