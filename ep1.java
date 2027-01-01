package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ep1 extends ye0 {
    public final int o;
    public final long p;
    public final nu0 q;
    public long r;
    public volatile boolean s;
    public boolean t;

    public ep1(b22 b22Var, e22 e22Var, b bVar, int i2, Object obj, long j, long j2, long j3, long j4, long j5, int i3, long j6, nu0 nu0Var) {
        super(b22Var, e22Var, bVar, i2, obj, j, j2, j3, j4, j5);
        this.o = i3;
        this.p = j6;
        this.q = nu0Var;
    }

    @Override // defpackage.kb6
    public final long a() {
        return this.j + ((long) this.o);
    }

    @Override // defpackage.kb6
    public final boolean b() {
        return this.t;
    }

    @Override // defpackage.nw5
    public final void cancelLoad() {
        this.s = true;
    }

    @Override // defpackage.nw5
    public final void load() {
        pz pzVar = this.m;
        bxb.n(pzVar);
        if (this.r == 0) {
            long j = this.p;
            for (u49 u49Var : (u49[]) pzVar.b) {
                if (u49Var.F != j) {
                    u49Var.F = j;
                    u49Var.z = true;
                }
            }
            nu0 nu0Var = this.q;
            long j2 = this.k;
            long j3 = C.TIME_UNSET;
            long j4 = j2 == C.TIME_UNSET ? -9223372036854775807L : j2 - this.p;
            long j5 = this.l;
            if (j5 != C.TIME_UNSET) {
                j3 = j5 - this.p;
            }
            nu0Var.a(pzVar, j4, j3);
        }
        try {
            e22 e22VarA = this.b.a(this.r);
            fw9 fw9Var = this.f4097i;
            y72 y72Var = new y72(fw9Var, e22VarA.e, fw9Var.j(e22VarA));
            while (!this.s) {
                try {
                    int iD = this.q.a.d(y72Var, nu0.j);
                    bxb.m(iD != 1);
                    if (!(iD == 0)) {
                        break;
                    }
                } catch (Throwable th) {
                    this.r = y72Var.d - this.b.e;
                    throw th;
                }
            }
            b bVar = this.d;
            String str = bVar.m;
            int i2 = bVar.K;
            int i3 = bVar.L;
            if (rk6.m(str) && ((i2 > 1 || i3 > 1) && i2 != -1 && i3 != -1)) {
                cha chaVarS0 = pzVar.s0(4);
                int i4 = i2 * i3;
                long j6 = (this.f4096h - this.g) / ((long) i4);
                for (int i5 = 1; i5 < i4; i5++) {
                    chaVarS0.a(new gl7(), 0, 0);
                    chaVarS0.c(((long) i5) * j6, 0, 0, 0, null);
                }
            }
            this.r = y72Var.d - this.b.e;
            n39.e(this.f4097i);
            this.t = !this.s;
        } catch (Throwable th2) {
            n39.e(this.f4097i);
            throw th2;
        }
    }
}
