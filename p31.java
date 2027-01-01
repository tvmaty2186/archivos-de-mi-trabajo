package defpackage;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.core.widgets.analyzer.a;
import androidx.constraintlayout.core.widgets.analyzer.b;
import androidx.constraintlayout.core.widgets.analyzer.h;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class p31 extends h {
    public final ArrayList k;
    public int l;

    public p31(lo1 lo1Var, int i2) {
        lo1 lo1Var2;
        super(lo1Var);
        ArrayList arrayList = new ArrayList();
        this.k = arrayList;
        this.f = i2;
        lo1 lo1Var3 = this.b;
        lo1 lo1VarQ = lo1Var3.q(i2);
        while (true) {
            lo1Var2 = lo1Var3;
            lo1Var3 = lo1VarQ;
            if (lo1Var3 == null) {
                break;
            } else {
                lo1VarQ = lo1Var3.q(this.f);
            }
        }
        this.b = lo1Var2;
        int i3 = this.f;
        arrayList.add(i3 == 0 ? lo1Var2.d : i3 == 1 ? lo1Var2.e : null);
        lo1 lo1VarP = lo1Var2.p(this.f);
        while (lo1VarP != null) {
            int i4 = this.f;
            arrayList.add(i4 == 0 ? lo1VarP.d : i4 == 1 ? lo1VarP.e : null);
            lo1VarP = lo1VarP.p(this.f);
        }
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            h hVar = (h) obj;
            int i6 = this.f;
            if (i6 == 0) {
                hVar.b.b = this;
            } else if (i6 == 1) {
                hVar.b.c = this;
            }
        }
        if (this.f == 0 && ((mo1) this.b.V).z0 && arrayList.size() > 1) {
            this.b = ((h) yz0.e(1, arrayList)).b;
        }
        int i7 = this.f;
        lo1 lo1Var4 = this.b;
        this.l = i7 == 0 ? lo1Var4.l0 : lo1Var4.m0;
    }

    /* JADX WARN: Code duplicated, block: B:293:0x00ea A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00de  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e2 A[ADDED_TO_REGION] */
    @Override // defpackage.bf2
    public final void a(bf2 bf2Var) {
        int i2;
        int i3;
        boolean z;
        float f;
        float f2;
        int i4;
        int i5;
        int i6;
        int i7;
        float f3;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        float f4;
        a aVar = this.f176h;
        if (aVar.j) {
            a aVar2 = this.f177i;
            if (aVar2.j) {
                lo1 lo1Var = this.b.V;
                boolean z2 = lo1Var instanceof mo1 ? ((mo1) lo1Var).z0 : false;
                int i13 = aVar2.g - aVar.g;
                ArrayList arrayList = this.k;
                int size = arrayList.size();
                int i14 = 0;
                while (true) {
                    i2 = -1;
                    i3 = 8;
                    if (i14 >= size) {
                        i14 = -1;
                        break;
                    } else if (((h) arrayList.get(i14)).b.i0 != 8) {
                        break;
                    } else {
                        i14++;
                    }
                }
                int i15 = size - 1;
                for (int i16 = i15; i16 >= 0; i16--) {
                    if (((h) arrayList.get(i16)).b.i0 != 8) {
                        i2 = i16;
                        break;
                    }
                }
                int i17 = 0;
                while (true) {
                    if (i17 >= 2) {
                        z = z2;
                        f = 0.0f;
                        f2 = 0.0f;
                        i4 = 0;
                        i5 = 0;
                        i6 = 0;
                        break;
                    }
                    f = 0.0f;
                    i5 = 0;
                    int i18 = 0;
                    int i19 = 0;
                    int i20 = 0;
                    f2 = 0.0f;
                    while (i18 < size) {
                        h hVar = (h) arrayList.get(i18);
                        lo1 lo1Var2 = hVar.b;
                        boolean z3 = z2;
                        if (lo1Var2.i0 != i3) {
                            i20++;
                            if (i18 > 0 && i18 >= i14) {
                                i5 += hVar.f176h.f;
                            }
                            b bVar = hVar.e;
                            int i21 = bVar.g;
                            int i22 = i5;
                            boolean z4 = hVar.d != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                            if (z4) {
                                int i23 = this.f;
                                if (i23 == 0 && !lo1Var2.d.e.j) {
                                    return;
                                }
                                if (i23 == 1 && !lo1Var2.e.e.j) {
                                    return;
                                }
                            } else {
                                if (hVar.a == 1 && i17 == 0) {
                                    i12 = bVar.m;
                                    i19++;
                                } else {
                                    if (bVar.j) {
                                        i12 = i21;
                                    }
                                    if (z4) {
                                        i5 = i22 + i12;
                                    } else {
                                        i19++;
                                        f4 = lo1Var2.n0[this.f];
                                        if (f4 >= 0.0f) {
                                            f2 += f4;
                                        }
                                        i5 = i22;
                                    }
                                    if (i18 >= i15 && i18 < i2) {
                                        i5 += -hVar.f177i.f;
                                    }
                                }
                                z4 = true;
                                if (z4) {
                                    i19++;
                                    f4 = lo1Var2.n0[this.f];
                                    if (f4 >= 0.0f) {
                                        f2 += f4;
                                    }
                                    i5 = i22;
                                } else {
                                    i5 = i22 + i12;
                                }
                                if (i18 >= i15) {
                                }
                            }
                            i12 = i21;
                            if (z4) {
                                i19++;
                                f4 = lo1Var2.n0[this.f];
                                if (f4 >= 0.0f) {
                                    f2 += f4;
                                }
                                i5 = i22;
                            } else {
                                i5 = i22 + i12;
                            }
                            if (i18 >= i15) {
                            }
                        }
                        i18++;
                        z2 = z3;
                        i3 = 8;
                    }
                    z = z2;
                    if (i5 < i13 || i19 == 0) {
                        i4 = i19;
                        i6 = i20;
                        break;
                    } else {
                        i17++;
                        z2 = z;
                        i3 = 8;
                    }
                }
                int i24 = aVar.g;
                if (z) {
                    i24 = aVar2.g;
                }
                float f5 = 0.5f;
                if (i5 > i13) {
                    i24 = z ? i24 + ((int) (((i5 - i13) / 2.0f) + 0.5f)) : i24 - ((int) (((i5 - i13) / 2.0f) + 0.5f));
                }
                if (i4 > 0) {
                    float f6 = i13 - i5;
                    int i25 = (int) ((f6 / i4) + 0.5f);
                    int i26 = 0;
                    int i27 = 0;
                    while (i26 < size) {
                        float f7 = f5;
                        h hVar2 = (h) arrayList.get(i26);
                        int i28 = i24;
                        lo1 lo1Var3 = hVar2.b;
                        int i29 = i4;
                        b bVar2 = hVar2.e;
                        int i30 = i5;
                        float f8 = f6;
                        if (lo1Var3.i0 != 8 && hVar2.d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && !bVar2.j) {
                            int i31 = f2 > f ? (int) (((lo1Var3.n0[this.f] * f8) / f2) + f7) : i25;
                            if (this.f == 0) {
                                i10 = lo1Var3.v;
                                i11 = lo1Var3.u;
                            } else {
                                i10 = lo1Var3.y;
                                i11 = lo1Var3.x;
                            }
                            int iMax = Math.max(i11, hVar2.a == 1 ? Math.min(i31, bVar2.m) : i31);
                            if (i10 > 0) {
                                iMax = Math.min(i10, iMax);
                            }
                            if (iMax != i31) {
                                i27++;
                                i31 = iMax;
                            }
                            bVar2.d(i31);
                        }
                        i26++;
                        i24 = i28;
                        f5 = f7;
                        i4 = i29;
                        i5 = i30;
                        f6 = f8;
                        i25 = i25;
                    }
                    i7 = i24;
                    f3 = f5;
                    int i32 = i4;
                    int i33 = i5;
                    if (i27 > 0) {
                        i4 = i32 - i27;
                        i5 = 0;
                        for (int i34 = 0; i34 < size; i34++) {
                            h hVar3 = (h) arrayList.get(i34);
                            if (hVar3.b.i0 != 8) {
                                if (i34 > 0 && i34 >= i14) {
                                    i5 += hVar3.f176h.f;
                                }
                                i5 += hVar3.e.g;
                                if (i34 < i15 && i34 < i2) {
                                    i5 += -hVar3.f177i.f;
                                }
                            }
                        }
                    } else {
                        i4 = i32;
                        i5 = i33;
                    }
                    i9 = 2;
                    if (this.l == 2 && i27 == 0) {
                        i8 = 0;
                        this.l = 0;
                    } else {
                        i8 = 0;
                    }
                } else {
                    i7 = i24;
                    f3 = 0.5f;
                    i8 = 0;
                    i9 = 2;
                }
                if (i5 > i13) {
                    this.l = i9;
                }
                if (i6 > 0 && i4 == 0 && i14 == i2) {
                    this.l = i9;
                }
                int i35 = this.l;
                if (i35 == 1) {
                    int i36 = i6 > 1 ? (i13 - i5) / (i6 - 1) : i6 == 1 ? (i13 - i5) / 2 : i8;
                    if (i4 > 0) {
                        i36 = i8;
                    }
                    int i37 = i7;
                    for (int i38 = i8; i38 < size; i38++) {
                        h hVar4 = (h) arrayList.get(z ? size - (i38 + 1) : i38);
                        lo1 lo1Var4 = hVar4.b;
                        a aVar3 = hVar4.f177i;
                        a aVar4 = hVar4.f176h;
                        if (lo1Var4.i0 == 8) {
                            aVar4.d(i37);
                            aVar3.d(i37);
                        } else {
                            if (i38 > 0) {
                                i37 = z ? i37 - i36 : i37 + i36;
                            }
                            if (i38 > 0 && i38 >= i14) {
                                i37 = z ? i37 - aVar4.f : i37 + aVar4.f;
                            }
                            if (z) {
                                aVar3.d(i37);
                            } else {
                                aVar4.d(i37);
                            }
                            b bVar3 = hVar4.e;
                            int i39 = bVar3.g;
                            if (hVar4.d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && hVar4.a == 1) {
                                i39 = bVar3.m;
                            }
                            i37 = z ? i37 - i39 : i37 + i39;
                            if (z) {
                                aVar4.d(i37);
                            } else {
                                aVar3.d(i37);
                            }
                            hVar4.g = true;
                            if (i38 < i15 && i38 < i2) {
                                i37 = z ? i37 - (-aVar3.f) : i37 + (-aVar3.f);
                            }
                        }
                    }
                    return;
                }
                if (i35 == 0) {
                    int i40 = (i13 - i5) / (i6 + 1);
                    if (i4 > 0) {
                        i40 = i8;
                    }
                    int i41 = i7;
                    for (int i42 = i8; i42 < size; i42++) {
                        h hVar5 = (h) arrayList.get(z ? size - (i42 + 1) : i42);
                        lo1 lo1Var5 = hVar5.b;
                        a aVar5 = hVar5.f177i;
                        a aVar6 = hVar5.f176h;
                        if (lo1Var5.i0 == 8) {
                            aVar6.d(i41);
                            aVar5.d(i41);
                        } else {
                            int i43 = z ? i41 - i40 : i41 + i40;
                            if (i42 > 0 && i42 >= i14) {
                                i43 = z ? i43 - aVar6.f : i43 + aVar6.f;
                            }
                            if (z) {
                                aVar5.d(i43);
                            } else {
                                aVar6.d(i43);
                            }
                            b bVar4 = hVar5.e;
                            int iMin = bVar4.g;
                            if (hVar5.d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && hVar5.a == 1) {
                                iMin = Math.min(iMin, bVar4.m);
                            }
                            i41 = z ? i43 - iMin : i43 + iMin;
                            if (z) {
                                aVar6.d(i41);
                            } else {
                                aVar5.d(i41);
                            }
                            if (i42 < i15 && i42 < i2) {
                                i41 = z ? i41 - (-aVar5.f) : i41 + (-aVar5.f);
                            }
                        }
                    }
                    return;
                }
                if (i35 == 2) {
                    int i44 = this.f;
                    lo1 lo1Var6 = this.b;
                    float f9 = i44 == 0 ? lo1Var6.f0 : lo1Var6.g0;
                    if (z) {
                        f9 = 1.0f - f9;
                    }
                    int i45 = (int) (((i13 - i5) * f9) + f3);
                    if (i45 < 0 || i4 > 0) {
                        i45 = i8;
                    }
                    int i46 = z ? i7 - i45 : i7 + i45;
                    for (int i47 = i8; i47 < size; i47++) {
                        h hVar6 = (h) arrayList.get(z ? size - (i47 + 1) : i47);
                        lo1 lo1Var7 = hVar6.b;
                        a aVar7 = hVar6.f177i;
                        a aVar8 = hVar6.f176h;
                        if (lo1Var7.i0 == 8) {
                            aVar8.d(i46);
                            aVar7.d(i46);
                        } else {
                            if (i47 > 0 && i47 >= i14) {
                                i46 = z ? i46 - aVar8.f : i46 + aVar8.f;
                            }
                            if (z) {
                                aVar7.d(i46);
                            } else {
                                aVar8.d(i46);
                            }
                            b bVar5 = hVar6.e;
                            int i48 = bVar5.g;
                            if (hVar6.d == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && hVar6.a == 1) {
                                i48 = bVar5.m;
                            }
                            i46 = z ? i46 - i48 : i46 + i48;
                            if (z) {
                                aVar8.d(i46);
                            } else {
                                aVar7.d(i46);
                            }
                            if (i47 < i15 && i47 < i2) {
                                i46 = z ? i46 - (-aVar7.f) : i46 + (-aVar7.f);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.h
    public final void d() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((h) obj).d();
        }
        int size2 = arrayList.size();
        if (size2 < 1) {
            return;
        }
        lo1 lo1Var = ((h) arrayList.get(0)).b;
        lo1 lo1Var2 = ((h) arrayList.get(size2 - 1)).b;
        int i3 = this.f;
        a aVar = this.f177i;
        a aVar2 = this.f176h;
        if (i3 == 0) {
            tn1 tn1Var = lo1Var.J;
            tn1 tn1Var2 = lo1Var2.L;
            a aVarI = h.i(tn1Var, 0);
            int iE = tn1Var.e();
            lo1 lo1VarM = m();
            if (lo1VarM != null) {
                iE = lo1VarM.J.e();
            }
            if (aVarI != null) {
                h.b(aVar2, aVarI, iE);
            }
            a aVarI2 = h.i(tn1Var2, 0);
            int iE2 = tn1Var2.e();
            lo1 lo1VarN = n();
            if (lo1VarN != null) {
                iE2 = lo1VarN.L.e();
            }
            if (aVarI2 != null) {
                h.b(aVar, aVarI2, -iE2);
            }
        } else {
            tn1 tn1Var3 = lo1Var.K;
            tn1 tn1Var4 = lo1Var2.M;
            a aVarI3 = h.i(tn1Var3, 1);
            int iE3 = tn1Var3.e();
            lo1 lo1VarM2 = m();
            if (lo1VarM2 != null) {
                iE3 = lo1VarM2.K.e();
            }
            if (aVarI3 != null) {
                h.b(aVar2, aVarI3, iE3);
            }
            a aVarI4 = h.i(tn1Var4, 1);
            int iE4 = tn1Var4.e();
            lo1 lo1VarN2 = n();
            if (lo1VarN2 != null) {
                iE4 = lo1VarN2.M.e();
            }
            if (aVarI4 != null) {
                h.b(aVar, aVarI4, -iE4);
            }
        }
        aVar2.a = this;
        aVar.a = this;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.h
    public final void e() {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((h) arrayList.get(i2)).e();
            i2++;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.h
    public final void f() {
        this.c = null;
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((h) obj).f();
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.h
    public final long j() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        long j = 0;
        for (int i2 = 0; i2 < size; i2++) {
            h hVar = (h) arrayList.get(i2);
            j = ((long) hVar.f177i.f) + hVar.j() + j + ((long) hVar.f176h.f);
        }
        return j;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.h
    public final boolean k() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (!((h) arrayList.get(i2)).k()) {
                return false;
            }
        }
        return true;
    }

    public final lo1 m() {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i2 >= arrayList.size()) {
                return null;
            }
            lo1 lo1Var = ((h) arrayList.get(i2)).b;
            if (lo1Var.i0 != 8) {
                return lo1Var;
            }
            i2++;
        }
    }

    public final lo1 n() {
        ArrayList arrayList = this.k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            lo1 lo1Var = ((h) arrayList.get(size)).b;
            if (lo1Var.i0 != 8) {
                return lo1Var;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f == 0 ? "horizontal : " : "vertical : ");
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            sb.append("<");
            sb.append((h) obj);
            sb.append("> ");
        }
        return sb.toString();
    }
}
