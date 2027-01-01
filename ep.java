package defpackage;

import android.content.Context;
import android.os.ProfilingManager;
import android.os.ProfilingResult;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.function.Consumer;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ep {
    public final Context a;
    public final aa4 b;
    public final Executor c;
    public final h98 d;
    public final ProfilingManager e;
    public boolean f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2707h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dp f2708i;

    /* JADX WARN: Type inference failed for: r1v7, types: [dp] */
    public ep(Context context, g98 g98Var, aa4 aa4Var, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, h98 h98Var) {
        context.getClass();
        scheduledThreadPoolExecutor.getClass();
        this.a = context;
        this.b = aa4Var;
        this.c = scheduledThreadPoolExecutor;
        this.d = h98Var;
        this.e = (ProfilingManager) context.getSystemService(ProfilingManager.class);
        this.f2707h = Class.forName("android.os.ProfilingTrigger").getField("TRIGGER_TYPE_ANR").getInt(null);
        this.f2708i = new Consumer() { // from class: dp
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Object objH;
                ProfilingResult profilingResult = (ProfilingResult) obj;
                ep epVar = this.a;
                if (((Boolean) epVar.d.invoke()).booleanValue()) {
                    try {
                        px8 px8Var = Result.Companion;
                        profilingResult.getClass();
                        epVar.b(profilingResult);
                        objH = Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        objH = y02.h(th);
                    }
                    Result.m809exceptionOrNullimpl(objH);
                }
            }
        };
    }

    public final void a() {
        ProfilingManager profilingManager = this.e;
        if (profilingManager == null) {
            return;
        }
        if (this.g) {
            try {
                px8 px8Var = Result.Companion;
                Result.m806constructorimpl(mk.d().getMethod("removeProfilingTriggersByType", int[].class).invoke(profilingManager, new int[]{this.f2707h}));
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
        }
        if (this.f) {
            try {
                px8 px8Var3 = Result.Companion;
                profilingManager.unregisterForAllProfilingResults(this.f2708i);
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th2) {
                px8 px8Var4 = Result.Companion;
                js1.u(th2);
            }
        }
        this.f = false;
        this.g = false;
    }

    public final void b(ProfilingResult profilingResult) throws IllegalAccessException, InvocationTargetException {
        File canonicalFile;
        Object objInvoke = cp.f().getMethod("getTriggerType", null).invoke(profilingResult, null);
        Integer num = objInvoke instanceof Integer ? (Integer) objInvoke : null;
        if (num == null || num.intValue() != this.f2707h) {
            return;
        }
        if (profilingResult.getErrorCode() != 0) {
            profilingResult.getErrorCode();
            profilingResult.getErrorMessage();
            return;
        }
        String resultFilePath = profilingResult.getResultFilePath();
        if (resultFilePath == null || (canonicalFile = new File(resultFilePath).getCanonicalFile()) == null) {
            return;
        }
        if (Intrinsics.b(canonicalFile.getParentFile(), new File(this.a.getFilesDir(), "profiling").getCanonicalFile()) && canonicalFile.isFile() && canonicalFile.length() > 0) {
            ((oq) ((in1) this.b.b).d).invoke(canonicalFile);
        }
    }

    public final void c() {
        ProfilingManager profilingManager = this.e;
        if (profilingManager == null) {
            j2b.h("ProfilingManager unavailable");
            return;
        }
        profilingManager.registerForAllProfilingResults(this.c, this.f2708i);
        this.f = true;
        Class<?> cls = Class.forName("android.os.ProfilingTrigger$Builder");
        Class cls2 = Integer.TYPE;
        if (cls2 == null) {
            zg0.p("Required value was null.");
            return;
        }
        Object objNewInstance = cls.getConstructor(cls2).newInstance(Integer.valueOf(this.f2707h));
        cls.getMethod("setRateLimitingPeriodHours", cls2).invoke(objNewInstance, 1);
        mk.d().getMethod("addProfilingTriggers", List.class).invoke(profilingManager, a.b(cls.getMethod("build", null).invoke(objNewInstance, null)));
        this.g = true;
    }
}
