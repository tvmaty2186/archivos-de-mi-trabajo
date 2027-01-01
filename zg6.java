package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class zg6 implements Closeable {
    public final int a;
    public u62 b;

    public zg6(u62 u62Var, int i2) {
        u62Var.getClass();
        gf8.h(Boolean.valueOf(i2 >= 0 && i2 <= ((ug6) u62Var.r()).getSize()));
        this.b = u62Var.clone();
        this.a = i2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        u62.p(this.b);
        this.b = null;
    }

    public final synchronized void d() {
        synchronized (this) {
        }
        if (!u62.U(this.b)) {
            throw new RuntimeException() { // from class: com.facebook.common.memory.PooledByteBuffer$ClosedException
            };
        }
    }

    public final synchronized byte h(int i2) {
        d();
        gf8.h(Boolean.valueOf(i2 >= 0));
        gf8.h(Boolean.valueOf(i2 < this.a));
        this.b.getClass();
        return ((ug6) this.b.r()).m(i2);
    }

    public final synchronized void i(int i2, int i3, int i4, byte[] bArr) {
        d();
        gf8.h(Boolean.valueOf(i2 + i4 <= this.a));
        this.b.getClass();
        ((ug6) this.b.r()).h(i2, i3, i4, bArr);
    }

    public final synchronized int k() {
        d();
        return this.a;
    }
}
