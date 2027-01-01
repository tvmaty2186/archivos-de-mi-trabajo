package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.exoplayer.source.ClippingMediaSource$IllegalClippingException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class na1 extends ny3 {
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;

    public na1(lda ldaVar, long j, long j2) throws ClippingMediaSource$IllegalClippingException {
        super(ldaVar);
        if (j2 != Long.MIN_VALUE && j2 < j) {
            throw new ClippingMediaSource$IllegalClippingException(2, j, j2);
        }
        boolean z = false;
        if (ldaVar.h() != 1) {
            throw new ClippingMediaSource$IllegalClippingException(0);
        }
        ida idaVarM = ldaVar.m(0, new ida(), 0L);
        long jMax = Math.max(0L, j);
        if (!idaVarM.j && jMax != 0 && !idaVarM.g) {
            throw new ClippingMediaSource$IllegalClippingException(1);
        }
        long jMax2 = j2 == Long.MIN_VALUE ? idaVarM.l : Math.max(0L, j2);
        long j3 = idaVarM.l;
        long j4 = C.TIME_UNSET;
        if (j3 != C.TIME_UNSET) {
            jMax2 = jMax2 > j3 ? j3 : jMax2;
            if (jMax > jMax2) {
                jMax = jMax2;
            }
        }
        this.c = jMax;
        this.d = jMax2;
        this.e = jMax2 != C.TIME_UNSET ? jMax2 - jMax : j4;
        if (idaVarM.f3014h && (jMax2 == C.TIME_UNSET || (j3 != C.TIME_UNSET && jMax2 == j3))) {
            z = true;
        }
        this.f = z;
    }

    @Override // defpackage.ny3, defpackage.lda
    public final gda f(int i2, gda gdaVar, boolean z) {
        this.b.f(0, gdaVar, z);
        long j = gdaVar.e - this.c;
        long j2 = this.e;
        long j3 = C.TIME_UNSET;
        if (j2 != C.TIME_UNSET) {
            j3 = j2 - j;
        }
        gdaVar.h(gdaVar.a, gdaVar.b, 0, j3, j, rd.c, false);
        return gdaVar;
    }

    @Override // defpackage.ny3, defpackage.lda
    public final ida m(int i2, ida idaVar, long j) {
        this.b.m(0, idaVar, 0L);
        long j2 = idaVar.o;
        long j3 = this.c;
        idaVar.o = j2 + j3;
        idaVar.l = this.e;
        idaVar.f3014h = this.f;
        long j4 = idaVar.k;
        if (j4 != C.TIME_UNSET) {
            long jMax = Math.max(j4, j3);
            idaVar.k = jMax;
            long j5 = this.d;
            if (j5 != C.TIME_UNSET) {
                jMax = Math.min(jMax, j5);
            }
            idaVar.k = jMax - j3;
        }
        long jB0 = jya.b0(j3);
        long j6 = idaVar.d;
        if (j6 != C.TIME_UNSET) {
            idaVar.d = j6 + jB0;
        }
        long j7 = idaVar.e;
        if (j7 != C.TIME_UNSET) {
            idaVar.e = j7 + jB0;
        }
        return idaVar;
    }
}
