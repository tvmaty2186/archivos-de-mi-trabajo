package io.adjoe.core.net;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class y implements Thread.UncaughtExceptionHandler {
    public static volatile y b;
    public final Thread.UncaughtExceptionHandler a;

    public y(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.a = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        String name;
        u4 u4Var = new u4("uncaught-exception");
        u4Var.e = "Uncaught exception in thread " + thread.getName();
        u4Var.b.put("ThreadID", Long.valueOf(thread.getId()));
        String name2 = thread.getName();
        name2.getClass();
        u4Var.b.put("ThreadName", name2);
        try {
            ThreadGroup threadGroup = thread.getThreadGroup();
            if (threadGroup != null) {
                name = threadGroup.getName();
                name.getClass();
            } else {
                name = "";
            }
        } catch (Exception unused) {
        }
        name.getClass();
        u4Var.b.put("ThreadGroup", name);
        u4Var.b.put("ThreadPriority", Integer.valueOf(thread.getPriority()));
        String strName = thread.getState().name();
        strName.getClass();
        u4Var.b.put("ThreadState", strName);
        o6 o6Var = o6.FATAL;
        o6Var.getClass();
        u4Var.d = o6Var;
        if (th != null) {
            u4Var.f = th;
        }
        u4Var.a();
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.a;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
