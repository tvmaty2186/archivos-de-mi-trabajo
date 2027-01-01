package defpackage;

import android.app.ActivityManager;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.SystemClock;
import com.newleaf.app.android.victor.VictorApplication;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class yg6 implements ComponentCallbacks2, AutoCloseable {
    public final VictorApplication a;
    public final ScheduledExecutorService b;
    public final Function1 c;
    public ScheduledFuture d;
    public volatile boolean e;
    public boolean f;
    public volatile boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile xg6 f4629h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f4630i;

    public yg6(VictorApplication victorApplication, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        c35 c35Var = new c35(17);
        scheduledThreadPoolExecutor.getClass();
        this.a = victorApplication;
        this.b = scheduledThreadPoolExecutor;
        this.c = c35Var;
        this.f4630i = new CopyOnWriteArrayList();
    }

    public final void a(Integer num) {
        String str;
        if (this.e) {
            if (this.g || num != null) {
                try {
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    ((ActivityManager) this.a.getSystemService(ActivityManager.class)).getMemoryInfo(memoryInfo);
                    Runtime runtime = Runtime.getRuntime();
                    long jFreeMemory = runtime.totalMemory() - runtime.freeMemory();
                    long j = memoryInfo.availMem;
                    long j2 = memoryInfo.totalMem;
                    boolean z = memoryInfo.lowMemory;
                    long jMaxMemory = runtime.maxMemory();
                    if (num != null && num.intValue() == 80) {
                        str = "terminal";
                    } else if (jMaxMemory <= 0 || jFreeMemory / jMaxMemory < 0.95d) {
                        double d = j2 > 0 ? j / j2 : 1.0d;
                        if (z || d < 0.05d || (num != null && num.intValue() == 15)) {
                            str = "critical";
                        } else if (d < 0.1d || (num != null && num.intValue() == 10)) {
                            str = "urgent";
                        } else {
                            str = (d < 0.25d || (num != null && num.intValue() == 5)) ? "warn" : "normal";
                        }
                    } else {
                        str = "terminal";
                    }
                    xg6 xg6Var = new xg6(str, memoryInfo.availMem, memoryInfo.totalMem, memoryInfo.lowMemory, jFreeMemory, runtime.maxMemory(), SystemClock.elapsedRealtime(), "android_system_memory_and_java_heap", memoryInfo.threshold, this.a.getResources().getConfiguration().orientation);
                    this.f4629h = xg6Var;
                    try {
                        px8 px8Var = Result.Companion;
                        this.c.invoke(xg6Var);
                        Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th));
                    }
                    for (Function1 function1 : this.f4630i) {
                        try {
                            px8 px8Var3 = Result.Companion;
                            function1.invoke(xg6Var);
                            Result.m806constructorimpl(Unit.a);
                        } catch (Throwable th2) {
                            px8 px8Var4 = Result.Companion;
                            Result.m806constructorimpl(new Result.Failure(th2));
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            this.f = true;
            ScheduledFuture scheduledFuture = this.d;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            this.d = null;
            if (this.e) {
                this.e = false;
                this.a.unregisterComponentCallbacks(this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void d() {
        ScheduledFuture scheduledFuture = this.d;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.d = null;
        if (this.e && this.g && !this.f) {
            this.d = this.b.scheduleWithFixedDelay(new lw3(this, 25), 0L, 30L, TimeUnit.SECONDS);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        xg6 xg6Var = this.f4629h;
        if (xg6Var != null) {
            xg6 xg6Var2 = new xg6(xg6Var.a, xg6Var.b, xg6Var.c, xg6Var.d, xg6Var.e, xg6Var.f, xg6Var.g, xg6Var.f4565h, xg6Var.f4566i, configuration.orientation);
            this.f4629h = xg6Var2;
            for (Function1 function1 : this.f4630i) {
                try {
                    px8 px8Var = Result.Companion;
                    function1.invoke(xg6Var2);
                    Result.m806constructorimpl(Unit.a);
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    js1.u(th);
                }
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        onTrimMemory(15);
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
        if (this.e) {
            try {
                px8 px8Var = Result.Companion;
                this.b.execute(new s20(this, i2, 14));
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
        }
    }
}
