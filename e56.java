package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class e56 implements ej6 {
    public ej6[] a;

    @Override // defpackage.ej6
    public final cj6 a(Class cls) {
        for (ej6 ej6Var : this.a) {
            if (ej6Var.b(cls)) {
                return ej6Var.a(cls);
            }
        }
        zg0.v("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.ej6
    public final boolean b(Class cls) {
        for (ej6 ej6Var : this.a) {
            if (ej6Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
