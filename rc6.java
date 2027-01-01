package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class rc6 implements Handler.Callback {
    public final /* synthetic */ int a = 0;
    public final Handler b;
    public final /* synthetic */ Object c;

    public rc6(tc6 tc6Var, sb6 sb6Var) {
        this.c = tc6Var;
        Handler handlerJ = iya.j(this);
        this.b = handlerJ;
        sb6Var.D(this, handlerJ);
    }

    public void a(long j) {
        Surface surface;
        sc6 sc6Var = (sc6) this.c;
        if (this != sc6Var.j1 || sc6Var.K == null) {
            return;
        }
        if (j == Long.MAX_VALUE) {
            sc6Var.v0 = true;
            return;
        }
        try {
            j30 j30Var = sc6Var.E0;
            sc6Var.s0(j);
            q5b q5bVar = sc6Var.e1;
            if (!q5bVar.equals(q5b.d) && !q5bVar.equals(sc6Var.f1)) {
                sc6Var.f1 = q5bVar;
                j30Var.b(q5bVar);
            }
            sc6Var.x0.f++;
            j4b j4bVar = sc6Var.H0;
            boolean z = j4bVar.e != 3;
            j4bVar.e = 3;
            j4bVar.l.getClass();
            j4bVar.g = jya.O(SystemClock.elapsedRealtime());
            if (z && (surface = sc6Var.R0) != null) {
                Handler handler = j30Var.a;
                if (handler != null) {
                    handler.post(new h8(5, SystemClock.elapsedRealtime(), j30Var, surface));
                }
                sc6Var.U0 = true;
            }
            sc6Var.a0(j);
        } catch (ExoPlaybackException e) {
            sc6Var.w0 = e;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.a) {
            case 0:
                if (message.what != 0) {
                    return false;
                }
                int i2 = message.arg1;
                int i3 = message.arg2;
                int i4 = jya.a;
                a(((((long) i2) & 4294967295L) << 32) | (4294967295L & ((long) i3)));
                return true;
            default:
                if (message.what != 0) {
                    return false;
                }
                int i5 = message.arg1;
                int i6 = message.arg2;
                int i7 = iya.a;
                long j = ((((long) i5) & 4294967295L) << 32) | (4294967295L & ((long) i6));
                tc6 tc6Var = (tc6) this.c;
                if (this == tc6Var.l1) {
                    if (j == Long.MAX_VALUE) {
                        tc6Var.x0 = true;
                    } else {
                        try {
                            tc6Var.k0(j);
                            tc6Var.s0();
                            tc6Var.z0.f++;
                            tc6Var.r0();
                            tc6Var.T(j);
                        } catch (com.google.android.exoplayer2.ExoPlaybackException e) {
                            tc6Var.y0 = e;
                        }
                    }
                    break;
                }
                return true;
        }
    }

    public rc6(sc6 sc6Var, rb6 rb6Var) {
        this.c = sc6Var;
        Handler handlerO = jya.o(this);
        this.b = handlerO;
        rb6Var.r(this, handlerO);
    }
}
