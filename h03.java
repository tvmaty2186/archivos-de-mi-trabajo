package defpackage;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface h03 extends xe2 {
    static void A(ep5 ep5Var, ss0 ss0Var, long j, long j2, long j3, i03 i03Var, int i2) {
        if ((i2 & 2) != 0) {
            j = vc7.b;
        }
        long j4 = j;
        ep5Var.d(ss0Var, j4, (i2 & 4) != 0 ? F(ep5Var.a.c(), j4) : j2, j3, 1.0f, (i2 & 32) != 0 ? wm3.a : i03Var);
    }

    static void D(ep5 ep5Var, ss0 ss0Var, long j, long j2, float f, i03 i03Var, int i2) {
        if ((i2 & 2) != 0) {
            j = vc7.b;
        }
        long j3 = j;
        if ((i2 & 4) != 0) {
            j2 = F(ep5Var.a.c(), j3);
        }
        ep5Var.b(ss0Var, j3, j2, (i2 & 8) != 0 ? 1.0f : f, (i2 & 16) != 0 ? wm3.a : i03Var);
    }

    static long F(long j, long j2) {
        return bxb.b(mm9.d(j) - vc7.b(j2), mm9.b(j) - vc7.c(j2));
    }

    static /* synthetic */ void h(h03 h03Var, vl7 vl7Var, ss0 ss0Var, float f, gz9 gz9Var, int i2) {
        if ((i2 & 4) != 0) {
            f = 1.0f;
        }
        i03 i03Var = gz9Var;
        if ((i2 & 8) != 0) {
            i03Var = wm3.a;
        }
        h03Var.y(vl7Var, ss0Var, f, i03Var);
    }

    static void i(h03 h03Var, wl wlVar, long j, long j2, long j3, float f, od1 od1Var, int i2, int i3) {
        h03Var.m(wlVar, (i3 & 2) != 0 ? c05.b : j, j2, c05.b, (i3 & 16) != 0 ? j2 : j3, (i3 & 32) != 0 ? 1.0f : f, od1Var, (i3 & 512) != 0 ? 1 : i2);
    }

    static void k(h03 h03Var, long j, long j2, float f, od1 od1Var, int i2) {
        long j3 = vc7.b;
        if ((i2 & 4) != 0) {
            j2 = F(h03Var.c(), j3);
        }
        h03Var.r(j, j3, j2, (i2 & 8) != 0 ? 1.0f : f, wm3.a, (i2 & 32) != 0 ? null : od1Var, (i2 & 64) != 0 ? 3 : 0);
    }

    static void p(h03 h03Var, long j, float f, float f2, long j2, gz9 gz9Var) {
        h03Var.e(j, f, f2, vc7.b, j2, gz9Var);
    }

    default long c() {
        return o().a0();
    }

    void e(long j, float f, float f2, long j2, long j3, gz9 gz9Var);

    void f(wl wlVar, long j, i03 i03Var);

    LayoutDirection getLayoutDirection();

    void m(wl wlVar, long j, long j2, long j3, long j4, float f, od1 od1Var, int i2);

    pz o();

    void r(long j, long j2, long j3, float f, i03 i03Var, od1 od1Var, int i2);

    default long s() {
        long jA0 = o().a0();
        return lu0.c(mm9.d(jA0) / 2.0f, mm9.b(jA0) / 2.0f);
    }

    void y(vl7 vl7Var, ss0 ss0Var, float f, i03 i03Var);

    void z(long j, long j2, long j3, long j4, i03 i03Var);
}
