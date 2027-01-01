package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class f56 implements fj6 {
    public fj6[] a;

    @Override // defpackage.fj6
    public final og8 a(Class cls) {
        for (fj6 fj6Var : this.a) {
            if (fj6Var.b(cls)) {
                return fj6Var.a(cls);
            }
        }
        zg0.v("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.fj6
    public final boolean b(Class cls) {
        for (fj6 fj6Var : this.a) {
            if (fj6Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
