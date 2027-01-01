package com.explorestack.protobuf;

import defpackage.n69;
import defpackage.nv0;
import defpackage.zva;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class n extends nv0 {
    public static final Logger a = Logger.getLogger(n.class.getName());
    public static final boolean b = zva.e;

    public static int c(int i2) {
        return t(i2) + 1;
    }

    public static int d(int i2, ByteString byteString) {
        return e(byteString) + t(i2);
    }

    public static int e(ByteString byteString) {
        int size = byteString.size();
        return v(size) + size;
    }

    public static int f(int i2) {
        return t(i2) + 8;
    }

    public static int g(int i2, int i3) {
        return m(i3) + t(i2);
    }

    public static int h(int i2) {
        return t(i2) + 4;
    }

    public static int i(int i2) {
        return t(i2) + 8;
    }

    public static int j(int i2) {
        return t(i2) + 4;
    }

    public static int k(int i2, MessageLite messageLite, n69 n69Var) {
        return ((b) messageLite).getSerializedSize(n69Var) + (t(i2) * 2);
    }

    public static int l(int i2, int i3) {
        return m(i3) + t(i2);
    }

    public static int m(int i2) {
        if (i2 >= 0) {
            return v(i2);
        }
        return 10;
    }

    public static int n(int i2, long j) {
        return x(j) + t(i2);
    }

    public static int o(int i2, MessageLite messageLite) {
        return p(messageLite) + t(i2);
    }

    public static int p(MessageLite messageLite) {
        int serializedSize = messageLite.getSerializedSize();
        return v(serializedSize) + serializedSize;
    }

    public static int q(int i2, int i3) {
        return v((i3 >> 31) ^ (i3 << 1)) + t(i2);
    }

    public static int r(int i2, String str) {
        return s(str) + t(i2);
    }

    public static int s(String str) {
        int length;
        try {
            length = n5.d(str);
        } catch (Utf8$UnpairedSurrogateException unused) {
            length = str.getBytes(w3.a).length;
        }
        return v(length) + length;
    }

    public static int t(int i2) {
        return v(i2 << 3);
    }

    public static int u(int i2, int i3) {
        return v(i3) + t(i2);
    }

    public static int v(int i2) {
        if ((i2 & (-128)) == 0) {
            return 1;
        }
        if ((i2 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i2) == 0) {
            return 3;
        }
        return (i2 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int w(int i2, long j) {
        return x(j) + t(i2);
    }

    public static int x(long j) {
        int i2;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i2 = 6;
        } else {
            i2 = 2;
        }
        if (((-2097152) & j) != 0) {
            i2 += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i2 + 1 : i2;
    }

    public abstract void A(byte b2);

    public abstract void B(int i2, boolean z);

    public abstract void C(int i2, byte[] bArr);

    public abstract void D(int i2, ByteString byteString);

    public abstract void E(ByteString byteString);

    public final void F(int i2, double d) {
        I(i2, Double.doubleToRawLongBits(d));
    }

    public abstract void G(int i2, int i3);

    public abstract void H(int i2);

    public abstract void I(int i2, long j);

    public abstract void J(long j);

    public final void K(int i2, float f) {
        G(i2, Float.floatToRawIntBits(f));
    }

    public abstract void L(int i2, int i3);

    public abstract void M(int i2);

    public abstract void N(int i2, MessageLite messageLite);

    public abstract void O(MessageLite messageLite);

    public abstract void P(int i2, MessageLite messageLite);

    public abstract void Q(int i2, ByteString byteString);

    public abstract void R(int i2, String str);

    public abstract void S(String str);

    public abstract void T(int i2, int i3);

    public abstract void U(int i2, int i3);

    public abstract void V(int i2);

    public abstract void W(int i2, long j);

    public abstract void X(long j);

    public final void y(String str, Utf8$UnpairedSurrogateException utf8$UnpairedSurrogateException) throws CodedOutputStream$OutOfSpaceException {
        a.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) utf8$UnpairedSurrogateException);
        byte[] bytes = str.getBytes(w3.a);
        try {
            V(bytes.length);
            b(bytes, 0, bytes.length);
        } catch (CodedOutputStream$OutOfSpaceException e) {
            throw e;
        } catch (IndexOutOfBoundsException e2) {
            throw new CodedOutputStream$OutOfSpaceException(e2);
        }
    }

    public abstract int z();
}
