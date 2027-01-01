package androidx.datastore.preferences.protobuf;

import defpackage.ac1;
import defpackage.eq0;
import defpackage.g45;
import defpackage.h45;
import defpackage.ib8;
import defpackage.j06;
import defpackage.lh3;
import defpackage.mq3;
import defpackage.p69;
import defpackage.wz4;
import defpackage.xx2;
import defpackage.yb1;
import defpackage.zg0;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    public final yb1 a;
    public int b;
    public int c;
    public int d = 0;

    public i(yb1 yb1Var) {
        Charset charset = h45.a;
        this.a = yb1Var;
        yb1Var.b = this;
    }

    public static void y(int i2) throws InvalidProtocolBufferException {
        if ((i2 & 3) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    public static void z(int i2) throws InvalidProtocolBufferException {
        if ((i2 & 7) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    public final int a() {
        int i2 = this.d;
        if (i2 != 0) {
            this.b = i2;
            this.d = 0;
        } else {
            this.b = this.a.x();
        }
        int i3 = this.b;
        if (i3 == 0 || i3 == this.c) {
            return Integer.MAX_VALUE;
        }
        return i3 >>> 3;
    }

    public final void b(Object obj, p69 p69Var, lh3 lh3Var) {
        int i2 = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        try {
            p69Var.h(obj, this, lh3Var);
            if (this.b != this.c) {
                throw InvalidProtocolBufferException.parseFailure();
            }
            this.c = i2;
        } catch (Throwable th) {
            this.c = i2;
            throw th;
        }
    }

    public final void c(Object obj, p69 p69Var, lh3 lh3Var) throws InvalidProtocolBufferException {
        yb1 yb1Var = this.a;
        int iY = yb1Var.y();
        if (yb1Var.a >= 100) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int iH = yb1Var.h(iY);
        yb1Var.a++;
        p69Var.h(obj, this, lh3Var);
        yb1Var.a(0);
        yb1Var.a--;
        yb1Var.g(iH);
    }

    public final void d(g45 g45Var) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z = g45Var instanceof eq0;
        int i2 = this.b;
        yb1 yb1Var = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 0) {
                do {
                    g45Var.add(Boolean.valueOf(yb1Var.i()));
                    if (yb1Var.e()) {
                        return;
                    } else {
                        iX = yb1Var.x();
                    }
                } while (iX == this.b);
                this.d = iX;
                return;
            }
            if (i3 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = yb1Var.d() + yb1Var.y();
            do {
                g45Var.add(Boolean.valueOf(yb1Var.i()));
            } while (yb1Var.d() < iD);
            v(iD);
            return;
        }
        eq0 eq0Var = (eq0) g45Var;
        int i4 = i2 & 7;
        if (i4 == 0) {
            do {
                eq0Var.addBoolean(yb1Var.i());
                if (yb1Var.e()) {
                    return;
                } else {
                    iX2 = yb1Var.x();
                }
            } while (iX2 == this.b);
            this.d = iX2;
            return;
        }
        if (i4 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD2 = yb1Var.d() + yb1Var.y();
        do {
            eq0Var.addBoolean(yb1Var.i());
        } while (yb1Var.d() < iD2);
        v(iD2);
    }

    public final ByteString e() throws InvalidProtocolBufferException.InvalidWireTypeException {
        w(2);
        return this.a.j();
    }

    public final void f(g45 g45Var) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iX;
        if ((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            g45Var.add(e());
            yb1 yb1Var = this.a;
            if (yb1Var.e()) {
                return;
            } else {
                iX = yb1Var.x();
            }
        } while (iX == this.b);
        this.d = iX;
    }

    public final void g(g45 g45Var) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z = g45Var instanceof xx2;
        int i2 = this.b;
        yb1 yb1Var = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 1) {
                do {
                    g45Var.add(Double.valueOf(yb1Var.k()));
                    if (yb1Var.e()) {
                        return;
                    } else {
                        iX = yb1Var.x();
                    }
                } while (iX == this.b);
                this.d = iX;
                return;
            }
            if (i3 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iY = yb1Var.y();
            z(iY);
            int iD = yb1Var.d() + iY;
            do {
                g45Var.add(Double.valueOf(yb1Var.k()));
            } while (yb1Var.d() < iD);
            return;
        }
        xx2 xx2Var = (xx2) g45Var;
        int i4 = i2 & 7;
        if (i4 == 1) {
            do {
                xx2Var.addDouble(yb1Var.k());
                if (yb1Var.e()) {
                    return;
                } else {
                    iX2 = yb1Var.x();
                }
            } while (iX2 == this.b);
            this.d = iX2;
            return;
        }
        if (i4 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iY2 = yb1Var.y();
        z(iY2);
        int iD2 = yb1Var.d() + iY2;
        do {
            xx2Var.addDouble(yb1Var.k());
        } while (yb1Var.d() < iD2);
    }

    public final void h(g45 g45Var) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z = g45Var instanceof wz4;
        int i2 = this.b;
        yb1 yb1Var = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 0) {
                do {
                    g45Var.add(Integer.valueOf(yb1Var.l()));
                    if (yb1Var.e()) {
                        return;
                    } else {
                        iX = yb1Var.x();
                    }
                } while (iX == this.b);
                this.d = iX;
                return;
            }
            if (i3 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = yb1Var.d() + yb1Var.y();
            do {
                g45Var.add(Integer.valueOf(yb1Var.l()));
            } while (yb1Var.d() < iD);
            v(iD);
            return;
        }
        wz4 wz4Var = (wz4) g45Var;
        int i4 = i2 & 7;
        if (i4 == 0) {
            do {
                wz4Var.addInt(yb1Var.l());
                if (yb1Var.e()) {
                    return;
                } else {
                    iX2 = yb1Var.x();
                }
            } while (iX2 == this.b);
            this.d = iX2;
            return;
        }
        if (i4 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD2 = yb1Var.d() + yb1Var.y();
        do {
            wz4Var.addInt(yb1Var.l());
        } while (yb1Var.d() < iD2);
        v(iD2);
    }

    public final Object i(WireFormat$FieldType wireFormat$FieldType, Class cls, lh3 lh3Var) throws InvalidProtocolBufferException {
        int i2 = ac1.a[wireFormat$FieldType.ordinal()];
        yb1 yb1Var = this.a;
        switch (i2) {
            case 1:
                w(0);
                return Boolean.valueOf(yb1Var.i());
            case 2:
                return e();
            case 3:
                w(1);
                return Double.valueOf(yb1Var.k());
            case 4:
                w(0);
                return Integer.valueOf(yb1Var.l());
            case 5:
                w(5);
                return Integer.valueOf(yb1Var.m());
            case 6:
                w(1);
                return Long.valueOf(yb1Var.n());
            case 7:
                w(5);
                return Float.valueOf(yb1Var.o());
            case 8:
                w(0);
                return Integer.valueOf(yb1Var.p());
            case 9:
                w(0);
                return Long.valueOf(yb1Var.q());
            case 10:
                w(2);
                p69 p69VarA = ib8.c.a(cls);
                n nVarC = p69VarA.c();
                c(nVarC, p69VarA, lh3Var);
                p69VarA.b(nVarC);
                return nVarC;
            case 11:
                w(5);
                return Integer.valueOf(yb1Var.r());
            case 12:
                w(1);
                return Long.valueOf(yb1Var.s());
            case 13:
                w(0);
                return Integer.valueOf(yb1Var.t());
            case 14:
                w(0);
                return Long.valueOf(yb1Var.u());
            case 15:
                w(2);
                return yb1Var.w();
            case 16:
                w(0);
                return Integer.valueOf(yb1Var.y());
            case 17:
                w(0);
                return Long.valueOf(yb1Var.z());
            default:
                zg0.p("unsupported field type.");
                return null;
        }
    }

    public final void j(g45 g45Var) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z = g45Var instanceof wz4;
        int i2 = this.b;
        yb1 yb1Var = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 2) {
                int iY = yb1Var.y();
                y(iY);
                int iD = yb1Var.d() + iY;
                do {
                    g45Var.add(Integer.valueOf(yb1Var.m()));
                } while (yb1Var.d() < iD);
                return;
            }
            if (i3 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                g45Var.add(Integer.valueOf(yb1Var.m()));
                if (yb1Var.e()) {
                    return;
                } else {
                    iX = yb1Var.x();
                }
            } while (iX == this.b);
            this.d = iX;
            return;
        }
        wz4 wz4Var = (wz4) g45Var;
        int i4 = i2 & 7;
        if (i4 == 2) {
            int iY2 = yb1Var.y();
            y(iY2);
            int iD2 = yb1Var.d() + iY2;
            do {
                wz4Var.addInt(yb1Var.m());
            } while (yb1Var.d() < iD2);
            return;
        }
        if (i4 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            wz4Var.addInt(yb1Var.m());
            if (yb1Var.e()) {
                return;
            } else {
                iX2 = yb1Var.x();
            }
        } while (iX2 == this.b);
        this.d = iX2;
    }

    public final void k(g45 g45Var) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z = g45Var instanceof j06;
        int i2 = this.b;
        yb1 yb1Var = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 1) {
                do {
                    g45Var.add(Long.valueOf(yb1Var.n()));
                    if (yb1Var.e()) {
                        return;
                    } else {
                        iX = yb1Var.x();
                    }
                } while (iX == this.b);
                this.d = iX;
                return;
            }
            if (i3 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iY = yb1Var.y();
            z(iY);
            int iD = yb1Var.d() + iY;
            do {
                g45Var.add(Long.valueOf(yb1Var.n()));
            } while (yb1Var.d() < iD);
            return;
        }
        j06 j06Var = (j06) g45Var;
        int i4 = i2 & 7;
        if (i4 == 1) {
            do {
                j06Var.addLong(yb1Var.n());
                if (yb1Var.e()) {
                    return;
                } else {
                    iX2 = yb1Var.x();
                }
            } while (iX2 == this.b);
            this.d = iX2;
            return;
        }
        if (i4 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iY2 = yb1Var.y();
        z(iY2);
        int iD2 = yb1Var.d() + iY2;
        do {
            j06Var.addLong(yb1Var.n());
        } while (yb1Var.d() < iD2);
    }

    public final void l(g45 g45Var) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z = g45Var instanceof mq3;
        int i2 = this.b;
        yb1 yb1Var = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 2) {
                int iY = yb1Var.y();
                y(iY);
                int iD = yb1Var.d() + iY;
                do {
                    g45Var.add(Float.valueOf(yb1Var.o()));
                } while (yb1Var.d() < iD);
                return;
            }
            if (i3 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                g45Var.add(Float.valueOf(yb1Var.o()));
                if (yb1Var.e()) {
                    return;
                } else {
                    iX = yb1Var.x();
                }
            } while (iX == this.b);
            this.d = iX;
            return;
        }
        mq3 mq3Var = (mq3) g45Var;
        int i4 = i2 & 7;
        if (i4 == 2) {
            int iY2 = yb1Var.y();
            y(iY2);
            int iD2 = yb1Var.d() + iY2;
            do {
                mq3Var.addFloat(yb1Var.o());
            } while (yb1Var.d() < iD2);
            return;
        }
        if (i4 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            mq3Var.addFloat(yb1Var.o());
            if (yb1Var.e()) {
                return;
            } else {
                iX2 = yb1Var.x();
            }
        } while (iX2 == this.b);
        this.d = iX2;
    }

    public final void m(g45 g45Var) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z = g45Var instanceof wz4;
        int i2 = this.b;
        yb1 yb1Var = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 0) {
                do {
                    g45Var.add(Integer.valueOf(yb1Var.p()));
                    if (yb1Var.e()) {
                        return;
                    } else {
                        iX = yb1Var.x();
                    }
                } while (iX == this.b);
                this.d = iX;
                return;
            }
            if (i3 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = yb1Var.d() + yb1Var.y();
            do {
                g45Var.add(Integer.valueOf(yb1Var.p()));
            } while (yb1Var.d() < iD);
            v(iD);
            return;
        }
        wz4 wz4Var = (wz4) g45Var;
        int i4 = i2 & 7;
        if (i4 == 0) {
            do {
                wz4Var.addInt(yb1Var.p());
                if (yb1Var.e()) {
                    return;
                } else {
                    iX2 = yb1Var.x();
                }
            } while (iX2 == this.b);
            this.d = iX2;
            return;
        }
        if (i4 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD2 = yb1Var.d() + yb1Var.y();
        do {
            wz4Var.addInt(yb1Var.p());
        } while (yb1Var.d() < iD2);
        v(iD2);
    }

    public final void n(g45 g45Var) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z = g45Var instanceof j06;
        int i2 = this.b;
        yb1 yb1Var = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 0) {
                do {
                    g45Var.add(Long.valueOf(yb1Var.q()));
                    if (yb1Var.e()) {
                        return;
                    } else {
                        iX = yb1Var.x();
                    }
                } while (iX == this.b);
                this.d = iX;
                return;
            }
            if (i3 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = yb1Var.d() + yb1Var.y();
            do {
                g45Var.add(Long.valueOf(yb1Var.q()));
            } while (yb1Var.d() < iD);
            v(iD);
            return;
        }
        j06 j06Var = (j06) g45Var;
        int i4 = i2 & 7;
        if (i4 == 0) {
            do {
                j06Var.addLong(yb1Var.q());
                if (yb1Var.e()) {
                    return;
                } else {
                    iX2 = yb1Var.x();
                }
            } while (iX2 == this.b);
            this.d = iX2;
            return;
        }
        if (i4 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD2 = yb1Var.d() + yb1Var.y();
        do {
            j06Var.addLong(yb1Var.q());
        } while (yb1Var.d() < iD2);
        v(iD2);
    }

    public final void o(g45 g45Var) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z = g45Var instanceof wz4;
        int i2 = this.b;
        yb1 yb1Var = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 2) {
                int iY = yb1Var.y();
                y(iY);
                int iD = yb1Var.d() + iY;
                do {
                    g45Var.add(Integer.valueOf(yb1Var.r()));
                } while (yb1Var.d() < iD);
                return;
            }
            if (i3 != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            do {
                g45Var.add(Integer.valueOf(yb1Var.r()));
                if (yb1Var.e()) {
                    return;
                } else {
                    iX = yb1Var.x();
                }
            } while (iX == this.b);
            this.d = iX;
            return;
        }
        wz4 wz4Var = (wz4) g45Var;
        int i4 = i2 & 7;
        if (i4 == 2) {
            int iY2 = yb1Var.y();
            y(iY2);
            int iD2 = yb1Var.d() + iY2;
            do {
                wz4Var.addInt(yb1Var.r());
            } while (yb1Var.d() < iD2);
            return;
        }
        if (i4 != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            wz4Var.addInt(yb1Var.r());
            if (yb1Var.e()) {
                return;
            } else {
                iX2 = yb1Var.x();
            }
        } while (iX2 == this.b);
        this.d = iX2;
    }

    public final void p(g45 g45Var) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z = g45Var instanceof j06;
        int i2 = this.b;
        yb1 yb1Var = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 1) {
                do {
                    g45Var.add(Long.valueOf(yb1Var.s()));
                    if (yb1Var.e()) {
                        return;
                    } else {
                        iX = yb1Var.x();
                    }
                } while (iX == this.b);
                this.d = iX;
                return;
            }
            if (i3 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iY = yb1Var.y();
            z(iY);
            int iD = yb1Var.d() + iY;
            do {
                g45Var.add(Long.valueOf(yb1Var.s()));
            } while (yb1Var.d() < iD);
            return;
        }
        j06 j06Var = (j06) g45Var;
        int i4 = i2 & 7;
        if (i4 == 1) {
            do {
                j06Var.addLong(yb1Var.s());
                if (yb1Var.e()) {
                    return;
                } else {
                    iX2 = yb1Var.x();
                }
            } while (iX2 == this.b);
            this.d = iX2;
            return;
        }
        if (i4 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iY2 = yb1Var.y();
        z(iY2);
        int iD2 = yb1Var.d() + iY2;
        do {
            j06Var.addLong(yb1Var.s());
        } while (yb1Var.d() < iD2);
    }

    public final void q(g45 g45Var) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z = g45Var instanceof wz4;
        int i2 = this.b;
        yb1 yb1Var = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 0) {
                do {
                    g45Var.add(Integer.valueOf(yb1Var.t()));
                    if (yb1Var.e()) {
                        return;
                    } else {
                        iX = yb1Var.x();
                    }
                } while (iX == this.b);
                this.d = iX;
                return;
            }
            if (i3 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = yb1Var.d() + yb1Var.y();
            do {
                g45Var.add(Integer.valueOf(yb1Var.t()));
            } while (yb1Var.d() < iD);
            v(iD);
            return;
        }
        wz4 wz4Var = (wz4) g45Var;
        int i4 = i2 & 7;
        if (i4 == 0) {
            do {
                wz4Var.addInt(yb1Var.t());
                if (yb1Var.e()) {
                    return;
                } else {
                    iX2 = yb1Var.x();
                }
            } while (iX2 == this.b);
            this.d = iX2;
            return;
        }
        if (i4 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD2 = yb1Var.d() + yb1Var.y();
        do {
            wz4Var.addInt(yb1Var.t());
        } while (yb1Var.d() < iD2);
        v(iD2);
    }

    public final void r(g45 g45Var) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z = g45Var instanceof j06;
        int i2 = this.b;
        yb1 yb1Var = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 0) {
                do {
                    g45Var.add(Long.valueOf(yb1Var.u()));
                    if (yb1Var.e()) {
                        return;
                    } else {
                        iX = yb1Var.x();
                    }
                } while (iX == this.b);
                this.d = iX;
                return;
            }
            if (i3 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = yb1Var.d() + yb1Var.y();
            do {
                g45Var.add(Long.valueOf(yb1Var.u()));
            } while (yb1Var.d() < iD);
            v(iD);
            return;
        }
        j06 j06Var = (j06) g45Var;
        int i4 = i2 & 7;
        if (i4 == 0) {
            do {
                j06Var.addLong(yb1Var.u());
                if (yb1Var.e()) {
                    return;
                } else {
                    iX2 = yb1Var.x();
                }
            } while (iX2 == this.b);
            this.d = iX2;
            return;
        }
        if (i4 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD2 = yb1Var.d() + yb1Var.y();
        do {
            j06Var.addLong(yb1Var.u());
        } while (yb1Var.d() < iD2);
        v(iD2);
    }

    public final void s(g45 g45Var, boolean z) throws InvalidProtocolBufferException.InvalidWireTypeException {
        String strV;
        int iX;
        if ((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            yb1 yb1Var = this.a;
            if (z) {
                w(2);
                strV = yb1Var.w();
            } else {
                w(2);
                strV = yb1Var.v();
            }
            g45Var.add(strV);
            if (yb1Var.e()) {
                return;
            } else {
                iX = yb1Var.x();
            }
        } while (iX == this.b);
        this.d = iX;
    }

    public final void t(g45 g45Var) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z = g45Var instanceof wz4;
        int i2 = this.b;
        yb1 yb1Var = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 0) {
                do {
                    g45Var.add(Integer.valueOf(yb1Var.y()));
                    if (yb1Var.e()) {
                        return;
                    } else {
                        iX = yb1Var.x();
                    }
                } while (iX == this.b);
                this.d = iX;
                return;
            }
            if (i3 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = yb1Var.d() + yb1Var.y();
            do {
                g45Var.add(Integer.valueOf(yb1Var.y()));
            } while (yb1Var.d() < iD);
            v(iD);
            return;
        }
        wz4 wz4Var = (wz4) g45Var;
        int i4 = i2 & 7;
        if (i4 == 0) {
            do {
                wz4Var.addInt(yb1Var.y());
                if (yb1Var.e()) {
                    return;
                } else {
                    iX2 = yb1Var.x();
                }
            } while (iX2 == this.b);
            this.d = iX2;
            return;
        }
        if (i4 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD2 = yb1Var.d() + yb1Var.y();
        do {
            wz4Var.addInt(yb1Var.y());
        } while (yb1Var.d() < iD2);
        v(iD2);
    }

    public final void u(g45 g45Var) throws InvalidProtocolBufferException {
        int iX;
        int iX2;
        boolean z = g45Var instanceof j06;
        int i2 = this.b;
        yb1 yb1Var = this.a;
        if (!z) {
            int i3 = i2 & 7;
            if (i3 == 0) {
                do {
                    g45Var.add(Long.valueOf(yb1Var.z()));
                    if (yb1Var.e()) {
                        return;
                    } else {
                        iX = yb1Var.x();
                    }
                } while (iX == this.b);
                this.d = iX;
                return;
            }
            if (i3 != 2) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            int iD = yb1Var.d() + yb1Var.y();
            do {
                g45Var.add(Long.valueOf(yb1Var.z()));
            } while (yb1Var.d() < iD);
            v(iD);
            return;
        }
        j06 j06Var = (j06) g45Var;
        int i4 = i2 & 7;
        if (i4 == 0) {
            do {
                j06Var.addLong(yb1Var.z());
                if (yb1Var.e()) {
                    return;
                } else {
                    iX2 = yb1Var.x();
                }
            } while (iX2 == this.b);
            this.d = iX2;
            return;
        }
        if (i4 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int iD2 = yb1Var.d() + yb1Var.y();
        do {
            j06Var.addLong(yb1Var.z());
        } while (yb1Var.d() < iD2);
        v(iD2);
    }

    public final void v(int i2) throws InvalidProtocolBufferException {
        if (this.a.d() != i2) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    public final void w(int i2) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if ((this.b & 7) != i2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    public final boolean x() {
        int i2;
        yb1 yb1Var = this.a;
        if (yb1Var.e() || (i2 = this.b) == this.c) {
            return false;
        }
        return yb1Var.A(i2);
    }
}
