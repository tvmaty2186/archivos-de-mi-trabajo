package defpackage;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class i02 implements kw5 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ i02(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.kw5
    public final void h(nw5 nw5Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 0:
                ((j02) this.b).v((ll7) nw5Var, j2);
                break;
        }
    }

    @Override // defpackage.kw5
    public final dw5 m(nw5 nw5Var, long j, long j2, IOException iOException, int i2) {
        int i3 = this.a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                ll7 ll7Var = (ll7) nw5Var;
                j02 j02Var = (j02) obj;
                u13 u13Var = j02Var.q;
                long j3 = ll7Var.a;
                fw9 fw9Var = ll7Var.d;
                Uri uri = fw9Var.c;
                u13Var.f(new ew5(j2, fw9Var.d), ll7Var.c, iOException, true);
                j02Var.m.getClass();
                j02Var.w(iOException);
                break;
            default:
                ((j02) ((ab6) obj).b).w(iOException);
                break;
        }
        return mna.f3660i;
    }

    @Override // defpackage.kw5
    public final void u(nw5 nw5Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 0:
                ll7 ll7Var = (ll7) nw5Var;
                j02 j02Var = (j02) this.b;
                long j3 = ll7Var.a;
                fw9 fw9Var = ll7Var.d;
                Uri uri = fw9Var.c;
                ew5 ew5Var = new ew5(j2, fw9Var.d);
                j02Var.m.getClass();
                j02Var.q.d(ew5Var, ll7Var.c, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
                j02Var.L = ((Long) ll7Var.f).longValue() - j;
                j02Var.x(true);
                return;
            default:
                ab6 ab6Var = (ab6) this.b;
                synchronized (bh7.g) {
                    z = bh7.f351h;
                    break;
                }
                if (z) {
                    ab6Var.N();
                    return;
                } else {
                    ((j02) ab6Var.b).w(new IOException(new ConcurrentModificationException()));
                    return;
                }
        }
    }

    private final void a(nw5 nw5Var, long j, long j2, boolean z) {
    }
}
