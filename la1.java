package defpackage;

import com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class la1 implements ke6, ie6 {
    public final ke6 a;
    public ie6 b;
    public ja1[] c = new ja1[0];
    public long d;
    public long e;
    public long f;
    public ClippingMediaSource$IllegalClippingException g;

    public la1(ke6 ke6Var, boolean z, long j, long j2) {
        this.a = ke6Var;
        this.d = z ? j : C.TIME_UNSET;
        this.e = j;
        this.f = j2;
    }

    @Override // defpackage.ie6
    public final void a(ke6 ke6Var) {
        if (this.g != null) {
            return;
        }
        ie6 ie6Var = this.b;
        ie6Var.getClass();
        ie6Var.a(this);
    }

    @Override // defpackage.ke6
    public final void b(long j) {
        this.a.b(j);
    }

    @Override // defpackage.ie6
    public final void c(qb9 qb9Var) {
        ie6 ie6Var = this.b;
        ie6Var.getClass();
        ie6Var.c(this);
    }

    @Override // defpackage.qb9
    public final boolean continueLoading(long j) {
        return this.a.continueLoading(j);
    }

    /* JADX WARN: Code duplicated, block: B:83:0x0101  */
    /* JADX WARN: Code duplicated, block: B:93:0x011f  */
    @Override // defpackage.ke6
    public final long d(gg3[] gg3VarArr, boolean[] zArr, x49[] x49VarArr, boolean[] zArr2, long j) {
        long j2;
        vz vzVarD;
        int iB;
        this.c = new ja1[x49VarArr.length];
        x49[] x49VarArr2 = new x49[x49VarArr.length];
        int i2 = 0;
        while (true) {
            x49 x49Var = null;
            if (i2 >= x49VarArr.length) {
                break;
            }
            ja1[] ja1VarArr = this.c;
            ja1 ja1Var = (ja1) x49VarArr[i2];
            ja1VarArr[i2] = ja1Var;
            if (ja1Var != null) {
                x49Var = ja1Var.a;
            }
            x49VarArr2[i2] = x49Var;
            i2++;
        }
        long jD = this.a.d(gg3VarArr, zArr, x49VarArr2, zArr2, j);
        boolean z = true;
        if (e()) {
            long j3 = this.e;
            if (j != j3 || j3 == 0) {
                j2 = C.TIME_UNSET;
            } else {
                int length = gg3VarArr.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        j2 = C.TIME_UNSET;
                    } else {
                        gg3 gg3Var = gg3VarArr[i3];
                        if (gg3Var != null) {
                            ox3 selectedFormat = gg3Var.getSelectedFormat();
                            String str = selectedFormat.l;
                            String str2 = selectedFormat.f3848i;
                            ArrayList arrayList = qk6.a;
                            if (str != null) {
                                switch (str) {
                                    case "audio/eac3-joc":
                                    case "audio/mpeg-L1":
                                    case "audio/mpeg-L2":
                                    case "audio/ac3":
                                    case "audio/raw":
                                    case "audio/eac3":
                                    case "audio/flac":
                                    case "audio/mpeg":
                                    case "audio/g711-alaw":
                                    case "audio/g711-mlaw":
                                        continue;
                                        break;
                                    case "audio/mp4a-latm":
                                        if (str2 != null && (vzVarD = qk6.d(str2)) != null && (iB = vzVarD.b()) != 0 && iB != 16) {
                                            break;
                                        } else {
                                            break;
                                        }
                                        break;
                                }
                            }
                            j2 = jD;
                        }
                        i3++;
                    }
                }
            }
        } else {
            j2 = C.TIME_UNSET;
        }
        this.d = j2;
        if (jD != j) {
            if (jD >= this.e) {
                long j4 = this.f;
                if (j4 != Long.MIN_VALUE && jD > j4) {
                    z = false;
                }
            } else {
                z = false;
            }
        }
        jna.h(z);
        for (int i4 = 0; i4 < x49VarArr.length; i4++) {
            x49 x49Var2 = x49VarArr2[i4];
            ja1[] ja1VarArr2 = this.c;
            if (x49Var2 == null) {
                ja1VarArr2[i4] = null;
            } else {
                ja1 ja1Var2 = ja1VarArr2[i4];
                if (ja1Var2 == null || ja1Var2.a != x49Var2) {
                    ja1VarArr2[i4] = new ja1(this, x49Var2);
                }
            }
            x49VarArr[i4] = ja1VarArr2[i4];
        }
        return jD;
    }

    public final boolean e() {
        return this.d != C.TIME_UNSET;
    }

    @Override // defpackage.qb9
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

    @Override // defpackage.qb9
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
        long j2 = this.e;
        if (j == j2) {
            return j2;
        }
        long jI = iya.i(p99Var.a, 0L, j - j2);
        long j3 = p99Var.b;
        long j4 = this.f;
        long jI2 = iya.i(j3, 0L, j4 == Long.MIN_VALUE ? Long.MAX_VALUE : j4 - j);
        if (jI != p99Var.a || jI2 != p99Var.b) {
            p99Var = new p99(jI, jI2);
        }
        return this.a.j(j, p99Var);
    }

    @Override // defpackage.ke6
    public final void maybeThrowPrepareError() throws ClippingMediaSource$IllegalClippingException {
        ClippingMediaSource$IllegalClippingException clippingMediaSource$IllegalClippingException = this.g;
        if (clippingMediaSource$IllegalClippingException != null) {
            throw clippingMediaSource$IllegalClippingException;
        }
        this.a.maybeThrowPrepareError();
    }

    @Override // defpackage.ke6
    public final void r(ie6 ie6Var, long j) {
        this.b = ie6Var;
        this.a.r(this, j);
    }

    @Override // defpackage.ke6
    public final long readDiscontinuity() {
        if (e()) {
            long j = this.d;
            this.d = C.TIME_UNSET;
            long discontinuity = readDiscontinuity();
            return discontinuity != C.TIME_UNSET ? discontinuity : j;
        }
        long discontinuity2 = this.a.readDiscontinuity();
        if (discontinuity2 == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        jna.h(discontinuity2 >= this.e);
        long j2 = this.f;
        jna.h(j2 == Long.MIN_VALUE || discontinuity2 <= j2);
        return discontinuity2;
    }

    @Override // defpackage.qb9
    public final void reevaluateBuffer(long j) {
        this.a.reevaluateBuffer(j);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    @Override // defpackage.ke6
    public final long seekToUs(long j) {
        this.d = C.TIME_UNSET;
        boolean z = false;
        for (ja1 ja1Var : this.c) {
            if (ja1Var != null) {
                ja1Var.b = false;
            }
        }
        long jSeekToUs = this.a.seekToUs(j);
        if (jSeekToUs == j) {
            z = true;
        } else if (jSeekToUs >= this.e) {
            long j2 = this.f;
            if (j2 == Long.MIN_VALUE || jSeekToUs <= j2) {
                z = true;
            }
        }
        jna.h(z);
        return jSeekToUs;
    }
}
