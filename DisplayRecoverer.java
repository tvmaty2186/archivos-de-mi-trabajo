package com.unity3d.ads.adplayer;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.google.protobuf.ByteString;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.FocusRepository;
import com.unity3d.ads.core.data.repository.OrientationRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import defpackage.bs3;
import defpackage.gr3;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import defpackage.px8;
import defpackage.qub;
import defpackage.wr6;
import defpackage.ws1;
import defpackage.y02;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 @2\u00020\u0001:\u0001@BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001c0&2\u0006\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010(J\u0015\u0010,\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0018\u0010/\u001a\u00020\u00142\u0006\u0010.\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b/\u0010\u0017J\r\u00100\u001a\u00020\u001c¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00102R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00103R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00104R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00105R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00106R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00107R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00108R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00109R\u0014\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lcom/unity3d/ads/adplayer/DisplayRecoverer;", "", "", "opportunityId", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/FocusRepository;", "focusRepository", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Landroid/content/Context;", "context", "Lcom/unity3d/ads/core/data/repository/OrientationRepository;", "orientationRepository", "Lcom/unity3d/ads/adplayer/AndroidShowOptions;", "showOptions", "<init>", "(Ljava/lang/String;Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/FocusRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Landroid/content/Context;Lcom/unity3d/ads/core/data/repository/OrientationRepository;Lcom/unity3d/ads/adplayer/AndroidShowOptions;)V", "", "taskRemoved", "attemptDisplayRecovery", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "maxBackgroundAgeMs", "()J", "reason", "", "fail", "(Ljava/lang/String;)V", "providedContext", "", "intentFlags", "Landroid/content/Intent;", "getIntent", "(Landroid/content/Context;I)Landroid/content/Intent;", "startContext", "Lkotlin/Result;", "launchDisplay-IoAF18A", "(Landroid/content/Context;)Ljava/lang/Object;", "launchDisplay", "Lws1;", Keys.WebAuth.QUERY_SCOPE, "start", "(Lws1;)V", "sdkAlreadyDestroyed", "handleExternalDestroy", "stop", "()V", "Ljava/lang/String;", "Lcom/unity3d/ads/core/data/model/AdObject;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/ads/core/data/repository/FocusRepository;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Landroid/content/Context;", "Lcom/unity3d/ads/core/data/repository/OrientationRepository;", "Lcom/unity3d/ads/adplayer/AndroidShowOptions;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "incidentInProgress", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicLong;", "displayHiddenAtMs", "Ljava/util/concurrent/atomic/AtomicLong;", "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DisplayRecoverer {
    public static final long DEFAULT_MAX_BACKGROUND_AGE_MS = 30000;

    @NotNull
    public static final String EXTRA_RECOVERY_REATTACH = "isRecoveryReattach";
    private static final long RECOVERY_TIMEOUT_MS = 5000;

    @Nullable
    private final AdObject adObject;

    @NotNull
    private final Context context;

    @NotNull
    private final AtomicLong displayHiddenAtMs;

    @NotNull
    private final FocusRepository focusRepository;

    @NotNull
    private final AtomicBoolean incidentInProgress;

    @NotNull
    private final String opportunityId;

    @NotNull
    private final OrientationRepository orientationRepository;

    @NotNull
    private final SendDiagnosticEvent sendDiagnosticEvent;

    @NotNull
    private final SessionRepository sessionRepository;

    @NotNull
    private final AndroidShowOptions showOptions;

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.adplayer.DisplayRecoverer", f = "DisplayRecoverer.kt", i = {}, l = {151, 172}, m = "attemptDisplayRecovery", n = {}, s = {})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DisplayRecoverer.this.attemptDisplayRecovery(false, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$handleExternalDestroy$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.adplayer.DisplayRecoverer", f = "DisplayRecoverer.kt", i = {}, l = {113}, m = "handleExternalDestroy", n = {}, s = {})
    public static final class C28871 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C28871(Continuation<? super C28871> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DisplayRecoverer.this.handleExternalDestroy(false, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "message", "Lcom/unity3d/ads/adplayer/DisplayMessage$VisibilityChanged;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.adplayer.DisplayRecoverer$start$2", f = "DisplayRecoverer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<DisplayMessage.VisibilityChanged, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = DisplayRecoverer.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(DisplayMessage.VisibilityChanged visibilityChanged, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(visibilityChanged, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            boolean isVisible = ((DisplayMessage.VisibilityChanged) this.L$0).getIsVisible();
            DisplayRecoverer displayRecoverer = DisplayRecoverer.this;
            if (isVisible) {
                displayRecoverer.displayHiddenAtMs.set(0L);
            } else {
                Boxing.boxBoolean(displayRecoverer.displayHiddenAtMs.compareAndSet(0L, SystemClock.elapsedRealtime()));
            }
            return Unit.a;
        }
    }

    public DisplayRecoverer(@NotNull String str, @Nullable AdObject adObject, @NotNull SessionRepository sessionRepository, @NotNull FocusRepository focusRepository, @NotNull SendDiagnosticEvent sendDiagnosticEvent, @NotNull Context context, @NotNull OrientationRepository orientationRepository, @NotNull AndroidShowOptions androidShowOptions) {
        str.getClass();
        sessionRepository.getClass();
        focusRepository.getClass();
        sendDiagnosticEvent.getClass();
        context.getClass();
        orientationRepository.getClass();
        androidShowOptions.getClass();
        this.opportunityId = str;
        this.adObject = adObject;
        this.sessionRepository = sessionRepository;
        this.focusRepository = focusRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.context = context;
        this.orientationRepository = orientationRepository;
        this.showOptions = androidShowOptions;
        this.incidentInProgress = new AtomicBoolean(false);
        this.displayHiddenAtMs = new AtomicLong(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e6, code lost:
    
        if (r1 == r3) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object attemptDisplayRecovery(boolean r23, kotlin.coroutines.Continuation<? super java.lang.Boolean> r24) {
        /*
            Method dump skipped, instruction units count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.DisplayRecoverer.attemptDisplayRecovery(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void fail(String reason) {
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_display_recovery_failure", (Double) null, qub.n("reason", reason), (Map) null, this.adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 234, (Object) null);
    }

    private final Intent getIntent(Context providedContext, int intentFlags) {
        Intent intent = new Intent(providedContext, (Class<?>) FullScreenWebViewDisplay.class);
        intent.putExtra("opportunityId", this.opportunityId);
        Map<String, Object> unityAdsShowOptions = this.showOptions.getUnityAdsShowOptions();
        if (unityAdsShowOptions != null) {
            intent.putExtra("showOptions", new JSONObject(unityAdsShowOptions).toString());
        }
        intent.addFlags(intentFlags);
        intent.putExtra(TJAdUnitConstants.String.ORIENTATION, ((Number) this.orientationRepository.getResumedActivityOrientation().getValue()).intValue());
        intent.putExtra(EXTRA_RECOVERY_REATTACH, true);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: launchDisplay-IoAF18A, reason: not valid java name */
    public final Object m502launchDisplayIoAF18A(Context startContext) {
        Object objH;
        Object objH2;
        Integer numValueOf = Integer.valueOf(this.sessionRepository.getNativeConfiguration().getOverwriteIntentFlagActivity());
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 268500992;
        try {
            px8 px8Var = Result.Companion;
            startContext.startActivity(getIntent(startContext, iIntValue));
            objH = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl == null) {
            return objH;
        }
        try {
            if (iIntValue == 268500992) {
                throw thM809exceptionOrNullimpl;
            }
            startContext.startActivity(getIntent(startContext, 268500992));
            objH2 = Result.m806constructorimpl(Unit.a);
            return objH2;
        } catch (Throwable th2) {
            px8 px8Var3 = Result.Companion;
            objH2 = y02.h(th2);
        }
    }

    private final long maxBackgroundAgeMs() {
        Integer numValueOf = Integer.valueOf(this.sessionRepository.getFeatureFlags().getRecoverFullscreenDisplayMaxBackgroundAgeMs());
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 30000L;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007a  */
    /* JADX WARN: Code duplicated, block: B:31:0x007d A[Catch: all -> 0x002e, CancellationException -> 0x009f, TryCatch #2 {CancellationException -> 0x009f, all -> 0x002e, blocks: (B:11:0x002a, B:26:0x0071, B:31:0x007d, B:32:0x0084, B:21:0x0047, B:23:0x0068), top: B:41:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x009d  */
    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Nullable
    public final Object handleExternalDestroy(boolean z, @NotNull Continuation<? super Boolean> continuation) {
        C28871 c28871;
        Object objH;
        Boolean boolBoxBoolean;
        if (continuation instanceof C28871) {
            c28871 = (C28871) continuation;
            int i2 = c28871.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c28871.label = i2 - Integer.MIN_VALUE;
            } else {
                c28871 = new C28871(continuation);
            }
        } else {
            c28871 = new C28871(continuation);
        }
        Object objAttemptDisplayRecovery = c28871.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c28871.label;
        boolean z2 = true;
        try {
            if (i3 == 0) {
                b.b(objAttemptDisplayRecovery);
                if (!this.incidentInProgress.compareAndSet(false, true)) {
                    return Boxing.boxBoolean(true);
                }
                px8 px8Var = Result.Companion;
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_display_external_destroy", (Double) null, (Map) null, (Map) null, this.adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 238, (Object) null);
                boolean zConsumeTaskRemoved = AdTaskRemovalDetectionService.INSTANCE.consumeTaskRemoved();
                if (z) {
                    z2 = false;
                } else {
                    c28871.label = 1;
                    objAttemptDisplayRecovery = attemptDisplayRecovery(zConsumeTaskRemoved, c28871);
                    if (objAttemptDisplayRecovery == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                if (z2) {
                    this.incidentInProgress.set(false);
                }
                objH = Result.m806constructorimpl(Boxing.boxBoolean(z2));
                boolBoxBoolean = Boxing.boxBoolean(false);
                if (Result.m812isFailureimpl(objH)) {
                    return boolBoxBoolean;
                }
                return objH;
            }
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(objAttemptDisplayRecovery);
            if (!((Boolean) objAttemptDisplayRecovery).booleanValue()) {
                z2 = false;
            }
            if (z2) {
                this.incidentInProgress.set(false);
            }
            objH = Result.m806constructorimpl(Boxing.boxBoolean(z2));
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        boolBoxBoolean = Boxing.boxBoolean(false);
        if (Result.m812isFailureimpl(objH)) {
            return boolBoxBoolean;
        }
        return objH;
    }

    public final void start(@NotNull ws1 scope) {
        scope.getClass();
        final wr6 displayMessages = AndroidFullscreenWebViewAdPlayer.INSTANCE.getDisplayMessages();
        final gr3 gr3Var = new gr3() { // from class: com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filterIsInstance$1

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements ir3 {
                final /* synthetic */ ir3 $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filterIsInstance$1$2", f = "DisplayRecoverer.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ir3 ir3Var) {
                    this.$this_unsafeFlow = ir3Var;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // defpackage.ir3
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i2 = anonymousClass1.label;
                        if ((i2 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i2 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                    int i3 = anonymousClass1.label;
                    if (i3 == 0) {
                        b.b(obj2);
                        ir3 ir3Var = this.$this_unsafeFlow;
                        if (obj instanceof DisplayMessage.VisibilityChanged) {
                            anonymousClass1.label = 1;
                            if (ir3Var.emit(obj, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i3 != 1) {
                            j2b.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        b.b(obj2);
                    }
                    return Unit.a;
                }
            }

            @Override // defpackage.gr3
            public Object collect(ir3 ir3Var, Continuation continuation) {
                Object objCollect = displayMessages.collect(new AnonymousClass2(ir3Var), continuation);
                return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        };
        e.o(new bs3(new gr3() { // from class: com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filter$1

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements ir3 {
                final /* synthetic */ ir3 $this_unsafeFlow;
                final /* synthetic */ DisplayRecoverer this$0;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filter$1$2", f = "DisplayRecoverer.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(ir3 ir3Var, DisplayRecoverer displayRecoverer) {
                    this.$this_unsafeFlow = ir3Var;
                    this.this$0 = displayRecoverer;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // defpackage.ir3
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i2 = anonymousClass1.label;
                        if ((i2 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i2 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                    int i3 = anonymousClass1.label;
                    if (i3 == 0) {
                        b.b(obj2);
                        ir3 ir3Var = this.$this_unsafeFlow;
                        if (Intrinsics.b(((DisplayMessage.VisibilityChanged) obj).getOpportunityId(), this.this$0.opportunityId)) {
                            anonymousClass1.label = 1;
                            if (ir3Var.emit(obj, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i3 != 1) {
                            j2b.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        b.b(obj2);
                    }
                    return Unit.a;
                }
            }

            @Override // defpackage.gr3
            public Object collect(ir3 ir3Var, Continuation continuation) {
                Object objCollect = gr3Var.collect(new AnonymousClass2(ir3Var, this), continuation);
                return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        }, new AnonymousClass2(null), 1), scope);
    }

    public final void stop() {
        AdTaskRemovalDetectionService.INSTANCE.stop(this.context);
    }
}
