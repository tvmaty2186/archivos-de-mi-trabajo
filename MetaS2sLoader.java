package com.cms.ad.sdk.strategy.metas2s;

import android.content.Context;
import android.util.Log;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.request.AdLinkInfo;
import com.cms.ad.sdk.request.AdUnitState;
import com.cms.ad.sdk.strategy.CoroutineResult;
import com.facebook.ads.Ad;
import com.facebook.ads.AdSettings;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.BidderTokenProvider;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdListener;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.RewardedVideoAdListener;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.js1;
import defpackage.ki1;
import defpackage.m55;
import defpackage.mc2;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.rv;
import defpackage.u82;
import defpackage.ws1;
import defpackage.xz0;
import defpackage.yz0;
import defpackage.zz0;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.c;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\u0003J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J6\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0005\u001a\u00020\u0004H\u0080@¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010!\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b!\u0010\"J1\u0010$\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010#\u001a\u00020\u0018H\u0002¢\u0006\u0004\b$\u0010%J\u001a\u0010&\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b&\u0010\u001aJ\u001a\u0010(\u001a\u0004\u0018\u00010\u00072\u0006\u0010'\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b(\u0010\u001aJ.\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b)\u0010*J.\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b+\u0010*J.\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b,\u0010*J\u0017\u0010/\u001a\u00020\u00072\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J+\u00105\u001a\u00020\b\"\u0004\b\u0000\u001012\f\u00103\u001a\b\u0012\u0004\u0012\u00028\u0000022\u0006\u00104\u001a\u00028\u0000H\u0002¢\u0006\u0004\b5\u00106R\u0014\u00108\u001a\u0002078\u0002X\u0082T¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010:\u001a\u00020\u00188\u0002X\u0082T¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010<\u001a\u00020\u00188\u0002X\u0082T¢\u0006\u0006\n\u0004\b<\u0010;R\u0018\u0010=\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010;R\u0014\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R \u0010B\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010D\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010@¨\u0006E"}, d2 = {"Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sLoader;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "Lcom/cms/ad/sdk/api/AdError;", "", "onInit", "warmUp", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "invalidateBidderToken", "Lcom/cms/ad/sdk/request/AdLinkInfo;", "adLinkInfo", "Lcom/cms/ad/sdk/request/AdUnitState;", "adUnitState", "Lcom/cms/ad/sdk/strategy/CoroutineResult;", "load", "(Landroid/content/Context;Lcom/cms/ad/sdk/request/AdLinkInfo;Lcom/cms/ad/sdk/request/AdUnitState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sCreative;", "creative", "loadWithCreative", "(Landroid/content/Context;Lcom/cms/ad/sdk/request/AdLinkInfo;Lcom/cms/ad/sdk/request/AdUnitState;Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sCreative;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "bidderToken$cms_ad_sdk_release", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bidderToken", "obtainBidderToken", "adTypeName", "(Lcom/cms/ad/sdk/request/AdLinkInfo;)Ljava/lang/String;", "adType", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "logLoadSuccess", "(Ljava/lang/String;Ljava/lang/String;Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sCreative;)V", "message", "logLoadFailure", "(Ljava/lang/String;Ljava/lang/String;Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sCreative;Ljava/lang/String;)V", "ensureInitialized", "appContext", "doInitialize", "loadInterstitial", "(Landroid/content/Context;Lcom/cms/ad/sdk/request/AdUnitState;Lcom/cms/ad/sdk/strategy/metas2s/MetaS2sCreative;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadReward", "loadNative", "Lcom/facebook/ads/AdError;", "metaError", "toAdError", "(Lcom/facebook/ads/AdError;)Lcom/cms/ad/sdk/api/AdError;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lxz0;", "continuation", "result", "resumeIfActive", "(Lxz0;Ljava/lang/Object;)V", "", "INIT_TIME_OUT", "J", "TAG", "Ljava/lang/String;", "SDK_NAME", "cachedBidderToken", "Lkotlinx/coroutines/sync/Mutex;", "initMutex", "Lkotlinx/coroutines/sync/Mutex;", "Lmc2;", "initDeferred", "Lmc2;", "tokenMutex", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MetaS2sLoader {
    private static final long INIT_TIME_OUT = 10000;

    @NotNull
    private static final String SDK_NAME = "Meta Audience Network";

    @NotNull
    private static final String TAG = "MetaS2sLoader";

    @Nullable
    private static volatile String cachedBidderToken;

    @Nullable
    private static volatile mc2 initDeferred;

    @NotNull
    public static final MetaS2sLoader INSTANCE = new MetaS2sLoader();

    @NotNull
    private static final Mutex initMutex = rv.a();

    @NotNull
    private static final Mutex tokenMutex = rv.a();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Const.AdType.values().length];
            try {
                iArr[Const.AdType.REWARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Const.AdType.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Const.AdType.NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader$ensureInitialized$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader", f = "MetaS2sLoader.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2}, l = {399, 182, TTAdConstant.IMAGE_LIST_SIZE_CODE}, m = "ensureInitialized", n = {"context", "appContext", "$this$withLock_u24default$iv", "$i$f$withLock", "context", "appContext", "deferred", "error", "context", "appContext", "deferred", "error", "finished", "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {400, 187, TTAdConstant.IMAGE_CODE}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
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
            return MetaS2sLoader.this.ensureInitialized(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader$load$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader", f = "MetaS2sLoader.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {95, 96, 98, 104}, m = "load", n = {"context", "adLinkInfo", "adUnitState", "unitConfig", "context", "adLinkInfo", "adUnitState", "unitConfig", "batch", "context", "adLinkInfo", "adUnitState", "unitConfig", "context", "adLinkInfo", "adUnitState", "unitConfig", "creative"}, nl = {96, 98, MBSupportMuteAdType.REWARD_VIDEO, -1}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 2)
    public static final class C06041 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C06041(Continuation<? super C06041> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MetaS2sLoader.this.load(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader$loadWithCreative$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader", f = "MetaS2sLoader.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3}, l = {Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE}, m = "loadWithCreative", n = {"context", "adLinkInfo", "adUnitState", "creative", "context", "adLinkInfo", "adUnitState", "creative", "context", "adLinkInfo", "adUnitState", "creative", "context", "adLinkInfo", "adUnitState", "creative"}, nl = {Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, 129, 129, 129}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"}, v = 2)
    public static final class C06051 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C06051(Continuation<? super C06051> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MetaS2sLoader.this.loadWithCreative(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader$obtainBidderToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader", f = "MetaS2sLoader.kt", i = {0, 0, 0}, l = {400}, m = "obtainBidderToken", n = {"context", "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {TTAdConstant.MATE_IS_NULL_CODE}, s = {"L$0", "L$1", "I$0"}, v = 2)
    public static final class C06061 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C06061(Continuation<? super C06061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MetaS2sLoader.this.obtainBidderToken(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader$warmUp$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader$warmUp$1", f = "MetaS2sLoader.kt", i = {1}, l = {56, 58}, m = "invokeSuspend", n = {"error"}, nl = {57, 59}, s = {"L$0"}, v = 2)
    public static final class C06071 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Function1<AdError, Unit> $onInit;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C06071(Context context, Function1<? super AdError, Unit> function1, Continuation<? super C06071> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$onInit = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C06071(this.$context, this.$onInit, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C06071) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
        
            if (r1.obtainBidderToken(r3, r4) == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L21
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L16
                java.lang.Object r4 = r4.L$0
                com.cms.ad.sdk.api.AdError r4 = (com.cms.ad.sdk.api.AdError) r4
                kotlin.b.b(r5)
                goto L54
            L16:
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r4)
                r4 = 0
                return r4
            L1d:
                kotlin.b.b(r5)
                goto L31
            L21:
                kotlin.b.b(r5)
                com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader r5 = com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader.INSTANCE
                android.content.Context r1 = r4.$context
                r4.label = r3
                java.lang.Object r5 = com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader.access$ensureInitialized(r5, r1, r4)
                if (r5 != r0) goto L31
                goto L53
            L31:
                com.cms.ad.sdk.api.AdError r5 = (com.cms.ad.sdk.api.AdError) r5
                kotlin.jvm.functions.Function1<com.cms.ad.sdk.api.AdError, kotlin.Unit> r1 = r4.$onInit
                if (r1 == 0) goto L3a
                r1.invoke(r5)
            L3a:
                com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader r1 = com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader.INSTANCE
                android.content.Context r3 = r4.$context
                android.content.Context r3 = r3.getApplicationContext()
                r3.getClass()
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r4.L$0 = r5
                r4.label = r2
                java.lang.Object r4 = com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader.access$obtainBidderToken(r1, r3, r4)
                if (r4 != r0) goto L54
            L53:
                return r0
            L54:
                kotlin.Unit r4 = kotlin.Unit.a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader.C06071.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private MetaS2sLoader() {
    }

    private final String adTypeName(AdLinkInfo adLinkInfo) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[adLinkInfo.getSubSlotAdType().ordinal()];
        if (i2 == 1) {
            return "reward";
        }
        if (i2 != 2) {
            return i2 != 3 ? "unknown" : "native";
        }
        return "interstitial";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object doInitialize(Context context, Continuation<? super AdError> continuation) {
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        doInitialize$lambda$0$init(context, new Ref$IntRef(), new AtomicBoolean(false), zz0Var);
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void doInitialize$lambda$0$init(final Context context, final Ref$IntRef ref$IntRef, final AtomicBoolean atomicBoolean, final xz0 xz0Var) {
        try {
            Logger.Companion companion = Logger.INSTANCE;
            if (AdSdkCoreKt.getDebugLog()) {
                Log.i("CmsAdSdk_MetaS2sLoader", " thread: " + Thread.currentThread().getName() + " init meta fna");
            }
            AdSettings.setIntegrationErrorMode(AdSettings.IntegrationErrorMode.INTEGRATION_ERROR_CALLBACK_MODE);
            CmsSdkConfig cmsSdkConfig = AdSdkCore.INSTANCE.getCmsSdkConfig();
            if (cmsSdkConfig == null || !cmsSdkConfig.getMetaS2sTestMode()) {
                AdSettings.clearTestDevices();
            } else {
                AdSettings.setTestMode(true);
            }
            AudienceNetworkAds.buildInitSettings(context).withInitListener(new AudienceNetworkAds.InitListener() { // from class: com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader$doInitialize$2$init$2
                @Override // com.facebook.ads.AudienceNetworkAds.InitListener
                public final void onInitialized(AudienceNetworkAds.InitResult initResult) {
                    if (initResult.isSuccess()) {
                        MetaS2sLoader.doInitialize$lambda$0$resumeOnce(atomicBoolean, xz0Var, null);
                        return;
                    }
                    Ref$IntRef ref$IntRef2 = ref$IntRef;
                    int i2 = ref$IntRef2.element;
                    if (i2 >= 1) {
                        MetaS2sLoader.doInitialize$lambda$0$resumeOnce(atomicBoolean, xz0Var, AdError.INSTANCE.create(Const.ErrorType.META_S2S_INIT_FAIL));
                    } else {
                        ref$IntRef2.element = i2 + 1;
                        MetaS2sLoader.doInitialize$lambda$0$init(context, ref$IntRef2, atomicBoolean, xz0Var);
                    }
                }
            }).initialize();
        } catch (Exception unused) {
            int i2 = ref$IntRef.element;
            if (i2 >= 1) {
                doInitialize$lambda$0$resumeOnce(atomicBoolean, xz0Var, AdError.INSTANCE.create(Const.ErrorType.META_S2S_INIT_FAIL));
            } else {
                ref$IntRef.element = i2 + 1;
                doInitialize$lambda$0$init(context, ref$IntRef, atomicBoolean, xz0Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void doInitialize$lambda$0$resumeOnce(AtomicBoolean atomicBoolean, xz0 xz0Var, AdError adError) {
        if (atomicBoolean.compareAndSet(false, true) && xz0Var.isActive()) {
            xz0Var.resumeWith(Result.m806constructorimpl(adError));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:46:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:48:0x0101  */
    /* JADX WARN: Code duplicated, block: B:50:0x0105  */
    /* JADX WARN: Code duplicated, block: B:53:0x012a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0130 A[Catch: all -> 0x0133, TryCatch #0 {all -> 0x0133, blocks: (B:54:0x012c, B:56:0x0130, B:59:0x0135), top: B:67:0x012c }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ensureInitialized(Context context, Continuation<? super AdError> continuation) {
        AnonymousClass1 anonymousClass1;
        Context applicationContext;
        Context context2;
        Mutex mutex;
        mc2 mc2VarG;
        Ref$ObjectRef ref$ObjectRef;
        Context context3;
        Boolean bool;
        Mutex mutex2;
        Ref$ObjectRef ref$ObjectRef2;
        Mutex mutex3;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        try {
            if (i3 == 0) {
                b.b(obj);
                if (AudienceNetworkAds.isInitialized(context)) {
                    return null;
                }
                applicationContext = context.getApplicationContext();
                Mutex mutex4 = initMutex;
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(context);
                anonymousClass1.L$1 = applicationContext;
                anonymousClass1.L$2 = mutex4;
                anonymousClass1.I$0 = 0;
                anonymousClass1.label = 1;
                if (mutex4.a(anonymousClass1) != coroutine_suspended) {
                    context2 = context;
                    mutex = mutex4;
                }
                return coroutine_suspended;
            }
            try {
                if (i3 == 1) {
                    mutex = (Mutex) anonymousClass1.L$2;
                    Context context4 = (Context) anonymousClass1.L$1;
                    context2 = (Context) anonymousClass1.L$0;
                    b.b(obj);
                    applicationContext = context4;
                } else {
                    if (i3 == 2) {
                        ref$ObjectRef = (Ref$ObjectRef) anonymousClass1.L$3;
                        mc2VarG = (mc2) anonymousClass1.L$2;
                        context3 = (Context) anonymousClass1.L$1;
                        context2 = (Context) anonymousClass1.L$0;
                        b.b(obj);
                        bool = (Boolean) obj;
                        if (bool == null) {
                            return AdError.INSTANCE.create(Const.ErrorType.META_S2S_INIT_FAIL);
                        }
                        if (ref$ObjectRef.element != 0) {
                            mutex2 = initMutex;
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(context2);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(context3);
                            anonymousClass1.L$2 = mc2VarG;
                            anonymousClass1.L$3 = ref$ObjectRef;
                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(bool);
                            anonymousClass1.L$5 = mutex2;
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.label = 3;
                            if (mutex2.a(anonymousClass1) != coroutine_suspended) {
                                ref$ObjectRef2 = ref$ObjectRef;
                                mutex3 = mutex2;
                            }
                            return coroutine_suspended;
                        }
                        return ref$ObjectRef.element;
                    }
                    if (i3 != 3) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mutex3 = (Mutex) anonymousClass1.L$5;
                    ref$ObjectRef2 = (Ref$ObjectRef) anonymousClass1.L$3;
                    mc2VarG = (mc2) anonymousClass1.L$2;
                    b.b(obj);
                }
                if (initDeferred == mc2VarG) {
                    initDeferred = null;
                }
                Unit unit = Unit.a;
                mutex3.b(null);
                ref$ObjectRef = ref$ObjectRef2;
                return ref$ObjectRef.element;
            } catch (Throwable th) {
                mutex3.b(null);
                throw th;
            }
            if (AudienceNetworkAds.isInitialized(applicationContext)) {
                mutex.b(null);
                return null;
            }
            mc2VarG = initDeferred;
            if (mc2VarG != null) {
                if (!mc2VarG.isActive()) {
                    mc2VarG = null;
                }
                if (mc2VarG == null) {
                    mc2VarG = ki1.g(AdSdkCoreKt.getCoroutineIOScope(), null, null, new MetaS2sLoader$ensureInitialized$deferred$1$2(applicationContext, null), 3);
                    initDeferred = mc2VarG;
                }
                return coroutine_suspended;
            }
            mc2VarG = ki1.g(AdSdkCoreKt.getCoroutineIOScope(), null, null, new MetaS2sLoader$ensureInitialized$deferred$1$2(applicationContext, null), 3);
            initDeferred = mc2VarG;
            mutex.b(null);
            ref$ObjectRef = new Ref$ObjectRef();
            MetaS2sLoader$ensureInitialized$finished$1 metaS2sLoader$ensureInitialized$finished$1 = new MetaS2sLoader$ensureInitialized$finished$1(ref$ObjectRef, mc2VarG, null);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(context2);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(applicationContext);
            anonymousClass1.L$2 = mc2VarG;
            anonymousClass1.L$3 = ref$ObjectRef;
            anonymousClass1.label = 2;
            Object objK = c.k(INIT_TIME_OUT, metaS2sLoader$ensureInitialized$finished$1, anonymousClass1);
            if (objK != coroutine_suspended) {
                context3 = applicationContext;
                obj = objK;
                bool = (Boolean) obj;
                if (bool == null) {
                    return AdError.INSTANCE.create(Const.ErrorType.META_S2S_INIT_FAIL);
                }
                if (ref$ObjectRef.element != 0) {
                    mutex2 = initMutex;
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(context2);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(context3);
                    anonymousClass1.L$2 = mc2VarG;
                    anonymousClass1.L$3 = ref$ObjectRef;
                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(bool);
                    anonymousClass1.L$5 = mutex2;
                    anonymousClass1.I$0 = 0;
                    anonymousClass1.label = 3;
                    if (mutex2.a(anonymousClass1) != coroutine_suspended) {
                        ref$ObjectRef2 = ref$ObjectRef;
                        mutex3 = mutex2;
                        if (initDeferred == mc2VarG) {
                            initDeferred = null;
                        }
                        Unit unit2 = Unit.a;
                        mutex3.b(null);
                        ref$ObjectRef = ref$ObjectRef2;
                    }
                }
                return ref$ObjectRef.element;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            mutex.b(null);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadInterstitial(Context context, final AdUnitState adUnitState, final MetaS2sCreative metaS2sCreative, Continuation<? super CoroutineResult<? extends Object>> continuation) {
        final zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        final InterstitialAd interstitialAd = new InterstitialAd(context.getApplicationContext(), metaS2sCreative.getPlacementId());
        final MetaS2sInterstitial metaS2sInterstitial = new MetaS2sInterstitial(adUnitState, metaS2sCreative, interstitialAd);
        zz0Var.y(new Function1<Throwable, Unit>() { // from class: com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader$loadInterstitial$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.a;
            }

            public final void invoke(Throwable th) {
                interstitialAd.destroy();
            }
        });
        Logger.Companion companion = Logger.INSTANCE;
        if (AdSdkCoreKt.getDebugLog()) {
            StringBuilder sb = new StringBuilder(" thread: ");
            StringBuilder sbK = yz0.k(' ', "meta loadInterstitial placementId: ", sb);
            sbK.append(metaS2sCreative.getPlacementId());
            sbK.append(" bidPayload: ");
            sbK.append(metaS2sCreative.getBidPayload());
            sb.append(sbK.toString());
            Log.i("CmsAdSdk_MetaS2sLoader", sb.toString());
        }
        interstitialAd.loadAd(interstitialAd.buildLoadAdConfig().withBid(metaS2sCreative.getBidPayload()).withAdListener(new InterstitialAdListener() { // from class: com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader$loadInterstitial$2$3
            @Override // com.facebook.ads.AdListener
            public void onAdClicked(Ad ad) {
                ad.getClass();
                metaS2sInterstitial.onClicked();
            }

            @Override // com.facebook.ads.AdListener
            public void onAdLoaded(Ad ad) {
                ad.getClass();
                MetaS2sLoader metaS2sLoader = MetaS2sLoader.INSTANCE;
                metaS2sLoader.logLoadSuccess("interstitial", adUnitState.getAdUnitId(), metaS2sCreative);
                metaS2sInterstitial.onAuctionResult(true, metaS2sCreative.getEcpm());
                metaS2sLoader.resumeIfActive(zz0Var, new CoroutineResult.Success(a.b(metaS2sInterstitial), false, 0, 6, null));
            }

            @Override // com.facebook.ads.AdListener
            public void onError(Ad ad, com.facebook.ads.AdError adError) {
                ad.getClass();
                adError.getClass();
                MetaS2sLoader metaS2sLoader = MetaS2sLoader.INSTANCE;
                metaS2sLoader.logLoadFailure("interstitial", adUnitState.getAdUnitId(), metaS2sCreative, adError.getErrorCode() + ' ' + adError.getErrorMessage());
                Logger.Companion companion2 = Logger.INSTANCE;
                if (AdSdkCoreKt.getDebugLog()) {
                    StringBuilder sb2 = new StringBuilder(" thread: ");
                    StringBuilder sbK2 = yz0.k(' ', "meta loadInterstitial adErrorCode: ", sb2);
                    sbK2.append(adError.getErrorCode());
                    sbK2.append(" adError: ");
                    sbK2.append(adError.getErrorMessage());
                    sb2.append(sbK2.toString());
                    Log.i("CmsAdSdk_MetaS2sLoader", sb2.toString());
                }
                metaS2sInterstitial.notifyLoadFailedLoss();
                metaS2sLoader.resumeIfActive(zz0Var, new CoroutineResult.Failure(metaS2sLoader.toAdError(adError), false, 2, null));
            }

            @Override // com.facebook.ads.InterstitialAdListener
            public void onInterstitialDismissed(Ad ad) {
                ad.getClass();
                metaS2sInterstitial.onDismissed();
            }

            @Override // com.facebook.ads.InterstitialAdListener
            public void onInterstitialDisplayed(Ad ad) {
                ad.getClass();
                metaS2sInterstitial.onDisplayed();
            }

            @Override // com.facebook.ads.AdListener
            public void onLoggingImpression(Ad ad) {
                ad.getClass();
            }
        }).build());
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadNative(Context context, final AdUnitState adUnitState, final MetaS2sCreative metaS2sCreative, Continuation<? super CoroutineResult<? extends Object>> continuation) {
        final zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        final NativeAd nativeAd = new NativeAd(context.getApplicationContext(), metaS2sCreative.getPlacementId());
        final MetaS2sNative metaS2sNative = new MetaS2sNative(adUnitState, metaS2sCreative, nativeAd);
        zz0Var.y(new Function1<Throwable, Unit>() { // from class: com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader$loadNative$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.a;
            }

            public final void invoke(Throwable th) {
                nativeAd.destroy();
            }
        });
        Logger.Companion companion = Logger.INSTANCE;
        if (AdSdkCoreKt.getDebugLog()) {
            StringBuilder sb = new StringBuilder(" thread: ");
            StringBuilder sbK = yz0.k(' ', "meta loadNative placementId: ", sb);
            sbK.append(metaS2sCreative.getPlacementId());
            sbK.append(" bidPayload: ");
            sbK.append(metaS2sCreative.getBidPayload());
            sb.append(sbK.toString());
            Log.i("CmsAdSdk_MetaS2sLoader", sb.toString());
        }
        nativeAd.loadAd(nativeAd.buildLoadAdConfig().withBid(metaS2sCreative.getBidPayload()).withAdListener(new NativeAdListener() { // from class: com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader$loadNative$2$3
            @Override // com.facebook.ads.AdListener
            public void onAdClicked(Ad ad) {
                ad.getClass();
                metaS2sNative.onClicked();
            }

            @Override // com.facebook.ads.AdListener
            public void onAdLoaded(Ad ad) {
                ad.getClass();
                MetaS2sLoader metaS2sLoader = MetaS2sLoader.INSTANCE;
                metaS2sLoader.logLoadSuccess("native", adUnitState.getAdUnitId(), metaS2sCreative);
                metaS2sNative.onAuctionResult(true, metaS2sCreative.getEcpm());
                metaS2sLoader.resumeIfActive(zz0Var, new CoroutineResult.Success(a.b(metaS2sNative), false, 0, 6, null));
            }

            @Override // com.facebook.ads.AdListener
            public void onError(Ad ad, com.facebook.ads.AdError adError) {
                ad.getClass();
                adError.getClass();
                MetaS2sLoader metaS2sLoader = MetaS2sLoader.INSTANCE;
                metaS2sLoader.logLoadFailure("native", adUnitState.getAdUnitId(), metaS2sCreative, adError.getErrorCode() + ' ' + adError.getErrorMessage());
                Logger.Companion companion2 = Logger.INSTANCE;
                if (AdSdkCoreKt.getDebugLog()) {
                    StringBuilder sb2 = new StringBuilder(" thread: ");
                    StringBuilder sbK2 = yz0.k(' ', "meta loadInterstitial adErrorCode: ", sb2);
                    sbK2.append(adError.getErrorCode());
                    sbK2.append(" adError: ");
                    sbK2.append(adError.getErrorMessage());
                    sb2.append(sbK2.toString());
                    Log.i("CmsAdSdk_MetaS2sLoader", sb2.toString());
                }
                metaS2sNative.notifyLoadFailedLoss();
                metaS2sLoader.resumeIfActive(zz0Var, new CoroutineResult.Failure(metaS2sLoader.toAdError(adError), false, 2, null));
            }

            @Override // com.facebook.ads.AdListener
            public void onLoggingImpression(Ad ad) {
                ad.getClass();
            }

            @Override // com.facebook.ads.NativeAdListener
            public void onMediaDownloaded(Ad ad) {
                ad.getClass();
            }
        }).build());
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadReward(Context context, final AdUnitState adUnitState, final MetaS2sCreative metaS2sCreative, Continuation<? super CoroutineResult<? extends Object>> continuation) {
        final zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        final RewardedVideoAd rewardedVideoAd = new RewardedVideoAd(context.getApplicationContext(), metaS2sCreative.getPlacementId());
        final MetaS2sReward metaS2sReward = new MetaS2sReward(adUnitState, metaS2sCreative, rewardedVideoAd);
        zz0Var.y(new Function1<Throwable, Unit>() { // from class: com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader$loadReward$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.a;
            }

            public final void invoke(Throwable th) {
                rewardedVideoAd.destroy();
            }
        });
        Logger.Companion companion = Logger.INSTANCE;
        if (AdSdkCoreKt.getDebugLog()) {
            StringBuilder sb = new StringBuilder(" thread: ");
            StringBuilder sbK = yz0.k(' ', "meta loadReward placementId: ", sb);
            sbK.append(metaS2sCreative.getPlacementId());
            sbK.append(" bidPayload: ");
            sbK.append(metaS2sCreative.getBidPayload());
            sb.append(sbK.toString());
            Log.i("CmsAdSdk_MetaS2sLoader", sb.toString());
        }
        rewardedVideoAd.loadAd(rewardedVideoAd.buildLoadAdConfig().withBid(metaS2sCreative.getBidPayload()).withAdListener(new RewardedVideoAdListener() { // from class: com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader$loadReward$2$3
            @Override // com.facebook.ads.AdListener
            public void onAdClicked(Ad ad) {
                ad.getClass();
                metaS2sReward.onClicked();
            }

            @Override // com.facebook.ads.AdListener
            public void onAdLoaded(Ad ad) {
                ad.getClass();
                MetaS2sLoader metaS2sLoader = MetaS2sLoader.INSTANCE;
                metaS2sLoader.logLoadSuccess("reward", adUnitState.getAdUnitId(), metaS2sCreative);
                metaS2sReward.onAuctionResult(true, metaS2sCreative.getEcpm());
                metaS2sLoader.resumeIfActive(zz0Var, new CoroutineResult.Success(a.b(metaS2sReward), false, 0, 6, null));
            }

            @Override // com.facebook.ads.AdListener
            public void onError(Ad ad, com.facebook.ads.AdError adError) {
                ad.getClass();
                adError.getClass();
                MetaS2sLoader metaS2sLoader = MetaS2sLoader.INSTANCE;
                metaS2sLoader.logLoadFailure("reward", adUnitState.getAdUnitId(), metaS2sCreative, adError.getErrorCode() + ' ' + adError.getErrorMessage());
                Logger.Companion companion2 = Logger.INSTANCE;
                if (AdSdkCoreKt.getDebugLog()) {
                    StringBuilder sb2 = new StringBuilder(" thread: ");
                    StringBuilder sbK2 = yz0.k(' ', "meta loadReward adErrorCode: ", sb2);
                    sbK2.append(adError.getErrorCode());
                    sbK2.append(" adError: ");
                    sbK2.append(adError.getErrorMessage());
                    sb2.append(sbK2.toString());
                    Log.i("CmsAdSdk_MetaS2sLoader", sb2.toString());
                }
                metaS2sReward.notifyLoadFailedLoss();
                metaS2sLoader.resumeIfActive(zz0Var, new CoroutineResult.Failure(metaS2sLoader.toAdError(adError), false, 2, null));
            }

            @Override // com.facebook.ads.AdListener
            public void onLoggingImpression(Ad ad) {
                ad.getClass();
            }

            @Override // com.facebook.ads.RewardedVideoAdListener
            public void onRewardedVideoClosed() {
                metaS2sReward.onClosed();
            }

            @Override // com.facebook.ads.RewardedVideoAdListener
            public void onRewardedVideoCompleted() {
                metaS2sReward.onRewardedVideoCompleted();
            }
        }).build());
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logLoadFailure(String adType, String adUnitId, MetaS2sCreative creative, String message) {
        Logger.Companion companion = Logger.INSTANCE;
        if (AdSdkCoreKt.getDebugLog()) {
            Thread.currentThread().getName();
            StringBuilder sb = new StringBuilder("[AdLoadTrace] S2S广告加载失败 adType=");
            sb.append(adType);
            sb.append(" adUnitId=");
            sb.append(adUnitId);
            sb.append(" sdkName=Meta Audience Network placementId=");
            String placementId = creative != null ? creative.getPlacementId() : null;
            if (placementId == null) {
                placementId = "";
            }
            sb.append(placementId);
            sb.append(" auctionId=");
            String auctionId = creative != null ? creative.getAuctionId() : null;
            js1.s(sb, auctionId != null ? auctionId : "", " message=", message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logLoadSuccess(String adType, String adUnitId, MetaS2sCreative creative) {
        Logger.Companion companion = Logger.INSTANCE;
        if (AdSdkCoreKt.getDebugLog()) {
            StringBuilder sb = new StringBuilder(" thread: ");
            sb.append(Thread.currentThread().getName());
            sb.append(' ');
            sb.append("[AdLoadTrace] S2S广告加载成功 adType=" + adType + " adUnitId=" + adUnitId + " sdkName=Meta Audience Network placementId=" + creative.getPlacementId() + " auctionId=" + creative.getAuctionId());
            Log.i("CmsAdSdk_MetaS2sLoader", sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object obtainBidderToken(Context context, Continuation<? super String> continuation) {
        C06061 c06061;
        Mutex mutex;
        if (continuation instanceof C06061) {
            c06061 = (C06061) continuation;
            int i2 = c06061.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c06061.label = i2 - Integer.MIN_VALUE;
            } else {
                c06061 = new C06061(continuation);
            }
        } else {
            c06061 = new C06061(continuation);
        }
        Object obj = c06061.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c06061.label;
        if (i3 == 0) {
            b.b(obj);
            String str = cachedBidderToken;
            if (str != null) {
                return str;
            }
            mutex = tokenMutex;
            c06061.L$0 = context;
            c06061.L$1 = mutex;
            c06061.I$0 = 0;
            c06061.label = 1;
            if (mutex.a(c06061) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex2 = (Mutex) c06061.L$1;
            Context context2 = (Context) c06061.L$0;
            b.b(obj);
            mutex = mutex2;
            context = context2;
        }
        try {
            String bidderToken = cachedBidderToken;
            if (bidderToken == null) {
                try {
                    bidderToken = BidderTokenProvider.getBidderToken(context);
                } catch (Throwable unused) {
                    bidderToken = null;
                }
                if (bidderToken != null && bidderToken.length() != 0) {
                    cachedBidderToken = bidderToken;
                }
            }
            return bidderToken;
        } finally {
            mutex.b(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> void resumeIfActive(xz0 continuation, T result) {
        if (continuation.isActive()) {
            continuation.resumeWith(Result.m806constructorimpl(result));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdError toAdError(com.facebook.ads.AdError metaError) {
        Const.ErrorType errorType = metaError.getErrorCode() == 1001 ? Const.ErrorType.META_S2S_NO_FILL : Const.ErrorType.META_S2S_REQUEST_FAIL;
        return new AdError(errorType.getCode(), errorType.getContent() + ": " + metaError.getErrorCode() + ' ' + metaError.getErrorMessage());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void warmUp$default(MetaS2sLoader metaS2sLoader, Context context, Function1 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function1 = null;
        }
        metaS2sLoader.warmUp(context, function1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object bidderToken$cms_ad_sdk_release(@NotNull Context context, @NotNull Continuation<? super String> continuation) {
        MetaS2sLoader$bidderToken$1 metaS2sLoader$bidderToken$1;
        if (continuation instanceof MetaS2sLoader$bidderToken$1) {
            metaS2sLoader$bidderToken$1 = (MetaS2sLoader$bidderToken$1) continuation;
            int i2 = metaS2sLoader$bidderToken$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                metaS2sLoader$bidderToken$1.label = i2 - Integer.MIN_VALUE;
            } else {
                metaS2sLoader$bidderToken$1 = new MetaS2sLoader$bidderToken$1(this, continuation);
            }
        } else {
            metaS2sLoader$bidderToken$1 = new MetaS2sLoader$bidderToken$1(this, continuation);
        }
        Object obj = metaS2sLoader$bidderToken$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = metaS2sLoader$bidderToken$1.label;
        if (i3 == 0) {
            b.b(obj);
            metaS2sLoader$bidderToken$1.L$0 = context;
            metaS2sLoader$bidderToken$1.label = 1;
            if (ensureInitialized(context, metaS2sLoader$bidderToken$1) != coroutine_suspended) {
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            return obj;
        }
        context = (Context) metaS2sLoader$bidderToken$1.L$0;
        b.b(obj);
        pa2 pa2Var = ow2.a;
        u82 u82Var = u82.b;
        MetaS2sLoader$bidderToken$2 metaS2sLoader$bidderToken$2 = new MetaS2sLoader$bidderToken$2(context, null);
        metaS2sLoader$bidderToken$1.L$0 = SpillingKt.nullOutSpilledVariable(context);
        metaS2sLoader$bidderToken$1.label = 2;
        Object objS = ki1.S(u82Var, metaS2sLoader$bidderToken$2, metaS2sLoader$bidderToken$1);
        return objS == coroutine_suspended ? coroutine_suspended : objS;
    }

    public final void invalidateBidderToken() {
        cachedBidderToken = null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:43:0x011c  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0114, code lost:
    
        if (r1 == r0) goto L48;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object load(@org.jetbrains.annotations.NotNull android.content.Context r11, @org.jetbrains.annotations.NotNull com.cms.ad.sdk.request.AdLinkInfo r12, @org.jetbrains.annotations.NotNull com.cms.ad.sdk.request.AdUnitState r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.cms.ad.sdk.strategy.CoroutineResult<? extends java.lang.Object>> r14) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.strategy.metas2s.MetaS2sLoader.load(android.content.Context, com.cms.ad.sdk.request.AdLinkInfo, com.cms.ad.sdk.request.AdUnitState, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object loadWithCreative(@NotNull Context context, @NotNull AdLinkInfo adLinkInfo, @NotNull AdUnitState adUnitState, @NotNull MetaS2sCreative metaS2sCreative, @NotNull Continuation<? super CoroutineResult<? extends Object>> continuation) {
        C06051 c06051;
        if (continuation instanceof C06051) {
            c06051 = (C06051) continuation;
            int i2 = c06051.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c06051.label = i2 - Integer.MIN_VALUE;
            } else {
                c06051 = new C06051(continuation);
            }
        } else {
            c06051 = new C06051(continuation);
        }
        Object objEnsureInitialized = c06051.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c06051.label;
        if (i3 == 0) {
            b.b(objEnsureInitialized);
            c06051.L$0 = context;
            c06051.L$1 = adLinkInfo;
            c06051.L$2 = adUnitState;
            c06051.L$3 = metaS2sCreative;
            c06051.label = 1;
            objEnsureInitialized = ensureInitialized(context, c06051);
            if (objEnsureInitialized != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2 && i3 != 3 && i3 != 4) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(objEnsureInitialized);
            return objEnsureInitialized;
        }
        metaS2sCreative = (MetaS2sCreative) c06051.L$3;
        adUnitState = (AdUnitState) c06051.L$2;
        adLinkInfo = (AdLinkInfo) c06051.L$1;
        context = (Context) c06051.L$0;
        b.b(objEnsureInitialized);
        AdError adError = (AdError) objEnsureInitialized;
        if (adError != null) {
            MetaS2sLoader metaS2sLoader = INSTANCE;
            metaS2sLoader.logLoadFailure(metaS2sLoader.adTypeName(adLinkInfo), adUnitState.getAdUnitId(), metaS2sCreative, adError.getMessage());
            return new CoroutineResult.Failure(adError, false, 2, null);
        }
        int i4 = WhenMappings.$EnumSwitchMapping$0[adLinkInfo.getSubSlotAdType().ordinal()];
        if (i4 == 1) {
            c06051.L$0 = SpillingKt.nullOutSpilledVariable(context);
            c06051.L$1 = SpillingKt.nullOutSpilledVariable(adLinkInfo);
            c06051.L$2 = SpillingKt.nullOutSpilledVariable(adUnitState);
            c06051.L$3 = SpillingKt.nullOutSpilledVariable(metaS2sCreative);
            c06051.label = 2;
            Object objLoadReward = loadReward(context, adUnitState, metaS2sCreative, c06051);
            if (objLoadReward != coroutine_suspended) {
                return objLoadReward;
            }
        } else if (i4 == 2) {
            c06051.L$0 = SpillingKt.nullOutSpilledVariable(context);
            c06051.L$1 = SpillingKt.nullOutSpilledVariable(adLinkInfo);
            c06051.L$2 = SpillingKt.nullOutSpilledVariable(adUnitState);
            c06051.L$3 = SpillingKt.nullOutSpilledVariable(metaS2sCreative);
            c06051.label = 3;
            Object objLoadInterstitial = loadInterstitial(context, adUnitState, metaS2sCreative, c06051);
            if (objLoadInterstitial != coroutine_suspended) {
                return objLoadInterstitial;
            }
        } else {
            if (i4 != 3) {
                String adUnitId = adUnitState.getAdUnitId();
                Const.ErrorType errorType = Const.ErrorType.AD_TYPE;
                logLoadFailure("unknown", adUnitId, metaS2sCreative, errorType.getContent());
                return new CoroutineResult.Failure(AdError.INSTANCE.create(errorType), false, 2, null);
            }
            c06051.L$0 = SpillingKt.nullOutSpilledVariable(context);
            c06051.L$1 = SpillingKt.nullOutSpilledVariable(adLinkInfo);
            c06051.L$2 = SpillingKt.nullOutSpilledVariable(adUnitState);
            c06051.L$3 = SpillingKt.nullOutSpilledVariable(metaS2sCreative);
            c06051.label = 4;
            Object objLoadNative = loadNative(context, adUnitState, metaS2sCreative, c06051);
            if (objLoadNative != coroutine_suspended) {
                return objLoadNative;
            }
        }
        return coroutine_suspended;
    }

    public final void warmUp(@NotNull Context context, @Nullable Function1<? super AdError, Unit> onInit) {
        context.getClass();
        ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new C06071(context, onInit, null), 3);
    }
}
