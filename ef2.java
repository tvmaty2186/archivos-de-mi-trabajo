package defpackage;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.core.widgets.analyzer.a;
import androidx.constraintlayout.core.widgets.analyzer.c;
import androidx.constraintlayout.core.widgets.analyzer.e;
import androidx.constraintlayout.core.widgets.analyzer.g;
import androidx.constraintlayout.core.widgets.analyzer.h;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ef2 {
    public final /* synthetic */ int a = 0;
    public boolean b;
    public boolean c;
    public Object d;
    public Object e;
    public Serializable f;
    public Serializable g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f2677h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f2678i;

    public ef2(boolean z, boolean z2, ul7 ul7Var, Long l, Long l2, Long l3, Long l4, Map map) {
        this.b = z;
        this.c = z2;
        this.d = ul7Var;
        this.e = l;
        this.f = l2;
        this.g = l3;
        this.f2677h = l4;
        this.f2678i = b.p(map);
    }

    public void a(a aVar, int i2, ArrayList arrayList, d29 d29Var) {
        h hVar = aVar.d;
        d29 d29Var2 = hVar.c;
        a aVar2 = hVar.f177i;
        a aVar3 = hVar.f176h;
        if (d29Var2 == null) {
            mo1 mo1Var = (mo1) this.d;
            if (hVar == mo1Var.d || hVar == mo1Var.e) {
                return;
            }
            if (d29Var == null) {
                d29Var = new d29();
                d29Var.a = null;
                d29Var.b = new ArrayList();
                d29Var.a = hVar;
                arrayList.add(d29Var);
            }
            hVar.c = d29Var;
            d29Var.b.add(hVar);
            ArrayList arrayList2 = aVar3.k;
            int size = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                bf2 bf2Var = (bf2) obj;
                if (bf2Var instanceof a) {
                    a((a) bf2Var, i2, arrayList, d29Var);
                }
            }
            ArrayList arrayList3 = aVar2.k;
            int size2 = arrayList3.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList3.get(i5);
                i5++;
                bf2 bf2Var2 = (bf2) obj2;
                if (bf2Var2 instanceof a) {
                    a((a) bf2Var2, i2, arrayList, d29Var);
                }
            }
            if (i2 == 1 && (hVar instanceof g)) {
                ArrayList arrayList4 = ((g) hVar).k.k;
                int size3 = arrayList4.size();
                int i6 = 0;
                while (i6 < size3) {
                    Object obj3 = arrayList4.get(i6);
                    i6++;
                    bf2 bf2Var3 = (bf2) obj3;
                    if (bf2Var3 instanceof a) {
                        a((a) bf2Var3, i2, arrayList, d29Var);
                    }
                }
            }
            ArrayList arrayList5 = aVar3.l;
            int size4 = arrayList5.size();
            int i7 = 0;
            while (i7 < size4) {
                Object obj4 = arrayList5.get(i7);
                i7++;
                a((a) obj4, i2, arrayList, d29Var);
            }
            ArrayList arrayList6 = aVar2.l;
            int size5 = arrayList6.size();
            int i8 = 0;
            while (i8 < size5) {
                Object obj5 = arrayList6.get(i8);
                i8++;
                a((a) obj5, i2, arrayList, d29Var);
            }
            if (i2 == 1 && (hVar instanceof g)) {
                ArrayList arrayList7 = ((g) hVar).k.l;
                int size6 = arrayList7.size();
                while (i3 < size6) {
                    Object obj6 = arrayList7.get(i3);
                    i3++;
                    a((a) obj6, i2, arrayList, d29Var);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0085  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    public void b(mo1 mo1Var) {
        float f;
        ArrayList arrayList;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4;
        ArrayList arrayList2 = mo1Var.u0;
        int size = arrayList2.size();
        char c = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            lo1 lo1Var = (lo1) obj;
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = lo1Var.U;
            tn1[] tn1VarArr = lo1Var.R;
            tn1 tn1Var = lo1Var.M;
            tn1 tn1Var2 = lo1Var.K;
            tn1 tn1Var3 = lo1Var.L;
            tn1 tn1Var4 = lo1Var.J;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviourArr[c];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviourArr[1];
            if (lo1Var.i0 == 8) {
                lo1Var.a = true;
            } else {
                float f2 = lo1Var.w;
                char c2 = c;
                if (f2 < 1.0f) {
                    f = 1.0f;
                    if (constraintWidget$DimensionBehaviour5 == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                        lo1Var.r = 2;
                    }
                } else {
                    f = 1.0f;
                }
                float f3 = lo1Var.z;
                if (f3 < f && constraintWidget$DimensionBehaviour6 == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                    lo1Var.s = 2;
                }
                if (lo1Var.Y > 0.0f) {
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour7 && (constraintWidget$DimensionBehaviour6 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT || constraintWidget$DimensionBehaviour6 == ConstraintWidget$DimensionBehaviour.FIXED)) {
                        lo1Var.r = 3;
                    } else {
                        int i3 = 3;
                        if (constraintWidget$DimensionBehaviour6 != constraintWidget$DimensionBehaviour7) {
                            if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour7 && constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour7) {
                                if (lo1Var.r == 0) {
                                    lo1Var.r = i3;
                                }
                                if (lo1Var.s == 0) {
                                    lo1Var.s = i3;
                                }
                            }
                        } else if (constraintWidget$DimensionBehaviour5 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT || constraintWidget$DimensionBehaviour5 == ConstraintWidget$DimensionBehaviour.FIXED) {
                            lo1Var.s = 3;
                        } else {
                            i3 = 3;
                            if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour7) {
                                if (lo1Var.r == 0) {
                                    lo1Var.r = i3;
                                }
                                if (lo1Var.s == 0) {
                                    lo1Var.s = i3;
                                }
                            }
                        }
                    }
                }
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour8 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour8) {
                    arrayList = arrayList2;
                    if (lo1Var.r == 1 && (tn1Var4.f == null || tn1Var3.f == null)) {
                        constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                    }
                } else {
                    arrayList = arrayList2;
                }
                if (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour8 && lo1Var.s == 1 && (tn1Var2.f == null || tn1Var.f == null)) {
                    constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                }
                e eVar = lo1Var.d;
                eVar.d = constraintWidget$DimensionBehaviour5;
                int i4 = lo1Var.r;
                eVar.a = i4;
                g gVar = lo1Var.e;
                gVar.d = constraintWidget$DimensionBehaviour6;
                int i5 = size;
                int i6 = lo1Var.s;
                gVar.a = i6;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour9 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                if ((constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour9 || constraintWidget$DimensionBehaviour5 == ConstraintWidget$DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour5 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) && (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour9 || constraintWidget$DimensionBehaviour6 == ConstraintWidget$DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour6 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT)) {
                    int iU = lo1Var.u();
                    if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour9) {
                        iU = (mo1Var.u() - tn1Var4.g) - tn1Var3.g;
                        constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.FIXED;
                    }
                    int iO = lo1Var.o();
                    if (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour9) {
                        iO = (mo1Var.o() - tn1Var2.g) - tn1Var.g;
                        constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.FIXED;
                    }
                    f(lo1Var, constraintWidget$DimensionBehaviour5, iU, constraintWidget$DimensionBehaviour6, iO);
                    lo1Var.d.e.d(lo1Var.u());
                    lo1Var.e.e.d(lo1Var.o());
                    lo1Var.a = true;
                } else {
                    if (constraintWidget$DimensionBehaviour5 != constraintWidget$DimensionBehaviour8 || (constraintWidget$DimensionBehaviour6 != (constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) && constraintWidget$DimensionBehaviour6 != ConstraintWidget$DimensionBehaviour.FIXED)) {
                        constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour6;
                    } else if (i4 == 3) {
                        if (constraintWidget$DimensionBehaviour6 == constraintWidget$DimensionBehaviour4) {
                            f(lo1Var, constraintWidget$DimensionBehaviour4, 0, constraintWidget$DimensionBehaviour4, 0);
                        }
                        int iO2 = lo1Var.o();
                        int i7 = (int) ((iO2 * lo1Var.Y) + 0.5f);
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour10 = ConstraintWidget$DimensionBehaviour.FIXED;
                        f(lo1Var, constraintWidget$DimensionBehaviour10, i7, constraintWidget$DimensionBehaviour10, iO2);
                        lo1Var.d.e.d(lo1Var.u());
                        lo1Var.e.e.d(lo1Var.o());
                        lo1Var.a = true;
                    } else if (i4 == 1) {
                        f(lo1Var, constraintWidget$DimensionBehaviour4, 0, constraintWidget$DimensionBehaviour6, 0);
                        lo1Var.d.e.m = lo1Var.u();
                    } else {
                        constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour6;
                        if (i4 == 2) {
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour11 = mo1Var.U[c2];
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour12 = ConstraintWidget$DimensionBehaviour.FIXED;
                            if (constraintWidget$DimensionBehaviour11 == constraintWidget$DimensionBehaviour12 || constraintWidget$DimensionBehaviour11 == constraintWidget$DimensionBehaviour9) {
                                f(lo1Var, constraintWidget$DimensionBehaviour12, (int) ((f2 * mo1Var.u()) + 0.5f), constraintWidget$DimensionBehaviour, lo1Var.o());
                                lo1Var.d.e.d(lo1Var.u());
                                lo1Var.e.e.d(lo1Var.o());
                                lo1Var.a = true;
                            }
                        } else if (tn1VarArr[c2].f == null || tn1VarArr[1].f == null) {
                            f(lo1Var, constraintWidget$DimensionBehaviour4, 0, constraintWidget$DimensionBehaviour, 0);
                            lo1Var.d.e.d(lo1Var.u());
                            lo1Var.e.e.d(lo1Var.o());
                            lo1Var.a = true;
                        }
                    }
                    if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour8 || (constraintWidget$DimensionBehaviour5 != (constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) && constraintWidget$DimensionBehaviour5 != ConstraintWidget$DimensionBehaviour.FIXED)) {
                        constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour;
                    } else if (i6 == 3) {
                        if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour3) {
                            f(lo1Var, constraintWidget$DimensionBehaviour3, 0, constraintWidget$DimensionBehaviour3, 0);
                        }
                        int iU2 = lo1Var.u();
                        float f4 = lo1Var.Y;
                        if (lo1Var.Z == -1) {
                            f4 = f / f4;
                        }
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour13 = ConstraintWidget$DimensionBehaviour.FIXED;
                        f(lo1Var, constraintWidget$DimensionBehaviour13, iU2, constraintWidget$DimensionBehaviour13, (int) ((iU2 * f4) + 0.5f));
                        lo1Var.d.e.d(lo1Var.u());
                        lo1Var.e.e.d(lo1Var.o());
                        lo1Var.a = true;
                    } else if (i6 == 1) {
                        f(lo1Var, constraintWidget$DimensionBehaviour5, 0, constraintWidget$DimensionBehaviour3, 0);
                        lo1Var.e.e.m = lo1Var.o();
                    } else {
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour14 = constraintWidget$DimensionBehaviour5;
                        if (i6 == 2) {
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour15 = mo1Var.U[1];
                            constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour;
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour16 = ConstraintWidget$DimensionBehaviour.FIXED;
                            if (constraintWidget$DimensionBehaviour15 == constraintWidget$DimensionBehaviour16 || constraintWidget$DimensionBehaviour15 == constraintWidget$DimensionBehaviour9) {
                                f(lo1Var, constraintWidget$DimensionBehaviour14, lo1Var.u(), constraintWidget$DimensionBehaviour16, (int) ((f3 * mo1Var.o()) + 0.5f));
                                lo1Var.d.e.d(lo1Var.u());
                                lo1Var.e.e.d(lo1Var.o());
                                lo1Var.a = true;
                            } else {
                                constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviour14;
                            }
                        } else {
                            constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviour14;
                            constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour;
                            if (tn1VarArr[2].f == null || tn1VarArr[3].f == null) {
                                f(lo1Var, constraintWidget$DimensionBehaviour3, 0, constraintWidget$DimensionBehaviour2, 0);
                                lo1Var.d.e.d(lo1Var.u());
                                lo1Var.e.e.d(lo1Var.o());
                                lo1Var.a = true;
                            }
                        }
                    }
                    if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour8 && constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour8) {
                        if (i4 == 1 || i6 == 1) {
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour17 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                            f(lo1Var, constraintWidget$DimensionBehaviour17, 0, constraintWidget$DimensionBehaviour17, 0);
                            lo1Var.d.e.m = lo1Var.u();
                            lo1Var.e.e.m = lo1Var.o();
                        } else if (i6 == 2 && i4 == 2) {
                            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = mo1Var.U;
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour18 = constraintWidget$DimensionBehaviourArr2[c2];
                            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour19 = ConstraintWidget$DimensionBehaviour.FIXED;
                            if (constraintWidget$DimensionBehaviour18 == constraintWidget$DimensionBehaviour19 && constraintWidget$DimensionBehaviourArr2[1] == constraintWidget$DimensionBehaviour19) {
                                f(lo1Var, constraintWidget$DimensionBehaviour19, (int) ((f2 * mo1Var.u()) + 0.5f), constraintWidget$DimensionBehaviour19, (int) ((f3 * mo1Var.o()) + 0.5f));
                                lo1Var.d.e.d(lo1Var.u());
                                lo1Var.e.e.d(lo1Var.o());
                                lo1Var.a = true;
                            }
                        }
                    }
                }
                c = c2;
                arrayList2 = arrayList;
                size = i5;
                i2 = i2;
            }
        }
    }

    public void c() {
        mo1 mo1Var = (mo1) this.d;
        ArrayList arrayList = (ArrayList) this.g;
        ArrayList arrayList2 = (ArrayList) this.f;
        arrayList2.clear();
        mo1 mo1Var2 = (mo1) this.e;
        mo1Var2.d.f();
        mo1Var2.e.f();
        arrayList2.add(mo1Var2.d);
        arrayList2.add(mo1Var2.e);
        ArrayList arrayList3 = mo1Var2.u0;
        int size = arrayList3.size();
        HashSet hashSet = null;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList3.get(i2);
            i2++;
            lo1 lo1Var = (lo1) obj;
            if (lo1Var instanceof tc4) {
                uc4 uc4Var = new uc4(lo1Var);
                lo1Var.d.f();
                lo1Var.e.f();
                uc4Var.f = ((tc4) lo1Var).y0;
                arrayList2.add(uc4Var);
            } else {
                if (lo1Var.B()) {
                    if (lo1Var.b == null) {
                        lo1Var.b = new p31(lo1Var, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(lo1Var.b);
                } else {
                    arrayList2.add(lo1Var.d);
                }
                if (lo1Var.C()) {
                    if (lo1Var.c == null) {
                        lo1Var.c = new p31(lo1Var, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(lo1Var.c);
                } else {
                    arrayList2.add(lo1Var.e);
                }
                if (lo1Var instanceof si4) {
                    arrayList2.add(new c(lo1Var));
                }
            }
        }
        if (hashSet != null) {
            arrayList2.addAll(hashSet);
        }
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            ((h) obj2).f();
        }
        int size3 = arrayList2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            h hVar = (h) obj3;
            if (hVar.b != mo1Var2) {
                hVar.d();
            }
        }
        arrayList.clear();
        e(mo1Var.d, 0, arrayList);
        e(mo1Var.e, 1, arrayList);
        this.b = false;
    }

    public int d(mo1 mo1Var, int i2) {
        ArrayList arrayList;
        int i3;
        long j;
        float f;
        long j2;
        ArrayList arrayList2 = (ArrayList) this.g;
        int size = arrayList2.size();
        long j3 = 0;
        int i4 = 0;
        long jMax = 0;
        while (i4 < size) {
            h hVar = ((d29) arrayList2.get(i4)).a;
            if (!(hVar instanceof p31) ? !(i2 != 0 ? (hVar instanceof g) : (hVar instanceof e)) : ((p31) hVar).f != i2) {
                a aVar = (i2 == 0 ? mo1Var.d : mo1Var.e).f176h;
                a aVar2 = (i2 == 0 ? mo1Var.d : mo1Var.e).f177i;
                a aVar3 = hVar.f176h;
                a aVar4 = hVar.f177i;
                boolean zContains = aVar3.l.contains(aVar);
                boolean zContains2 = aVar4.l.contains(aVar2);
                long j4 = hVar.j();
                if (zContains && zContains2) {
                    long jB = d29.b(aVar3, j3);
                    arrayList = arrayList2;
                    long jA = d29.a(aVar4, j3);
                    long j5 = jB - j4;
                    int i5 = aVar4.f;
                    i3 = i4;
                    if (j5 >= (-i5)) {
                        j5 += (long) i5;
                    }
                    long j6 = aVar3.f;
                    long j7 = ((-jA) - j4) - j6;
                    if (j7 >= j6) {
                        j7 -= j6;
                    }
                    lo1 lo1Var = hVar.b;
                    if (i2 == 0) {
                        f = lo1Var.f0;
                    } else if (i2 == 1) {
                        f = lo1Var.g0;
                    } else {
                        lo1Var.getClass();
                        f = -1.0f;
                    }
                    if (f > 0.0f) {
                        j2 = (long) ((j5 / (1.0f - f)) + (j7 / f));
                    } else {
                        j2 = 0;
                    }
                    float f2 = j2;
                    j = (((long) aVar3.f) + ((((long) ((f2 * f) + 0.5f)) + j4) + ((long) y02.a(1.0f, f, f2, 0.5f)))) - ((long) aVar4.f);
                } else {
                    arrayList = arrayList2;
                    i3 = i4;
                    if (zContains) {
                        j = Math.max(d29.b(aVar3, aVar3.f), ((long) aVar3.f) + j4);
                    } else if (zContains2) {
                        j = Math.max(-d29.a(aVar4, aVar4.f), ((long) (-aVar4.f)) + j4);
                    } else {
                        j = (hVar.j() + ((long) aVar3.f)) - ((long) aVar4.f);
                    }
                }
            } else {
                arrayList = arrayList2;
                j = j3;
                i3 = i4;
            }
            jMax = Math.max(jMax, j);
            i4 = i3 + 1;
            arrayList2 = arrayList;
            j3 = 0;
        }
        return (int) jMax;
    }

    public void e(h hVar, int i2, ArrayList arrayList) {
        a aVar = hVar.f176h;
        a aVar2 = hVar.f177i;
        ArrayList arrayList2 = aVar.k;
        int size = arrayList2.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList2.get(i4);
            i4++;
            bf2 bf2Var = (bf2) obj;
            if (bf2Var instanceof a) {
                a((a) bf2Var, i2, arrayList, null);
            } else if (bf2Var instanceof h) {
                a(((h) bf2Var).f176h, i2, arrayList, null);
            }
        }
        ArrayList arrayList3 = aVar2.k;
        int size2 = arrayList3.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList3.get(i5);
            i5++;
            bf2 bf2Var2 = (bf2) obj2;
            if (bf2Var2 instanceof a) {
                a((a) bf2Var2, i2, arrayList, null);
            } else if (bf2Var2 instanceof h) {
                a(((h) bf2Var2).f177i, i2, arrayList, null);
            }
        }
        if (i2 == 1) {
            ArrayList arrayList4 = ((g) hVar).k.k;
            int size3 = arrayList4.size();
            while (i3 < size3) {
                Object obj3 = arrayList4.get(i3);
                i3++;
                bf2 bf2Var3 = (bf2) obj3;
                if (bf2Var3 instanceof a) {
                    a((a) bf2Var3, i2, arrayList, null);
                }
            }
        }
    }

    public void f(lo1 lo1Var, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour, int i2, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2, int i3) {
        ci0 ci0Var = (ci0) this.f2678i;
        ci0Var.a = constraintWidget$DimensionBehaviour;
        ci0Var.b = constraintWidget$DimensionBehaviour2;
        ci0Var.c = i2;
        ci0Var.d = i3;
        ((androidx.constraintlayout.widget.b) ((di0) this.f2677h)).c(lo1Var, ci0Var);
        lo1Var.l0(ci0Var.e);
        lo1Var.T(ci0Var.f);
        lo1Var.E = ci0Var.f447h;
        lo1Var.M(ci0Var.g);
    }

    public void g() {
        ef2 ef2Var;
        uh0 uh0Var;
        ArrayList arrayList = ((mo1) this.d).u0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            lo1 lo1Var = (lo1) obj;
            if (!lo1Var.a) {
                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = lo1Var.U;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[1];
                int i3 = lo1Var.r;
                int i4 = lo1Var.s;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                boolean z = constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour3 || (constraintWidget$DimensionBehaviour == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && i3 == 1);
                boolean z2 = constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3 || (constraintWidget$DimensionBehaviour2 == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && i4 == 1);
                androidx.constraintlayout.core.widgets.analyzer.b bVar = lo1Var.d.e;
                boolean z3 = bVar.j;
                androidx.constraintlayout.core.widgets.analyzer.b bVar2 = lo1Var.e.e;
                boolean z4 = bVar2.j;
                if (z3 && z4) {
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.FIXED;
                    ef2Var = this;
                    ef2Var.f(lo1Var, constraintWidget$DimensionBehaviour4, bVar.g, constraintWidget$DimensionBehaviour4, bVar2.g);
                    lo1Var.a = true;
                } else {
                    if (z3 && z2) {
                        this.f(lo1Var, ConstraintWidget$DimensionBehaviour.FIXED, bVar.g, constraintWidget$DimensionBehaviour3, bVar2.g);
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                        g gVar = lo1Var.e;
                        if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour5) {
                            gVar.e.m = lo1Var.o();
                        } else {
                            gVar.e.d(lo1Var.o());
                            lo1Var.a = true;
                        }
                    } else if (z4 && z) {
                        ef2Var = this;
                        ef2Var.f(lo1Var, constraintWidget$DimensionBehaviour3, bVar.g, ConstraintWidget$DimensionBehaviour.FIXED, bVar2.g);
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                        e eVar = lo1Var.d;
                        if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour6) {
                            eVar.e.m = lo1Var.u();
                        } else {
                            eVar.e.d(lo1Var.u());
                            lo1Var.a = true;
                        }
                    }
                    ef2Var = this;
                }
                if (lo1Var.a && (uh0Var = lo1Var.e.l) != null) {
                    uh0Var.d(lo1Var.c0);
                }
                this = ef2Var;
            }
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                Map map = (Map) this.f2678i;
                Long l = (Long) this.f2677h;
                Long l2 = (Long) this.g;
                Long l3 = (Long) this.f;
                Long l4 = (Long) this.e;
                ArrayList arrayList = new ArrayList();
                if (this.b) {
                    arrayList.add("isRegularFile");
                }
                if (this.c) {
                    arrayList.add("isDirectory");
                }
                if (l4 != null) {
                    arrayList.add("byteCount=" + l4);
                }
                if (l3 != null) {
                    arrayList.add("createdAt=" + l3);
                }
                if (l2 != null) {
                    arrayList.add("lastModifiedAt=" + l2);
                }
                if (l != null) {
                    arrayList.add("lastAccessedAt=" + l);
                }
                if (!map.isEmpty()) {
                    arrayList.add("extras=" + map);
                }
                return CollectionsKt.U(arrayList, ", ", "FileMetadata(", ")", null, 56);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ef2() {
    }

    public /* synthetic */ ef2(boolean z, boolean z2, ul7 ul7Var, Long l, Long l2, Long l3, Long l4) {
        this(z, z2, ul7Var, l, l2, l3, l4, b.d());
    }
}
