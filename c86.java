package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class c86 implements je6, he6 {
    public final xe6 a;
    public final long b;
    public final e52 c;
    public af0 d;
    public je6 e;
    public he6 f;
    public long g = C.TIME_UNSET;

    public c86(xe6 xe6Var, e52 e52Var, long j) {
        this.a = xe6Var;
        this.c = e52Var;
        this.b = j;
    }

    public final void a(xe6 xe6Var) {
        long j = this.g;
        if (j == C.TIME_UNSET) {
            j = this.b;
        }
        af0 af0Var = this.d;
        af0Var.getClass();
        je6 je6VarB = af0Var.b(xe6Var, this.c, j);
        this.e = je6VarB;
        if (this.f != null) {
            je6VarB.g(this, j);
        }
    }

    @Override // defpackage.je6
    public final void b(long j) {
        je6 je6Var = this.e;
        int i2 = jya.a;
        je6Var.b(j);
    }

    @Override // defpackage.je6
    public final long c(long j, o99 o99Var) {
        je6 je6Var = this.e;
        int i2 = jya.a;
        return je6Var.c(j, o99Var);
    }

    @Override // defpackage.je6
    public final long d(fg3[] fg3VarArr, boolean[] zArr, w49[] w49VarArr, boolean[] zArr2, long j) {
        long j2 = this.g;
        if (j2 != C.TIME_UNSET && j == this.b) {
            j = j2;
        }
        this.g = C.TIME_UNSET;
        je6 je6Var = this.e;
        int i2 = jya.a;
        return je6Var.d(fg3VarArr, zArr, w49VarArr, zArr2, j);
    }

    @Override // defpackage.je6
    public final void g(he6 he6Var, long j) {
        this.f = he6Var;
        je6 je6Var = this.e;
        if (je6Var != null) {
            long j2 = this.g;
            if (j2 == C.TIME_UNSET) {
                j2 = this.b;
            }
            je6Var.g(this, j2);
        }
    }

    @Override // defpackage.pb9
    public final long getBufferedPositionUs() {
        je6 je6Var = this.e;
        int i2 = jya.a;
        return je6Var.getBufferedPositionUs();
    }

    @Override // defpackage.pb9
    public final long getNextLoadPositionUs() {
        je6 je6Var = this.e;
        int i2 = jya.a;
        return je6Var.getNextLoadPositionUs();
    }

    @Override // defpackage.je6
    public final wga getTrackGroups() {
        je6 je6Var = this.e;
        int i2 = jya.a;
        return je6Var.getTrackGroups();
    }

    @Override // defpackage.ob9
    public final void h(pb9 pb9Var) {
        he6 he6Var = this.f;
        int i2 = jya.a;
        he6Var.h(this);
    }

    @Override // defpackage.pb9
    public final boolean i(zw5 zw5Var) {
        je6 je6Var = this.e;
        return je6Var != null && je6Var.i(zw5Var);
    }

    @Override // defpackage.pb9
    public final boolean isLoading() {
        je6 je6Var = this.e;
        return je6Var != null && je6Var.isLoading();
    }

    @Override // defpackage.he6
    public final void l(je6 je6Var) {
        he6 he6Var = this.f;
        int i2 = jya.a;
        he6Var.l(this);
    }

    @Override // defpackage.je6
    public final void maybeThrowPrepareError() {
        je6 je6Var = this.e;
        if (je6Var != null) {
            je6Var.maybeThrowPrepareError();
            return;
        }
        af0 af0Var = this.d;
        if (af0Var != null) {
            af0Var.j();
        }
    }

    @Override // defpackage.je6
    public final long readDiscontinuity() {
        je6 je6Var = this.e;
        int i2 = jya.a;
        return je6Var.readDiscontinuity();
    }

    @Override // defpackage.pb9
    public final void reevaluateBuffer(long j) {
        je6 je6Var = this.e;
        int i2 = jya.a;
        je6Var.reevaluateBuffer(j);
    }

    @Override // defpackage.je6
    public final long seekToUs(long j) {
        je6 je6Var = this.e;
        int i2 = jya.a;
        return je6Var.seekToUs(j);
    }
}
