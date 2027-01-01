package defpackage;

import android.util.Pair;
import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class lda {
    public static final eda a = new eda();

    static {
        jya.J(0);
        jya.J(1);
        jya.J(2);
    }

    public int a(boolean z) {
        return p() ? -1 : 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i2, gda gdaVar, ida idaVar, int i3, boolean z) {
        int i4 = f(i2, gdaVar, false).c;
        if (m(i4, idaVar, 0L).n != i2) {
            return i2 + 1;
        }
        int iE = e(i4, i3, z);
        if (iE == -1) {
            return -1;
        }
        return m(iE, idaVar, 0L).m;
    }

    public int e(int i2, int i3, boolean z) {
        if (i3 == 0) {
            if (i2 == c(z)) {
                return -1;
            }
            return i2 + 1;
        }
        if (i3 == 1) {
            return i2;
        }
        if (i3 == 2) {
            return i2 == c(z) ? a(z) : i2 + 1;
        }
        g0.e();
        return 0;
    }

    public boolean equals(Object obj) {
        int iC;
        if (this != obj) {
            if (obj instanceof lda) {
                lda ldaVar = (lda) obj;
                if (ldaVar.o() == o() && ldaVar.h() == h()) {
                    ida idaVar = new ida();
                    gda gdaVar = new gda();
                    ida idaVar2 = new ida();
                    gda gdaVar2 = new gda();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= o()) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= h()) {
                                    int iA = a(true);
                                    if (iA != ldaVar.a(true) || (iC = c(true)) != ldaVar.c(true)) {
                                        break;
                                        break;
                                    }
                                    while (iA != iC) {
                                        int iE = e(iA, 0, true);
                                        if (iE != ldaVar.e(iA, 0, true)) {
                                            break;
                                        }
                                        iA = iE;
                                    }
                                } else {
                                    if (!f(i3, gdaVar, true).equals(ldaVar.f(i3, gdaVar2, true))) {
                                        break;
                                    }
                                    i3++;
                                }
                            }
                        } else {
                            if (!m(i2, idaVar, 0L).equals(ldaVar.m(i2, idaVar2, 0L))) {
                                break;
                            }
                            i2++;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public abstract gda f(int i2, gda gdaVar, boolean z);

    public gda g(Object obj, gda gdaVar) {
        return f(b(obj), gdaVar, true);
    }

    public abstract int h();

    public int hashCode() {
        ida idaVar = new ida();
        gda gdaVar = new gda();
        int iO = o() + 217;
        for (int i2 = 0; i2 < o(); i2++) {
            iO = (iO * 31) + m(i2, idaVar, 0L).hashCode();
        }
        int iH = h() + (iO * 31);
        for (int i3 = 0; i3 < h(); i3++) {
            iH = (iH * 31) + f(i3, gdaVar, true).hashCode();
        }
        int iA = a(true);
        while (iA != -1) {
            iH = (iH * 31) + iA;
            iA = e(iA, 0, true);
        }
        return iH;
    }

    public final Pair i(ida idaVar, gda gdaVar, int i2, long j) {
        Pair pairJ = j(idaVar, gdaVar, i2, j, 0L);
        pairJ.getClass();
        return pairJ;
    }

    public final Pair j(ida idaVar, gda gdaVar, int i2, long j, long j2) {
        bxb.i(i2, o());
        m(i2, idaVar, j2);
        if (j == C.TIME_UNSET) {
            j = idaVar.k;
            if (j == C.TIME_UNSET) {
                return null;
            }
        }
        int i3 = idaVar.m;
        f(i3, gdaVar, false);
        while (i3 < idaVar.n && gdaVar.e != j) {
            int i4 = i3 + 1;
            if (f(i4, gdaVar, false).e > j) {
                break;
            }
            i3 = i4;
        }
        f(i3, gdaVar, true);
        long jMin = j - gdaVar.e;
        long j3 = gdaVar.d;
        if (j3 != C.TIME_UNSET) {
            jMin = Math.min(jMin, j3 - 1);
        }
        long jMax = Math.max(0L, jMin);
        Object obj = gdaVar.b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    public int k(int i2, int i3, boolean z) {
        if (i3 == 0) {
            if (i2 == a(z)) {
                return -1;
            }
            return i2 - 1;
        }
        if (i3 == 1) {
            return i2;
        }
        if (i3 == 2) {
            return i2 == a(z) ? c(z) : i2 - 1;
        }
        g0.e();
        return 0;
    }

    public abstract Object l(int i2);

    public abstract ida m(int i2, ida idaVar, long j);

    public final void n(int i2, ida idaVar) {
        m(i2, idaVar, 0L);
    }

    public abstract int o();

    public final boolean p() {
        return o() == 0;
    }
}
