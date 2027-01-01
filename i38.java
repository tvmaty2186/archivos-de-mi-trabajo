package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class i38 extends ByteArrayOutputStream {
    public final /* synthetic */ int a = 1;
    public final Object b;

    public i38(yu0 yu0Var, int i2) {
        this.b = yu0Var;
        ((ByteArrayOutputStream) this).buf = yu0Var.e(Math.max(i2, 256));
    }

    public void a(int i2) {
        yu0 yu0Var = (yu0) this.b;
        int i3 = ((ByteArrayOutputStream) this).count;
        if (i3 + i2 <= ((ByteArrayOutputStream) this).buf.length) {
            return;
        }
        byte[] bArrE = yu0Var.e((i3 + i2) * 2);
        System.arraycopy(((ByteArrayOutputStream) this).buf, 0, bArrE, 0, ((ByteArrayOutputStream) this).count);
        yu0Var.g(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = bArrE;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        switch (this.a) {
            case 0:
                ((yu0) this.b).g(((ByteArrayOutputStream) this).buf);
                ((ByteArrayOutputStream) this).buf = null;
                super.close();
                break;
            default:
                super.close();
                break;
        }
    }

    public void finalize() throws Throwable {
        switch (this.a) {
            case 0:
                ((yu0) this.b).g(((ByteArrayOutputStream) this).buf);
                break;
            default:
                super.finalize();
                break;
        }
    }

    @Override // java.io.ByteArrayOutputStream
    public String toString() {
        switch (this.a) {
            case 1:
                int i2 = ((ByteArrayOutputStream) this).count;
                if (i2 > 0) {
                    int i3 = i2 - 1;
                    if (((ByteArrayOutputStream) this).buf[i3] == 13) {
                        i2 = i3;
                    }
                }
                try {
                    return new String(((ByteArrayOutputStream) this).buf, 0, i2, ((oy9) this.b).b.name());
                } catch (UnsupportedEncodingException e) {
                    zg0.o(e);
                    return null;
                }
            default:
                return super.toString();
        }
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public synchronized void write(byte[] bArr, int i2, int i3) {
        switch (this.a) {
            case 0:
                synchronized (this) {
                    a(i3);
                    super.write(bArr, i2, i3);
                }
                return;
            default:
                super.write(bArr, i2, i3);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i38(oy9 oy9Var, int i2) {
        super(i2);
        this.b = oy9Var;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public synchronized void write(int i2) {
        switch (this.a) {
            case 0:
                synchronized (this) {
                    a(1);
                    super.write(i2);
                }
                return;
            default:
                super.write(i2);
                return;
        }
    }
}
