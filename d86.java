package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class d86 implements ke6, ie6 {
    public final ye6 a;
    public final long b;
    public final e52 c;
    public bf0 d;
    public ke6 e;
    public ie6 f;
    public long g = C.TIME_UNSET;

    public d86(ye6 ye6Var, e52 e52Var, long j) {
        this.a = ye6Var;
        this.c = e52Var;
        this.b = j;
    }

    @Override // defpackage.ie6
    public final void a(ke6 ke6Var) {
        ie6 ie6Var = this.f;
        int i2 = iya.a;
        ie6Var.a(this);
    }

    @Override // defpackage.ke6
    public final void b(long j) {
        ke6 ke6Var = this.e;
        int i2 = iya.a;
        ke6Var.b(j);
    }

    @Override // defpackage.ie6
    public final void c(qb9 qb9Var) {
        ie6 ie6Var = this.f;
        int i2 = iya.a;
        ie6Var.c(this);
    }

    @Override // defpackage.qb9
    public final boolean continueLoading(long j) {
        ke6 ke6Var = this.e;
        return ke6Var != null && ke6Var.continueLoading(j);
    }

    @Override // defpackage.ke6
    public final long d(gg3[] gg3VarArr, boolean[] zArr, x49[] x49VarArr, boolean[] zArr2, long j) {
        long j2 = this.g;
        if (j2 != C.TIME_UNSET && j == this.b) {
            this.g = C.TIME_UNSET;
            j = j2;
        }
        ke6 ke6Var = this.e;
        int i2 = iya.a;
        return ke6Var.d(gg3VarArr, zArr, x49VarArr, zArr2, j);
    }

    public final void e(ye6 ye6Var) {
        long j = this.g;
        if (j == C.TIME_UNSET) {
            j = this.b;
        }
        bf0 bf0Var = this.d;
        bf0Var.getClass();
        ke6 ke6VarA = bf0Var.a(ye6Var, this.c, j);
        this.e = ke6VarA;
        if (this.f != null) {
            ke6VarA.r(this, j);
        }
    }

    @Override // defpackage.qb9
    public final long getBufferedPositionUs() {
        ke6 ke6Var = this.e;
        int i2 = iya.a;
        return ke6Var.getBufferedPositionUs();
    }

    @Override // defpackage.qb9
    public final long getNextLoadPositionUs() {
        ke6 ke6Var = this.e;
        int i2 = iya.a;
        return ke6Var.getNextLoadPositionUs();
    }

    @Override // defpackage.ke6
    public final xga getTrackGroups() {
        ke6 ke6Var = this.e;
        int i2 = iya.a;
        return ke6Var.getTrackGroups();
    }

    @Override // defpackage.qb9
    public final boolean isLoading() {
        ke6 ke6Var = this.e;
        return ke6Var != null && ke6Var.isLoading();
    }

    @Override // defpackage.ke6
    public final long j(long j, p99 p99Var) {
        ke6 ke6Var = this.e;
        int i2 = iya.a;
        return ke6Var.j(j, p99Var);
    }

    @Override // defpackage.ke6
    public final void maybeThrowPrepareError() {
        ke6 ke6Var = this.e;
        if (ke6Var != null) {
            ke6Var.maybeThrowPrepareError();
            return;
        }
        bf0 bf0Var = this.d;
        if (bf0Var != null) {
            bf0Var.i();
        }
    }

    @Override // defpackage.ke6
    public final void r(ie6 ie6Var, long j) {
        this.f = ie6Var;
        ke6 ke6Var = this.e;
        if (ke6Var != null) {
            long j2 = this.g;
            if (j2 == C.TIME_UNSET) {
                j2 = this.b;
            }
            ke6Var.r(this, j2);
        }
    }

    @Override // defpackage.ke6
    public final long readDiscontinuity() {
        ke6 ke6Var = this.e;
        int i2 = iya.a;
        return ke6Var.readDiscontinuity();
    }

    @Override // defpackage.qb9
    public final void reevaluateBuffer(long j) {
        ke6 ke6Var = this.e;
        int i2 = iya.a;
        ke6Var.reevaluateBuffer(j);
    }

    @Override // defpackage.ke6
    public final long seekToUs(long j) {
        ke6 ke6Var = this.e;
        int i2 = iya.a;
        return ke6Var.seekToUs(j);
    }
}
