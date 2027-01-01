package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k78 extends is9 {
    public final /* synthetic */ int a;
    public final long b;
    public final long c;

    public k78(long j, long j2, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = j;
                this.c = j2;
                break;
            default:
                this.b = j2;
                this.c = j;
                break;
        }
    }

    public static long b(long j, gl7 gl7Var) {
        long jT = gl7Var.t();
        return (128 & jT) != 0 ? 8589934591L & ((((jT & 1) << 32) | gl7Var.v()) + j) : C.TIME_UNSET;
    }

    @Override // defpackage.is9
    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
                sb.append(this.b);
                sb.append(", identifier= ");
                return jl5.g(this.c, " }", sb);
            default:
                StringBuilder sb2 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
                sb2.append(this.b);
                sb2.append(", playbackPositionUs= ");
                return jl5.g(this.c, " }", sb2);
        }
    }
}
