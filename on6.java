package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.Constraints;
import androidx.constraintlayout.widget.c;
import androidx.constraintlayout.widget.d;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class on6 {
    public mo1 a = new mo1();
    public mo1 b = new mo1();
    public d c = null;
    public d d = null;
    public int e;
    public int f;
    public final /* synthetic */ MotionLayout g;

    public on6(MotionLayout motionLayout) {
        this.g = motionLayout;
    }

    public static void c(mo1 mo1Var, mo1 mo1Var2) {
        lo1 si4Var;
        ArrayList arrayList = mo1Var.u0;
        HashMap map = new HashMap();
        map.put(mo1Var, mo1Var2);
        mo1Var2.u0.clear();
        mo1Var2.h(mo1Var, map);
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            lo1 lo1Var = (lo1) obj;
            if (lo1Var instanceof rc0) {
                si4Var = new rc0();
            } else if (lo1Var instanceof tc4) {
                si4Var = new tc4();
            } else if (lo1Var instanceof hr3) {
                si4Var = new hr3();
            } else if (lo1Var instanceof wq7) {
                si4Var = new wq7();
            } else {
                si4Var = lo1Var instanceof si4 ? new si4() : new lo1();
            }
            mo1Var2.r0(si4Var);
            map.put(lo1Var, si4Var);
        }
        int size2 = arrayList.size();
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            lo1 lo1Var2 = (lo1) obj2;
            ((lo1) map.get(lo1Var2)).h(lo1Var2, map);
        }
    }

    public static lo1 d(mo1 mo1Var, View view) {
        if (mo1Var.h0 == view) {
            return mo1Var;
        }
        ArrayList arrayList = mo1Var.u0;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            lo1 lo1Var = (lo1) arrayList.get(i2);
            if (lo1Var.h0 == view) {
                return lo1Var;
            }
        }
        return null;
    }

    public final void a() {
        int i2;
        HashMap map;
        SparseArray sparseArray;
        int[] iArr;
        int i3;
        Rect rect;
        Rect rect2;
        Interpolator interpolatorLoadInterpolator;
        MotionLayout motionLayout = this.g;
        int childCount = motionLayout.getChildCount();
        HashMap map2 = motionLayout.C;
        map2.clear();
        SparseArray sparseArray2 = new SparseArray();
        int[] iArr2 = new int[childCount];
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = motionLayout.getChildAt(i4);
            gn6 gn6Var = new gn6(childAt);
            int id = childAt.getId();
            iArr2[i4] = id;
            sparseArray2.put(id, gn6Var);
            map2.put(childAt, gn6Var);
        }
        int i5 = 0;
        while (i5 < childCount) {
            View childAt2 = motionLayout.getChildAt(i5);
            gn6 gn6Var2 = (gn6) map2.get(childAt2);
            if (gn6Var2 == null) {
                i2 = childCount;
                map = map2;
                sparseArray = sparseArray2;
                iArr = iArr2;
                i3 = i5;
            } else {
                Rect rect3 = gn6Var2.a;
                qn6 qn6Var = gn6Var2.f;
                if (this.c != null) {
                    lo1 lo1VarD = d(this.a, childAt2);
                    if (lo1VarD != null) {
                        Rect rectQ = MotionLayout.q(motionLayout, lo1VarD);
                        map = map2;
                        d dVar = this.c;
                        iArr = iArr2;
                        int width = motionLayout.getWidth();
                        i3 = i5;
                        int height = motionLayout.getHeight();
                        sparseArray = sparseArray2;
                        int i6 = dVar.c;
                        if (i6 != 0) {
                            gn6.g(rectQ, rect3, i6, width, height);
                        }
                        qn6Var.c = 0.0f;
                        qn6Var.d = 0.0f;
                        gn6Var2.f(qn6Var);
                        i2 = childCount;
                        rect = rect3;
                        qn6Var.e(rectQ.left, rectQ.top, rectQ.width(), rectQ.height());
                        c cVarK = dVar.k(gn6Var2.c);
                        qn6Var.a(cVarK);
                        eo1 eo1Var = cVarK.d;
                        gn6Var2.l = eo1Var.g;
                        gn6Var2.f2871h.d(rectQ, dVar, i6, gn6Var2.c);
                        gn6Var2.B = cVarK.f.f2874i;
                        gn6Var2.D = eo1Var.j;
                        gn6Var2.E = eo1Var.f2702i;
                        Context context = gn6Var2.b.getContext();
                        int i7 = eo1Var.l;
                        String str = eo1Var.k;
                        int i8 = eo1Var.m;
                        if (i7 == -2) {
                            interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(context, i8);
                        } else if (i7 == -1) {
                            interpolatorLoadInterpolator = new fn6(a53.f(str), 0);
                        } else if (i7 == 0) {
                            interpolatorLoadInterpolator = new AccelerateDecelerateInterpolator();
                        } else if (i7 == 1) {
                            interpolatorLoadInterpolator = new AccelerateInterpolator();
                        } else if (i7 == 2) {
                            interpolatorLoadInterpolator = new DecelerateInterpolator();
                        } else if (i7 != 4) {
                            interpolatorLoadInterpolator = i7 != 5 ? null : new OvershootInterpolator();
                        } else {
                            interpolatorLoadInterpolator = new BounceInterpolator();
                        }
                        gn6Var2.F = interpolatorLoadInterpolator;
                    } else {
                        i2 = childCount;
                        map = map2;
                        sparseArray = sparseArray2;
                        iArr = iArr2;
                        i3 = i5;
                        rect = rect3;
                        if (motionLayout.M != 0) {
                            Log.e("MotionLayout", bxb.A() + "no widget for  " + bxb.C(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    }
                } else {
                    i2 = childCount;
                    map = map2;
                    sparseArray = sparseArray2;
                    iArr = iArr2;
                    i3 = i5;
                    rect = rect3;
                }
                if (this.d != null) {
                    lo1 lo1VarD2 = d(this.b, childAt2);
                    if (lo1VarD2 != null) {
                        Rect rectQ2 = MotionLayout.q(motionLayout, lo1VarD2);
                        d dVar2 = this.d;
                        int width2 = motionLayout.getWidth();
                        int height2 = motionLayout.getHeight();
                        qn6 qn6Var2 = gn6Var2.g;
                        int i9 = dVar2.c;
                        if (i9 != 0) {
                            Rect rect4 = rect;
                            gn6.g(rectQ2, rect4, i9, width2, height2);
                            rect2 = rect4;
                        } else {
                            rect2 = rectQ2;
                        }
                        qn6Var2.c = 1.0f;
                        qn6Var2.d = 1.0f;
                        gn6Var2.f(qn6Var2);
                        qn6Var2.e(rect2.left, rect2.top, rect2.width(), rect2.height());
                        qn6Var2.a(dVar2.k(gn6Var2.c));
                        gn6Var2.f2872i.d(rect2, dVar2, i9, gn6Var2.c);
                    } else if (motionLayout.M != 0) {
                        Log.e("MotionLayout", bxb.A() + "no widget for  " + bxb.C(childAt2) + " (" + childAt2.getClass().getName() + ")");
                    }
                }
            }
            i5 = i3 + 1;
            map2 = map;
            iArr2 = iArr;
            sparseArray2 = sparseArray;
            childCount = i2;
        }
        SparseArray sparseArray3 = sparseArray2;
        int[] iArr3 = iArr2;
        int i10 = childCount;
        int i11 = 0;
        while (i11 < i10) {
            SparseArray sparseArray4 = sparseArray3;
            gn6 gn6Var3 = (gn6) sparseArray4.get(iArr3[i11]);
            int i12 = gn6Var3.f.k;
            if (i12 != -1) {
                gn6 gn6Var4 = (gn6) sparseArray4.get(i12);
                gn6Var3.f.g(gn6Var4, gn6Var4.f);
                gn6Var3.g.g(gn6Var4, gn6Var4.g);
            }
            i11++;
            sparseArray3 = sparseArray4;
        }
    }

    public final void b(int i2, int i3) {
        MotionLayout motionLayout = this.g;
        int optimizationLevel = motionLayout.getOptimizationLevel();
        if (motionLayout.x == motionLayout.getStartState()) {
            mo1 mo1Var = this.b;
            d dVar = this.d;
            motionLayout.o(mo1Var, optimizationLevel, (dVar == null || dVar.c == 0) ? i2 : i3, (dVar == null || dVar.c == 0) ? i3 : i2);
            d dVar2 = this.c;
            if (dVar2 != null) {
                mo1 mo1Var2 = this.a;
                int i4 = dVar2.c;
                int i5 = i4 == 0 ? i2 : i3;
                if (i4 == 0) {
                    i2 = i3;
                }
                motionLayout.o(mo1Var2, optimizationLevel, i5, i2);
                return;
            }
            return;
        }
        d dVar3 = this.c;
        if (dVar3 != null) {
            mo1 mo1Var3 = this.a;
            int i6 = dVar3.c;
            motionLayout.o(mo1Var3, optimizationLevel, i6 == 0 ? i2 : i3, i6 == 0 ? i3 : i2);
        }
        mo1 mo1Var4 = this.b;
        d dVar4 = this.d;
        int i7 = (dVar4 == null || dVar4.c == 0) ? i2 : i3;
        if (dVar4 == null || dVar4.c == 0) {
            i2 = i3;
        }
        motionLayout.o(mo1Var4, optimizationLevel, i7, i2);
    }

    public final void e(d dVar, d dVar2) {
        this.c = dVar;
        this.d = dVar2;
        this.a = new mo1();
        this.b = new mo1();
        mo1 mo1Var = this.a;
        boolean z = MotionLayout.H0;
        MotionLayout motionLayout = this.g;
        mo1 mo1Var2 = motionLayout.c;
        mo1Var.H0(mo1Var2.y0);
        this.b.H0(mo1Var2.y0);
        this.a.G0();
        this.b.G0();
        c(mo1Var2, this.a);
        c(mo1Var2, this.b);
        if (motionLayout.G > 0.5d) {
            if (dVar != null) {
                g(this.a, dVar);
            }
            g(this.b, dVar2);
        } else {
            g(this.b, dVar2);
            if (dVar != null) {
                g(this.a, dVar);
            }
        }
        this.a.z0 = motionLayout.l();
        this.a.K0();
        this.b.z0 = motionLayout.l();
        this.b.K0();
        ViewGroup.LayoutParams layoutParams = motionLayout.getLayoutParams();
        if (layoutParams != null) {
            if (layoutParams.width == -2) {
                mo1 mo1Var3 = this.a;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                mo1Var3.W(constraintWidget$DimensionBehaviour);
                this.b.W(constraintWidget$DimensionBehaviour);
            }
            if (layoutParams.height == -2) {
                mo1 mo1Var4 = this.a;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                mo1Var4.h0(constraintWidget$DimensionBehaviour2);
                this.b.h0(constraintWidget$DimensionBehaviour2);
            }
        }
    }

    public final void f() {
        MotionLayout motionLayout = this.g;
        int i2 = motionLayout.z;
        int i3 = motionLayout.A;
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        motionLayout.r0 = mode;
        motionLayout.s0 = mode2;
        motionLayout.getOptimizationLevel();
        b(i2, i3);
        int i4 = 0;
        if (!(motionLayout.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
            b(i2, i3);
            motionLayout.n0 = this.a.u();
            motionLayout.o0 = this.a.o();
            motionLayout.p0 = this.b.u();
            int iO = this.b.o();
            motionLayout.q0 = iO;
            motionLayout.m0 = (motionLayout.n0 == motionLayout.p0 && motionLayout.o0 == iO) ? false : true;
        }
        int i5 = motionLayout.n0;
        int i6 = motionLayout.o0;
        int i7 = motionLayout.r0;
        if (i7 == Integer.MIN_VALUE || i7 == 0) {
            i5 = (int) ((motionLayout.t0 * (motionLayout.p0 - i5)) + i5);
        }
        int i8 = motionLayout.s0;
        if (i8 == Integer.MIN_VALUE || i8 == 0) {
            i6 = (int) ((motionLayout.t0 * (motionLayout.q0 - i6)) + i6);
        }
        mo1 mo1Var = this.a;
        motionLayout.n(i2, i3, i5, i6, mo1Var.I0 || this.b.I0, mo1Var.J0 || this.b.J0);
        HashMap map = motionLayout.C;
        int childCount = motionLayout.getChildCount();
        motionLayout.B0.a();
        motionLayout.K = true;
        SparseArray sparseArray = new SparseArray();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = motionLayout.getChildAt(i9);
            sparseArray.put(childAt.getId(), (gn6) map.get(childAt));
        }
        int width = motionLayout.getWidth();
        int height = motionLayout.getHeight();
        vn6 vn6Var = motionLayout.s.c;
        int i10 = vn6Var != null ? vn6Var.p : -1;
        if (i10 != -1) {
            for (int i11 = 0; i11 < childCount; i11++) {
                gn6 gn6Var = (gn6) map.get(motionLayout.getChildAt(i11));
                if (gn6Var != null) {
                    gn6Var.A = i10;
                }
            }
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = new int[map.size()];
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            gn6 gn6Var2 = (gn6) map.get(motionLayout.getChildAt(i13));
            int i14 = gn6Var2.f.k;
            if (i14 != -1) {
                sparseBooleanArray.put(i14, true);
                iArr[i12] = gn6Var2.f.k;
                i12++;
            }
        }
        if (motionLayout.f0 != null) {
            for (int i15 = 0; i15 < i12; i15++) {
                gn6 gn6Var3 = (gn6) map.get(motionLayout.findViewById(iArr[i15]));
                if (gn6Var3 != null) {
                    motionLayout.s.f(gn6Var3);
                }
            }
            ArrayList arrayList = motionLayout.f0;
            int size = arrayList.size();
            int i16 = 0;
            while (i16 < size) {
                Object obj = arrayList.get(i16);
                i16++;
                ((MotionHelper) obj).s(motionLayout, map);
            }
            for (int i17 = 0; i17 < i12; i17++) {
                gn6 gn6Var4 = (gn6) map.get(motionLayout.findViewById(iArr[i17]));
                if (gn6Var4 != null) {
                    gn6Var4.h(width, height, motionLayout.getNanoTime());
                }
            }
        } else {
            for (int i18 = 0; i18 < i12; i18++) {
                gn6 gn6Var5 = (gn6) map.get(motionLayout.findViewById(iArr[i18]));
                if (gn6Var5 != null) {
                    motionLayout.s.f(gn6Var5);
                    gn6Var5.h(width, height, motionLayout.getNanoTime());
                }
            }
        }
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt2 = motionLayout.getChildAt(i19);
            gn6 gn6Var6 = (gn6) map.get(childAt2);
            if (!sparseBooleanArray.get(childAt2.getId()) && gn6Var6 != null) {
                motionLayout.s.f(gn6Var6);
                gn6Var6.h(width, height, motionLayout.getNanoTime());
            }
        }
        vn6 vn6Var2 = motionLayout.s.c;
        float f = vn6Var2 != null ? vn6Var2.f4399i : 0.0f;
        if (f != 0.0f) {
            boolean z = ((double) f) < 0.0d;
            float fAbs = Math.abs(f);
            float fMax = -3.4028235E38f;
            float fMin = Float.MAX_VALUE;
            float fMax2 = -3.4028235E38f;
            float fMin2 = Float.MAX_VALUE;
            for (int i20 = 0; i20 < childCount; i20++) {
                gn6 gn6Var7 = (gn6) map.get(motionLayout.getChildAt(i20));
                if (!Float.isNaN(gn6Var7.l)) {
                    for (int i21 = 0; i21 < childCount; i21++) {
                        gn6 gn6Var8 = (gn6) map.get(motionLayout.getChildAt(i21));
                        if (!Float.isNaN(gn6Var8.l)) {
                            fMin = Math.min(fMin, gn6Var8.l);
                            fMax = Math.max(fMax, gn6Var8.l);
                        }
                    }
                    while (i4 < childCount) {
                        gn6 gn6Var9 = (gn6) map.get(motionLayout.getChildAt(i4));
                        if (!Float.isNaN(gn6Var9.l)) {
                            gn6Var9.n = 1.0f / (1.0f - fAbs);
                            float f2 = gn6Var9.l;
                            if (z) {
                                gn6Var9.m = fAbs - (((fMax - f2) / (fMax - fMin)) * fAbs);
                            } else {
                                gn6Var9.m = fAbs - (((f2 - fMin) * fAbs) / (fMax - fMin));
                            }
                        }
                        i4++;
                    }
                    return;
                }
                qn6 qn6Var = gn6Var7.g;
                float f3 = qn6Var.e;
                float f4 = qn6Var.f;
                float f5 = z ? f4 - f3 : f4 + f3;
                fMin2 = Math.min(fMin2, f5);
                fMax2 = Math.max(fMax2, f5);
            }
            while (i4 < childCount) {
                gn6 gn6Var10 = (gn6) map.get(motionLayout.getChildAt(i4));
                qn6 qn6Var2 = gn6Var10.g;
                float f6 = qn6Var2.e;
                float f7 = qn6Var2.f;
                float f8 = z ? f7 - f6 : f7 + f6;
                gn6Var10.n = 1.0f / (1.0f - fAbs);
                gn6Var10.m = fAbs - (((f8 - fMin2) * fAbs) / (fMax2 - fMin2));
                i4++;
            }
        }
    }

    public final void g(mo1 mo1Var, d dVar) {
        c cVar;
        c cVar2;
        SparseArray sparseArray = new SparseArray();
        Constraints.LayoutParams layoutParams = new Constraints.LayoutParams();
        sparseArray.clear();
        sparseArray.put(0, mo1Var);
        MotionLayout motionLayout = this.g;
        sparseArray.put(motionLayout.getId(), mo1Var);
        if (dVar != null && dVar.c != 0) {
            mo1 mo1Var2 = this.b;
            int optimizationLevel = motionLayout.getOptimizationLevel();
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(motionLayout.getHeight(), 1073741824);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(motionLayout.getWidth(), 1073741824);
            boolean z = MotionLayout.H0;
            motionLayout.o(mo1Var2, optimizationLevel, iMakeMeasureSpec, iMakeMeasureSpec2);
        }
        ArrayList arrayList = mo1Var.u0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            lo1 lo1Var = (lo1) obj;
            lo1Var.j0 = true;
            sparseArray.put(((View) lo1Var.h0).getId(), lo1Var);
        }
        ArrayList arrayList2 = mo1Var.u0;
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            int i4 = i3 + 1;
            lo1 lo1Var2 = (lo1) arrayList2.get(i3);
            View view = (View) lo1Var2.h0;
            int id = view.getId();
            HashMap map = dVar.f;
            if (map.containsKey(Integer.valueOf(id)) && (cVar2 = (c) map.get(Integer.valueOf(id))) != null) {
                cVar2.a(layoutParams);
            }
            lo1Var2.l0(dVar.k(view.getId()).e.c);
            lo1Var2.T(dVar.k(view.getId()).e.d);
            if (view instanceof ConstraintHelper) {
                ConstraintHelper constraintHelper = (ConstraintHelper) view;
                int id2 = constraintHelper.getId();
                HashMap map2 = dVar.f;
                if (map2.containsKey(Integer.valueOf(id2)) && (cVar = (c) map2.get(Integer.valueOf(id2))) != null && (lo1Var2 instanceof si4)) {
                    constraintHelper.l(cVar, (si4) lo1Var2, layoutParams, sparseArray);
                }
                if (view instanceof Barrier) {
                    ((Barrier) view).r();
                }
            }
            layoutParams.resolveLayoutDirection(motionLayout.getLayoutDirection());
            boolean z2 = MotionLayout.H0;
            motionLayout.d(false, view, lo1Var2, layoutParams, sparseArray);
            if (dVar.k(view.getId()).c.c == 1) {
                lo1Var2.i0 = view.getVisibility();
            } else {
                lo1Var2.i0 = dVar.k(view.getId()).c.b;
            }
            i3 = i4;
        }
        ArrayList arrayList3 = mo1Var.u0;
        int size3 = arrayList3.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj2 = arrayList3.get(i5);
            i5++;
            lo1 lo1Var3 = (lo1) obj2;
            if (lo1Var3 instanceof bib) {
                ConstraintHelper constraintHelper2 = (ConstraintHelper) lo1Var3.h0;
                si4 si4Var = (si4) lo1Var3;
                constraintHelper2.p(si4Var, sparseArray);
                bib bibVar = (bib) si4Var;
                for (int i6 = 0; i6 < bibVar.v0; i6++) {
                    lo1 lo1Var4 = bibVar.u0[i6];
                    if (lo1Var4 != null) {
                        lo1Var4.G = true;
                    }
                }
            }
        }
    }
}
