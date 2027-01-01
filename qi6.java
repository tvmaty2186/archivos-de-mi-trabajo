package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class qi6 implements ke6, ie6 {
    public final ke6 a;
    public final long b;
    public ie6 c;

    public qi6(ke6 ke6Var, long j) {
        this.a = ke6Var;
        this.b = j;
    }

    @Override // defpackage.ie6
    public final void a(ke6 ke6Var) {
        ie6 ie6Var = this.c;
        ie6Var.getClass();
        ie6Var.a(this);
    }

    @Override // defpackage.ke6
    public final void b(long j) {
        this.a.b(j - this.b);
    }

    @Override // defpackage.ie6
    public final void c(qb9 qb9Var) {
        ie6 ie6Var = this.c;
        ie6Var.getClass();
        ie6Var.c(this);
    }

    @Override // defpackage.qb9
    public final boolean continueLoading(long j) {
        return this.a.continueLoading(j - this.b);
    }

    @Override // defpackage.ke6
    public final long d(gg3[] gg3VarArr, boolean[] zArr, x49[] x49VarArr, boolean[] zArr2, long j) {
        x49[] x49VarArr2 = new x49[x49VarArr.length];
        int i2 = 0;
        while (true) {
            x49 x49Var = null;
            if (i2 >= x49VarArr.length) {
                break;
            }
            ri6 ri6Var = (ri6) x49VarArr[i2];
            if (ri6Var != null) {
                x49Var = ri6Var.a;
            }
            x49VarArr2[i2] = x49Var;
            i2++;
        }
        ke6 ke6Var = this.a;
        long j2 = this.b;
        long jD = ke6Var.d(gg3VarArr, zArr, x49VarArr2, zArr2, j - j2);
        for (int i3 = 0; i3 < x49VarArr.length; i3++) {
            x49 x49Var2 = x49VarArr2[i3];
            if (x49Var2 == null) {
                x49VarArr[i3] = null;
            } else {
                x49 x49Var3 = x49VarArr[i3];
                if (x49Var3 == null || ((ri6) x49Var3).a != x49Var2) {
                    x49VarArr[i3] = new ri6(x49Var2, j2);
                }
            }
        }
        return jD + j2;
    }

    @Override // defpackage.qb9
    public final long getBufferedPositionUs() {
        long bufferedPositionUs = this.a.getBufferedPositionUs();
        if (bufferedPositionUs == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return bufferedPositionUs + this.b;
    }

    @Override // defpackage.qb9
    public final long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.a.getNextLoadPositionUs();
        if (nextLoadPositionUs == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return nextLoadPositionUs + this.b;
    }

    @Override // defpackage.ke6
    public final xga getTrackGroups() {
        return this.a.getTrackGroups();
    }

    @Override // defpackage.qb9
    public final boolean isLoading() {
        return this.a.isLoading();
    }

    @Override // defpackage.ke6
    public final long j(long j, p99 p99Var) {
        long j2 = this.b;
        return this.a.j(j - j2, p99Var) + j2;
    }

    @Override // defpackage.ke6
    public final void maybeThrowPrepareError() {
        this.a.maybeThrowPrepareError();
    }

    @Override // defpackage.ke6
    public final void r(ie6 ie6Var, long j) {
        this.c = ie6Var;
        this.a.r(this, j - this.b);
    }

    @Override // defpackage.ke6
    public final long readDiscontinuity() {
        long discontinuity = this.a.readDiscontinuity();
        return discontinuity == C.TIME_UNSET ? C.TIME_UNSET : discontinuity + this.b;
    }

    @Override // defpackage.qb9
    public final void reevaluateBuffer(long j) {
        this.a.reevaluateBuffer(j - this.b);
    }

    @Override // defpackage.ke6
    public final long seekToUs(long j) {
        long j2 = this.b;
        return this.a.seekToUs(j - j2) + j2;
    }
}
