package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class o98 extends kx8 {
    public final kx8 d;
    public final hv2 e;
    public in8 f;
    public long g;

    public o98(kx8 kx8Var, hv2 hv2Var) {
        kx8Var.getClass();
        this.d = kx8Var;
        this.e = hv2Var;
    }

    @Override // defpackage.kx8
    public final long contentLength() {
        return this.d.contentLength();
    }

    @Override // defpackage.kx8
    public final cg6 contentType() {
        return this.d.contentType();
    }

    @Override // defpackage.kx8
    public final lt0 source() {
        if (this.f == null) {
            this.f = new in8(new zm0(this.d.source(), this));
        }
        in8 in8Var = this.f;
        if (in8Var != null) {
            return in8Var;
        }
        Intrinsics.h("bufferedSource");
        throw null;
    }
}
