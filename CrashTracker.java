package io.bidmachine;

import android.content.Context;
import android.text.TextUtils;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.abc;
import defpackage.eb0;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ofa;
import defpackage.rv;
import defpackage.tm3;
import defpackage.ws1;
import defpackage.x20;
import io.bidmachine.protobuf.SdkCrashSignalConfig;
import java.io.File;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lio/bidmachine/CrashTracker;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lio/bidmachine/protobuf/SdkCrashSignalConfig;", "crashSignalConfig", "", "reportAndInit", "(Landroid/content/Context;Lio/bidmachine/protobuf/SdkCrashSignalConfig;)V", "", "", "parameters", "trackCrash", "(Ljava/util/Map;)V", "applicationContext", "reportPendingCrashes", "(Landroid/content/Context;)V", "Lio/bidmachine/util/b;", "dispatchers", "Lio/bidmachine/util/b;", "Lws1;", Keys.WebAuth.QUERY_SCOPE, "Lws1;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "crashTrackerStarted", "Ljava/util/concurrent/atomic/AtomicBoolean;", "bidmachine-android-sdk_ba_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CrashTracker {

    @NotNull
    public static final CrashTracker INSTANCE = new CrashTracker();

    @NotNull
    private static final AtomicBoolean crashTrackerStarted;

    @NotNull
    private static final io.bidmachine.util.b dispatchers;

    @NotNull
    private static final ws1 scope;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a extends SuspendLambda implements Function2 {
        int a;
        private /* synthetic */ Object b;
        final /* synthetic */ SdkCrashSignalConfig c;
        final /* synthetic */ Context d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SdkCrashSignalConfig sdkCrashSignalConfig, Context context, Continuation continuation) {
            super(2, continuation);
            this.c = sdkCrashSignalConfig;
            this.d = context;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            a aVar = new a(this.c, this.d, continuation);
            aVar.b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            SdkCrashSignalConfig sdkCrashSignalConfig = this.c;
            Context context = this.d;
            try {
                if (sdkCrashSignalConfig.getCrashTrackingEnabled()) {
                    CrashTracker.INSTANCE.reportPendingCrashes(context);
                    Unit unit = Unit.a;
                } else {
                    Boxing.boxBoolean(ofa.i(CrashTrackerKt.crashDir(context)));
                }
            } catch (Throwable unused) {
            }
            return Unit.a;
        }
    }

    static {
        io.bidmachine.util.b bVar = io.bidmachine.util.b.g;
        dispatchers = bVar;
        scope = abc.b(kotlin.coroutines.f.plus(rv.b(), bVar.a()));
        crashTrackerStarted = new AtomicBoolean(false);
    }

    private CrashTracker() {
    }

    public static final void reportAndInit(@NotNull Context context, @NotNull SdkCrashSignalConfig crashSignalConfig) {
        context.getClass();
        crashSignalConfig.getClass();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        ki1.C(scope, null, null, new a(crashSignalConfig, applicationContext, null), 3);
        if (crashSignalConfig.getCrashTrackingEnabled() && crashTrackerStarted.compareAndSet(false, true)) {
            try {
                Thread.setDefaultUncaughtExceptionHandler(new BidMachineExceptionHandler(applicationContext, Thread.getDefaultUncaughtExceptionHandler()));
                Unit unit = Unit.a;
            } catch (Throwable unused) {
            }
        }
    }

    private final void trackCrash(Map<String, String> parameters) {
        Long lV;
        Long lV2;
        BidMachineTrackingObject bidMachineTrackingObject = new BidMachineTrackingObject();
        TrackEventType trackEventType = TrackEventType.CrashReport;
        String str = parameters.get("startMs");
        long jLongValue = 0;
        long jLongValue2 = (str == null || (lV2 = x20.V(str)) == null) ? 0L : lV2.longValue();
        String str2 = parameters.get("finishMs");
        if (str2 != null && (lV = x20.V(str2)) != null) {
            jLongValue = lV.longValue();
        }
        String str3 = parameters.get("message");
        if (str3 == null) {
            str3 = "Exception";
        }
        String str4 = parameters.get("extendedMessage");
        if (str4 == null) {
            str4 = "Unknown";
        }
        eb0 eb0Var = eb0.e;
        bidMachineTrackingObject.trackEvent(trackEventType, jLongValue2, jLongValue, null, null, new eb0(104, str3, true, !TextUtils.isEmpty(str4) ? new eb0(-1, str4) : null));
    }

    public final void reportPendingCrashes(@NotNull Context applicationContext) {
        String strE;
        Map<String, String> crash;
        applicationContext.getClass();
        for (File file : CrashTrackerKt.crashFiles(applicationContext)) {
            if (file.isFile()) {
                CrashTracker crashTracker = INSTANCE;
                try {
                    strE = tm3.e(file, Charsets.UTF_8);
                } catch (Throwable unused) {
                    strE = null;
                }
                if (strE != null && (crash = CrashTrackerKt.parseCrash(strE)) != null) {
                    crashTracker.trackCrash(crash);
                    file.delete();
                }
            }
        }
    }
}
