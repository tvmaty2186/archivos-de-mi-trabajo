package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ix8 extends kx8 {
    public final /* synthetic */ cg6 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ lt0 f;

    public ix8(cg6 cg6Var, long j, lt0 lt0Var) {
        this.d = cg6Var;
        this.e = j;
        this.f = lt0Var;
    }

    @Override // defpackage.kx8
    public final long contentLength() {
        return this.e;
    }

    @Override // defpackage.kx8
    public final cg6 contentType() {
        return this.d;
    }

    @Override // defpackage.kx8
    public final lt0 source() {
        return this.f;
    }
}
