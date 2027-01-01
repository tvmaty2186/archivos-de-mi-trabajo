package defpackage;

import android.os.SharedMemory;
import android.system.ErrnoException;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class rz implements ug6, Closeable {
    public SharedMemory a;
    public ByteBuffer b;
    public final long c;

    public rz(int i2) {
        gf8.h(Boolean.valueOf(i2 > 0));
        try {
            SharedMemory sharedMemoryCreate = SharedMemory.create("AshmemMemoryChunk", i2);
            this.a = sharedMemoryCreate;
            this.b = sharedMemoryCreate.mapReadWrite();
            this.c = System.identityHashCode(this);
        } catch (ErrnoException e) {
            x7c.o("Fail to create AshmemMemory", e);
            throw null;
        }
    }

    public final void a(ug6 ug6Var, int i2) {
        if (!(ug6Var instanceof rz)) {
            zg0.p("Cannot copy two incompatible MemoryChunks");
            return;
        }
        gf8.n(!isClosed());
        rz rzVar = (rz) ug6Var;
        gf8.n(!rzVar.isClosed());
        this.b.getClass();
        rzVar.b.getClass();
        gf8.k(0, rzVar.getSize(), 0, i2, getSize());
        this.b.position(0);
        rzVar.b.position(0);
        byte[] bArr = new byte[i2];
        this.b.get(bArr, 0, i2);
        rzVar.b.put(bArr, 0, i2);
    }

    @Override // defpackage.ug6, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (!isClosed()) {
                SharedMemory sharedMemory = this.a;
                if (sharedMemory != null) {
                    sharedMemory.close();
                }
                ByteBuffer byteBuffer = this.b;
                if (byteBuffer != null) {
                    SharedMemory.unmap(byteBuffer);
                }
                this.b = null;
                this.a = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.ug6
    public final long d() {
        return this.c;
    }

    @Override // defpackage.ug6
    public final int getSize() {
        this.a.getClass();
        return this.a.getSize();
    }

    @Override // defpackage.ug6
    public final synchronized int h(int i2, int i3, int i4, byte[] bArr) {
        int iD;
        this.b.getClass();
        iD = gf8.d(i2, i4, getSize());
        gf8.k(i2, bArr.length, i3, iD, getSize());
        this.b.position(i2);
        this.b.get(bArr, i3, iD);
        return iD;
    }

    @Override // defpackage.ug6
    public final synchronized int i(int i2, int i3, int i4, byte[] bArr) {
        int iD;
        this.b.getClass();
        iD = gf8.d(i2, i4, getSize());
        gf8.k(i2, bArr.length, i3, iD, getSize());
        this.b.position(i2);
        this.b.put(bArr, i3, iD);
        return iD;
    }

    @Override // defpackage.ug6
    public final synchronized boolean isClosed() {
        return this.b == null || this.a == null;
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
        if (i2 >= getSize()) {
            z = false;
        }
        gf8.h(Boolean.valueOf(z));
        this.b.getClass();
        return this.b.get(i2);
    }
}
