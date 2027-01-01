package defpackage;

import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class fra {
    public static final yna a;

    static {
        Looper mainLooper = Looper.getMainLooper();
        mainLooper.getClass();
        a = new yna(mainLooper);
    }

    public static final void a(Runnable runnable) {
        a.b(runnable);
    }

    public static void b(t78 t78Var, ud3 ud3Var) {
        if (ud3Var == null) {
            return;
        }
        a(new iw9(15, ud3Var, t78Var));
    }
}
