package defpackage;

import android.util.Pair;
import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class kda implements ku0 {
    public static final fda a = new fda();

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

    public final int d(int i2, hda hdaVar, jda jdaVar, int i3, boolean z) {
        int i4 = f(i2, hdaVar, false).c;
        if (m(i4, jdaVar, 0L).o != i2) {
            return i2 + 1;
        }
        int iE = e(i4, i3, z);
        if (iE == -1) {
            return -1;
        }
        return m(iE, jdaVar, 0L).n;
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

    public final boolean equals(Object obj) {
        int iC;
        if (this != obj) {
            if (obj instanceof kda) {
                kda kdaVar = (kda) obj;
                if (kdaVar.o() == o() && kdaVar.h() == h()) {
                    jda jdaVar = new jda();
                    hda hdaVar = new hda();
                    jda jdaVar2 = new jda();
                    hda hdaVar2 = new hda();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= o()) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= h()) {
                                    int iA = a(true);
                                    if (iA != kdaVar.a(true) || (iC = c(true)) != kdaVar.c(true)) {
                                        break;
                                        break;
                                    }
                                    while (iA != iC) {
                                        int iE = e(iA, 0, true);
                                        if (iE != kdaVar.e(iA, 0, true)) {
                                            break;
                                        }
                                        iA = iE;
                                    }
                                } else {
                                    if (!f(i3, hdaVar, true).equals(kdaVar.f(i3, hdaVar2, true))) {
                                        break;
                                    }
                                    i3++;
                                }
                            }
                        } else {
                            if (!m(i2, jdaVar, 0L).equals(kdaVar.m(i2, jdaVar2, 0L))) {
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

    public abstract hda f(int i2, hda hdaVar, boolean z);

    public hda g(Object obj, hda hdaVar) {
        return f(b(obj), hdaVar, true);
    }

    public abstract int h();

    public final int hashCode() {
        jda jdaVar = new jda();
        hda hdaVar = new hda();
        int iO = o() + 217;
        for (int i2 = 0; i2 < o(); i2++) {
            iO = (iO * 31) + m(i2, jdaVar, 0L).hashCode();
        }
        int iH = h() + (iO * 31);
        for (int i3 = 0; i3 < h(); i3++) {
            iH = (iH * 31) + f(i3, hdaVar, true).hashCode();
        }
        int iA = a(true);
        while (iA != -1) {
            iH = (iH * 31) + iA;
            iA = e(iA, 0, true);
        }
        return iH;
    }

    public final Pair i(jda jdaVar, hda hdaVar, int i2, long j) {
        Pair pairJ = j(jdaVar, hdaVar, i2, j, 0L);
        pairJ.getClass();
        return pairJ;
    }

    public final Pair j(jda jdaVar, hda hdaVar, int i2, long j, long j2) {
        jna.f(i2, o());
        m(i2, jdaVar, j2);
        if (j == C.TIME_UNSET) {
            j = jdaVar.l;
            if (j == C.TIME_UNSET) {
                return null;
            }
        }
        int i3 = jdaVar.n;
        f(i3, hdaVar, false);
        while (i3 < jdaVar.o && hdaVar.e != j) {
            int i4 = i3 + 1;
            if (f(i4, hdaVar, false).e > j) {
                break;
            }
            i3 = i4;
        }
        f(i3, hdaVar, true);
        long jMin = j - hdaVar.e;
        long j3 = hdaVar.d;
        if (j3 != C.TIME_UNSET) {
            jMin = Math.min(jMin, j3 - 1);
        }
        long jMax = Math.max(0L, jMin);
        Object obj = hdaVar.b;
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

    public abstract jda m(int i2, jda jdaVar, long j);

    public final void n(int i2, jda jdaVar) {
        m(i2, jdaVar, 0L);
    }

    public abstract int o();

    public final boolean p() {
        return o() == 0;
    }
}
