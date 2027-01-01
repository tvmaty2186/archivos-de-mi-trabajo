package org.brotli.dec;

import defpackage.dv9;
import defpackage.j2b;
import defpackage.js1;
import defpackage.zg0;
import defpackage.zu9;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class b extends InputStream {
    public final byte[] a;
    public int b;
    public int c;
    public final zu9 d;

    public b(InputStream inputStream) throws IOException {
        zu9 zu9Var = new zu9();
        this.d = zu9Var;
        if (inputStream == null) {
            zg0.p("source is null");
            throw null;
        }
        this.a = new byte[16384];
        this.b = 0;
        this.c = 0;
        try {
            zu9.a(zu9Var, inputStream);
        } catch (BrotliRuntimeException e) {
            throw new IOException("Brotli decoder initialization failed", e);
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        zu9 zu9Var = this.d;
        int i2 = zu9Var.a;
        if (i2 == 0) {
            j2b.h("State MUST be initialized");
            return;
        }
        if (i2 == 11) {
            return;
        }
        zu9Var.a = 11;
        a aVar = zu9Var.c;
        InputStream inputStream = aVar.d;
        aVar.d = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        zu9 zu9Var = this.d;
        if (i2 < 0) {
            zg0.p(dv9.h("Bad offset: ", i2));
            return 0;
        }
        if (i3 < 0) {
            zg0.p(dv9.h("Bad length: ", i3));
            return 0;
        }
        int i4 = i2 + i3;
        if (i4 > bArr.length) {
            j2b.f(bArr.length, js1.m(i4, "Buffer overflow: ", " > "));
            return 0;
        }
        if (i3 == 0) {
            return 0;
        }
        int iMax = Math.max(this.b - this.c, 0);
        if (iMax != 0) {
            iMax = Math.min(iMax, i3);
            System.arraycopy(this.a, this.c, bArr, i2, iMax);
            this.c += iMax;
            i2 += iMax;
            i3 -= iMax;
            if (i3 == 0) {
                return iMax;
            }
        }
        try {
            zu9Var.Y = bArr;
            zu9Var.T = i2;
            zu9Var.U = i3;
            zu9Var.V = 0;
            c.d(zu9Var);
            int i5 = zu9Var.V;
            if (i5 == 0) {
                return -1;
            }
            return i5 + iMax;
        } catch (BrotliRuntimeException e) {
            throw new IOException("Brotli stream decoding failed", e);
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i2 = this.c;
        int i3 = this.b;
        byte[] bArr = this.a;
        if (i2 >= i3) {
            int i4 = read(bArr, 0, bArr.length);
            this.b = i4;
            this.c = 0;
            if (i4 == -1) {
                return -1;
            }
        }
        int i5 = this.c;
        this.c = i5 + 1;
        return bArr[i5] & 255;
    }
}
