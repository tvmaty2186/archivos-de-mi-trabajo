package com.unity3d.ads.core.data.datasource;

import com.facebook.react.modules.appstate.AppStateModule;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.abc;
import defpackage.as6;
import defpackage.bs3;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ns1;
import defpackage.os1;
import defpackage.qr;
import defpackage.ws1;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.f0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0010H\u0086\u0002¢\u0006\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0017R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/unity3d/ads/core/data/datasource/AppForegroundDurationObserver;", "Lcom/unity3d/ads/core/data/datasource/ForegroundDurationReader;", "Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;", "lifecycleDataSource", "Lns1;", "defaultDispatcher", "Lkotlin/Function0;", "", "elapsedRealtimeProvider", "initTimeProvider", "<init>", "(Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;Lns1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "initTime", "now", "currentAccumulatedBackgroundMs", "(JJ)J", "", "onBackground", "()V", "onForeground", "invoke", "Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;", "Lns1;", "Lkotlin/jvm/functions/Function0;", "Las6;", "", "isRunning", "Las6;", "Ljava/util/concurrent/atomic/AtomicLong;", "accumulatedBackgroundMs", "Ljava/util/concurrent/atomic/AtomicLong;", "backgroundStartMs", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isInBackground", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lws1;", Keys.WebAuth.QUERY_SCOPE, "Lws1;", "getSessionDurationInForegroundMs", "()J", "sessionDurationInForegroundMs", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppForegroundDurationObserver implements ForegroundDurationReader {

    @NotNull
    private final AtomicLong accumulatedBackgroundMs;

    @NotNull
    private final AtomicLong backgroundStartMs;

    @NotNull
    private final ns1 defaultDispatcher;

    @NotNull
    private final Function0<Long> elapsedRealtimeProvider;

    @NotNull
    private final Function0<Long> initTimeProvider;

    @NotNull
    private final AtomicBoolean isInBackground;

    @NotNull
    private final as6 isRunning;

    @NotNull
    private final LifecycleDataSource lifecycleDataSource;

    @NotNull
    private final ws1 scope;

    public AppForegroundDurationObserver(@NotNull LifecycleDataSource lifecycleDataSource, @NotNull ns1 ns1Var, @NotNull Function0<Long> function0, @NotNull Function0<Long> function1) {
        lifecycleDataSource.getClass();
        ns1Var.getClass();
        function0.getClass();
        function1.getClass();
        this.lifecycleDataSource = lifecycleDataSource;
        this.defaultDispatcher = ns1Var;
        this.elapsedRealtimeProvider = function0;
        this.initTimeProvider = function1;
        this.isRunning = abc.d(Boolean.FALSE);
        this.accumulatedBackgroundMs = new AtomicLong(0L);
        this.backgroundStartMs = new AtomicLong(0L);
        this.isInBackground = new AtomicBoolean(false);
        this.scope = abc.b(ns1Var.plus(new AppForegroundDurationObserver$special$$inlined$CoroutineExceptionHandler$1(os1.a)));
    }

    private final long currentAccumulatedBackgroundMs(long initTime, long now) {
        long j = this.accumulatedBackgroundMs.get();
        return !this.isInBackground.get() ? j : Math.max(0L, now - Math.max(this.backgroundStartMs.get(), initTime)) + j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onBackground() {
        if (this.isInBackground.compareAndSet(false, true)) {
            this.backgroundStartMs.set(((Number) this.elapsedRealtimeProvider.invoke()).longValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onForeground() {
        if (this.isInBackground.compareAndSet(true, false)) {
            long jLongValue = ((Number) this.initTimeProvider.invoke()).longValue();
            if (jLongValue == 0) {
                return;
            }
            long jMax = Math.max(this.backgroundStartMs.get(), jLongValue);
            this.accumulatedBackgroundMs.addAndGet(Math.max(0L, ((Number) this.elapsedRealtimeProvider.invoke()).longValue() - jMax));
        }
    }

    @Override // com.unity3d.ads.core.data.datasource.ForegroundDurationReader
    public long getSessionDurationInForegroundMs() {
        long jLongValue = ((Number) this.initTimeProvider.invoke()).longValue();
        if (jLongValue == 0) {
            return 0L;
        }
        long jLongValue2 = ((Number) this.elapsedRealtimeProvider.invoke()).longValue();
        return Math.max(0L, (jLongValue2 - jLongValue) - currentAccumulatedBackgroundMs(jLongValue, jLongValue2));
    }

    public final void invoke() {
        f0 f0Var;
        Object value;
        Boolean bool;
        as6 as6Var = this.isRunning;
        do {
            f0Var = (f0) as6Var;
            value = f0Var.getValue();
            bool = (Boolean) value;
            bool.getClass();
        } while (!f0Var.i(value, Boolean.TRUE));
        if (bool.booleanValue()) {
            return;
        }
        int i2 = 1;
        if (!this.lifecycleDataSource.appIsForeground()) {
            this.isInBackground.set(true);
            long jLongValue = ((Number) this.initTimeProvider.invoke()).longValue();
            AtomicLong atomicLong = this.backgroundStartMs;
            if (jLongValue == 0) {
                jLongValue = ((Number) this.elapsedRealtimeProvider.invoke()).longValue();
            }
            atomicLong.set(jLongValue);
        }
        e.o(new bs3(this.lifecycleDataSource.getAppActive(), new AnonymousClass2(null), i2), this.scope);
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.AppForegroundDurationObserver$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", AppStateModule.APP_STATE_ACTIVE, ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.data.datasource.AppForegroundDurationObserver$invoke$2", f = "AppForegroundDurationObserver.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = AppForegroundDurationObserver.this.new AnonymousClass2(continuation);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            boolean z = this.Z$0;
            AppForegroundDurationObserver appForegroundDurationObserver = AppForegroundDurationObserver.this;
            if (z) {
                appForegroundDurationObserver.onForeground();
            } else {
                appForegroundDurationObserver.onBackground();
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
        }
    }

    public /* synthetic */ AppForegroundDurationObserver(LifecycleDataSource lifecycleDataSource, ns1 ns1Var, Function0 function0, Function0 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(lifecycleDataSource, ns1Var, (i2 & 4) != 0 ? new qr(9) : function0, (i2 & 8) != 0 ? new qr(10) : function1);
    }
}
