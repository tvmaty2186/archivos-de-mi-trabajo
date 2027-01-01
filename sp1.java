package defpackage;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class sp1 extends FilterInputStream {
    public final long a;
    public int b;

    public sp1(InputStream inputStream, long j) {
        super(inputStream);
        this.a = j;
    }

    public final void a(int i2) throws IOException {
        int i3 = this.b;
        if (i2 >= 0) {
            this.b = i3 + i2;
            return;
        }
        long j = this.a;
        if (j - ((long) i3) <= 0) {
            return;
        }
        StringBuilder sbR = ij6.r(j, "Failed to read all expected data, expected: ", ", but read: ");
        sbR.append(this.b);
        throw new IOException(sbR.toString());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        return (int) Math.max(this.a - ((long) this.b), ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        int i2;
        i2 = super.read();
        a(i2 >= 0 ? 1 : -1);
        return i2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i2, int i3) {
        int i4;
        i4 = super.read(bArr, i2, i3);
        a(i4);
        return i4;
    }
}
