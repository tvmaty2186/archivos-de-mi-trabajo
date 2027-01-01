package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class h86 extends kda {
    public final td6 b;

    public h86(td6 td6Var) {
        this.b = td6Var;
    }

    @Override // defpackage.kda
    public final int b(Object obj) {
        return obj == f86.e ? 0 : -1;
    }

    @Override // defpackage.kda
    public final hda f(int i2, hda hdaVar, boolean z) {
        hdaVar.h(z ? 0 : null, z ? f86.e : null, 0, C.TIME_UNSET, 0L, sd.f, true);
        return hdaVar;
    }

    @Override // defpackage.kda
    public final int h() {
        return 1;
    }

    @Override // defpackage.kda
    public final Object l(int i2) {
        return f86.e;
    }

    @Override // defpackage.kda
    public final jda m(int i2, jda jdaVar, long j) {
        jdaVar.b(jda.q, this.b, C.TIME_UNSET, C.TIME_UNSET, C.TIME_UNSET, false, true, null, 0L, C.TIME_UNSET, 0, 0, 0L);
        jdaVar.k = true;
        return jdaVar;
    }

    @Override // defpackage.kda
    public final int o() {
        return 1;
    }
}
