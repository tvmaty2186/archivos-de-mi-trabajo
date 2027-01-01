package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class y00 implements im9 {
    public final /* synthetic */ int a = 0;
    public final Object b;
    public final Object c;

    public y00(OutputStream outputStream, pda pdaVar) {
        outputStream.getClass();
        this.b = outputStream;
        this.c = pdaVar;
    }

    @Override // defpackage.im9, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                a10 a10Var = (a10) obj;
                im9 im9Var = (im9) this.c;
                a10Var.enter();
                try {
                    try {
                        im9Var.close();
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
                ((OutputStream) obj).close();
                return;
        }
    }

    @Override // defpackage.im9, java.io.Flushable
    public final void flush() throws IOException {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                a10 a10Var = (a10) obj;
                im9 im9Var = (im9) this.c;
                a10Var.enter();
                try {
                    try {
                        im9Var.flush();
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
                ((OutputStream) obj).flush();
                return;
        }
    }

    @Override // defpackage.im9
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
                return "AsyncTimeout.sink(" + ((im9) this.c) + ')';
            default:
                return "sink(" + ((OutputStream) this.b) + ')';
        }
    }

    @Override // defpackage.im9
    public final void write(bt0 bt0Var, long j) throws IOException {
        int i2 = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        bt0Var.getClass();
        switch (i2) {
            case 0:
                rv.m(bt0Var.b, 0L, j);
                long j2 = j;
                while (true) {
                    if (j2 <= 0) {
                        return;
                    }
                    ba9 ba9Var = bt0Var.a;
                    ba9Var.getClass();
                    long j3 = 0;
                    while (j3 < PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                        j3 += (long) (ba9Var.c - ba9Var.b);
                        if (j3 >= j2) {
                            j3 = j2;
                            break;
                        } else {
                            ba9Var = ba9Var.f;
                            ba9Var.getClass();
                        }
                    }
                    a10 a10Var = (a10) obj;
                    im9 im9Var = (im9) obj2;
                    a10Var.enter();
                    try {
                        try {
                            im9Var.write(bt0Var, j3);
                            Unit unit = Unit.a;
                            if (a10Var.exit()) {
                                throw a10Var.access$newTimeoutException(null);
                            }
                            j2 -= j3;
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
                }
                break;
            default:
                rv.m(bt0Var.b, 0L, j);
                long j4 = j;
                while (j4 > 0) {
                    ((pda) obj2).throwIfReached();
                    ba9 ba9Var2 = bt0Var.a;
                    ba9Var2.getClass();
                    int iMin = (int) Math.min(j4, ba9Var2.c - ba9Var2.b);
                    ((OutputStream) obj).write(ba9Var2.a, ba9Var2.b, iMin);
                    int i3 = ba9Var2.b + iMin;
                    ba9Var2.b = i3;
                    long j5 = iMin;
                    j4 -= j5;
                    bt0Var.b -= j5;
                    if (i3 == ba9Var2.c) {
                        bt0Var.a = ba9Var2.a();
                        ja9.a(ba9Var2);
                    }
                }
                return;
        }
    }

    public y00(a10 a10Var, im9 im9Var) {
        this.b = a10Var;
        this.c = im9Var;
    }
}
