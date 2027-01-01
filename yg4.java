package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class yg4 extends ns1 implements sc2 {
    public final Handler b;
    public final String c;
    public final boolean d;
    public final yg4 e;

    public yg4(Handler handler, String str, boolean z) {
        this.b = handler;
        this.c = str;
        this.d = z;
        this.e = z ? this : new yg4(handler, str, true);
    }

    @Override // defpackage.sc2
    public final void a(long j, zz0 zz0Var) {
        ld2 ld2Var = new ld2(24, zz0Var, this);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.b.postDelayed(ld2Var, j)) {
            zz0Var.y(new h63(8, this, ld2Var));
        } else {
            n0(zz0Var.e, ld2Var);
        }
    }

    @Override // defpackage.sc2
    public final dx2 c(long j, final qda qdaVar, CoroutineContext coroutineContext) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.b.postDelayed(qdaVar, j)) {
            return new dx2() { // from class: xg4
                @Override // defpackage.dx2
                public final void dispose() {
                    this.a.b.removeCallbacks(qdaVar);
                }
            };
        }
        n0(coroutineContext, qdaVar);
        return b67.a;
    }

    @Override // defpackage.ns1
    public final void d(CoroutineContext coroutineContext, Runnable runnable) {
        if (this.b.post(runnable)) {
            return;
        }
        n0(coroutineContext, runnable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yg4)) {
            return false;
        }
        yg4 yg4Var = (yg4) obj;
        return yg4Var.b == this.b && yg4Var.d == this.d;
    }

    @Override // defpackage.ns1
    public final ns1 h0(int i2) {
        abc.r(1);
        return this;
    }

    public final int hashCode() {
        return (this.d ? 1231 : 1237) ^ System.identityHashCode(this.b);
    }

    public final void n0(CoroutineContext coroutineContext, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        xh5 xh5Var = (xh5) coroutineContext.get(xj6.f4567h);
        if (xh5Var != null) {
            xh5Var.h(cancellationException);
        }
        pa2 pa2Var = ow2.a;
        u82.b.d(coroutineContext, runnable);
    }

    @Override // defpackage.ns1
    public final boolean s(CoroutineContext coroutineContext) {
        return (this.d && Intrinsics.b(Looper.myLooper(), this.b.getLooper())) ? false : true;
    }

    @Override // defpackage.ns1
    public final String toString() {
        yg4 yg4Var;
        String str;
        pa2 pa2Var = ow2.a;
        yg4 yg4Var2 = b46.a;
        if (this == yg4Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                yg4Var = yg4Var2.e;
            } catch (UnsupportedOperationException unused) {
                yg4Var = null;
            }
            str = this == yg4Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.c;
        if (string == null) {
            string = this.b.toString();
        }
        return this.d ? do3.i(string, ".immediate") : string;
    }

    public yg4(Handler handler) {
        this(handler, null, false);
    }
}
