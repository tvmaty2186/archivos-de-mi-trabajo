package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import defpackage.bf2;
import defpackage.lo1;
import defpackage.si4;
import defpackage.tn1;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends h {
    public static final int[] k = new int[2];

    public e(lo1 lo1Var) {
        super(lo1Var);
        this.f176h.e = DependencyNode$Type.LEFT;
        this.f177i.e = DependencyNode$Type.RIGHT;
        this.f = 0;
    }

    public static void m(int[] iArr, int i2, int i3, int i4, int i5, float f, int i6) {
        int i7 = i3 - i2;
        int i8 = i5 - i4;
        if (i6 != -1) {
            if (i6 == 0) {
                iArr[0] = (int) ((i8 * f) + 0.5f);
                iArr[1] = i8;
                return;
            } else {
                if (i6 != 1) {
                    return;
                }
                iArr[0] = i7;
                iArr[1] = (int) ((i7 * f) + 0.5f);
                return;
            }
        }
        int i9 = (int) ((i8 * f) + 0.5f);
        int i10 = (int) ((i7 / f) + 0.5f);
        if (i9 <= i7) {
            iArr[0] = i9;
            iArr[1] = i8;
        } else if (i10 <= i8) {
            iArr[0] = i7;
            iArr[1] = i10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0262  */
    /* JADX WARN: Code duplicated, block: B:117:0x0271  */
    @Override // defpackage.bf2
    public final void a(bf2 bf2Var) {
        int iG;
        int i2;
        int iG2;
        float f;
        float f2;
        float f3;
        int i3;
        if (d.a[this.j.ordinal()] == 3) {
            lo1 lo1Var = this.b;
            l(lo1Var.J, lo1Var.L, 0);
            return;
        }
        b bVar = this.e;
        boolean z = bVar.j;
        a aVar = this.f176h;
        a aVar2 = this.f177i;
        if (!z && this.d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            lo1 lo1Var2 = this.b;
            int i4 = lo1Var2.r;
            if (i4 == 2) {
                lo1 lo1Var3 = lo1Var2.V;
                if (lo1Var3 != null) {
                    b bVar2 = lo1Var3.d.e;
                    if (bVar2.j) {
                        bVar.d((int) ((bVar2.g * lo1Var2.w) + 0.5f));
                    }
                }
            } else if (i4 == 3) {
                int i5 = lo1Var2.s;
                if (i5 == 0 || i5 == 3) {
                    g gVar = lo1Var2.e;
                    a aVar3 = gVar.f176h;
                    a aVar4 = gVar.f177i;
                    boolean z2 = lo1Var2.J.f != null;
                    boolean z3 = lo1Var2.K.f != null;
                    boolean z4 = lo1Var2.L.f != null;
                    boolean z5 = lo1Var2.M.f != null;
                    int i6 = lo1Var2.Z;
                    if (z2 && z3 && z4 && z5) {
                        float f4 = lo1Var2.Y;
                        boolean z6 = aVar3.j;
                        ArrayList arrayList = aVar3.l;
                        int[] iArr = k;
                        if (z6 && aVar4.j) {
                            if (aVar.c && aVar2.c) {
                                m(iArr, ((a) aVar.l.get(0)).g + aVar.f, ((a) aVar2.l.get(0)).g - aVar2.f, aVar3.g + aVar3.f, aVar4.g - aVar4.f, f4, i6);
                                bVar.d(iArr[0]);
                                this.b.e.e.d(iArr[1]);
                                return;
                            }
                            return;
                        }
                        if (aVar.j && aVar2.j) {
                            if (!aVar3.c || !aVar4.c) {
                                return;
                            }
                            m(iArr, aVar.g + aVar.f, aVar2.g - aVar2.f, ((a) arrayList.get(0)).g + aVar3.f, ((a) aVar4.l.get(0)).g - aVar4.f, f4, i6);
                            bVar.d(iArr[0]);
                            this.b.e.e.d(iArr[1]);
                        }
                        if (!aVar.c || !aVar2.c || !aVar3.c || !aVar4.c) {
                            return;
                        }
                        m(iArr, ((a) aVar.l.get(0)).g + aVar.f, ((a) aVar2.l.get(0)).g - aVar2.f, ((a) arrayList.get(0)).g + aVar3.f, ((a) aVar4.l.get(0)).g - aVar4.f, f4, i6);
                        bVar.d(iArr[0]);
                        this.b.e.e.d(iArr[1]);
                    } else if (z2 && z4) {
                        if (!aVar.c || !aVar2.c) {
                            return;
                        }
                        float f5 = lo1Var2.Y;
                        int i7 = ((a) aVar.l.get(0)).g + aVar.f;
                        int i8 = ((a) aVar2.l.get(0)).g - aVar2.f;
                        if (i6 == -1 || i6 == 0) {
                            int iG3 = g(i8 - i7, 0);
                            int i9 = (int) ((iG3 * f5) + 0.5f);
                            int iG4 = g(i9, 1);
                            if (i9 != iG4) {
                                iG3 = (int) ((iG4 / f5) + 0.5f);
                            }
                            bVar.d(iG3);
                            this.b.e.e.d(iG4);
                        } else if (i6 == 1) {
                            int iG5 = g(i8 - i7, 0);
                            int i10 = (int) ((iG5 / f5) + 0.5f);
                            int iG6 = g(i10, 1);
                            if (i10 != iG6) {
                                iG5 = (int) ((iG6 * f5) + 0.5f);
                            }
                            bVar.d(iG5);
                            this.b.e.e.d(iG6);
                        }
                    } else if (z3 && z5) {
                        if (!aVar3.c || !aVar4.c) {
                            return;
                        }
                        float f6 = lo1Var2.Y;
                        int i11 = ((a) aVar3.l.get(0)).g + aVar3.f;
                        int i12 = ((a) aVar4.l.get(0)).g - aVar4.f;
                        if (i6 == -1) {
                            iG = g(i12 - i11, 1);
                            i2 = (int) ((iG / f6) + 0.5f);
                            iG2 = g(i2, 0);
                            if (i2 != iG2) {
                                iG = (int) ((iG2 * f6) + 0.5f);
                            }
                            bVar.d(iG2);
                            this.b.e.e.d(iG);
                        } else if (i6 == 0) {
                            int iG7 = g(i12 - i11, 1);
                            int i13 = (int) ((iG7 * f6) + 0.5f);
                            int iG8 = g(i13, 0);
                            if (i13 != iG8) {
                                iG7 = (int) ((iG8 / f6) + 0.5f);
                            }
                            bVar.d(iG8);
                            this.b.e.e.d(iG7);
                        } else if (i6 == 1) {
                            iG = g(i12 - i11, 1);
                            i2 = (int) ((iG / f6) + 0.5f);
                            iG2 = g(i2, 0);
                            if (i2 != iG2) {
                                iG = (int) ((iG2 * f6) + 0.5f);
                            }
                            bVar.d(iG2);
                            this.b.e.e.d(iG);
                        }
                    }
                } else {
                    int i14 = lo1Var2.Z;
                    if (i14 != -1) {
                        if (i14 == 0) {
                            f3 = lo1Var2.e.e.g / lo1Var2.Y;
                            i3 = (int) (f3 + 0.5f);
                        } else if (i14 != 1) {
                            i3 = 0;
                        } else {
                            f = lo1Var2.e.e.g;
                            f2 = lo1Var2.Y;
                        }
                        bVar.d(i3);
                    } else {
                        f = lo1Var2.e.e.g;
                        f2 = lo1Var2.Y;
                    }
                    f3 = f * f2;
                    i3 = (int) (f3 + 0.5f);
                    bVar.d(i3);
                }
            }
        }
        boolean z7 = aVar.c;
        ArrayList arrayList2 = aVar.l;
        if (z7) {
            boolean z8 = aVar2.c;
            ArrayList arrayList3 = aVar2.l;
            if (z8) {
                if (aVar.j && aVar2.j && bVar.j) {
                    return;
                }
                if (!bVar.j && this.d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                    lo1 lo1Var4 = this.b;
                    if (lo1Var4.r == 0 && !lo1Var4.B()) {
                        a aVar5 = (a) arrayList2.get(0);
                        a aVar6 = (a) arrayList3.get(0);
                        int i15 = aVar5.g + aVar.f;
                        int i16 = aVar6.g + aVar2.f;
                        aVar.d(i15);
                        aVar2.d(i16);
                        bVar.d(i16 - i15);
                        return;
                    }
                }
                if (!bVar.j && this.d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && this.a == 1 && arrayList2.size() > 0 && arrayList3.size() > 0) {
                    int iMin = Math.min((((a) arrayList3.get(0)).g + aVar2.f) - (((a) arrayList2.get(0)).g + aVar.f), bVar.m);
                    lo1 lo1Var5 = this.b;
                    int i17 = lo1Var5.v;
                    int iMax = Math.max(lo1Var5.u, iMin);
                    if (i17 > 0) {
                        iMax = Math.min(i17, iMax);
                    }
                    bVar.d(iMax);
                }
                if (bVar.j) {
                    a aVar7 = (a) arrayList2.get(0);
                    a aVar8 = (a) arrayList3.get(0);
                    int i18 = aVar7.g;
                    int i19 = aVar.f + i18;
                    int i20 = aVar8.g;
                    int i21 = aVar2.f + i20;
                    float f7 = this.b.f0;
                    if (aVar7 == aVar8) {
                        f7 = 0.5f;
                    } else {
                        i18 = i19;
                        i20 = i21;
                    }
                    aVar.d((int) ((((i20 - i18) - bVar.g) * f7) + i18 + 0.5f));
                    aVar2.d(aVar.g + bVar.g);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.h
    public final void d() {
        lo1 lo1Var;
        lo1 lo1Var2;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        lo1 lo1Var3;
        lo1 lo1Var4;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        lo1 lo1Var5 = this.b;
        boolean z = lo1Var5.a;
        b bVar = this.e;
        if (z) {
            bVar.d(lo1Var5.u());
        }
        boolean z2 = bVar.j;
        ArrayList arrayList = bVar.k;
        ArrayList arrayList2 = bVar.l;
        a aVar = this.f177i;
        a aVar2 = this.f176h;
        if (z2) {
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = this.d;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
            if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 && (lo1Var2 = (lo1Var = this.b).V) != null && ((constraintWidget$DimensionBehaviour = lo1Var2.U[0]) == ConstraintWidget$DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour4)) {
                h.b(aVar2, lo1Var2.d.f176h, lo1Var.J.e());
                h.b(aVar, lo1Var2.d.f177i, -this.b.L.e());
                return;
            }
        } else {
            lo1 lo1Var6 = this.b;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = lo1Var6.U[0];
            this.d = constraintWidget$DimensionBehaviour5;
            if (constraintWidget$DimensionBehaviour5 != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour6 && (lo1Var4 = lo1Var6.V) != null && ((constraintWidget$DimensionBehaviour2 = lo1Var4.U[0]) == ConstraintWidget$DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour6)) {
                    int iU = (lo1Var4.u() - this.b.J.e()) - this.b.L.e();
                    h.b(aVar2, lo1Var4.d.f176h, this.b.J.e());
                    h.b(aVar, lo1Var4.d.f177i, -this.b.L.e());
                    bVar.d(iU);
                    return;
                }
                if (constraintWidget$DimensionBehaviour5 == ConstraintWidget$DimensionBehaviour.FIXED) {
                    bVar.d(lo1Var6.u());
                }
            }
        }
        if (bVar.j) {
            lo1 lo1Var7 = this.b;
            if (lo1Var7.a) {
                tn1[] tn1VarArr = lo1Var7.R;
                tn1 tn1Var = tn1VarArr[0];
                tn1 tn1Var2 = tn1Var.f;
                if (tn1Var2 != null && tn1VarArr[1].f != null) {
                    boolean zB = lo1Var7.B();
                    lo1 lo1Var8 = this.b;
                    if (zB) {
                        aVar2.f = lo1Var8.R[0].e();
                        aVar.f = -this.b.R[1].e();
                        return;
                    }
                    a aVarH = h.h(lo1Var8.R[0]);
                    if (aVarH != null) {
                        h.b(aVar2, aVarH, this.b.R[0].e());
                    }
                    a aVarH2 = h.h(this.b.R[1]);
                    if (aVarH2 != null) {
                        h.b(aVar, aVarH2, -this.b.R[1].e());
                    }
                    aVar2.b = true;
                    aVar.b = true;
                    return;
                }
                if (tn1Var2 != null) {
                    a aVarH3 = h.h(tn1Var);
                    if (aVarH3 != null) {
                        h.b(aVar2, aVarH3, this.b.R[0].e());
                        h.b(aVar, aVar2, bVar.g);
                        return;
                    }
                    return;
                }
                tn1 tn1Var3 = tn1VarArr[1];
                if (tn1Var3.f != null) {
                    a aVarH4 = h.h(tn1Var3);
                    if (aVarH4 != null) {
                        h.b(aVar, aVarH4, -this.b.R[1].e());
                        h.b(aVar2, aVar, -bVar.g);
                        return;
                    }
                    return;
                }
                if ((lo1Var7 instanceof si4) || lo1Var7.V == null || lo1Var7.k(ConstraintAnchor$Type.CENTER).f != null) {
                    return;
                }
                lo1 lo1Var9 = this.b;
                h.b(aVar2, lo1Var9.V.d.f176h, lo1Var9.v());
                h.b(aVar, aVar2, bVar.g);
                return;
            }
        }
        if (this.d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            lo1 lo1Var10 = this.b;
            int i2 = lo1Var10.r;
            if (i2 == 2) {
                lo1 lo1Var11 = lo1Var10.V;
                if (lo1Var11 != null) {
                    b bVar2 = lo1Var11.e.e;
                    arrayList2.add(bVar2);
                    bVar2.k.add(bVar);
                    bVar.b = true;
                    arrayList.add(aVar2);
                    arrayList.add(aVar);
                }
            } else if (i2 == 3) {
                if (lo1Var10.s == 3) {
                    aVar2.a = this;
                    aVar.a = this;
                    g gVar = lo1Var10.e;
                    gVar.f176h.a = this;
                    gVar.f177i.a = this;
                    bVar.a = this;
                    if (lo1Var10.C()) {
                        arrayList2.add(this.b.e.e);
                        this.b.e.e.k.add(bVar);
                        g gVar2 = this.b.e;
                        gVar2.e.a = this;
                        arrayList2.add(gVar2.f176h);
                        arrayList2.add(this.b.e.f177i);
                        this.b.e.f176h.k.add(bVar);
                        this.b.e.f177i.k.add(bVar);
                    } else {
                        boolean zB2 = this.b.B();
                        lo1 lo1Var12 = this.b;
                        if (zB2) {
                            lo1Var12.e.e.l.add(bVar);
                            arrayList.add(this.b.e.e);
                        } else {
                            lo1Var12.e.e.l.add(bVar);
                        }
                    }
                } else {
                    b bVar3 = lo1Var10.e.e;
                    arrayList2.add(bVar3);
                    bVar3.k.add(bVar);
                    this.b.e.f176h.k.add(bVar);
                    this.b.e.f177i.k.add(bVar);
                    bVar.b = true;
                    arrayList.add(aVar2);
                    arrayList.add(aVar);
                    aVar2.l.add(bVar);
                    aVar.l.add(bVar);
                }
            }
        }
        lo1 lo1Var13 = this.b;
        tn1[] tn1VarArr2 = lo1Var13.R;
        tn1 tn1Var4 = tn1VarArr2[0];
        tn1 tn1Var5 = tn1Var4.f;
        if (tn1Var5 != null && tn1VarArr2[1].f != null) {
            boolean zB3 = lo1Var13.B();
            lo1 lo1Var14 = this.b;
            if (zB3) {
                aVar2.f = lo1Var14.R[0].e();
                aVar.f = -this.b.R[1].e();
                return;
            }
            a aVarH5 = h.h(lo1Var14.R[0]);
            a aVarH6 = h.h(this.b.R[1]);
            if (aVarH5 != null) {
                aVarH5.b(this);
            }
            if (aVarH6 != null) {
                aVarH6.b(this);
            }
            this.j = WidgetRun$RunType.CENTER;
            return;
        }
        if (tn1Var5 != null) {
            a aVarH7 = h.h(tn1Var4);
            if (aVarH7 != null) {
                h.b(aVar2, aVarH7, this.b.R[0].e());
                c(aVar, aVar2, 1, bVar);
                return;
            }
            return;
        }
        tn1 tn1Var6 = tn1VarArr2[1];
        if (tn1Var6.f != null) {
            a aVarH8 = h.h(tn1Var6);
            if (aVarH8 != null) {
                h.b(aVar, aVarH8, -this.b.R[1].e());
                c(aVar2, aVar, -1, bVar);
                return;
            }
            return;
        }
        if ((lo1Var13 instanceof si4) || (lo1Var3 = lo1Var13.V) == null) {
            return;
        }
        h.b(aVar2, lo1Var3.d.f176h, lo1Var13.v());
        c(aVar, aVar2, 1, bVar);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.h
    public final void e() {
        a aVar = this.f176h;
        if (aVar.j) {
            this.b.a0 = aVar.g;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.h
    public final void f() {
        this.c = null;
        this.f176h.c();
        this.f177i.c();
        this.e.c();
        this.g = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.h
    public final boolean k() {
        return this.d != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT || this.b.r == 0;
    }

    public final void n() {
        this.g = false;
        a aVar = this.f176h;
        aVar.c();
        aVar.j = false;
        a aVar2 = this.f177i;
        aVar2.c();
        aVar2.j = false;
        this.e.j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.b.k0;
    }
}
