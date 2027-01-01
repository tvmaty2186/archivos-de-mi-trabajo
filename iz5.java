package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.ByteArrayOutputStream;
import java.text.NumberFormat;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class iz5 extends ByteArrayOutputStream {
    public int a;
    public final int b;
    public boolean c;
    public final Level d;
    public final Logger e;

    public iz5(Logger logger, int i2) {
        Level level = Level.CONFIG;
        logger.getClass();
        this.e = logger;
        level.getClass();
        this.d = level;
        xz8.i(i2 >= 0);
        this.b = i2;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (!this.c) {
                if (this.a != 0) {
                    StringBuilder sb = new StringBuilder("Total: ");
                    int i2 = this.a;
                    if (i2 == 1) {
                        sb.append("1 byte");
                    } else {
                        sb.append(NumberFormat.getInstance().format(i2));
                        sb.append(" bytes");
                    }
                    int i3 = ((ByteArrayOutputStream) this).count;
                    if (i3 != 0 && i3 < this.a) {
                        sb.append(" (logging first ");
                        int i4 = ((ByteArrayOutputStream) this).count;
                        if (i4 == 1) {
                            sb.append("1 byte");
                        } else {
                            sb.append(NumberFormat.getInstance().format(i4));
                            sb.append(" bytes");
                        }
                        sb.append(")");
                    }
                    this.e.config(sb.toString());
                    if (((ByteArrayOutputStream) this).count != 0) {
                        this.e.log(this.d, toString(C.UTF8_NAME).replaceAll("[\\x00-\\x09\\x0B\\x0C\\x0E-\\x1F\\x7F]", " "));
                    }
                }
                this.c = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i2, int i3) {
        xz8.i(!this.c);
        this.a += i3;
        int i4 = ((ByteArrayOutputStream) this).count;
        int i5 = this.b;
        if (i4 < i5) {
            int i6 = i4 + i3;
            if (i6 > i5) {
                i3 += i5 - i6;
            }
            super.write(bArr, i2, i3);
        }
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(int i2) {
        xz8.i(!this.c);
        this.a++;
        if (((ByteArrayOutputStream) this).count < this.b) {
            super.write(i2);
        }
    }
}
