package com.aliyun.common.crash;

import android.os.Process;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class a implements Thread.UncaughtExceptionHandler {
    private Stack<Thread.UncaughtExceptionHandler> a = new Stack<>();
    private volatile int b = -1;
    private volatile int c = -1;
    private AtomicLong d = new AtomicLong(0);

    public void a() {
        if (this.d.get() > 0) {
            return;
        }
        this.b = 1;
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler == this) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(this);
        this.a.push(defaultUncaughtExceptionHandler);
    }

    public void b() {
        this.b = 0;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandlerPop;
        long id = thread.getId();
        if (this.d.compareAndSet(0L, id)) {
            this.c = this.b;
        } else if (this.d.get() != id) {
            return;
        }
        if (this.c > 0 || (this.c == 0 && this.a.size() <= 1)) {
            try {
                AlivcJavaCrash.nativeOnCrashCallback(Process.myPid(), thread.getId(), thread.getName(), a(th));
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            this.c = -1;
        }
        if (this.a.isEmpty() || (uncaughtExceptionHandlerPop = this.a.pop()) == null) {
            Process.killProcess(Process.myPid());
        } else {
            uncaughtExceptionHandlerPop.uncaughtException(thread, th);
        }
    }

    private String a(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        do {
            th.printStackTrace(printWriter);
            th = th.getCause();
        } while (th != null);
        printWriter.close();
        return stringWriter.toString();
    }
}
