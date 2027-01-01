package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import defpackage.bf2;
import defpackage.lo1;
import defpackage.si4;
import defpackage.tn1;
import defpackage.uh0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends h {
    public final a k;
    public uh0 l;

    public g(lo1 lo1Var) {
        super(lo1Var);
        a aVar = new a(this);
        this.k = aVar;
        this.l = null;
        this.f176h.e = DependencyNode$Type.TOP;
        this.f177i.e = DependencyNode$Type.BOTTOM;
        aVar.e = DependencyNode$Type.BASELINE;
        this.f = 1;
    }

    @Override // defpackage.bf2
    public final void a(bf2 bf2Var) {
        float f;
        float f2;
        float f3;
        int i2;
        if (f.a[this.j.ordinal()] == 3) {
            lo1 lo1Var = this.b;
            l(lo1Var.K, lo1Var.M, 1);
            return;
        }
        b bVar = this.e;
        if (bVar.c && !bVar.j && this.d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            lo1 lo1Var2 = this.b;
            int i3 = lo1Var2.s;
            if (i3 == 2) {
                lo1 lo1Var3 = lo1Var2.V;
                if (lo1Var3 != null) {
                    b bVar2 = lo1Var3.e.e;
                    if (bVar2.j) {
                        bVar.d((int) ((bVar2.g * lo1Var2.z) + 0.5f));
                    }
                }
            } else if (i3 == 3) {
                b bVar3 = lo1Var2.d.e;
                if (bVar3.j) {
                    int i4 = lo1Var2.Z;
                    if (i4 != -1) {
                        if (i4 == 0) {
                            f3 = bVar3.g * lo1Var2.Y;
                            i2 = (int) (f3 + 0.5f);
                        } else if (i4 != 1) {
                            i2 = 0;
                        } else {
                            f = bVar3.g;
                            f2 = lo1Var2.Y;
                        }
                        bVar.d(i2);
                    } else {
                        f = bVar3.g;
                        f2 = lo1Var2.Y;
                    }
                    f3 = f / f2;
                    i2 = (int) (f3 + 0.5f);
                    bVar.d(i2);
                }
            }
        }
        a aVar = this.f176h;
        boolean z = aVar.c;
        ArrayList arrayList = aVar.l;
        if (z) {
            a aVar2 = this.f177i;
            boolean z2 = aVar2.c;
            ArrayList arrayList2 = aVar2.l;
            if (z2) {
                if (aVar.j && aVar2.j && bVar.j) {
                    return;
                }
                if (!bVar.j && this.d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                    lo1 lo1Var4 = this.b;
                    if (lo1Var4.r == 0 && !lo1Var4.C()) {
                        a aVar3 = (a) arrayList.get(0);
                        a aVar4 = (a) arrayList2.get(0);
                        int i5 = aVar3.g + aVar.f;
                        int i6 = aVar4.g + aVar2.f;
                        aVar.d(i5);
                        aVar2.d(i6);
                        bVar.d(i6 - i5);
                        return;
                    }
                }
                if (!bVar.j && this.d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && this.a == 1 && arrayList.size() > 0 && arrayList2.size() > 0) {
                    a aVar5 = (a) arrayList.get(0);
                    int i7 = (((a) arrayList2.get(0)).g + aVar2.f) - (aVar5.g + aVar.f);
                    int i8 = bVar.m;
                    if (i7 < i8) {
                        bVar.d(i7);
                    } else {
                        bVar.d(i8);
                    }
                }
                if (bVar.j && arrayList.size() > 0 && arrayList2.size() > 0) {
                    a aVar6 = (a) arrayList.get(0);
                    a aVar7 = (a) arrayList2.get(0);
                    int i9 = aVar6.g;
                    int i10 = aVar.f + i9;
                    int i11 = aVar7.g;
                    int i12 = aVar2.f + i11;
                    float f4 = this.b.g0;
                    if (aVar6 == aVar7) {
                        f4 = 0.5f;
                    } else {
                        i9 = i10;
                        i11 = i12;
                    }
                    aVar.d((int) ((((i11 - i9) - bVar.g) * f4) + i9 + 0.5f));
                    aVar2.d(aVar.g + bVar.g);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.h
    public final void d() {
        lo1 lo1Var;
        lo1 lo1Var2;
        lo1 lo1Var3;
        lo1 lo1Var4;
        lo1 lo1Var5 = this.b;
        boolean z = lo1Var5.a;
        b bVar = this.e;
        if (z) {
            bVar.d(lo1Var5.o());
        }
        boolean z2 = bVar.j;
        ArrayList arrayList = bVar.k;
        ArrayList arrayList2 = bVar.l;
        a aVar = this.f177i;
        a aVar2 = this.f176h;
        if (!z2) {
            lo1 lo1Var6 = this.b;
            this.d = lo1Var6.U[1];
            if (lo1Var6.E) {
                this.l = new uh0(this);
            }
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = this.d;
            if (constraintWidget$DimensionBehaviour != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                if (constraintWidget$DimensionBehaviour == ConstraintWidget$DimensionBehaviour.MATCH_PARENT && (lo1Var4 = this.b.V) != null && lo1Var4.U[1] == ConstraintWidget$DimensionBehaviour.FIXED) {
                    int iO = (lo1Var4.o() - this.b.K.e()) - this.b.M.e();
                    h.b(aVar2, lo1Var4.e.f176h, this.b.K.e());
                    h.b(aVar, lo1Var4.e.f177i, -this.b.M.e());
                    bVar.d(iO);
                    return;
                }
                if (constraintWidget$DimensionBehaviour == ConstraintWidget$DimensionBehaviour.FIXED) {
                    bVar.d(this.b.o());
                }
            }
        } else if (this.d == ConstraintWidget$DimensionBehaviour.MATCH_PARENT && (lo1Var2 = (lo1Var = this.b).V) != null && lo1Var2.U[1] == ConstraintWidget$DimensionBehaviour.FIXED) {
            h.b(aVar2, lo1Var2.e.f176h, lo1Var.K.e());
            h.b(aVar, lo1Var2.e.f177i, -this.b.M.e());
            return;
        }
        boolean z3 = bVar.j;
        a aVar3 = this.k;
        if (z3) {
            lo1 lo1Var7 = this.b;
            if (lo1Var7.a) {
                tn1[] tn1VarArr = lo1Var7.R;
                tn1 tn1Var = tn1VarArr[2];
                tn1 tn1Var2 = tn1Var.f;
                if (tn1Var2 != null && tn1VarArr[3].f != null) {
                    boolean zC = lo1Var7.C();
                    lo1 lo1Var8 = this.b;
                    if (zC) {
                        aVar2.f = lo1Var8.R[2].e();
                        aVar.f = -this.b.R[3].e();
                    } else {
                        a aVarH = h.h(lo1Var8.R[2]);
                        if (aVarH != null) {
                            h.b(aVar2, aVarH, this.b.R[2].e());
                        }
                        a aVarH2 = h.h(this.b.R[3]);
                        if (aVarH2 != null) {
                            h.b(aVar, aVarH2, -this.b.R[3].e());
                        }
                        aVar2.b = true;
                        aVar.b = true;
                    }
                    lo1 lo1Var9 = this.b;
                    if (lo1Var9.E) {
                        h.b(aVar3, aVar2, lo1Var9.c0);
                        return;
                    }
                    return;
                }
                if (tn1Var2 != null) {
                    a aVarH3 = h.h(tn1Var);
                    if (aVarH3 != null) {
                        h.b(aVar2, aVarH3, this.b.R[2].e());
                        h.b(aVar, aVar2, bVar.g);
                        lo1 lo1Var10 = this.b;
                        if (lo1Var10.E) {
                            h.b(aVar3, aVar2, lo1Var10.c0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                tn1 tn1Var3 = tn1VarArr[3];
                if (tn1Var3.f != null) {
                    a aVarH4 = h.h(tn1Var3);
                    if (aVarH4 != null) {
                        h.b(aVar, aVarH4, -this.b.R[3].e());
                        h.b(aVar2, aVar, -bVar.g);
                    }
                    lo1 lo1Var11 = this.b;
                    if (lo1Var11.E) {
                        h.b(aVar3, aVar2, lo1Var11.c0);
                        return;
                    }
                    return;
                }
                tn1 tn1Var4 = tn1VarArr[4];
                if (tn1Var4.f != null) {
                    a aVarH5 = h.h(tn1Var4);
                    if (aVarH5 != null) {
                        h.b(aVar3, aVarH5, 0);
                        h.b(aVar2, aVar3, -this.b.c0);
                        h.b(aVar, aVar2, bVar.g);
                        return;
                    }
                    return;
                }
                if ((lo1Var7 instanceof si4) || lo1Var7.V == null || lo1Var7.k(ConstraintAnchor$Type.CENTER).f != null) {
                    return;
                }
                lo1 lo1Var12 = this.b;
                h.b(aVar2, lo1Var12.V.e.f176h, lo1Var12.w());
                h.b(aVar, aVar2, bVar.g);
                lo1 lo1Var13 = this.b;
                if (lo1Var13.E) {
                    h.b(aVar3, aVar2, lo1Var13.c0);
                    return;
                }
                return;
            }
        }
        if (z3 || this.d != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            bVar.b(this);
        } else {
            lo1 lo1Var14 = this.b;
            int i2 = lo1Var14.s;
            if (i2 == 2) {
                lo1 lo1Var15 = lo1Var14.V;
                if (lo1Var15 != null) {
                    b bVar2 = lo1Var15.e.e;
                    arrayList2.add(bVar2);
                    bVar2.k.add(bVar);
                    bVar.b = true;
                    arrayList.add(aVar2);
                    arrayList.add(aVar);
                }
            } else if (i2 == 3 && !lo1Var14.C()) {
                lo1 lo1Var16 = this.b;
                if (lo1Var16.r != 3) {
                    b bVar3 = lo1Var16.d.e;
                    arrayList2.add(bVar3);
                    bVar3.k.add(bVar);
                    bVar.b = true;
                    arrayList.add(aVar2);
                    arrayList.add(aVar);
                }
            }
        }
        lo1 lo1Var17 = this.b;
        tn1[] tn1VarArr2 = lo1Var17.R;
        tn1 tn1Var5 = tn1VarArr2[2];
        tn1 tn1Var6 = tn1Var5.f;
        if (tn1Var6 != null && tn1VarArr2[3].f != null) {
            boolean zC2 = lo1Var17.C();
            lo1 lo1Var18 = this.b;
            if (zC2) {
                aVar2.f = lo1Var18.R[2].e();
                aVar.f = -this.b.R[3].e();
            } else {
                a aVarH6 = h.h(lo1Var18.R[2]);
                a aVarH7 = h.h(this.b.R[3]);
                if (aVarH6 != null) {
                    aVarH6.b(this);
                }
                if (aVarH7 != null) {
                    aVarH7.b(this);
                }
                this.j = WidgetRun$RunType.CENTER;
            }
            if (this.b.E) {
                c(aVar3, aVar2, 1, this.l);
            }
        } else if (tn1Var6 != null) {
            a aVarH8 = h.h(tn1Var5);
            if (aVarH8 != null) {
                h.b(aVar2, aVarH8, this.b.R[2].e());
                c(aVar, aVar2, 1, bVar);
                if (this.b.E) {
                    c(aVar3, aVar2, 1, this.l);
                }
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = this.d;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3) {
                    lo1 lo1Var19 = this.b;
                    if (lo1Var19.Y > 0.0f) {
                        e eVar = lo1Var19.d;
                        if (eVar.d == constraintWidget$DimensionBehaviour3) {
                            eVar.e.k.add(bVar);
                            arrayList2.add(this.b.d.e);
                            bVar.a = this;
                        }
                    }
                }
            }
        } else {
            tn1 tn1Var7 = tn1VarArr2[3];
            if (tn1Var7.f != null) {
                a aVarH9 = h.h(tn1Var7);
                if (aVarH9 != null) {
                    h.b(aVar, aVarH9, -this.b.R[3].e());
                    c(aVar2, aVar, -1, bVar);
                    if (this.b.E) {
                        c(aVar3, aVar2, 1, this.l);
                    }
                }
            } else {
                tn1 tn1Var8 = tn1VarArr2[4];
                if (tn1Var8.f != null) {
                    a aVarH10 = h.h(tn1Var8);
                    if (aVarH10 != null) {
                        h.b(aVar3, aVarH10, 0);
                        c(aVar2, aVar3, -1, this.l);
                        c(aVar, aVar2, 1, bVar);
                    }
                } else if (!(lo1Var17 instanceof si4) && (lo1Var3 = lo1Var17.V) != null) {
                    h.b(aVar2, lo1Var3.e.f176h, lo1Var17.w());
                    c(aVar, aVar2, 1, bVar);
                    if (this.b.E) {
                        c(aVar3, aVar2, 1, this.l);
                    }
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = this.d;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                        lo1 lo1Var20 = this.b;
                        if (lo1Var20.Y > 0.0f) {
                            e eVar2 = lo1Var20.d;
                            if (eVar2.d == constraintWidget$DimensionBehaviour5) {
                                eVar2.e.k.add(bVar);
                                arrayList2.add(this.b.d.e);
                                bVar.a = this;
                            }
                        }
                    }
                }
            }
        }
        if (arrayList2.size() == 0) {
            bVar.c = true;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.h
    public final void e() {
        a aVar = this.f176h;
        if (aVar.j) {
            this.b.b0 = aVar.g;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.h
    public final void f() {
        this.c = null;
        this.f176h.c();
        this.f177i.c();
        this.k.c();
        this.e.c();
        this.g = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.h
    public final boolean k() {
        return this.d != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT || this.b.s == 0;
    }

    public final void m() {
        this.g = false;
        a aVar = this.f176h;
        aVar.c();
        aVar.j = false;
        a aVar2 = this.f177i;
        aVar2.c();
        aVar2.j = false;
        a aVar3 = this.k;
        aVar3.c();
        aVar3.j = false;
        this.e.j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.b.k0;
    }
}
