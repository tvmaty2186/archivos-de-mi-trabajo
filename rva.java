package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class rva extends yva {
    public rva(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // defpackage.yva
    public final void c(long j, byte[] bArr, long j2, long j3) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.yva
    public final boolean d(long j, Object obj) {
        if (bwa.f386h) {
            return bwa.h(j, obj) != 0;
        }
        return bwa.i(j, obj) != 0;
    }

    @Override // defpackage.yva
    public final byte e(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.yva
    public final byte f(long j, Object obj) {
        return bwa.f386h ? bwa.h(j, obj) : bwa.i(j, obj);
    }

    @Override // defpackage.yva
    public final double g(long j, Object obj) {
        return Double.longBitsToDouble(k(j, obj));
    }

    @Override // defpackage.yva
    public final float h(long j, Object obj) {
        return Float.intBitsToFloat(i(j, obj));
    }

    @Override // defpackage.yva
    public final long j(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.yva
    public final void n(Object obj, long j, boolean z) {
        if (bwa.f386h) {
            bwa.l(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            bwa.m(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // defpackage.yva
    public final void o(Object obj, long j, byte b) {
        if (bwa.f386h) {
            bwa.l(obj, j, b);
        } else {
            bwa.m(obj, j, b);
        }
    }

    @Override // defpackage.yva
    public final void p(Object obj, long j, double d) {
        s(obj, j, Double.doubleToLongBits(d));
    }

    @Override // defpackage.yva
    public final void q(Object obj, long j, float f) {
        r(Float.floatToIntBits(f), j, obj);
    }

    @Override // defpackage.yva
    public final boolean v() {
        return false;
    }
}
