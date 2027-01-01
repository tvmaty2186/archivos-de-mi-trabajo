package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import defpackage.bf2;
import defpackage.bsb;
import defpackage.d29;
import defpackage.lo1;
import defpackage.tn1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class h implements bf2 {
    public int a;
    public lo1 b;
    public d29 c;
    public ConstraintWidget$DimensionBehaviour d;
    public final b e = new b(this);
    public int f = 0;
    public boolean g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f176h = new a(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f177i = new a(this);
    public WidgetRun$RunType j = WidgetRun$RunType.NONE;

    public h(lo1 lo1Var) {
        this.b = lo1Var;
    }

    public static void b(a aVar, a aVar2, int i2) {
        aVar.l.add(aVar2);
        aVar.f = i2;
        aVar2.k.add(aVar);
    }

    public static a h(tn1 tn1Var) {
        tn1 tn1Var2 = tn1Var.f;
        if (tn1Var2 == null) {
            return null;
        }
        lo1 lo1Var = tn1Var2.d;
        int i2 = bsb.a[tn1Var2.e.ordinal()];
        if (i2 == 1) {
            return lo1Var.d.f176h;
        }
        if (i2 == 2) {
            return lo1Var.d.f177i;
        }
        if (i2 == 3) {
            return lo1Var.e.f176h;
        }
        if (i2 == 4) {
            return lo1Var.e.k;
        }
        if (i2 != 5) {
            return null;
        }
        return lo1Var.e.f177i;
    }

    public static a i(tn1 tn1Var, int i2) {
        tn1 tn1Var2 = tn1Var.f;
        if (tn1Var2 == null) {
            return null;
        }
        lo1 lo1Var = tn1Var2.d;
        h hVar = i2 == 0 ? lo1Var.d : lo1Var.e;
        int i3 = bsb.a[tn1Var2.e.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 5) {
                        return null;
                    }
                }
            }
            return hVar.f177i;
        }
        return hVar.f176h;
    }

    public final void c(a aVar, a aVar2, int i2, b bVar) {
        aVar.l.add(aVar2);
        aVar.l.add(this.e);
        aVar.f174h = i2;
        aVar.f175i = bVar;
        aVar2.k.add(aVar);
        bVar.k.add(aVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i2, int i3) {
        lo1 lo1Var = this.b;
        if (i3 == 0) {
            int i4 = lo1Var.v;
            int iMax = Math.max(lo1Var.u, i2);
            if (i4 > 0) {
                iMax = Math.min(i4, i2);
            }
            if (iMax != i2) {
                return iMax;
            }
        } else {
            int i5 = lo1Var.y;
            int iMax2 = Math.max(lo1Var.x, i2);
            if (i5 > 0) {
                iMax2 = Math.min(i5, i2);
            }
            if (iMax2 != i2) {
                return iMax2;
            }
        }
        return i2;
    }

    public long j() {
        b bVar = this.e;
        if (bVar.j) {
            return bVar.g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Code duplicated, block: B:29:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    public final void l(tn1 tn1Var, tn1 tn1Var2, int i2) {
        b bVar;
        float f;
        int i3;
        int i4;
        a aVarH = h(tn1Var);
        a aVarH2 = h(tn1Var2);
        if (aVarH.j && aVarH2.j) {
            int iE = tn1Var.e() + aVarH.g;
            int iE2 = aVarH2.g - tn1Var2.e();
            int i5 = iE2 - iE;
            b bVar2 = this.e;
            if (!bVar2.j) {
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = this.d;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2) {
                    int i6 = this.a;
                    if (i6 == 0) {
                        bVar2.d(g(i5, i2));
                    } else if (i6 == 1) {
                        bVar2.d(Math.min(g(bVar2.m, i2), i5));
                    } else if (i6 == 2) {
                        lo1 lo1Var = this.b;
                        lo1 lo1Var2 = lo1Var.V;
                        if (lo1Var2 != null) {
                            b bVar3 = (i2 == 0 ? lo1Var2.d : lo1Var2.e).e;
                            if (bVar3.j) {
                                bVar2.d(g((int) ((bVar3.g * (i2 == 0 ? lo1Var.w : lo1Var.z)) + 0.5f), i2));
                            }
                        }
                    } else if (i6 == 3) {
                        lo1 lo1Var3 = this.b;
                        h hVar = lo1Var3.d;
                        if (hVar.d == constraintWidget$DimensionBehaviour2 && hVar.a == 3) {
                            g gVar = lo1Var3.e;
                            if (gVar.d != constraintWidget$DimensionBehaviour2 || gVar.a != 3) {
                                if (i2 == 0) {
                                    hVar = lo1Var3.e;
                                }
                                bVar = hVar.e;
                                if (bVar.j) {
                                    f = lo1Var3.Y;
                                    i3 = bVar.g;
                                    if (i2 == 1) {
                                        i4 = (int) ((i3 / f) + 0.5f);
                                    } else {
                                        i4 = (int) ((f * i3) + 0.5f);
                                    }
                                    bVar2.d(i4);
                                }
                            }
                        } else {
                            if (i2 == 0) {
                                hVar = lo1Var3.e;
                            }
                            bVar = hVar.e;
                            if (bVar.j) {
                                f = lo1Var3.Y;
                                i3 = bVar.g;
                                if (i2 == 1) {
                                    i4 = (int) ((i3 / f) + 0.5f);
                                } else {
                                    i4 = (int) ((f * i3) + 0.5f);
                                }
                                bVar2.d(i4);
                            }
                        }
                    }
                }
            }
            if (bVar2.j) {
                int i7 = bVar2.g;
                a aVar = this.f177i;
                a aVar2 = this.f176h;
                if (i7 == i5) {
                    aVar2.d(iE);
                    aVar.d(iE2);
                    return;
                }
                lo1 lo1Var4 = this.b;
                float f2 = i2 == 0 ? lo1Var4.f0 : lo1Var4.g0;
                if (aVarH == aVarH2) {
                    iE = aVarH.g;
                    iE2 = aVarH2.g;
                    f2 = 0.5f;
                }
                aVar2.d((int) ((((iE2 - iE) - i7) * f2) + iE + 0.5f));
                aVar.d(aVar2.g + bVar2.g);
            }
        }
    }
}
