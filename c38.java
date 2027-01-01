package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class c38 extends InputStream {
    public final /* synthetic */ int a = 1;
    public int b;
    public int c;
    public final Closeable d;

    public c38(zg6 zg6Var) {
        boolean zU;
        synchronized (zg6Var) {
            zU = u62.U(zg6Var.b);
        }
        gf8.h(Boolean.valueOf(zU));
        this.d = zg6Var;
        this.b = 0;
        this.c = 0;
    }

    @Override // java.io.InputStream
    public int available() {
        switch (this.a) {
            case 0:
                return ((zg6) this.d).k() - this.b;
            default:
                return super.available();
        }
    }

    @Override // java.io.InputStream
    public void mark(int i2) {
        switch (this.a) {
            case 0:
                this.c = this.b;
                break;
            default:
                super.mark(i2);
                break;
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.markSupported();
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = this.a;
        Closeable closeable = this.d;
        switch (i4) {
            case 0:
                if (i2 < 0 || i3 < 0 || i2 + i3 > bArr.length) {
                    StringBuilder sb = new StringBuilder("length=");
                    dv9.r(bArr.length, i2, "; regionStart=", "; regionLength=", sb);
                    sb.append(i3);
                    throw new ArrayIndexOutOfBoundsException(sb.toString());
                }
                int iAvailable = available();
                if (iAvailable <= 0) {
                    return -1;
                }
                if (i3 <= 0) {
                    return 0;
                }
                int iMin = Math.min(iAvailable, i3);
                ((zg6) closeable).i(this.b, i2, iMin, bArr);
                this.b += iMin;
                return iMin;
            default:
                be8 be8Var = (be8) closeable;
                if (bArr == null) {
                    j2b.o("buffer");
                    return 0;
                }
                if ((i2 | i3) < 0 || i3 > bArr.length - i2) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                int i5 = this.c;
                if (i5 <= 0) {
                    return -1;
                }
                if (i3 > i5) {
                    i3 = i5;
                }
                be8Var.m(this.b, i2, i3, bArr);
                this.b = be8Var.r(this.b + i3);
                this.c -= i3;
                return i3;
        }
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        switch (this.a) {
            case 0:
                this.b = this.c;
                break;
            default:
                super.reset();
                break;
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        switch (this.a) {
            case 0:
                gf8.h(Boolean.valueOf(j >= 0));
                int iMin = Math.min((int) j, available());
                this.b += iMin;
                return iMin;
            default:
                return super.skip(j);
        }
    }

    public c38(be8 be8Var, zd8 zd8Var) {
        this.d = be8Var;
        this.b = be8Var.r(zd8Var.a + 4);
        this.c = zd8Var.b;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        switch (this.a) {
            case 0:
                return read(bArr, 0, bArr.length);
            default:
                return super.read(bArr);
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i2 = this.a;
        Closeable closeable = this.d;
        switch (i2) {
            case 0:
                if (available() <= 0) {
                    return -1;
                }
                int i3 = this.b;
                this.b = i3 + 1;
                return ((zg6) closeable).h(i3) & 255;
            default:
                be8 be8Var = (be8) closeable;
                RandomAccessFile randomAccessFile = be8Var.a;
                if (this.c == 0) {
                    return -1;
                }
                randomAccessFile.seek(this.b);
                int i4 = randomAccessFile.read();
                this.b = be8Var.r(this.b + 1);
                this.c--;
                return i4;
        }
    }
}
