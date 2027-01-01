package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ru8 extends tu8 {
    public final /* synthetic */ cg6 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ int f;

    public ru8(cg6 cg6Var, byte[] bArr, int i2, int i3) {
        this.c = cg6Var;
        this.d = i2;
        this.e = bArr;
        this.f = i3;
    }

    @Override // defpackage.tu8
    public final long contentLength() {
        return this.d;
    }

    @Override // defpackage.tu8
    public final cg6 contentType() {
        return this.c;
    }

    @Override // defpackage.tu8
    public final void writeTo(kt0 kt0Var) {
        kt0Var.getClass();
        kt0Var.x0(this.f, this.d, this.e);
    }
}
