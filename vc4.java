package defpackage;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class vc4 implements im9 {
    public final hn8 a;
    public final Deflater b;
    public final rc2 c;
    public boolean d;
    public final CRC32 e;

    public vc4(bt0 bt0Var) {
        hn8 hn8Var = new hn8(bt0Var);
        this.a = hn8Var;
        Deflater deflater = new Deflater(-1, true);
        this.b = deflater;
        this.c = new rc2(hn8Var, deflater);
        this.e = new CRC32();
        bt0 bt0Var2 = hn8Var.b;
        bt0Var2.A0(8075);
        bt0Var2.m0(8);
        bt0Var2.m0(0);
        bt0Var2.v0(0);
        bt0Var2.m0(0);
        bt0Var2.m0(0);
    }

    @Override // defpackage.im9, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws Throwable {
        Deflater deflater = this.b;
        hn8 hn8Var = this.a;
        if (this.d) {
            return;
        }
        rc2 rc2Var = this.c;
        rc2Var.b.finish();
        rc2Var.a(false);
        hn8Var.writeIntLe((int) this.e.getValue());
        hn8Var.writeIntLe((int) deflater.getBytesRead());
        th = null;
        try {
            deflater.end();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        try {
            hn8Var.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.d = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // defpackage.im9, java.io.Flushable
    public final void flush() throws IOException {
        this.c.flush();
    }

    @Override // defpackage.im9
    public final pda timeout() {
        return this.a.a.timeout();
    }

    @Override // defpackage.im9
    public final void write(bt0 bt0Var, long j) throws IOException {
        bt0Var.getClass();
        if (j < 0) {
            gha.i(y02.i(j, "byteCount < 0: "));
            return;
        }
        if (j == 0) {
            return;
        }
        ba9 ba9Var = bt0Var.a;
        ba9Var.getClass();
        long j2 = j;
        while (j2 > 0) {
            int iMin = (int) Math.min(j2, ba9Var.c - ba9Var.b);
            this.e.update(ba9Var.a, ba9Var.b, iMin);
            j2 -= (long) iMin;
            ba9Var = ba9Var.f;
            ba9Var.getClass();
        }
        this.c.write(bt0Var, j);
    }
}
