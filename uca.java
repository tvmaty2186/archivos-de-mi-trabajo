package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class uca implements je6, he6 {
    public final je6 a;
    public final long b;
    public he6 c;

    public uca(je6 je6Var, long j) {
        this.a = je6Var;
        this.b = j;
    }

    @Override // defpackage.je6
    public final void b(long j) {
        this.a.b(j - this.b);
    }

    @Override // defpackage.je6
    public final long c(long j, o99 o99Var) {
        long j2 = this.b;
        return this.a.c(j - j2, o99Var) + j2;
    }

    @Override // defpackage.je6
    public final long d(fg3[] fg3VarArr, boolean[] zArr, w49[] w49VarArr, boolean[] zArr2, long j) {
        w49[] w49VarArr2 = new w49[w49VarArr.length];
        int i2 = 0;
        while (true) {
            w49 w49Var = null;
            if (i2 >= w49VarArr.length) {
                break;
            }
            tca tcaVar = (tca) w49VarArr[i2];
            if (tcaVar != null) {
                w49Var = tcaVar.a;
            }
            w49VarArr2[i2] = w49Var;
            i2++;
        }
        je6 je6Var = this.a;
        long j2 = this.b;
        long jD = je6Var.d(fg3VarArr, zArr, w49VarArr2, zArr2, j - j2);
        for (int i3 = 0; i3 < w49VarArr.length; i3++) {
            w49 w49Var2 = w49VarArr2[i3];
            if (w49Var2 == null) {
                w49VarArr[i3] = null;
            } else {
                w49 w49Var3 = w49VarArr[i3];
                if (w49Var3 == null || ((tca) w49Var3).a != w49Var2) {
                    w49VarArr[i3] = new tca(w49Var2, j2);
                }
            }
        }
        return jD + j2;
    }

    @Override // defpackage.je6
    public final void g(he6 he6Var, long j) {
        this.c = he6Var;
        this.a.g(this, j - this.b);
    }

    @Override // defpackage.pb9
    public final long getBufferedPositionUs() {
        long bufferedPositionUs = this.a.getBufferedPositionUs();
        if (bufferedPositionUs == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return bufferedPositionUs + this.b;
    }

    @Override // defpackage.pb9
    public final long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.a.getNextLoadPositionUs();
        if (nextLoadPositionUs == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return nextLoadPositionUs + this.b;
    }

    @Override // defpackage.je6
    public final wga getTrackGroups() {
        return this.a.getTrackGroups();
    }

    @Override // defpackage.ob9
    public final void h(pb9 pb9Var) {
        he6 he6Var = this.c;
        he6Var.getClass();
        he6Var.h(this);
    }

    @Override // defpackage.pb9
    public final boolean i(zw5 zw5Var) {
        yw5 yw5Var = new yw5();
        long j = zw5Var.a;
        yw5Var.b = zw5Var.b;
        yw5Var.c = zw5Var.c;
        yw5Var.a = j - this.b;
        return this.a.i(new zw5(yw5Var));
    }

    @Override // defpackage.pb9
    public final boolean isLoading() {
        return this.a.isLoading();
    }

    @Override // defpackage.he6
    public final void l(je6 je6Var) {
        he6 he6Var = this.c;
        he6Var.getClass();
        he6Var.l(this);
    }

    @Override // defpackage.je6
    public final void maybeThrowPrepareError() {
        this.a.maybeThrowPrepareError();
    }

    @Override // defpackage.je6
    public final long readDiscontinuity() {
        long discontinuity = this.a.readDiscontinuity();
        return discontinuity == C.TIME_UNSET ? C.TIME_UNSET : discontinuity + this.b;
    }

    @Override // defpackage.pb9
    public final void reevaluateBuffer(long j) {
        this.a.reevaluateBuffer(j - this.b);
    }

    @Override // defpackage.je6
    public final long seekToUs(long j) {
        long j2 = this.b;
        return this.a.seekToUs(j - j2) + j2;
    }
}
