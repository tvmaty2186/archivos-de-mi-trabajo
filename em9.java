package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class em9 extends ye0 {
    public final int o;
    public final b p;
    public long q;
    public boolean r;

    public em9(b22 b22Var, e22 e22Var, b bVar, int i2, Object obj, long j, long j2, long j3, int i3, b bVar2) {
        super(b22Var, e22Var, bVar, i2, obj, j, j2, C.TIME_UNSET, C.TIME_UNSET, j3);
        this.o = i3;
        this.p = bVar2;
    }

    @Override // defpackage.kb6
    public final boolean b() {
        return this.r;
    }

    @Override // defpackage.nw5
    public final void load() {
        fw9 fw9Var = this.f4097i;
        pz pzVar = this.m;
        bxb.n(pzVar);
        int iB = 0;
        for (u49 u49Var : (u49[]) pzVar.b) {
            if (u49Var.F != 0) {
                u49Var.F = 0L;
                u49Var.z = true;
            }
        }
        cha chaVarS0 = pzVar.s0(this.o);
        chaVarS0.d(this.p);
        try {
            long j = fw9Var.j(this.b.a(this.q));
            if (j != -1) {
                j += this.q;
            }
            y72 y72Var = new y72(this.f4097i, this.q, j);
            while (true) {
                long j2 = this.q;
                if (iB == -1) {
                    chaVarS0.c(this.g, 1, (int) j2, 0, null);
                    n39.e(fw9Var);
                    this.r = true;
                    return;
                }
                this.q = j2 + ((long) iB);
                iB = chaVarS0.b(y72Var, Integer.MAX_VALUE, true);
            }
        } catch (Throwable th) {
            n39.e(fw9Var);
            throw th;
        }
    }

    @Override // defpackage.nw5
    public final void cancelLoad() {
    }
}
