package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class b38 extends InputStream {
    public final InputStream a;
    public final byte[] b;
    public final tw8 c;
    public int d;
    public int e;
    public boolean f;

    public b38(InputStream inputStream, byte[] bArr, tw8 tw8Var) {
        this.a = inputStream;
        bArr.getClass();
        this.b = bArr;
        tw8Var.getClass();
        this.c = tw8Var;
        this.d = 0;
        this.e = 0;
        this.f = false;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        gf8.n(this.e <= this.d);
        d();
        return this.a.available() + (this.d - this.e);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f) {
            return;
        }
        this.f = true;
        this.c.d(this.b);
        super.close();
    }

    public final void d() throws IOException {
        if (this.f) {
            ho3.h("stream already closed");
        }
    }

    public final void finalize() throws Throwable {
        if (!this.f) {
            xi3.f("PooledByteInputStream", "Finalized without closing");
            close();
        }
        super.finalize();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        gf8.n(this.e <= this.d);
        d();
        int i4 = this.e;
        int i5 = this.d;
        byte[] bArr2 = this.b;
        if (i4 >= i5) {
            int i6 = this.a.read(bArr2);
            if (i6 <= 0) {
                return -1;
            }
            this.d = i6;
            this.e = 0;
        }
        int iMin = Math.min(this.d - this.e, i3);
        System.arraycopy(bArr2, this.e, bArr, i2, iMin);
        this.e += iMin;
        return iMin;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        gf8.n(this.e <= this.d);
        d();
        int i2 = this.d;
        int i3 = this.e;
        long j2 = i2 - i3;
        if (j2 >= j) {
            this.e = (int) (((long) i3) + j);
            return j;
        }
        this.e = i2;
        return this.a.skip(j - j2) + j2;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        gf8.n(this.e <= this.d);
        d();
        int i2 = this.e;
        int i3 = this.d;
        byte[] bArr = this.b;
        if (i2 >= i3) {
            int i4 = this.a.read(bArr);
            if (i4 <= 0) {
                return -1;
            }
            this.d = i4;
            this.e = 0;
        }
        int i5 = this.e;
        this.e = i5 + 1;
        return bArr[i5] & 255;
    }
}
