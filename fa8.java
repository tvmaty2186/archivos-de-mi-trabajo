package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class fa8 implements we6 {
    public final a22 a;
    public final da8 b;
    public final opb c;
    public final oya d;
    public final int e;

    public fa8(a22 a22Var, b82 b82Var) {
        da8 da8Var = new da8(b82Var, 0);
        opb opbVar = new opb(17);
        oya oyaVar = new oya(7);
        this.a = a22Var;
        this.b = da8Var;
        this.c = opbVar;
        this.d = oyaVar;
        this.e = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
    }

    @Override // defpackage.we6
    public final bf0 a(td6 td6Var) {
        td6Var.b.getClass();
        Object obj = td6Var.b.f;
        this.c.getClass();
        td6Var.b.getClass();
        td6Var.b.getClass();
        return new ha8(td6Var, this.a, this.b, c23.a, this.d, this.e);
    }
}
