package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class on9 {
    public final mn9 a;
    public int[] b;
    public Object[] c;
    public ArrayList d;
    public HashMap e;
    public ir6 f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3823h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3824i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public final m10 p;
    public final m10 q;
    public final m10 r;
    public int s;
    public int t;
    public int u;
    public boolean v;
    public x68 w;

    public on9(mn9 mn9Var) {
        this.a = mn9Var;
        int[] iArr = mn9Var.a;
        this.b = iArr;
        Object[] objArr = mn9Var.c;
        this.c = objArr;
        this.d = mn9Var.f3657h;
        this.e = mn9Var.f3658i;
        this.f = mn9Var.j;
        int i2 = mn9Var.b;
        this.g = i2;
        this.f3823h = (iArr.length / 5) - i2;
        int i3 = mn9Var.d;
        this.k = i3;
        this.l = objArr.length - i3;
        this.m = i2;
        this.p = new m10(8);
        this.q = new m10(8);
        this.r = new m10(8);
        this.t = i2;
        this.u = -1;
    }

    public static int h(int i2, int i3, int i4, int i5) {
        return i2 > i3 ? -(((i5 - i4) - i2) + 1) : i2;
    }

    public final void A(int i2, int i3, int i4) {
        if (i3 > 0) {
            int i5 = this.l;
            int i6 = i2 + i3;
            v(i6, i4);
            this.k = i2;
            this.l = i5 + i3;
            Arrays.fill(this.c, i2, i6, (Object) null);
            int i7 = this.j;
            if (i7 >= i2) {
                this.j = i7 - i3;
            }
        }
    }

    public final void B() {
        int i2 = this.t;
        this.s = i2;
        this.f3824i = f(p(i2), this.b);
    }

    public final int C(int i2, int[] iArr) {
        if (i2 >= m()) {
            return this.c.length - this.l;
        }
        int iJ = qhc.j(i2, iArr);
        return iJ < 0 ? (this.c.length - this.l) + iJ + 1 : iJ;
    }

    public final int D(int i2, int i3) {
        int iC = C(p(i2), this.b);
        int iF = f(p(i2 + 1), this.b);
        int i4 = iC + i3;
        if (i4 >= iC && i4 < iF) {
            return i4;
        }
        iw6.o("Write to an invalid slot index " + i3 + " for group " + i2);
        throw null;
    }

    public final void E() {
        if (this.n != 0) {
            iw6.o("Key must be supplied when inserting");
            throw null;
        }
        ck6 ck6Var = zk1.a;
        F(ck6Var, 0, ck6Var, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F(Object obj, int i2, Object obj2, boolean z) {
        int i3;
        HashMap map;
        ek ekVarG;
        int i4 = this.u;
        Object[] objArr = this.n > 0;
        this.r.s(this.o);
        ck6 ck6Var = zk1.a;
        if (objArr == true) {
            int i5 = this.s;
            int iF = f(p(i5), this.b);
            r(1);
            this.f3824i = iF;
            this.j = iF;
            int iP = p(i5);
            int i6 = obj != ck6Var ? 1 : 0;
            int i7 = (z || obj2 == ck6Var) ? 0 : 1;
            int iH = h(iF, this.k, this.l, this.c.length);
            if (iH >= 0 && this.m < i5) {
                iH = -(((this.c.length - this.l) - iH) + 1);
            }
            int[] iArr = this.b;
            int i8 = this.u;
            int i9 = z ? 1073741824 : 0;
            int i10 = i6 != 0 ? 536870912 : 0;
            int i11 = i7 != 0 ? 268435456 : 0;
            int i12 = iP * 5;
            iArr[i12] = i2;
            iArr[i12 + 1] = i9 | i10 | i11;
            iArr[i12 + 2] = i8;
            iArr[i12 + 3] = 0;
            iArr[i12 + 4] = iH;
            int i13 = (z ? 1 : 0) + i6 + i7;
            if (i13 > 0) {
                s(i13, i5);
                Object[] objArr2 = this.c;
                int i14 = this.f3824i;
                if (z) {
                    objArr2[i14] = obj2;
                    i14++;
                }
                if (i6 != 0) {
                    objArr2[i14] = obj;
                    i14++;
                }
                if (i7 != 0) {
                    objArr2[i14] = obj2;
                    i14++;
                }
                this.f3824i = i14;
            }
            this.o = 0;
            i3 = i5 + 1;
            this.u = i5;
            this.s = i3;
            if (i4 >= 0 && (map = this.e) != null && (ekVarG = G(i4)) != null) {
            }
        } else {
            this.p.s(i4);
            this.q.s((m() - this.f3823h) - this.t);
            int i15 = this.s;
            int iP2 = p(i15);
            if (!Intrinsics.b(obj2, ck6Var)) {
                if (z) {
                    J(this.s, obj2);
                } else {
                    H(obj2);
                }
            }
            this.f3824i = C(iP2, this.b);
            this.j = f(p(this.s + 1), this.b);
            this.o = qhc.h(iP2, this.b);
            this.u = i15;
            this.s = i15 + 1;
            i3 = i15 + this.b[(iP2 * 5) + 3];
        }
        this.t = i3;
    }

    public final ek G(int i2) {
        ArrayList arrayList;
        int iR;
        if (i2 < 0 || i2 >= n() || (iR = qhc.R((arrayList = this.d), i2, n())) < 0) {
            return null;
        }
        return (ek) arrayList.get(iR);
    }

    public final void H(Object obj) {
        int iP = p(this.s);
        if (!qhc.d(iP, this.b)) {
            iw6.o("Updating the data of a group that was not created with a data slot");
            throw null;
        }
        Object[] objArr = this.c;
        int[] iArr = this.b;
        int iF = f(iP, iArr);
        int i2 = 1;
        switch (iArr[(iP * 5) + 1] >> 29) {
            case 0:
                i2 = 0;
                break;
            case 1:
            case 2:
            case 4:
                break;
            case 3:
            case 5:
            case 6:
                i2 = 2;
                break;
            default:
                i2 = 3;
                break;
        }
        objArr[g(i2 + iF)] = obj;
    }

    public final void I(int i2) {
        if (i2 >= 0) {
            x68 x68Var = this.w;
            if (x68Var == null) {
                x68Var = new x68(0);
                this.w = x68Var;
            }
            x68Var.f(i2);
        }
    }

    public final void J(int i2, Object obj) {
        int iP = p(i2);
        int[] iArr = this.b;
        if (iP < iArr.length && qhc.f(iP, iArr)) {
            this.c[g(f(iP, this.b))] = obj;
            return;
        }
        iw6.o("Updating the node of a group at " + i2 + " that was not created with as a node group");
        throw null;
    }

    public final void a(int i2) {
        if (i2 < 0) {
            iw6.o("Cannot seek backwards");
            throw null;
        }
        if (this.n > 0) {
            n39.K("Cannot call seek() while inserting");
            throw null;
        }
        if (i2 == 0) {
            return;
        }
        int i3 = this.s + i2;
        if (i3 >= this.u && i3 <= this.t) {
            this.s = i3;
            int iF = f(p(i3), this.b);
            this.f3824i = iF;
            this.j = iF;
            return;
        }
        iw6.o("Cannot seek outside the current group (" + this.u + '-' + this.t + ')');
        throw null;
    }

    public final ek b(int i2) {
        ArrayList arrayList = this.d;
        int iR = qhc.R(arrayList, i2, n());
        if (iR >= 0) {
            return (ek) arrayList.get(iR);
        }
        if (i2 > this.g) {
            i2 = -(n() - i2);
        }
        ek ekVar = new ek(i2);
        arrayList.add(-(iR + 1), ekVar);
        return ekVar;
    }

    public final int c(ek ekVar) {
        int i2 = ekVar.a;
        return i2 < 0 ? n() + i2 : i2;
    }

    public final void d() {
        int i2 = this.n;
        this.n = i2 + 1;
        if (i2 == 0) {
            this.q.s((m() - this.f3823h) - this.t);
        }
    }

    public final void e(boolean z) {
        this.v = true;
        if (z && this.p.b == 0) {
            u(n());
            v(this.c.length - this.l, this.g);
            int i2 = this.k;
            Arrays.fill(this.c, i2, this.l + i2, (Object) null);
            x();
        }
        int[] iArr = this.b;
        int i3 = this.g;
        Object[] objArr = this.c;
        int i4 = this.k;
        ArrayList arrayList = this.d;
        HashMap map = this.e;
        ir6 ir6Var = this.f;
        mn9 mn9Var = this.a;
        if (!mn9Var.f) {
            n39.J("Unexpected writer close()");
            throw null;
        }
        mn9Var.f = false;
        mn9Var.a = iArr;
        mn9Var.b = i3;
        mn9Var.c = objArr;
        mn9Var.d = i4;
        mn9Var.f3657h = arrayList;
        mn9Var.f3658i = map;
        mn9Var.j = ir6Var;
    }

    public final int f(int i2, int[] iArr) {
        if (i2 >= m()) {
            return this.c.length - this.l;
        }
        int iB = qhc.b(i2, iArr);
        return iB < 0 ? (this.c.length - this.l) + iB + 1 : iB;
    }

    public final int g(int i2) {
        return i2 < this.k ? i2 : i2 + this.l;
    }

    public final void i() {
        boolean z = this.n > 0;
        int i2 = this.s;
        int i3 = this.t;
        int i4 = this.u;
        int iP = p(i4);
        int i5 = this.o;
        int i6 = i2 - i4;
        boolean zF = qhc.f(iP, this.b);
        m10 m10Var = this.r;
        if (z) {
            qhc.k(iP, i6, this.b);
            qhc.l(iP, i5, this.b);
            int iR = m10Var.r();
            if (zF) {
                i5 = 1;
            }
            this.o = iR + i5;
            int iW = w(i4, this.b);
            this.u = iW;
            int iN = iW < 0 ? n() : p(iW + 1);
            int iF = iN >= 0 ? f(iN, this.b) : 0;
            this.f3824i = iF;
            this.j = iF;
            return;
        }
        if (i2 != i3) {
            iw6.o("Expected to be at the end of a group");
            throw null;
        }
        int[] iArr = this.b;
        int i7 = iArr[(iP * 5) + 3];
        int iH = qhc.h(iP, iArr);
        qhc.k(iP, i6, this.b);
        qhc.l(iP, i5, this.b);
        int iR2 = this.p.r();
        this.t = (m() - this.f3823h) - this.q.r();
        this.u = iR2;
        int iW2 = w(i4, this.b);
        int iR3 = m10Var.r();
        this.o = iR3;
        if (iW2 == iR2) {
            this.o = iR3 + (zF ? 0 : i5 - iH);
            return;
        }
        int i8 = i6 - i7;
        int i9 = zF ? 0 : i5 - iH;
        if (i8 != 0 || i9 != 0) {
            while (iW2 != 0 && iW2 != iR2 && (i9 != 0 || i8 != 0)) {
                int iP2 = p(iW2);
                if (i8 != 0) {
                    int[] iArr2 = this.b;
                    qhc.k(iP2, iArr2[(iP2 * 5) + 3] + i8, iArr2);
                }
                if (i9 != 0) {
                    int[] iArr3 = this.b;
                    qhc.l(iP2, qhc.h(iP2, iArr3) + i9, iArr3);
                }
                if (qhc.f(iP2, this.b)) {
                    i9 = 0;
                }
                iW2 = w(iW2, this.b);
            }
        }
        this.o += i9;
    }

    public final void j() {
        int i2 = this.n;
        if (i2 <= 0) {
            n39.K("Unbalanced begin/end insert");
            throw null;
        }
        int i3 = i2 - 1;
        this.n = i3;
        if (i3 == 0) {
            if (this.r.b == this.p.b) {
                this.t = (m() - this.f3823h) - this.q.r();
            } else {
                iw6.o("startGroup/endGroup mismatch while inserting");
                throw null;
            }
        }
    }

    public final void k(int i2) {
        boolean z = false;
        if (!(this.n <= 0)) {
            iw6.o("Cannot call ensureStarted() while inserting");
            throw null;
        }
        int i3 = this.u;
        if (i3 != i2) {
            if (i2 >= i3 && i2 < this.t) {
                z = true;
            }
            if (!z) {
                iw6.o("Started group at " + i2 + " must be a subgroup of the group at " + i3);
                throw null;
            }
            int i4 = this.s;
            int i5 = this.f3824i;
            int i6 = this.j;
            this.s = i2;
            E();
            this.s = i4;
            this.f3824i = i5;
            this.j = i6;
        }
    }

    public final void l(int i2, int i3, int i4) {
        if (i2 >= this.g) {
            i2 = -((n() - i2) + 2);
        }
        while (i4 < i3) {
            this.b[(p(i4) * 5) + 2] = i2;
            int i5 = this.b[(p(i4) * 5) + 3] + i4;
            l(i4, i5, i4 + 1);
            i4 = i5;
        }
    }

    public final int m() {
        return this.b.length / 5;
    }

    public final int n() {
        return m() - this.f3823h;
    }

    public final int o() {
        return this.c.length - this.l;
    }

    public final int p(int i2) {
        return i2 < this.g ? i2 : i2 + this.f3823h;
    }

    public final int q(int i2) {
        return this.b[(p(i2) * 5) + 3];
    }

    public final void r(int i2) {
        if (i2 > 0) {
            int i3 = this.s;
            u(i3);
            int i4 = this.g;
            int i5 = this.f3823h;
            int[] iArr = this.b;
            int length = iArr.length / 5;
            int i6 = length - i5;
            if (i5 < i2) {
                int iMax = Math.max(Math.max(length * 2, i6 + i2), 32);
                int[] iArr2 = new int[iMax * 5];
                int i7 = iMax - i6;
                lz.f(0, 0, i4 * 5, iArr, iArr2);
                lz.f((i4 + i7) * 5, (i5 + i4) * 5, length * 5, iArr, iArr2);
                this.b = iArr2;
                i5 = i7;
            }
            int i8 = this.t;
            if (i8 >= i4) {
                this.t = i8 + i2;
            }
            int i9 = i4 + i2;
            this.g = i9;
            this.f3823h = i5 - i2;
            int iH = h(i6 > 0 ? f(p(i3 + i2), this.b) : 0, this.m >= i4 ? this.k : 0, this.l, this.c.length);
            for (int i10 = i4; i10 < i9; i10++) {
                this.b[(i10 * 5) + 4] = iH;
            }
            int i11 = this.m;
            if (i11 >= i4) {
                this.m = i11 + i2;
            }
        }
    }

    public final void s(int i2, int i3) {
        if (i2 > 0) {
            v(this.f3824i, i3);
            int i4 = this.k;
            int i5 = this.l;
            if (i5 < i2) {
                Object[] objArr = this.c;
                int length = objArr.length;
                int i6 = length - i5;
                int iMax = Math.max(Math.max(length * 2, i6 + i2), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i7 = 0; i7 < iMax; i7++) {
                    objArr2[i7] = null;
                }
                int i8 = iMax - i6;
                lz.g(objArr, 0, objArr2, 0, i4);
                lz.g(objArr, i4 + i8, objArr2, i5 + i4, length);
                this.c = objArr2;
                i5 = i8;
            }
            int i9 = this.j;
            if (i9 >= i4) {
                this.j = i9 + i2;
            }
            this.k = i4 + i2;
            this.l = i5 - i2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t(mn9 mn9Var, int i2) {
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        boolean z = false;
        iw6.U(this.n > 0);
        if (i2 == 0 && this.s == 0 && this.a.b == 0) {
            int[] iArr = mn9Var.a;
            int i3 = iArr[(i2 * 5) + 3];
            int i4 = mn9Var.b;
            if (i3 == i4) {
                int[] iArr2 = this.b;
                Object[] objArr3 = this.c;
                ArrayList arrayList = this.d;
                HashMap map = this.e;
                ir6 ir6Var = this.f;
                Object[] objArr4 = mn9Var.c;
                int i5 = mn9Var.d;
                HashMap map2 = mn9Var.f3658i;
                ir6 ir6Var2 = mn9Var.j;
                this.b = iArr;
                this.c = objArr4;
                this.d = mn9Var.f3657h;
                this.g = i4;
                this.f3823h = (iArr.length / 5) - i4;
                this.k = i5;
                this.l = objArr4.length - i5;
                this.m = i4;
                this.e = map2;
                this.f = ir6Var2;
                mn9Var.a = iArr2;
                mn9Var.b = objArr2 == true ? 1 : 0;
                mn9Var.c = objArr3;
                mn9Var.d = objArr == true ? 1 : 0;
                mn9Var.f3657h = arrayList;
                mn9Var.f3658i = map;
                mn9Var.j = ir6Var;
                return;
            }
        }
        on9 on9VarF = mn9Var.f();
        try {
            hya.W(on9VarF, i2, this, true, true, false);
        } finally {
            on9VarF.e(z);
        }
    }

    public final String toString() {
        return "SlotWriter(current = " + this.s + " end=" + this.t + " size = " + n() + " gap=" + this.g + '-' + (this.g + this.f3823h) + ')';
    }

    public final void u(int i2) {
        ek ekVar;
        int i3;
        ek ekVar2;
        int i4;
        int i5;
        int i6 = this.f3823h;
        int i7 = this.g;
        if (i7 != i2) {
            if (!this.d.isEmpty()) {
                int iM = m() - this.f3823h;
                ArrayList arrayList = this.d;
                if (i7 < i2) {
                    for (int iG = qhc.g(arrayList, i7, iM); iG < this.d.size() && (i4 = (ekVar2 = (ek) this.d.get(iG)).a) < 0 && (i5 = i4 + iM) < i2; iG++) {
                        ekVar2.a = i5;
                    }
                } else {
                    for (int iG2 = qhc.g(arrayList, i2, iM); iG2 < this.d.size() && (i3 = (ekVar = (ek) this.d.get(iG2)).a) >= 0; iG2++) {
                        ekVar.a = -(iM - i3);
                    }
                }
            }
            if (i6 > 0) {
                int[] iArr = this.b;
                int i8 = i2 * 5;
                int i9 = i6 * 5;
                int i10 = i7 * 5;
                if (i2 < i7) {
                    lz.f(i9 + i8, i8, i10, iArr, iArr);
                } else {
                    lz.f(i10, i10 + i9, i8 + i9, iArr, iArr);
                }
            }
            if (i2 < i7) {
                i7 = i2 + i6;
            }
            int iM2 = m();
            iw6.U(i7 < iM2);
            while (i7 < iM2) {
                int i11 = (i7 * 5) + 2;
                int i12 = this.b[i11];
                int iN = i12 > -2 ? i12 : (n() + i12) - (-2);
                if (iN >= i2) {
                    iN = -((n() - iN) - (-2));
                }
                if (iN != i12) {
                    this.b[i11] = iN;
                }
                i7++;
                if (i7 == i2) {
                    i7 += i6;
                }
            }
        }
        this.g = i2;
    }

    public final void v(int i2, int i3) {
        int i4 = this.l;
        int i5 = this.k;
        int i6 = this.m;
        if (i5 != i2) {
            Object[] objArr = this.c;
            if (i2 < i5) {
                lz.g(objArr, i2 + i4, objArr, i2, i5);
            } else {
                lz.g(objArr, i5, objArr, i5 + i4, i2 + i4);
            }
        }
        int iMin = Math.min(i3 + 1, n());
        if (i6 != iMin) {
            int length = this.c.length - i4;
            if (iMin < i6) {
                int iP = p(iMin);
                int iP2 = p(i6);
                int i7 = this.g;
                while (iP < iP2) {
                    int[] iArr = this.b;
                    int i8 = (iP * 5) + 4;
                    int i9 = iArr[i8];
                    if (i9 < 0) {
                        iw6.o("Unexpected anchor value, expected a positive anchor");
                        throw null;
                    }
                    iArr[i8] = -((length - i9) + 1);
                    iP++;
                    if (iP == i7) {
                        iP += this.f3823h;
                    }
                }
            } else {
                int iP3 = p(i6);
                int iP4 = p(iMin);
                while (iP3 < iP4) {
                    int[] iArr2 = this.b;
                    int i10 = (iP3 * 5) + 4;
                    int i11 = iArr2[i10];
                    if (i11 >= 0) {
                        iw6.o("Unexpected anchor value, expected a negative anchor");
                        throw null;
                    }
                    iArr2[i10] = i11 + length + 1;
                    iP3++;
                    if (iP3 == this.g) {
                        iP3 += this.f3823h;
                    }
                }
            }
            this.m = iMin;
        }
        this.k = i2;
    }

    public final int w(int i2, int[] iArr) {
        int i3 = qhc.i(p(i2), iArr);
        return i3 > -2 ? i3 : (n() + i3) - (-2);
    }

    public final void x() {
        boolean z;
        x68 x68Var = this.w;
        if (x68Var != null) {
            while (!x68Var.a.isEmpty()) {
                int i2 = x68Var.i();
                int iP = p(i2);
                int iQ = i2 + 1;
                int iQ2 = q(i2) + i2;
                while (true) {
                    if (iQ >= iQ2) {
                        z = false;
                        break;
                    } else {
                        if ((this.b[(p(iQ) * 5) + 1] & 201326592) != 0) {
                            z = true;
                            break;
                        }
                        iQ += q(iQ);
                    }
                }
                if (qhc.a(iP, this.b) != z) {
                    int[] iArr = this.b;
                    int i3 = (iP * 5) + 1;
                    if (z) {
                        iArr[i3] = iArr[i3] | 67108864;
                    } else {
                        iArr[i3] = iArr[i3] & (-67108865);
                    }
                    int iW = w(i2, iArr);
                    if (iW >= 0) {
                        x68Var.f(iW);
                    }
                }
            }
        }
    }

    public final boolean y() {
        ek ekVarG;
        if (this.n != 0) {
            iw6.o("Cannot remove group while inserting");
            throw null;
        }
        int i2 = this.s;
        int i3 = this.f3824i;
        int iF = f(p(i2), this.b);
        int iP = p(this.s);
        int i4 = this.s;
        int[] iArr = this.b;
        int i5 = iArr[(iP * 5) + 3] + i4;
        this.s = i5;
        this.f3824i = f(p(i5), iArr);
        int iH = qhc.f(iP, this.b) ? 1 : qhc.h(iP, this.b);
        int i6 = this.u;
        HashMap map = this.e;
        if (map != null && (ekVarG = G(i6)) != null) {
        }
        x68 x68Var = this.w;
        if (x68Var != null) {
            ArrayList arrayList = x68Var.a;
            while (!arrayList.isEmpty() && ((Number) CollectionsKt.P(arrayList)).intValue() >= i2) {
                x68Var.i();
            }
        }
        boolean z = z(i2, this.s - i2);
        A(iF, this.f3824i - iF, i2 - 1);
        this.s = i2;
        this.f3824i = i3;
        this.o -= iH;
        return z;
    }

    public final boolean z(int i2, int i3) {
        boolean z = false;
        if (i3 > 0) {
            ArrayList arrayList = this.d;
            u(i2);
            if (!arrayList.isEmpty()) {
                HashMap map = this.e;
                int i4 = i2 + i3;
                int iG = qhc.g(this.d, i4, m() - this.f3823h);
                if (iG >= this.d.size()) {
                    iG--;
                }
                int i5 = iG + 1;
                int i6 = 0;
                while (iG >= 0) {
                    ek ekVar = (ek) this.d.get(iG);
                    int iC = c(ekVar);
                    if (iC < i2) {
                        break;
                    }
                    if (iC < i4) {
                        ekVar.a = Integer.MIN_VALUE;
                        if (map != null) {
                        }
                        if (i6 == 0) {
                            i6 = iG + 1;
                        }
                        i5 = iG;
                    }
                    iG--;
                }
                z = i5 < i6;
                if (z) {
                    this.d.subList(i5, i6).clear();
                }
            }
            this.g = i2;
            this.f3823h += i3;
            int i7 = this.m;
            if (i7 > i2) {
                this.m = Math.max(i2, i7 - i3);
            }
            int i8 = this.t;
            if (i8 >= this.g) {
                this.t = i8 - i3;
            }
            int i9 = this.u;
            if (i9 >= 0) {
                if (qhc.a(p(i9), this.b)) {
                    I(i9);
                }
            }
        }
        return z;
    }
}
