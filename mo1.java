package defpackage;

import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.core.widgets.analyzer.e;
import androidx.constraintlayout.core.widgets.analyzer.g;
import androidx.constraintlayout.core.widgets.analyzer.h;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Placeholder;
import androidx.constraintlayout.widget.b;
import java.io.PrintStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class mo1 extends lo1 {
    public final et5 A0;
    public int B0;
    public int C0;
    public int D0;
    public int E0;
    public o31[] F0;
    public o31[] G0;
    public int H0;
    public boolean I0;
    public boolean J0;
    public WeakReference K0;
    public WeakReference L0;
    public WeakReference M0;
    public WeakReference N0;
    public final HashSet O0;
    public final ci0 P0;
    public ArrayList u0 = new ArrayList();
    public final mna v0 = new mna(this);
    public final ef2 w0;
    public int x0;
    public di0 y0;
    public boolean z0;

    public mo1() {
        ef2 ef2Var = new ef2();
        ef2Var.b = true;
        ef2Var.c = true;
        ef2Var.f = new ArrayList();
        new ArrayList();
        ef2Var.f2677h = null;
        ef2Var.f2678i = new ci0();
        ef2Var.g = new ArrayList();
        ef2Var.d = this;
        ef2Var.e = this;
        this.w0 = ef2Var;
        this.y0 = null;
        this.z0 = false;
        this.A0 = new et5();
        this.D0 = 0;
        this.E0 = 0;
        this.F0 = new o31[4];
        this.G0 = new o31[4];
        this.H0 = 257;
        this.I0 = false;
        this.J0 = false;
        this.K0 = null;
        this.L0 = null;
        this.M0 = null;
        this.N0 = null;
        this.O0 = new HashSet();
        this.P0 = new ci0();
    }

    public static void D0(lo1 lo1Var, di0 di0Var, ci0 ci0Var) {
        int i2;
        int i3;
        if (di0Var == null) {
            return;
        }
        int i4 = lo1Var.i0;
        int[] iArr = lo1Var.t;
        if (i4 == 8 || (lo1Var instanceof tc4) || (lo1Var instanceof rc0)) {
            ci0Var.e = 0;
            ci0Var.f = 0;
            return;
        }
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = lo1Var.U;
        ci0Var.a = constraintWidget$DimensionBehaviourArr[0];
        ci0Var.b = constraintWidget$DimensionBehaviourArr[1];
        ci0Var.c = lo1Var.u();
        ci0Var.d = lo1Var.o();
        ci0Var.f448i = false;
        ci0Var.j = 0;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ci0Var.a;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z = constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2;
        boolean z2 = ci0Var.b == constraintWidget$DimensionBehaviour2;
        boolean z3 = z && lo1Var.Y > 0.0f;
        boolean z4 = z2 && lo1Var.Y > 0.0f;
        if (z && lo1Var.x(0) && lo1Var.r == 0 && !z3) {
            ci0Var.a = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            if (z2 && lo1Var.s == 0) {
                ci0Var.a = ConstraintWidget$DimensionBehaviour.FIXED;
            }
            z = false;
        }
        if (z2 && lo1Var.x(1) && lo1Var.s == 0 && !z4) {
            ci0Var.b = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            if (z && lo1Var.r == 0) {
                ci0Var.b = ConstraintWidget$DimensionBehaviour.FIXED;
            }
            z2 = false;
        }
        if (lo1Var.E()) {
            ci0Var.a = ConstraintWidget$DimensionBehaviour.FIXED;
            z = false;
        }
        if (lo1Var.F()) {
            ci0Var.b = ConstraintWidget$DimensionBehaviour.FIXED;
            z2 = false;
        }
        if (z3) {
            if (iArr[0] == 4) {
                ci0Var.a = ConstraintWidget$DimensionBehaviour.FIXED;
            } else if (!z2) {
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ci0Var.b;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.FIXED;
                if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4) {
                    i3 = ci0Var.d;
                } else {
                    ci0Var.a = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    ((b) di0Var).c(lo1Var, ci0Var);
                    i3 = ci0Var.f;
                }
                ci0Var.a = constraintWidget$DimensionBehaviour4;
                ci0Var.c = (int) (lo1Var.Y * i3);
            }
        }
        if (z4) {
            if (iArr[1] == 4) {
                ci0Var.b = ConstraintWidget$DimensionBehaviour.FIXED;
            } else if (!z) {
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = ci0Var.a;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.FIXED;
                if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour6) {
                    i2 = ci0Var.c;
                } else {
                    ci0Var.b = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    ((b) di0Var).c(lo1Var, ci0Var);
                    i2 = ci0Var.e;
                }
                ci0Var.b = constraintWidget$DimensionBehaviour6;
                int i5 = lo1Var.Z;
                float f = lo1Var.Y;
                if (i5 == -1) {
                    ci0Var.d = (int) (i2 / f);
                } else {
                    ci0Var.d = (int) (f * i2);
                }
            }
        }
        ((b) di0Var).c(lo1Var, ci0Var);
        lo1Var.l0(ci0Var.e);
        lo1Var.T(ci0Var.f);
        lo1Var.E = ci0Var.f447h;
        lo1Var.M(ci0Var.g);
        ci0Var.j = 0;
    }

    public final boolean A0() {
        return this.I0;
    }

    /* JADX WARN: Code duplicated, block: B:334:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:347:0x0623  */
    /* JADX WARN: Code duplicated, block: B:363:0x0656  */
    /* JADX WARN: Code duplicated, block: B:368:0x066c  */
    /* JADX WARN: Code duplicated, block: B:378:0x0687  */
    /* JADX WARN: Code duplicated, block: B:383:0x0698  */
    /* JADX WARN: Code duplicated, block: B:390:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:393:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:395:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:399:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:402:0x06e3 A[Catch: Exception -> 0x06f1, LOOP:12: B:401:0x06e1->B:402:0x06e3, LOOP_END, TryCatch #6 {Exception -> 0x06f1, blocks: (B:400:0x06d5, B:402:0x06e3, B:405:0x06f9), top: B:530:0x06d5 }] */
    /* JADX WARN: Code duplicated, block: B:422:0x0732  */
    /* JADX WARN: Code duplicated, block: B:425:0x073a A[Catch: Exception -> 0x0723, TryCatch #5 {Exception -> 0x0723, blocks: (B:414:0x071c, B:423:0x0736, B:425:0x073a, B:427:0x0740, B:428:0x0759, B:430:0x075d, B:432:0x0763, B:436:0x0778, B:439:0x0783, B:441:0x0787, B:443:0x078d), top: B:528:0x071c }] */
    /* JADX WARN: Code duplicated, block: B:430:0x075d A[Catch: Exception -> 0x0723, TryCatch #5 {Exception -> 0x0723, blocks: (B:414:0x071c, B:423:0x0736, B:425:0x073a, B:427:0x0740, B:428:0x0759, B:430:0x075d, B:432:0x0763, B:436:0x0778, B:439:0x0783, B:441:0x0787, B:443:0x078d), top: B:528:0x071c }] */
    /* JADX WARN: Code duplicated, block: B:439:0x0783 A[Catch: Exception -> 0x0723, PHI: r23
      0x0783: PHI (r23v7 tn1) = (r23v2 tn1), (r23v2 tn1), (r23v9 tn1) binds: [B:429:0x075b, B:431:0x0761, B:436:0x0778] A[DONT_GENERATE, DONT_INLINE], TryCatch #5 {Exception -> 0x0723, blocks: (B:414:0x071c, B:423:0x0736, B:425:0x073a, B:427:0x0740, B:428:0x0759, B:430:0x075d, B:432:0x0763, B:436:0x0778, B:439:0x0783, B:441:0x0787, B:443:0x078d), top: B:528:0x071c }] */
    /* JADX WARN: Code duplicated, block: B:441:0x0787 A[Catch: Exception -> 0x0723, TryCatch #5 {Exception -> 0x0723, blocks: (B:414:0x071c, B:423:0x0736, B:425:0x073a, B:427:0x0740, B:428:0x0759, B:430:0x075d, B:432:0x0763, B:436:0x0778, B:439:0x0783, B:441:0x0787, B:443:0x078d), top: B:528:0x071c }] */
    /* JADX WARN: Code duplicated, block: B:451:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:456:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:458:0x07da  */
    /* JADX WARN: Code duplicated, block: B:460:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:462:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:465:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:467:0x0805 A[LOOP:15: B:466:0x0803->B:467:0x0805, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:471:0x0819 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:487:0x088c A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:490:0x08a0  */
    /* JADX WARN: Code duplicated, block: B:493:0x08bf  */
    /* JADX WARN: Code duplicated, block: B:494:0x08ce  */
    /* JADX WARN: Code duplicated, block: B:496:0x08d1  */
    /* JADX WARN: Code duplicated, block: B:498:0x08db A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:501:0x08e3  */
    /* JADX WARN: Code duplicated, block: B:504:0x08f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:508:0x0911 A[PHI: r19 r22
      0x0911: PHI (r19v5 ??) = (r19v4 ??), (r19v7 ??), (r19v7 ??), (r19v7 ??) binds: [B:495:0x08cf, B:503:0x08f6, B:504:0x08f8, B:506:0x08fe] A[DONT_GENERATE, DONT_INLINE]
      0x0911: PHI (r22v8 boolean) = (r22v7 boolean), (r22v9 boolean), (r22v9 boolean), (r22v9 boolean) binds: [B:495:0x08cf, B:503:0x08f6, B:504:0x08f8, B:506:0x08fe] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:510:0x0917  */
    /* JADX WARN: Code duplicated, block: B:511:0x0919  */
    /* JADX WARN: Code duplicated, block: B:515:0x092a  */
    /* JADX WARN: Code duplicated, block: B:578:0x06c5 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v25 */
    /* JADX WARN: Type inference failed for: r19v26 */
    /* JADX WARN: Type inference failed for: r19v27 */
    /* JADX WARN: Type inference failed for: r19v28 */
    /* JADX WARN: Type inference failed for: r19v29 */
    /* JADX WARN: Type inference failed for: r19v30 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r30v0, types: [lo1, mo1] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final void B0() {
        boolean[] zArr;
        int i2;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        tn1 tn1Var;
        tn1 tn1Var2;
        int i3;
        int i4;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        int iU;
        boolean z;
        boolean z2;
        char c;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4;
        boolean z3;
        int i5;
        int i6;
        boolean zE0;
        boolean z4;
        int i7;
        ?? r12;
        boolean z5;
        int i8;
        boolean z6;
        tn1 tn1Var3;
        ?? r13;
        int i9;
        boolean z7;
        boolean z8;
        int iMax;
        boolean z9;
        int iMax2;
        ?? r9;
        ?? r19;
        int i10;
        ?? r110;
        ?? r14;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6;
        boolean zE1;
        int size;
        int i11;
        boolean z10;
        lo1 lo1Var;
        ?? r15;
        int i12;
        WeakReference weakReference;
        WeakReference weakReference2;
        WeakReference weakReference3;
        WeakReference weakReference4;
        lo1 lo1Var2;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7;
        int i13;
        int i14;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour8;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour9;
        asb asbVar;
        asb asbVar2;
        int i15;
        int i16;
        int iO;
        int iB;
        int iB2;
        asb asbVar3;
        asb asbVar4;
        int i17;
        int i18;
        boolean[] zArr2 = bxb.b;
        this.a0 = 0;
        this.b0 = 0;
        this.I0 = false;
        this.J0 = false;
        int size2 = this.u0.size();
        int iMax3 = Math.max(0, u());
        int iMax4 = Math.max(0, o());
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = this.U;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour10 = constraintWidget$DimensionBehaviourArr[1];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour11 = constraintWidget$DimensionBehaviourArr[0];
        int i19 = this.x0;
        tn1 tn1Var4 = this.K;
        tn1 tn1Var5 = this.J;
        if (i19 == 0 && bxb.v(this.H0, 1)) {
            di0 di0Var = this.y0;
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = this.U;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour12 = constraintWidget$DimensionBehaviourArr2[0];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour13 = constraintWidget$DimensionBehaviourArr2[1];
            I();
            ArrayList arrayList = this.u0;
            int size3 = arrayList.size();
            for (int i20 = 0; i20 < size3; i20++) {
                ((lo1) arrayList.get(i20)).I();
            }
            boolean z11 = this.z0;
            if (constraintWidget$DimensionBehaviour12 == ConstraintWidget$DimensionBehaviour.FIXED) {
                Q(0, u());
            } else {
                tn1Var5.l(0);
                this.a0 = 0;
            }
            boolean z12 = false;
            int i21 = 0;
            boolean z13 = false;
            while (i21 < size3) {
                boolean[] zArr3 = zArr2;
                lo1 lo1Var3 = (lo1) arrayList.get(i21);
                boolean z14 = z12;
                if (lo1Var3 instanceof tc4) {
                    tc4 tc4Var = (tc4) lo1Var3;
                    i18 = i21;
                    if (tc4Var.y0 == 1) {
                        int i22 = tc4Var.v0;
                        if (i22 != -1) {
                            tc4Var.r0(i22);
                        } else if (tc4Var.w0 != -1 && E()) {
                            tc4Var.r0(u() - tc4Var.w0);
                        } else if (E()) {
                            tc4Var.r0((int) ((tc4Var.u0 * u()) + 0.5f));
                        }
                        z14 = true;
                    }
                } else {
                    i18 = i21;
                    if ((lo1Var3 instanceof rc0) && ((rc0) lo1Var3).v0() == 0) {
                        z12 = z14;
                        z13 = true;
                    }
                    i21 = i18 + 1;
                    zArr2 = zArr3;
                }
                z12 = z14;
                i21 = i18 + 1;
                zArr2 = zArr3;
            }
            zArr = zArr2;
            if (z12) {
                for (int i23 = 0; i23 < size3; i23 = i17 + 1) {
                    lo1 lo1Var4 = (lo1) arrayList.get(i23);
                    if (lo1Var4 instanceof tc4) {
                        tc4 tc4Var2 = (tc4) lo1Var4;
                        i17 = i23;
                        if (tc4Var2.y0 == 1) {
                            ofa.x(0, di0Var, tc4Var2, z11);
                        }
                    } else {
                        i17 = i23;
                    }
                }
            }
            ofa.x(0, di0Var, this, z11);
            if (z13) {
                for (int i24 = 0; i24 < size3; i24++) {
                    lo1 lo1Var5 = (lo1) arrayList.get(i24);
                    if (lo1Var5 instanceof rc0) {
                        rc0 rc0Var = (rc0) lo1Var5;
                        if (rc0Var.v0() == 0 && rc0Var.u0()) {
                            ofa.x(1, di0Var, rc0Var, z11);
                        }
                    }
                }
            }
            if (constraintWidget$DimensionBehaviour13 == ConstraintWidget$DimensionBehaviour.FIXED) {
                R(0, o());
            } else {
                tn1Var4.l(0);
                this.b0 = 0;
            }
            int i25 = 0;
            boolean z15 = false;
            boolean z16 = false;
            while (i25 < size3) {
                lo1 lo1Var6 = (lo1) arrayList.get(i25);
                int i26 = i25;
                if (lo1Var6 instanceof tc4) {
                    tc4 tc4Var3 = (tc4) lo1Var6;
                    if (tc4Var3.y0 == 0) {
                        int i27 = tc4Var3.v0;
                        if (i27 != -1) {
                            tc4Var3.r0(i27);
                        } else if (tc4Var3.w0 != -1 && F()) {
                            tc4Var3.r0(o() - tc4Var3.w0);
                        } else if (F()) {
                            tc4Var3.r0((int) ((tc4Var3.u0 * o()) + 0.5f));
                        }
                        z15 = true;
                    }
                } else if ((lo1Var6 instanceof rc0) && ((rc0) lo1Var6).v0() == 1) {
                    z16 = true;
                }
                i25 = i26 + 1;
            }
            if (z15) {
                for (int i28 = 0; i28 < size3; i28++) {
                    lo1 lo1Var7 = (lo1) arrayList.get(i28);
                    if (lo1Var7 instanceof tc4) {
                        tc4 tc4Var4 = (tc4) lo1Var7;
                        if (tc4Var4.y0 == 0) {
                            ofa.g0(1, di0Var, tc4Var4);
                        }
                    }
                }
            }
            ofa.g0(0, di0Var, this);
            if (z16) {
                for (int i29 = 0; i29 < size3; i29++) {
                    lo1 lo1Var8 = (lo1) arrayList.get(i29);
                    if (lo1Var8 instanceof rc0) {
                        rc0 rc0Var2 = (rc0) lo1Var8;
                        if (rc0Var2.v0() == 1 && rc0Var2.u0()) {
                            ofa.g0(1, di0Var, rc0Var2);
                        }
                    }
                }
            }
            for (int i30 = 0; i30 < size3; i30++) {
                lo1 lo1Var9 = (lo1) arrayList.get(i30);
                if (lo1Var9.D() && ofa.b(lo1Var9)) {
                    D0(lo1Var9, di0Var, ofa.a);
                    if (!(lo1Var9 instanceof tc4)) {
                        ofa.x(0, di0Var, lo1Var9, z11);
                        ofa.g0(0, di0Var, lo1Var9);
                    } else if (((tc4) lo1Var9).y0 == 0) {
                        ofa.g0(0, di0Var, lo1Var9);
                    } else {
                        ofa.x(0, di0Var, lo1Var9, z11);
                    }
                }
            }
            for (int i31 = 0; i31 < size2; i31++) {
                lo1 lo1Var10 = (lo1) this.u0.get(i31);
                if (lo1Var10.D() && !(lo1Var10 instanceof tc4) && !(lo1Var10 instanceof rc0) && !(lo1Var10 instanceof bib) && !lo1Var10.G) {
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourN = lo1Var10.n(0);
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourN2 = lo1Var10.n(1);
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour14 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (constraintWidget$DimensionBehaviourN != constraintWidget$DimensionBehaviour14 || lo1Var10.r == 1 || constraintWidget$DimensionBehaviourN2 != constraintWidget$DimensionBehaviour14 || lo1Var10.s == 1) {
                        D0(lo1Var10, this.y0, new ci0());
                    }
                }
            }
        } else {
            zArr = zArr2;
        }
        et5 et5Var = this.A0;
        if (size2 <= 2 || !((constraintWidget$DimensionBehaviour11 == (constraintWidget$DimensionBehaviour7 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) || constraintWidget$DimensionBehaviour10 == constraintWidget$DimensionBehaviour7) && bxb.v(this.H0, 1024))) {
            i2 = size2;
            constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour11;
            tn1Var = tn1Var4;
            tn1Var2 = tn1Var5;
            i3 = iMax3;
            i4 = iMax4;
            constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour10;
        } else {
            di0 di0Var2 = this.y0;
            ArrayList arrayList2 = this.u0;
            int size4 = arrayList2.size();
            int i32 = 0;
            while (true) {
                if (i32 < size4) {
                    lo1 lo1Var11 = (lo1) arrayList2.get(i32);
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr3 = this.U;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour15 = constraintWidget$DimensionBehaviourArr3[0];
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour16 = constraintWidget$DimensionBehaviourArr3[1];
                    int i33 = i32;
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr4 = lo1Var11.U;
                    tn1Var2 = tn1Var5;
                    if (bxb.P(constraintWidget$DimensionBehaviour15, constraintWidget$DimensionBehaviour16, constraintWidget$DimensionBehaviourArr4[0], constraintWidget$DimensionBehaviourArr4[1]) && !(lo1Var11 instanceof hr3)) {
                        i32 = i33 + 1;
                        tn1Var5 = tn1Var2;
                    } else {
                        i13 = iMax3;
                        i2 = size2;
                        i14 = iMax4;
                        constraintWidget$DimensionBehaviour8 = constraintWidget$DimensionBehaviour11;
                        constraintWidget$DimensionBehaviour9 = constraintWidget$DimensionBehaviour10;
                        tn1Var = tn1Var4;
                    }
                } else {
                    tn1Var2 = tn1Var5;
                    i2 = size2;
                    tn1Var = tn1Var4;
                    int i34 = 0;
                    ArrayList arrayList3 = null;
                    ArrayList arrayList4 = null;
                    ArrayList arrayList5 = null;
                    ArrayList arrayList6 = null;
                    ArrayList arrayList7 = null;
                    ArrayList arrayList8 = null;
                    while (i34 < size4) {
                        int i35 = i34;
                        lo1 lo1Var12 = (lo1) arrayList2.get(i34);
                        int i36 = iMax4;
                        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr5 = this.U;
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour17 = constraintWidget$DimensionBehaviourArr5[0];
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour18 = constraintWidget$DimensionBehaviour10;
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour19 = constraintWidget$DimensionBehaviourArr5[1];
                        int i37 = iMax3;
                        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr6 = lo1Var12.U;
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour20 = constraintWidget$DimensionBehaviour11;
                        if (!bxb.P(constraintWidget$DimensionBehaviour17, constraintWidget$DimensionBehaviour19, constraintWidget$DimensionBehaviourArr6[0], constraintWidget$DimensionBehaviourArr6[1])) {
                            D0(lo1Var12, di0Var2, this.P0);
                        }
                        boolean z17 = lo1Var12 instanceof tc4;
                        if (z17) {
                            tc4 tc4Var5 = (tc4) lo1Var12;
                            if (tc4Var5.y0 == 0) {
                                if (arrayList7 == null) {
                                    arrayList7 = new ArrayList();
                                }
                                arrayList7.add(tc4Var5);
                            }
                            if (tc4Var5.y0 == 1) {
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                }
                                arrayList3.add(tc4Var5);
                            }
                        }
                        if (lo1Var12 instanceof si4) {
                            if (lo1Var12 instanceof rc0) {
                                rc0 rc0Var3 = (rc0) lo1Var12;
                                if (rc0Var3.v0() == 0) {
                                    if (arrayList6 == null) {
                                        arrayList6 = new ArrayList();
                                    }
                                    arrayList6.add(rc0Var3);
                                }
                                if (rc0Var3.v0() == 1) {
                                    if (arrayList8 == null) {
                                        arrayList8 = new ArrayList();
                                    }
                                    arrayList8.add(rc0Var3);
                                }
                            } else {
                                si4 si4Var = (si4) lo1Var12;
                                if (arrayList6 == null) {
                                    arrayList6 = new ArrayList();
                                }
                                arrayList6.add(si4Var);
                                if (arrayList8 == null) {
                                    arrayList8 = new ArrayList();
                                }
                                arrayList8.add(si4Var);
                            }
                        }
                        if (lo1Var12.J.f == null && lo1Var12.L.f == null && !z17 && !(lo1Var12 instanceof rc0)) {
                            if (arrayList5 == null) {
                                arrayList5 = new ArrayList();
                            }
                            arrayList5.add(lo1Var12);
                        }
                        if (lo1Var12.K.f == null && lo1Var12.M.f == null && lo1Var12.N.f == null && !z17 && !(lo1Var12 instanceof rc0)) {
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList();
                            }
                            arrayList4.add(lo1Var12);
                        }
                        i34 = i35 + 1;
                        iMax4 = i36;
                        iMax3 = i37;
                        constraintWidget$DimensionBehaviour10 = constraintWidget$DimensionBehaviour18;
                        constraintWidget$DimensionBehaviour11 = constraintWidget$DimensionBehaviour20;
                    }
                    i13 = iMax3;
                    i14 = iMax4;
                    constraintWidget$DimensionBehaviour8 = constraintWidget$DimensionBehaviour11;
                    constraintWidget$DimensionBehaviour9 = constraintWidget$DimensionBehaviour10;
                    ArrayList arrayList9 = new ArrayList();
                    if (arrayList3 != null) {
                        int size5 = arrayList3.size();
                        int i38 = 0;
                        while (i38 < size5) {
                            Object obj = arrayList3.get(i38);
                            i38++;
                            bxb.x((tc4) obj, 0, arrayList9, null);
                        }
                    }
                    if (arrayList6 != null) {
                        int size6 = arrayList6.size();
                        int i39 = 0;
                        while (i39 < size6) {
                            Object obj2 = arrayList6.get(i39);
                            i39++;
                            si4 si4Var2 = (si4) obj2;
                            asb asbVarX = bxb.x(si4Var2, 0, arrayList9, null);
                            si4Var2.s0(0, asbVarX, arrayList9);
                            asbVarX.a(arrayList9);
                        }
                    }
                    HashSet hashSet = k(ConstraintAnchor$Type.LEFT).a;
                    if (hashSet != null) {
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            bxb.x(((tn1) it.next()).d, 0, arrayList9, null);
                        }
                    }
                    HashSet hashSet2 = k(ConstraintAnchor$Type.RIGHT).a;
                    if (hashSet2 != null) {
                        Iterator it2 = hashSet2.iterator();
                        while (it2.hasNext()) {
                            bxb.x(((tn1) it2.next()).d, 0, arrayList9, null);
                        }
                    }
                    HashSet hashSet3 = k(ConstraintAnchor$Type.CENTER).a;
                    if (hashSet3 != null) {
                        Iterator it3 = hashSet3.iterator();
                        while (it3.hasNext()) {
                            bxb.x(((tn1) it3.next()).d, 0, arrayList9, null);
                        }
                    }
                    if (arrayList5 != null) {
                        int size7 = arrayList5.size();
                        int i40 = 0;
                        while (i40 < size7) {
                            Object obj3 = arrayList5.get(i40);
                            i40++;
                            bxb.x((lo1) obj3, 0, arrayList9, null);
                        }
                    }
                    if (arrayList7 != null) {
                        int size8 = arrayList7.size();
                        int i41 = 0;
                        while (i41 < size8) {
                            Object obj4 = arrayList7.get(i41);
                            i41++;
                            bxb.x((tc4) obj4, 1, arrayList9, null);
                        }
                    }
                    if (arrayList8 != null) {
                        int size9 = arrayList8.size();
                        int i42 = 0;
                        while (i42 < size9) {
                            Object obj5 = arrayList8.get(i42);
                            i42++;
                            si4 si4Var3 = (si4) obj5;
                            asb asbVarX2 = bxb.x(si4Var3, 1, arrayList9, null);
                            si4Var3.s0(1, asbVarX2, arrayList9);
                            asbVarX2.a(arrayList9);
                        }
                    }
                    HashSet hashSet4 = k(ConstraintAnchor$Type.TOP).a;
                    if (hashSet4 != null) {
                        Iterator it4 = hashSet4.iterator();
                        while (it4.hasNext()) {
                            bxb.x(((tn1) it4.next()).d, 1, arrayList9, null);
                        }
                    }
                    HashSet hashSet5 = k(ConstraintAnchor$Type.BASELINE).a;
                    if (hashSet5 != null) {
                        Iterator it5 = hashSet5.iterator();
                        while (it5.hasNext()) {
                            bxb.x(((tn1) it5.next()).d, 1, arrayList9, null);
                        }
                    }
                    HashSet hashSet6 = k(ConstraintAnchor$Type.BOTTOM).a;
                    if (hashSet6 != null) {
                        Iterator it6 = hashSet6.iterator();
                        while (it6.hasNext()) {
                            bxb.x(((tn1) it6.next()).d, 1, arrayList9, null);
                        }
                    }
                    HashSet hashSet7 = k(ConstraintAnchor$Type.CENTER).a;
                    if (hashSet7 != null) {
                        Iterator it7 = hashSet7.iterator();
                        while (it7.hasNext()) {
                            bxb.x(((tn1) it7.next()).d, 1, arrayList9, null);
                        }
                    }
                    if (arrayList4 != null) {
                        int size10 = arrayList4.size();
                        int i43 = 0;
                        while (i43 < size10) {
                            Object obj6 = arrayList4.get(i43);
                            i43++;
                            bxb.x((lo1) obj6, 1, arrayList9, null);
                        }
                    }
                    for (int i44 = 0; i44 < size4; i44++) {
                        lo1 lo1Var13 = (lo1) arrayList2.get(i44);
                        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr7 = lo1Var13.U;
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour21 = constraintWidget$DimensionBehaviourArr7[0];
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour22 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                        if (constraintWidget$DimensionBehaviour21 == constraintWidget$DimensionBehaviour22 && constraintWidget$DimensionBehaviourArr7[1] == constraintWidget$DimensionBehaviour22) {
                            int i45 = lo1Var13.s0;
                            int size11 = arrayList9.size();
                            int i46 = 0;
                            while (true) {
                                if (i46 >= size11) {
                                    asbVar3 = null;
                                    break;
                                }
                                asbVar3 = (asb) arrayList9.get(i46);
                                if (i45 == asbVar3.b) {
                                    break;
                                } else {
                                    i46++;
                                }
                            }
                            int i47 = lo1Var13.t0;
                            int size12 = arrayList9.size();
                            int i48 = 0;
                            while (true) {
                                if (i48 >= size12) {
                                    asbVar4 = null;
                                    break;
                                }
                                asbVar4 = (asb) arrayList9.get(i48);
                                if (i47 == asbVar4.b) {
                                    break;
                                } else {
                                    i48++;
                                }
                            }
                            if (asbVar3 != null && asbVar4 != null) {
                                asbVar3.c(0, asbVar4);
                                asbVar4.c = 2;
                                arrayList9.remove(asbVar3);
                            }
                        }
                    }
                    if (arrayList9.size() > 1) {
                        if (this.U[0] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) {
                            int size13 = arrayList9.size();
                            int i49 = 0;
                            int i50 = 0;
                            asbVar = null;
                            while (i50 < size13) {
                                Object obj7 = arrayList9.get(i50);
                                i50++;
                                asb asbVar5 = (asb) obj7;
                                if (asbVar5.c != 1 && (iB2 = asbVar5.b(et5Var, 0)) > i49) {
                                    asbVar = asbVar5;
                                    i49 = iB2;
                                }
                            }
                            if (asbVar != null) {
                                W(ConstraintWidget$DimensionBehaviour.FIXED);
                                l0(i49);
                            } else {
                                asbVar = null;
                            }
                        } else {
                            asbVar = null;
                        }
                        if (this.U[1] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) {
                            int size14 = arrayList9.size();
                            int i51 = 0;
                            int i52 = 0;
                            asbVar2 = null;
                            while (i52 < size14) {
                                Object obj8 = arrayList9.get(i52);
                                i52++;
                                asb asbVar6 = (asb) obj8;
                                if (asbVar6.c != 0 && (iB = asbVar6.b(et5Var, 1)) > i51) {
                                    asbVar2 = asbVar6;
                                    i51 = iB;
                                }
                            }
                            if (asbVar2 != null) {
                                h0(ConstraintWidget$DimensionBehaviour.FIXED);
                                T(i51);
                            } else {
                                asbVar2 = null;
                            }
                        } else {
                            asbVar2 = null;
                        }
                        if (asbVar != null || asbVar2 != null) {
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour23 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                            constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour8;
                            if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour23) {
                                i15 = i13;
                                if (i15 >= u() || i15 <= 0) {
                                    iU = u();
                                } else {
                                    l0(i15);
                                    this.I0 = true;
                                }
                                constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour9;
                                if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour23) {
                                    i16 = i14;
                                    if (i16 < o() || i16 <= 0) {
                                        iO = o();
                                    } else {
                                        T(i16);
                                        this.J0 = true;
                                    }
                                    i4 = iO;
                                    z = true;
                                } else {
                                    i16 = i14;
                                }
                                iO = i16;
                                i4 = iO;
                                z = true;
                            } else {
                                i15 = i13;
                            }
                            iU = i15;
                            constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour9;
                            if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour23) {
                                i16 = i14;
                                if (i16 < o()) {
                                }
                                iO = o();
                                i4 = iO;
                                z = true;
                            } else {
                                i16 = i14;
                            }
                            iO = i16;
                            i4 = iO;
                            z = true;
                        }
                        if (!E0(64) || E0(128)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        et5Var.getClass();
                        et5Var.g = false;
                        if (this.H0 == 0 && z2) {
                            c = 1;
                            et5Var.g = true;
                        } else {
                            c = 1;
                        }
                        ArrayList arrayList10 = this.u0;
                        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr8 = this.U;
                        constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr8[0];
                        constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                        if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour4 || constraintWidget$DimensionBehaviourArr8[c] == constraintWidget$DimensionBehaviour4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        this.D0 = 0;
                        this.E0 = 0;
                        i5 = i2;
                        for (i6 = 0; i6 < i5; i6++) {
                            lo1Var2 = (lo1) this.u0.get(i6);
                            if (lo1Var2 instanceof mo1) {
                                ((mo1) lo1Var2).B0();
                            }
                        }
                        zE0 = E0(64);
                        z4 = z;
                        i7 = 0;
                        r12 = 1;
                        while (r12 != 0) {
                            i8 = i7 + 1;
                            try {
                                et5Var.t();
                                this.D0 = 0;
                                this.E0 = 0;
                                i(et5Var);
                                for (i12 = 0; i12 < i5; i12++) {
                                    ((lo1) this.u0.get(i12)).i(et5Var);
                                }
                                t0(et5Var);
                                try {
                                    weakReference = this.K0;
                                    if (weakReference != null || weakReference.get() == null) {
                                        z6 = z4;
                                        tn1Var3 = tn1Var;
                                    } else {
                                        tn1Var3 = tn1Var;
                                        try {
                                            z6 = z4;
                                            try {
                                                et5Var.f(et5Var.k((tn1) this.K0.get()), et5Var.k(tn1Var3), 0, 5);
                                                this.K0 = null;
                                            } catch (Exception e) {
                                                e = e;
                                                r15 = 1;
                                                e.printStackTrace();
                                                PrintStream printStream = System.out;
                                                e.toString();
                                                printStream.getClass();
                                                r13 = r15;
                                                if (r13 != 0) {
                                                    zArr[2] = false;
                                                    zE1 = E0(64);
                                                    q0(et5Var, zE1);
                                                    size = this.u0.size();
                                                    i11 = 0;
                                                    z10 = false;
                                                    while (i11 < size) {
                                                        lo1Var = (lo1) this.u0.get(i11);
                                                        lo1Var.q0(et5Var, zE1);
                                                        boolean z18 = zE1;
                                                        int i53 = i11;
                                                        if (lo1Var.f3580h == -1) {
                                                            z10 = true;
                                                        } else {
                                                            z10 = true;
                                                        }
                                                        i11 = i53 + 1;
                                                        zE1 = z18;
                                                        z10 = z10;
                                                    }
                                                    z7 = z10;
                                                } else {
                                                    q0(et5Var, zE0);
                                                    for (i9 = 0; i9 < i5; i9++) {
                                                        ((lo1) this.u0.get(i9)).q0(et5Var, zE0);
                                                    }
                                                    z7 = false;
                                                }
                                                if (z3) {
                                                    z8 = zE0;
                                                } else {
                                                    z8 = zE0;
                                                }
                                                iMax = Math.max(this.d0, u());
                                                z9 = z7;
                                                if (iMax > u()) {
                                                    l0(iMax);
                                                    this.U[0] = ConstraintWidget$DimensionBehaviour.FIXED;
                                                    z9 = true;
                                                    z6 = true;
                                                }
                                                iMax2 = Math.max(this.e0, o());
                                                if (iMax2 > o()) {
                                                    T(iMax2);
                                                    r9 = 1;
                                                    this.U[1] = ConstraintWidget$DimensionBehaviour.FIXED;
                                                    r19 = 1;
                                                    z6 = true;
                                                } else {
                                                    r9 = 1;
                                                }
                                                if (z6) {
                                                    r19 = z9;
                                                    z4 = z6;
                                                    i10 = 8;
                                                    r110 = r19;
                                                } else {
                                                    r19 = z9;
                                                    constraintWidget$DimensionBehaviour5 = this.U[0];
                                                    constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                                                    if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour6) {
                                                        r19 = r19;
                                                        if (u() > iU) {
                                                            this.I0 = r9;
                                                            this.U[0] = ConstraintWidget$DimensionBehaviour.FIXED;
                                                            l0(iU);
                                                            ?? r111 = r9;
                                                            z6 = r111 == true ? 1 : 0;
                                                            r19 = r111;
                                                        }
                                                    }
                                                    r19 = r19;
                                                    r19 = r19;
                                                    if (this.U[r9] == constraintWidget$DimensionBehaviour6) {
                                                        r19 = z9;
                                                        z4 = z6;
                                                        i10 = 8;
                                                        r110 = r19;
                                                    } else {
                                                        r19 = z9;
                                                        z4 = z6;
                                                        i10 = 8;
                                                        r110 = r19;
                                                    }
                                                }
                                                if (i8 > i10) {
                                                    r14 = 0;
                                                } else {
                                                    r14 = r110;
                                                }
                                                i7 = i8;
                                                tn1Var = tn1Var3;
                                                zE0 = z8;
                                                r12 = r14;
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            z6 = z4;
                                        }
                                    }
                                    weakReference2 = this.M0;
                                    if (weakReference2 != null && weakReference2.get() != null) {
                                        et5Var.f(et5Var.k(this.M), et5Var.k((tn1) this.M0.get()), 0, 5);
                                        this.M0 = null;
                                    }
                                    weakReference3 = this.L0;
                                    if (weakReference3 != null || weakReference3.get() == null) {
                                        weakReference4 = this.N0;
                                        if (weakReference4 == null && weakReference4.get() != null) {
                                            try {
                                                et5Var.f(et5Var.k(this.L), et5Var.k((tn1) this.N0.get()), 0, 5);
                                                try {
                                                    this.N0 = null;
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    r15 = 1;
                                                    e.printStackTrace();
                                                    PrintStream printStream2 = System.out;
                                                    e.toString();
                                                    printStream2.getClass();
                                                    r13 = r15;
                                                }
                                            } catch (Exception e4) {
                                                e = e4;
                                                r15 = 1;
                                                e.printStackTrace();
                                                PrintStream printStream3 = System.out;
                                                e.toString();
                                                printStream3.getClass();
                                                r13 = r15;
                                                if (r13 != 0) {
                                                    zArr[2] = false;
                                                    zE1 = E0(64);
                                                    q0(et5Var, zE1);
                                                    size = this.u0.size();
                                                    i11 = 0;
                                                    z10 = false;
                                                    while (i11 < size) {
                                                        lo1Var = (lo1) this.u0.get(i11);
                                                        lo1Var.q0(et5Var, zE1);
                                                        boolean z19 = zE1;
                                                        int i54 = i11;
                                                        if (lo1Var.f3580h == -1) {
                                                            z10 = true;
                                                        } else {
                                                            z10 = true;
                                                        }
                                                        i11 = i54 + 1;
                                                        zE1 = z19;
                                                        z10 = z10;
                                                    }
                                                    z7 = z10;
                                                } else {
                                                    q0(et5Var, zE0);
                                                    while (i9 < i5) {
                                                        ((lo1) this.u0.get(i9)).q0(et5Var, zE0);
                                                    }
                                                    z7 = false;
                                                }
                                                if (z3) {
                                                    z8 = zE0;
                                                } else {
                                                    z8 = zE0;
                                                }
                                                iMax = Math.max(this.d0, u());
                                                z9 = z7;
                                                if (iMax > u()) {
                                                    l0(iMax);
                                                    this.U[0] = ConstraintWidget$DimensionBehaviour.FIXED;
                                                    z9 = true;
                                                    z6 = true;
                                                }
                                                iMax2 = Math.max(this.e0, o());
                                                if (iMax2 > o()) {
                                                    T(iMax2);
                                                    r9 = 1;
                                                    this.U[1] = ConstraintWidget$DimensionBehaviour.FIXED;
                                                    r19 = 1;
                                                    z6 = true;
                                                } else {
                                                    r9 = 1;
                                                }
                                                if (z6) {
                                                    r19 = z9;
                                                    constraintWidget$DimensionBehaviour5 = this.U[0];
                                                    constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                                                    if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour6) {
                                                        r19 = r19;
                                                        if (u() > iU) {
                                                            this.I0 = r9;
                                                            this.U[0] = ConstraintWidget$DimensionBehaviour.FIXED;
                                                            l0(iU);
                                                            ?? r112 = r9;
                                                            z6 = r112 == true ? 1 : 0;
                                                            r19 = r112;
                                                        }
                                                    }
                                                    r19 = r19;
                                                    r19 = r19;
                                                    if (this.U[r9] == constraintWidget$DimensionBehaviour6) {
                                                        r19 = z9;
                                                        z4 = z6;
                                                        i10 = 8;
                                                        r110 = r19;
                                                    } else {
                                                        r19 = z9;
                                                        z4 = z6;
                                                        i10 = 8;
                                                        r110 = r19;
                                                    }
                                                } else {
                                                    r19 = z9;
                                                    z4 = z6;
                                                    i10 = 8;
                                                    r110 = r19;
                                                }
                                                if (i8 > i10) {
                                                    r14 = 0;
                                                } else {
                                                    r14 = r110;
                                                }
                                                i7 = i8;
                                                tn1Var = tn1Var3;
                                                zE0 = z8;
                                                r12 = r14;
                                            }
                                        }
                                        et5Var.p();
                                        r13 = 1;
                                    } else {
                                        tn1 tn1Var6 = tn1Var2;
                                        try {
                                            tn1Var2 = tn1Var6;
                                            et5Var.f(et5Var.k((tn1) this.L0.get()), et5Var.k(tn1Var6), 0, 5);
                                            this.L0 = null;
                                            weakReference4 = this.N0;
                                            if (weakReference4 == null) {
                                            }
                                            et5Var.p();
                                            r13 = 1;
                                        } catch (Exception e5) {
                                            e = e5;
                                            tn1Var2 = tn1Var6;
                                            r15 = 1;
                                            e.printStackTrace();
                                            PrintStream printStream4 = System.out;
                                            e.toString();
                                            printStream4.getClass();
                                            r13 = r15;
                                            if (r13 != 0) {
                                                zArr[2] = false;
                                                zE1 = E0(64);
                                                q0(et5Var, zE1);
                                                size = this.u0.size();
                                                i11 = 0;
                                                z10 = false;
                                                while (i11 < size) {
                                                    lo1Var = (lo1) this.u0.get(i11);
                                                    lo1Var.q0(et5Var, zE1);
                                                    boolean z110 = zE1;
                                                    int i55 = i11;
                                                    if (lo1Var.f3580h == -1) {
                                                        z10 = true;
                                                    } else {
                                                        z10 = true;
                                                    }
                                                    i11 = i55 + 1;
                                                    zE1 = z110;
                                                    z10 = z10;
                                                }
                                                z7 = z10;
                                            } else {
                                                q0(et5Var, zE0);
                                                while (i9 < i5) {
                                                    ((lo1) this.u0.get(i9)).q0(et5Var, zE0);
                                                }
                                                z7 = false;
                                            }
                                            if (z3) {
                                                z8 = zE0;
                                            } else {
                                                z8 = zE0;
                                            }
                                            iMax = Math.max(this.d0, u());
                                            z9 = z7;
                                            if (iMax > u()) {
                                                l0(iMax);
                                                this.U[0] = ConstraintWidget$DimensionBehaviour.FIXED;
                                                z9 = true;
                                                z6 = true;
                                            }
                                            iMax2 = Math.max(this.e0, o());
                                            if (iMax2 > o()) {
                                                T(iMax2);
                                                r9 = 1;
                                                this.U[1] = ConstraintWidget$DimensionBehaviour.FIXED;
                                                r19 = 1;
                                                z6 = true;
                                            } else {
                                                r9 = 1;
                                            }
                                            if (z6) {
                                                r19 = z9;
                                                constraintWidget$DimensionBehaviour5 = this.U[0];
                                                constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                                                if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour6) {
                                                    r19 = r19;
                                                    if (u() > iU) {
                                                        this.I0 = r9;
                                                        this.U[0] = ConstraintWidget$DimensionBehaviour.FIXED;
                                                        l0(iU);
                                                        ?? r113 = r9;
                                                        z6 = r113 == true ? 1 : 0;
                                                        r19 = r113;
                                                    }
                                                }
                                                r19 = r19;
                                                r19 = r19;
                                                if (this.U[r9] == constraintWidget$DimensionBehaviour6) {
                                                    r19 = z9;
                                                    z4 = z6;
                                                    i10 = 8;
                                                    r110 = r19;
                                                } else {
                                                    r19 = z9;
                                                    z4 = z6;
                                                    i10 = 8;
                                                    r110 = r19;
                                                }
                                            } else {
                                                r19 = z9;
                                                z4 = z6;
                                                i10 = 8;
                                                r110 = r19;
                                            }
                                            if (i8 > i10) {
                                                r14 = 0;
                                            } else {
                                                r14 = r110;
                                            }
                                            i7 = i8;
                                            tn1Var = tn1Var3;
                                            zE0 = z8;
                                            r12 = r14;
                                        }
                                    }
                                } catch (Exception e6) {
                                    e = e6;
                                    z6 = z4;
                                    tn1Var3 = tn1Var;
                                }
                            } catch (Exception e7) {
                                e = e7;
                                z6 = z4;
                                tn1Var3 = tn1Var;
                                r15 = r12;
                            }
                            if (r13 != 0) {
                                zArr[2] = false;
                                zE1 = E0(64);
                                q0(et5Var, zE1);
                                size = this.u0.size();
                                i11 = 0;
                                z10 = false;
                                while (i11 < size) {
                                    lo1Var = (lo1) this.u0.get(i11);
                                    lo1Var.q0(et5Var, zE1);
                                    boolean z111 = zE1;
                                    int i56 = i11;
                                    if (lo1Var.f3580h == -1 || lo1Var.f3581i != -1) {
                                        z10 = true;
                                    }
                                    i11 = i56 + 1;
                                    zE1 = z111;
                                    z10 = z10;
                                }
                                z7 = z10;
                            } else {
                                q0(et5Var, zE0);
                                while (i9 < i5) {
                                    ((lo1) this.u0.get(i9)).q0(et5Var, zE0);
                                }
                                z7 = false;
                            }
                            if (z3 || i8 >= 8 || !zArr[2]) {
                                z8 = zE0;
                            } else {
                                int iMax5 = 0;
                                int i57 = 0;
                                int iMax6 = 0;
                                while (i57 < i5) {
                                    lo1 lo1Var14 = (lo1) this.u0.get(i57);
                                    iMax6 = Math.max(iMax6, lo1Var14.u() + lo1Var14.a0);
                                    iMax5 = Math.max(iMax5, lo1Var14.o() + lo1Var14.b0);
                                    i57++;
                                    zE0 = zE0;
                                }
                                z8 = zE0;
                                int iMax7 = Math.max(this.d0, iMax6);
                                int iMax8 = Math.max(this.e0, iMax5);
                                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour24 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                                z7 = z7;
                                if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour24 && u() < iMax7) {
                                    z7 = z7;
                                    l0(iMax7);
                                    this.U[0] = constraintWidget$DimensionBehaviour24;
                                    z7 = true;
                                    z6 = true;
                                }
                                if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour24 && o() < iMax8) {
                                    T(iMax8);
                                    this.U[1] = constraintWidget$DimensionBehaviour24;
                                    z7 = true;
                                    z6 = true;
                                }
                            }
                            iMax = Math.max(this.d0, u());
                            z9 = z7;
                            if (iMax > u()) {
                                l0(iMax);
                                this.U[0] = ConstraintWidget$DimensionBehaviour.FIXED;
                                z9 = true;
                                z6 = true;
                            }
                            iMax2 = Math.max(this.e0, o());
                            if (iMax2 > o()) {
                                T(iMax2);
                                r9 = 1;
                                this.U[1] = ConstraintWidget$DimensionBehaviour.FIXED;
                                r19 = 1;
                                z6 = true;
                            } else {
                                r9 = 1;
                            }
                            if (z6) {
                                r19 = z9;
                                constraintWidget$DimensionBehaviour5 = this.U[0];
                                constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                                if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour6 && iU > 0) {
                                    r19 = r19;
                                    if (u() > iU) {
                                        this.I0 = r9;
                                        this.U[0] = ConstraintWidget$DimensionBehaviour.FIXED;
                                        l0(iU);
                                        ?? r114 = r9;
                                        z6 = r114 == true ? 1 : 0;
                                        r19 = r114;
                                    }
                                }
                                r19 = r19;
                                r19 = r19;
                                if (this.U[r9] == constraintWidget$DimensionBehaviour6 || i4 <= 0 || o() <= i4) {
                                    r19 = z9;
                                    z4 = z6;
                                    i10 = 8;
                                    r110 = r19;
                                } else {
                                    this.J0 = r9;
                                    this.U[r9] = ConstraintWidget$DimensionBehaviour.FIXED;
                                    T(i4);
                                    i10 = 8;
                                    z4 = true;
                                    r110 = 1;
                                }
                            } else {
                                r19 = z9;
                                z4 = z6;
                                i10 = 8;
                                r110 = r19;
                            }
                            if (i8 > i10) {
                                r14 = 0;
                            } else {
                                r14 = r110;
                            }
                            i7 = i8;
                            tn1Var = tn1Var3;
                            zE0 = z8;
                            r12 = r14;
                        }
                        z5 = z4;
                        this.u0 = arrayList10;
                        if (z5) {
                            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr9 = this.U;
                            constraintWidget$DimensionBehaviourArr9[0] = constraintWidget$DimensionBehaviour;
                            constraintWidget$DimensionBehaviourArr9[1] = constraintWidget$DimensionBehaviour2;
                        }
                        J(et5Var.l);
                    }
                }
                i4 = i14;
                i3 = i13;
                constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour9;
                constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour8;
            }
        }
        iU = i3;
        z = false;
        if (E0(64)) {
            z2 = true;
        } else {
            z2 = true;
        }
        et5Var.getClass();
        et5Var.g = false;
        if (this.H0 == 0) {
            c = 1;
        } else {
            c = 1;
        }
        ArrayList arrayList11 = this.u0;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr10 = this.U;
        constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr10[0];
        constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
        if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour4) {
            z3 = true;
        } else {
            z3 = true;
        }
        this.D0 = 0;
        this.E0 = 0;
        i5 = i2;
        while (i6 < i5) {
            lo1Var2 = (lo1) this.u0.get(i6);
            if (lo1Var2 instanceof mo1) {
                ((mo1) lo1Var2).B0();
            }
        }
        zE0 = E0(64);
        z4 = z;
        i7 = 0;
        r12 = 1;
        while (r12 != 0) {
            i8 = i7 + 1;
            et5Var.t();
            this.D0 = 0;
            this.E0 = 0;
            i(et5Var);
            while (i12 < i5) {
                ((lo1) this.u0.get(i12)).i(et5Var);
            }
            t0(et5Var);
            weakReference = this.K0;
            if (weakReference != null) {
                z6 = z4;
                tn1Var3 = tn1Var;
                weakReference2 = this.M0;
                if (weakReference2 != null) {
                    et5Var.f(et5Var.k(this.M), et5Var.k((tn1) this.M0.get()), 0, 5);
                    this.M0 = null;
                }
                weakReference3 = this.L0;
                if (weakReference3 != null) {
                    weakReference4 = this.N0;
                    if (weakReference4 == null) {
                    }
                    et5Var.p();
                    r13 = 1;
                } else {
                    weakReference4 = this.N0;
                    if (weakReference4 == null) {
                    }
                    et5Var.p();
                    r13 = 1;
                }
            } else {
                z6 = z4;
                tn1Var3 = tn1Var;
                weakReference2 = this.M0;
                if (weakReference2 != null) {
                    et5Var.f(et5Var.k(this.M), et5Var.k((tn1) this.M0.get()), 0, 5);
                    this.M0 = null;
                }
                weakReference3 = this.L0;
                if (weakReference3 != null) {
                    weakReference4 = this.N0;
                    if (weakReference4 == null) {
                    }
                    et5Var.p();
                    r13 = 1;
                } else {
                    weakReference4 = this.N0;
                    if (weakReference4 == null) {
                    }
                    et5Var.p();
                    r13 = 1;
                }
            }
            if (r13 != 0) {
                zArr[2] = false;
                zE1 = E0(64);
                q0(et5Var, zE1);
                size = this.u0.size();
                i11 = 0;
                z10 = false;
                while (i11 < size) {
                    lo1Var = (lo1) this.u0.get(i11);
                    lo1Var.q0(et5Var, zE1);
                    boolean z112 = zE1;
                    int i58 = i11;
                    if (lo1Var.f3580h == -1) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    i11 = i58 + 1;
                    zE1 = z112;
                    z10 = z10;
                }
                z7 = z10;
            } else {
                q0(et5Var, zE0);
                while (i9 < i5) {
                    ((lo1) this.u0.get(i9)).q0(et5Var, zE0);
                }
                z7 = false;
            }
            if (z3) {
                z8 = zE0;
            } else {
                z8 = zE0;
            }
            iMax = Math.max(this.d0, u());
            z9 = z7;
            if (iMax > u()) {
                l0(iMax);
                this.U[0] = ConstraintWidget$DimensionBehaviour.FIXED;
                z9 = true;
                z6 = true;
            }
            iMax2 = Math.max(this.e0, o());
            if (iMax2 > o()) {
                T(iMax2);
                r9 = 1;
                this.U[1] = ConstraintWidget$DimensionBehaviour.FIXED;
                r19 = 1;
                z6 = true;
            } else {
                r9 = 1;
            }
            if (z6) {
                r19 = z9;
                constraintWidget$DimensionBehaviour5 = this.U[0];
                constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour6) {
                    r19 = r19;
                    if (u() > iU) {
                        this.I0 = r9;
                        this.U[0] = ConstraintWidget$DimensionBehaviour.FIXED;
                        l0(iU);
                        ?? r115 = r9;
                        z6 = r115 == true ? 1 : 0;
                        r19 = r115;
                    }
                }
                r19 = r19;
                r19 = r19;
                if (this.U[r9] == constraintWidget$DimensionBehaviour6) {
                    r19 = z9;
                    z4 = z6;
                    i10 = 8;
                    r110 = r19;
                } else {
                    r19 = z9;
                    z4 = z6;
                    i10 = 8;
                    r110 = r19;
                }
            } else {
                r19 = z9;
                z4 = z6;
                i10 = 8;
                r110 = r19;
            }
            if (i8 > i10) {
                r14 = 0;
            } else {
                r14 = r110;
            }
            i7 = i8;
            tn1Var = tn1Var3;
            zE0 = z8;
            r12 = r14;
        }
        z5 = z4;
        this.u0 = arrayList11;
        if (z5) {
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr11 = this.U;
            constraintWidget$DimensionBehaviourArr11[0] = constraintWidget$DimensionBehaviour;
            constraintWidget$DimensionBehaviourArr11[1] = constraintWidget$DimensionBehaviour2;
        }
        J(et5Var.l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C0(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        int i10;
        int i11;
        ArrayList arrayList;
        di0 di0Var;
        int i12;
        boolean zU0;
        int i13;
        int i14;
        ArrayList arrayList2;
        di0 di0Var2;
        boolean z;
        di0 di0Var3;
        boolean z2;
        e eVar;
        g gVar;
        boolean z3;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z4;
        this.B0 = i7;
        this.C0 = i8;
        mna mnaVar = this.v0;
        mo1 mo1Var = (mo1) mnaVar.d;
        ArrayList arrayList3 = (ArrayList) mnaVar.c;
        di0 di0Var4 = this.y0;
        int size = this.u0.size();
        int iU = u();
        int iO = o();
        boolean zV = bxb.v(i2, 128);
        int i19 = (zV || bxb.v(i2, 64)) ? 1 : 0;
        if (i19 != 0) {
            int i20 = 0;
            while (true) {
                if (i20 < size) {
                    lo1 lo1Var = (lo1) this.u0.get(i20);
                    i9 = 0;
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = lo1Var.U;
                    i10 = 1;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
                    int i21 = i19;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    boolean z5 = (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2) && (constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour2) && lo1Var.Y > 0.0f;
                    if ((lo1Var.B() && z5) || ((lo1Var.C() && z5) || (lo1Var instanceof bib) || lo1Var.B() || lo1Var.C())) {
                        i11 = 0;
                    } else {
                        i20++;
                        i19 = i21;
                    }
                } else {
                    i9 = 0;
                    i10 = 1;
                    i11 = i19;
                }
            }
        } else {
            i9 = 0;
            i10 = 1;
            i11 = i19;
        }
        int i22 = i11 & (((i3 == 1073741824 && i5 == 1073741824) || zV) ? i10 : i9);
        if (i22 != 0) {
            int iMin = Math.min(this.C[i9], i4);
            int iMin2 = Math.min(this.C[i10], i6);
            ef2 ef2Var = this.w0;
            if (i3 != 1073741824 || u() == iMin) {
                z3 = i10;
            } else {
                l0(iMin);
                boolean z6 = i10;
                ef2Var.b = z6;
                z3 = z6;
            }
            int i23 = 1073741824;
            if (i5 == 1073741824) {
                if (o() != iMin2) {
                    T(iMin2);
                    ef2Var.b = z3;
                }
                i23 = 1073741824;
            }
            if (i3 == i23 && i5 == i23) {
                ArrayList arrayList4 = (ArrayList) ef2Var.f;
                mo1 mo1Var2 = (mo1) ef2Var.d;
                if (ef2Var.b || ef2Var.c) {
                    ArrayList arrayList5 = mo1Var2.u0;
                    int size2 = arrayList5.size();
                    int i24 = i9;
                    while (i24 < size2) {
                        int i25 = size2;
                        lo1 lo1Var2 = (lo1) arrayList5.get(i24);
                        lo1Var2.j();
                        lo1Var2.a = i9;
                        lo1Var2.d.n();
                        lo1Var2.e.m();
                        size2 = i25;
                        i24++;
                        i9 = 0;
                    }
                    mo1Var2.j();
                    i17 = 0;
                    mo1Var2.a = false;
                    mo1Var2.d.n();
                    mo1Var2.e.m();
                    ef2Var.c = false;
                } else {
                    i17 = i9;
                }
                ef2Var.b((mo1) ef2Var.e);
                mo1Var2.a0 = i17;
                mo1Var2.b0 = i17;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourN = mo1Var2.n(i17);
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourN2 = mo1Var2.n(1);
                if (ef2Var.b) {
                    ef2Var.c();
                }
                int iV = mo1Var2.v();
                di0Var = di0Var4;
                int iW = mo1Var2.w();
                arrayList = arrayList3;
                mo1Var2.d.f176h.d(iV);
                mo1Var2.e.f176h.d(iW);
                ef2Var.g();
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                if (constraintWidget$DimensionBehaviourN == constraintWidget$DimensionBehaviour3 || constraintWidget$DimensionBehaviourN2 == constraintWidget$DimensionBehaviour3) {
                    if (zV) {
                        int size3 = arrayList4.size();
                        i18 = iW;
                        int i26 = 0;
                        while (i26 < size3) {
                            Object obj = arrayList4.get(i26);
                            i26++;
                            if (!((h) obj).k()) {
                                zV = false;
                                break;
                            }
                        }
                    } else {
                        i18 = iW;
                    }
                    if (zV && constraintWidget$DimensionBehaviourN == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) {
                        mo1Var2.W(ConstraintWidget$DimensionBehaviour.FIXED);
                        mo1Var2.l0(ef2Var.d(mo1Var2, 0));
                        mo1Var2.d.e.d(mo1Var2.u());
                    }
                    if (zV && constraintWidget$DimensionBehaviourN2 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) {
                        mo1Var2.h0(ConstraintWidget$DimensionBehaviour.FIXED);
                        mo1Var2.T(ef2Var.d(mo1Var2, 1));
                        mo1Var2.e.e.d(mo1Var2.o());
                    }
                } else {
                    i18 = iW;
                }
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = mo1Var2.U[0];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.FIXED;
                if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5 || constraintWidget$DimensionBehaviour4 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT) {
                    int iU2 = mo1Var2.u() + iV;
                    mo1Var2.d.f177i.d(iU2);
                    mo1Var2.d.e.d(iU2 - iV);
                    ef2Var.g();
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = mo1Var2.U[1];
                    if (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour5 || constraintWidget$DimensionBehaviour6 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT) {
                        int iO2 = mo1Var2.o() + i18;
                        mo1Var2.e.f177i.d(iO2);
                        mo1Var2.e.e.d(iO2 - i18);
                    }
                    ef2Var.g();
                    z4 = true;
                } else {
                    z4 = false;
                }
                int size4 = arrayList4.size();
                int i27 = 0;
                while (i27 < size4) {
                    Object obj2 = arrayList4.get(i27);
                    i27++;
                    h hVar = (h) obj2;
                    if (hVar.b != mo1Var2 || hVar.g) {
                        hVar.e();
                    }
                }
                int size5 = arrayList4.size();
                int i28 = 0;
                while (true) {
                    if (i28 >= size5) {
                        zU0 = true;
                        break;
                    }
                    Object obj3 = arrayList4.get(i28);
                    i28++;
                    h hVar2 = (h) obj3;
                    if (z4 || hVar2.b != mo1Var2) {
                        if (!hVar2.f176h.j || ((!hVar2.f177i.j && !(hVar2 instanceof uc4)) || (!hVar2.e.j && !(hVar2 instanceof p31) && !(hVar2 instanceof uc4)))) {
                            zU0 = false;
                            break;
                        }
                    }
                }
                mo1Var2.W(constraintWidget$DimensionBehaviourN);
                mo1Var2.h0(constraintWidget$DimensionBehaviourN2);
                i12 = 2;
                i16 = 1073741824;
            } else {
                i22 = i22;
                arrayList = arrayList3;
                di0Var = di0Var4;
                size = size;
                mo1 mo1Var3 = (mo1) ef2Var.d;
                if (ef2Var.b) {
                    ArrayList arrayList6 = mo1Var3.u0;
                    int size6 = arrayList6.size();
                    int i29 = 0;
                    while (i29 < size6) {
                        Object obj4 = arrayList6.get(i29);
                        i29++;
                        lo1 lo1Var3 = (lo1) obj4;
                        lo1Var3.j();
                        lo1Var3.a = false;
                        e eVar2 = lo1Var3.d;
                        ArrayList arrayList7 = arrayList6;
                        eVar2.e.j = false;
                        eVar2.g = false;
                        eVar2.n();
                        g gVar2 = lo1Var3.e;
                        gVar2.e.j = false;
                        gVar2.g = false;
                        gVar2.m();
                        arrayList6 = arrayList7;
                    }
                    i15 = 0;
                    mo1Var3.j();
                    mo1Var3.a = false;
                    e eVar3 = mo1Var3.d;
                    eVar3.e.j = false;
                    eVar3.g = false;
                    eVar3.n();
                    g gVar3 = mo1Var3.e;
                    gVar3.e.j = false;
                    gVar3.g = false;
                    gVar3.m();
                    ef2Var.c();
                } else {
                    i15 = 0;
                }
                ef2Var.b((mo1) ef2Var.e);
                mo1Var3.a0 = i15;
                mo1Var3.b0 = i15;
                mo1Var3.d.f176h.d(i15);
                mo1Var3.e.f176h.d(i15);
                i16 = 1073741824;
                if (i3 == 1073741824) {
                    zU0 = u0(i15, zV);
                    i12 = 1;
                } else {
                    i12 = 0;
                    zU0 = true;
                }
                if (i5 == 1073741824) {
                    zU0 &= u0(1, zV);
                    i12++;
                }
            }
            if (zU0) {
                p0(i3 == i16, i5 == i16);
            }
        } else {
            i22 = i22;
            arrayList = arrayList3;
            di0Var = di0Var4;
            size = size;
            i12 = 0;
            zU0 = false;
        }
        if (zU0 && i12 == 2) {
            return;
        }
        int i30 = this.H0;
        if (size > 0) {
            int size7 = this.u0.size();
            boolean zE0 = E0(64);
            di0 di0Var5 = this.y0;
            for (int i31 = 0; i31 < size7; i31++) {
                lo1 lo1Var4 = (lo1) this.u0.get(i31);
                if (!(lo1Var4 instanceof tc4) && !(lo1Var4 instanceof rc0) && !lo1Var4.G && (!zE0 || (eVar = lo1Var4.d) == null || (gVar = lo1Var4.e) == null || !eVar.e.j || !gVar.e.j)) {
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourN3 = lo1Var4.n(0);
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourN4 = lo1Var4.n(1);
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    boolean z7 = constraintWidget$DimensionBehaviourN3 == constraintWidget$DimensionBehaviour7 && lo1Var4.r != 1 && constraintWidget$DimensionBehaviourN4 == constraintWidget$DimensionBehaviour7 && lo1Var4.s != 1;
                    if (!z7 && E0(1) && !(lo1Var4 instanceof bib)) {
                        if (constraintWidget$DimensionBehaviourN3 == constraintWidget$DimensionBehaviour7 && lo1Var4.r == 0 && constraintWidget$DimensionBehaviourN4 != constraintWidget$DimensionBehaviour7 && !lo1Var4.B()) {
                            z7 = true;
                        }
                        if (constraintWidget$DimensionBehaviourN4 == constraintWidget$DimensionBehaviour7 && lo1Var4.s == 0 && constraintWidget$DimensionBehaviourN3 != constraintWidget$DimensionBehaviour7 && !lo1Var4.B()) {
                            z7 = true;
                        }
                        if ((constraintWidget$DimensionBehaviourN3 == constraintWidget$DimensionBehaviour7 || constraintWidget$DimensionBehaviourN4 == constraintWidget$DimensionBehaviour7) && lo1Var4.Y > 0.0f) {
                            z7 = true;
                        }
                    }
                    if (!z7) {
                        mnaVar.B(0, di0Var5, lo1Var4);
                    }
                }
            }
            ConstraintLayout constraintLayout = ((b) di0Var5).a;
            int childCount = constraintLayout.getChildCount();
            ArrayList arrayList8 = constraintLayout.b;
            for (int i32 = 0; i32 < childCount; i32++) {
                View childAt = constraintLayout.getChildAt(i32);
                if (childAt instanceof Placeholder) {
                    Placeholder placeholder = (Placeholder) childAt;
                    if (placeholder.b != null) {
                        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) placeholder.getLayoutParams();
                        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) placeholder.b.getLayoutParams();
                        lo1 lo1Var5 = layoutParams2.q0;
                        lo1Var5.i0 = 0;
                        lo1 lo1Var6 = layoutParams.q0;
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour8 = lo1Var6.U[0];
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour9 = ConstraintWidget$DimensionBehaviour.FIXED;
                        if (constraintWidget$DimensionBehaviour8 != constraintWidget$DimensionBehaviour9) {
                            lo1Var6.l0(lo1Var5.u());
                        }
                        lo1 lo1Var7 = layoutParams.q0;
                        if (lo1Var7.U[1] != constraintWidget$DimensionBehaviour9) {
                            lo1Var7.T(layoutParams2.q0.o());
                        }
                        layoutParams2.q0.i0 = 8;
                    }
                }
            }
            int size8 = arrayList8.size();
            if (size8 > 0) {
                for (int i33 = 0; i33 < size8; i33++) {
                    ((ConstraintHelper) arrayList8.get(i33)).getClass();
                }
            }
        }
        mnaVar.T(this);
        int size9 = arrayList.size();
        if (size > 0) {
            mnaVar.P(this, 0, iU, iO);
        }
        if (size9 > 0) {
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = this.U;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour10 = constraintWidget$DimensionBehaviourArr2[0];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour11 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            boolean z8 = constraintWidget$DimensionBehaviour10 == constraintWidget$DimensionBehaviour11;
            boolean z9 = constraintWidget$DimensionBehaviourArr2[1] == constraintWidget$DimensionBehaviour11;
            int iMax = Math.max(u(), mo1Var.d0);
            int iMax2 = Math.max(o(), mo1Var.e0);
            boolean z10 = false;
            int i34 = 0;
            while (i34 < size9) {
                ArrayList arrayList9 = arrayList;
                lo1 lo1Var8 = (lo1) arrayList9.get(i34);
                if (lo1Var8 instanceof bib) {
                    int iU3 = lo1Var8.u();
                    int iO3 = lo1Var8.o();
                    z = z9;
                    di0Var3 = di0Var;
                    boolean zB = z10 | mnaVar.B(1, di0Var3, lo1Var8);
                    int iU4 = lo1Var8.u();
                    int iO4 = lo1Var8.o();
                    if (iU4 != iU3) {
                        lo1Var8.l0(iU4);
                        if (z8 && lo1Var8.v() + lo1Var8.W > iMax) {
                            iMax = Math.max(iMax, lo1Var8.k(ConstraintAnchor$Type.RIGHT).e() + lo1Var8.v() + lo1Var8.W);
                        }
                        z2 = true;
                    }
                    if (iO4 != iO3) {
                        z2 = zB;
                        lo1Var8.T(iO4);
                        if (z && lo1Var8.w() + lo1Var8.X > iMax2) {
                            iMax2 = Math.max(iMax2, lo1Var8.k(ConstraintAnchor$Type.BOTTOM).e() + lo1Var8.w() + lo1Var8.X);
                        }
                        z2 = true;
                    }
                    z2 = zB;
                    z10 = z2 | ((bib) lo1Var8).C0;
                } else {
                    z = z9;
                    di0Var3 = di0Var;
                }
                i34++;
                di0Var = di0Var3;
                arrayList = arrayList9;
                z9 = z;
            }
            boolean z11 = z9;
            int i35 = 0;
            while (true) {
                di0 di0Var6 = di0Var;
                ArrayList arrayList10 = arrayList;
                if (i35 >= 2) {
                    break;
                }
                boolean z12 = z10;
                int i36 = 0;
                while (i36 < size9) {
                    lo1 lo1Var9 = (lo1) arrayList10.get(i36);
                    if ((!(lo1Var9 instanceof si4) || (lo1Var9 instanceof bib)) && !(lo1Var9 instanceof tc4)) {
                        i13 = size9;
                        if (lo1Var9.i0 != 8 && ((i22 == 0 || !lo1Var9.d.e.j || !lo1Var9.e.e.j) && !(lo1Var9 instanceof bib))) {
                            int iU5 = lo1Var9.u();
                            int iO5 = lo1Var9.o();
                            i14 = i36;
                            int i37 = lo1Var9.c0;
                            arrayList2 = arrayList10;
                            boolean zB2 = mnaVar.B(i35 == 1 ? 2 : 1, di0Var6, lo1Var9) | z12;
                            int iU6 = lo1Var9.u();
                            di0Var2 = di0Var6;
                            int iO6 = lo1Var9.o();
                            if (iU6 != iU5) {
                                lo1Var9.l0(iU6);
                                if (z8 && lo1Var9.v() + lo1Var9.W > iMax) {
                                    iMax = Math.max(iMax, lo1Var9.k(ConstraintAnchor$Type.RIGHT).e() + lo1Var9.v() + lo1Var9.W);
                                }
                                zB2 = true;
                            }
                            if (iO6 != iO5) {
                                lo1Var9.T(iO6);
                                if (z11 && lo1Var9.w() + lo1Var9.X > iMax2) {
                                    iMax2 = Math.max(iMax2, lo1Var9.k(ConstraintAnchor$Type.BOTTOM).e() + lo1Var9.w() + lo1Var9.X);
                                }
                                zB2 = true;
                            }
                            z12 = (!lo1Var9.E || i37 == lo1Var9.c0) ? zB2 : true;
                        }
                        i36 = i14 + 1;
                        size9 = i13;
                        di0Var6 = di0Var2;
                        arrayList10 = arrayList2;
                    } else {
                        i13 = size9;
                    }
                    di0Var2 = di0Var6;
                    i14 = i36;
                    arrayList2 = arrayList10;
                    i36 = i14 + 1;
                    size9 = i13;
                    di0Var6 = di0Var2;
                    arrayList10 = arrayList2;
                }
                int i38 = size9;
                di0Var = di0Var6;
                arrayList = arrayList10;
                if (!z12) {
                    break;
                }
                i35++;
                mnaVar.P(this, i35, iU, iO);
                size9 = i38;
                z10 = false;
            }
        }
        I0(i30);
    }

    public final boolean E0(int i2) {
        return (this.H0 & i2) == i2;
    }

    public final void F0(lo1 lo1Var) {
        this.u0.remove(lo1Var);
        lo1Var.G();
    }

    @Override // defpackage.lo1
    public final void G() {
        this.A0.t();
        this.B0 = 0;
        this.C0 = 0;
        this.u0.clear();
        super.G();
    }

    public final void G0() {
        this.u0.clear();
    }

    public final void H0(di0 di0Var) {
        this.y0 = di0Var;
        this.w0.f2677h = di0Var;
    }

    public final void I0(int i2) {
        this.H0 = i2;
        et5.p = E0(512);
    }

    @Override // defpackage.lo1
    public final void J(mna mnaVar) {
        super.J(mnaVar);
        int size = this.u0.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((lo1) this.u0.get(i2)).J(mnaVar);
        }
    }

    public final void J0(boolean z) {
        this.z0 = z;
    }

    public final void K0() {
        this.v0.T(this);
    }

    @Override // defpackage.lo1
    public final void p0(boolean z, boolean z2) {
        super.p0(z, z2);
        int size = this.u0.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((lo1) this.u0.get(i2)).p0(z, z2);
        }
    }

    @Override // defpackage.lo1
    public final void r(StringBuilder sb) {
        sb.append(this.j + ":{\n");
        StringBuilder sb2 = new StringBuilder("  actualWidth:");
        sb2.append(this.W);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("  actualHeight:" + this.X);
        sb.append("\n");
        ArrayList arrayList = this.u0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((lo1) obj).r(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }

    public final void r0(lo1 lo1Var) {
        this.u0.add(lo1Var);
        lo1 lo1Var2 = lo1Var.V;
        if (lo1Var2 != null) {
            ((mo1) lo1Var2).F0(lo1Var);
        }
        lo1Var.V = this;
    }

    public final void s0(lo1 lo1Var, int i2) {
        if (i2 == 0) {
            int i3 = this.D0 + 1;
            o31[] o31VarArr = this.G0;
            if (i3 >= o31VarArr.length) {
                this.G0 = (o31[]) Arrays.copyOf(o31VarArr, o31VarArr.length * 2);
            }
            o31[] o31VarArr2 = this.G0;
            int i4 = this.D0;
            o31VarArr2[i4] = new o31(lo1Var, 0, this.z0);
            this.D0 = i4 + 1;
            return;
        }
        if (i2 == 1) {
            int i5 = this.E0 + 1;
            o31[] o31VarArr3 = this.F0;
            if (i5 >= o31VarArr3.length) {
                this.F0 = (o31[]) Arrays.copyOf(o31VarArr3, o31VarArr3.length * 2);
            }
            o31[] o31VarArr4 = this.F0;
            int i6 = this.E0;
            o31VarArr4[i6] = new o31(lo1Var, 1, this.z0);
            this.E0 = i6 + 1;
        }
    }

    public final void t0(et5 et5Var) {
        mo1 mo1Var;
        et5 et5Var2;
        boolean zE0 = E0(64);
        b(et5Var, zE0);
        int size = this.u0.size();
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            lo1 lo1Var = (lo1) this.u0.get(i2);
            boolean[] zArr = lo1Var.T;
            zArr[0] = false;
            zArr[1] = false;
            if (lo1Var instanceof rc0) {
                z = true;
            }
        }
        if (z) {
            for (int i3 = 0; i3 < size; i3++) {
                lo1 lo1Var2 = (lo1) this.u0.get(i3);
                if (lo1Var2 instanceof rc0) {
                    rc0 rc0Var = (rc0) lo1Var2;
                    for (int i4 = 0; i4 < rc0Var.v0; i4++) {
                        lo1 lo1Var3 = rc0Var.u0[i4];
                        if (rc0Var.x0 || lo1Var3.c()) {
                            int i5 = rc0Var.w0;
                            if (i5 == 0 || i5 == 1) {
                                lo1Var3.T[0] = true;
                            } else if (i5 == 2 || i5 == 3) {
                                lo1Var3.T[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.O0;
        hashSet.clear();
        for (int i6 = 0; i6 < size; i6++) {
            lo1 lo1Var4 = (lo1) this.u0.get(i6);
            lo1Var4.getClass();
            boolean z2 = lo1Var4 instanceof bib;
            if (z2 || (lo1Var4 instanceof tc4)) {
                if (z2) {
                    hashSet.add(lo1Var4);
                } else {
                    lo1Var4.b(et5Var, zE0);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                bib bibVar = (bib) ((lo1) it.next());
                for (int i7 = 0; i7 < bibVar.v0; i7++) {
                    if (hashSet.contains(bibVar.u0[i7])) {
                        bibVar.b(et5Var, zE0);
                        hashSet.remove(bibVar);
                        break;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((lo1) it2.next()).b(et5Var, zE0);
                }
                hashSet.clear();
            }
        }
        if (et5.p) {
            HashSet<lo1> hashSet2 = new HashSet();
            for (int i8 = 0; i8 < size; i8++) {
                lo1 lo1Var5 = (lo1) this.u0.get(i8);
                lo1Var5.getClass();
                if (!(lo1Var5 instanceof bib) && !(lo1Var5 instanceof tc4)) {
                    hashSet2.add(lo1Var5);
                }
            }
            mo1Var = this;
            et5Var2 = et5Var;
            mo1Var.a(this, et5Var2, hashSet2, this.U[0] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT ? 0 : 1, false);
            for (lo1 lo1Var6 : hashSet2) {
                bxb.j(mo1Var, et5Var2, lo1Var6);
                lo1Var6.b(et5Var2, zE0);
            }
        } else {
            mo1Var = this;
            et5Var2 = et5Var;
            for (int i9 = 0; i9 < size; i9++) {
                lo1 lo1Var7 = (lo1) mo1Var.u0.get(i9);
                if (lo1Var7 instanceof mo1) {
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = lo1Var7.U;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[1];
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour3) {
                        lo1Var7.W(ConstraintWidget$DimensionBehaviour.FIXED);
                    }
                    if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3) {
                        lo1Var7.h0(ConstraintWidget$DimensionBehaviour.FIXED);
                    }
                    lo1Var7.b(et5Var2, zE0);
                    if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour3) {
                        lo1Var7.W(constraintWidget$DimensionBehaviour);
                    }
                    if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3) {
                        lo1Var7.h0(constraintWidget$DimensionBehaviour2);
                    }
                } else {
                    bxb.j(mo1Var, et5Var2, lo1Var7);
                    if (!(lo1Var7 instanceof bib) && !(lo1Var7 instanceof tc4)) {
                        lo1Var7.b(et5Var2, zE0);
                    }
                }
            }
        }
        if (mo1Var.D0 > 0) {
            f94.e(mo1Var, et5Var2, null, 0);
        }
        if (mo1Var.E0 > 0) {
            f94.e(mo1Var, et5Var2, null, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00aa  */
    public final boolean u0(int i2, boolean z) {
        boolean z2;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        ef2 ef2Var = this.w0;
        ArrayList arrayList = (ArrayList) ef2Var.f;
        mo1 mo1Var = (mo1) ef2Var.d;
        boolean z3 = false;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourN = mo1Var.n(0);
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourN2 = mo1Var.n(1);
        int iV = mo1Var.v();
        int iW = mo1Var.w();
        if (z && (constraintWidget$DimensionBehaviourN == (constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) || constraintWidget$DimensionBehaviourN2 == constraintWidget$DimensionBehaviour)) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                h hVar = (h) obj;
                if (hVar.f == i2 && !hVar.k()) {
                    z = false;
                    break;
                }
            }
            if (i2 == 0) {
                if (z && constraintWidget$DimensionBehaviourN == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) {
                    mo1Var.W(ConstraintWidget$DimensionBehaviour.FIXED);
                    mo1Var.l0(ef2Var.d(mo1Var, 0));
                    mo1Var.d.e.d(mo1Var.u());
                }
            } else if (z && constraintWidget$DimensionBehaviourN2 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) {
                mo1Var.h0(ConstraintWidget$DimensionBehaviour.FIXED);
                mo1Var.T(ef2Var.d(mo1Var, 1));
                mo1Var.e.e.d(mo1Var.o());
            }
        }
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = mo1Var.U;
        if (i2 == 0) {
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[0];
            if (constraintWidget$DimensionBehaviour2 == ConstraintWidget$DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour2 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT) {
                int iU = mo1Var.u() + iV;
                mo1Var.d.f177i.d(iU);
                mo1Var.d.e.d(iU - iV);
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr[1];
            if (constraintWidget$DimensionBehaviour3 == ConstraintWidget$DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour3 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT) {
                int iO = mo1Var.o() + iW;
                mo1Var.e.f177i.d(iO);
                mo1Var.e.e.d(iO - iW);
                z2 = true;
            } else {
                z2 = false;
            }
        }
        ef2Var.g();
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            h hVar2 = (h) obj2;
            if (hVar2.f == i2 && (hVar2.b != mo1Var || hVar2.g)) {
                hVar2.e();
            }
        }
        int size3 = arrayList.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList.get(i5);
            i5++;
            h hVar3 = (h) obj3;
            if (hVar3.f == i2 && (z2 || hVar3.b != mo1Var)) {
                if (!hVar3.f176h.j || !hVar3.f177i.j || (!(hVar3 instanceof p31) && !hVar3.e.j)) {
                    mo1Var.W(constraintWidget$DimensionBehaviourN);
                    mo1Var.h0(constraintWidget$DimensionBehaviourN2);
                    return z3;
                }
            }
        }
        z3 = true;
        mo1Var.W(constraintWidget$DimensionBehaviourN);
        mo1Var.h0(constraintWidget$DimensionBehaviourN2);
        return z3;
    }

    public final ArrayList v0() {
        return this.u0;
    }

    public final int w0() {
        return this.H0;
    }

    public final void x0() {
        this.w0.c = true;
    }

    public final boolean y0() {
        return this.J0;
    }

    public final boolean z0() {
        return this.z0;
    }
}
