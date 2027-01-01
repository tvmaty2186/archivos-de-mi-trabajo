package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class g86 extends lda {
    public final ud6 b;

    public g86(ud6 ud6Var) {
        this.b = ud6Var;
    }

    @Override // defpackage.lda
    public final int b(Object obj) {
        return obj == e86.e ? 0 : -1;
    }

    @Override // defpackage.lda
    public final gda f(int i2, gda gdaVar, boolean z) {
        gdaVar.h(z ? 0 : null, z ? e86.e : null, 0, C.TIME_UNSET, 0L, rd.c, true);
        return gdaVar;
    }

    @Override // defpackage.lda
    public final int h() {
        return 1;
    }

    @Override // defpackage.lda
    public final Object l(int i2) {
        return e86.e;
    }

    @Override // defpackage.lda
    public final ida m(int i2, ida idaVar, long j) {
        Object obj = ida.p;
        idaVar.b(this.b, null, C.TIME_UNSET, C.TIME_UNSET, C.TIME_UNSET, false, true, null, 0L, C.TIME_UNSET, 0, 0L);
        idaVar.j = true;
        return idaVar;
    }

    @Override // defpackage.lda
    public final int o() {
        return 1;
    }
}
