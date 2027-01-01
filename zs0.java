package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class zs0 extends OutputStream {
    public final /* synthetic */ int a;
    public final /* synthetic */ kt0 b;

    public /* synthetic */ zs0(kt0 kt0Var, int i2) {
        this.a = i2;
        this.b = kt0Var;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        switch (this.a) {
            case 0:
                break;
            default:
                ((hn8) this.b).close();
                break;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        switch (this.a) {
            case 0:
                break;
            default:
                hn8 hn8Var = (hn8) this.b;
                if (!hn8Var.c) {
                    hn8Var.flush();
                }
                break;
        }
    }

    public final String toString() {
        int i2 = this.a;
        kt0 kt0Var = this.b;
        switch (i2) {
            case 0:
                return ((bt0) kt0Var) + ".outputStream()";
            default:
                return ((hn8) kt0Var) + ".outputStream()";
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = this.a;
        kt0 kt0Var = this.b;
        bArr.getClass();
        switch (i4) {
            case 0:
                ((bt0) kt0Var).write(bArr, i2, i3);
                break;
            default:
                hn8 hn8Var = (hn8) kt0Var;
                if (!hn8Var.c) {
                    hn8Var.b.write(bArr, i2, i3);
                    hn8Var.emitCompleteSegments();
                } else {
                    ho3.h("closed");
                }
                break;
        }
    }

    private final void d() {
    }

    private final void h() {
    }

    @Override // java.io.OutputStream
    public final void write(int i2) throws IOException {
        int i3 = this.a;
        kt0 kt0Var = this.b;
        switch (i3) {
            case 0:
                ((bt0) kt0Var).m0(i2);
                break;
            default:
                hn8 hn8Var = (hn8) kt0Var;
                if (!hn8Var.c) {
                    hn8Var.b.m0((byte) i2);
                    hn8Var.emitCompleteSegments();
                } else {
                    ho3.h("closed");
                }
                break;
        }
    }
}
