package com.unity3d.ads.adplayer;

import androidx.core.app.NotificationCompat;
import com.google.protobuf.ByteString;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.adplayer.model.WebViewEvent;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.JSONArrayExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.abc;
import defpackage.aj1;
import defpackage.as6;
import defpackage.e94;
import defpackage.en8;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.m55;
import defpackage.ns1;
import defpackage.rj9;
import defpackage.ss1;
import defpackage.t76;
import defpackage.u44;
import defpackage.uq1;
import defpackage.wr6;
import defpackage.ws1;
import defpackage.zi1;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.EmptySet;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.b0;
import kotlinx.coroutines.flow.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ \u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ8\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00172\u0016\u0010\u001e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001d0\u001c\"\u0004\u0018\u00010\u001dH\u0082@¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!H\u0096@¢\u0006\u0004\b#\u0010$J:\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u00172\u0012\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001d0\u001c\"\u00020\u001dH\u0096@¢\u0006\u0004\b'\u0010 J'\u0010*\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u0017H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u0017H\u0016¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010/R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00100R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00101R\u0017\u00102\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R8\u0010:\u001a&\u0012\"\u0012 \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0017\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c090807068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00150<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R \u0010@\u001a\b\u0012\u0004\u0012\u00020\u00150?8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR4\u0010G\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020F0E0D8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010L¨\u0006M"}, d2 = {"Lcom/unity3d/ads/adplayer/CommonWebViewBridge;", "Lcom/unity3d/ads/adplayer/WebViewBridge;", "Lns1;", "dispatcher", "Lcom/unity3d/ads/adplayer/WebViewContainer;", "webViewContainer", "Lws1;", "adPlayerScope", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/log/Logger;", "logger", "<init>", "(Lns1;Lcom/unity3d/ads/adplayer/WebViewContainer;Lws1;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/log/Logger;)V", "Lcom/unity3d/ads/adplayer/HandlerType;", "handlerType", "Lorg/json/JSONArray;", TJAdUnitConstants.String.ARGUMENTS, "", "execute", "(Lcom/unity3d/ads/adplayer/HandlerType;Lorg/json/JSONArray;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/unity3d/ads/adplayer/Invocation;", "invocation", "", TJAdUnitConstants.String.CALLBACK_ID, "handleInvocationResult", "(Lcom/unity3d/ads/adplayer/Invocation;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", NotificationCompat.CATEGORY_STATUS, "", "", TJAdUnitConstants.String.BEACON_PARAMS, "respond", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/unity3d/ads/adplayer/model/WebViewEvent;", NotificationCompat.CATEGORY_EVENT, "sendEvent", "(Lcom/unity3d/ads/adplayer/model/WebViewEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "className", TJAdUnitConstants.String.METHOD, "request", "callbackStatus", "rawParameters", "handleCallback", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "message", "handleInvocation", "(Ljava/lang/String;)V", "Lcom/unity3d/ads/adplayer/WebViewContainer;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Lcom/unity3d/ads/core/log/Logger;", Keys.WebAuth.QUERY_SCOPE, "Lws1;", "getScope", "()Lws1;", "Las6;", "", "Lkotlin/Pair;", "Lzi1;", "callbacks", "Las6;", "Lwr6;", "_onInvocation", "Lwr6;", "Lrj9;", "onInvocation", "Lrj9;", "getOnInvocation", "()Lrj9;", "", "Lkotlin/Function0;", "Lcom/unity3d/ads/adplayer/ExposedFunction;", "exposedFunctions", "Ljava/util/Map;", "getExposedFunctions", "()Ljava/util/Map;", "setExposedFunctions", "(Ljava/util/Map;)V", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CommonWebViewBridge implements WebViewBridge {

    @NotNull
    private final wr6 _onInvocation;

    @NotNull
    private final as6 callbacks;

    @NotNull
    private Map<String, ? extends Function0<? extends ExposedFunction>> exposedFunctions;

    @NotNull
    private final Logger logger;

    @NotNull
    private final rj9 onInvocation;

    @NotNull
    private final ws1 scope;

    @NotNull
    private final SendDiagnosticEvent sendDiagnosticEvent;

    @NotNull
    private final WebViewContainer webViewContainer;

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.CommonWebViewBridge$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.adplayer.CommonWebViewBridge$1", f = "CommonWebViewBridge.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommonWebViewBridge.this.new AnonymousClass1(continuation);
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
                WebViewContainer webViewContainer = CommonWebViewBridge.this.webViewContainer;
                CommonWebViewBridge commonWebViewBridge = CommonWebViewBridge.this;
                this.label = 1;
                if (webViewContainer.addJavascriptInterface(commonWebViewBridge, "webviewbridge", this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocation$7, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocation$7", f = "CommonWebViewBridge.kt", i = {0}, l = {Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 134}, m = "invokeSuspend", n = {"invocation"}, s = {"L$0"})
    public static final class AnonymousClass7 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $callback;
        final /* synthetic */ String $location;
        final /* synthetic */ JSONArray $parameters;
        Object L$0;
        int label;
        final /* synthetic */ CommonWebViewBridge this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(String str, JSONArray jSONArray, CommonWebViewBridge commonWebViewBridge, String str2, Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
            this.$location = str;
            this.$parameters = jSONArray;
            this.this$0 = commonWebViewBridge;
            this.$callback = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass7(this.$location, this.$parameters, this.this$0, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass7) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
        
            if (r6.handleInvocationResult(r1, r3, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L21
                if (r1 == r3) goto L19
                if (r1 != r2) goto L12
                kotlin.b.b(r6)
                goto L52
            L12:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r5)
                r5 = 0
                return r5
            L19:
                java.lang.Object r1 = r5.L$0
                com.unity3d.ads.adplayer.Invocation r1 = (com.unity3d.ads.adplayer.Invocation) r1
                kotlin.b.b(r6)
                goto L42
            L21:
                kotlin.b.b(r6)
                com.unity3d.ads.adplayer.Invocation r1 = new com.unity3d.ads.adplayer.Invocation
                java.lang.String r6 = r5.$location
                org.json.JSONArray r4 = r5.$parameters
                java.lang.Object[] r4 = com.unity3d.ads.core.extensions.JSONArrayExtensionsKt.toTypedArray(r4)
                r1.<init>(r6, r4)
                com.unity3d.ads.adplayer.CommonWebViewBridge r6 = r5.this$0
                wr6 r6 = com.unity3d.ads.adplayer.CommonWebViewBridge.access$get_onInvocation$p(r6)
                r5.L$0 = r1
                r5.label = r3
                java.lang.Object r6 = r6.emit(r1, r5)
                if (r6 != r0) goto L42
                goto L51
            L42:
                com.unity3d.ads.adplayer.CommonWebViewBridge r6 = r5.this$0
                java.lang.String r3 = r5.$callback
                r4 = 0
                r5.L$0 = r4
                r5.label = r2
                java.lang.Object r5 = com.unity3d.ads.adplayer.CommonWebViewBridge.access$handleInvocationResult(r6, r1, r3, r5)
                if (r5 != r0) goto L52
            L51:
                return r0
            L52:
                kotlin.Unit r5 = kotlin.Unit.a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.CommonWebViewBridge.AnonymousClass7.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocationResult$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.adplayer.CommonWebViewBridge", f = "CommonWebViewBridge.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 4, 5, 5, 6}, l = {150, 158, 160, 164, 166, 181, 186}, m = "handleInvocationResult", n = {"invocation", TJAdUnitConstants.String.CALLBACK_ID, "invocation", TJAdUnitConstants.String.CALLBACK_ID, "invocation", TJAdUnitConstants.String.CALLBACK_ID, "invocation", TJAdUnitConstants.String.CALLBACK_ID, "invocation", TJAdUnitConstants.String.CALLBACK_ID, "result", "invocation", TJAdUnitConstants.String.CALLBACK_ID, "invocation"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0"})
    public static final class C28851 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C28851(Continuation<? super C28851> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommonWebViewBridge.this.handleInvocationResult(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocationResult$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function2<WebViewEvent, Continuation<? super Unit>, Object>, SuspendFunction {
        public AnonymousClass2(Object obj) {
            super(2, obj, CommonWebViewBridge.class, "sendEvent", "sendEvent(Lcom/unity3d/ads/adplayer/model/WebViewEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WebViewEvent webViewEvent, Continuation<? super Unit> continuation) {
            return ((CommonWebViewBridge) this.receiver).sendEvent(webViewEvent, continuation);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocationResult$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lir3;", "Lcom/unity3d/ads/adplayer/model/WebViewEvent;", "", "e", "", "<anonymous>", "(Lir3;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocationResult$3", f = "CommonWebViewBridge.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements u44 {
        final /* synthetic */ Invocation $invocation;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Invocation invocation, Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
            this.$invocation = invocation;
        }

        @Override // defpackage.u44
        public final Object invoke(ir3 ir3Var, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass3 anonymousClass3 = CommonWebViewBridge.this.new AnonymousClass3(this.$invocation, continuation);
            anonymousClass3.L$0 = th;
            return anonymousClass3.invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            Throwable th = (Throwable) this.L$0;
            CommonWebViewBridge.this.logger.error("Error delivering flow event", th);
            SendDiagnosticEvent sendDiagnosticEvent = CommonWebViewBridge.this.sendDiagnosticEvent;
            String message = th.getMessage();
            if (message == null) {
                message = th.getClass().getSimpleName();
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "native_webview_invocation_error", (Double) null, kotlin.collections.b.h(new Pair("reason_debug", message), new Pair("webview_invocation", this.$invocation.getLocation())), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.CommonWebViewBridge$request$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.adplayer.CommonWebViewBridge", f = "CommonWebViewBridge.kt", i = {0}, l = {83, 85}, m = "request", n = {"callback"}, s = {"L$0"})
    public static final class C28861 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C28861(Continuation<? super C28861> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommonWebViewBridge.this.request(null, null, null, this);
        }
    }

    public CommonWebViewBridge(@NotNull ns1 ns1Var, @NotNull WebViewContainer webViewContainer, @NotNull ws1 ws1Var, @NotNull SendDiagnosticEvent sendDiagnosticEvent, @NotNull Logger logger) {
        ns1Var.getClass();
        webViewContainer.getClass();
        ws1Var.getClass();
        sendDiagnosticEvent.getClass();
        logger.getClass();
        this.webViewContainer = webViewContainer;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.logger = logger;
        uq1 uq1VarG = abc.G(abc.G(ws1Var, ns1Var), new ss1("CommonWebViewBridge"));
        this.scope = uq1VarG;
        this.callbacks = abc.d(EmptySet.INSTANCE);
        b0 b0VarD = e94.d(0, 64, null, 5);
        this._onInvocation = b0VarD;
        this.onInvocation = new en8(b0VarD);
        this.exposedFunctions = kotlin.collections.b.d();
        ki1.C(uq1VarG, null, null, new AnonymousClass1(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object execute(HandlerType handlerType, JSONArray jSONArray, Continuation<? super Unit> continuation) {
        Object objEvaluateJavascript = this.webViewContainer.evaluateJavascript(handlerType, jSONArray, continuation);
        return objEvaluateJavascript == m55.getCOROUTINE_SUSPENDED() ? objEvaluateJavascript : Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:54:0x00f4 A[Catch: all -> 0x004a, PHI: r12 r13 r14
      0x00f4: PHI (r12v9 com.unity3d.ads.adplayer.Invocation) = 
      (r12v0 com.unity3d.ads.adplayer.Invocation)
      (r12v0 com.unity3d.ads.adplayer.Invocation)
      (r12v13 com.unity3d.ads.adplayer.Invocation)
     binds: [B:52:0x00f0, B:49:0x00dd, B:29:0x006c] A[DONT_GENERATE, DONT_INLINE]
      0x00f4: PHI (r13v12 java.lang.String) = (r13v0 java.lang.String), (r13v0 java.lang.String), (r13v14 java.lang.String) binds: [B:52:0x00f0, B:49:0x00dd, B:29:0x006c] A[DONT_GENERATE, DONT_INLINE]
      0x00f4: PHI (r14v21 java.lang.Object) = (r14v15 java.lang.Object), (r14v17 java.lang.Object), (r14v1 java.lang.Object) binds: [B:52:0x00f0, B:49:0x00dd, B:29:0x006c] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x004a, blocks: (B:18:0x0045, B:29:0x006c, B:54:0x00f4, B:56:0x00f8, B:59:0x0109, B:61:0x010d, B:75:0x015c, B:32:0x007a, B:40:0x00a2, B:35:0x0081, B:37:0x0091, B:42:0x00a5, B:44:0x00b5, B:46:0x00bd, B:48:0x00cb, B:51:0x00e1, B:78:0x016e, B:79:0x018c), top: B:99:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f8 A[Catch: all -> 0x004a, TryCatch #2 {all -> 0x004a, blocks: (B:18:0x0045, B:29:0x006c, B:54:0x00f4, B:56:0x00f8, B:59:0x0109, B:61:0x010d, B:75:0x015c, B:32:0x007a, B:40:0x00a2, B:35:0x0081, B:37:0x0091, B:42:0x00a5, B:44:0x00b5, B:46:0x00bd, B:48:0x00cb, B:51:0x00e1, B:78:0x016e, B:79:0x018c), top: B:99:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0107  */
    /* JADX WARN: Code duplicated, block: B:59:0x0109 A[Catch: all -> 0x004a, TryCatch #2 {all -> 0x004a, blocks: (B:18:0x0045, B:29:0x006c, B:54:0x00f4, B:56:0x00f8, B:59:0x0109, B:61:0x010d, B:75:0x015c, B:32:0x007a, B:40:0x00a2, B:35:0x0081, B:37:0x0091, B:42:0x00a5, B:44:0x00b5, B:46:0x00bd, B:48:0x00cb, B:51:0x00e1, B:78:0x016e, B:79:0x018c), top: B:99:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x010d A[Catch: all -> 0x004a, TRY_LEAVE, TryCatch #2 {all -> 0x004a, blocks: (B:18:0x0045, B:29:0x006c, B:54:0x00f4, B:56:0x00f8, B:59:0x0109, B:61:0x010d, B:75:0x015c, B:32:0x007a, B:40:0x00a2, B:35:0x0081, B:37:0x0091, B:42:0x00a5, B:44:0x00b5, B:46:0x00bd, B:48:0x00cb, B:51:0x00e1, B:78:0x016e, B:79:0x018c), top: B:99:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0129  */
    /* JADX WARN: Code duplicated, block: B:67:0x0135 A[Catch: all -> 0x005e, TRY_LEAVE, TryCatch #3 {all -> 0x005e, blocks: (B:23:0x0059, B:65:0x012b, B:67:0x0135, B:69:0x0146, B:71:0x0150), top: B:101:0x0059 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x015c A[Catch: all -> 0x004a, TRY_ENTER, TryCatch #2 {all -> 0x004a, blocks: (B:18:0x0045, B:29:0x006c, B:54:0x00f4, B:56:0x00f8, B:59:0x0109, B:61:0x010d, B:75:0x015c, B:32:0x007a, B:40:0x00a2, B:35:0x0081, B:37:0x0091, B:42:0x00a5, B:44:0x00b5, B:46:0x00bd, B:48:0x00cb, B:51:0x00e1, B:78:0x016e, B:79:0x018c), top: B:99:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x016d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:82:0x0193  */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01b0, code lost:
    
        if (respond(r13, "ERROR", new java.lang.Object[]{r0}, r1) == r2) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object handleInvocationResult(com.unity3d.ads.adplayer.Invocation r12, java.lang.String r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instruction units count: 534
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.CommonWebViewBridge.handleInvocationResult(com.unity3d.ads.adplayer.Invocation, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object respond(String str, String str2, Object[] objArr, Continuation<? super Unit> continuation) {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(str);
        jSONArray.put(str2);
        jSONArray.put(new JSONArray(objArr));
        Object objExecute = execute(HandlerType.CALLBACK, new JSONArray((Collection) a.b(jSONArray)), continuation);
        return objExecute == m55.getCOROUTINE_SUSPENDED() ? objExecute : Unit.a;
    }

    @Override // com.unity3d.ads.adplayer.WebViewBridge
    @NotNull
    public Map<String, Function0<ExposedFunction>> getExposedFunctions() {
        return this.exposedFunctions;
    }

    @Override // com.unity3d.ads.adplayer.WebViewBridge
    @NotNull
    public rj9 getOnInvocation() {
        return this.onInvocation;
    }

    @NotNull
    public final ws1 getScope() {
        return this.scope;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    @Override // com.unity3d.ads.adplayer.WebViewBridge
    public void handleCallback(@NotNull String callbackId, @NotNull String callbackStatus, @NotNull String rawParameters) {
        Object next;
        f0 f0Var;
        Object value;
        LinkedHashSet linkedHashSet;
        callbackId.getClass();
        callbackStatus.getClass();
        rawParameters.getClass();
        Object[] typedArray = JSONArrayExtensionsKt.toTypedArray(new JSONArray(rawParameters));
        Iterator it = ((Iterable) ((f0) this.callbacks).getValue()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.b((String) ((Pair) next).component1(), callbackId));
        Pair pair = (Pair) next;
        if (pair == null) {
            return;
        }
        zi1 zi1Var = (zi1) pair.component2();
        int iHashCode = callbackStatus.hashCode();
        if (iHashCode != -1867169789) {
            if (iHashCode != 2524) {
                if (iHashCode == 66247144 ? callbackStatus.equals("ERROR") : iHashCode == 96784904 && callbackStatus.equals("error")) {
                    Object obj = typedArray[0];
                    obj.getClass();
                    ((aj1) zi1Var).x0(new Exception((String) obj));
                }
            } else if (callbackStatus.equals("OK")) {
                ((aj1) zi1Var).e0(typedArray);
            }
        } else if (callbackStatus.equals("success")) {
            ((aj1) zi1Var).e0(typedArray);
        }
        as6 as6Var = this.callbacks;
        do {
            f0Var = (f0) as6Var;
            value = f0Var.getValue();
            Set set = (Set) value;
            set.getClass();
            linkedHashSet = new LinkedHashSet(t76.b(set.size()));
            boolean z = false;
            for (Object obj2 : set) {
                boolean z2 = true;
                if (!z && Intrinsics.b(obj2, pair)) {
                    z = true;
                    z2 = false;
                }
                if (z2) {
                    linkedHashSet.add(obj2);
                }
            }
        } while (!f0Var.i(value, linkedHashSet));
    }

    @Override // com.unity3d.ads.adplayer.WebViewBridge
    public void handleInvocation(@NotNull String message) {
        message.getClass();
        try {
            try {
                JSONArray jSONArray = new JSONArray(message);
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    Object obj = jSONArray.get(i2);
                    JSONArray jSONArray2 = obj instanceof JSONArray ? (JSONArray) obj : null;
                    if (jSONArray2 == null) {
                        throw new IllegalArgumentException(("Invalid invocation passed to CommonWebViewBridge: " + message).toString());
                    }
                    if (jSONArray2.length() != 4) {
                        throw new IllegalArgumentException(("Invocation must have 4 elements: " + jSONArray2).toString());
                    }
                    Object obj2 = jSONArray2.get(0);
                    String str = obj2 instanceof String ? (String) obj2 : null;
                    if (str == null) {
                        throw new IllegalArgumentException(("Invalid class name passed to CommonWebViewBridge: " + message).toString());
                    }
                    Object obj3 = jSONArray2.get(1);
                    String str2 = obj3 instanceof String ? (String) obj3 : null;
                    if (str2 == null) {
                        throw new IllegalArgumentException(("Invalid method name passed to CommonWebViewBridge: " + message).toString());
                    }
                    Object obj4 = jSONArray2.get(2);
                    JSONArray jSONArray3 = obj4 instanceof JSONArray ? (JSONArray) obj4 : null;
                    if (jSONArray3 == null) {
                        throw new IllegalArgumentException(("Invalid parameters passed to CommonWebViewBridge: " + message).toString());
                    }
                    Object obj5 = jSONArray2.get(3);
                    String str3 = obj5 instanceof String ? (String) obj5 : null;
                    if (str3 == null) {
                        throw new IllegalArgumentException(("Invalid callback id passed to CommonWebViewBridge: " + message).toString());
                    }
                    String str4 = str + '.' + str2;
                    this.logger.debug("Unity Ads WebView calling for: " + str4 + '(' + jSONArray3 + ')');
                    ki1.C(this.scope, null, null, new AnonymousClass7(str4, jSONArray3, this, str3, null), 3);
                }
            } catch (JSONException e) {
                throw new IllegalArgumentException("Invalid JSON array passed to CommonWebViewBridge: ".concat(message), e);
            }
        } catch (Throwable th) {
            this.logger.error("Error handling invocation from webview (" + message + ')', th);
            SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
            String message2 = th.getMessage();
            if (message2 == null) {
                message2 = th.getClass().getSimpleName();
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "native_webview_invocation_error", (Double) null, kotlin.collections.b.h(new Pair("reason_debug", message2), new Pair("webview_invocation", message)), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
            l2c.l("Invalid message passed to CommonWebViewBridge: ".concat(message), th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.unity3d.ads.adplayer.WebViewBridge
    @Nullable
    public Object request(@NotNull String str, @NotNull String str2, @NotNull Object[] objArr, @NotNull Continuation<? super Object[]> continuation) {
        C28861 c28861;
        f0 f0Var;
        Object value;
        LinkedHashSet linkedHashSet;
        zi1 zi1Var;
        if (continuation instanceof C28861) {
            c28861 = (C28861) continuation;
            int i2 = c28861.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c28861.label = i2 - Integer.MIN_VALUE;
            } else {
                c28861 = new C28861(continuation);
            }
        } else {
            c28861 = new C28861(continuation);
        }
        Object obj = c28861.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c28861.label;
        if (i3 == 0) {
            b.b(obj);
            aj1 aj1Var = new aj1();
            Object objValueOf = String.valueOf(aj1Var.hashCode());
            as6 as6Var = this.callbacks;
            do {
                f0Var = (f0) as6Var;
                value = f0Var.getValue();
                Set set = (Set) value;
                Pair pair = new Pair(objValueOf, aj1Var);
                set.getClass();
                linkedHashSet = new LinkedHashSet(t76.b(set.size() + 1));
                linkedHashSet.addAll(set);
                linkedHashSet.add(pair);
            } while (!f0Var.i(value, linkedHashSet));
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(str);
            jSONArray.put(str2);
            jSONArray.put(objValueOf);
            for (Object obj2 : objArr) {
                jSONArray.put(obj2);
            }
            HandlerType handlerType = HandlerType.INVOCATION;
            c28861.L$0 = aj1Var;
            c28861.label = 1;
            if (execute(handlerType, jSONArray, c28861) != coroutine_suspended) {
                zi1Var = aj1Var;
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        zi1Var = (zi1) c28861.L$0;
        b.b(obj);
        c28861.L$0 = null;
        c28861.label = 2;
        Object objM = ((aj1) zi1Var).m(c28861);
        return objM == coroutine_suspended ? coroutine_suspended : objM;
    }

    @Override // com.unity3d.ads.adplayer.WebViewBridge
    @Nullable
    public Object sendEvent(@NotNull WebViewEvent webViewEvent, @NotNull Continuation<? super Unit> continuation) {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(webViewEvent.getCategory());
        jSONArray.put(webViewEvent.getName());
        for (Object obj : webViewEvent.getParameters()) {
            jSONArray.put(obj);
        }
        Object objExecute = execute(HandlerType.EVENT, jSONArray, continuation);
        return objExecute == m55.getCOROUTINE_SUSPENDED() ? objExecute : Unit.a;
    }

    @Override // com.unity3d.ads.adplayer.WebViewBridge
    public void setExposedFunctions(@NotNull Map<String, ? extends Function0<? extends ExposedFunction>> map) {
        map.getClass();
        this.exposedFunctions = map;
    }
}
