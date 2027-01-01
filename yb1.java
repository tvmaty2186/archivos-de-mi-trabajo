package defpackage;

import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.e;
import androidx.datastore.preferences.protobuf.i;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yb1 {
    public int a;
    public i b;

    public static int b(int i2) {
        return (-(i2 & 1)) ^ (i2 >>> 1);
    }

    public static long c(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static e f(byte[] bArr, int i2, int i3, boolean z) {
        e eVar = new e(bArr, i2, i3, z);
        try {
            eVar.h(i3);
            return eVar;
        } catch (InvalidProtocolBufferException e) {
            zg0.t(e);
            return null;
        }
    }

    public abstract boolean A(int i2);

    public final void B() throws InvalidProtocolBufferException {
        boolean zA;
        do {
            int iX = x();
            if (iX == 0) {
                return;
            }
            int i2 = this.a;
            if (i2 >= 100) {
                throw InvalidProtocolBufferException.recursionLimitExceeded();
            }
            this.a = i2 + 1;
            zA = A(iX);
            this.a--;
        } while (zA);
    }

    public abstract void a(int i2);

    public abstract int d();

    public abstract boolean e();

    public abstract void g(int i2);

    public abstract int h(int i2);

    public abstract boolean i();

    public abstract ByteString j();

    public abstract double k();

    public abstract int l();

    public abstract int m();

    public abstract long n();

    public abstract float o();

    public abstract int p();

    public abstract long q();

    public abstract int r();

    public abstract long s();

    public abstract int t();

    public abstract long u();

    public abstract String v();

    public abstract String w();

    public abstract int x();

    public abstract int y();

    public abstract long z();
}
