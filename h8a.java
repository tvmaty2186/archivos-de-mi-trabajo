package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public interface h8a {
    default boolean a(Runnable runnable, long j) {
        Boolean bool;
        runnable.getClass();
        try {
            dh0 dh0Var = (dh0) this;
            dh0Var.c(runnable, false);
            dh0Var.e(runnable, j);
            bool = Boolean.TRUE;
        } catch (Throwable unused) {
            bool = null;
        }
        return Intrinsics.b(bool, Boolean.TRUE);
    }

    default boolean b(Runnable runnable) {
        Boolean bool;
        runnable.getClass();
        try {
            execute(runnable);
            bool = Boolean.TRUE;
        } catch (Throwable unused) {
            bool = null;
        }
        return Intrinsics.b(bool, Boolean.TRUE);
    }

    default void execute(Runnable runnable) {
        runnable.getClass();
        dh0 dh0Var = (dh0) this;
        dh0Var.c(runnable, false);
        dh0Var.e(runnable, 0L);
    }
}
