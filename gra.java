package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class gra {
    public static final foa a = new foa();

    public static void a(Runnable runnable) {
        a.getClass();
        try {
            if (runnable instanceof qz0) {
                ((qz0) runnable).a(false);
            }
        } catch (Throwable unused) {
        }
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = foa.a;
        if (looperMyLooper == handler.getLooper()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }
}
