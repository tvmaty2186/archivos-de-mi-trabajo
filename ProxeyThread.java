package com.newleaf.app.android.victor.hook.thread;

import androidx.annotation.Keep;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.db2;
import defpackage.gi5;
import defpackage.qn8;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0017\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\nB\u001b\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\rB#\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\u000eB\u001b\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\u000fB-\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0002\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0003R$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0018\u0010$\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/newleaf/app/android/victor/hook/thread/ProxeyThread;", "Ljava/lang/Thread;", "<init>", "()V", "Ljava/lang/Runnable;", "runnable", "(Ljava/lang/Runnable;)V", "", "name", "(Ljava/lang/Runnable;Ljava/lang/String;)V", "(Ljava/lang/String;)V", "Ljava/lang/ThreadGroup;", "threadGroup", "(Ljava/lang/ThreadGroup;Ljava/lang/Runnable;)V", "(Ljava/lang/ThreadGroup;Ljava/lang/Runnable;Ljava/lang/String;)V", "(Ljava/lang/ThreadGroup;Ljava/lang/String;)V", "", "stackSize", "(Ljava/lang/ThreadGroup;Ljava/lang/Runnable;Ljava/lang/String;J)V", "", "interrupt", "", "isInterrupted", "()Z", "start", "Lqn8;", "proxy", "Lqn8;", "getProxy", "()Lqn8;", "setProxy", "(Lqn8;)V", "THREAD_POOL_WORK", "Ljava/lang/String;", "getTHREAD_POOL_WORK", "()Ljava/lang/String;", "target", "Ljava/lang/Runnable;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ProxeyThread extends Thread {

    @NotNull
    private final String THREAD_POOL_WORK;

    @Nullable
    private qn8 proxy;

    @Nullable
    private Runnable target;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProxeyThread(@NotNull Runnable runnable, @NotNull String str) {
        super(null, runnable, "Thread-ProxyThread-" + str, 0L);
        runnable.getClass();
        str.getClass();
        this.THREAD_POOL_WORK = "ThreadPoolExecutor$Worker";
    }

    @Nullable
    public final qn8 getProxy() {
        return this.proxy;
    }

    @NotNull
    public final String getTHREAD_POOL_WORK() {
        return this.THREAD_POOL_WORK;
    }

    @Override // java.lang.Thread
    public void interrupt() {
        qn8 qn8Var = this.proxy;
        if (qn8Var != null) {
            qn8Var.interrupt();
        } else {
            super.interrupt();
        }
    }

    @Override // java.lang.Thread
    public boolean isInterrupted() {
        qn8 qn8Var = this.proxy;
        return qn8Var != null ? qn8Var.isInterrupted() : super.isInterrupted();
    }

    public final void setProxy(@Nullable qn8 qn8Var) {
        this.proxy = qn8Var;
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        try {
            try {
                Runnable runnable = this.target;
                if (runnable != null && !StringsKt.M(runnable.getClass().getName(), this.THREAD_POOL_WORK, false)) {
                    if (this.proxy == null) {
                        this.proxy = new qn8(this);
                    }
                    qn8 qn8Var = this.proxy;
                    if (qn8Var != null) {
                        qn8Var.start();
                    }
                    return;
                }
                super.start();
            } catch (OutOfMemoryError unused) {
                db2.b.execute(new gi5(this, 18));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProxeyThread(@NotNull Runnable runnable) {
        super(null, runnable, "Thread-ProxyThread", 0L);
        runnable.getClass();
        this.THREAD_POOL_WORK = "ThreadPoolExecutor$Worker";
    }

    public ProxeyThread() {
        super(null, null, "Thread-ProxyThread", 0L);
        this.THREAD_POOL_WORK = "ThreadPoolExecutor$Worker";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProxeyThread(@NotNull String str) {
        super(null, null, "Thread-ProxyThread-" + str, 0L);
        str.getClass();
        this.THREAD_POOL_WORK = "ThreadPoolExecutor$Worker";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProxeyThread(@Nullable ThreadGroup threadGroup, @NotNull Runnable runnable) {
        super(threadGroup, runnable, "Thread-ProxyThread", 0L);
        runnable.getClass();
        this.THREAD_POOL_WORK = "ThreadPoolExecutor$Worker";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProxeyThread(@Nullable ThreadGroup threadGroup, @NotNull Runnable runnable, @NotNull String str) {
        super(threadGroup, runnable, "Thread-ProxyThread-" + str, 0L);
        runnable.getClass();
        str.getClass();
        this.THREAD_POOL_WORK = "ThreadPoolExecutor$Worker";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProxeyThread(@Nullable ThreadGroup threadGroup, @NotNull String str) {
        super(threadGroup, null, "Thread-ProxyThread-" + str, 0L);
        str.getClass();
        this.THREAD_POOL_WORK = "ThreadPoolExecutor$Worker";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProxeyThread(@Nullable ThreadGroup threadGroup, @Nullable Runnable runnable, @NotNull String str, long j) {
        super(threadGroup, runnable, str, j);
        str.getClass();
        this.THREAD_POOL_WORK = "ThreadPoolExecutor$Worker";
        this.target = runnable;
    }
}
