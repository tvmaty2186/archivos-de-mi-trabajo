package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ea8 implements ve6 {
    public final z12 a;
    public final kw3 b;
    public final o72 c;
    public final mf9 d;
    public final int e;

    public ea8(z12 z12Var, a82 a82Var) {
        kw3 kw3Var = new kw3(a82Var, 29);
        o72 o72Var = new o72();
        mf9 mf9Var = new mf9(7);
        this.a = z12Var;
        this.b = kw3Var;
        this.c = o72Var;
        this.d = mf9Var;
        this.e = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
    }

    @Override // defpackage.ve6
    public final af0 b(ud6 ud6Var) {
        ud6Var.b.getClass();
        return new ga8(ud6Var, this.a, this.b, this.c.b(ud6Var), this.d, this.e, null);
    }
}
