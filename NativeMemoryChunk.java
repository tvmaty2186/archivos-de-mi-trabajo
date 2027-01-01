package com.facebook.imagepipeline.memory;

import defpackage.gf8;
import defpackage.iw6;
import defpackage.qx2;
import defpackage.ug6;
import defpackage.zg0;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@qx2
public class NativeMemoryChunk implements ug6, Closeable {
    public final long a;
    public final int b;
    public boolean c;

    static {
        iw6.H("imagepipeline");
    }

    public NativeMemoryChunk(int i2) {
        gf8.h(Boolean.valueOf(i2 > 0));
        this.b = i2;
        this.a = nativeAllocate(i2);
        this.c = false;
    }

    @qx2
    private static native long nativeAllocate(int i2);

    @qx2
    private static native void nativeCopyFromByteArray(long j, byte[] bArr, int i2, int i3);

    @qx2
    private static native void nativeCopyToByteArray(long j, byte[] bArr, int i2, int i3);

    @qx2
    private static native void nativeFree(long j);

    @qx2
    private static native void nativeMemcpy(long j, long j2, int i2);

    @qx2
    private static native byte nativeReadByte(long j);

    public final void a(ug6 ug6Var, int i2) {
        if (!(ug6Var instanceof NativeMemoryChunk)) {
            zg0.p("Cannot copy two incompatible MemoryChunks");
            return;
        }
        gf8.n(!isClosed());
        NativeMemoryChunk nativeMemoryChunk = (NativeMemoryChunk) ug6Var;
        gf8.n(!nativeMemoryChunk.isClosed());
        gf8.k(0, nativeMemoryChunk.b, 0, i2, this.b);
        nativeMemcpy(nativeMemoryChunk.a, this.a, i2);
    }

    @Override // defpackage.ug6, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (!this.c) {
            this.c = true;
            nativeFree(this.a);
        }
    }

    @Override // defpackage.ug6
    public final long d() {
        return this.a;
    }

    public final void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        Integer.toHexString(System.identityHashCode(this));
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // defpackage.ug6
    public final int getSize() {
        return this.b;
    }

    @Override // defpackage.ug6
    public final synchronized int h(int i2, int i3, int i4, byte[] bArr) {
        int iD;
        gf8.n(!isClosed());
        iD = gf8.d(i2, i4, this.b);
        gf8.k(i2, bArr.length, i3, iD, this.b);
        nativeCopyToByteArray(this.a + ((long) i2), bArr, i3, iD);
        return iD;
    }

    @Override // defpackage.ug6
    public final synchronized int i(int i2, int i3, int i4, byte[] bArr) {
        int iD;
        gf8.n(!isClosed());
        iD = gf8.d(i2, i4, this.b);
        gf8.k(i2, bArr.length, i3, iD, this.b);
        nativeCopyFromByteArray(this.a + ((long) i2), bArr, i3, iD);
        return iD;
    }

    @Override // defpackage.ug6
    public final synchronized boolean isClosed() {
        return this.c;
    }

    @Override // defpackage.ug6
    public final void k(ug6 ug6Var, int i2) {
        ug6Var.getClass();
        if (ug6Var.d() == this.a) {
            Integer.toHexString(System.identityHashCode(this));
            Integer.toHexString(System.identityHashCode(ug6Var));
            Long.toHexString(this.a);
            gf8.h(Boolean.FALSE);
        }
        if (ug6Var.d() < this.a) {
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
        return nativeReadByte(this.a + ((long) i2));
    }

    public NativeMemoryChunk() {
        this.b = 0;
        this.a = 0L;
        this.c = true;
    }
}
