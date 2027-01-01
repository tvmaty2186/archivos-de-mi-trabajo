package defpackage;

import java.io.Closeable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class dt0 implements ug6, Closeable {
    public ByteBuffer a;
    public final int b;
    public final long c = System.identityHashCode(this);

    public dt0(int i2) {
        this.a = ByteBuffer.allocateDirect(i2);
        this.b = i2;
    }

    public final void a(ug6 ug6Var, int i2) {
        ByteBuffer byteBuffer;
        if (!(ug6Var instanceof dt0)) {
            zg0.p("Cannot copy two incompatible MemoryChunks");
            return;
        }
        gf8.n(!isClosed());
        dt0 dt0Var = (dt0) ug6Var;
        gf8.n(!dt0Var.isClosed());
        this.a.getClass();
        gf8.k(0, dt0Var.b, 0, i2, this.b);
        this.a.position(0);
        synchronized (dt0Var) {
            byteBuffer = dt0Var.a;
        }
        byteBuffer.getClass();
        byteBuffer.position(0);
        byte[] bArr = new byte[i2];
        this.a.get(bArr, 0, i2);
        byteBuffer.put(bArr, 0, i2);
    }

    @Override // defpackage.ug6, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.a = null;
    }

    @Override // defpackage.ug6
    public final long d() {
        return this.c;
    }

    @Override // defpackage.ug6
    public final int getSize() {
        return this.b;
    }

    @Override // defpackage.ug6
    public final synchronized int h(int i2, int i3, int i4, byte[] bArr) {
        int iD;
        gf8.n(!isClosed());
        this.a.getClass();
        iD = gf8.d(i2, i4, this.b);
        gf8.k(i2, bArr.length, i3, iD, this.b);
        this.a.position(i2);
        this.a.get(bArr, i3, iD);
        return iD;
    }

    @Override // defpackage.ug6
    public final synchronized int i(int i2, int i3, int i4, byte[] bArr) {
        int iD;
        gf8.n(!isClosed());
        this.a.getClass();
        iD = gf8.d(i2, i4, this.b);
        gf8.k(i2, bArr.length, i3, iD, this.b);
        this.a.position(i2);
        this.a.put(bArr, i3, iD);
        return iD;
    }

    @Override // defpackage.ug6
    public final synchronized boolean isClosed() {
        return this.a == null;
    }

    @Override // defpackage.ug6
    public final void k(ug6 ug6Var, int i2) {
        ug6Var.getClass();
        long jD = ug6Var.d();
        long j = this.c;
        if (jD == j) {
            Long.toHexString(j);
            Long.toHexString(ug6Var.d());
            gf8.h(Boolean.FALSE);
        }
        if (ug6Var.d() < this.c) {
            synchronized (ug6Var) {
                synchronized (this) {
                    a(ug6Var, i2);
                }
            }
        } else {
            synchronized (this) {
                synchronized (ug6Var) {
                    a(ug6Var, i2);
                }
            }
        }
    }

    @Override // defpackage.ug6
    public final synchronized byte m(int i2) {
        boolean z = true;
        gf8.n(!isClosed());
        gf8.h(Boolean.valueOf(i2 >= 0));
        if (i2 >= this.b) {
            z = false;
        }
        gf8.h(Boolean.valueOf(z));
        this.a.getClass();
        return this.a.get(i2);
    }
}
