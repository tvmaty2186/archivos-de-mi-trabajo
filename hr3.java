package defpackage;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.widget.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class hr3 extends bib {
    public lo1[] e1;
    public int H0 = -1;
    public int I0 = -1;
    public int J0 = -1;
    public int K0 = -1;
    public int L0 = -1;
    public int M0 = -1;
    public float N0 = 0.5f;
    public float O0 = 0.5f;
    public float P0 = 0.5f;
    public float Q0 = 0.5f;
    public float R0 = 0.5f;
    public float S0 = 0.5f;
    public int T0 = 0;
    public int U0 = 0;
    public int V0 = 2;
    public int W0 = 2;
    public int X0 = 0;
    public int Y0 = -1;
    public int Z0 = 0;
    public final ArrayList a1 = new ArrayList();
    public lo1[] b1 = null;
    public lo1[] c1 = null;
    public int[] d1 = null;
    public int f1 = 0;

    @Override // defpackage.lo1
    public final void b(et5 et5Var, boolean z) {
        lo1 lo1Var;
        float f;
        int i2;
        super.b(et5Var, z);
        lo1 lo1Var2 = this.V;
        boolean z2 = lo1Var2 != null && ((mo1) lo1Var2).z0;
        int i3 = this.X0;
        ArrayList arrayList = this.a1;
        if (i3 != 0) {
            if (i3 == 1) {
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    ((fr3) arrayList.get(i4)).b(i4, z2, i4 == size + (-1));
                    i4++;
                }
            } else if (i3 != 2) {
                if (i3 == 3) {
                    int size2 = arrayList.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        ((fr3) arrayList.get(i5)).b(i5, z2, i5 == size2 + (-1));
                        i5++;
                    }
                }
            } else if (this.d1 != null && this.c1 != null && this.b1 != null) {
                for (int i6 = 0; i6 < this.f1; i6++) {
                    this.e1[i6].H();
                }
                int[] iArr = this.d1;
                int i7 = iArr[0];
                int i8 = iArr[1];
                float f2 = this.N0;
                lo1 lo1Var3 = null;
                int i9 = 0;
                while (i9 < i7) {
                    if (z2) {
                        i2 = (i7 - i9) - 1;
                        f = 1.0f - this.N0;
                    } else {
                        f = f2;
                        i2 = i9;
                    }
                    lo1 lo1Var4 = this.c1[i2];
                    if (lo1Var4 != null) {
                        tn1 tn1Var = lo1Var4.J;
                        if (lo1Var4.i0 != 8) {
                            if (i9 == 0) {
                                lo1Var4.e(tn1Var, this.J, this.A0);
                                lo1Var4.l0 = this.H0;
                                lo1Var4.f0 = f;
                            }
                            if (i9 == i7 - 1) {
                                lo1Var4.e(lo1Var4.L, this.L, this.B0);
                            }
                            if (i9 > 0 && lo1Var3 != null) {
                                tn1 tn1Var2 = lo1Var3.L;
                                lo1Var4.e(tn1Var, tn1Var2, this.T0);
                                lo1Var3.e(tn1Var2, tn1Var, 0);
                            }
                            lo1Var3 = lo1Var4;
                        }
                    }
                    i9++;
                    f2 = f;
                }
                for (int i10 = 0; i10 < i8; i10++) {
                    lo1 lo1Var5 = this.b1[i10];
                    if (lo1Var5 != null) {
                        tn1 tn1Var3 = lo1Var5.K;
                        if (lo1Var5.i0 != 8) {
                            if (i10 == 0) {
                                lo1Var5.e(tn1Var3, this.K, this.w0);
                                lo1Var5.m0 = this.I0;
                                lo1Var5.g0 = this.O0;
                            }
                            if (i10 == i8 - 1) {
                                lo1Var5.e(lo1Var5.M, this.M, this.x0);
                            }
                            if (i10 > 0 && lo1Var3 != null) {
                                tn1 tn1Var4 = lo1Var3.M;
                                lo1Var5.e(tn1Var3, tn1Var4, this.U0);
                                lo1Var3.e(tn1Var4, tn1Var3, 0);
                            }
                            lo1Var3 = lo1Var5;
                        }
                    }
                }
                for (int i11 = 0; i11 < i7; i11++) {
                    for (int i12 = 0; i12 < i8; i12++) {
                        int i13 = (i12 * i7) + i11;
                        if (this.Z0 == 1) {
                            i13 = (i11 * i8) + i12;
                        }
                        lo1[] lo1VarArr = this.e1;
                        if (i13 < lo1VarArr.length && (lo1Var = lo1VarArr[i13]) != null && lo1Var.i0 != 8) {
                            lo1 lo1Var6 = this.c1[i11];
                            lo1 lo1Var7 = this.b1[i12];
                            if (lo1Var != lo1Var6) {
                                lo1Var.e(lo1Var.J, lo1Var6.J, 0);
                                lo1Var.e(lo1Var.L, lo1Var6.L, 0);
                            }
                            if (lo1Var != lo1Var7) {
                                lo1Var.e(lo1Var.K, lo1Var7.K, 0);
                                lo1Var.e(lo1Var.M, lo1Var7.M, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((fr3) arrayList.get(0)).b(0, z2, true);
        }
        this.C0 = false;
    }

    @Override // defpackage.si4, defpackage.lo1
    public final void h(lo1 lo1Var, HashMap map) {
        super.h(lo1Var, map);
        hr3 hr3Var = (hr3) lo1Var;
        this.H0 = hr3Var.H0;
        this.I0 = hr3Var.I0;
        this.J0 = hr3Var.J0;
        this.K0 = hr3Var.K0;
        this.L0 = hr3Var.L0;
        this.M0 = hr3Var.M0;
        this.N0 = hr3Var.N0;
        this.O0 = hr3Var.O0;
        this.P0 = hr3Var.P0;
        this.Q0 = hr3Var.Q0;
        this.R0 = hr3Var.R0;
        this.S0 = hr3Var.S0;
        this.T0 = hr3Var.T0;
        this.U0 = hr3Var.U0;
        this.V0 = hr3Var.V0;
        this.W0 = hr3Var.W0;
        this.X0 = hr3Var.X0;
        this.Y0 = hr3Var.Y0;
        this.Z0 = hr3Var.Z0;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0105  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bib
    public final void u0(int i2, int i3, int i4, int i5) {
        int i6;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int i10;
        fr3 fr3Var;
        char c;
        int i11;
        int i12;
        int i13;
        int iCeil;
        Object obj;
        lo1 lo1Var;
        int i14;
        int i15;
        int i16;
        int i17;
        if (this.v0 > 0) {
            lo1 lo1Var2 = this.V;
            di0 di0Var = lo1Var2 != null ? ((mo1) lo1Var2).y0 : null;
            if (di0Var == null) {
                this.D0 = 0;
                this.E0 = 0;
                this.C0 = false;
                return;
            }
            for (int i18 = 0; i18 < this.v0; i18++) {
                lo1 lo1Var3 = this.u0[i18];
                if (lo1Var3 != null && !(lo1Var3 instanceof tc4)) {
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourN = lo1Var3.n(0);
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourN2 = lo1Var3.n(1);
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (constraintWidget$DimensionBehaviourN != constraintWidget$DimensionBehaviour || lo1Var3.r == 1 || constraintWidget$DimensionBehaviourN2 != constraintWidget$DimensionBehaviour || lo1Var3.s == 1) {
                        if (constraintWidget$DimensionBehaviourN == constraintWidget$DimensionBehaviour) {
                            constraintWidget$DimensionBehaviourN = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                        }
                        if (constraintWidget$DimensionBehaviourN2 == constraintWidget$DimensionBehaviour) {
                            constraintWidget$DimensionBehaviourN2 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                        }
                        ci0 ci0Var = this.F0;
                        ci0Var.a = constraintWidget$DimensionBehaviourN;
                        ci0Var.b = constraintWidget$DimensionBehaviourN2;
                        ci0Var.c = lo1Var3.u();
                        ci0Var.d = lo1Var3.o();
                        ((b) di0Var).c(lo1Var3, ci0Var);
                        lo1Var3.l0(ci0Var.e);
                        lo1Var3.T(ci0Var.f);
                        lo1Var3.M(ci0Var.g);
                    }
                }
            }
        }
        int i19 = this.A0;
        int i20 = this.B0;
        int i21 = this.w0;
        int i22 = this.x0;
        int[] iArr2 = new int[2];
        int i23 = (i3 - i19) - i20;
        int i24 = this.Z0;
        if (i24 == 1) {
            i23 = (i5 - i21) - i22;
        }
        int i25 = i23;
        int i26 = this.H0;
        if (i24 == 0) {
            if (i26 == -1) {
                this.H0 = 0;
            }
            if (this.I0 == -1) {
                this.I0 = 0;
            }
        } else {
            if (i26 == -1) {
                this.H0 = 0;
            }
            if (this.I0 == -1) {
                this.I0 = 0;
            }
        }
        lo1[] lo1VarArr = this.u0;
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        while (true) {
            i6 = this.v0;
            if (i27 >= i6) {
                break;
            }
            if (this.u0[i27].i0 == 8) {
                i28++;
            }
            i27++;
        }
        if (i28 > 0) {
            lo1VarArr = new lo1[i6 - i28];
            int i30 = 0;
            for (int i31 = 0; i31 < this.v0; i31++) {
                lo1 lo1Var4 = this.u0[i31];
                if (lo1Var4.i0 != 8) {
                    lo1VarArr[i30] = lo1Var4;
                    i30++;
                }
            }
            i6 = i30;
        }
        lo1[] lo1VarArr2 = lo1VarArr;
        this.e1 = lo1VarArr2;
        this.f1 = i6;
        int i32 = this.X0;
        ArrayList arrayList = this.a1;
        if (i32 != 0) {
            tn1 tn1Var = this.K;
            tn1 tn1Var2 = this.J;
            i9 = i19;
            tn1 tn1Var3 = this.L;
            tn1 tn1Var4 = this.M;
            if (i32 == 1) {
                i8 = i22;
                iArr = iArr2;
                i10 = i20;
                i7 = i21;
                int i33 = this.Z0;
                if (i6 != 0) {
                    arrayList.clear();
                    fr3 fr3Var2 = new fr3(this, i33, this.J, this.K, this.L, this.M, i25);
                    arrayList.add(fr3Var2);
                    if (i33 == 0) {
                        i11 = 0;
                        int i34 = 0;
                        int i35 = 0;
                        while (i35 < i6) {
                            lo1 lo1Var5 = lo1VarArr2[i35];
                            int iX0 = x0(lo1Var5, i25);
                            if (lo1Var5.U[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                                i11++;
                            }
                            int i36 = i11;
                            boolean z = (i34 == i25 || (this.T0 + i34) + iX0 > i25) && fr3Var2.b != null;
                            if (!z && i35 > 0 && (i13 = this.Y0) > 0 && i35 % i13 == 0) {
                                z = true;
                            }
                            if (z) {
                                fr3Var2 = new fr3(this, i33, this.J, this.K, this.L, this.M, i25);
                                fr3Var2.n = i35;
                                arrayList.add(fr3Var2);
                            } else {
                                if (i35 > 0) {
                                    i34 = this.T0 + iX0 + i34;
                                }
                                fr3Var2.a(lo1Var5);
                                i35++;
                                i11 = i36;
                            }
                            i34 = iX0;
                            fr3Var2.a(lo1Var5);
                            i35++;
                            i11 = i36;
                        }
                    } else {
                        i11 = 0;
                        int i37 = 0;
                        int i38 = 0;
                        while (i38 < i6) {
                            lo1 lo1Var6 = lo1VarArr2[i38];
                            int iW0 = w0(lo1Var6, i25);
                            if (lo1Var6.U[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                                i11++;
                            }
                            int i39 = i11;
                            boolean z2 = (i37 == i25 || (this.U0 + i37) + iW0 > i25) && fr3Var2.b != null;
                            if (!z2 && i38 > 0 && (i12 = this.Y0) > 0 && i38 % i12 == 0) {
                                z2 = true;
                            }
                            if (z2) {
                                fr3Var2 = new fr3(this, i33, this.J, this.K, this.L, this.M, i25);
                                fr3Var2.n = i38;
                                arrayList.add(fr3Var2);
                            } else {
                                if (i38 > 0) {
                                    i37 = this.U0 + iW0 + i37;
                                }
                                fr3Var2.a(lo1Var6);
                                i38++;
                                i11 = i39;
                            }
                            i37 = iW0;
                            fr3Var2.a(lo1Var6);
                            i38++;
                            i11 = i39;
                        }
                    }
                    int size = arrayList.size();
                    int i40 = this.A0;
                    int i41 = this.w0;
                    int i42 = this.B0;
                    int i43 = this.x0;
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = this.U;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[0];
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    boolean z3 = constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3 || constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour3;
                    if (i11 > 0 && z3) {
                        for (int i44 = 0; i44 < size; i44++) {
                            fr3 fr3Var3 = (fr3) arrayList.get(i44);
                            if (i33 == 0) {
                                fr3Var3.e(i25 - fr3Var3.d());
                            } else {
                                fr3Var3.e(i25 - fr3Var3.c());
                            }
                        }
                    }
                    int i45 = i40;
                    int i46 = i41;
                    int i47 = i42;
                    int i48 = i43;
                    tn1 tn1Var5 = tn1Var2;
                    tn1 tn1Var6 = tn1Var;
                    int iMax = 0;
                    int i49 = 0;
                    tn1 tn1Var7 = tn1Var3;
                    tn1 tn1Var8 = tn1Var4;
                    for (int i50 = 0; i50 < size; i50++) {
                        fr3 fr3Var4 = (fr3) arrayList.get(i50);
                        if (i33 == 0) {
                            if (i50 < size - 1) {
                                tn1Var8 = ((fr3) arrayList.get(i50 + 1)).b.K;
                                i48 = 0;
                            } else {
                                i48 = this.x0;
                                tn1Var8 = tn1Var4;
                            }
                            tn1 tn1Var9 = fr3Var4.b.M;
                            fr3Var4.f(i33, tn1Var5, tn1Var6, tn1Var7, tn1Var8, i45, i46, i47, i48, i25);
                            iMax = Math.max(iMax, fr3Var4.d());
                            int iC = fr3Var4.c() + i49;
                            if (i50 > 0) {
                                iC += this.U0;
                            }
                            i49 = iC;
                            tn1Var6 = tn1Var9;
                            i46 = 0;
                        } else {
                            if (i50 < size - 1) {
                                tn1Var7 = ((fr3) arrayList.get(i50 + 1)).b.J;
                                i47 = 0;
                            } else {
                                i47 = this.B0;
                                tn1Var7 = tn1Var3;
                            }
                            tn1 tn1Var10 = fr3Var4.b.L;
                            fr3Var4.f(i33, tn1Var5, tn1Var6, tn1Var7, tn1Var8, i45, i46, i47, i48, i25);
                            int iD = fr3Var4.d() + iMax;
                            int iMax2 = Math.max(i49, fr3Var4.c());
                            if (i50 > 0) {
                                iD += this.T0;
                            }
                            i49 = iMax2;
                            iMax = iD;
                            tn1Var5 = tn1Var10;
                            i45 = 0;
                        }
                    }
                    iArr[0] = iMax;
                    iArr[1] = i49;
                }
            } else if (i32 == 2) {
                i8 = i22;
                iArr = iArr2;
                i10 = i20;
                i7 = i21;
                int i51 = this.Z0;
                int iCeil2 = this.Y0;
                if (i51 == 0) {
                    if (iCeil2 <= 0) {
                        int i52 = 0;
                        iCeil = 0;
                        for (int i53 = 0; i53 < i6; i53++) {
                            if (i53 > 0) {
                                i52 += this.T0;
                            }
                            lo1 lo1Var7 = lo1VarArr2[i53];
                            if (lo1Var7 != null) {
                                int iX1 = x0(lo1Var7, i25) + i52;
                                if (iX1 > i25) {
                                    break;
                                }
                                iCeil++;
                                i52 = iX1;
                            }
                        }
                    } else {
                        iCeil = iCeil2;
                    }
                    iCeil2 = 0;
                } else {
                    if (iCeil2 <= 0) {
                        int i54 = 0;
                        int i55 = 0;
                        for (int i56 = 0; i56 < i6; i56++) {
                            if (i56 > 0) {
                                i54 += this.U0;
                            }
                            lo1 lo1Var8 = lo1VarArr2[i56];
                            if (lo1Var8 != null) {
                                int iW1 = w0(lo1Var8, i25) + i54;
                                if (iW1 > i25) {
                                    break;
                                }
                                i55++;
                                i54 = iW1;
                            }
                        }
                        iCeil2 = i55;
                    }
                    iCeil = 0;
                }
                if (this.d1 == null) {
                    this.d1 = new int[2];
                }
                boolean z4 = (iCeil2 == 0 && i51 == 1) || (iCeil == 0 && i51 == 0);
                while (!z4) {
                    if (i51 == 0) {
                        iCeil2 = (int) Math.ceil(i6 / iCeil);
                    } else {
                        iCeil = (int) Math.ceil(i6 / iCeil2);
                    }
                    lo1[] lo1VarArr3 = this.c1;
                    if (lo1VarArr3 == null || lo1VarArr3.length < iCeil) {
                        obj = null;
                        this.c1 = new lo1[iCeil];
                    } else {
                        obj = null;
                        Arrays.fill(lo1VarArr3, (Object) null);
                    }
                    lo1[] lo1VarArr4 = this.b1;
                    if (lo1VarArr4 == null || lo1VarArr4.length < iCeil2) {
                        this.b1 = new lo1[iCeil2];
                    } else {
                        Arrays.fill(lo1VarArr4, obj);
                    }
                    for (int i57 = 0; i57 < iCeil; i57++) {
                        for (int i58 = 0; i58 < iCeil2; i58++) {
                            int i59 = (i58 * iCeil) + i57;
                            if (i51 == 1) {
                                i59 = (i57 * iCeil2) + i58;
                            }
                            if (i59 < lo1VarArr2.length && (lo1Var = lo1VarArr2[i59]) != null) {
                                int iX2 = x0(lo1Var, i25);
                                lo1 lo1Var9 = this.c1[i57];
                                if (lo1Var9 == null || lo1Var9.u() < iX2) {
                                    this.c1[i57] = lo1Var;
                                }
                                int iW2 = w0(lo1Var, i25);
                                lo1 lo1Var10 = this.b1[i58];
                                if (lo1Var10 == null || lo1Var10.o() < iW2) {
                                    this.b1[i58] = lo1Var;
                                }
                            }
                        }
                    }
                    int iX3 = 0;
                    for (int i60 = 0; i60 < iCeil; i60++) {
                        lo1 lo1Var11 = this.c1[i60];
                        if (lo1Var11 != null) {
                            if (i60 > 0) {
                                iX3 += this.T0;
                            }
                            iX3 = x0(lo1Var11, i25) + iX3;
                        }
                    }
                    int iW3 = 0;
                    for (int i61 = 0; i61 < iCeil2; i61++) {
                        lo1 lo1Var12 = this.b1[i61];
                        if (lo1Var12 != null) {
                            if (i61 > 0) {
                                iW3 += this.U0;
                            }
                            iW3 = w0(lo1Var12, i25) + iW3;
                        }
                    }
                    iArr[0] = iX3;
                    iArr[1] = iW3;
                    if (i51 == 0) {
                        if (iX3 <= i25 || iCeil <= 1) {
                            z4 = true;
                        } else {
                            iCeil--;
                        }
                    } else if (iW3 <= i25 || iCeil2 <= 1) {
                        z4 = true;
                    } else {
                        iCeil2--;
                    }
                }
                int[] iArr3 = this.d1;
                iArr3[0] = iCeil;
                iArr3[1] = iCeil2;
                c = 1;
            } else if (i32 != 3) {
                i8 = i22;
                iArr = iArr2;
                i10 = i20;
                i7 = i21;
            } else {
                int i62 = this.Z0;
                if (i6 == 0) {
                    i8 = i22;
                    iArr = iArr2;
                    i10 = i20;
                    i7 = i21;
                } else {
                    arrayList.clear();
                    iArr = iArr2;
                    i7 = i21;
                    i8 = i22;
                    fr3 fr3Var5 = new fr3(this, i62, this.J, this.K, this.L, this.M, i25);
                    arrayList.add(fr3Var5);
                    if (i62 == 0) {
                        int i63 = 0;
                        int i64 = 0;
                        i14 = 0;
                        int i65 = 0;
                        while (i63 < i6) {
                            int i66 = i64 + 1;
                            int i67 = i20;
                            lo1 lo1Var13 = lo1VarArr2[i63];
                            int iX4 = x0(lo1Var13, i25);
                            int i68 = i62;
                            int i69 = i63;
                            if (lo1Var13.U[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                                i14++;
                            }
                            int i70 = i14;
                            boolean z5 = (i65 == i25 || (this.T0 + i65) + iX4 > i25) && fr3Var5.b != null;
                            if (!z5 && i69 > 0 && (i17 = this.Y0) > 0 && i66 > i17) {
                                z5 = true;
                            }
                            if (z5) {
                                i62 = i68;
                                i16 = i69;
                                fr3Var5 = new fr3(this, i62, this.J, this.K, this.L, this.M, i25);
                                fr3Var5.n = i16;
                                arrayList.add(fr3Var5);
                                i65 = iX4;
                                i64 = i66;
                            } else {
                                i62 = i68;
                                i16 = i69;
                                i65 = i16 > 0 ? this.T0 + iX4 + i65 : iX4;
                                i64 = 0;
                            }
                            fr3Var5.a(lo1Var13);
                            i63 = i16 + 1;
                            i14 = i70;
                            i20 = i67;
                        }
                        i10 = i20;
                    } else {
                        i10 = i20;
                        int i71 = 0;
                        int i72 = 0;
                        int i73 = 0;
                        while (i73 < i6) {
                            lo1 lo1Var14 = lo1VarArr2[i73];
                            int iW4 = w0(lo1Var14, i25);
                            if (lo1Var14.U[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                                i71++;
                            }
                            int i74 = i71;
                            boolean z6 = (i72 == i25 || (this.U0 + i72) + iW4 > i25) && fr3Var5.b != null;
                            if (!z6 && i73 > 0 && (i15 = this.Y0) > 0 && i15 < 0) {
                                z6 = true;
                            }
                            if (z6) {
                                fr3Var5 = new fr3(this, i62, this.J, this.K, this.L, this.M, i25);
                                fr3Var5.n = i73;
                                arrayList.add(fr3Var5);
                            } else {
                                if (i73 > 0) {
                                    i72 = this.U0 + iW4 + i72;
                                }
                                fr3Var5.a(lo1Var14);
                                i73++;
                                i71 = i74;
                            }
                            i72 = iW4;
                            fr3Var5.a(lo1Var14);
                            i73++;
                            i71 = i74;
                        }
                        i14 = i71;
                    }
                    int size2 = arrayList.size();
                    int i75 = this.A0;
                    int i76 = this.w0;
                    int i77 = this.B0;
                    int i78 = this.x0;
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = this.U;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviourArr2[0];
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    boolean z7 = constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5 || constraintWidget$DimensionBehaviourArr2[1] == constraintWidget$DimensionBehaviour5;
                    if (i14 > 0 && z7) {
                        for (int i79 = 0; i79 < size2; i79++) {
                            fr3 fr3Var6 = (fr3) arrayList.get(i79);
                            if (i62 == 0) {
                                fr3Var6.e(i25 - fr3Var6.d());
                            } else {
                                fr3Var6.e(i25 - fr3Var6.c());
                            }
                        }
                    }
                    int i80 = i75;
                    int i81 = i76;
                    int i82 = i77;
                    int i83 = i78;
                    tn1 tn1Var11 = tn1Var2;
                    tn1 tn1Var12 = tn1Var;
                    int iMax3 = 0;
                    int i84 = 0;
                    tn1 tn1Var13 = tn1Var3;
                    tn1 tn1Var14 = tn1Var4;
                    for (int i85 = 0; i85 < size2; i85++) {
                        fr3 fr3Var7 = (fr3) arrayList.get(i85);
                        if (i62 == 0) {
                            if (i85 < size2 - 1) {
                                tn1Var14 = ((fr3) arrayList.get(i85 + 1)).b.K;
                                i83 = 0;
                            } else {
                                i83 = this.x0;
                                tn1Var14 = tn1Var4;
                            }
                            tn1 tn1Var15 = fr3Var7.b.M;
                            fr3Var7.f(i62, tn1Var11, tn1Var12, tn1Var13, tn1Var14, i80, i81, i82, i83, i25);
                            iMax3 = Math.max(iMax3, fr3Var7.d());
                            int iC2 = fr3Var7.c() + i84;
                            if (i85 > 0) {
                                iC2 += this.U0;
                            }
                            i84 = iC2;
                            tn1Var12 = tn1Var15;
                            i81 = 0;
                        } else {
                            if (i85 < size2 - 1) {
                                tn1Var13 = ((fr3) arrayList.get(i85 + 1)).b.J;
                                i82 = 0;
                            } else {
                                i82 = this.B0;
                                tn1Var13 = tn1Var3;
                            }
                            tn1 tn1Var16 = fr3Var7.b.L;
                            fr3Var7.f(i62, tn1Var11, tn1Var12, tn1Var13, tn1Var14, i80, i81, i82, i83, i25);
                            int iD2 = fr3Var7.d() + iMax3;
                            int iMax4 = Math.max(i84, fr3Var7.c());
                            if (i85 > 0) {
                                iD2 += this.T0;
                            }
                            i84 = iMax4;
                            iMax3 = iD2;
                            tn1Var11 = tn1Var16;
                            i80 = 0;
                        }
                    }
                    iArr[0] = iMax3;
                    iArr[1] = i84;
                }
            }
            c = 1;
        } else {
            i7 = i21;
            i8 = i22;
            iArr = iArr2;
            i9 = i19;
            i10 = i20;
            int i86 = this.Z0;
            if (i6 == 0) {
                c = 1;
            } else {
                if (arrayList.size() == 0) {
                    fr3Var = new fr3(this, i86, this.J, this.K, this.L, this.M, i25);
                    arrayList.add(fr3Var);
                } else {
                    fr3 fr3Var8 = (fr3) arrayList.get(0);
                    fr3Var8.c = 0;
                    fr3Var8.b = null;
                    fr3Var8.l = 0;
                    fr3Var8.m = 0;
                    fr3Var8.n = 0;
                    fr3Var8.o = 0;
                    fr3Var8.p = 0;
                    fr3Var8.f(i86, this.J, this.K, this.L, this.M, this.A0, this.w0, this.B0, this.x0, i25);
                    fr3Var = fr3Var8;
                }
                for (int i87 = 0; i87 < i6; i87++) {
                    fr3Var.a(lo1VarArr2[i87]);
                }
                i29 = 0;
                iArr[0] = fr3Var.d();
                c = 1;
                iArr[1] = fr3Var.c();
            }
        }
        int iMin = iArr[i29] + i9 + i10;
        int iMin2 = iArr[c] + i7 + i8;
        if (i2 == 1073741824) {
            iMin = i3;
        } else if (i2 == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, i3);
        } else if (i2 != 0) {
            iMin = i29;
        }
        if (i4 == 1073741824) {
            iMin2 = i5;
        } else if (i4 == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, i5);
        } else if (i4 != 0) {
            iMin2 = i29;
        }
        this.D0 = iMin;
        this.E0 = iMin2;
        l0(iMin);
        T(iMin2);
        this.C0 = this.v0 > 0 ? c : i29;
    }

    public final int w0(lo1 lo1Var, int i2) {
        lo1 lo1Var2;
        if (lo1Var == null) {
            return 0;
        }
        if (lo1Var.U[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            int i3 = lo1Var.s;
            if (i3 == 0) {
                return 0;
            }
            if (i3 == 2) {
                int i4 = (int) (lo1Var.z * i2);
                if (i4 != lo1Var.o()) {
                    lo1Var.g = true;
                    v0(lo1Var, lo1Var.U[0], lo1Var.u(), ConstraintWidget$DimensionBehaviour.FIXED, i4);
                }
                return i4;
            }
            lo1Var2 = lo1Var;
            if (i3 == 1) {
                return lo1Var2.o();
            }
            if (i3 == 3) {
                return (int) ((lo1Var2.u() * lo1Var2.Y) + 0.5f);
            }
        } else {
            lo1Var2 = lo1Var;
        }
        return lo1Var2.o();
    }

    public final int x0(lo1 lo1Var, int i2) {
        lo1 lo1Var2;
        if (lo1Var == null) {
            return 0;
        }
        if (lo1Var.U[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            int i3 = lo1Var.r;
            if (i3 == 0) {
                return 0;
            }
            if (i3 == 2) {
                int i4 = (int) (lo1Var.w * i2);
                if (i4 != lo1Var.u()) {
                    lo1Var.g = true;
                    v0(lo1Var, ConstraintWidget$DimensionBehaviour.FIXED, i4, lo1Var.U[1], lo1Var.o());
                }
                return i4;
            }
            lo1Var2 = lo1Var;
            if (i3 == 1) {
                return lo1Var2.u();
            }
            if (i3 == 3) {
                return (int) ((lo1Var2.o() * lo1Var2.Y) + 0.5f);
            }
        } else {
            lo1Var2 = lo1Var;
        }
        return lo1Var2.u();
    }
}
