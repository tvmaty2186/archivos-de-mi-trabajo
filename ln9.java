package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ln9 {
    public final mn9 a;
    public final int[] b;
    public final int c;
    public final Object[] d;
    public final int e;
    public boolean f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3578h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3579i;
    public final m10 j;
    public int k;
    public int l;
    public int m;
    public boolean n;

    public ln9(mn9 mn9Var) {
        this.a = mn9Var;
        this.b = mn9Var.a;
        int i2 = mn9Var.b;
        this.c = i2;
        this.d = mn9Var.c;
        this.e = mn9Var.d;
        this.f3578h = i2;
        this.f3579i = -1;
        this.j = new m10(8);
    }

    public final ek a(int i2) {
        ArrayList arrayList = this.a.f3657h;
        int iR = qhc.R(arrayList, i2, this.c);
        if (iR >= 0) {
            return (ek) arrayList.get(iR);
        }
        ek ekVar = new ek(i2);
        arrayList.add(-(iR + 1), ekVar);
        return ekVar;
    }

    public final Object b(int i2, int[] iArr) {
        int length;
        if (!qhc.d(i2, iArr)) {
            return zk1.a;
        }
        int i3 = i2 * 5;
        if (i3 >= iArr.length) {
            length = iArr.length;
        } else {
            int i4 = iArr[i3 + 4];
            int i5 = 1;
            switch (iArr[i3 + 1] >> 29) {
                case 0:
                    i5 = 0;
                    break;
                case 1:
                case 2:
                case 4:
                    break;
                case 3:
                case 5:
                case 6:
                    i5 = 2;
                    break;
                default:
                    i5 = 3;
                    break;
            }
            length = i5 + i4;
        }
        return this.d[length];
    }

    public final void c() {
        this.f = true;
        mn9 mn9Var = this.a;
        int i2 = mn9Var.e;
        if (i2 > 0) {
            mn9Var.e = i2 - 1;
        } else {
            iw6.o("Unexpected reader close()");
            throw null;
        }
    }

    public final void d() {
        if (this.k == 0) {
            if (this.g != this.f3578h) {
                iw6.o("endGroup() not called at the end of a group");
                throw null;
            }
            int i2 = (this.f3579i * 5) + 2;
            int[] iArr = this.b;
            int i3 = iArr[i2];
            this.f3579i = i3;
            int i4 = this.c;
            this.f3578h = i3 < 0 ? i4 : iArr[(i3 * 5) + 3] + i3;
            int iR = this.j.r();
            if (iR < 0) {
                this.l = 0;
                this.m = 0;
            } else {
                this.l = iR;
                this.m = i3 >= i4 + (-1) ? this.e : iArr[((i3 + 1) * 5) + 4];
            }
        }
    }

    public final Object e() {
        int i2 = this.g;
        if (i2 < this.f3578h) {
            return b(i2, this.b);
        }
        return 0;
    }

    public final int f() {
        int i2 = this.g;
        if (i2 >= this.f3578h) {
            return 0;
        }
        return this.b[i2 * 5];
    }

    public final Object g(int i2, int i3) {
        int[] iArr = this.b;
        int iJ = qhc.j(i2, iArr);
        int i4 = i2 + 1;
        int i5 = iJ + i3;
        return i5 < (i4 < this.c ? iArr[(i4 * 5) + 4] : this.e) ? this.d[i5] : zk1.a;
    }

    public final Object h() {
        int i2;
        if (this.k > 0 || (i2 = this.l) >= this.m) {
            this.n = false;
            return zk1.a;
        }
        this.n = true;
        this.l = i2 + 1;
        return this.d[i2];
    }

    public final Object i(int i2) {
        int[] iArr = this.b;
        if (!qhc.f(i2, iArr)) {
            return null;
        }
        if (!qhc.f(i2, iArr)) {
            return zk1.a;
        }
        return this.d[iArr[(i2 * 5) + 4]];
    }

    public final Object j(int i2, int[] iArr) {
        if (!qhc.e(i2, iArr)) {
            return null;
        }
        int i3 = i2 * 5;
        int i4 = iArr[i3 + 4];
        int i5 = 1;
        switch (iArr[i3 + 1] >> 30) {
            case 0:
                i5 = 0;
                break;
            case 1:
            case 2:
            case 4:
                break;
            case 3:
            case 5:
            case 6:
                i5 = 2;
                break;
            default:
                i5 = 3;
                break;
        }
        return this.d[i5 + i4];
    }

    public final void k(int i2) {
        if (this.k != 0) {
            iw6.o("Cannot reposition while in an empty region");
            throw null;
        }
        this.g = i2;
        int[] iArr = this.b;
        int i3 = this.c;
        int i4 = i2 < i3 ? iArr[(i2 * 5) + 2] : -1;
        this.f3579i = i4;
        if (i4 < 0) {
            this.f3578h = i3;
        } else {
            this.f3578h = iArr[(i4 * 5) + 3] + i4;
        }
        this.l = 0;
        this.m = 0;
    }

    public final int l() {
        if (this.k != 0) {
            iw6.o("Cannot skip while in an empty region");
            throw null;
        }
        int i2 = this.g;
        int[] iArr = this.b;
        int iH = qhc.f(i2, iArr) ? 1 : qhc.h(this.g, iArr);
        int i3 = this.g;
        this.g = iArr[(i3 * 5) + 3] + i3;
        return iH;
    }

    public final void m() {
        if (!(this.k == 0)) {
            iw6.o("Cannot skip the enclosing group while in an empty region");
            throw null;
        }
        this.g = this.f3578h;
        this.l = 0;
        this.m = 0;
    }

    public final void n() {
        if (this.k <= 0) {
            int i2 = this.f3579i;
            int i3 = this.g;
            int i4 = i3 * 5;
            int[] iArr = this.b;
            if (iArr[i4 + 2] != i2) {
                n39.J("Invalid slot table detected");
                throw null;
            }
            int i5 = this.l;
            int i6 = this.m;
            m10 m10Var = this.j;
            if (i5 == 0 && i6 == 0) {
                m10Var.s(-1);
            } else {
                m10Var.s(i5);
            }
            this.f3579i = i3;
            this.f3578h = iArr[i4 + 3] + i3;
            int i7 = i3 + 1;
            this.g = i7;
            this.l = qhc.j(i3, iArr);
            this.m = i3 >= this.c + (-1) ? this.e : iArr[(i7 * 5) + 4];
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SlotReader(current=");
        sb.append(this.g);
        sb.append(", key=");
        sb.append(f());
        sb.append(", parent=");
        sb.append(this.f3579i);
        sb.append(", end=");
        return v10.g(sb, this.f3578h, ')');
    }
}
