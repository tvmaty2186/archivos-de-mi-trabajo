package io.bidmachine;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.abc;
import defpackage.eb0;
import defpackage.gf8;
import defpackage.ho3;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.rv;
import defpackage.ti1;
import defpackage.ws1;
import io.bidmachine.protobuf.SdkCrashSignalConfig;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ)\u0010\u0010\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lio/bidmachine/AnrTracker;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lio/bidmachine/protobuf/SdkCrashSignalConfig;", "crashSignalConfig", "", "initAndReport", "(Landroid/content/Context;Lio/bidmachine/protobuf/SdkCrashSignalConfig;)V", "", "message", "", "startMs", "finishMs", "trackAnr", "(Ljava/lang/String;JJ)V", "applicationContext", "lastSessionStart", "reportHistoricalAnrs", "(Landroid/content/Context;J)V", "Lio/bidmachine/util/b;", "dispatchers", "Lio/bidmachine/util/b;", "Lws1;", Keys.WebAuth.QUERY_SCOPE, "Lws1;", "bidmachine-android-sdk_ba_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AnrTracker {

    @NotNull
    public static final AnrTracker INSTANCE = new AnrTracker();

    @NotNull
    private static final io.bidmachine.util.b dispatchers;

    @NotNull
    private static final ws1 scope;

    /* JADX INFO: renamed from: io.bidmachine.AnrTracker$reportHistoricalAnrs$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int a;
        private /* synthetic */ Object b;
        final /* synthetic */ ActivityManager c;
        final /* synthetic */ Context d;
        final /* synthetic */ long e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ActivityManager activityManager, Context context, long j, Continuation continuation) {
            super(2, continuation);
            this.c = activityManager;
            this.d = context;
            this.e = j;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.c, this.d, this.e, continuation);
            anonymousClass1.b = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            Object obj2 = null;
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            ActivityManager activityManager = this.c;
            Context context = this.d;
            long j = this.e;
            try {
                List<ApplicationExitInfo> historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(context.getPackageName(), 0, 0);
                historicalProcessExitReasons.getClass();
                for (Object obj3 : CollectionsKt.i0(historicalProcessExitReasons, new Comparator() { // from class: io.bidmachine.AnrTracker$reportHistoricalAnrs$1$invokeSuspend$lambda$3$$inlined$sortedBy$1
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ti1.b(Long.valueOf(ho3.d(t).getTimestamp()), Long.valueOf(ho3.d(t2).getTimestamp()));
                    }
                })) {
                    ApplicationExitInfo applicationExitInfoD = ho3.d(obj3);
                    if (applicationExitInfoD.getReason() == 6 && applicationExitInfoD.getTimestamp() > j) {
                        obj2 = obj3;
                        break;
                    }
                }
                ApplicationExitInfo applicationExitInfoD2 = ho3.d(obj2);
                if (applicationExitInfoD2 != null) {
                    AnrTracker.INSTANCE.trackAnr(applicationExitInfoD2.getDescription(), j, applicationExitInfoD2.getTimestamp());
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
    }

    private AnrTracker() {
    }

    public static final void initAndReport(@NotNull Context context, @NotNull SdkCrashSignalConfig crashSignalConfig) {
        context.getClass();
        crashSignalConfig.getClass();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        if (!crashSignalConfig.getAnrTrackingEnabled()) {
            gf8.K(gf8.a(applicationContext), "anr_tracker_start_time", 0L);
            return;
        }
        long jG = gf8.G(gf8.a(applicationContext), "anr_tracker_start_time", 0L);
        gf8.K(gf8.a(applicationContext), "anr_tracker_start_time", Long.valueOf(System.currentTimeMillis()));
        INSTANCE.reportHistoricalAnrs(applicationContext, jG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackAnr(String message, long startMs, long finishMs) {
        BidMachineTrackingObject bidMachineTrackingObject = new BidMachineTrackingObject();
        TrackEventType trackEventType = TrackEventType.AnrReport;
        if (message == null) {
            message = "ANR";
        }
        eb0 eb0Var = eb0.e;
        bidMachineTrackingObject.trackEvent(trackEventType, startMs, finishMs, null, null, new eb0(104, message, true, TextUtils.isEmpty(null) ? null : new eb0(-1, null)));
    }

    public final void reportHistoricalAnrs(@NotNull Context applicationContext, long lastSessionStart) {
        ActivityManager activityManager;
        applicationContext.getClass();
        if (Build.VERSION.SDK_INT < 30 || lastSessionStart <= 0) {
            return;
        }
        try {
            Object systemService = applicationContext.getSystemService("activity");
            if (!(systemService instanceof ActivityManager)) {
                systemService = null;
            }
            activityManager = (ActivityManager) systemService;
        } catch (Throwable unused) {
            activityManager = null;
        }
        if (activityManager == null) {
            return;
        }
        ki1.C(scope, null, null, new AnonymousClass1(activityManager, applicationContext, lastSessionStart, null), 3);
    }
}
