package defpackage;

import java.io.IOException;
import java.util.zip.Deflater;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class rc2 implements im9 {
    public final hn8 a;
    public final Deflater b;
    public boolean c;

    public rc2(hn8 hn8Var, Deflater deflater) {
        this.a = hn8Var;
        this.b = deflater;
    }

    public final void a(boolean z) throws IOException {
        ba9 ba9VarG0;
        int iDeflate;
        hn8 hn8Var = this.a;
        bt0 bt0Var = hn8Var.b;
        while (true) {
            ba9VarG0 = bt0Var.g0(1);
            byte[] bArr = ba9VarG0.a;
            int i2 = ba9VarG0.c;
            Deflater deflater = this.b;
            if (z) {
                try {
                    iDeflate = deflater.deflate(bArr, i2, 8192 - i2, 2);
                } catch (NullPointerException e) {
                    throw new IOException("Deflater already closed", e);
                }
            } else {
                iDeflate = deflater.deflate(bArr, i2, 8192 - i2);
            }
            if (iDeflate > 0) {
                ba9VarG0.c += iDeflate;
                bt0Var.b += (long) iDeflate;
                hn8Var.emitCompleteSegments();
            } else if (deflater.needsInput()) {
                break;
            }
        }
        if (ba9VarG0.b == ba9VarG0.c) {
            bt0Var.a = ba9VarG0.a();
            ja9.a(ba9VarG0);
        }
    }

    @Override // defpackage.im9, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws Throwable {
        Deflater deflater = this.b;
        if (this.c) {
            return;
        }
        deflater.finish();
        a(false);
        th = null;
        try {
            deflater.end();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        try {
            this.a.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // defpackage.im9, java.io.Flushable
    public final void flush() throws IOException {
        a(true);
        this.a.flush();
    }

    @Override // defpackage.im9
    public final pda timeout() {
        return this.a.a.timeout();
    }

    public final String toString() {
        return "DeflaterSink(" + this.a + ')';
    }

    @Override // defpackage.im9
    public final void write(bt0 bt0Var, long j) throws IOException {
        bt0Var.getClass();
        rv.m(bt0Var.b, 0L, j);
        while (j > 0) {
            ba9 ba9Var = bt0Var.a;
            ba9Var.getClass();
            int iMin = (int) Math.min(j, ba9Var.c - ba9Var.b);
            this.b.setInput(ba9Var.a, ba9Var.b, iMin);
            a(false);
            long j2 = iMin;
            bt0Var.b -= j2;
            int i2 = ba9Var.b + iMin;
            ba9Var.b = i2;
            if (i2 == ba9Var.c) {
                bt0Var.a = ba9Var.a();
                ja9.a(ba9Var);
            }
            j -= j2;
        }
    }
}
