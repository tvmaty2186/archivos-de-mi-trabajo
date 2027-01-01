package defpackage;

import android.util.Pair;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class qe6 {
    public final q52 c;
    public final m5a d;
    public final l52 e;
    public long f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3957h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public le6 f3958i;
    public le6 j;
    public le6 k;
    public le6 l;
    public le6 m;
    public int n;
    public Object o;
    public long p;
    public final gda a = new gda();
    public final ida b = new ida();
    public ArrayList q = new ArrayList();

    public qe6(q52 q52Var, m5a m5aVar, l52 l52Var, cf3 cf3Var) {
        this.c = q52Var;
        this.d = m5aVar;
        this.e = l52Var;
    }

    public static xe6 o(lda ldaVar, Object obj, long j, long j2, ida idaVar, gda gdaVar) {
        ldaVar.g(obj, gdaVar);
        ldaVar.n(gdaVar.c, idaVar);
        ldaVar.b(obj);
        int i2 = gdaVar.g.a;
        if (i2 != 0) {
            if (i2 == 1) {
                gdaVar.f(0);
            }
            gdaVar.g.getClass();
            gdaVar.g(0);
        }
        ldaVar.g(obj, gdaVar);
        int iC = gdaVar.c(j);
        return iC == -1 ? new xe6(obj, j2, gdaVar.b(j)) : new xe6(obj, iC, gdaVar.e(iC), j2, -1);
    }

    public final le6 a() {
        le6 le6Var = this.f3958i;
        if (le6Var == null) {
            return null;
        }
        if (le6Var == this.j) {
            this.j = le6Var.m;
        }
        if (le6Var == this.k) {
            this.k = le6Var.m;
        }
        le6Var.i();
        int i2 = this.n - 1;
        this.n = i2;
        if (i2 == 0) {
            this.l = null;
            le6 le6Var2 = this.f3958i;
            this.o = le6Var2.b;
            this.p = le6Var2.g.a.d;
        }
        this.f3958i = this.f3958i.m;
        l();
        return this.f3958i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        le6 le6Var = this.f3958i;
        bxb.n(le6Var);
        this.o = le6Var.b;
        this.p = le6Var.g.a.d;
        while (le6Var != null) {
            le6Var.i();
            le6Var = le6Var.m;
        }
        this.f3958i = null;
        this.l = null;
        this.j = null;
        this.k = null;
        this.n = 0;
        l();
    }

    public final oe6 c(lda ldaVar, le6 le6Var, long j) {
        lda ldaVar2;
        Object obj;
        long j2;
        long jLongValue;
        long j3;
        oe6 oe6Var = le6Var.g;
        long j4 = (le6Var.p + oe6Var.e) - j;
        if (!oe6Var.f3794h) {
            xe6 xe6Var = oe6Var.a;
            Object obj2 = xe6Var.a;
            int i2 = xe6Var.e;
            gda gdaVar = this.a;
            ldaVar.g(obj2, gdaVar);
            boolean z = oe6Var.g;
            if (!xe6Var.b()) {
                if (i2 != -1) {
                    gdaVar.f(i2);
                }
                int iE = gdaVar.e(i2);
                gdaVar.g(i2);
                if (iE != gdaVar.g.a(i2).a) {
                    return e(ldaVar, xe6Var.a, xe6Var.e, iE, oe6Var.e, xe6Var.d, z);
                }
                ldaVar.g(obj2, gdaVar);
                gdaVar.d(i2);
                gdaVar.g.a(i2).getClass();
                return f(ldaVar, xe6Var.a, 0L, oe6Var.e, xe6Var.d, false);
            }
            int i3 = xe6Var.b;
            int i4 = gdaVar.g.a(i3).a;
            if (i4 != -1) {
                int iA = gdaVar.g.a(i3).a(xe6Var.c);
                if (iA < i4) {
                    return e(ldaVar, xe6Var.a, i3, iA, oe6Var.c, xe6Var.d, z);
                }
                long jLongValue2 = oe6Var.c;
                if (jLongValue2 == C.TIME_UNSET) {
                    ldaVar2 = ldaVar;
                    Pair pairJ = ldaVar2.j(this.b, gdaVar, gdaVar.c, C.TIME_UNSET, Math.max(0L, j4));
                    if (pairJ != null) {
                        jLongValue2 = ((Long) pairJ.second).longValue();
                    }
                } else {
                    ldaVar2 = ldaVar;
                }
                int i5 = xe6Var.b;
                ldaVar2.g(obj2, gdaVar);
                gdaVar.d(i5);
                gdaVar.g.a(i5).getClass();
                return f(ldaVar2, xe6Var.a, Math.max(0L, jLongValue2), oe6Var.c, xe6Var.d, z);
            }
            return null;
        }
        oe6 oe6Var2 = le6Var.g;
        xe6 xe6Var2 = oe6Var2.a;
        long j5 = oe6Var2.c;
        long j6 = 0;
        int iD = ldaVar.d(ldaVar.b(xe6Var2.a), this.a, this.b, this.g, this.f3957h);
        if (iD == -1) {
            return null;
        }
        gda gdaVar2 = this.a;
        int i6 = ldaVar.f(iD, gdaVar2, true).c;
        Object obj3 = gdaVar2.b;
        obj3.getClass();
        long j7 = xe6Var2.d;
        if (ldaVar.m(i6, this.b, 0L).m == iD) {
            Pair pairJ2 = ldaVar.j(this.b, this.a, i6, C.TIME_UNSET, Math.max(0L, j4));
            if (pairJ2 == null) {
                return null;
            }
            Object obj4 = pairJ2.first;
            jLongValue = ((Long) pairJ2.second).longValue();
            le6 le6Var2 = le6Var.m;
            if (le6Var2 == null || !le6Var2.b.equals(obj4)) {
                long jQ = q(obj4);
                if (jQ == -1) {
                    jQ = this.f;
                    this.f = 1 + jQ;
                }
                j3 = jQ;
            } else {
                j3 = le6Var2.g.a.d;
            }
            j6 = -9223372036854775807L;
            obj = obj4;
            j2 = j3;
        } else {
            obj = obj3;
            j2 = j7;
            jLongValue = 0;
        }
        xe6 xe6VarO = o(ldaVar, obj, jLongValue, j2, this.b, this.a);
        if (j6 != C.TIME_UNSET && j5 != C.TIME_UNSET) {
            int i7 = ldaVar.g(xe6Var2.a, gdaVar2).g.a;
            gdaVar2.g.getClass();
            if (i7 > 0) {
                gdaVar2.g(0);
            }
        }
        return d(ldaVar, xe6VarO, j6, jLongValue);
    }

    public final oe6 d(lda ldaVar, xe6 xe6Var, long j, long j2) {
        ldaVar.g(xe6Var.a, this.a);
        boolean zB = xe6Var.b();
        Object obj = xe6Var.a;
        return zB ? e(ldaVar, obj, xe6Var.b, xe6Var.c, j, xe6Var.d, false) : f(ldaVar, obj, j2, j, xe6Var.d, false);
    }

    public final oe6 e(lda ldaVar, Object obj, int i2, int i3, long j, long j2, boolean z) {
        xe6 xe6Var = new xe6(obj, i2, i3, j2, -1);
        gda gdaVar = this.a;
        long jA = ldaVar.g(obj, gdaVar).a(i2, i3);
        if (i3 == gdaVar.e(i2)) {
            gdaVar.g.getClass();
        }
        gdaVar.g(i2);
        long jMax = 0;
        if (jA != C.TIME_UNSET && 0 >= jA) {
            jMax = Math.max(0L, jA - 1);
        }
        return new oe6(xe6Var, jMax, j, C.TIME_UNSET, jA, z, false, false, false, false);
    }

    public final oe6 f(lda ldaVar, Object obj, long j, long j2, long j3, boolean z) {
        long j4;
        gda gdaVar = this.a;
        ldaVar.g(obj, gdaVar);
        int iB = gdaVar.b(j);
        if (iB != -1) {
            gdaVar.f(iB);
        }
        boolean z2 = false;
        if (iB != -1) {
            gdaVar.g(iB);
        } else if (gdaVar.g.a > 0) {
            gdaVar.g(0);
        }
        xe6 xe6Var = new xe6(obj, j3, iB);
        if (!xe6Var.b() && iB == -1) {
            z2 = true;
        }
        boolean zJ = j(ldaVar, xe6Var);
        boolean zI = i(ldaVar, xe6Var, z2);
        if (iB != -1) {
            gdaVar.g(iB);
        }
        if (iB != -1) {
            gdaVar.d(iB);
            j4 = 0;
        } else {
            j4 = -9223372036854775807L;
        }
        long j5 = (j4 == C.TIME_UNSET || j4 == Long.MIN_VALUE) ? gdaVar.d : j4;
        return new oe6(xe6Var, (j5 == C.TIME_UNSET || j < j5) ? j : Math.max(0L, j5 - 1), j2, j4, j5, z, false, z2, zJ, zI);
    }

    public final le6 g() {
        return this.k;
    }

    public final oe6 h(lda ldaVar, oe6 oe6Var) {
        long j;
        long jA;
        xe6 xe6Var = oe6Var.a;
        boolean zB = xe6Var.b();
        int i2 = xe6Var.e;
        boolean z = !zB && i2 == -1;
        int i3 = xe6Var.b;
        boolean zJ = j(ldaVar, xe6Var);
        boolean zI = i(ldaVar, xe6Var, z);
        Object obj = xe6Var.a;
        gda gdaVar = this.a;
        ldaVar.g(obj, gdaVar);
        if (xe6Var.b() || i2 == -1) {
            j = -9223372036854775807L;
        } else {
            gdaVar.d(i2);
            j = 0;
        }
        if (xe6Var.b()) {
            jA = gdaVar.a(i3, xe6Var.c);
        } else {
            jA = (j == C.TIME_UNSET || j == Long.MIN_VALUE) ? gdaVar.d : j;
        }
        if (xe6Var.b()) {
            gdaVar.g(i3);
        } else if (i2 != -1) {
            gdaVar.g(i2);
        }
        return new oe6(xe6Var, oe6Var.b, oe6Var.c, j, jA, oe6Var.f, false, z, zJ, zI);
    }

    public final boolean i(lda ldaVar, xe6 xe6Var, boolean z) {
        int iB = ldaVar.b(xe6Var.a);
        if (!ldaVar.m(ldaVar.f(iB, this.a, false).c, this.b, 0L).f3014h) {
            if (ldaVar.d(iB, this.a, this.b, this.g, this.f3957h) == -1 && z) {
                return true;
            }
        }
        return false;
    }

    public final boolean j(lda ldaVar, xe6 xe6Var) {
        boolean z = !xe6Var.b() && xe6Var.e == -1;
        Object obj = xe6Var.a;
        if (z) {
            if (ldaVar.m(ldaVar.g(obj, this.a).c, this.b, 0L).n == ldaVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void k() {
        le6 le6Var = this.m;
        if (le6Var == null || le6Var.h()) {
            this.m = null;
            for (int i2 = 0; i2 < this.q.size(); i2++) {
                le6 le6Var2 = (le6) this.q.get(i2);
                if (!le6Var2.h()) {
                    this.m = le6Var2;
                    return;
                }
            }
        }
    }

    public final void l() {
        ev4 ev4VarBuilder = ImmutableList.builder();
        for (le6 le6Var = this.f3958i; le6Var != null; le6Var = le6Var.m) {
            ev4VarBuilder.d(le6Var.g.a);
        }
        le6 le6Var2 = this.j;
        this.d.c(new bw4(this, 8, ev4VarBuilder, le6Var2 == null ? null : le6Var2.g.a));
    }

    public final void m(long j) {
        le6 le6Var = this.l;
        if (le6Var != null) {
            bxb.m(le6Var.m == null);
            if (le6Var.e) {
                le6Var.a.reevaluateBuffer(j - le6Var.p);
            }
        }
    }

    public final int n(le6 le6Var) {
        bxb.n(le6Var);
        int i2 = 0;
        if (le6Var != this.l) {
            this.l = le6Var;
            while (true) {
                le6Var = le6Var.m;
                if (le6Var == null) {
                    break;
                }
                if (le6Var == this.j) {
                    le6 le6Var2 = this.f3958i;
                    this.j = le6Var2;
                    this.k = le6Var2;
                    i2 = 3;
                }
                if (le6Var == this.k) {
                    this.k = this.j;
                    i2 |= 2;
                }
                le6Var.i();
                this.n--;
            }
            le6 le6Var3 = this.l;
            le6Var3.getClass();
            if (le6Var3.m != null) {
                le6Var3.b();
                le6Var3.m = null;
                le6Var3.c();
            }
            l();
        }
        return i2;
    }

    public final xe6 p(lda ldaVar, Object obj, long j) {
        long jQ;
        int iB;
        Object obj2 = obj;
        gda gdaVar = this.a;
        int i2 = ldaVar.g(obj2, gdaVar).c;
        Object obj3 = this.o;
        if (obj3 == null || (iB = ldaVar.b(obj3)) == -1 || ldaVar.f(iB, gdaVar, false).c != i2) {
            le6 le6Var = this.f3958i;
            while (true) {
                if (le6Var == null) {
                    le6 le6Var2 = this.f3958i;
                    while (true) {
                        if (le6Var2 == null) {
                            jQ = q(obj2);
                            if (jQ != -1) {
                                break;
                            }
                            jQ = this.f;
                            this.f = 1 + jQ;
                            if (this.f3958i != null) {
                                break;
                            }
                            this.o = obj2;
                            this.p = jQ;
                            break;
                        }
                        int iB2 = ldaVar.b(le6Var2.b);
                        if (iB2 != -1 && ldaVar.f(iB2, gdaVar, false).c == i2) {
                            jQ = le6Var2.g.a.d;
                            break;
                        }
                        le6Var2 = le6Var2.m;
                    }
                } else {
                    if (le6Var.b.equals(obj2)) {
                        jQ = le6Var.g.a.d;
                        break;
                    }
                    le6Var = le6Var.m;
                }
            }
        } else {
            jQ = this.p;
        }
        ldaVar.g(obj2, gdaVar);
        int i3 = gdaVar.c;
        ida idaVar = this.b;
        ldaVar.n(i3, idaVar);
        boolean z = false;
        for (int iB3 = ldaVar.b(obj); iB3 >= idaVar.m; iB3--) {
            ldaVar.f(iB3, gdaVar, true);
            boolean z2 = gdaVar.g.a > 0;
            z |= z2;
            if (gdaVar.c(gdaVar.d) != -1) {
                obj2 = gdaVar.b;
                obj2.getClass();
            }
            if (z && (!z2 || gdaVar.d != 0)) {
                break;
            }
        }
        return o(ldaVar, obj2, j, jQ, this.b, this.a);
    }

    public final long q(Object obj) {
        for (int i2 = 0; i2 < this.q.size(); i2++) {
            le6 le6Var = (le6) this.q.get(i2);
            if (le6Var.b.equals(obj)) {
                return le6Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int r(lda ldaVar) {
        lda ldaVar2;
        le6 le6Var;
        le6 le6Var2 = this.f3958i;
        if (le6Var2 == null) {
            return 0;
        }
        int iB = ldaVar.b(le6Var2.b);
        while (true) {
            ldaVar2 = ldaVar;
            iB = ldaVar2.d(iB, this.a, this.b, this.g, this.f3957h);
            while (true) {
                le6Var = le6Var2.m;
                if (le6Var == null || le6Var2.g.f3794h) {
                    break;
                }
                le6Var2 = le6Var;
            }
            if (iB == -1 || le6Var == null || ldaVar2.b(le6Var.b) != iB) {
                break;
            }
            le6Var2 = le6Var;
            ldaVar = ldaVar2;
        }
        int iN = n(le6Var2);
        le6Var2.g = h(ldaVar2, le6Var2.g);
        return iN;
    }

    public final int s(lda ldaVar, long j, long j2, long j3) {
        oe6 oe6VarH;
        le6 le6Var = this.f3958i;
        le6 le6Var2 = null;
        while (true) {
            boolean z = false;
            if (le6Var == null) {
                return 0;
            }
            oe6 oe6Var = le6Var.g;
            if (le6Var2 == null) {
                oe6VarH = h(ldaVar, oe6Var);
            } else {
                oe6 oe6VarC = c(ldaVar, le6Var2, j);
                if (oe6VarC == null || oe6Var.b != oe6VarC.b || !oe6Var.a.equals(oe6VarC.a)) {
                    return n(le6Var2);
                }
                oe6VarH = oe6VarC;
            }
            long j4 = oe6VarH.e;
            le6Var.g = oe6VarH.a(oe6Var.c);
            long j5 = oe6Var.e;
            if (j5 != C.TIME_UNSET && j5 != j4) {
                le6Var.k();
                long j6 = j4 == C.TIME_UNSET ? Long.MAX_VALUE : le6Var.p + j4;
                int i2 = (le6Var != this.j || le6Var.g.g || (j2 != Long.MIN_VALUE && j2 < j6)) ? 0 : 1;
                if (le6Var == this.k && (j3 == Long.MIN_VALUE || j3 >= j6)) {
                    z = true;
                }
                int iN = n(le6Var);
                if (iN != 0) {
                    return iN;
                }
                return z ? i2 | 2 : i2;
            }
            le6Var2 = le6Var;
            le6Var = le6Var.m;
        }
    }
}
