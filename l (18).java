package androidx.datastore.preferences.protobuf;

import defpackage.aa4;
import defpackage.bwa;
import defpackage.gj6;
import defpackage.h45;
import defpackage.ov0;
import defpackage.p69;
import defpackage.yz0;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l extends ov0 {
    public static final Logger b = Logger.getLogger(l.class.getName());
    public static final boolean c = bwa.e;
    public aa4 a;

    public static int c(int i2, ByteString byteString) {
        int iG = g(i2);
        int size = byteString.size();
        return h(size) + size + iG;
    }

    public static int d(int i2) {
        return h((i2 >> 31) ^ (i2 << 1));
    }

    public static int e(long j) {
        return i((j >> 63) ^ (j << 1));
    }

    public static int f(String str) {
        int length;
        try {
            length = a0.d(str);
        } catch (Utf8$UnpairedSurrogateException unused) {
            length = str.getBytes(h45.a).length;
        }
        return h(length) + length;
    }

    public static int g(int i2) {
        return h(i2 << 3);
    }

    public static int h(int i2) {
        return yz0.a(i2, 9, 352) >>> 6;
    }

    public static int i(long j) {
        return yz0.b(9, 640, j) >>> 6;
    }

    public abstract void A(int i2, int i3);

    public abstract void B(int i2);

    public abstract void C(int i2, long j);

    public abstract void D(long j);

    public final void j(String str, Utf8$UnpairedSurrogateException utf8$UnpairedSurrogateException) throws CodedOutputStream$OutOfSpaceException {
        b.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) utf8$UnpairedSurrogateException);
        byte[] bytes = str.getBytes(h45.a);
        try {
            B(bytes.length);
            b(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(e);
        }
    }

    public abstract void k(byte b2);

    public abstract void l(int i2, boolean z);

    public abstract void m(int i2, byte[] bArr);

    public abstract void n(int i2, ByteString byteString);

    public abstract void o(ByteString byteString);

    public abstract void p(int i2, int i3);

    public abstract void q(int i2);

    public abstract void r(int i2, long j);

    public abstract void s(long j);

    public abstract void t(int i2, int i3);

    public abstract void u(int i2);

    public abstract void v(int i2, gj6 gj6Var, p69 p69Var);

    public abstract void w(gj6 gj6Var);

    public abstract void x(int i2, String str);

    public abstract void y(String str);

    public abstract void z(int i2, int i3);
}
