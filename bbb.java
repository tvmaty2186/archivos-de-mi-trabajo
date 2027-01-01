package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public interface bbb {
    default xab a(Class cls, cr6 cr6Var) {
        return c(cls);
    }

    default xab b(c81 c81Var, cr6 cr6Var) {
        return a(rv.H(c81Var), cr6Var);
    }

    default xab c(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }
}
