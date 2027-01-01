package defpackage;

import java.io.IOException;
import java.io.InputStream;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class z00 implements fq9 {
    public final /* synthetic */ int a = 0;
    public final Object b;
    public final Object c;

    public z00(InputStream inputStream, pda pdaVar) {
        inputStream.getClass();
        pdaVar.getClass();
        this.b = inputStream;
        this.c = pdaVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                a10 a10Var = (a10) obj;
                fq9 fq9Var = (fq9) this.c;
                a10Var.enter();
                try {
                    try {
                        fq9Var.close();
                        Unit unit = Unit.a;
                        if (a10Var.exit()) {
                            throw a10Var.access$newTimeoutException(null);
                        }
                        return;
                    } catch (IOException e) {
                        if (!a10Var.exit()) {
                            throw e;
                        }
                        throw a10Var.access$newTimeoutException(e);
                    }
                } catch (Throwable th) {
                    a10Var.exit();
                    throw th;
                }
            default:
                ((InputStream) obj).close();
                return;
        }
    }

    @Override // defpackage.fq9
    public final long read(bt0 bt0Var, long j) {
        int i2 = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        bt0Var.getClass();
        switch (i2) {
            case 0:
                a10 a10Var = (a10) obj;
                fq9 fq9Var = (fq9) obj2;
                a10Var.enter();
                try {
                    try {
                        long j2 = fq9Var.read(bt0Var, j);
                        if (a10Var.exit()) {
                            throw a10Var.access$newTimeoutException(null);
                        }
                        return j2;
                    } catch (IOException e) {
                        if (a10Var.exit()) {
                            throw a10Var.access$newTimeoutException(e);
                        }
                        throw e;
                    }
                } catch (Throwable th) {
                    a10Var.exit();
                    throw th;
                }
            default:
                if (j == 0) {
                    return 0L;
                }
                if (j < 0) {
                    gha.i(y02.i(j, "byteCount < 0: "));
                    return 0L;
                }
                try {
                    ((pda) obj2).throwIfReached();
                    ba9 ba9VarG0 = bt0Var.g0(1);
                    int i3 = ((InputStream) obj).read(ba9VarG0.a, ba9VarG0.c, (int) Math.min(j, 8192 - ba9VarG0.c));
                    if (i3 == -1) {
                        if (ba9VarG0.b == ba9VarG0.c) {
                            bt0Var.a = ba9VarG0.a();
                            ja9.a(ba9VarG0);
                        }
                        return -1L;
                    }
                    ba9VarG0.c += i3;
                    long j3 = i3;
                    bt0Var.b += j3;
                    return j3;
                } catch (AssertionError e2) {
                    if (sa2.D(e2)) {
                        throw new IOException(e2);
                    }
                    throw e2;
                }
        }
    }

    @Override // defpackage.fq9, defpackage.im9
    public final pda timeout() {
        switch (this.a) {
            case 0:
                return (a10) this.b;
            default:
                return (pda) this.c;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "AsyncTimeout.source(" + ((fq9) this.c) + ')';
            default:
                return "source(" + ((InputStream) this.b) + ')';
        }
    }

    public z00(a10 a10Var, fq9 fq9Var) {
        this.b = a10Var;
        this.c = fq9Var;
    }
}
