package defpackage;

import android.os.Looper;
import io.bidmachine.media3.exoplayer.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class jy7 {
    public final hy7 a;
    public final a b;
    public int c;
    public Object d;
    public final Looper e;
    public boolean f;

    public jy7(a aVar, hy7 hy7Var, lda ldaVar, int i2, Looper looper) {
        this.b = aVar;
        this.a = hy7Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        bxb.m(!this.f);
        this.f = true;
        a aVar = this.b;
        synchronized (aVar) {
            if (!aVar.D && aVar.j.getThread().isAlive()) {
                aVar.f3206h.a(14, this).b();
                return;
            }
            te6.J0("Ignoring messages sent after release.");
            a(false);
        }
    }
}
