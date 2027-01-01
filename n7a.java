package defpackage;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class n7a extends FilterInputStream {
    public final byte[] a;
    public int b;
    public int c;

    public n7a(InputStream inputStream, byte[] bArr) {
        super(inputStream);
        this.a = bArr;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int i2) {
        if (((FilterInputStream) this).in.markSupported()) {
            super.mark(i2);
            this.c = this.b;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        int i4;
        int i5 = ((FilterInputStream) this).in.read(bArr, i2, i3);
        if (i5 != -1) {
            return i5;
        }
        int i6 = 0;
        if (i3 == 0) {
            return 0;
        }
        while (i6 < i3) {
            int i7 = this.b;
            byte[] bArr2 = this.a;
            if (i7 >= bArr2.length) {
                i4 = -1;
            } else {
                this.b = i7 + 1;
                i4 = bArr2[i7] & 255;
            }
            if (i4 == -1) {
                break;
            }
            bArr[i2 + i6] = (byte) i4;
            i6++;
        }
        if (i6 > 0) {
            return i6;
        }
        return -1;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() throws IOException {
        if (!((FilterInputStream) this).in.markSupported()) {
            ho3.h("mark is not supported");
        } else {
            ((FilterInputStream) this).in.reset();
            this.b = this.c;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i2 = ((FilterInputStream) this).in.read();
        if (i2 != -1) {
            return i2;
        }
        int i3 = this.b;
        byte[] bArr = this.a;
        if (i3 >= bArr.length) {
            return -1;
        }
        this.b = i3 + 1;
        return bArr[i3] & 255;
    }
}
