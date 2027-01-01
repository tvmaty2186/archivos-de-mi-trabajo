package defpackage;

import android.util.Log;
import com.google.firebase.crashlytics.internal.settings.a;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class hv1 implements Thread.UncaughtExceptionHandler {
    public final aa4 a;
    public final a b;
    public final Thread.UncaughtExceptionHandler c;
    public final bu1 d;
    public final AtomicBoolean e = new AtomicBoolean(false);

    public hv1(aa4 aa4Var, a aVar, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, bu1 bu1Var) {
        this.a = aa4Var;
        this.b = aVar;
        this.c = uncaughtExceptionHandler;
        this.d = bu1Var;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        AtomicBoolean atomicBoolean = this.e;
        atomicBoolean.set(true);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.c;
        try {
            if (thread == null) {
                Log.e("FirebaseCrashlytics", "Crashlytics will not record uncaught exception; null thread", null);
            } else if (th == null) {
                Log.e("FirebaseCrashlytics", "Crashlytics will not record uncaught exception; null throwable", null);
            } else if (!this.d.b()) {
                this.a.k(this.b, thread, th);
            }
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            } else {
                System.exit(1);
            }
            atomicBoolean.set(false);
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "An error occurred in the uncaught exception handler", e);
        } finally {
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            } else {
                System.exit(1);
            }
            atomicBoolean.set(false);
        }
    }
}
