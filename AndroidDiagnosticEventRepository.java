package com.unity3d.ads.core.data.repository;

import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.core.data.repository.AndroidDiagnosticEventRepository;
import com.unity3d.ads.core.domain.events.GetDiagnosticEventRequest;
import com.unity3d.ads.core.utils.CoroutineTimer;
import com.unity3d.services.core.log.DeviceLog;
import defpackage.abc;
import defpackage.as6;
import defpackage.db;
import defpackage.e94;
import defpackage.en8;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.ll;
import defpackage.m55;
import defpackage.ns1;
import defpackage.nz;
import defpackage.os1;
import defpackage.qn3;
import defpackage.rj9;
import defpackage.ss1;
import defpackage.wr6;
import defpackage.ws1;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.a;
import kotlinx.coroutines.flow.b0;
import kotlinx.coroutines.flow.f0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R8\u0010&\u001a&\u0012\f\u0012\n $*\u0004\u0018\u00010#0# $*\u0012\u0012\f\u0012\n $*\u0004\u0018\u00010#0#\u0018\u00010%0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R8\u0010(\u001a&\u0012\f\u0012\n $*\u0004\u0018\u00010#0# $*\u0012\u0012\f\u0012\n $*\u0004\u0018\u00010#0#\u0018\u00010%0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\u001eR\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020)0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u001eR \u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u001c0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R&\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u001c0/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/unity3d/ads/core/data/repository/AndroidDiagnosticEventRepository;", "Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;", "Lcom/unity3d/ads/core/utils/CoroutineTimer;", "flushTimer", "Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest;", "getDiagnosticEventRequest", "Lns1;", "dispatcher", "<init>", "(Lcom/unity3d/ads/core/utils/CoroutineTimer;Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest;Lns1;)V", "Lgatewayprotocol/v1/DiagnosticEventRequestOuterClass$DiagnosticEvent;", "diagnosticEvent", "", "addDiagnosticEvent", "(Lgatewayprotocol/v1/DiagnosticEventRequestOuterClass$DiagnosticEvent;)V", "flush", "()V", "clear", "Lgatewayprotocol/v1/NativeConfigurationOuterClass$DiagnosticEventsConfiguration;", "diagnosticsEventsConfiguration", "configure", "(Lgatewayprotocol/v1/NativeConfigurationOuterClass$DiagnosticEventsConfiguration;)V", "Lcom/unity3d/ads/core/utils/CoroutineTimer;", "Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest;", "Lws1;", "coroutineScope", "Lws1;", "Las6;", "", "batch", "Las6;", "", "maxBatchSize", "I", "", "Lgatewayprotocol/v1/DiagnosticEventRequestOuterClass$DiagnosticEventType;", "kotlin.jvm.PlatformType", "", "allowedEvents", "Ljava/util/Set;", "blockedEvents", "", TJAdUnitConstants.String.ENABLED, "configured", "Lwr6;", "_diagnosticEvents", "Lwr6;", "Lrj9;", "diagnosticEvents", "Lrj9;", "getDiagnosticEvents", "()Lrj9;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidDiagnosticEventRepository implements DiagnosticEventRepository {

    @NotNull
    private final wr6 _diagnosticEvents;
    private final Set<DiagnosticEventRequestOuterClass.DiagnosticEventType> allowedEvents;

    @NotNull
    private final as6 batch;
    private final Set<DiagnosticEventRequestOuterClass.DiagnosticEventType> blockedEvents;

    @NotNull
    private final as6 configured;

    @NotNull
    private final ws1 coroutineScope;

    @NotNull
    private final rj9 diagnosticEvents;

    @NotNull
    private final as6 enabled;

    @NotNull
    private final CoroutineTimer flushTimer;

    @NotNull
    private final GetDiagnosticEventRequest getDiagnosticEventRequest;
    private int maxBatchSize;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidDiagnosticEventRepository$flush$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.core.data.repository.AndroidDiagnosticEventRepository$flush$2", f = "AndroidDiagnosticEventRepository.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<DiagnosticEventRequestOuterClass.DiagnosticEvent> $events;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(List<DiagnosticEventRequestOuterClass.DiagnosticEvent> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$events = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidDiagnosticEventRepository.this.new AnonymousClass2(this.$events, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                wr6 wr6Var = AndroidDiagnosticEventRepository.this._diagnosticEvents;
                List<DiagnosticEventRequestOuterClass.DiagnosticEvent> list = this.$events;
                this.label = 1;
                if (wr6Var.emit(list, this) == coroutine_suspended) {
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

    public AndroidDiagnosticEventRepository(@NotNull CoroutineTimer coroutineTimer, @NotNull GetDiagnosticEventRequest getDiagnosticEventRequest, @NotNull ns1 ns1Var) {
        coroutineTimer.getClass();
        getDiagnosticEventRequest.getClass();
        ns1Var.getClass();
        this.flushTimer = coroutineTimer;
        this.getDiagnosticEventRequest = getDiagnosticEventRequest;
        this.coroutineScope = abc.G(abc.G(abc.b(ns1Var), new ss1("DiagnosticEventRepository")), new AndroidDiagnosticEventRepository$special$$inlined$CoroutineExceptionHandler$1(os1.a));
        this.batch = abc.d(EmptyList.INSTANCE);
        this.maxBatchSize = Integer.MAX_VALUE;
        this.allowedEvents = Collections.synchronizedSet(new LinkedHashSet());
        this.blockedEvents = Collections.synchronizedSet(new LinkedHashSet());
        Boolean bool = Boolean.FALSE;
        this.enabled = abc.d(bool);
        this.configured = abc.d(bool);
        b0 b0VarD = e94.d(100, 0, null, 6);
        this._diagnosticEvents = b0VarD;
        this.diagnosticEvents = new en8(b0VarD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configure$lambda$9(AndroidDiagnosticEventRepository androidDiagnosticEventRepository) {
        androidDiagnosticEventRepository.flush();
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DiagnosticEventRequestOuterClass.DiagnosticEvent flush$lambda$4(AndroidDiagnosticEventRepository androidDiagnosticEventRepository, DiagnosticEventRequestOuterClass.DiagnosticEvent diagnosticEvent) {
        return diagnosticEvent == null ? androidDiagnosticEventRepository.getDiagnosticEventRequest.invoke(DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_CUSTOM, "null_diagnostic_event", null, null, null, null, null, null, null, null, (1024 & 1024) != 0 ? null : null) : diagnosticEvent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean flush$lambda$5(AndroidDiagnosticEventRepository androidDiagnosticEventRepository, DiagnosticEventRequestOuterClass.DiagnosticEvent diagnosticEvent) {
        diagnosticEvent.getClass();
        return androidDiagnosticEventRepository.allowedEvents.isEmpty() || androidDiagnosticEventRepository.allowedEvents.contains(diagnosticEvent.getEventType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean flush$lambda$6(AndroidDiagnosticEventRepository androidDiagnosticEventRepository, DiagnosticEventRequestOuterClass.DiagnosticEvent diagnosticEvent) {
        diagnosticEvent.getClass();
        return !androidDiagnosticEventRepository.blockedEvents.contains(diagnosticEvent.getEventType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String flush$lambda$7(AndroidDiagnosticEventRepository androidDiagnosticEventRepository, List list) {
        return "Unity Ads Sending diagnostic batch enabled: " + ((Boolean) ((f0) androidDiagnosticEventRepository.enabled).getValue()).booleanValue() + " size: " + list.size() + " :: " + list;
    }

    @Override // com.unity3d.ads.core.data.repository.DiagnosticEventRepository
    public void addDiagnosticEvent(@NotNull DiagnosticEventRequestOuterClass.DiagnosticEvent diagnosticEvent) {
        f0 f0Var;
        Object value;
        f0 f0Var2;
        Object value2;
        diagnosticEvent.getClass();
        if (!((Boolean) ((f0) this.configured).getValue()).booleanValue()) {
            as6 as6Var = this.batch;
            do {
                f0Var2 = (f0) as6Var;
                value2 = f0Var2.getValue();
            } while (!f0Var2.i(value2, CollectionsKt.c0((List) value2, diagnosticEvent)));
            return;
        }
        if (((Boolean) ((f0) this.enabled).getValue()).booleanValue()) {
            as6 as6Var2 = this.batch;
            do {
                f0Var = (f0) as6Var2;
                value = f0Var.getValue();
            } while (!f0Var.i(value, CollectionsKt.c0((List) value, diagnosticEvent)));
            if (((List) ((f0) this.batch).getValue()).size() >= this.maxBatchSize) {
                flush();
            }
        }
    }

    @Override // com.unity3d.ads.core.data.repository.DiagnosticEventRepository
    public void clear() {
        f0 f0Var;
        Object value;
        as6 as6Var = this.batch;
        do {
            f0Var = (f0) as6Var;
            value = f0Var.getValue();
        } while (!f0Var.i(value, EmptyList.INSTANCE));
    }

    @Override // com.unity3d.ads.core.data.repository.DiagnosticEventRepository
    public void configure(@NotNull NativeConfigurationOuterClass.DiagnosticEventsConfiguration diagnosticsEventsConfiguration) {
        diagnosticsEventsConfiguration.getClass();
        as6 as6Var = this.configured;
        Boolean bool = Boolean.TRUE;
        f0 f0Var = (f0) as6Var;
        f0Var.getClass();
        f0Var.k(null, bool);
        as6 as6Var2 = this.enabled;
        Boolean boolValueOf = Boolean.valueOf(diagnosticsEventsConfiguration.getEnabled());
        f0 f0Var2 = (f0) as6Var2;
        f0Var2.getClass();
        f0Var2.k(null, boolValueOf);
        if (!((Boolean) ((f0) this.enabled).getValue()).booleanValue()) {
            clear();
            return;
        }
        this.maxBatchSize = diagnosticsEventsConfiguration.getMaxBatchSize();
        Set<DiagnosticEventRequestOuterClass.DiagnosticEventType> set = this.allowedEvents;
        List<DiagnosticEventRequestOuterClass.DiagnosticEventType> allowedEventsList = diagnosticsEventsConfiguration.getAllowedEventsList();
        allowedEventsList.getClass();
        set.addAll(allowedEventsList);
        Set<DiagnosticEventRequestOuterClass.DiagnosticEventType> set2 = this.blockedEvents;
        List<DiagnosticEventRequestOuterClass.DiagnosticEventType> blockedEventsList = diagnosticsEventsConfiguration.getBlockedEventsList();
        blockedEventsList.getClass();
        set2.addAll(blockedEventsList);
        this.flushTimer.start(0L, diagnosticsEventsConfiguration.getMaxBatchIntervalMs(), new db(this, 14));
    }

    @Override // com.unity3d.ads.core.data.repository.DiagnosticEventRepository
    public void flush() {
        f0 f0Var;
        Object value;
        if (((Boolean) ((f0) this.enabled).getValue()).booleanValue()) {
            as6 as6Var = this.batch;
            do {
                f0Var = (f0) as6Var;
                value = f0Var.getValue();
            } while (!f0Var.i(value, EmptyList.INSTANCE));
            nz nzVarF = CollectionsKt.F((Iterable) value);
            final int i2 = 0;
            final int i3 = 1;
            final int i4 = 2;
            List listN = a.n(new qn3(new qn3(a.j(nzVarF, new Function1(this) { // from class: kl
                public final /* synthetic */ AndroidDiagnosticEventRepository b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    boolean zFlush$lambda$5;
                    int i5 = i2;
                    AndroidDiagnosticEventRepository androidDiagnosticEventRepository = this.b;
                    DiagnosticEventRequestOuterClass.DiagnosticEvent diagnosticEvent = (DiagnosticEventRequestOuterClass.DiagnosticEvent) obj;
                    switch (i5) {
                        case 0:
                            return AndroidDiagnosticEventRepository.flush$lambda$4(androidDiagnosticEventRepository, diagnosticEvent);
                        case 1:
                            zFlush$lambda$5 = AndroidDiagnosticEventRepository.flush$lambda$5(androidDiagnosticEventRepository, diagnosticEvent);
                            break;
                        default:
                            zFlush$lambda$5 = AndroidDiagnosticEventRepository.flush$lambda$6(androidDiagnosticEventRepository, diagnosticEvent);
                            break;
                    }
                    return Boolean.valueOf(zFlush$lambda$5);
                }
            }), true, new Function1(this) { // from class: kl
                public final /* synthetic */ AndroidDiagnosticEventRepository b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    boolean zFlush$lambda$5;
                    int i5 = i3;
                    AndroidDiagnosticEventRepository androidDiagnosticEventRepository = this.b;
                    DiagnosticEventRequestOuterClass.DiagnosticEvent diagnosticEvent = (DiagnosticEventRequestOuterClass.DiagnosticEvent) obj;
                    switch (i5) {
                        case 0:
                            return AndroidDiagnosticEventRepository.flush$lambda$4(androidDiagnosticEventRepository, diagnosticEvent);
                        case 1:
                            zFlush$lambda$5 = AndroidDiagnosticEventRepository.flush$lambda$5(androidDiagnosticEventRepository, diagnosticEvent);
                            break;
                        default:
                            zFlush$lambda$5 = AndroidDiagnosticEventRepository.flush$lambda$6(androidDiagnosticEventRepository, diagnosticEvent);
                            break;
                    }
                    return Boolean.valueOf(zFlush$lambda$5);
                }
            }), true, new Function1(this) { // from class: kl
                public final /* synthetic */ AndroidDiagnosticEventRepository b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    boolean zFlush$lambda$5;
                    int i5 = i4;
                    AndroidDiagnosticEventRepository androidDiagnosticEventRepository = this.b;
                    DiagnosticEventRequestOuterClass.DiagnosticEvent diagnosticEvent = (DiagnosticEventRequestOuterClass.DiagnosticEvent) obj;
                    switch (i5) {
                        case 0:
                            return AndroidDiagnosticEventRepository.flush$lambda$4(androidDiagnosticEventRepository, diagnosticEvent);
                        case 1:
                            zFlush$lambda$5 = AndroidDiagnosticEventRepository.flush$lambda$5(androidDiagnosticEventRepository, diagnosticEvent);
                            break;
                        default:
                            zFlush$lambda$5 = AndroidDiagnosticEventRepository.flush$lambda$6(androidDiagnosticEventRepository, diagnosticEvent);
                            break;
                    }
                    return Boolean.valueOf(zFlush$lambda$5);
                }
            }));
            if (listN.isEmpty()) {
                return;
            }
            DeviceLog.debug(new ll(i2, this, listN));
            ki1.C(this.coroutineScope, null, null, new AnonymousClass2(listN, null), 3);
        }
    }

    @Override // com.unity3d.ads.core.data.repository.DiagnosticEventRepository
    @NotNull
    public rj9 getDiagnosticEvents() {
        return this.diagnosticEvents;
    }
}
