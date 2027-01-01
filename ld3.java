package defpackage;

import android.os.Looper;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ld3 implements Thread.UncaughtExceptionHandler {
    public final Thread.UncaughtExceptionHandler a;

    public ld3(n2b n2bVar) {
        this.a = n2bVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        thread.getClass();
        th.getClass();
        zy5.a.g("crash", th);
        boolean zM = StringsKt.M(String.valueOf(th.getCause()), "DeadSystemException", false);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.a;
        if (!zM) {
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        } else if (Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
            try {
                Looper.loop();
            } catch (Exception e) {
                FirebaseCrashlytics firebaseCrashlyticsC = ap3.c();
                if (firebaseCrashlyticsC != null) {
                    firebaseCrashlyticsC.log("ExceptionHandlerImpl do Looper failed");
                }
                FirebaseCrashlytics firebaseCrashlyticsC2 = ap3.c();
                if (firebaseCrashlyticsC2 != null) {
                    firebaseCrashlyticsC2.recordException(e);
                }
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), e);
                }
            }
        }
    }
}
