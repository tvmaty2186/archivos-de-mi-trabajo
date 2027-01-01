package defpackage;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class fr3 {
    public int a;
    public tn1 d;
    public tn1 e;
    public tn1 f;
    public tn1 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2790h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2791i;
    public int j;
    public int k;
    public int q;
    public final /* synthetic */ hr3 r;
    public lo1 b = null;
    public int c = 0;
    public int l = 0;
    public int m = 0;
    public int n = 0;
    public int o = 0;
    public int p = 0;

    public fr3(hr3 hr3Var, int i2, tn1 tn1Var, tn1 tn1Var2, tn1 tn1Var3, tn1 tn1Var4, int i3) {
        this.r = hr3Var;
        this.a = i2;
        this.d = tn1Var;
        this.e = tn1Var2;
        this.f = tn1Var3;
        this.g = tn1Var4;
        this.f2790h = hr3Var.A0;
        this.f2791i = hr3Var.w0;
        this.j = hr3Var.B0;
        this.k = hr3Var.x0;
        this.q = i3;
    }

    public final void a(lo1 lo1Var) {
        int i2 = this.a;
        int i3 = this.q;
        hr3 hr3Var = this.r;
        if (i2 == 0) {
            int iX0 = hr3Var.x0(lo1Var, i3);
            if (lo1Var.U[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                this.p++;
                iX0 = 0;
            }
            this.l = iX0 + (lo1Var.i0 != 8 ? hr3Var.T0 : 0) + this.l;
            int iW0 = hr3Var.w0(lo1Var, this.q);
            if (this.b == null || this.c < iW0) {
                this.b = lo1Var;
                this.c = iW0;
                this.m = iW0;
            }
        } else {
            int iX1 = hr3Var.x0(lo1Var, i3);
            int iW1 = hr3Var.w0(lo1Var, this.q);
            if (lo1Var.U[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                this.p++;
                iW1 = 0;
            }
            this.m = iW1 + (lo1Var.i0 != 8 ? hr3Var.U0 : 0) + this.m;
            if (this.b == null || this.c < iX1) {
                this.b = lo1Var;
                this.c = iX1;
                this.l = iX1;
            }
        }
        this.o++;
    }

    /* JADX WARN: Code duplicated, block: B:89:0x0105 A[PHI: r5 r9
      0x0105: PHI (r5v25 int) = (r5v23 int), (r5v26 int) binds: [B:95:0x0115, B:88:0x0103] A[DONT_GENERATE, DONT_INLINE]
      0x0105: PHI (r9v24 float) = (r9v22 float), (r9v27 float) binds: [B:95:0x0115, B:88:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
    public final void b(int i2, boolean z, boolean z2) {
        hr3 hr3Var;
        int i3;
        int i4;
        lo1 lo1Var;
        boolean z3;
        char c;
        int i5;
        float f;
        int i6;
        int i7 = this.o;
        int i8 = 0;
        while (true) {
            hr3Var = this.r;
            if (i8 >= i7 || (i6 = this.n + i8) >= hr3Var.f1) {
                break;
            }
            lo1 lo1Var2 = hr3Var.e1[i6];
            if (lo1Var2 != null) {
                lo1Var2.H();
            }
            i8++;
        }
        if (i7 == 0 || this.b == null) {
            return;
        }
        boolean z4 = z2 && i2 == 0;
        int i9 = -1;
        int i10 = -1;
        for (int i11 = 0; i11 < i7; i11++) {
            int i12 = this.n + (z ? (i7 - 1) - i11 : i11);
            if (i12 >= hr3Var.f1) {
                break;
            }
            lo1 lo1Var3 = hr3Var.e1[i12];
            if (lo1Var3 != null && lo1Var3.i0 == 0) {
                if (i9 == -1) {
                    i9 = i11;
                }
                i10 = i11;
            }
        }
        int i13 = this.a;
        lo1 lo1Var4 = this.b;
        if (i13 == 0) {
            lo1Var4.m0 = hr3Var.I0;
            tn1 tn1Var = lo1Var4.M;
            tn1 tn1Var2 = lo1Var4.K;
            int i14 = this.f2791i;
            if (i2 > 0) {
                i14 += hr3Var.U0;
            }
            tn1Var2.a(this.e, i14);
            if (z2) {
                tn1Var.a(this.g, this.k);
            }
            if (i2 > 0) {
                this.e.d.M.a(tn1Var2, 0);
            }
            if (hr3Var.W0 != 3 || lo1Var4.E) {
                lo1Var = lo1Var4;
                break;
            }
            int i15 = 0;
            while (true) {
                if (i15 < i7) {
                    int i16 = this.n + (z ? (i7 - 1) - i15 : i15);
                    if (i16 < hr3Var.f1) {
                        lo1Var = hr3Var.e1[i16];
                        if (lo1Var.E) {
                            break;
                        } else {
                            i15++;
                        }
                    }
                }
                lo1Var = lo1Var4;
                break;
            }
            int i17 = 0;
            lo1 lo1Var5 = null;
            while (i17 < i7) {
                int i18 = z ? (i7 - 1) - i17 : i17;
                int i19 = this.n + i18;
                if (i19 >= hr3Var.f1) {
                    return;
                }
                lo1 lo1Var6 = hr3Var.e1[i19];
                if (lo1Var6 == null) {
                    i7 = i7;
                    z3 = z4;
                    i10 = i10;
                    c = 3;
                } else {
                    tn1 tn1Var3 = lo1Var6.K;
                    tn1 tn1Var4 = lo1Var6.M;
                    tn1 tn1Var5 = lo1Var6.J;
                    z3 = z4;
                    if (i17 == 0) {
                        lo1Var6.e(tn1Var5, this.d, this.f2790h);
                    }
                    if (i18 == 0) {
                        int i20 = hr3Var.H0;
                        float f2 = hr3Var.N0;
                        if (z) {
                            f2 = 1.0f - f2;
                        }
                        if (this.n == 0 && (i5 = hr3Var.J0) != -1) {
                            f = hr3Var.P0;
                            if (z) {
                                f = 1.0f - f;
                            }
                        } else if (!z2 || (i5 = hr3Var.L0) == -1) {
                            i5 = i20;
                            f = f2;
                        } else {
                            f = hr3Var.R0;
                            if (z) {
                                f = 1.0f - f;
                            }
                        }
                        lo1Var6.l0 = i5;
                        lo1Var6.f0 = f;
                    }
                    if (i17 == i7 - 1) {
                        lo1Var6.e(lo1Var6.L, this.f, this.j);
                    }
                    if (lo1Var5 != null) {
                        tn1 tn1Var6 = lo1Var5.L;
                        tn1Var5.a(tn1Var6, hr3Var.T0);
                        if (i17 == i9) {
                            int i21 = this.f2790h;
                            if (tn1Var5.h()) {
                                tn1Var5.f4214h = i21;
                            }
                        }
                        tn1Var6.a(tn1Var5, 0);
                        if (i17 == i10 + 1) {
                            int i22 = this.j;
                            if (tn1Var6.h()) {
                                tn1Var6.f4214h = i22;
                            }
                        }
                    }
                    if (lo1Var6 != lo1Var4) {
                        int i23 = hr3Var.W0;
                        c = 3;
                        if (i23 == 3 && lo1Var.E && lo1Var6 != lo1Var && lo1Var6.E) {
                            lo1Var6.N.a(lo1Var.N, 0);
                        } else if (i23 == 0) {
                            tn1Var3.a(tn1Var2, 0);
                        } else if (i23 == 1) {
                            tn1Var4.a(tn1Var, 0);
                        } else if (z3) {
                            tn1Var3.a(this.e, this.f2791i);
                            tn1Var4.a(this.g, this.k);
                        } else {
                            tn1Var3.a(tn1Var2, 0);
                            tn1Var4.a(tn1Var, 0);
                        }
                    } else {
                        c = 3;
                    }
                    lo1Var5 = lo1Var6;
                }
                i17++;
                z4 = z3;
                i10 = i10;
                i7 = i7;
            }
            return;
        }
        int i24 = i7;
        boolean z5 = z4;
        int i25 = i10;
        lo1Var4.l0 = hr3Var.H0;
        tn1 tn1Var7 = lo1Var4.J;
        tn1 tn1Var8 = lo1Var4.L;
        int i26 = this.f2790h;
        if (i2 > 0) {
            i26 += hr3Var.T0;
        }
        if (z) {
            tn1Var8.a(this.f, i26);
            if (z2) {
                tn1Var7.a(this.d, this.j);
            }
            if (i2 > 0) {
                this.f.d.J.a(tn1Var8, 0);
            }
        } else {
            tn1Var7.a(this.d, i26);
            if (z2) {
                tn1Var8.a(this.f, this.j);
            }
            if (i2 > 0) {
                this.d.d.L.a(tn1Var7, 0);
            }
        }
        int i27 = 0;
        lo1 lo1Var7 = null;
        while (true) {
            int i28 = i24;
            if (i27 >= i28 || (i3 = this.n + i27) >= hr3Var.f1) {
                return;
            }
            lo1 lo1Var8 = hr3Var.e1[i3];
            if (lo1Var8 == null) {
                i24 = i28;
            } else {
                tn1 tn1Var9 = lo1Var8.J;
                tn1 tn1Var10 = lo1Var8.K;
                tn1 tn1Var11 = lo1Var8.L;
                if (i27 == 0) {
                    lo1Var8.e(tn1Var10, this.e, this.f2791i);
                    int i29 = hr3Var.I0;
                    float f3 = hr3Var.O0;
                    if (this.n == 0) {
                        int i30 = hr3Var.K0;
                        i24 = i28;
                        i4 = -1;
                        if (i30 != -1) {
                            f3 = hr3Var.Q0;
                        }
                        i29 = i30;
                        lo1Var8.m0 = i29;
                        lo1Var8.g0 = f3;
                    } else {
                        i24 = i28;
                        i4 = -1;
                    }
                    if (z2 && (i30 = hr3Var.M0) != i4) {
                        f3 = hr3Var.S0;
                        i29 = i30;
                    }
                    lo1Var8.m0 = i29;
                    lo1Var8.g0 = f3;
                } else {
                    i24 = i28;
                }
                if (i27 == i24 - 1) {
                    lo1Var8.e(lo1Var8.M, this.g, this.k);
                }
                if (lo1Var7 != null) {
                    tn1 tn1Var12 = lo1Var7.M;
                    tn1Var10.a(tn1Var12, hr3Var.U0);
                    if (i27 == i9) {
                        int i31 = this.f2791i;
                        if (tn1Var10.h()) {
                            tn1Var10.f4214h = i31;
                        }
                    }
                    tn1Var12.a(tn1Var10, 0);
                    if (i27 == i25 + 1) {
                        int i32 = this.k;
                        if (tn1Var12.h()) {
                            tn1Var12.f4214h = i32;
                        }
                    }
                }
                if (lo1Var8 != lo1Var4) {
                    int i33 = hr3Var.V0;
                    if (z) {
                        if (i33 == 0) {
                            tn1Var11.a(tn1Var8, 0);
                        } else if (i33 == 1) {
                            tn1Var9.a(tn1Var7, 0);
                        } else if (i33 == 2) {
                            tn1Var9.a(tn1Var7, 0);
                            tn1Var11.a(tn1Var8, 0);
                        }
                    } else if (i33 == 0) {
                        tn1Var9.a(tn1Var7, 0);
                    } else if (i33 == 1) {
                        tn1Var11.a(tn1Var8, 0);
                    } else if (i33 == 2) {
                        if (z5) {
                            tn1Var9.a(this.d, this.f2790h);
                            tn1Var11.a(this.f, this.j);
                        } else {
                            tn1Var9.a(tn1Var7, 0);
                            tn1Var11.a(tn1Var8, 0);
                        }
                    }
                }
                lo1Var7 = lo1Var8;
            }
            i27++;
        }
    }

    public final int c() {
        int i2 = this.a;
        int i3 = this.m;
        return i2 == 1 ? i3 - this.r.U0 : i3;
    }

    public final int d() {
        int i2 = this.a;
        int i3 = this.l;
        return i2 == 0 ? i3 - this.r.T0 : i3;
    }

    public final void e(int i2) {
        hr3 hr3Var;
        int i3;
        int i4 = this.p;
        if (i4 == 0) {
            return;
        }
        int i5 = this.o;
        int i6 = i2 / i4;
        int i7 = 0;
        while (true) {
            hr3Var = this.r;
            if (i7 >= i5 || (i3 = this.n + i7) >= hr3Var.f1) {
                break;
            }
            lo1 lo1Var = hr3Var.e1[i3];
            if (this.a == 0) {
                if (lo1Var != null) {
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = lo1Var.U;
                    if (constraintWidget$DimensionBehaviourArr[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && lo1Var.r == 0) {
                        hr3Var.v0(lo1Var, ConstraintWidget$DimensionBehaviour.FIXED, i6, constraintWidget$DimensionBehaviourArr[1], lo1Var.o());
                    }
                }
            } else if (lo1Var != null) {
                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = lo1Var.U;
                if (constraintWidget$DimensionBehaviourArr2[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && lo1Var.s == 0) {
                    int i8 = i6;
                    hr3Var.v0(lo1Var, constraintWidget$DimensionBehaviourArr2[0], lo1Var.u(), ConstraintWidget$DimensionBehaviour.FIXED, i8);
                    i6 = i8;
                }
            }
            i7++;
        }
        this.l = 0;
        this.m = 0;
        this.b = null;
        this.c = 0;
        int i9 = this.o;
        for (int i10 = 0; i10 < i9; i10++) {
            int i11 = this.n + i10;
            if (i11 >= hr3Var.f1) {
                return;
            }
            lo1 lo1Var2 = hr3Var.e1[i11];
            if (this.a == 0) {
                int iU = lo1Var2.u();
                int i12 = hr3Var.T0;
                if (lo1Var2.i0 == 8) {
                    i12 = 0;
                }
                this.l = iU + i12 + this.l;
                int iW0 = hr3Var.w0(lo1Var2, this.q);
                if (this.b == null || this.c < iW0) {
                    this.b = lo1Var2;
                    this.c = iW0;
                    this.m = iW0;
                }
            } else {
                int iX0 = hr3Var.x0(lo1Var2, this.q);
                int iW1 = hr3Var.w0(lo1Var2, this.q);
                int i13 = hr3Var.U0;
                if (lo1Var2.i0 == 8) {
                    i13 = 0;
                }
                this.m = iW1 + i13 + this.m;
                if (this.b == null || this.c < iX0) {
                    this.b = lo1Var2;
                    this.c = iX0;
                    this.l = iX0;
                }
            }
        }
    }

    public final void f(int i2, tn1 tn1Var, tn1 tn1Var2, tn1 tn1Var3, tn1 tn1Var4, int i3, int i4, int i5, int i6, int i7) {
        this.a = i2;
        this.d = tn1Var;
        this.e = tn1Var2;
        this.f = tn1Var3;
        this.g = tn1Var4;
        this.f2790h = i3;
        this.f2791i = i4;
        this.j = i5;
        this.k = i6;
        this.q = i7;
    }
}
