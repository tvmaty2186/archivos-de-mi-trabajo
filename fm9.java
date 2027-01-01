package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class fm9 implements m99 {
    @Override // defpackage.m99
    public final long getDurationUs() {
        return C.TIME_UNSET;
    }

    @Override // defpackage.m99
    public final k99 getSeekPoints(long j) {
        q99 q99Var = new q99(j, 0L);
        return new k99(q99Var, q99Var);
    }

    @Override // defpackage.m99
    public final boolean isSeekable() {
        return true;
    }
}
