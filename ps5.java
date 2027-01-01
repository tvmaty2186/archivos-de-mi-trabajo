package defpackage;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ps5 extends FilterInputStream {
    public int a;
    public int b;

    public ps5(InputStream inputStream, int i2) {
        super(inputStream);
        if (i2 < 0) {
            zg0.p("limit must be >= 0");
            throw null;
        }
        this.a = i2;
        this.b = -1;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        return Math.min(((FilterInputStream) this).in.available(), this.a);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int i2) {
        if (((FilterInputStream) this).in.markSupported()) {
            ((FilterInputStream) this).in.mark(i2);
            this.b = this.a;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = this.a;
        if (i4 == 0) {
            return -1;
        }
        int i5 = ((FilterInputStream) this).in.read(bArr, i2, Math.min(i3, i4));
        if (i5 > 0) {
            this.a -= i5;
        }
        return i5;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() throws IOException {
        if (!((FilterInputStream) this).in.markSupported()) {
            ho3.h("mark is not supported");
        } else if (this.b == -1) {
            ho3.h("mark not set");
        } else {
            ((FilterInputStream) this).in.reset();
            this.a = this.b;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long jSkip = ((FilterInputStream) this).in.skip(Math.min(j, this.a));
        this.a = (int) (((long) this.a) - jSkip);
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        if (this.a == 0) {
            return -1;
        }
        int i2 = ((FilterInputStream) this).in.read();
        if (i2 != -1) {
            this.a--;
        }
        return i2;
    }
}
