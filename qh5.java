package defpackage;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qh5 implements Thread.UncaughtExceptionHandler {
    public static final ThreadLocal e = new ThreadLocal();
    public final Function2 a;
    public final Function0 b;
    public final Thread.UncaughtExceptionHandler c;
    public volatile boolean d;

    public qh5(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Function2 function2) {
        uo4 uo4Var = new uo4(19);
        this.a = function2;
        this.b = uo4Var;
        this.c = uncaughtExceptionHandler instanceof qh5 ? ((qh5) uncaughtExceptionHandler).c : uncaughtExceptionHandler;
        this.d = true;
    }

    public final void a() {
        this.d = false;
        lw3 lw3Var = new lw3(this, 14);
        if (Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
            lw3Var.run();
        } else {
            new Handler(Looper.getMainLooper()).post(lw3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #0 {all -> 0x0039, blocks: (B:9:0x0021, B:11:0x0025, B:15:0x002e, B:12:0x0029, B:6:0x0018, B:8:0x001c), top: B:21:0x0018, inners: #1 }] */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        thread.getClass();
        th.getClass();
        ThreadLocal threadLocal = e;
        Object obj = threadLocal.get();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.b(obj, bool)) {
            return;
        }
        threadLocal.set(bool);
        try {
            try {
                if (this.d) {
                    this.a.invoke(thread, th);
                }
                uncaughtExceptionHandler = this.c;
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                } else {
                    this.b.invoke();
                }
            } catch (Throwable unused) {
                uncaughtExceptionHandler = this.c;
                if (uncaughtExceptionHandler == null) {
                    this.b.invoke();
                }
            }
        } finally {
            e.remove();
        }
    }
}
