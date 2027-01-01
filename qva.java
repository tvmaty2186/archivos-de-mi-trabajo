package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class qva extends xva {
    public qva(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // defpackage.xva
    public final void c(long j, byte[] bArr, long j2, long j3) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.xva
    public final void d(byte[] bArr, long j, long j2, long j3) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.xva
    public final boolean e(long j, Object obj) {
        if (awa.f302h) {
            return awa.h(j, obj) != 0;
        }
        return awa.i(j, obj) != 0;
    }

    @Override // defpackage.xva
    public final byte f(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.xva
    public final double g(long j, Object obj) {
        return Double.longBitsToDouble(j(j, obj));
    }

    @Override // defpackage.xva
    public final float h(long j, Object obj) {
        return Float.intBitsToFloat(i(j, obj));
    }

    @Override // defpackage.xva
    public final void m(Object obj, long j, boolean z) {
        if (awa.f302h) {
            awa.m(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            awa.n(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // defpackage.xva
    public final void n(byte b, long j) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.xva
    public final void o(Object obj, long j, byte b) {
        if (awa.f302h) {
            awa.m(obj, j, b);
        } else {
            awa.n(obj, j, b);
        }
    }

    @Override // defpackage.xva
    public final void p(Object obj, long j, double d) {
        s(obj, j, Double.doubleToLongBits(d));
    }

    @Override // defpackage.xva
    public final void q(Object obj, long j, float f) {
        r(Float.floatToIntBits(f), j, obj);
    }

    @Override // defpackage.xva
    public final boolean u() {
        return false;
    }
}
