package defpackage;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class t1 extends FilterInputStream {
    public final /* synthetic */ int a = 0;
    public int b;

    public t1(md3 md3Var) {
        super(md3Var);
        this.b = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        switch (this.a) {
            case 0:
                return Math.min(super.available(), this.b);
            default:
                int i2 = this.b;
                return i2 == Integer.MIN_VALUE ? super.available() : Math.min(i2, super.available());
        }
    }

    public long h(long j) {
        int i2 = this.b;
        if (i2 == 0) {
            return -1L;
        }
        return (i2 == Integer.MIN_VALUE || j <= ((long) i2)) ? j : i2;
    }

    public void i(long j) {
        int i2 = this.b;
        if (i2 == Integer.MIN_VALUE || j == -1) {
            return;
        }
        this.b = (int) (((long) i2) - j);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i2) {
        switch (this.a) {
            case 1:
                synchronized (this) {
                    super.mark(i2);
                    this.b = i2;
                }
                return;
            default:
                super.mark(i2);
                return;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        switch (this.a) {
            case 0:
                if (this.b <= 0) {
                    return -1;
                }
                int i2 = super.read();
                if (i2 >= 0) {
                    this.b--;
                }
                return i2;
            default:
                if (h(1L) == -1) {
                    return -1;
                }
                int i3 = super.read();
                i(1L);
                return i3;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        switch (this.a) {
            case 1:
                synchronized (this) {
                    super.reset();
                    this.b = Integer.MIN_VALUE;
                }
                return;
            default:
                super.reset();
                return;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        switch (this.a) {
            case 0:
                long jSkip = super.skip(Math.min(j, this.b));
                if (jSkip >= 0) {
                    this.b = (int) (((long) this.b) - jSkip);
                }
                return jSkip;
            default:
                long jH = h(j);
                if (jH == -1) {
                    return 0L;
                }
                long jSkip2 = super.skip(jH);
                i(jSkip2);
                return jSkip2;
        }
    }

    public t1(InputStream inputStream, int i2) {
        super(inputStream);
        this.b = i2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        switch (this.a) {
            case 0:
                int i4 = this.b;
                if (i4 <= 0) {
                    return -1;
                }
                int i5 = super.read(bArr, i2, Math.min(i3, i4));
                if (i5 >= 0) {
                    this.b -= i5;
                }
                return i5;
            default:
                int iH = (int) h(i3);
                if (iH == -1) {
                    return -1;
                }
                int i6 = super.read(bArr, i2, iH);
                i(i6);
                return i6;
        }
    }
}
