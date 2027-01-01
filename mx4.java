package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class mx4 implements fq9 {
    public final in8 a;
    public final Inflater b;
    public int c;
    public boolean d;

    public mx4(in8 in8Var, Inflater inflater) {
        this.a = in8Var;
        this.b = inflater;
    }

    public final long a(bt0 bt0Var, long j) throws IOException {
        Inflater inflater = this.b;
        bt0Var.getClass();
        if (j < 0) {
            gha.i(y02.i(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.d) {
            j2b.h("closed");
            return 0L;
        }
        if (j != 0) {
            try {
                ba9 ba9VarG0 = bt0Var.g0(1);
                int iMin = (int) Math.min(j, 8192 - ba9VarG0.c);
                boolean zNeedsInput = inflater.needsInput();
                in8 in8Var = this.a;
                if (zNeedsInput && !in8Var.exhausted()) {
                    ba9 ba9Var = in8Var.b.a;
                    ba9Var.getClass();
                    int i2 = ba9Var.c;
                    int i3 = ba9Var.b;
                    int i4 = i2 - i3;
                    this.c = i4;
                    inflater.setInput(ba9Var.a, i3, i4);
                }
                int iInflate = inflater.inflate(ba9VarG0.a, ba9VarG0.c, iMin);
                int i5 = this.c;
                if (i5 != 0) {
                    int remaining = i5 - inflater.getRemaining();
                    this.c -= remaining;
                    in8Var.skip(remaining);
                }
                if (iInflate > 0) {
                    ba9VarG0.c += iInflate;
                    long j2 = iInflate;
                    bt0Var.b += j2;
                    return j2;
                }
                if (ba9VarG0.b == ba9VarG0.c) {
                    bt0Var.a = ba9VarG0.a();
                    ja9.a(ba9VarG0);
                }
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        }
        return 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.d) {
            return;
        }
        this.b.end();
        this.d = true;
        this.a.close();
    }

    @Override // defpackage.fq9
    public final long read(bt0 bt0Var, long j) throws IOException {
        bt0Var.getClass();
        do {
            long jA = a(bt0Var, j);
            if (jA > 0) {
                return jA;
            }
            Inflater inflater = this.b;
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
        } while (!this.a.exhausted());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // defpackage.fq9, defpackage.im9
    public final pda timeout() {
        return this.a.a.timeout();
    }
}
