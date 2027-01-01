package com.crazymaple.apm.crash.internal.engine;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import defpackage.ap;
import defpackage.bp;
import defpackage.cb;
import defpackage.ez9;
import defpackage.ib;
import defpackage.js1;
import defpackage.ki1;
import defpackage.oya;
import defpackage.pt1;
import defpackage.px8;
import defpackage.vo;
import defpackage.wo;
import defpackage.xo;
import defpackage.y02;
import defpackage.yo;
import defpackage.zo;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\n\b\u0000\u0018\u0000 ]2\u00020\u0001:\u0003H-^B\u0095\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u001a\u0010\r\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b0\n\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\n\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\n\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b0\u0006\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\n\u0012\u0018\b\u0002\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u0006\u0012 \b\u0002\u0010\u001d\u001a\u001a\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a\u0012\u0004\u0012\u00020\u001c0\u0018\u0012\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00100\n\u0012\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u001a\b\u0002\u0010!\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b0\u0018¢\u0006\u0004\b\"\u0010#J\u0018\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u0010H\u0082 ¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u000eH\u0082 ¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u000eH\u0082 ¢\u0006\u0004\b)\u0010(J\u0010\u0010*\u001a\u00020\bH\u0082 ¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010+J\u0011\u0010.\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b.\u0010/J!\u00102\u001a\u00020\b2\u0006\u00100\u001a\u00020-2\b\b\u0002\u00101\u001a\u00020\u0010H\u0002¢\u0006\u0004\b2\u00103J\u0019\u00105\u001a\u0004\u0018\u00010\u00102\u0006\u00104\u001a\u00020\u0010H\u0002¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u0010¢\u0006\u0004\b7\u0010&J\r\u00108\u001a\u00020\b¢\u0006\u0004\b8\u0010+J\u001b\u0010<\u001a\u00020\b2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020:09¢\u0006\u0004\b<\u0010=J\u0015\u0010?\u001a\u00020\b2\u0006\u0010>\u001a\u00020\u000e¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010AR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010BR \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010CR(\u0010\r\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010DR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010DR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010DR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010CR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010ER\u001c\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010DR$\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010CR,\u0010\u001d\u001a\u001a\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a\u0012\u0004\u0012\u00020\u001c0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010FR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00100\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010DR \u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010CR&\u0010!\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010FR\u001c\u0010I\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010MR\u0018\u0010O\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010Q\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR(\u0010W\u001a\u0004\u0018\u00010U2\b\u0010V\u001a\u0004\u0018\u00010U8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR$\u0010[\u001a\u00020\u000e2\u0006\u0010V\u001a\u00020\u000e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b[\u0010T\u001a\u0004\b\\\u0010(¨\u0006_"}, d2 = {"Lcom/crazymaple/apm/crash/internal/engine/AnrPlugin;", "", "Landroid/content/Context;", "context", "Lpt1;", "builder", "Lkotlin/Function1;", "Lorg/json/JSONObject;", "", "save", "Lkotlin/Function0;", "", "", "history", "", "foreground", "", "clock", "sleep", "Ljava/util/concurrent/Executor;", "executor", "Landroid/app/ActivityManager$ProcessErrorStateInfo;", "errorState", "queueAgeReader", "Lkotlin/Function2;", "Ljava/lang/Thread;", "", "Ljava/lang/StackTraceElement;", "Lorg/json/JSONArray;", "threadSnapshot", "wallClock", "persistCandidate", "Ljava/lang/Runnable;", "afterMainRecovery", "<init>", "(Landroid/content/Context;Lpt1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "unwindFunction", "setUnwindFunction", "(J)V", "prepareAnrReporting", "()Z", "enableAnrReporting", "disableAnrReporting", "()V", "scheduleConfirmation", "Lbp;", "activeEpisode", "()Lbp;", "episode", "delayMs", "awaitErrorStateClear", "(Lbp;J)V", "now", "mainQueueAge", "(J)Ljava/lang/Long;", "start", "stop", "", "Lcom/crazymaple/apm/crash/internal/engine/NativeStackframe;", "nativeTrace", "notifyAnrDetected", "(Ljava/util/List;)V", "inForeground", "onForegroundChanged", "(Z)V", "Landroid/content/Context;", "Lpt1;", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function0;", "Ljava/util/concurrent/Executor;", "Lkotlin/jvm/functions/Function2;", "Ljava/util/concurrent/atomic/AtomicReference;", "Lyo;", "pending", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "draining", "Ljava/util/concurrent/atomic/AtomicBoolean;", "installed", "confirmedEpisode", "Lbp;", "candidateLock", "Ljava/lang/Object;", "stopped", "Z", "", "value", "failure", "Ljava/lang/Throwable;", "getFailure", "()Ljava/lang/Throwable;", "ready", "getReady", "Companion", "ap", "observability-crash"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AnrPlugin {

    @NotNull
    public static final ap Companion = new ap();

    @NotNull
    private final Function2<Runnable, Long, Unit> afterMainRecovery;

    @NotNull
    private final pt1 builder;

    @NotNull
    private final Object candidateLock;

    @NotNull
    private final Function0<Long> clock;

    @Nullable
    private bp confirmedEpisode;

    @NotNull
    private final Context context;

    @NotNull
    private final AtomicBoolean draining;

    @NotNull
    private final Function0<ActivityManager.ProcessErrorStateInfo> errorState;

    @NotNull
    private final Executor executor;

    @Nullable
    private volatile Throwable failure;

    @NotNull
    private final Function0<Boolean> foreground;

    @NotNull
    private final Function0<Map<String, Object>> history;

    @NotNull
    private final AtomicBoolean installed;

    @NotNull
    private final AtomicReference<yo> pending;

    @NotNull
    private final Function1<JSONObject, Unit> persistCandidate;

    @Nullable
    private final Function1<Long, Long> queueAgeReader;
    private volatile boolean ready;

    @NotNull
    private final Function1<JSONObject, Unit> save;

    @NotNull
    private final Function1<Long, Unit> sleep;
    private volatile boolean stopped;

    @NotNull
    private final Function2<Thread, StackTraceElement[], JSONArray> threadSnapshot;

    @NotNull
    private final Function0<Long> wallClock;

    /* JADX INFO: renamed from: com.crazymaple.apm.crash.internal.engine.AnrPlugin$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0, SystemClock.class, "uptimeMillis", "uptimeMillis()J", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(SystemClock.uptimeMillis());
        }
    }

    /* JADX INFO: renamed from: com.crazymaple.apm.crash.internal.engine.AnrPlugin$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass5 INSTANCE = new AnonymousClass5();

        public AnonymousClass5() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public AnrPlugin(Context context, pt1 pt1Var, Function1 function1, Function0 function0, Function0 function2, Function0 function3, Function1 function4, Executor executor, Function0 function5, Function1 function6, Function2 function7, Function0 function8, Function1 function9, Function2 function10, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        Executor threadPoolExecutor;
        Context context2;
        Function0 ibVar;
        Function0 function11 = (i2 & 32) != 0 ? AnonymousClass1.INSTANCE : function3;
        Function1 function12 = (i2 & 64) != 0 ? AnonymousClass2.INSTANCE : function4;
        if ((i2 & 128) != 0) {
            Companion.getClass();
            threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zo(0));
        } else {
            threadPoolExecutor = executor;
        }
        if ((i2 & 256) != 0) {
            context2 = context;
            ibVar = new ib(context2, 1);
        } else {
            context2 = context;
            ibVar = function5;
        }
        this(context2, pt1Var, function1, function0, function2, function11, function12, threadPoolExecutor, ibVar, (i2 & 512) != 0 ? null : function6, (i2 & 1024) != 0 ? new xo(0) : function7, (i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? AnonymousClass5.INSTANCE : function8, (i2 & 4096) != 0 ? new cb(11) : function9, (i2 & 8192) != 0 ? new xo(1) : function10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActivityManager.ProcessErrorStateInfo _init_$lambda$1(Context context) {
        List<ActivityManager.ProcessErrorStateInfo> processesInErrorState;
        Object systemService = context.getSystemService("activity");
        Object obj = null;
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (processesInErrorState = activityManager.getProcessesInErrorState()) == null) {
            return null;
        }
        for (Object obj2 : processesInErrorState) {
            ActivityManager.ProcessErrorStateInfo processErrorStateInfo = (ActivityManager.ProcessErrorStateInfo) obj2;
            if (processErrorStateInfo.pid == Process.myPid() && processErrorStateInfo.condition == 2) {
                obj = obj2;
                break;
            }
        }
        return (ActivityManager.ProcessErrorStateInfo) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JSONArray _init_$lambda$2(Thread thread, StackTraceElement[] stackTraceElementArr) {
        thread.getClass();
        stackTraceElementArr.getClass();
        return oya.f(thread, stackTraceElementArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3(JSONObject jSONObject) {
        jSONObject.getClass();
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$4(Runnable runnable, long j) {
        runnable.getClass();
        new Handler(Looper.getMainLooper()).postDelayed(runnable, j);
        return Unit.a;
    }

    private final bp activeEpisode() {
        bp bpVar = this.confirmedEpisode;
        if (bpVar != null && ((Number) this.clock.invoke()).longValue() >= bpVar.b()) {
            this.confirmedEpisode = null;
        }
        return this.confirmedEpisode;
    }

    private final void awaitErrorStateClear(bp episode, long delayMs) {
        synchronized (this.candidateLock) {
            if (!this.stopped && activeEpisode() == episode && !episode.a() && ((Boolean) this.foreground.invoke()).booleanValue()) {
                episode.c(true);
                Unit unit = Unit.a;
                this.afterMainRecovery.invoke(new wo(this, episode, 0), Long.valueOf(delayMs));
            }
        }
    }

    public static /* synthetic */ void awaitErrorStateClear$default(AnrPlugin anrPlugin, bp bpVar, long j, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j = 0;
        }
        anrPlugin.awaitErrorStateClear(bpVar, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void awaitErrorStateClear$lambda$34(AnrPlugin anrPlugin, bp bpVar) {
        int i2;
        boolean z;
        Object objH;
        synchronized (anrPlugin.candidateLock) {
            try {
                i2 = 1;
                if (!anrPlugin.stopped && anrPlugin.activeEpisode() == bpVar && ((Boolean) anrPlugin.foreground.invoke()).booleanValue()) {
                    z = false;
                } else {
                    bpVar.c(false);
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            return;
        }
        try {
            px8 px8Var = Result.Companion;
            anrPlugin.executor.execute(new wo(anrPlugin, bpVar, i2));
            objH = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th2) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th2);
        }
        if (Result.m809exceptionOrNullimpl(objH) != null) {
            synchronized (anrPlugin.candidateLock) {
                bpVar.c(false);
                Unit unit = Unit.a;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void awaitErrorStateClear$lambda$34$lambda$31$lambda$30(AnrPlugin anrPlugin, bp bpVar) {
        boolean z;
        boolean z2;
        Object objH;
        synchronized (anrPlugin.candidateLock) {
            try {
                z = true;
                if (!anrPlugin.stopped && anrPlugin.activeEpisode() == bpVar && ((Boolean) anrPlugin.foreground.invoke()).booleanValue()) {
                    z2 = false;
                } else {
                    bpVar.c(false);
                    z2 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            return;
        }
        try {
            px8 px8Var = Result.Companion;
            ActivityManager.ProcessErrorStateInfo processErrorStateInfo = (ActivityManager.ProcessErrorStateInfo) anrPlugin.errorState.invoke();
            if (processErrorStateInfo != null && processErrorStateInfo.pid == Process.myPid() && processErrorStateInfo.condition == 2) {
                z = false;
            }
            objH = Result.m806constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th2) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th2);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m812isFailureimpl(objH)) {
            objH = bool;
        }
        boolean zBooleanValue = ((Boolean) objH).booleanValue();
        synchronized (anrPlugin.candidateLock) {
            try {
                bpVar.c(false);
                if (zBooleanValue && anrPlugin.confirmedEpisode == bpVar) {
                    anrPlugin.confirmedEpisode = null;
                }
                Unit unit = Unit.a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        long jB = bpVar.b() - ((Number) anrPlugin.clock.invoke()).longValue();
        if (jB < 0) {
            jB = 0;
        }
        anrPlugin.awaitErrorStateClear(bpVar, Math.min(1000L, jB));
    }

    private final native void disableAnrReporting();

    private final native boolean enableAnrReporting();

    /* JADX WARN: Code duplicated, block: B:5:0x002a  */
    private final Long mainQueueAge(long now) {
        Object objH;
        Long lValueOf;
        try {
            px8 px8Var = Result.Companion;
            Field declaredField = Looper.class.getDeclaredField("mQueue");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(Looper.getMainLooper());
            Field declaredField2 = obj.getClass().getDeclaredField("mMessages");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            if (obj2 == null) {
                lValueOf = null;
            } else {
                Field declaredField3 = obj2.getClass().getDeclaredField("when");
                declaredField3.setAccessible(true);
                long j = declaredField3.getLong(obj2);
                long j2 = 0;
                if (j > 0) {
                    long j3 = now - j;
                    if (j3 >= 0) {
                        j2 = j3;
                    }
                    lValueOf = Long.valueOf(j2);
                } else {
                    lValueOf = null;
                }
            }
            objH = Result.m806constructorimpl(lValueOf);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        return (Long) (Result.m812isFailureimpl(objH) ? null : objH);
    }

    private final native boolean prepareAnrReporting();

    private final void scheduleConfirmation() {
        if (this.stopped || !this.draining.compareAndSet(false, true)) {
            return;
        }
        try {
            this.executor.execute(new vo(this, 1));
        } catch (Throwable th) {
            this.draining.set(false);
            this.failure = th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleConfirmation$lambda$21(AnrPlugin anrPlugin) {
        boolean z;
        yo yoVar;
        yo yoVar2;
        bp bpVar;
        yo yoVar3 = null;
        while (true) {
            try {
                if (anrPlugin.stopped || (yoVar2 = anrPlugin.pending.get()) == null) {
                    break;
                }
                try {
                    long jLongValue = ((Number) anrPlugin.clock.invoke()).longValue() - yoVar2.b();
                    if (jLongValue >= 30000) {
                        js1.v(anrPlugin.pending, yoVar2);
                    } else {
                        ActivityManager.ProcessErrorStateInfo processErrorStateInfo = (ActivityManager.ProcessErrorStateInfo) anrPlugin.errorState.invoke();
                        if (processErrorStateInfo != null && processErrorStateInfo.condition == 2 && processErrorStateInfo.pid == Process.myPid()) {
                            synchronized (anrPlugin.candidateLock) {
                                try {
                                    if (!anrPlugin.stopped && anrPlugin.activeEpisode() == null && js1.x(anrPlugin.pending, yoVar2)) {
                                        JSONObject jSONObjectPut = yoVar2.a().getJSONObject("metaData").getJSONObject("anr").put("confirmed_uptime_ms", ((Number) anrPlugin.clock.invoke()).longValue()).put("error_state_at_ms", ((Number) anrPlugin.wallClock.invoke()).longValue()).put("confirmation", "process_error_state");
                                        String str = processErrorStateInfo.longMsg;
                                        JSONObject jSONObjectPut2 = jSONObjectPut.put("process_error", str != null ? ez9.K(16384, str) : null);
                                        String str2 = processErrorStateInfo.shortMsg;
                                        jSONObjectPut2.put("process_error_short", str2 != null ? ez9.K(VttCssStyle.STYLE_HAS_SHADOW_WIDTH, str2) : null);
                                        bp bpVar2 = new bp(((Number) anrPlugin.clock.invoke()).longValue() + ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
                                        anrPlugin.confirmedEpisode = bpVar2;
                                        try {
                                            anrPlugin.save.invoke(yoVar2.a());
                                            bpVar = bpVar2;
                                        } catch (Throwable th) {
                                            anrPlugin.confirmedEpisode = null;
                                            throw th;
                                        }
                                    } else {
                                        bpVar = null;
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            if (bpVar != null) {
                                try {
                                    awaitErrorStateClear$default(anrPlugin, bpVar, 0L, 2, null);
                                } catch (Throwable th3) {
                                    th = th3;
                                    anrPlugin = anrPlugin;
                                    yoVar3 = yoVar2;
                                    try {
                                        if (!anrPlugin.stopped || !(th instanceof InterruptedException)) {
                                            anrPlugin.failure = th;
                                        }
                                        js1.B(anrPlugin.pending, yoVar3);
                                        if (z) {
                                            return;
                                        }
                                        if (yoVar != null) {
                                            return;
                                        } else {
                                            return;
                                        }
                                    } finally {
                                        anrPlugin.draining.set(false);
                                        if (!anrPlugin.stopped && anrPlugin.pending.get() != null) {
                                            anrPlugin.scheduleConfirmation();
                                        }
                                    }
                                }
                            } else {
                                continue;
                            }
                        } else {
                            long jLongValue2 = 30000 - (((Number) anrPlugin.clock.invoke()).longValue() - yoVar2.b());
                            if (jLongValue2 > 0) {
                                anrPlugin.sleep.invoke(Long.valueOf(Math.min(jLongValue < 1000 ? 100L : 1000L, jLongValue2)));
                            }
                        }
                    }
                    yoVar3 = yoVar2;
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
        anrPlugin.draining.set(false);
        if (anrPlugin.stopped || anrPlugin.pending.get() == null) {
            return;
        }
        anrPlugin.scheduleConfirmation();
    }

    private final native void setUnwindFunction(long unwindFunction);

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$7(AnrPlugin anrPlugin) {
        if (!anrPlugin.stopped && anrPlugin.installed.compareAndSet(false, true)) {
            try {
                if (!anrPlugin.enableAnrReporting()) {
                    throw new IllegalStateException("ANR signal installation failed");
                }
                anrPlugin.ready = !anrPlugin.stopped;
            } catch (Throwable th) {
                anrPlugin.installed.set(false);
                anrPlugin.failure = th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stop$lambda$11(AnrPlugin anrPlugin) {
        Object objH;
        if (anrPlugin.installed.compareAndSet(true, false)) {
            try {
                px8 px8Var = Result.Companion;
                anrPlugin.disableAnrReporting();
                objH = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
            if (thM809exceptionOrNullimpl != null) {
                anrPlugin.failure = thM809exceptionOrNullimpl;
            }
        }
        anrPlugin.ready = false;
    }

    @Nullable
    public final Throwable getFailure() {
        return this.failure;
    }

    public final boolean getReady() {
        return this.ready;
    }

    public final void notifyAnrDetected(@NotNull List<NativeStackframe> nativeTrace) {
        Object objM806constructorimpl;
        Object objM806constructorimpl2;
        Object objM806constructorimpl3;
        Object objM806constructorimpl4;
        nativeTrace.getClass();
        synchronized (this.candidateLock) {
            if (!this.stopped && activeEpisode() == null) {
                StackTraceElement stackTraceElement = null;
                this.pending.set(null);
                Unit unit = Unit.a;
                long jLongValue = ((Number) this.wallClock.invoke()).longValue();
                long jLongValue2 = ((Number) this.clock.invoke()).longValue();
                try {
                    JSONObject jSONObjectA = this.builder.a(jLongValue, NativeInterface.INSTANCE.currentScreen());
                    Thread thread = Looper.getMainLooper().getThread();
                    thread.getClass();
                    StackTraceElement[] stackTrace = thread.getStackTrace();
                    try {
                        px8 px8Var = Result.Companion;
                        objM806constructorimpl = Result.m806constructorimpl((Map) this.history.invoke());
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
                    }
                    Map mapD = b.d();
                    if (Result.m812isFailureimpl(objM806constructorimpl)) {
                        objM806constructorimpl = mapD;
                    }
                    Map map = (Map) objM806constructorimpl;
                    try {
                        Boolean bool = (Boolean) this.foreground.invoke();
                        bool.getClass();
                        objM806constructorimpl2 = Result.m806constructorimpl(bool);
                    } catch (Throwable th2) {
                        px8 px8Var3 = Result.Companion;
                        objM806constructorimpl2 = Result.m806constructorimpl(new Result.Failure(th2));
                    }
                    Boolean bool2 = Boolean.FALSE;
                    if (Result.m812isFailureimpl(objM806constructorimpl2)) {
                        objM806constructorimpl2 = bool2;
                    }
                    boolean zBooleanValue = ((Boolean) objM806constructorimpl2).booleanValue();
                    Function1<Long, Long> function1 = this.queueAgeReader;
                    try {
                        objM806constructorimpl3 = Result.m806constructorimpl(function1 != null ? (Long) function1.invoke(Long.valueOf(jLongValue2)) : mainQueueAge(jLongValue2));
                    } catch (Throwable th3) {
                        px8 px8Var4 = Result.Companion;
                        objM806constructorimpl3 = Result.m806constructorimpl(new Result.Failure(th3));
                    }
                    if (Result.m812isFailureimpl(objM806constructorimpl3)) {
                        objM806constructorimpl3 = null;
                    }
                    jSONObjectA.getJSONObject(MBridgeConstans.DYNAMIC_VIEW_WX_APP).put("inForeground", zBooleanValue);
                    jSONObjectA.getJSONObject("metaData").put("anr", new JSONObject().put("signal_callback_uptime_ms", jLongValue2).put("main_looper", new JSONObject(map)).put("queue_age_ms", (Long) objM806constructorimpl3));
                    Function2<Thread, StackTraceElement[], JSONArray> function2 = this.threadSnapshot;
                    stackTrace.getClass();
                    JSONArray jSONArray = (JSONArray) function2.invoke(thread, stackTrace);
                    JSONArray jSONArray2 = new JSONArray();
                    if (stackTrace.length != 0) {
                        stackTraceElement = stackTrace[0];
                    }
                    if (stackTraceElement != null && stackTraceElement.isNativeMethod()) {
                        Iterator it = CollectionsKt.l0(nativeTrace, 128).iterator();
                        while (it.hasNext()) {
                            jSONArray2.put(((NativeStackframe) it.next()).toJson$observability_crash());
                        }
                    }
                    JSONArray jSONArrayN = ki1.N(stackTrace);
                    int length = jSONArrayN.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        jSONArray2.put(jSONArrayN.get(i2));
                    }
                    int length2 = jSONArray.length();
                    for (int i3 = 0; i3 < length2; i3++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i3);
                        if (jSONObject.optBoolean("errorReportingThread")) {
                            jSONObject.put("stacktrace", jSONArray2);
                        }
                    }
                    jSONObjectA.put("severityReason", new JSONObject().put("type", "anrError")).put("exceptions", new JSONArray().put(new JSONObject().put("errorClass", "ANR").put("type", "android").put("message", "Application did not respond").put("stacktrace", jSONArray2))).put("threads", jSONArray);
                    synchronized (this.candidateLock) {
                        try {
                            if (this.stopped || activeEpisode() != null) {
                                return;
                            }
                            try {
                                px8 px8Var5 = Result.Companion;
                                this.persistCandidate.invoke(jSONObjectA);
                                objM806constructorimpl4 = Result.m806constructorimpl(Unit.a);
                            } catch (Throwable th4) {
                                px8 px8Var6 = Result.Companion;
                                objM806constructorimpl4 = Result.m806constructorimpl(new Result.Failure(th4));
                            }
                            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objM806constructorimpl4);
                            if (thM809exceptionOrNullimpl != null) {
                                this.failure = thM809exceptionOrNullimpl;
                            }
                            this.pending.set(new yo(jSONObjectA, jLongValue2));
                            Unit unit2 = Unit.a;
                            scheduleConfirmation();
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                } catch (Throwable th6) {
                    this.failure = th6;
                }
            }
        }
    }

    public final void onForegroundChanged(boolean inForeground) {
        bp bpVarActiveEpisode;
        if (inForeground) {
            synchronized (this.candidateLock) {
                bpVarActiveEpisode = activeEpisode();
            }
            if (bpVarActiveEpisode == null) {
                return;
            }
            awaitErrorStateClear$default(this, bpVarActiveEpisode, 0L, 2, null);
        }
    }

    public final void start(long unwindFunction) {
        if (this.stopped) {
            return;
        }
        try {
            System.loadLibrary("apm-anr");
            setUnwindFunction(unwindFunction);
            if (this.stopped) {
                return;
            }
            if (!prepareAnrReporting()) {
                throw new IllegalStateException("ANR native preparation failed");
            }
            vo voVar = new vo(this, 0);
            if (Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
                voVar.run();
            } else if (!new Handler(Looper.getMainLooper()).post(voVar)) {
                throw new IllegalStateException("Main looper unavailable");
            }
        } catch (Throwable th) {
            this.failure = th;
        }
    }

    public final void stop() {
        this.stopped = true;
        this.ready = false;
        vo voVar = new vo(this, 2);
        if (Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
            voVar.run();
        } else {
            new Handler(Looper.getMainLooper()).post(voVar);
        }
        Executor executor = this.executor;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdownNow();
        }
    }

    /* JADX INFO: renamed from: com.crazymaple.apm.crash.internal.engine.AnrPlugin$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Long, Unit> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1, Thread.class, "sleep", "sleep(J)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws InterruptedException {
            invoke(((Number) obj).longValue());
            return Unit.a;
        }

        public final void invoke(long j) throws InterruptedException {
            Thread.sleep(j);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnrPlugin(@NotNull Context context, @NotNull pt1 pt1Var, @NotNull Function1<? super JSONObject, Unit> function1, @NotNull Function0<? extends Map<String, ? extends Object>> function0, @NotNull Function0<Boolean> function2, @NotNull Function0<Long> function3, @NotNull Function1<? super Long, Unit> function4, @NotNull Executor executor, @NotNull Function0<? extends ActivityManager.ProcessErrorStateInfo> function5, @Nullable Function1<? super Long, Long> function6, @NotNull Function2<? super Thread, ? super StackTraceElement[], ? extends JSONArray> function7, @NotNull Function0<Long> function8, @NotNull Function1<? super JSONObject, Unit> function9, @NotNull Function2<? super Runnable, ? super Long, Unit> function10) {
        context.getClass();
        pt1Var.getClass();
        function1.getClass();
        function0.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        executor.getClass();
        function5.getClass();
        function7.getClass();
        function8.getClass();
        function9.getClass();
        function10.getClass();
        this.context = context;
        this.builder = pt1Var;
        this.save = function1;
        this.history = function0;
        this.foreground = function2;
        this.clock = function3;
        this.sleep = function4;
        this.executor = executor;
        this.errorState = function5;
        this.queueAgeReader = function6;
        this.threadSnapshot = function7;
        this.wallClock = function8;
        this.persistCandidate = function9;
        this.afterMainRecovery = function10;
        this.pending = new AtomicReference<>();
        this.draining = new AtomicBoolean(false);
        this.installed = new AtomicBoolean(false);
        this.candidateLock = new Object();
    }
}
