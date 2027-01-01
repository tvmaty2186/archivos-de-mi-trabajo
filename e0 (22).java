package com.facebook.internal;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class e0 extends OutputStream {
    public final FileOutputStream a;
    public final h0 b;

    public e0(FileOutputStream fileOutputStream, h0 h0Var) {
        this.a = fileOutputStream;
        this.b = h0Var;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        h0 h0Var = this.b;
        try {
            this.a.close();
        } finally {
            h0Var.a();
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        this.a.flush();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i2, int i3) throws IOException {
        bArr.getClass();
        this.a.write(bArr, i2, i3);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        bArr.getClass();
        this.a.write(bArr);
    }

    @Override // java.io.OutputStream
    public final void write(int i2) throws IOException {
        this.a.write(i2);
    }
}
