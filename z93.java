package defpackage;

import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a;
import kotlin.collections.builders.ListBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z93 {
    public abstract void bind(n29 n29Var, Object obj);

    public abstract String createQuery();

    public final void insert(@NotNull g29 g29Var, @Nullable Object[] objArr) {
        g29Var.getClass();
        if (objArr == null) {
            return;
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
                }
            }
            Unit unit = Unit.a;
            abc.t(n29VarO, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                abc.t(n29VarO, th);
                throw th2;
            }
        }
    }

    public final long insertAndReturnId(@NotNull g29 g29Var, @Nullable Object obj) {
        g29Var.getClass();
        if (obj == null) {
            return -1L;
        }
        n29 n29VarO = g29Var.O(createQuery());
        try {
            bind(n29VarO, obj);
            n29VarO.N();
            abc.t(n29VarO, null);
            return abc.y(g29Var);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                abc.t(n29VarO, th);
                throw th2;
            }
        }
    }

    @NotNull
    public final long[] insertAndReturnIdsArray(@NotNull g29 g29Var, @Nullable Collection<Object> collection) {
        long jY;
        g29Var.getClass();
        if (collection == null) {
            return new long[0];
        }
        n29 n29VarO = g29Var.O(createQuery());
        try {
            int size = collection.size();
            long[] jArr = new long[size];
            for (int i2 = 0; i2 < size; i2++) {
                Object objL = CollectionsKt.L(i2, collection);
                if (objL != null) {
                    bind(n29VarO, objL);
                    n29VarO.N();
                    n29VarO.reset();
                    jY = abc.y(g29Var);
                } else {
                    jY = -1;
                }
                jArr[i2] = jY;
            }
            abc.t(n29VarO, null);
            return jArr;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                abc.t(n29VarO, th);
                throw th2;
            }
        }
    }

    @NotNull
    public final Long[] insertAndReturnIdsArrayBox(@NotNull g29 g29Var, @Nullable Collection<Object> collection) {
        long jY;
        g29Var.getClass();
        if (collection == null) {
            return new Long[0];
        }
        n29 n29VarO = g29Var.O(createQuery());
        try {
            int size = collection.size();
            Long[] lArr = new Long[size];
            for (int i2 = 0; i2 < size; i2++) {
                Object objL = CollectionsKt.L(i2, collection);
                if (objL != null) {
                    bind(n29VarO, objL);
                    n29VarO.N();
                    n29VarO.reset();
                    jY = abc.y(g29Var);
                } else {
                    jY = -1;
                }
                lArr[i2] = Long.valueOf(jY);
            }
            abc.t(n29VarO, null);
            return lArr;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                abc.t(n29VarO, th);
                throw th2;
            }
        }
    }

    @NotNull
    public final List<Long> insertAndReturnIdsList(@NotNull g29 g29Var, @Nullable Collection<Object> collection) {
        g29Var.getClass();
        if (collection == null) {
            return EmptyList.INSTANCE;
        }
        ListBuilder listBuilderA = a.a();
        n29 n29VarO = g29Var.O(createQuery());
        try {
            for (Object obj : collection) {
                if (obj != null) {
                    bind(n29VarO, obj);
                    n29VarO.N();
                    n29VarO.reset();
                    listBuilderA.add(Long.valueOf(abc.y(g29Var)));
                } else {
                    listBuilderA.add(-1L);
                }
            }
            Unit unit = Unit.a;
            abc.t(n29VarO, null);
            return listBuilderA.build();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                abc.t(n29VarO, th);
                throw th2;
            }
        }
    }

    public final void insert(@NotNull g29 g29Var, @Nullable Object obj) {
        g29Var.getClass();
        if (obj == null) {
            return;
        }
        n29 n29VarO = g29Var.O(createQuery());
        try {
            bind(n29VarO, obj);
            n29VarO.N();
            abc.t(n29VarO, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                abc.t(n29VarO, th);
                throw th2;
            }
        }
    }

    public final void insert(@NotNull g29 g29Var, @Nullable Iterable<Object> iterable) {
        g29Var.getClass();
        if (iterable == null) {
            return;
        }
        n29 n29VarO = g29Var.O(createQuery());
        try {
            for (Object obj : iterable) {
                if (obj != null) {
                    bind(n29VarO, obj);
                    n29VarO.N();
                    n29VarO.reset();
                }
            }
            Unit unit = Unit.a;
            abc.t(n29VarO, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                abc.t(n29VarO, th);
                throw th2;
            }
        }
    }

    @NotNull
    public final long[] insertAndReturnIdsArray(@NotNull g29 g29Var, @Nullable Object[] objArr) {
        long jY;
        g29Var.getClass();
        if (objArr == null) {
            return new long[0];
        }
        n29 n29VarO = g29Var.O(createQuery());
        try {
            int length = objArr.length;
            long[] jArr = new long[length];
            for (int i2 = 0; i2 < length; i2++) {
                Object obj = objArr[i2];
                if (obj != null) {
                    bind(n29VarO, obj);
                    n29VarO.N();
                    n29VarO.reset();
                    jY = abc.y(g29Var);
                } else {
                    jY = -1;
                }
                jArr[i2] = jY;
            }
            abc.t(n29VarO, null);
            return jArr;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                abc.t(n29VarO, th);
                throw th2;
            }
        }
    }

    @NotNull
    public final Long[] insertAndReturnIdsArrayBox(@NotNull g29 g29Var, @Nullable Object[] objArr) {
        long jY;
        g29Var.getClass();
        if (objArr == null) {
            return new Long[0];
        }
        n29 n29VarO = g29Var.O(createQuery());
        try {
            int length = objArr.length;
            Long[] lArr = new Long[length];
            for (int i2 = 0; i2 < length; i2++) {
                Object obj = objArr[i2];
                if (obj != null) {
                    bind(n29VarO, obj);
                    n29VarO.N();
                    n29VarO.reset();
                    jY = abc.y(g29Var);
                } else {
                    jY = -1;
                }
                lArr[i2] = Long.valueOf(jY);
            }
            abc.t(n29VarO, null);
            return lArr;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                abc.t(n29VarO, th);
                throw th2;
            }
        }
    }

    @NotNull
    public final List<Long> insertAndReturnIdsList(@NotNull g29 g29Var, @Nullable Object[] objArr) {
        g29Var.getClass();
        if (objArr == null) {
            return EmptyList.INSTANCE;
        }
        ListBuilder listBuilderA = a.a();
        n29 n29VarO = g29Var.O(createQuery());
        try {
            for (Object obj : objArr) {
                if (obj != null) {
                    bind(n29VarO, obj);
                    n29VarO.N();
                    n29VarO.reset();
                    listBuilderA.add(Long.valueOf(abc.y(g29Var)));
                } else {
                    listBuilderA.add(-1L);
                }
            }
            Unit unit = Unit.a;
            abc.t(n29VarO, null);
            return listBuilderA.build();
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
