package defpackage;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class jt0 extends OutputStream {
    public final FileOutputStream a;
    public byte[] b;
    public final a36 c;
    public int d;

    public jt0(FileOutputStream fileOutputStream, a36 a36Var) {
        this.a = fileOutputStream;
        this.c = a36Var;
        this.b = (byte[]) a36Var.d(65536, byte[].class);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        FileOutputStream fileOutputStream = this.a;
        try {
            flush();
            fileOutputStream.close();
            byte[] bArr = this.b;
            if (bArr != null) {
                this.c.h(bArr);
                this.b = null;
            }
        } catch (Throwable th) {
            fileOutputStream.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        int i2 = this.d;
        FileOutputStream fileOutputStream = this.a;
        if (i2 > 0) {
            fileOutputStream.write(this.b, 0, i2);
            this.d = 0;
        }
        fileOutputStream.flush();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = 0;
        do {
            int i5 = i3 - i4;
            int i6 = i2 + i4;
            int i7 = this.d;
            FileOutputStream fileOutputStream = this.a;
            if (i7 == 0 && i5 >= this.b.length) {
                fileOutputStream.write(bArr, i6, i5);
                return;
            }
            int iMin = Math.min(i5, this.b.length - i7);
            System.arraycopy(bArr, i6, this.b, this.d, iMin);
            int i8 = this.d + iMin;
            this.d = i8;
            i4 += iMin;
            byte[] bArr2 = this.b;
            if (i8 == bArr2.length && i8 > 0) {
                fileOutputStream.write(bArr2, 0, i8);
                this.d = 0;
            }
        } while (i4 < i3);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(int i2) throws IOException {
        byte[] bArr = this.b;
        int i3 = this.d;
        int i4 = i3 + 1;
        this.d = i4;
        bArr[i3] = (byte) i2;
        if (i4 != bArr.length || i4 <= 0) {
            return;
        }
        this.a.write(bArr, 0, i4);
        this.d = 0;
    }
}
