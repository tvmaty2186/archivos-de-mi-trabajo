package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class sx4 extends s61 {
    public final nu0 j;
    public pz k;
    public long l;
    public volatile boolean m;

    public sx4(b22 b22Var, e22 e22Var, b bVar, int i2, Object obj, nu0 nu0Var) {
        super(b22Var, e22Var, 2, bVar, i2, obj, C.TIME_UNSET, C.TIME_UNSET);
        this.j = nu0Var;
    }

    @Override // defpackage.nw5
    public final void cancelLoad() {
        this.m = true;
    }

    @Override // defpackage.nw5
    public final void load() {
        if (this.l == 0) {
            this.j.a(this.k, C.TIME_UNSET, C.TIME_UNSET);
        }
        try {
            e22 e22VarA = this.b.a(this.l);
            fw9 fw9Var = this.f4097i;
            y72 y72Var = new y72(fw9Var, e22VarA.e, fw9Var.j(e22VarA));
            while (!this.m) {
                try {
                    int iD = this.j.a.d(y72Var, nu0.j);
                    boolean z = false;
                    bxb.m(iD != 1);
                    if (iD == 0) {
                        z = true;
                    }
                    if (!z) {
                        break;
                    }
                } catch (Throwable th) {
                    this.l = y72Var.d - this.b.e;
                    m99 m99Var = this.j.f3757h;
                    throw th;
                }
            }
            this.l = y72Var.d - this.b.e;
            m99 m99Var2 = this.j.f3757h;
            n39.e(this.f4097i);
        } catch (Throwable th2) {
            n39.e(this.f4097i);
            throw th2;
        }
    }
}
