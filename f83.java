package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class f83 implements yw4 {
    public final boolean a;

    public f83(boolean z) {
        this.a = z;
    }

    @Override // defpackage.yw4
    public final z57 b() {
        return null;
    }

    @Override // defpackage.yw4
    public final boolean isActive() {
        return this.a;
    }

    public final String toString() {
        return ij6.i('}', this.a ? "Active" : "New", new StringBuilder("Empty{"));
    }
}
