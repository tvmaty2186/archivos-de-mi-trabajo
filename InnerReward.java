package com.cms.ad.sdk.inner;

import android.app.Activity;
import android.content.Context;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.AdValue;
import com.cms.ad.sdk.api.CmsAd;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.OnPaidEventListener;
import com.cms.ad.sdk.api.ResponseInfo;
import com.cms.ad.sdk.api.reward.EarnedRewardCallback;
import com.cms.ad.sdk.api.reward.RewardAd;
import com.cms.ad.sdk.api.reward.RewardAdCallback;
import com.cms.ad.sdk.api.reward.RewardItem;
import com.cms.ad.sdk.api.ump.UmpManager;
import com.cms.ad.sdk.cache.AdUnitCacheManager;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.core.SubDisplayPointLifecycle;
import com.cms.ad.sdk.report.AdRevenuePriceResolver;
import com.cms.ad.sdk.report.AppsFlyer;
import com.cms.ad.sdk.report.FireBase;
import com.cms.ad.sdk.request.AdLinkInfo;
import com.cms.ad.sdk.request.AdUnitState;
import com.cms.ad.sdk.request.SubSlotState;
import com.cms.ad.sdk.serviceconfig.UnitConfig;
import com.cms.ad.sdk.strategy.CoroutineResult;
import com.cms.ad.sdk.strategy.StrategyBaseAd;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.wd0;
import defpackage.ws1;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0002J$\u0010(\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010)\u001a\u00020\b2\b\b\u0002\u0010*\u001a\u00020+H\u0082@¢\u0006\u0002\u0010,J4\u0010-\u001a\u00020%2\u0006\u0010.\u001a\u00020/2\b\u0010)\u001a\u0004\u0018\u00010\b2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001bH\u0096@¢\u0006\u0002\u00100J\u0018\u00101\u001a\u00020%2\u0006\u0010.\u001a\u00020/2\u0006\u0010)\u001a\u00020\bH\u0002J\u0010\u00102\u001a\u00020%2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u00103\u001a\u00020%2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u00104\u001a\u00020\bH\u0016J\b\u00105\u001a\u00020%H\u0016J\b\u00106\u001a\u00020\bH\u0016J\u0010\u00107\u001a\u00020%2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\n\u00108\u001a\u0004\u0018\u000109H\u0016J\u000e\u0010:\u001a\u00020+H\u0096@¢\u0006\u0002\u0010;J\u0016\u0010<\u001a\u00020+2\u0006\u0010=\u001a\u00020+H\u0096@¢\u0006\u0002\u0010>J\b\u0010?\u001a\u00020\bH\u0016J\b\u0010@\u001a\u00020AH\u0016J\b\u0010B\u001a\u00020\bH\u0016J\n\u0010C\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010D\u001a\u00020\u0004H\u0016J\n\u0010E\u001a\u0004\u0018\u000109H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u001f\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006F"}, d2 = {"Lcom/cms/ad/sdk/inner/InnerReward;", "Lcom/cms/ad/sdk/inner/InnerBaseAd;", "Lcom/cms/ad/sdk/api/reward/RewardAd;", "adLinkInfo", "Lcom/cms/ad/sdk/request/AdLinkInfo;", "<init>", "(Lcom/cms/ad/sdk/request/AdLinkInfo;)V", "TAG", "", "getTAG", "()Ljava/lang/String;", "setTAG", "(Ljava/lang/String;)V", "_reward", "reward", "rewardAdCallback", "Lcom/cms/ad/sdk/api/reward/RewardAdCallback;", "_rewardAdCallback", "earnedRewardCallback", "Lcom/cms/ad/sdk/api/reward/EarnedRewardCallback;", "_earnedRewardCallback", "onPaidEventListener", "Lcom/cms/ad/sdk/api/OnPaidEventListener;", "_onPaidEventListener", "adValue", "Lcom/cms/ad/sdk/api/AdValue;", "mapForPoint", "", "_adUnitState", "Lcom/cms/ad/sdk/request/AdUnitState;", "value", "adUnitState", "getAdUnitState", "()Lcom/cms/ad/sdk/request/AdUnitState;", "setAdUnitState", "(Lcom/cms/ad/sdk/request/AdUnitState;)V", "showFail", "", "adError", "Lcom/cms/ad/sdk/api/AdError;", "getAd", "bookId", "consumeFast", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "show", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "realShow", "setRewardAdCallback", "setEarnedRewardCallback", "getAdUnitId", "destroy", "getPlaceId", "setOnPaidEventListener", "getResponseInfo", "Lcom/cms/ad/sdk/api/ResponseInfo;", "isReady", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isReadyInner", "isInnerCall", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLinkedId", "getEcpm", "", "getAdChannel", "getStrategy", "getCmsAdLinkInfo", "getInnerResponseInfo", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InnerReward extends InnerBaseAd implements RewardAd {

    @NotNull
    private String TAG;

    @Nullable
    private AdUnitState _adUnitState;

    @Nullable
    private EarnedRewardCallback _earnedRewardCallback;

    @Nullable
    private OnPaidEventListener _onPaidEventListener;

    @Nullable
    private RewardAd _reward;

    @Nullable
    private RewardAdCallback _rewardAdCallback;

    @NotNull
    private AdLinkInfo adLinkInfo;

    @Nullable
    private AdValue adValue;

    @Nullable
    private EarnedRewardCallback earnedRewardCallback;

    @NotNull
    private Map<String, String> mapForPoint;

    @Nullable
    private OnPaidEventListener onPaidEventListener;

    @Nullable
    private RewardAd reward;

    @Nullable
    private RewardAdCallback rewardAdCallback;

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerReward$getAd$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerReward", f = "InnerReward.kt", i = {0, 0}, l = {Sdk.SDKError.Reason.TPAT_ERROR_VALUE}, m = "getAd", n = {"bookId", "consumeFast"}, nl = {Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE}, s = {"L$0", "Z$0"}, v = 2)
    public static final class C05701 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C05701(Continuation<? super C05701> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerReward.this.getAd(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerReward$isReady$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerReward", f = "InnerReward.kt", i = {}, l = {237, 238}, m = "isReady", n = {}, nl = {238, -1}, s = {}, v = 2)
    public static final class C05711 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C05711(Continuation<? super C05711> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerReward.this.isReady(this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerReward$isReadyInner$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerReward", f = "InnerReward.kt", i = {0}, l = {253}, m = "isReadyInner", n = {"isInnerCall"}, nl = {254}, s = {"Z$0"}, v = 2)
    public static final class C05721 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C05721(Continuation<? super C05721> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InnerReward.this.isReadyInner(false, this);
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerReward$isReadyInner$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerReward$isReadyInner$2", f = "InnerReward.kt", i = {}, l = {242}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    public static final class C05732 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;

        public C05732(Continuation<? super C05732> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InnerReward.this.new C05732(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C05732) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                InnerReward innerReward = InnerReward.this;
                this.label = 1;
                if (innerReward.checkCache(this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerReward$realShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerReward$realShow$1", f = "InnerReward.kt", i = {1, 2}, l = {163, 169, 190}, m = "invokeSuspend", n = {"responseInfo", "responseInfo"}, nl = {164, 170, 192}, s = {"L$0", "L$0"}, v = 2)
    public static final class C05741 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ String $bookId;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerReward$realShow$1$7, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
        @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerReward$realShow$1$7", f = "InnerReward.kt", i = {}, l = {188}, m = "invokeSuspend", n = {}, nl = {PsExtractor.PRIVATE_STREAM_1}, s = {}, v = 2)
        public static final class AnonymousClass7 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ InnerReward this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass7(InnerReward innerReward, Continuation<? super AnonymousClass7> continuation) {
                super(2, continuation);
                this.this$0 = innerReward;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass7(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                return ((AnonymousClass7) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String adUnitId;
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                if (i2 == 0) {
                    b.b(obj);
                    InnerReward innerReward = this.this$0;
                    String subSlotId = innerReward.adLinkInfo.getSubSlotId();
                    AdUnitState adUnitState = this.this$0.get_adUnitState();
                    if (adUnitState == null || (adUnitId = adUnitState.getAdUnitId()) == null) {
                        adUnitId = "";
                    }
                    this.label = 1;
                    if (innerReward.onAdUnitCallShow(subSlotId, adUnitId, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05741(String str, Activity activity, Continuation<? super C05741> continuation) {
            super(2, continuation);
            this.$bookId = str;
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InnerReward.this.new C05741(this.$bookId, this.$activity, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C05741) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0093  */
        /* JADX WARN: Code duplicated, block: B:30:0x0099  */
        /* JADX WARN: Code duplicated, block: B:32:0x00a5  */
        /* JADX WARN: Code duplicated, block: B:34:0x00b3  */
        /* JADX WARN: Code duplicated, block: B:51:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:53:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:54:0x00ff  */
        /* JADX WARN: Code duplicated, block: B:56:0x0102  */
        /* JADX WARN: Code duplicated, block: B:59:0x0111  */
        /* JADX WARN: Code duplicated, block: B:66:0x0144  */
        /* JADX WARN: Code duplicated, block: B:69:0x015c  */
        /* JADX WARN: Code duplicated, block: B:70:0x016a  */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x0159, code lost:
        
            if (com.cms.ad.sdk.api.reward.RewardAd.show$default(r0, r1, r2, null, r16, 4, null) == r7) goto L68;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 376
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.inner.InnerReward.C05741.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.cms.ad.sdk.inner.InnerReward$showFail$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.cms.ad.sdk.inner.InnerReward$showFail$1", f = "InnerReward.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, nl = {115}, s = {}, v = 2)
    public static final class C05751 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;

        public C05751(Continuation<? super C05751> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InnerReward.this.new C05751(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C05751) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String adUnitId;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                InnerReward innerReward = InnerReward.this;
                String subSlotId = innerReward.adLinkInfo.getSubSlotId();
                AdUnitState adUnitState = InnerReward.this.get_adUnitState();
                if (adUnitState == null || (adUnitId = adUnitState.getAdUnitId()) == null) {
                    adUnitId = "";
                }
                this.label = 1;
                if (innerReward.onAdUnitShowFail(subSlotId, adUnitId, this) == coroutine_suspended) {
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

    public InnerReward(@NotNull AdLinkInfo adLinkInfo) {
        adLinkInfo.getClass();
        this.adLinkInfo = adLinkInfo;
        this.TAG = "InnerReward";
        this.mapForPoint = kotlin.collections.b.d();
        this.rewardAdCallback = new RewardAdCallback() { // from class: com.cms.ad.sdk.inner.InnerReward.1
            @Override // com.cms.ad.sdk.api.BaseAdCallback
            public void onClick() {
                SubDisplayPointLifecycle subDisplayPointLifecycle;
                RewardAdCallback rewardAdCallback = InnerReward.this._rewardAdCallback;
                if (rewardAdCallback != null) {
                    rewardAdCallback.onClick();
                }
                AdUnitState adUnitState = InnerReward.this.get_adUnitState();
                if (adUnitState != null) {
                    InnerReward innerReward = InnerReward.this;
                    SubSlotState subSlotState = innerReward.adLinkInfo.getSubSlotState();
                    if (subSlotState == null || (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) == null) {
                        return;
                    }
                    subDisplayPointLifecycle.click(adUnitState, innerReward.getInnerResponseInfo(), innerReward.mapForPoint);
                }
            }

            @Override // com.cms.ad.sdk.api.BaseAdCallback
            public void onClose() {
                SubDisplayPointLifecycle subDisplayPointLifecycle;
                ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new InnerReward$1$onClose$1(InnerReward.this, null), 3);
                RewardAdCallback rewardAdCallback = InnerReward.this._rewardAdCallback;
                if (rewardAdCallback != null) {
                    rewardAdCallback.onClose();
                }
                AdUnitState adUnitState = InnerReward.this.get_adUnitState();
                if (adUnitState != null) {
                    InnerReward innerReward = InnerReward.this;
                    SubSlotState subSlotState = innerReward.adLinkInfo.getSubSlotState();
                    if (subSlotState != null && (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) != null) {
                        subDisplayPointLifecycle.close(adUnitState, innerReward.getInnerResponseInfo(), innerReward.mapForPoint);
                    }
                }
                InnerReward.this._reward = null;
            }

            /* JADX WARN: Code duplicated, block: B:9:0x0033  */
            @Override // com.cms.ad.sdk.api.BaseAdCallback
            public void onShowFail(AdError adError) {
                AdError adError2;
                SubDisplayPointLifecycle subDisplayPointLifecycle;
                adError.getClass();
                AdUnitState adUnitState = InnerReward.this.get_adUnitState();
                if (adUnitState != null) {
                    InnerReward innerReward = InnerReward.this;
                    SubSlotState subSlotState = innerReward.adLinkInfo.getSubSlotState();
                    if (subSlotState == null || (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) == null) {
                        adError2 = adError;
                    } else {
                        adError2 = adError;
                        SubDisplayPointLifecycle.showEnd$default(subDisplayPointLifecycle, System.currentTimeMillis(), adUnitState, false, adError2, null, innerReward.getInnerResponseInfo(), innerReward.mapForPoint, 16, null);
                    }
                } else {
                    adError2 = adError;
                }
                InnerReward.this.showFail(adError2);
            }

            @Override // com.cms.ad.sdk.api.BaseAdCallback
            public void onShowSuccess() {
                SubDisplayPointLifecycle subDisplayPointLifecycle;
                ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new InnerReward$1$onShowSuccess$1(InnerReward.this, null), 3);
                RewardAdCallback rewardAdCallback = InnerReward.this._rewardAdCallback;
                if (rewardAdCallback != null) {
                    rewardAdCallback.onShowSuccess();
                }
                AdUnitState adUnitState = InnerReward.this.get_adUnitState();
                if (adUnitState != null) {
                    InnerReward innerReward = InnerReward.this;
                    SubSlotState subSlotState = innerReward.adLinkInfo.getSubSlotState();
                    if (subSlotState == null || (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) == null) {
                        return;
                    }
                    SubDisplayPointLifecycle.showEnd$default(subDisplayPointLifecycle, System.currentTimeMillis(), adUnitState, true, null, null, innerReward.getInnerResponseInfo(), innerReward.mapForPoint, 24, null);
                }
            }
        };
        this.onPaidEventListener = new OnPaidEventListener() { // from class: com.cms.ad.sdk.inner.InnerReward.2
            @Override // com.cms.ad.sdk.api.OnPaidEventListener
            public void onPaidEvent(AdValue value) {
                value.getClass();
                InnerReward.this.adValue = value;
                OnPaidEventListener onPaidEventListener = InnerReward.this._onPaidEventListener;
                if (onPaidEventListener != null) {
                    onPaidEventListener.onPaidEvent(value);
                }
                AppsFlyer appsFlyer = AppsFlyer.INSTANCE;
                appsFlyer.logAdRevenue(InnerReward.this.adValue, InnerReward.this.getInnerResponseInfo(), InnerReward.this.getEcpm(), InnerReward.this.get_adUnitState(), InnerReward.this.adLinkInfo);
                appsFlyer.logEventWatchVideo(InnerReward.this.adValue, InnerReward.this.getInnerResponseInfo(), InnerReward.this.getEcpm(), InnerReward.this.get_adUnitState(), InnerReward.this.adLinkInfo, InnerReward.this.mapForPoint);
                FireBase.INSTANCE.logAdRevenue(InnerReward.this.adValue, InnerReward.this.getInnerResponseInfo(), InnerReward.this.getEcpm(), InnerReward.this.get_adUnitState(), InnerReward.this.adLinkInfo, InnerReward.this.mapForPoint);
            }
        };
        this.earnedRewardCallback = new EarnedRewardCallback() { // from class: com.cms.ad.sdk.inner.InnerReward.3
            @Override // com.cms.ad.sdk.api.reward.EarnedRewardCallback
            public void onEarnedReward(RewardItem rewardItem) {
                SubDisplayPointLifecycle subDisplayPointLifecycle;
                rewardItem.getClass();
                EarnedRewardCallback earnedRewardCallback = InnerReward.this._earnedRewardCallback;
                if (earnedRewardCallback != null) {
                    earnedRewardCallback.onEarnedReward(rewardItem);
                }
                AdUnitState adUnitState = InnerReward.this.get_adUnitState();
                if (adUnitState != null) {
                    InnerReward innerReward = InnerReward.this;
                    SubSlotState subSlotState = innerReward.adLinkInfo.getSubSlotState();
                    if (subSlotState == null || (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) == null) {
                        return;
                    }
                    subDisplayPointLifecycle.earnMoney(adUnitState, innerReward.getInnerResponseInfo(), innerReward.mapForPoint);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getAd(String str, boolean z, Continuation<? super RewardAd> continuation) {
        C05701 c05701;
        if (continuation instanceof C05701) {
            c05701 = (C05701) continuation;
            int i2 = c05701.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05701.label = i2 - Integer.MIN_VALUE;
            } else {
                c05701 = new C05701(continuation);
            }
        } else {
            c05701 = new C05701(continuation);
        }
        Object adUnit$cms_ad_sdk_release = c05701.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05701.label;
        if (i3 == 0) {
            b.b(adUnit$cms_ad_sdk_release);
            if (this._reward == null) {
                AdUnitCacheManager adUnitCacheManager = AdUnitCacheManager.INSTANCE;
                AdLinkInfo adLinkInfo = this.adLinkInfo;
                c05701.L$0 = SpillingKt.nullOutSpilledVariable(str);
                c05701.Z$0 = z;
                c05701.label = 1;
                adUnit$cms_ad_sdk_release = adUnitCacheManager.getAdUnit$cms_ad_sdk_release(adLinkInfo, str, z, c05701);
                if (adUnit$cms_ad_sdk_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return this._reward;
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(adUnit$cms_ad_sdk_release);
        CmsAd cmsAd = (CmsAd) adUnit$cms_ad_sdk_release;
        if (cmsAd instanceof RewardAd) {
            this._reward = (RewardAd) cmsAd;
        }
        AdLinkInfo adLinkInfo2 = this.adLinkInfo;
        CmsAd cmsAd2 = this._reward;
        this._adUnitState = resolveDisplayAdUnitState(adLinkInfo2, cmsAd2 instanceof StrategyBaseAd ? (StrategyBaseAd) cmsAd2 : null);
        return this._reward;
    }

    public static /* synthetic */ Object getAd$default(InnerReward innerReward, String str, boolean z, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "";
        }
        if ((i2 & 2) != 0) {
            z = true;
        }
        return innerReward.getAd(str, z, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getAdUnitState, reason: from getter */
    public final AdUnitState get_adUnitState() {
        return this._adUnitState;
    }

    private final void realShow(Activity activity, String bookId) {
        ki1.C(AdSdkCoreKt.getCoroutineMainScope(), null, null, new C05741(bookId, activity, null), 3);
    }

    private final void setAdUnitState(AdUnitState adUnitState) {
        this._adUnitState = adUnitState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$0(InnerReward innerReward, Activity activity, String str, CoroutineResult coroutineResult) {
        coroutineResult.getClass();
        if (coroutineResult.isSuccess()) {
            innerReward.realShow(activity, str);
        } else if (coroutineResult instanceof CoroutineResult.Failure) {
            innerReward.showFail(((CoroutineResult.Failure) coroutineResult).getAdError());
        }
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showFail(AdError adError) {
        ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new C05751(null), 3);
        RewardAdCallback rewardAdCallback = this._rewardAdCallback;
        if (rewardAdCallback != null) {
            rewardAdCallback.onShowFail(adError);
        }
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void destroy() {
        RewardAd rewardAd = this._reward;
        if (rewardAd != null) {
            rewardAd.destroy();
        }
        this._reward = null;
        this._rewardAdCallback = null;
        this._earnedRewardCallback = null;
        this._onPaidEventListener = null;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @NotNull
    public String getAdChannel() {
        String adChannel;
        RewardAd rewardAd = this.reward;
        return (rewardAd == null || (adChannel = rewardAd.getAdChannel()) == null) ? "" : adChannel;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @NotNull
    public String getAdUnitId() {
        String adUnitId;
        RewardAd rewardAd = this.reward;
        return (rewardAd == null || (adUnitId = rewardAd.getAdUnitId()) == null) ? "" : adUnitId;
    }

    @Override // com.cms.ad.sdk.inner.InnerBaseAd
    @NotNull
    /* JADX INFO: renamed from: getCmsAdLinkInfo, reason: from getter */
    public AdLinkInfo getAdLinkInfo() {
        return this.adLinkInfo;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public /* bridge */ double getComparablePrice() {
        return super.getComparablePrice();
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public double getEcpm() {
        AdRevenuePriceResolver adRevenuePriceResolver = AdRevenuePriceResolver.INSTANCE;
        RewardAd rewardAd = this.reward;
        return adRevenuePriceResolver.resolveBasePrice(rewardAd != null ? rewardAd.getEcpm() : 0.0d, get_adUnitState());
    }

    @Override // com.cms.ad.sdk.inner.InnerBaseAd
    @Nullable
    public ResponseInfo getInnerResponseInfo() {
        AdValue adValue;
        UnitConfig unitConfig;
        RewardAd rewardAd = this.reward;
        ResponseInfo responseInfoResolveDisplayResponseInfo = resolveDisplayResponseInfo(rewardAd != null ? rewardAd.getResponseInfo() : null, get_adUnitState());
        if (responseInfoResolveDisplayResponseInfo != null && (adValue = this.adValue) != null) {
            AdUnitState adUnitState = get_adUnitState();
            if (adUnitState != null && (unitConfig = adUnitState.getUnitConfig()) != null && unitConfig.isGamDirect()) {
                responseInfoResolveDisplayResponseInfo.setAdValueType(Const.AdValueType.SHOW_PRE);
                AdRevenuePriceResolver adRevenuePriceResolver = AdRevenuePriceResolver.INSTANCE;
                responseInfoResolveDisplayResponseInfo.setAdValuePrecisionType(adRevenuePriceResolver.resolvePrecisionType(adValue.getPrecisionType(), get_adUnitState()));
                responseInfoResolveDisplayResponseInfo.setAdValueCurrencyCode(adRevenuePriceResolver.resolveCurrencyCode(adValue.getCurrencyCode(), get_adUnitState()));
                return responseInfoResolveDisplayResponseInfo;
            }
            responseInfoResolveDisplayResponseInfo.setAdValueType(Const.AdValueType.SHOW_AFTER);
            responseInfoResolveDisplayResponseInfo.setAdValuePrecisionType(adValue.getPrecisionType());
            responseInfoResolveDisplayResponseInfo.setAdValueCurrencyCode(adValue.getCurrencyCode());
            responseInfoResolveDisplayResponseInfo.setEcpmShow(adValue.getValueMicros());
        }
        return responseInfoResolveDisplayResponseInfo;
    }

    @Override // com.cms.ad.sdk.inner.InnerBaseAd
    @NotNull
    public String getLinkedId() {
        return this.adLinkInfo.getLinkId();
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @NotNull
    public String getPlaceId() {
        String placeId;
        RewardAd rewardAd = this.reward;
        return (rewardAd == null || (placeId = rewardAd.getPlaceId()) == null) ? MBridgeConstans.ENDCARD_URL_TYPE_PL : placeId;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @Nullable
    public ResponseInfo getResponseInfo() {
        return getInnerResponseInfo();
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    @Nullable
    public String getStrategy() {
        return getBaseStrategy(getAdUnitId(), this.adLinkInfo);
    }

    @Override // com.cms.ad.sdk.inner.InnerBaseAd
    @NotNull
    public String getTAG() {
        return this.TAG;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.cms.ad.sdk.api.CmsAd
    @Nullable
    public Object isReady(@NotNull Continuation<? super Boolean> continuation) {
        C05711 c05711;
        InnerReward innerReward;
        InnerReward innerReward2;
        if (continuation instanceof C05711) {
            c05711 = (C05711) continuation;
            int i2 = c05711.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05711.label = i2 - Integer.MIN_VALUE;
            } else {
                c05711 = new C05711(continuation);
            }
        } else {
            c05711 = new C05711(continuation);
        }
        C05711 c05712 = c05711;
        Object ad$default = c05712.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05712.label;
        if (i3 == 0) {
            b.b(ad$default);
            c05712.L$0 = this;
            c05712.label = 1;
            innerReward = this;
            ad$default = getAd$default(innerReward, null, false, c05712, 1, null);
            if (ad$default != coroutine_suspended) {
                innerReward2 = innerReward;
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                b.b(ad$default);
                return ad$default;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        InnerReward innerReward3 = (InnerReward) c05712.L$0;
        b.b(ad$default);
        innerReward = this;
        innerReward2 = innerReward3;
        innerReward2.reward = (RewardAd) ad$default;
        c05712.L$0 = null;
        c05712.label = 2;
        Object objIsReadyInner = innerReward.isReadyInner(false, c05712);
        return objIsReadyInner == coroutine_suspended ? coroutine_suspended : objIsReadyInner;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0082  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.cms.ad.sdk.inner.InnerBaseAd
    @Nullable
    public Object isReadyInner(boolean z, @NotNull Continuation<? super Boolean> continuation) {
        C05721 c05721;
        boolean z2;
        boolean zBooleanValue;
        boolean z3;
        boolean z4;
        SubSlotState subSlotState;
        SubDisplayPointLifecycle subDisplayPointLifecycle;
        AdUnitState adUnitState;
        SubSlotState subSlotState2;
        SubDisplayPointLifecycle subDisplayPointLifecycle2;
        AdUnitState adUnitState2;
        SubSlotState subSlotState3;
        SubDisplayPointLifecycle subDisplayPointLifecycle3;
        if (continuation instanceof C05721) {
            c05721 = (C05721) continuation;
            int i2 = c05721.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c05721.label = i2 - Integer.MIN_VALUE;
            } else {
                c05721 = new C05721(continuation);
            }
        } else {
            c05721 = new C05721(continuation);
        }
        Object objIsReady = c05721.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c05721.label;
        if (i3 == 0) {
            b.b(objIsReady);
            ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new C05732(null), 3);
            AdUnitState adUnitState3 = get_adUnitState();
            if (adUnitState3 == null || (subSlotState = this.adLinkInfo.getSubSlotState()) == null || (subDisplayPointLifecycle = subSlotState.getSubDisplayPointLifecycle()) == null) {
                z2 = z;
            } else {
                z2 = z;
                subDisplayPointLifecycle.canShowStart(System.currentTimeMillis(), adUnitState3, getInnerResponseInfo(), z2, this.mapForPoint);
            }
            RewardAd rewardAd = this.reward;
            if (rewardAd != null) {
                c05721.Z$0 = z2;
                c05721.label = 1;
                objIsReady = rewardAd.isReady(c05721);
                if (objIsReady == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z4 = z2;
            } else {
                zBooleanValue = false;
                z3 = z2;
            }
            if (zBooleanValue) {
                adUnitState2 = get_adUnitState();
                if (adUnitState2 != null && (subSlotState3 = this.adLinkInfo.getSubSlotState()) != null && (subDisplayPointLifecycle3 = subSlotState3.getSubDisplayPointLifecycle()) != null) {
                    SubDisplayPointLifecycle.canShowEnd$default(subDisplayPointLifecycle3, System.currentTimeMillis(), true, null, adUnitState2, getInnerResponseInfo(), z3, this.mapForPoint, 4, null);
                }
            } else {
                adUnitState = get_adUnitState();
                if (adUnitState != null && (subSlotState2 = this.adLinkInfo.getSubSlotState()) != null && (subDisplayPointLifecycle2 = subSlotState2.getSubDisplayPointLifecycle()) != null) {
                    subDisplayPointLifecycle2.canShowEnd(System.currentTimeMillis(), false, AdError.INSTANCE.create(Const.ErrorType.CAN_NOT_SHOW), adUnitState, getInnerResponseInfo(), z3, this.mapForPoint);
                }
                removeAdFromSubDpId(this.adLinkInfo.getSubSlotId());
            }
            return Boxing.boxBoolean(zBooleanValue);
        }
        if (i3 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z4 = c05721.Z$0;
        b.b(objIsReady);
        zBooleanValue = ((Boolean) objIsReady).booleanValue();
        z3 = z4;
        if (zBooleanValue) {
            adUnitState2 = get_adUnitState();
            if (adUnitState2 != null) {
                SubDisplayPointLifecycle.canShowEnd$default(subDisplayPointLifecycle3, System.currentTimeMillis(), true, null, adUnitState2, getInnerResponseInfo(), z3, this.mapForPoint, 4, null);
            }
        } else {
            adUnitState = get_adUnitState();
            if (adUnitState != null) {
                subDisplayPointLifecycle2.canShowEnd(System.currentTimeMillis(), false, AdError.INSTANCE.create(Const.ErrorType.CAN_NOT_SHOW), adUnitState, getInnerResponseInfo(), z3, this.mapForPoint);
            }
            removeAdFromSubDpId(this.adLinkInfo.getSubSlotId());
        }
        return Boxing.boxBoolean(zBooleanValue);
    }

    @Override // com.cms.ad.sdk.api.reward.RewardAd
    public void setEarnedRewardCallback(@NotNull EarnedRewardCallback earnedRewardCallback) {
        earnedRewardCallback.getClass();
        this._earnedRewardCallback = earnedRewardCallback;
    }

    @Override // com.cms.ad.sdk.api.CmsAd
    public void setOnPaidEventListener(@NotNull OnPaidEventListener onPaidEventListener) {
        onPaidEventListener.getClass();
        this._onPaidEventListener = onPaidEventListener;
    }

    @Override // com.cms.ad.sdk.api.reward.RewardAd
    public void setRewardAdCallback(@NotNull RewardAdCallback rewardAdCallback) {
        rewardAdCallback.getClass();
        this._rewardAdCallback = rewardAdCallback;
    }

    @Override // com.cms.ad.sdk.inner.InnerBaseAd
    public void setTAG(@NotNull String str) {
        str.getClass();
        this.TAG = str;
    }

    @Override // com.cms.ad.sdk.api.reward.RewardAd
    @Nullable
    public Object show(@NotNull Activity activity, @Nullable String str, @NotNull Map<String, String> map, @NotNull Continuation<? super Unit> continuation) {
        this.mapForPoint = kotlin.collections.b.p(map);
        if (str == null) {
            str = "";
        }
        this._reward = null;
        this.reward = null;
        this._adUnitState = null;
        if (!isActivityValid(activity)) {
            showFail(AdError.INSTANCE.create(Const.ErrorType.CAN_NOT_SHOW));
            return Unit.a;
        }
        CmsSdkConfig cmsSdkConfig = AdSdkCore.INSTANCE.getCmsSdkConfig();
        if (cmsSdkConfig != null ? cmsSdkConfig.getUseUmpForInit() : true) {
            realShow(activity, str);
        } else {
            UmpManager.Companion companion = UmpManager.INSTANCE;
            Context applicationContext = activity.getApplicationContext();
            applicationContext.getClass();
            UmpManager.checkUmp$default(companion.getInstance(applicationContext), activity, false, false, new wd0(this, 12, activity, str), 6, null);
        }
        return Unit.a;
    }
}
