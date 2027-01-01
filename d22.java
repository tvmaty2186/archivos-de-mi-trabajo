package defpackage;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class d22 extends InputStream {
    public final b22 a;
    public final e22 b;
    public boolean d = false;
    public boolean e = false;
    public final byte[] c = new byte[1];

    public d22(b22 b22Var, e22 e22Var) {
        this.a = b22Var;
        this.b = e22Var;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.e) {
            return;
        }
        this.a.close();
        this.e = true;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) {
        bxb.m(!this.e);
        boolean z = this.d;
        b22 b22Var = this.a;
        if (!z) {
            b22Var.j(this.b);
            this.d = true;
        }
        int i4 = b22Var.read(bArr, i2, i3);
        if (i4 == -1) {
            return -1;
        }
        return i4;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.c;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }
}
