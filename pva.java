package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class pva extends wva {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pva(Unsafe unsafe, int i2) {
        super(unsafe);
        this.b = i2;
    }

    @Override // defpackage.wva
    public final void c(long j, byte[] bArr, long j2, long j3) {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // defpackage.wva
    public final boolean d(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (zva.f4778h) {
                    if (zva.h(j, obj) == 0) {
                        return false;
                    }
                } else if (zva.i(j, obj) == 0) {
                    return false;
                }
                return true;
            default:
                if (zva.f4778h) {
                    if (zva.h(j, obj) == 0) {
                        return false;
                    }
                } else if (zva.i(j, obj) == 0) {
                    return false;
                }
                return true;
        }
    }

    @Override // defpackage.wva
    public final byte e(long j) {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // defpackage.wva
    public final byte f(long j, Object obj) {
        switch (this.b) {
            case 0:
                return zva.f4778h ? zva.h(j, obj) : zva.i(j, obj);
            default:
                return zva.f4778h ? zva.h(j, obj) : zva.i(j, obj);
        }
    }

    @Override // defpackage.wva
    public final double g(long j, Object obj) {
        switch (this.b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(k(j, obj));
    }

    @Override // defpackage.wva
    public final float h(long j, Object obj) {
        switch (this.b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(i(j, obj));
    }

    @Override // defpackage.wva
    public final long j(long j) {
        switch (this.b) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // defpackage.wva
    public final void n(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!zva.f4778h) {
                    zva.n(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    zva.m(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!zva.f4778h) {
                    zva.n(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    zva.m(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // defpackage.wva
    public final void o(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!zva.f4778h) {
                    zva.n(obj, j, b);
                } else {
                    zva.m(obj, j, b);
                }
                break;
            default:
                if (!zva.f4778h) {
                    zva.n(obj, j, b);
                } else {
                    zva.m(obj, j, b);
                }
                break;
        }
    }

    @Override // defpackage.wva
    public final void p(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                s(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                s(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // defpackage.wva
    public final void q(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                r(Float.floatToIntBits(f), j, obj);
                break;
            default:
                r(Float.floatToIntBits(f), j, obj);
                break;
        }
    }

    @Override // defpackage.wva
    public final boolean v() {
        switch (this.b) {
        }
        return false;
    }
}
