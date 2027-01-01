package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class d56 implements dj6 {
    public dj6[] a;

    @Override // defpackage.dj6
    public final oz9 a(Class cls) {
        for (dj6 dj6Var : this.a) {
            if (dj6Var.b(cls)) {
                return dj6Var.a(cls);
            }
        }
        zg0.v("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.dj6
    public final boolean b(Class cls) {
        for (dj6 dj6Var : this.a) {
            if (dj6Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
