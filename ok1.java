package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public interface ok1 {
    default Object a(Class cls) {
        return c(xd8.a(cls));
    }

    tb8 b(xd8 xd8Var);

    default Object c(xd8 xd8Var) {
        tb8 tb8VarF = f(xd8Var);
        if (tb8VarF == null) {
            return null;
        }
        return tb8VarF.get();
    }

    default tb8 d(Class cls) {
        return f(xd8.a(cls));
    }

    hh7 e(xd8 xd8Var);

    tb8 f(xd8 xd8Var);

    default Set g(xd8 xd8Var) {
        return (Set) b(xd8Var).get();
    }
}
