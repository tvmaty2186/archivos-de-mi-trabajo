package defpackage;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y93 {
    public abstract void bind(n29 n29Var, Object obj);

    public abstract String createQuery();

    public final int handle(@NotNull g29 g29Var, @Nullable Object obj) {
        g29Var.getClass();
        if (obj == null) {
            return 0;
        }
        n29 n29VarO = g29Var.O(createQuery());
        try {
            bind(n29VarO, obj);
            n29VarO.N();
            abc.t(n29VarO, null);
            return abc.A(g29Var);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                abc.t(n29VarO, th);
                throw th2;
            }
        }
    }

    public final int handleMultiple(@NotNull g29 g29Var, @Nullable Iterable<Object> iterable) {
        g29Var.getClass();
        int iA = 0;
        if (iterable == null) {
            return 0;
        }
        n29 n29VarO = g29Var.O(createQuery());
        try {
            for (Object obj : iterable) {
                if (obj != null) {
                    bind(n29VarO, obj);
                    n29VarO.N();
                    n29VarO.reset();
                    iA += abc.A(g29Var);
                }
            }
            Unit unit = Unit.a;
            abc.t(n29VarO, null);
            return iA;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                abc.t(n29VarO, th);
                throw th2;
            }
        }
    }

    public final int handleMultiple(@NotNull g29 g29Var, @Nullable Object[] objArr) {
        g29Var.getClass();
        int iA = 0;
        if (objArr == null) {
            return 0;
        }
        n29 n29VarO = g29Var.O(createQuery());
        try {
            f1 f1VarM = mq5.M(objArr);
            while (f1VarM.hasNext()) {
                Object next = f1VarM.next();
                if (next != null) {
                    bind(n29VarO, next);
                    n29VarO.N();
                    n29VarO.reset();
                    iA += abc.A(g29Var);
                }
            }
            Unit unit = Unit.a;
            abc.t(n29VarO, null);
            return iA;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                abc.t(n29VarO, th);
                throw th2;
            }
        }
    }
}
