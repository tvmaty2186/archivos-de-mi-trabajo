package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.datasource.PrivacyDeviceInfoDataSource;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import defpackage.bn6;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ns1;
import defpackage.px8;
import defpackage.ws1;
import defpackage.xca;
import defpackage.y02;
import defpackage.yca;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/unity3d/ads/core/domain/AndroidWarmNonInitSignals;", "Lcom/unity3d/ads/core/domain/WarmNonInitSignals;", "Lws1;", "warmUpScope", "Lns1;", "ioDispatcher", "Lcom/unity3d/ads/core/data/datasource/PrivacyDeviceInfoDataSource;", "privacyDeviceInfoDataSource", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/log/Logger;", "logger", "<init>", "(Lws1;Lns1;Lcom/unity3d/ads/core/data/datasource/PrivacyDeviceInfoDataSource;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/log/Logger;)V", "", "invoke", "()V", "Lws1;", "Lns1;", "Lcom/unity3d/ads/core/data/datasource/PrivacyDeviceInfoDataSource;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Lcom/unity3d/ads/core/log/Logger;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "started", "Ljava/util/concurrent/atomic/AtomicBoolean;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidWarmNonInitSignals implements WarmNonInitSignals {

    @NotNull
    private final ns1 ioDispatcher;

    @NotNull
    private final Logger logger;

    @NotNull
    private final PrivacyDeviceInfoDataSource privacyDeviceInfoDataSource;

    @NotNull
    private final SendDiagnosticEvent sendDiagnosticEvent;

    @NotNull
    private final AtomicBoolean started;

    @NotNull
    private final ws1 warmUpScope;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidWarmNonInitSignals$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidWarmNonInitSignals$invoke$1", f = "AndroidWarmNonInitSignals.kt", i = {0}, l = {36}, m = "invokeSuspend", n = {"startTime"}, s = {"J$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        long J$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidWarmNonInitSignals.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            long j;
            Object objH;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    yca.a.getClass();
                    bn6.a.getClass();
                    long jB = bn6.b();
                    AndroidWarmNonInitSignals androidWarmNonInitSignals = AndroidWarmNonInitSignals.this;
                    try {
                        px8 px8Var = Result.Companion;
                        ns1 ns1Var = androidWarmNonInitSignals.ioDispatcher;
                        AndroidWarmNonInitSignals$invoke$1$result$1$1 androidWarmNonInitSignals$invoke$1$result$1$1 = new AndroidWarmNonInitSignals$invoke$1$result$1$1(androidWarmNonInitSignals, null);
                        this.J$0 = jB;
                        this.label = 1;
                        if (ki1.S(ns1Var, androidWarmNonInitSignals$invoke$1$result$1$1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        j = jB;
                    } catch (Throwable th2) {
                        th = th2;
                        j = jB;
                        px8 px8Var2 = Result.Companion;
                        objH = y02.h(th);
                    }
                } else {
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = this.J$0;
                    try {
                        kotlin.b.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        px8 px8Var3 = Result.Companion;
                        objH = y02.h(th);
                    }
                }
                objH = Result.m806constructorimpl(Unit.a);
                Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
                if (thM809exceptionOrNullimpl != null) {
                    AndroidWarmNonInitSignals.this.logger.error("Failed to warm non-init signals: " + thM809exceptionOrNullimpl.getMessage(), thM809exceptionOrNullimpl);
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidWarmNonInitSignals.this.sendDiagnosticEvent, Result.m813isSuccessimpl(objH) ? "native_warm_non_init_signals_success_time" : "native_warm_non_init_signals_failure_time", Boxing.boxDouble(TimeExtensionsKt.elapsedMillis(new xca(j))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
                return Unit.a;
            } catch (CancellationException e) {
                throw e;
            }
        }
    }

    public AndroidWarmNonInitSignals(@NotNull ws1 ws1Var, @NotNull ns1 ns1Var, @NotNull PrivacyDeviceInfoDataSource privacyDeviceInfoDataSource, @NotNull SendDiagnosticEvent sendDiagnosticEvent, @NotNull Logger logger) {
        ws1Var.getClass();
        ns1Var.getClass();
        privacyDeviceInfoDataSource.getClass();
        sendDiagnosticEvent.getClass();
        logger.getClass();
        this.warmUpScope = ws1Var;
        this.ioDispatcher = ns1Var;
        this.privacyDeviceInfoDataSource = privacyDeviceInfoDataSource;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.logger = logger;
        this.started = new AtomicBoolean(false);
    }

    @Override // com.unity3d.ads.core.domain.WarmNonInitSignals
    public void invoke() {
        if (this.started.compareAndSet(false, true)) {
            ki1.C(this.warmUpScope, null, null, new AnonymousClass1(null), 3);
        }
    }
}
