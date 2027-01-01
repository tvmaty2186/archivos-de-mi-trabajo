package com.unity3d.ads.adplayer;

import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.unity3d.ads.adplayer.WebViewAdPlayer;
import com.unity3d.ads.adplayer.model.LoadEvent;
import com.unity3d.ads.adplayer.model.OnActivityDestroyedEvent;
import com.unity3d.ads.adplayer.model.OnAllowedPiiChangeEvent;
import com.unity3d.ads.adplayer.model.OnBroadcastEvent;
import com.unity3d.ads.adplayer.model.OnFocusChangeEvent;
import com.unity3d.ads.adplayer.model.OnMuteChangeEvent;
import com.unity3d.ads.adplayer.model.OnOfferwallEvent;
import com.unity3d.ads.adplayer.model.OnPrivacyFsmChangeEvent;
import com.unity3d.ads.adplayer.model.OnUserConsentChangeEvent;
import com.unity3d.ads.adplayer.model.OnVisibilityChangeEvent;
import com.unity3d.ads.adplayer.model.OnVolumeChangeEvent;
import com.unity3d.ads.adplayer.model.ShowStatus;
import com.unity3d.ads.adplayer.model.WebViewEvent;
import com.unity3d.ads.core.data.model.OfferwallShowEvent;
import com.unity3d.ads.core.data.model.ShowEvent;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.services.ads.offerwall.OfferwallEvent;
import com.unity3d.services.core.device.Storage;
import com.unity3d.services.core.device.StorageEventInfo;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.abc;
import defpackage.as6;
import defpackage.bs3;
import defpackage.cqb;
import defpackage.ehb;
import defpackage.eqb;
import defpackage.gr3;
import defpackage.gx8;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ns1;
import defpackage.oz;
import defpackage.rj9;
import defpackage.sc;
import defpackage.sl4;
import defpackage.ss1;
import defpackage.wr6;
import defpackage.ws1;
import defpackage.x7c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.c;
import kotlinx.coroutines.flow.a0;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J(\u0010\u0017\u001a\u00020\u00162\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0012H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010!\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001fH\u0096@¢\u0006\u0004\b!\u0010\"J\u0018\u0010$\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u001fH\u0096@¢\u0006\u0004\b$\u0010\"J\u0018\u0010&\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u001fH\u0096@¢\u0006\u0004\b&\u0010\"J\u0010\u0010'\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b'\u0010(J\u0018\u0010+\u001a\u00020\u00162\u0006\u0010*\u001a\u00020)H\u0096@¢\u0006\u0004\b+\u0010,J\u0018\u0010/\u001a\u00020\u00162\u0006\u0010.\u001a\u00020-H\u0096@¢\u0006\u0004\b/\u00100J\u0018\u00101\u001a\u00020\u00162\u0006\u0010.\u001a\u00020-H\u0096@¢\u0006\u0004\b1\u00100J\u0018\u00102\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b2\u00103J\u0018\u00104\u001a\u00020\u00162\u0006\u0010.\u001a\u00020-H\u0096@¢\u0006\u0004\b4\u00100J\u001e\u00108\u001a\u00020\u00162\f\u00107\u001a\b\u0012\u0004\u0012\u00020605H\u0082@¢\u0006\u0004\b8\u00109R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010;R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010<R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010=R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010>R\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u001f0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u001f0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010DR \u0010H\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u00160F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010J\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR \u0010P\u001a\b\u0012\u0004\u0012\u00020O0N8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR \u0010V\u001a\b\u0012\u0004\u0012\u00020U0T8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR \u0010[\u001a\b\u0012\u0004\u0012\u00020Z0N8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b[\u0010Q\u001a\u0004\b\\\u0010SR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00130N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010Q¨\u0006^"}, d2 = {"Lcom/unity3d/ads/adplayer/WebViewAdPlayer;", "Lcom/unity3d/ads/adplayer/AdPlayer;", "Lcom/unity3d/ads/adplayer/WebViewBridge;", "bridge", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lns1;", "dispatcher", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Lcom/unity3d/ads/adplayer/WebViewContainer;", "webViewContainer", "Lws1;", "adPlayerScope", "<init>", "(Lcom/unity3d/ads/adplayer/WebViewBridge;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lns1;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/adplayer/WebViewContainer;Lws1;)V", "", "", "", "unityAdsShowOptions", "", "requestShow", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatchShowCompleted", "()V", "Lcom/unity3d/services/ads/offerwall/OfferwallEvent;", NotificationCompat.CATEGORY_EVENT, "sendOfferwallEvent", "(Lcom/unity3d/services/ads/offerwall/OfferwallEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isMuted", "sendMuteChange", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isVisible", "sendVisibilityChange", "isFocused", "sendFocusChange", "sendActivityDestroyed", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "volume", "sendVolumeChange", "(DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "value", "sendUserConsentChange", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendPrivacyFsmChange", "onBroadcastEvent", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onAllowedPiiChange", "Lkotlin/Function0;", "Lcom/unity3d/ads/adplayer/model/WebViewEvent;", "getEvent", "sendEvent", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/unity3d/ads/adplayer/WebViewBridge;", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lns1;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Lcom/unity3d/ads/adplayer/WebViewContainer;", "getWebViewContainer", "()Lcom/unity3d/ads/adplayer/WebViewContainer;", "Las6;", "isCompletedManually", "Las6;", "shouldTriggerShowEventStarted", "Lkotlin/Function1;", "Lcom/unity3d/services/core/device/StorageEventInfo;", "storageEventCallback", "Lkotlin/jvm/functions/Function1;", Keys.WebAuth.QUERY_SCOPE, "Lws1;", "getScope", "()Lws1;", "Lgr3;", "Lcom/unity3d/ads/core/data/model/OfferwallShowEvent$Show;", "onOfferwallEvent", "Lgr3;", "getOnOfferwallEvent", "()Lgr3;", "Lrj9;", "Lcom/unity3d/ads/core/data/model/ShowEvent;", "onShowEvent", "Lrj9;", "getOnShowEvent", "()Lrj9;", "Lcom/unity3d/ads/adplayer/model/LoadEvent;", "onLoadEvent", "getOnLoadEvent", "onBroadcastEvents", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebViewAdPlayer implements AdPlayer {

    @NotNull
    private final WebViewBridge bridge;

    @NotNull
    private final DeviceInfoRepository deviceInfoRepository;

    @NotNull
    private final ns1 dispatcher;

    @NotNull
    private final as6 isCompletedManually;

    @NotNull
    private final gr3 onBroadcastEvents;

    @NotNull
    private final gr3 onLoadEvent;

    @NotNull
    private final gr3 onOfferwallEvent;

    @NotNull
    private final rj9 onShowEvent;

    @NotNull
    private final ws1 scope;

    @NotNull
    private final SendDiagnosticEvent sendDiagnosticEvent;

    @NotNull
    private final SessionRepository sessionRepository;

    @NotNull
    private final as6 shouldTriggerShowEventStarted;

    @NotNull
    private final Function1<StorageEventInfo, Unit> storageEventCallback;

    @NotNull
    private final WebViewContainer webViewContainer;

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$requestShow$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.adplayer.WebViewAdPlayer", f = "WebViewAdPlayer.kt", i = {0, 0, 1, 1}, l = {192, 193, 208}, m = "requestShow", n = {"unityAdsShowOptions", "it", "unityAdsShowOptions", "it"}, s = {"L$0", "L$2", "L$0", "L$2"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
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
            return WebViewAdPlayer.this.requestShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$sendEvent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.adplayer.WebViewAdPlayer", f = "WebViewAdPlayer.kt", i = {0}, l = {Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, 234}, m = "sendEvent", n = {"getEvent"}, s = {"L$0"})
    public static final class C28951 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C28951(Continuation<? super C28951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebViewAdPlayer.this.sendEvent(null, this);
        }
    }

    public WebViewAdPlayer(@NotNull WebViewBridge webViewBridge, @NotNull DeviceInfoRepository deviceInfoRepository, @NotNull SessionRepository sessionRepository, @NotNull ns1 ns1Var, @NotNull SendDiagnosticEvent sendDiagnosticEvent, @NotNull WebViewContainer webViewContainer, @NotNull ws1 ws1Var) {
        webViewBridge.getClass();
        deviceInfoRepository.getClass();
        sessionRepository.getClass();
        ns1Var.getClass();
        sendDiagnosticEvent.getClass();
        webViewContainer.getClass();
        ws1Var.getClass();
        this.bridge = webViewBridge;
        this.deviceInfoRepository = deviceInfoRepository;
        this.sessionRepository = sessionRepository;
        this.dispatcher = ns1Var;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.webViewContainer = webViewContainer;
        Boolean bool = Boolean.FALSE;
        f0 f0VarD = abc.d(bool);
        this.isCompletedManually = f0VarD;
        final f0 f0VarD2 = abc.d(bool);
        this.shouldTriggerShowEventStarted = f0VarD2;
        final int i2 = 1;
        Function1<StorageEventInfo, Unit> function1 = new Function1(this) { // from class: dqb
            public final /* synthetic */ WebViewAdPlayer b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = i2;
                WebViewAdPlayer webViewAdPlayer = this.b;
                switch (i3) {
                    case 0:
                        return WebViewAdPlayer._init_$lambda$11(webViewAdPlayer, (Throwable) obj);
                    default:
                        return WebViewAdPlayer.storageEventCallback$lambda$0(webViewAdPlayer, (StorageEventInfo) obj);
                }
            }
        };
        this.storageEventCallback = function1;
        this.scope = abc.G(abc.G(ws1Var, ns1Var), new ss1("WebViewAdPlayer"));
        final rj9 onInvocation = webViewBridge.getOnInvocation();
        final gr3 gr3Var = new gr3() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$1

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements ir3 {
                final /* synthetic */ ir3 $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$1$2", f = "WebViewAdPlayer.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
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
                        if (oz.u(new String[]{ExposedFunctionLocation.SHOW_OFFERWALL_AD}, ((Invocation) obj).getLocation())) {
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
                Object objCollect = onInvocation.collect(new AnonymousClass2(ir3Var), continuation);
                return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        };
        this.onOfferwallEvent = new gr3() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$1

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements ir3 {
                final /* synthetic */ ir3 $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$1$2", f = "WebViewAdPlayer.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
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
                        Invocation invocation = (Invocation) obj;
                        if (!Intrinsics.b(invocation.getLocation(), ExposedFunctionLocation.SHOW_OFFERWALL_AD)) {
                            gx8.g(invocation.getLocation(), "Unexpected location: ");
                            return null;
                        }
                        OfferwallShowEvent.Show show = OfferwallShowEvent.Show.INSTANCE;
                        anonymousClass1.label = 1;
                        if (ir3Var.emit(show, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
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
                Object objCollect = gr3Var.collect(new AnonymousClass2(ir3Var), continuation);
                return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        };
        final rj9 onInvocation2 = webViewBridge.getOnInvocation();
        final gr3 gr3Var2 = new gr3() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$2

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements ir3 {
                final /* synthetic */ ir3 $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$2$2", f = "WebViewAdPlayer.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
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
                        if (oz.u(WebViewAdPlayerKt.SHOW_EVENTS, ((Invocation) obj).getLocation())) {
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
                Object objCollect = onInvocation2.collect(new AnonymousClass2(ir3Var), continuation);
                return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        };
        a0 a0Var = new a0(new gr3() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$2

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements ir3 {
                final /* synthetic */ ir3 $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$2$2", f = "WebViewAdPlayer.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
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

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code duplicated, block: B:51:0x00ed A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // defpackage.ir3
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    Object completed;
                    ShowStatus showStatus;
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
                        Invocation invocation = (Invocation) obj;
                        String location = invocation.getLocation();
                        switch (location) {
                            case "com.unity3d.services.ads.api.AdViewer.cancelShowTimeout":
                                completed = ShowEvent.CancelTimeout.INSTANCE;
                                anonymousClass1.label = 1;
                                if (ir3Var.emit(completed, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            case "com.unity3d.services.ads.api.AdViewer.completed":
                                Object objX = oz.x(invocation.getParameters());
                                String str = objX instanceof String ? (String) objX : null;
                                if (Intrinsics.b(str, "COMPLETED")) {
                                    showStatus = ShowStatus.COMPLETED;
                                } else {
                                    showStatus = Intrinsics.b(str, "SKIPPED") ? ShowStatus.SKIPPED : ShowStatus.ERROR;
                                }
                                completed = new ShowEvent.Completed(showStatus, null, null, 6, null);
                                anonymousClass1.label = 1;
                                if (ir3Var.emit(completed, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            case "com.unity3d.services.ads.api.AdViewer.leftApplication":
                                completed = ShowEvent.LeftApplication.INSTANCE;
                                anonymousClass1.label = 1;
                                if (ir3Var.emit(completed, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            case "com.unity3d.services.ads.api.AdViewer.clicked":
                                completed = ShowEvent.Clicked.INSTANCE;
                                anonymousClass1.label = 1;
                                if (ir3Var.emit(completed, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            case "com.unity3d.services.ads.api.AdViewer.receivedReward":
                                completed = ShowEvent.ReceivedReward.INSTANCE;
                                anonymousClass1.label = 1;
                                if (ir3Var.emit(completed, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            case "com.unity3d.services.ads.api.AdViewer.started":
                                completed = ShowEvent.Started.INSTANCE;
                                anonymousClass1.label = 1;
                                if (ir3Var.emit(completed, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            case "com.unity3d.services.ads.api.AdViewer.failed":
                                Object objX2 = oz.x(invocation.getParameters());
                                objX2.getClass();
                                JSONObject jSONObject = (JSONObject) objX2;
                                int iOptInt = jSONObject.optInt("code");
                                String strOptString = jSONObject.optString("message");
                                strOptString.getClass();
                                completed = new ShowEvent.Error(strOptString, iOptInt, "adviewer");
                                anonymousClass1.label = 1;
                                if (ir3Var.emit(completed, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            default:
                                if (location.equals(ExposedFunctionLocation.CANCEL_SHOW_TIMEOUT)) {
                                    completed = ShowEvent.CancelTimeout.INSTANCE;
                                    anonymousClass1.label = 1;
                                    if (ir3Var.emit(completed, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                                x7c.j(invocation.getLocation(), "Unexpected location: ");
                                return null;
                        }
                    }
                    if (i3 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    b.b(obj2);
                    return Unit.a;
                }
            }

            @Override // defpackage.gr3
            public Object collect(ir3 ir3Var, Continuation continuation) {
                Object objCollect = gr3Var2.collect(new AnonymousClass2(ir3Var), continuation);
                return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        }, f0VarD, new WebViewAdPlayer$onShowEvent$3(null));
        final gr3 gr3Var3 = new gr3() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$3

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements ir3 {
                final /* synthetic */ ir3 $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$3$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$3$2", f = "WebViewAdPlayer.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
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
                        if (((Boolean) obj).booleanValue()) {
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
                Object objCollect = f0VarD2.collect(new AnonymousClass2(ir3Var), continuation);
                return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        };
        final int i3 = 0;
        this.onShowEvent = e.s(10, getScope(), e.q(a0Var, new gr3() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$3

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements ir3 {
                final /* synthetic */ ir3 $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$3$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$3$2", f = "WebViewAdPlayer.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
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
                        ((Boolean) obj).getClass();
                        ShowEvent.Started started = ShowEvent.Started.INSTANCE;
                        anonymousClass1.label = 1;
                        if (ir3Var.emit(started, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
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
                Object objCollect = gr3Var3.collect(new AnonymousClass2(ir3Var), continuation);
                return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        }));
        final rj9 onInvocation3 = webViewBridge.getOnInvocation();
        final gr3 gr3Var4 = new gr3() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$4

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements ir3 {
                final /* synthetic */ ir3 $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$4$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$4$2", f = "WebViewAdPlayer.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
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
                        if (oz.u(WebViewAdPlayerKt.LOAD_EVENTS, ((Invocation) obj).getLocation())) {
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
                Object objCollect = onInvocation3.collect(new AnonymousClass2(ir3Var), continuation);
                return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        };
        this.onLoadEvent = new o(e.s(1, getScope(), new gr3() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$4

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements ir3 {
                final /* synthetic */ ir3 $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$4$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$4$2", f = "WebViewAdPlayer.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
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
                    Object error;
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
                        Invocation invocation = (Invocation) obj;
                        if (Intrinsics.b(invocation.getLocation(), ExposedFunctionLocation.LOAD_ERROR)) {
                            Object objX = oz.x(invocation.getParameters());
                            objX.getClass();
                            JSONObject jSONObject = (JSONObject) objX;
                            int iOptInt = jSONObject.optInt("code");
                            String strOptString = jSONObject.optString("message");
                            strOptString.getClass();
                            error = new LoadEvent.Error(strOptString, iOptInt);
                        } else {
                            error = LoadEvent.Completed.INSTANCE;
                        }
                        anonymousClass1.label = 1;
                        if (ir3Var.emit(error, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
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
                Object objCollect = gr3Var4.collect(new AnonymousClass2(ir3Var), continuation);
                return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        }));
        final rj9 onInvocation4 = webViewBridge.getOnInvocation();
        final gr3 gr3Var5 = new gr3() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$5

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements ir3 {
                final /* synthetic */ ir3 $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$5$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$filter$5$2", f = "WebViewAdPlayer.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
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
                        if (Intrinsics.b(((Invocation) obj).getLocation(), ExposedFunctionLocation.BROADCAST_EVENT)) {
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
                Object objCollect = onInvocation4.collect(new AnonymousClass2(ir3Var), continuation);
                return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        };
        gr3 gr3Var6 = new gr3() { // from class: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$5

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements ir3 {
                final /* synthetic */ ir3 $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$5$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.unity3d.ads.adplayer.WebViewAdPlayer$special$$inlined$map$5$2", f = "WebViewAdPlayer.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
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
                        String string = oz.x(((Invocation) obj).getParameters()).toString();
                        anonymousClass1.label = 1;
                        if (ir3Var.emit(string, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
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
                Object objCollect = gr3Var5.collect(new AnonymousClass2(ir3Var), continuation);
                return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        };
        this.onBroadcastEvents = gr3Var6;
        Storage.INSTANCE.addStorageEventCallback(function1);
        c.f(ws1Var.getE()).r(new Function1(this) { // from class: dqb
            public final /* synthetic */ WebViewAdPlayer b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                WebViewAdPlayer webViewAdPlayer = this.b;
                switch (i4) {
                    case 0:
                        return WebViewAdPlayer._init_$lambda$11(webViewAdPlayer, (Throwable) obj);
                    default:
                        return WebViewAdPlayer.storageEventCallback$lambda$0(webViewAdPlayer, (StorageEventInfo) obj);
                }
            }
        });
        AdPlayer.Companion companion = AdPlayer.INSTANCE;
        e.o(new bs3(gr3Var6, new AnonymousClass2(companion.getBroadcastEventChannel()), i2), getScope());
        e.o(new bs3(companion.getBroadcastEventChannel(), new AnonymousClass3(this), i2), getScope());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$11(WebViewAdPlayer webViewAdPlayer, Throwable th) {
        Storage.INSTANCE.removeStorageEventCallback(webViewAdPlayer.storageEventCallback);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebViewEvent onAllowedPiiChange$lambda$24(byte[] bArr) {
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        strEncodeToString.getClass();
        return new OnAllowedPiiChangeEvent(strEncodeToString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebViewEvent onBroadcastEvent$lambda$23(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("eventType");
        String strOptString = jSONObject.optString("data");
        string.getClass();
        return new OnBroadcastEvent(string, strOptString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebViewEvent sendActivityDestroyed$lambda$19() {
        return new OnActivityDestroyedEvent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ac, code lost:
    
        if (r0.sendEvent(r1, r2) == r3) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object sendEvent(kotlin.jvm.functions.Function0<? extends com.unity3d.ads.adplayer.model.WebViewEvent> r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            r19 = this;
            r0 = r19
            r1 = r21
            boolean r2 = r1 instanceof com.unity3d.ads.adplayer.WebViewAdPlayer.C28951
            if (r2 == 0) goto L17
            r2 = r1
            com.unity3d.ads.adplayer.WebViewAdPlayer$sendEvent$1 r2 = (com.unity3d.ads.adplayer.WebViewAdPlayer.C28951) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.unity3d.ads.adplayer.WebViewAdPlayer$sendEvent$1 r2 = new com.unity3d.ads.adplayer.WebViewAdPlayer$sendEvent$1
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.result
            java.lang.Object r3 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r4 = r2.label
            r5 = 0
            r6 = 2
            r7 = 1
            if (r4 == 0) goto L40
            if (r4 == r7) goto L38
            if (r4 != r6) goto L32
            kotlin.b.b(r1)
            goto Laf
        L32:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r0)
            return r5
        L38:
            java.lang.Object r4 = r2.L$0
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            kotlin.b.b(r1)
            goto L54
        L40:
            kotlin.b.b(r1)
            gr3 r1 = r0.getOnLoadEvent()
            r4 = r20
            r2.L$0 = r4
            r2.label = r7
            java.lang.Object r1 = kotlinx.coroutines.flow.e.t(r1, r2)
            if (r1 != r3) goto L54
            goto Lae
        L54:
            com.unity3d.ads.adplayer.model.LoadEvent r1 = (com.unity3d.ads.adplayer.model.LoadEvent) r1
            boolean r7 = r1 instanceof com.unity3d.ads.adplayer.model.LoadEvent.Error
            if (r7 == 0) goto L9c
            com.unity3d.ads.core.domain.SendDiagnosticEvent r8 = r0.sendDiagnosticEvent
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r2 = "reason"
            java.lang.String r3 = "adviewer"
            r0.<init>(r2, r3)
            com.unity3d.ads.adplayer.model.LoadEvent$Error r1 = (com.unity3d.ads.adplayer.model.LoadEvent.Error) r1
            java.lang.String r2 = r1.getMessage()
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "reason_debug"
            r3.<init>(r4, r2)
            int r1 = r1.getErrorCode()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r4 = "reason_code"
            r2.<init>(r4, r1)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r0, r3, r2}
            java.util.Map r11 = kotlin.collections.b.h(r0)
            r17 = 250(0xfa, float:3.5E-43)
            r18 = 0
            java.lang.String r9 = "bridge_send_event_failed"
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            com.unity3d.ads.core.domain.SendDiagnosticEvent.DefaultImpls.invoke$default(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        L9c:
            java.lang.Object r1 = r4.invoke()
            com.unity3d.ads.adplayer.model.WebViewEvent r1 = (com.unity3d.ads.adplayer.model.WebViewEvent) r1
            com.unity3d.ads.adplayer.WebViewBridge r0 = r0.bridge
            r2.L$0 = r5
            r2.label = r6
            java.lang.Object r0 = r0.sendEvent(r1, r2)
            if (r0 != r3) goto Laf
        Lae:
            return r3
        Laf:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.WebViewAdPlayer.sendEvent(kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebViewEvent sendFocusChange$lambda$18(boolean z) {
        return new OnFocusChangeEvent(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebViewEvent sendMuteChange$lambda$16(boolean z) {
        return new OnMuteChangeEvent(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebViewEvent sendOfferwallEvent$lambda$15(OfferwallEvent offerwallEvent) {
        return new OnOfferwallEvent(offerwallEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebViewEvent sendPrivacyFsmChange$lambda$22(byte[] bArr) {
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        strEncodeToString.getClass();
        return new OnPrivacyFsmChangeEvent(strEncodeToString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebViewEvent sendUserConsentChange$lambda$21(byte[] bArr) {
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        strEncodeToString.getClass();
        return new OnUserConsentChangeEvent(strEncodeToString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebViewEvent sendVisibilityChange$lambda$17(boolean z) {
        return new OnVisibilityChangeEvent(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebViewEvent sendVolumeChange$lambda$20(double d) {
        return new OnVolumeChangeEvent(d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit storageEventCallback$lambda$0(WebViewAdPlayer webViewAdPlayer, StorageEventInfo storageEventInfo) {
        storageEventInfo.getClass();
        ki1.C(webViewAdPlayer.getScope(), null, null, new WebViewAdPlayer$storageEventCallback$1$1(webViewAdPlayer, storageEventInfo, null), 3);
        return Unit.a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @Nullable
    public Object destroy(@NotNull Continuation<? super Unit> continuation) {
        return AdPlayer.DefaultImpls.destroy(this, continuation);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public void dispatchShowCompleted() {
        as6 as6Var = this.isCompletedManually;
        Boolean bool = Boolean.TRUE;
        f0 f0Var = (f0) as6Var;
        f0Var.getClass();
        f0Var.k(null, bool);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @NotNull
    public gr3 getOnLoadEvent() {
        return this.onLoadEvent;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @NotNull
    public gr3 getOnOfferwallEvent() {
        return this.onOfferwallEvent;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @NotNull
    public ws1 getScope() {
        return this.scope;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @NotNull
    public WebViewContainer getWebViewContainer() {
        return this.webViewContainer;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @Nullable
    public Object onAllowedPiiChange(@NotNull byte[] bArr, @NotNull Continuation<? super Unit> continuation) {
        Object objSendEvent = sendEvent(new cqb(bArr, 2), continuation);
        return objSendEvent == m55.getCOROUTINE_SUSPENDED() ? objSendEvent : Unit.a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @Nullable
    public Object onBroadcastEvent(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        Object objSendEvent = sendEvent(new sc(str, 4), continuation);
        return objSendEvent == m55.getCOROUTINE_SUSPENDED() ? objSendEvent : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x012e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0141  */
    /* JADX WARN: Code duplicated, block: B:45:0x0165  */
    /* JADX WARN: Code duplicated, block: B:52:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0189, code lost:
    
        if (r12.bridge.request("webview", "show", new java.lang.Object[]{r8}, r0) == r1) goto L48;
     */
    @Override // com.unity3d.ads.adplayer.AdPlayer
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object requestShow(@org.jetbrains.annotations.Nullable java.util.Map<java.lang.String, ? extends java.lang.Object> r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r14) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 399
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.WebViewAdPlayer.requestShow(java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @Nullable
    public Object sendActivityDestroyed(@NotNull Continuation<? super Unit> continuation) {
        Object objSendEvent = sendEvent(new ehb(20), continuation);
        return objSendEvent == m55.getCOROUTINE_SUSPENDED() ? objSendEvent : Unit.a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @Nullable
    public Object sendFocusChange(boolean z, @NotNull Continuation<? super Unit> continuation) {
        Object objSendEvent = sendEvent(new sl4(z, 2), continuation);
        return objSendEvent == m55.getCOROUTINE_SUSPENDED() ? objSendEvent : Unit.a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @Nullable
    public Object sendMuteChange(boolean z, @NotNull Continuation<? super Unit> continuation) {
        Object objSendEvent = sendEvent(new sl4(z, 4), continuation);
        return objSendEvent == m55.getCOROUTINE_SUSPENDED() ? objSendEvent : Unit.a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @Nullable
    public Object sendOfferwallEvent(@NotNull OfferwallEvent offerwallEvent, @NotNull Continuation<? super Unit> continuation) {
        Object objSendEvent = sendEvent(new eqb(offerwallEvent, 0), continuation);
        return objSendEvent == m55.getCOROUTINE_SUSPENDED() ? objSendEvent : Unit.a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @Nullable
    public Object sendPrivacyFsmChange(@NotNull byte[] bArr, @NotNull Continuation<? super Unit> continuation) {
        Object objSendEvent = sendEvent(new cqb(bArr, 1), continuation);
        return objSendEvent == m55.getCOROUTINE_SUSPENDED() ? objSendEvent : Unit.a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @Nullable
    public Object sendUserConsentChange(@NotNull byte[] bArr, @NotNull Continuation<? super Unit> continuation) {
        Object objSendEvent = sendEvent(new cqb(bArr, 0), continuation);
        return objSendEvent == m55.getCOROUTINE_SUSPENDED() ? objSendEvent : Unit.a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @Nullable
    public Object sendVisibilityChange(boolean z, @NotNull Continuation<? super Unit> continuation) {
        Object objSendEvent = sendEvent(new sl4(z, 3), continuation);
        return objSendEvent == m55.getCOROUTINE_SUSPENDED() ? objSendEvent : Unit.a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @Nullable
    public Object sendVolumeChange(final double d, @NotNull Continuation<? super Unit> continuation) {
        Object objSendEvent = sendEvent(new Function0() { // from class: fqb
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WebViewAdPlayer.sendVolumeChange$lambda$20(d);
            }
        }, continuation);
        return objSendEvent == m55.getCOROUTINE_SUSPENDED() ? objSendEvent : Unit.a;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public void show(@NotNull ShowOptions showOptions) {
        AdPlayer.DefaultImpls.show(this, showOptions);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    @NotNull
    public rj9 getOnShowEvent() {
        return this.onShowEvent;
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function2<String, Continuation<? super Unit>, Object>, SuspendFunction {
        public AnonymousClass2(Object obj) {
            super(2, obj, wr6.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((wr6) this.receiver).emit(str, continuation);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.WebViewAdPlayer$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function2<String, Continuation<? super Unit>, Object>, SuspendFunction {
        public AnonymousClass3(Object obj) {
            super(2, obj, WebViewAdPlayer.class, "onBroadcastEvent", "onBroadcastEvent(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((WebViewAdPlayer) this.receiver).onBroadcastEvent(str, continuation);
        }
    }
}
