package com.unity3d.ads.core.data.manager;

import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.TriggerInitializeListener;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.core.preferences.AndroidPreferences;
import defpackage.cd1;
import defpackage.do3;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.m55;
import defpackage.ns1;
import defpackage.ws1;
import defpackage.xh5;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 ,2\u00020\u0001:\u0001,B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b\u001b\u0010\u0016J\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\"R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010#R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010$R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/unity3d/ads/core/data/manager/AndroidOptimisticInitializationManager;", "Lcom/unity3d/ads/core/data/manager/OptimisticInitializationManager;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/ads/core/domain/TriggerInitializeListener;", "triggerInitializeListener", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Lws1;", "optimisticScope", "Lcom/unity3d/ads/core/data/datasource/StaticDeviceInfoDataSource;", "staticDeviceInfoDataSource", "Lcom/unity3d/ads/core/log/Logger;", "logger", "Lns1;", "ioDispatcher", "<init>", "(Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/domain/TriggerInitializeListener;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lws1;Lcom/unity3d/ads/core/data/datasource/StaticDeviceInfoDataSource;Lcom/unity3d/ads/core/log/Logger;Lns1;)V", "", "sendOptimistic", "()V", "storeKey", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "computeKey", "()Ljava/lang/String;", "", "tryOptimisticCompletion", "success", "onInitializationFinished", "(Z)V", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/ads/core/domain/TriggerInitializeListener;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Lws1;", "Lcom/unity3d/ads/core/data/datasource/StaticDeviceInfoDataSource;", "Lcom/unity3d/ads/core/log/Logger;", "Lns1;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "terminal", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lxh5;", "timerJob", "Lxh5;", "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidOptimisticInitializationManager implements OptimisticInitializationManager {

    @NotNull
    private static final String DIAGNOSTIC_EVENT = "native_initialize_success_optimistically";

    @NotNull
    private static final String KEY_LAST_SUCCESS = "last_init_success";

    @NotNull
    private static final String PREFERENCES_FILE = "unityads-optimistic-init";

    @NotNull
    private final ns1 ioDispatcher;

    @NotNull
    private final Logger logger;

    @NotNull
    private final ws1 optimisticScope;

    @NotNull
    private final SendDiagnosticEvent sendDiagnosticEvent;

    @NotNull
    private final SessionRepository sessionRepository;

    @NotNull
    private final StaticDeviceInfoDataSource staticDeviceInfoDataSource;

    @NotNull
    private final AtomicBoolean terminal;

    @Nullable
    private volatile xh5 timerJob;

    @NotNull
    private final TriggerInitializeListener triggerInitializeListener;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$onInitializationFinished$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$onInitializationFinished$1", f = "AndroidOptimisticInitializationManager.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidOptimisticInitializationManager.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                AndroidOptimisticInitializationManager androidOptimisticInitializationManager = AndroidOptimisticInitializationManager.this;
                this.label = 1;
                if (androidOptimisticInitializationManager.storeKey(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$storeKey$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager", f = "AndroidOptimisticInitializationManager.kt", i = {}, l = {108}, m = "storeKey", n = {}, s = {})
    public static final class C29131 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C29131(Continuation<? super C29131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidOptimisticInitializationManager.this.storeKey(this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$storeKey$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$storeKey$2", f = "AndroidOptimisticInitializationManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $key;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$key = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$key, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            AndroidPreferences.setString(AndroidOptimisticInitializationManager.PREFERENCES_FILE, AndroidOptimisticInitializationManager.KEY_LAST_SUCCESS, this.$key);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$tryOptimisticCompletion$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager", f = "AndroidOptimisticInitializationManager.kt", i = {0, 0, 1}, l = {59, 71}, m = "tryOptimisticCompletion", n = {"currentKey", "delayMs", "delayMs"}, s = {"L$0", "I$0", "I$0"})
    public static final class C29141 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C29141(Continuation<? super C29141> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidOptimisticInitializationManager.this.tryOptimisticCompletion(this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$tryOptimisticCompletion$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lws1;", "", "kotlin.jvm.PlatformType", "<anonymous>", "(Lws1;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$tryOptimisticCompletion$2", f = "AndroidOptimisticInitializationManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C29152 extends SuspendLambda implements Function2<ws1, Continuation<? super String>, Object> {
        int label;

        public C29152(Continuation<? super C29152> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C29152(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super String> continuation) {
            return ((C29152) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                b.b(obj);
                return AndroidPreferences.getString(AndroidOptimisticInitializationManager.PREFERENCES_FILE, AndroidOptimisticInitializationManager.KEY_LAST_SUCCESS);
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$tryOptimisticCompletion$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$tryOptimisticCompletion$3", f = "AndroidOptimisticInitializationManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            AndroidPreferences.removeKey(AndroidOptimisticInitializationManager.PREFERENCES_FILE, AndroidOptimisticInitializationManager.KEY_LAST_SUCCESS);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$tryOptimisticCompletion$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$tryOptimisticCompletion$4", f = "AndroidOptimisticInitializationManager.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $delayMs;
        int label;
        final /* synthetic */ AndroidOptimisticInitializationManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(int i2, AndroidOptimisticInitializationManager androidOptimisticInitializationManager, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$delayMs = i2;
            this.this$0 = androidOptimisticInitializationManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$delayMs, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                long j = this.$delayMs;
                this.label = 1;
                if (l8c.e(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
            }
            this.this$0.sendOptimistic();
            return Unit.a;
        }
    }

    public AndroidOptimisticInitializationManager(@NotNull SessionRepository sessionRepository, @NotNull TriggerInitializeListener triggerInitializeListener, @NotNull SendDiagnosticEvent sendDiagnosticEvent, @NotNull ws1 ws1Var, @NotNull StaticDeviceInfoDataSource staticDeviceInfoDataSource, @NotNull Logger logger, @NotNull ns1 ns1Var) {
        sessionRepository.getClass();
        triggerInitializeListener.getClass();
        sendDiagnosticEvent.getClass();
        ws1Var.getClass();
        staticDeviceInfoDataSource.getClass();
        logger.getClass();
        ns1Var.getClass();
        this.sessionRepository = sessionRepository;
        this.triggerInitializeListener = triggerInitializeListener;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.optimisticScope = ws1Var;
        this.staticDeviceInfoDataSource = staticDeviceInfoDataSource;
        this.logger = logger;
        this.ioDispatcher = ns1Var;
        this.terminal = new AtomicBoolean(false);
    }

    private final String computeKey() {
        String gameId = this.sessionRepository.getGameId();
        if (gameId == null) {
            gameId = "";
        }
        return CollectionsKt.U(cd1.i(gameId, "4.21.0", this.staticDeviceInfoDataSource.getBundleVersion()), "|", null, null, null, 62);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendOptimistic() {
        if (this.terminal.compareAndSet(false, true)) {
            try {
                Logger.DefaultImpls.trace$default(this.logger, "Optimistic init: timer fired, sending success callback", null, 2, null);
                this.triggerInitializeListener.success();
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DIAGNOSTIC_EVENT, (Double) null, (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 254, (Object) null);
            } catch (Throwable th) {
                this.logger.trace("Optimistic init: failed to send success callback: " + th.getMessage(), th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v7 */
    public final Object storeKey(Continuation<? super Unit> continuation) throws Throwable {
        C29131 c29131;
        if (continuation instanceof C29131) {
            c29131 = (C29131) continuation;
            int i2 = c29131.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29131.label = i2 - Integer.MIN_VALUE;
            } else {
                c29131 = new C29131(continuation);
            }
        } else {
            c29131 = new C29131(continuation);
        }
        Object obj = c29131.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c29131.label;
        try {
            if (i3 == 0) {
                b.b(obj);
                String strComputeKey = computeKey();
                ns1 ns1Var = this.ioDispatcher;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(strComputeKey, null);
                c29131.label = 1;
                Object objS = ki1.S(ns1Var, anonymousClass2, c29131);
                this = objS;
                if (objS == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
                this = this;
            }
        } catch (Exception e) {
            Logger.DefaultImpls.trace$default(this.logger, do3.g(e, new StringBuilder("Optimistic init: failed to store key: ")), null, 2, null);
        }
        return Unit.a;
    }

    @Override // com.unity3d.ads.core.data.manager.OptimisticInitializationManager
    public void onInitializationFinished(boolean success) {
        this.terminal.set(true);
        xh5 xh5Var = this.timerJob;
        if (xh5Var != null) {
            xh5Var.h(null);
        }
        if (success) {
            ki1.C(this.optimisticScope, null, null, new AnonymousClass1(null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.data.manager.OptimisticInitializationManager
    @Nullable
    public Object tryOptimisticCompletion(@NotNull Continuation<? super Boolean> continuation) throws Throwable {
        C29141 c29141;
        String strComputeKey;
        int i2;
        int i3;
        if (continuation instanceof C29141) {
            c29141 = (C29141) continuation;
            int i4 = c29141.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c29141.label = i4 - Integer.MIN_VALUE;
            } else {
                c29141 = new C29141(continuation);
            }
        } else {
            c29141 = new C29141(continuation);
        }
        Object obj = c29141.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i5 = c29141.label;
        try {
            if (i5 != 0) {
                if (i5 == 1) {
                    i2 = c29141.I$0;
                    strComputeKey = (String) c29141.L$0;
                    b.b(obj);
                } else {
                    if (i5 != 2) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i3 = c29141.I$0;
                    try {
                        b.b(obj);
                    } catch (Exception e) {
                        e = e;
                        Logger.DefaultImpls.trace$default(this.logger, do3.g(e, new StringBuilder("Optimistic init: failed to delete key: ")), null, 2, null);
                    }
                }
                this.timerJob = ki1.C(this.optimisticScope, null, null, new AnonymousClass4(i3, this, null), 3);
                Logger.DefaultImpls.trace$default(this.logger, ij6.k(i3, "Optimistic init: timer armed for ", "ms"), null, 2, null);
                return Boxing.boxBoolean(true);
            }
            b.b(obj);
            xh5 xh5Var = this.timerJob;
            if (xh5Var != null) {
                xh5Var.h(null);
            }
            this.timerJob = null;
            this.terminal.set(false);
            int optimisticInitDelayMs = this.sessionRepository.getNativeConfiguration().getOptimisticInitDelayMs();
            if (optimisticInitDelayMs <= 0) {
                return Boxing.boxBoolean(false);
            }
            strComputeKey = computeKey();
            ns1 ns1Var = this.ioDispatcher;
            C29152 c29152 = new C29152(null);
            c29141.L$0 = strComputeKey;
            c29141.I$0 = optimisticInitDelayMs;
            c29141.label = 1;
            Object objS = ki1.S(ns1Var, c29152, c29141);
            if (objS != coroutine_suspended) {
                i2 = optimisticInitDelayMs;
                obj = objS;
            }
            return coroutine_suspended;
            if (!Intrinsics.b((String) obj, strComputeKey)) {
                return Boxing.boxBoolean(false);
            }
            try {
                ns1 ns1Var2 = this.ioDispatcher;
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(null);
                c29141.L$0 = null;
                c29141.I$0 = i2;
                c29141.label = 2;
                if (ki1.S(ns1Var2, anonymousClass3, c29141) != coroutine_suspended) {
                    i3 = i2;
                    this.timerJob = ki1.C(this.optimisticScope, null, null, new AnonymousClass4(i3, this, null), 3);
                    Logger.DefaultImpls.trace$default(this.logger, ij6.k(i3, "Optimistic init: timer armed for ", "ms"), null, 2, null);
                    return Boxing.boxBoolean(true);
                }
                return coroutine_suspended;
            } catch (Exception e2) {
                e = e2;
                i3 = i2;
                Logger.DefaultImpls.trace$default(this.logger, do3.g(e, new StringBuilder("Optimistic init: failed to delete key: ")), null, 2, null);
            }
        } catch (Exception e3) {
            Logger.DefaultImpls.trace$default(this.logger, do3.g(e3, new StringBuilder("Optimistic init: failed to read key: ")), null, 2, null);
            return Boxing.boxBoolean(false);
        }
    }
}
