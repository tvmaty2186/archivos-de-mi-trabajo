package defpackage;

import androidx.constraintlayout.core.SolverVariable$Type;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class et5 {
    public static boolean p = false;
    public static int q = 1000;
    public final v68 c;
    public wy[] f;
    public final mna l;
    public wy o;
    public boolean a = false;
    public int b = 0;
    public int d = 32;
    public int e = 32;
    public boolean g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean[] f2715h = new boolean[32];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2716i = 1;
    public int j = 0;
    public int k = 32;
    public tp9[] m = new tp9[q];
    public int n = 0;

    public et5() {
        this.f = null;
        this.f = new wy[32];
        s();
        mna mnaVar = new mna(14);
        mnaVar.c = new m38();
        mnaVar.b = new m38();
        mnaVar.d = new tp9[32];
        this.l = mnaVar;
        v68 v68Var = new v68(mnaVar);
        v68Var.f = new tp9[128];
        v68Var.g = new tp9[128];
        v68Var.f4359h = 0;
        v68Var.f4360i = new ah6(v68Var);
        this.c = v68Var;
        this.o = new wy(mnaVar);
    }

    public static int n(Object obj) {
        tp9 tp9Var = ((tn1) obj).f4215i;
        if (tp9Var != null) {
            return (int) (tp9Var.e + 0.5f);
        }
        return 0;
    }

    public final tp9 a(SolverVariable$Type solverVariable$Type) {
        m38 m38Var = (m38) this.l.b;
        int i2 = m38Var.b;
        Object obj = null;
        if (i2 > 0) {
            int i3 = i2 - 1;
            Object[] objArr = m38Var.a;
            Object obj2 = objArr[i3];
            objArr[i3] = null;
            m38Var.b = i3;
            obj = obj2;
        }
        tp9 tp9Var = (tp9) obj;
        if (tp9Var == null) {
            tp9Var = new tp9(solverVariable$Type);
            tp9Var.f4224i = solverVariable$Type;
        } else {
            tp9Var.d();
            tp9Var.f4224i = solverVariable$Type;
        }
        int i4 = this.n;
        int i5 = q;
        if (i4 >= i5) {
            int i6 = i5 * 2;
            q = i6;
            this.m = (tp9[]) Arrays.copyOf(this.m, i6);
        }
        tp9[] tp9VarArr = this.m;
        int i7 = this.n;
        this.n = i7 + 1;
        tp9VarArr[i7] = tp9Var;
        return tp9Var;
    }

    public final void b(tp9 tp9Var, tp9 tp9Var2, int i2, float f, tp9 tp9Var3, tp9 tp9Var4, int i3, int i4) {
        wy wyVarL = l();
        if (tp9Var2 == tp9Var3) {
            wyVarL.d.g(tp9Var, 1.0f);
            wyVarL.d.g(tp9Var4, 1.0f);
            wyVarL.d.g(tp9Var2, -2.0f);
        } else {
            ky kyVar = wyVarL.d;
            if (f == 0.5f) {
                kyVar.g(tp9Var, 1.0f);
                wyVarL.d.g(tp9Var2, -1.0f);
                wyVarL.d.g(tp9Var3, -1.0f);
                wyVarL.d.g(tp9Var4, 1.0f);
                if (i2 > 0 || i3 > 0) {
                    wyVarL.b = (-i2) + i3;
                }
            } else if (f <= 0.0f) {
                kyVar.g(tp9Var, -1.0f);
                wyVarL.d.g(tp9Var2, 1.0f);
                wyVarL.b = i2;
            } else if (f >= 1.0f) {
                kyVar.g(tp9Var4, -1.0f);
                wyVarL.d.g(tp9Var3, 1.0f);
                wyVarL.b = -i3;
            } else {
                float f2 = 1.0f - f;
                kyVar.g(tp9Var, f2 * 1.0f);
                wyVarL.d.g(tp9Var2, f2 * (-1.0f));
                wyVarL.d.g(tp9Var3, (-1.0f) * f);
                wyVarL.d.g(tp9Var4, 1.0f * f);
                if (i2 > 0 || i3 > 0) {
                    wyVarL.b = (i3 * f) + ((-i2) * f2);
                }
            }
        }
        if (i4 != 8) {
            wyVarL.a(this, i4);
        }
        c(wyVarL);
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01af  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f7  */
    public final void c(wy wyVar) {
        boolean z;
        boolean z2;
        tp9 tp9VarF;
        boolean z3 = true;
        if (this.j + 1 >= this.k || this.f2716i + 1 >= this.e) {
            o();
        }
        if (wyVar.e) {
            z = false;
        } else {
            ArrayList arrayList = wyVar.c;
            if (this.f.length != 0) {
                boolean z4 = false;
                while (!z4) {
                    int iD = wyVar.d.d();
                    for (int i2 = 0; i2 < iD; i2++) {
                        tp9 tp9VarE = wyVar.d.e(i2);
                        if (tp9VarE.c != -1 || tp9VarE.f) {
                            arrayList.add(tp9VarE);
                        }
                    }
                    int size = arrayList.size();
                    if (size > 0) {
                        for (int i3 = 0; i3 < size; i3++) {
                            tp9 tp9Var = (tp9) arrayList.get(i3);
                            if (tp9Var.f) {
                                wyVar.h(this, tp9Var, true);
                            } else {
                                wyVar.i(this, this.f[tp9Var.c], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z4 = true;
                    }
                }
                if (wyVar.a != null && wyVar.d.d() == 0) {
                    wyVar.e = true;
                    this.a = true;
                }
            }
            if (wyVar.e()) {
                return;
            }
            float f = wyVar.b;
            float f2 = 0.0f;
            if (f < 0.0f) {
                wyVar.b = f * (-1.0f);
                ky kyVar = wyVar.d;
                int i4 = kyVar.f3533h;
                for (int i5 = 0; i4 != -1 && i5 < kyVar.a; i5++) {
                    float[] fArr = kyVar.g;
                    fArr[i4] = fArr[i4] * (-1.0f);
                    i4 = kyVar.f[i4];
                }
            }
            int iD2 = wyVar.d.d();
            float f3 = 0.0f;
            float f4 = 0.0f;
            tp9 tp9Var2 = null;
            tp9 tp9Var3 = null;
            int i6 = 0;
            boolean z5 = false;
            boolean z6 = false;
            while (i6 < iD2) {
                float f5 = wyVar.d.f(i6);
                tp9 tp9VarE2 = wyVar.d.e(i6);
                float f6 = f2;
                if (tp9VarE2.f4224i == SolverVariable$Type.UNRESTRICTED) {
                    if (tp9Var2 == null) {
                        if (tp9VarE2.l <= 1) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        tp9Var2 = tp9VarE2;
                        f3 = f5;
                    } else {
                        if (f3 > f5) {
                            if (tp9VarE2.l > 1) {
                                z5 = false;
                            }
                            tp9Var2 = tp9VarE2;
                            f3 = f5;
                        } else if (z5 || tp9VarE2.l > 1) {
                        }
                        z5 = true;
                        tp9Var2 = tp9VarE2;
                        f3 = f5;
                    }
                } else if (tp9Var2 == null && f5 < f6) {
                    if (tp9Var3 == null) {
                        if (tp9VarE2.l <= 1) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        tp9Var3 = tp9VarE2;
                        f4 = f5;
                    } else {
                        if (f4 > f5) {
                            if (tp9VarE2.l > 1) {
                                z6 = false;
                            }
                            tp9Var3 = tp9VarE2;
                            f4 = f5;
                        } else if (z6 || tp9VarE2.l > 1) {
                        }
                        z6 = true;
                        tp9Var3 = tp9VarE2;
                        f4 = f5;
                    }
                }
                i6++;
                f2 = f6;
            }
            float f7 = f2;
            if (tp9Var2 == null) {
                tp9Var2 = tp9Var3;
            }
            if (tp9Var2 == null) {
                z2 = true;
            } else {
                wyVar.g(tp9Var2);
                z2 = false;
            }
            if (wyVar.d.d() == 0) {
                wyVar.e = true;
            }
            if (z2) {
                if (this.f2716i + 1 >= this.e) {
                    o();
                }
                tp9 tp9VarA = a(SolverVariable$Type.SLACK);
                int i7 = this.b + 1;
                this.b = i7;
                this.f2716i++;
                tp9VarA.b = i7;
                mna mnaVar = this.l;
                ((tp9[]) mnaVar.d)[i7] = tp9VarA;
                wyVar.a = tp9VarA;
                int i8 = this.j;
                h(wyVar);
                if (this.j == i8 + 1) {
                    wy wyVar2 = this.o;
                    wyVar2.a = null;
                    wyVar2.d.b();
                    for (int i9 = 0; i9 < wyVar.d.d(); i9++) {
                        wyVar2.d.a(wyVar.d.e(i9), wyVar.d.f(i9), true);
                    }
                    r(this.o);
                    if (tp9VarA.c == -1) {
                        if (wyVar.a == tp9VarA && (tp9VarF = wyVar.f(null, tp9VarA)) != null) {
                            wyVar.g(tp9VarF);
                        }
                        if (!wyVar.e) {
                            wyVar.a.f(this, wyVar);
                        }
                        ((m38) mnaVar.c).a(wyVar);
                        this.j--;
                    }
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
            tp9 tp9Var4 = wyVar.a;
            if (tp9Var4 == null) {
                return;
            }
            if (tp9Var4.f4224i != SolverVariable$Type.UNRESTRICTED && wyVar.b < f7) {
                return;
            } else {
                z = z3;
            }
        }
        if (z) {
            return;
        }
        h(wyVar);
    }

    public final void d(tp9 tp9Var, int i2) {
        int i3 = tp9Var.c;
        if (i3 == -1) {
            tp9Var.e(this, i2);
            for (int i4 = 0; i4 < this.b + 1; i4++) {
                tp9 tp9Var2 = ((tp9[]) this.l.d)[i4];
            }
            return;
        }
        if (i3 == -1) {
            wy wyVarL = l();
            wyVarL.a = tp9Var;
            float f = i2;
            tp9Var.e = f;
            wyVarL.b = f;
            wyVarL.e = true;
            c(wyVarL);
            return;
        }
        wy wyVar = this.f[i3];
        if (wyVar.e) {
            wyVar.b = i2;
            return;
        }
        if (wyVar.d.d() == 0) {
            wyVar.e = true;
            wyVar.b = i2;
            return;
        }
        wy wyVarL2 = l();
        if (i2 < 0) {
            wyVarL2.b = i2 * (-1);
            wyVarL2.d.g(tp9Var, 1.0f);
        } else {
            wyVarL2.b = i2;
            wyVarL2.d.g(tp9Var, -1.0f);
        }
        c(wyVarL2);
    }

    public final void e(tp9 tp9Var, tp9 tp9Var2, int i2, int i3) {
        if (i3 == 8 && tp9Var2.f && tp9Var.c == -1) {
            tp9Var.e(this, tp9Var2.e + i2);
            return;
        }
        wy wyVarL = l();
        boolean z = false;
        if (i2 != 0) {
            if (i2 < 0) {
                i2 *= -1;
                z = true;
            }
            wyVarL.b = i2;
        }
        ky kyVar = wyVarL.d;
        if (z) {
            kyVar.g(tp9Var, 1.0f);
            wyVarL.d.g(tp9Var2, -1.0f);
        } else {
            kyVar.g(tp9Var, -1.0f);
            wyVarL.d.g(tp9Var2, 1.0f);
        }
        if (i3 != 8) {
            wyVarL.a(this, i3);
        }
        c(wyVarL);
    }

    public final void f(tp9 tp9Var, tp9 tp9Var2, int i2, int i3) {
        wy wyVarL = l();
        tp9 tp9VarM = m();
        tp9VarM.d = 0;
        wyVarL.b(tp9Var, tp9Var2, tp9VarM, i2);
        if (i3 != 8) {
            wyVarL.d.g(j(i3), (int) (wyVarL.d.c(tp9VarM) * (-1.0f)));
        }
        c(wyVarL);
    }

    public final void g(tp9 tp9Var, tp9 tp9Var2, int i2, int i3) {
        wy wyVarL = l();
        tp9 tp9VarM = m();
        tp9VarM.d = 0;
        wyVarL.c(tp9Var, tp9Var2, tp9VarM, i2);
        if (i3 != 8) {
            wyVarL.d.g(j(i3), (int) (wyVarL.d.c(tp9VarM) * (-1.0f)));
        }
        c(wyVarL);
    }

    public final void h(wy wyVar) {
        int i2;
        if (wyVar.e) {
            wyVar.a.e(this, wyVar.b);
        } else {
            wy[] wyVarArr = this.f;
            int i3 = this.j;
            wyVarArr[i3] = wyVar;
            tp9 tp9Var = wyVar.a;
            tp9Var.c = i3;
            this.j = i3 + 1;
            tp9Var.f(this, wyVar);
        }
        if (this.a) {
            int i4 = 0;
            while (i4 < this.j) {
                if (this.f[i4] == null) {
                    System.out.getClass();
                }
                wy wyVar2 = this.f[i4];
                if (wyVar2 != null && wyVar2.e) {
                    wyVar2.a.e(this, wyVar2.b);
                    ((m38) this.l.c).a(wyVar2);
                    this.f[i4] = null;
                    int i5 = i4 + 1;
                    int i6 = i5;
                    while (true) {
                        i2 = this.j;
                        if (i5 >= i2) {
                            break;
                        }
                        wy[] wyVarArr2 = this.f;
                        int i7 = i5 - 1;
                        wy wyVar3 = wyVarArr2[i5];
                        wyVarArr2[i7] = wyVar3;
                        tp9 tp9Var2 = wyVar3.a;
                        if (tp9Var2.c == i5) {
                            tp9Var2.c = i7;
                        }
                        i6 = i5;
                        i5++;
                    }
                    if (i6 < i2) {
                        this.f[i6] = null;
                    }
                    this.j = i2 - 1;
                    i4--;
                }
                i4++;
            }
            this.a = false;
        }
    }

    public final void i() {
        for (int i2 = 0; i2 < this.j; i2++) {
            wy wyVar = this.f[i2];
            wyVar.a.e = wyVar.b;
        }
    }

    public final tp9 j(int i2) {
        if (this.f2716i + 1 >= this.e) {
            o();
        }
        tp9 tp9VarA = a(SolverVariable$Type.ERROR);
        float[] fArr = tp9VarA.f4223h;
        int i3 = this.b + 1;
        this.b = i3;
        this.f2716i++;
        tp9VarA.b = i3;
        tp9VarA.d = i2;
        ((tp9[]) this.l.d)[i3] = tp9VarA;
        v68 v68Var = this.c;
        v68Var.f4360i.b = tp9VarA;
        Arrays.fill(fArr, 0.0f);
        fArr[tp9VarA.d] = 1.0f;
        v68Var.j(tp9VarA);
        return tp9VarA;
    }

    public final tp9 k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.f2716i + 1 >= this.e) {
            o();
        }
        if (!(obj instanceof tn1)) {
            return null;
        }
        tn1 tn1Var = (tn1) obj;
        tp9 tp9Var = tn1Var.f4215i;
        if (tp9Var == null) {
            tn1Var.k();
            tp9Var = tn1Var.f4215i;
        }
        int i2 = tp9Var.b;
        mna mnaVar = this.l;
        if (i2 != -1 && i2 <= this.b && ((tp9[]) mnaVar.d)[i2] != null) {
            return tp9Var;
        }
        if (i2 != -1) {
            tp9Var.d();
        }
        int i3 = this.b + 1;
        this.b = i3;
        this.f2716i++;
        tp9Var.b = i3;
        tp9Var.f4224i = SolverVariable$Type.UNRESTRICTED;
        ((tp9[]) mnaVar.d)[i3] = tp9Var;
        return tp9Var;
    }

    public final wy l() {
        Object obj;
        mna mnaVar = this.l;
        m38 m38Var = (m38) mnaVar.c;
        int i2 = m38Var.b;
        if (i2 > 0) {
            int i3 = i2 - 1;
            Object[] objArr = m38Var.a;
            obj = objArr[i3];
            objArr[i3] = null;
            m38Var.b = i3;
        } else {
            obj = null;
        }
        wy wyVar = (wy) obj;
        if (wyVar == null) {
            return new wy(mnaVar);
        }
        wyVar.a = null;
        wyVar.d.b();
        wyVar.b = 0.0f;
        wyVar.e = false;
        return wyVar;
    }

    public final tp9 m() {
        if (this.f2716i + 1 >= this.e) {
            o();
        }
        tp9 tp9VarA = a(SolverVariable$Type.SLACK);
        int i2 = this.b + 1;
        this.b = i2;
        this.f2716i++;
        tp9VarA.b = i2;
        ((tp9[]) this.l.d)[i2] = tp9VarA;
        return tp9VarA;
    }

    public final void o() {
        int i2 = this.d * 2;
        this.d = i2;
        this.f = (wy[]) Arrays.copyOf(this.f, i2);
        mna mnaVar = this.l;
        mnaVar.d = (tp9[]) Arrays.copyOf((tp9[]) mnaVar.d, this.d);
        int i3 = this.d;
        this.f2715h = new boolean[i3];
        this.e = i3;
        this.k = i3;
    }

    public final void p() {
        v68 v68Var = this.c;
        if (v68Var.e()) {
            i();
            return;
        }
        if (!this.g) {
            q(v68Var);
            return;
        }
        for (int i2 = 0; i2 < this.j; i2++) {
            if (!this.f[i2].e) {
                q(v68Var);
                return;
            }
        }
        i();
    }

    public final void q(v68 v68Var) {
        for (int i2 = 0; i2 < this.j; i2++) {
            wy wyVar = this.f[i2];
            if (wyVar.a.f4224i != SolverVariable$Type.UNRESTRICTED) {
                float f = 0.0f;
                if (wyVar.b < 0.0f) {
                    boolean z = false;
                    int i3 = 0;
                    while (!z) {
                        i3++;
                        float f2 = Float.MAX_VALUE;
                        int i4 = -1;
                        int i5 = -1;
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < this.j) {
                            wy wyVar2 = this.f[i6];
                            if (wyVar2.a.f4224i != SolverVariable$Type.UNRESTRICTED && !wyVar2.e && wyVar2.b < f) {
                                int iD = wyVar2.d.d();
                                int i8 = 0;
                                while (i8 < iD) {
                                    tp9 tp9VarE = wyVar2.d.e(i8);
                                    float fC = wyVar2.d.c(tp9VarE);
                                    if (fC > f) {
                                        for (int i9 = 0; i9 < 9; i9++) {
                                            float f3 = tp9VarE.g[i9] / fC;
                                            if ((f3 < f2 && i9 == i7) || i9 > i7) {
                                                i7 = i9;
                                                i5 = tp9VarE.b;
                                                i4 = i6;
                                                f2 = f3;
                                            }
                                        }
                                    }
                                    i8++;
                                    f = 0.0f;
                                }
                            }
                            i6++;
                            f = 0.0f;
                        }
                        if (i4 != -1) {
                            wy wyVar3 = this.f[i4];
                            wyVar3.a.c = -1;
                            wyVar3.g(((tp9[]) this.l.d)[i5]);
                            tp9 tp9Var = wyVar3.a;
                            tp9Var.c = i4;
                            tp9Var.f(this, wyVar3);
                        } else {
                            z = true;
                        }
                        if (i3 > this.f2716i / 2) {
                            z = true;
                        }
                        f = 0.0f;
                    }
                    break;
                }
            }
        }
        r(v68Var);
        i();
    }

    public final void r(wy wyVar) {
        boolean z;
        int i2 = 0;
        for (int i3 = 0; i3 < this.f2716i; i3++) {
            this.f2715h[i3] = false;
        }
        boolean z2 = false;
        int i4 = 0;
        while (!z2) {
            i4++;
            if (i4 >= this.f2716i * 2) {
                return;
            }
            tp9 tp9Var = wyVar.a;
            if (tp9Var != null) {
                this.f2715h[tp9Var.b] = true;
            }
            tp9 tp9VarD = wyVar.d(this.f2715h);
            if (tp9VarD != null) {
                boolean[] zArr = this.f2715h;
                int i5 = tp9VarD.b;
                if (zArr[i5]) {
                    return;
                } else {
                    zArr[i5] = true;
                }
            }
            if (tp9VarD != null) {
                float f = Float.MAX_VALUE;
                int i6 = i2;
                int i7 = -1;
                while (i6 < this.j) {
                    wy wyVar2 = this.f[i6];
                    if (wyVar2.a.f4224i != SolverVariable$Type.UNRESTRICTED && !wyVar2.e) {
                        ky kyVar = wyVar2.d;
                        int i8 = kyVar.f3533h;
                        if (i8 == -1) {
                            z = false;
                            break;
                        }
                        int i9 = i2;
                        while (true) {
                            if (i8 == -1 || i9 >= kyVar.a) {
                                z = false;
                                break;
                            } else if (kyVar.e[i8] == tp9VarD.b) {
                                z = true;
                                break;
                            } else {
                                i8 = kyVar.f[i8];
                                i9++;
                            }
                        }
                        if (z) {
                            float fC = wyVar2.d.c(tp9VarD);
                            if (fC < 0.0f) {
                                float f2 = (-wyVar2.b) / fC;
                                if (f2 < f) {
                                    i7 = i6;
                                    f = f2;
                                }
                            }
                        }
                    }
                    i6++;
                    i2 = 0;
                }
                if (i7 > -1) {
                    wy wyVar3 = this.f[i7];
                    wyVar3.a.c = -1;
                    wyVar3.g(tp9VarD);
                    tp9 tp9Var2 = wyVar3.a;
                    tp9Var2.c = i7;
                    tp9Var2.f(this, wyVar3);
                }
            } else {
                z2 = true;
            }
            i2 = 0;
        }
    }

    public final void s() {
        for (int i2 = 0; i2 < this.j; i2++) {
            wy wyVar = this.f[i2];
            if (wyVar != null) {
                ((m38) this.l.c).a(wyVar);
            }
            this.f[i2] = null;
        }
    }

    public final void t() {
        mna mnaVar;
        int i2 = 0;
        while (true) {
            mnaVar = this.l;
            tp9[] tp9VarArr = (tp9[]) mnaVar.d;
            if (i2 >= tp9VarArr.length) {
                break;
            }
            tp9 tp9Var = tp9VarArr[i2];
            if (tp9Var != null) {
                tp9Var.d();
            }
            i2++;
        }
        m38 m38Var = (m38) mnaVar.b;
        tp9[] tp9VarArr2 = this.m;
        int length = this.n;
        m38Var.getClass();
        if (length > tp9VarArr2.length) {
            length = tp9VarArr2.length;
        }
        for (int i3 = 0; i3 < length; i3++) {
            tp9 tp9Var2 = tp9VarArr2[i3];
            int i4 = m38Var.b;
            Object[] objArr = m38Var.a;
            if (i4 < objArr.length) {
                objArr[i4] = tp9Var2;
                m38Var.b = i4 + 1;
            }
        }
        this.n = 0;
        Arrays.fill((tp9[]) mnaVar.d, (Object) null);
        this.b = 0;
        v68 v68Var = this.c;
        v68Var.f4359h = 0;
        v68Var.b = 0.0f;
        this.f2716i = 1;
        for (int i5 = 0; i5 < this.j; i5++) {
            wy wyVar = this.f[i5];
        }
        s();
        this.j = 0;
        this.o = new wy(mnaVar);
    }
}
