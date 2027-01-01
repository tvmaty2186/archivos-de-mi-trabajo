package com.facebook.internal;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 extends InputStream {
    public final o0 a;
    public final BufferedOutputStream b;

    public f0(o0 o0Var, BufferedOutputStream bufferedOutputStream) {
        this.a = o0Var;
        this.b = bufferedOutputStream;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        BufferedOutputStream bufferedOutputStream = this.b;
        try {
            this.a.close();
        } finally {
            bufferedOutputStream.close();
        }
    }

    @Override // java.io.InputStream
    public final void mark(int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        bArr.getClass();
        int i2 = this.a.read(bArr);
        if (i2 > 0) {
            this.b.write(bArr, 0, i2);
        }
        return i2;
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        int i2;
        byte[] bArr = new byte[1024];
        long j2 = 0;
        while (j2 < j && (i2 = read(bArr, 0, (int) Math.min(j - j2, 1024L))) >= 0) {
            j2 += (long) i2;
        }
        return j2;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i2 = this.a.read();
        if (i2 >= 0) {
            this.b.write(i2);
        }
        return i2;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        bArr.getClass();
        int i4 = this.a.read(bArr, i2, i3);
        if (i4 > 0) {
            this.b.write(bArr, i2, i4);
        }
        return i4;
    }
}
