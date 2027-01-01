package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class dt4 extends kx8 {
    public final String d;
    public final kx8 e;
    public final long f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f2641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in8 f2642i;

    public dt4(String str, kx8 kx8Var, long j, long j2, int i2, String str2) {
        kx8Var.getClass();
        this.d = str;
        this.e = kx8Var;
        this.f = j;
        this.g = j2;
        this.f2641h = str2;
    }

    @Override // defpackage.kx8
    public final long contentLength() {
        return this.f;
    }

    @Override // defpackage.kx8
    public final cg6 contentType() {
        return this.e.contentType();
    }

    @Override // defpackage.kx8
    public final lt0 source() {
        if (this.f2642i == null) {
            this.f2642i = new in8(new ct4(this, this.e.source()));
        }
        in8 in8Var = this.f2642i;
        in8Var.getClass();
        return in8Var;
    }
}
