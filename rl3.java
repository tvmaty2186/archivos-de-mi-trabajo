package defpackage;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class rl3 implements fq9 {
    public final zk5 a;
    public long b;
    public boolean c;

    public rl3(zk5 zk5Var, long j) {
        this.a = zk5Var;
        this.b = j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        zk5 zk5Var = this.a;
        if (this.c) {
            return;
        }
        this.c = true;
        ReentrantLock reentrantLock = zk5Var.c;
        reentrantLock.lock();
        try {
            int i2 = zk5Var.b - 1;
            zk5Var.b = i2;
            if (i2 == 0 && zk5Var.a) {
                Unit unit = Unit.a;
                reentrantLock.unlock();
                synchronized (zk5Var) {
                    zk5Var.d.close();
                }
                return;
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // defpackage.fq9
    public final long read(bt0 bt0Var, long j) {
        long j2;
        long j3;
        int i2;
        bt0Var.getClass();
        if (this.c) {
            j2b.h("closed");
            return 0L;
        }
        zk5 zk5Var = this.a;
        long j4 = this.b;
        if (j < 0) {
            gha.i(y02.i(j, "byteCount < 0: "));
            return 0L;
        }
        long j5 = j + j4;
        long j6 = j4;
        while (true) {
            if (j6 < j5) {
                ba9 ba9VarG0 = bt0Var.g0(1);
                byte[] bArr = ba9VarG0.a;
                int i3 = ba9VarG0.c;
                j2 = -1;
                int iMin = (int) Math.min(j5 - j6, 8192 - i3);
                synchronized (zk5Var) {
                    bArr.getClass();
                    zk5Var.d.seek(j6);
                    i2 = 0;
                    while (true) {
                        if (i2 < iMin) {
                            int i4 = zk5Var.d.read(bArr, i3, iMin - i2);
                            if (i4 != -1) {
                                i2 += i4;
                            } else if (i2 == 0) {
                                i2 = -1;
                                break;
                            }
                        }
                        break;
                    }
                }
                if (i2 == -1) {
                    if (ba9VarG0.b == ba9VarG0.c) {
                        bt0Var.a = ba9VarG0.a();
                        ja9.a(ba9VarG0);
                    }
                    if (j4 == j6) {
                        j3 = -1;
                        break;
                    }
                } else {
                    ba9VarG0.c += i2;
                    long j7 = i2;
                    j6 += j7;
                    bt0Var.b += j7;
                }
            } else {
                j2 = -1;
            }
            j3 = j6 - j4;
            break;
        }
        if (j3 != j2) {
            this.b += j3;
        }
        return j3;
    }

    @Override // defpackage.fq9, defpackage.im9
    public final pda timeout() {
        return pda.NONE;
    }
}
