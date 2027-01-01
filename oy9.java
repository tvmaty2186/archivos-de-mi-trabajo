package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class oy9 implements Closeable {
    public final FileInputStream a;
    public final Charset b;
    public byte[] c;
    public int d;
    public int e;

    public oy9(FileInputStream fileInputStream, Charset charset) {
        if (charset == null) {
            throw null;
        }
        if (!charset.equals(gya.a)) {
            zg0.p("Unsupported encoding");
            throw null;
        }
        this.a = fileInputStream;
        this.b = charset;
        this.c = new byte[8192];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.a) {
            try {
                if (this.c != null) {
                    this.c = null;
                    this.a.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    public final String d() {
        int i2;
        synchronized (this.a) {
            try {
                byte[] bArr = this.c;
                if (bArr == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.d >= this.e) {
                    int i3 = this.a.read(bArr, 0, bArr.length);
                    if (i3 == -1) {
                        throw new EOFException();
                    }
                    this.d = 0;
                    this.e = i3;
                }
                int i4 = this.d;
                while (true) {
                    if (i4 != this.e) {
                        byte[] bArr2 = this.c;
                        if (bArr2[i4] == 10) {
                            int i5 = this.d;
                            if (i4 != i5) {
                                i2 = i4 - 1;
                                if (bArr2[i2] != 13) {
                                    i2 = i4;
                                }
                            } else {
                                i2 = i4;
                            }
                            String str = new String(bArr2, i5, i2 - i5, this.b.name());
                            this.d = i4 + 1;
                            return str;
                        }
                        i4++;
                    } else {
                        i38 i38Var = new i38(this, (this.e - this.d) + 80);
                        while (true) {
                            byte[] bArr3 = this.c;
                            int i6 = this.d;
                            i38Var.write(bArr3, i6, this.e - i6);
                            this.e = -1;
                            FileInputStream fileInputStream = this.a;
                            byte[] bArr4 = this.c;
                            int i7 = fileInputStream.read(bArr4, 0, bArr4.length);
                            if (i7 == -1) {
                                throw new EOFException();
                            }
                            this.d = 0;
                            this.e = i7;
                            for (int i8 = 0; i8 != this.e; i8++) {
                                byte[] bArr5 = this.c;
                                if (bArr5[i8] == 10) {
                                    int i9 = this.d;
                                    if (i8 != i9) {
                                        i38Var.write(bArr5, i9, i8 - i9);
                                    }
                                    this.d = i8 + 1;
                                    return i38Var.toString();
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
