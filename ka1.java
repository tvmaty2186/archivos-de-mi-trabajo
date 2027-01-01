package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.b;
import io.bidmachine.media3.exoplayer.source.ClippingMediaSource$IllegalClippingException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ka1 implements je6, he6 {
    public final je6 a;
    public he6 b;
    public ia1[] c = new ia1[0];
    public long d;
    public long e;
    public long f;
    public ClippingMediaSource$IllegalClippingException g;

    public ka1(je6 je6Var, boolean z, long j, long j2) {
        this.a = je6Var;
        this.d = z ? j : C.TIME_UNSET;
        this.e = j;
        this.f = j2;
    }

    public final boolean a() {
        return this.d != C.TIME_UNSET;
    }

    @Override // defpackage.je6
    public final void b(long j) {
        this.a.b(j);
    }

    @Override // defpackage.je6
    public final long c(long j, o99 o99Var) {
        long j2 = this.e;
        if (j == j2) {
            return j2;
        }
        long jI = jya.i(o99Var.a, 0L, j - j2);
        long j3 = o99Var.b;
        long j4 = this.f;
        long jI2 = jya.i(j3, 0L, j4 == Long.MIN_VALUE ? Long.MAX_VALUE : j4 - j);
        if (jI != o99Var.a || jI2 != o99Var.b) {
            o99Var = new o99(jI, jI2);
        }
        return this.a.c(j, o99Var);
    }

    @Override // defpackage.je6
    public final long d(fg3[] fg3VarArr, boolean[] zArr, w49[] w49VarArr, boolean[] zArr2, long j) {
        long j2;
        this.c = new ia1[w49VarArr.length];
        w49[] w49VarArr2 = new w49[w49VarArr.length];
        for (int i2 = 0; i2 < w49VarArr.length; i2++) {
            ia1[] ia1VarArr = this.c;
            ia1 ia1Var = (ia1) w49VarArr[i2];
            ia1VarArr[i2] = ia1Var;
            w49VarArr2[i2] = ia1Var != null ? ia1Var.a : null;
        }
        long jD = this.a.d(fg3VarArr, zArr, w49VarArr2, zArr2, j);
        long j3 = this.f;
        long jMax = Math.max(jD, j);
        if (j3 != Long.MIN_VALUE) {
            jMax = Math.min(jMax, j3);
        }
        if (a()) {
            if (jD >= j) {
                if (jD != 0) {
                    int length = fg3VarArr.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 < length) {
                            fg3 fg3Var = fg3VarArr[i3];
                            if (fg3Var != null) {
                                b selectedFormat = fg3Var.getSelectedFormat();
                                if (!rk6.a(selectedFormat.n, selectedFormat.k)) {
                                }
                            }
                            i3++;
                        }
                    }
                }
                j2 = C.TIME_UNSET;
            }
            j2 = jMax;
        } else {
            j2 = C.TIME_UNSET;
        }
        this.d = j2;
        for (int i4 = 0; i4 < w49VarArr.length; i4++) {
            w49 w49Var = w49VarArr2[i4];
            ia1[] ia1VarArr2 = this.c;
            if (w49Var == null) {
                ia1VarArr2[i4] = null;
            } else {
                ia1 ia1Var2 = ia1VarArr2[i4];
                if (ia1Var2 == null || ia1Var2.a != w49Var) {
                    ia1VarArr2[i4] = new ia1(this, w49Var);
                }
            }
            w49VarArr[i4] = ia1VarArr2[i4];
        }
        return jMax;
    }

    @Override // defpackage.je6
    public final void g(he6 he6Var, long j) {
        this.b = he6Var;
        this.a.g(this, j);
    }

    @Override // defpackage.pb9
    public final long getBufferedPositionUs() {
        long bufferedPositionUs = this.a.getBufferedPositionUs();
        if (bufferedPositionUs != Long.MIN_VALUE) {
            long j = this.f;
            if (j == Long.MIN_VALUE || bufferedPositionUs < j) {
                return bufferedPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.pb9
    public final long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.a.getNextLoadPositionUs();
        if (nextLoadPositionUs != Long.MIN_VALUE) {
            long j = this.f;
            if (j == Long.MIN_VALUE || nextLoadPositionUs < j) {
                return nextLoadPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.je6
    public final wga getTrackGroups() {
        return this.a.getTrackGroups();
    }

    @Override // defpackage.ob9
    public final void h(pb9 pb9Var) {
        he6 he6Var = this.b;
        he6Var.getClass();
        he6Var.h(this);
    }

    @Override // defpackage.pb9
    public final boolean i(zw5 zw5Var) {
        return this.a.i(zw5Var);
    }

    @Override // defpackage.pb9
    public final boolean isLoading() {
        return this.a.isLoading();
    }

    @Override // defpackage.he6
    public final void l(je6 je6Var) {
        if (this.g != null) {
            return;
        }
        he6 he6Var = this.b;
        he6Var.getClass();
        he6Var.l(this);
    }

    @Override // defpackage.je6
    public final void maybeThrowPrepareError() throws ClippingMediaSource$IllegalClippingException {
        ClippingMediaSource$IllegalClippingException clippingMediaSource$IllegalClippingException = this.g;
        if (clippingMediaSource$IllegalClippingException != null) {
            throw clippingMediaSource$IllegalClippingException;
        }
        this.a.maybeThrowPrepareError();
    }

    @Override // defpackage.je6
    public final long readDiscontinuity() {
        if (a()) {
            long j = this.d;
            this.d = C.TIME_UNSET;
            long discontinuity = readDiscontinuity();
            return discontinuity != C.TIME_UNSET ? discontinuity : j;
        }
        long discontinuity2 = this.a.readDiscontinuity();
        if (discontinuity2 == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        long j2 = this.e;
        long j3 = this.f;
        long jMax = Math.max(discontinuity2, j2);
        return j3 != Long.MIN_VALUE ? Math.min(jMax, j3) : jMax;
    }

    @Override // defpackage.pb9
    public final void reevaluateBuffer(long j) {
        this.a.reevaluateBuffer(j);
    }

    @Override // defpackage.je6
    public final long seekToUs(long j) {
        this.d = C.TIME_UNSET;
        for (ia1 ia1Var : this.c) {
            if (ia1Var != null) {
                ia1Var.b = false;
            }
        }
        long jSeekToUs = this.a.seekToUs(j);
        long j2 = this.e;
        long j3 = this.f;
        long jMax = Math.max(jSeekToUs, j2);
        return j3 != Long.MIN_VALUE ? Math.min(jMax, j3) : jMax;
    }
}
