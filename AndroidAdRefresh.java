package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.AdObjectState;
import com.unity3d.ads.core.data.model.AdRefreshState;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.abc;
import defpackage.bs3;
import defpackage.c33;
import defpackage.d33;
import defpackage.gr3;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l57;
import defpackage.l8c;
import defpackage.m55;
import defpackage.nc2;
import defpackage.oa9;
import defpackage.oz;
import defpackage.rl7;
import defpackage.rv;
import defpackage.ss1;
import defpackage.u44;
import defpackage.uq1;
import defpackage.wr6;
import defpackage.ws1;
import gatewayprotocol.v1.AdDataRefreshResponseOuterClass;
import gatewayprotocol.v1.AdResponseKt;
import gatewayprotocol.v1.AdResponseOuterClass;
import gatewayprotocol.v1.CampaignMetadataOuterClass;
import gatewayprotocol.v1.ErrorOuterClass;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.d;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096B¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/unity3d/ads/core/domain/AndroidAdRefresh;", "Lcom/unity3d/ads/core/domain/AdRefresh;", "adRepository", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "cacheAssets", "Lcom/unity3d/ads/core/domain/CacheAssets;", ToolBar.REFRESH, "Lcom/unity3d/ads/core/domain/Refresh;", "<init>", "(Lcom/unity3d/ads/core/data/repository/AdRepository;Lcom/unity3d/ads/core/domain/CacheAssets;Lcom/unity3d/ads/core/domain/Refresh;)V", "invoke", "", "adObject", "Lcom/unity3d/ads/core/data/model/AdObject;", "(Lcom/unity3d/ads/core/data/model/AdObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performRefresh", "opportunityId", "Lcom/google/protobuf/ByteString;", "(Lcom/google/protobuf/ByteString;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "canUpdateRefreshData", "", "state", "Lcom/unity3d/ads/core/data/model/AdObjectState;", "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidAdRefresh implements AdRefresh {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @NotNull
    private static final Set<AdObjectState> NON_UPDATABLE_STATES = oz.Q(new AdObjectState[]{AdObjectState.SHOWING, AdObjectState.COMPLETED, AdObjectState.EXPIRED});

    @NotNull
    private final AdRepository adRepository;

    @NotNull
    private final CacheAssets cacheAssets;

    @NotNull
    private final Refresh refresh;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$3", f = "AndroidAdRefresh.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
        final /* synthetic */ AdObject $adObject;
        final /* synthetic */ ws1 $refreshScope;
        int label;
        final /* synthetic */ AndroidAdRefresh this$0;

        /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$3$1", f = "AndroidAdRefresh.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            final /* synthetic */ AdObject $adObject;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AndroidAdRefresh this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AdObject adObject, AndroidAdRefresh androidAdRefresh, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$adObject = adObject;
                this.this$0 = androidAdRefresh;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$adObject, this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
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
                    kotlin.b.b(obj);
                    ws1 ws1Var = (ws1) this.L$0;
                    nc2 nc2VarG = ki1.g(ws1Var, null, null, new AndroidAdRefresh$invoke$3$1$showing$1(this.$adObject, null), 3);
                    nc2 nc2VarG2 = ki1.g(ws1Var, null, null, new AndroidAdRefresh$invoke$3$1$refreshTask$1(this.this$0, this.$adObject, null), 3);
                    AdObject adObject = this.$adObject;
                    kotlinx.coroutines.selects.a aVar = new kotlinx.coroutines.selects.a(getContext());
                    rl7 rl7VarQ = nc2VarG.Q();
                    aVar.h(new oa9(aVar, (d) rl7VarQ.b, (u44) rl7VarQ.c, (u44) rl7VarQ.d, new AndroidAdRefresh$invoke$3$1$1$1(nc2VarG2, adObject, null)), false);
                    rl7 rl7VarQ2 = nc2VarG2.Q();
                    aVar.h(new oa9(aVar, (d) rl7VarQ2.b, (u44) rl7VarQ2.c, (u44) rl7VarQ2.d, new AndroidAdRefresh$invoke$3$1$1$2(nc2VarG, null)), false);
                    this.label = 1;
                    if ((aVar.g() ? aVar.d(this) : aVar.e(this)) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                }
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(ws1 ws1Var, AdObject adObject, AndroidAdRefresh androidAdRefresh, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$refreshScope = ws1Var;
            this.$adObject = adObject;
            this.this$0 = androidAdRefresh;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$refreshScope, this.$adObject, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(str, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            ki1.C(this.$refreshScope, null, null, new AnonymousClass1(this.$adObject, this.this$0, null), 3);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidAdRefresh$performRefresh$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidAdRefresh", f = "AndroidAdRefresh.kt", i = {0, 0, 0, 0, 1, 1, 2, 2, 2}, l = {Sdk.SDKMetric.SDKMetricType.BANNER_SIZE_NEGOTIATED_VALUE, 79, 95}, m = "performRefresh", n = {"opportunityId", "adObject", "wvLessRequiredData", HandleInvocationsFromAdViewer.KEY_AD_DATA_REFRESH_TOKEN, "adObject", "wvLessRequiredData", "adObject", "wvLessRequiredData", "response"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$0", "L$1", "L$2"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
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
            return AndroidAdRefresh.this.performRefresh(null, this);
        }
    }

    public AndroidAdRefresh(@NotNull AdRepository adRepository, @NotNull CacheAssets cacheAssets, @NotNull Refresh refresh) {
        adRepository.getClass();
        cacheAssets.getClass();
        refresh.getClass();
        this.adRepository = adRepository;
        this.cacheAssets = cacheAssets;
        this.refresh = refresh;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean canUpdateRefreshData(AdObjectState state) {
        return !NON_UPDATABLE_STATES.contains(state);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:47:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object performRefresh(ByteString byteString, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        AdObject.WebViewLessLoadingRequiredData webViewLessLoadingRequiredData;
        AdResponseOuterClass.AdResponse adResponse;
        ByteString adDataRefreshToken;
        AdObject adObject;
        AdObject.WebViewLessLoadingRequiredData webViewLessLoadingRequiredData2;
        AdObject adObject2;
        AdDataRefreshResponseOuterClass.AdDataRefreshResponse adDataRefreshResponse;
        AdObject.WebViewLessLoadingRequiredData webViewLessLoadingRequiredData3;
        AdDataRefreshResponseOuterClass.AdDataRefreshResponse adDataRefreshResponse2;
        AdObject adObject3;
        AdRefreshState adRefreshState;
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
        Object objInvoke = anonymousClass1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            kotlin.b.b(objInvoke);
            AdObject ad = this.adRepository.getAd(byteString);
            if (ad == null) {
                l57.q(byteString, "No adObject for opportunityId: ");
                return null;
            }
            webViewLessLoadingRequiredData = ad.getWebViewLessLoadingRequiredData();
            if (webViewLessLoadingRequiredData == null || (adResponse = webViewLessLoadingRequiredData.getAdResponse()) == null) {
                return Unit.a;
            }
            adDataRefreshToken = adResponse.getAdDataRefreshToken();
            if (adDataRefreshToken == null) {
                return Unit.a;
            }
            if (adDataRefreshToken.isEmpty()) {
                return Unit.a;
            }
            c33 c33Var = d33.b;
            long jP0 = rv.p0(adResponse.getCampaignMetadata().getAdDataRefreshDelayMs(), DurationUnit.MILLISECONDS);
            anonymousClass1.L$0 = byteString;
            anonymousClass1.L$1 = ad;
            anonymousClass1.L$2 = webViewLessLoadingRequiredData;
            anonymousClass1.L$3 = adDataRefreshToken;
            anonymousClass1.label = 1;
            if (l8c.f(jP0, anonymousClass1) != coroutine_suspended) {
                adObject = ad;
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            ByteString byteString2 = (ByteString) anonymousClass1.L$3;
            webViewLessLoadingRequiredData = (AdObject.WebViewLessLoadingRequiredData) anonymousClass1.L$2;
            adObject = (AdObject) anonymousClass1.L$1;
            ByteString byteString3 = (ByteString) anonymousClass1.L$0;
            kotlin.b.b(objInvoke);
            adDataRefreshToken = byteString2;
            byteString = byteString3;
        } else {
            if (i3 == 2) {
                webViewLessLoadingRequiredData2 = (AdObject.WebViewLessLoadingRequiredData) anonymousClass1.L$1;
                adObject2 = (AdObject) anonymousClass1.L$0;
                kotlin.b.b(objInvoke);
                adDataRefreshResponse = (AdDataRefreshResponseOuterClass.AdDataRefreshResponse) objInvoke;
                if (!adDataRefreshResponse.hasError()) {
                    if (adDataRefreshResponse.getError().getErrorCode() == ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NO_FILL) {
                        adRefreshState = AdRefreshState.REUSE_NO_FILL;
                    } else {
                        adRefreshState = AdRefreshState.REUSE_ERROR;
                    }
                    webViewLessLoadingRequiredData2.setAdRefreshState(adRefreshState);
                    return Unit.a;
                }
                if (adDataRefreshResponse.hasCampaignMetadata() || adDataRefreshResponse.getCampaignMetadata().getAssetsToCacheList().isEmpty()) {
                    webViewLessLoadingRequiredData2.setAdRefreshState(AdRefreshState.REUSE_NO_FILL);
                    return Unit.a;
                }
                CacheAssets cacheAssets = this.cacheAssets;
                List<CampaignMetadataOuterClass.CampaignAsset> assetsToCacheList = adDataRefreshResponse.getCampaignMetadata().getAssetsToCacheList();
                assetsToCacheList.getClass();
                anonymousClass1.L$0 = adObject2;
                anonymousClass1.L$1 = webViewLessLoadingRequiredData2;
                anonymousClass1.L$2 = adDataRefreshResponse;
                anonymousClass1.label = 3;
                Object objInvoke2 = cacheAssets.invoke(adObject2, assetsToCacheList, anonymousClass1);
                if (objInvoke2 != coroutine_suspended) {
                    webViewLessLoadingRequiredData3 = webViewLessLoadingRequiredData2;
                    adDataRefreshResponse2 = adDataRefreshResponse;
                    objInvoke = objInvoke2;
                    adObject3 = adObject2;
                }
                return coroutine_suspended;
            }
            if (i3 != 3) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            adDataRefreshResponse2 = (AdDataRefreshResponseOuterClass.AdDataRefreshResponse) anonymousClass1.L$2;
            webViewLessLoadingRequiredData3 = (AdObject.WebViewLessLoadingRequiredData) anonymousClass1.L$1;
            adObject3 = (AdObject) anonymousClass1.L$0;
            kotlin.b.b(objInvoke);
        }
        if (!(((CacheAssetsEvent) objInvoke) instanceof CacheAssetsEvent.Success)) {
            AdObject.WebViewLessLoadingRequiredData webViewLessLoadingRequiredData4 = adObject3.getWebViewLessLoadingRequiredData();
            if (webViewLessLoadingRequiredData4 != null) {
                webViewLessLoadingRequiredData4.setAdRefreshState(AdRefreshState.REUSE_ERROR);
            }
        } else if (canUpdateRefreshData((AdObjectState) ((f0) adObject3.getState()).getValue())) {
            webViewLessLoadingRequiredData3.setAdRefreshState(AdRefreshState.REUSE_RELOADED);
            ByteString trackingToken = adDataRefreshResponse2.getTrackingToken();
            trackingToken.getClass();
            adObject3.setTrackingToken(trackingToken);
            AdResponseOuterClass.AdResponse adResponse2 = webViewLessLoadingRequiredData3.getAdResponse();
            AdResponseKt.Dsl.Companion companion = AdResponseKt.Dsl.INSTANCE;
            AdResponseOuterClass.AdResponse.Builder builder = adResponse2.toBuilder();
            builder.getClass();
            AdResponseKt.Dsl dsl_create = companion._create(builder);
            ByteString adData = adDataRefreshResponse2.getAdData();
            adData.getClass();
            dsl_create.setAdData(adData);
            ByteString adDataRefreshToken2 = adDataRefreshResponse2.getAdDataRefreshToken();
            adDataRefreshToken2.getClass();
            dsl_create.setAdDataRefreshToken(adDataRefreshToken2);
            ByteString trackingToken2 = adDataRefreshResponse2.getTrackingToken();
            trackingToken2.getClass();
            dsl_create.setTrackingToken(trackingToken2);
            CampaignMetadataOuterClass.CampaignMetadata campaignMetadata = adDataRefreshResponse2.getCampaignMetadata();
            campaignMetadata.getClass();
            dsl_create.setCampaignMetadata(campaignMetadata);
            webViewLessLoadingRequiredData3.setAdResponse(dsl_create._build());
        }
        return Unit.a;
        if (!canUpdateRefreshData((AdObjectState) ((f0) adObject.getState()).getValue())) {
            return Unit.a;
        }
        Refresh refresh = this.refresh;
        anonymousClass1.L$0 = adObject;
        anonymousClass1.L$1 = webViewLessLoadingRequiredData;
        anonymousClass1.L$2 = null;
        anonymousClass1.L$3 = null;
        anonymousClass1.label = 2;
        objInvoke = refresh.invoke(byteString, adDataRefreshToken, anonymousClass1);
        if (objInvoke != coroutine_suspended) {
            webViewLessLoadingRequiredData2 = webViewLessLoadingRequiredData;
            adObject2 = adObject;
            adDataRefreshResponse = (AdDataRefreshResponseOuterClass.AdDataRefreshResponse) objInvoke;
            if (!adDataRefreshResponse.hasError()) {
                if (adDataRefreshResponse.hasCampaignMetadata()) {
                }
                webViewLessLoadingRequiredData2.setAdRefreshState(AdRefreshState.REUSE_NO_FILL);
                return Unit.a;
            }
            if (adDataRefreshResponse.getError().getErrorCode() == ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NO_FILL) {
                adRefreshState = AdRefreshState.REUSE_NO_FILL;
            } else {
                adRefreshState = AdRefreshState.REUSE_ERROR;
            }
            webViewLessLoadingRequiredData2.setAdRefreshState(adRefreshState);
            return Unit.a;
        }
        return coroutine_suspended;
    }

    @Override // com.unity3d.ads.core.domain.AdRefresh
    @Nullable
    public Object invoke(@NotNull AdObject adObject, @NotNull Continuation<? super Unit> continuation) {
        uq1 uq1VarB = abc.b(adObject.getAdScope().getB().plus(new ss1("Ad_Refresh")));
        final wr6 broadcastEventChannel = AdPlayer.INSTANCE.getBroadcastEventChannel();
        final String str = "AD_REFRESH";
        e.o(new bs3(new gr3() { // from class: com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$$inlined$filter$1

            /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements ir3 {
                final /* synthetic */ ir3 $this_unsafeFlow;
                final /* synthetic */ String receiver$inlined;

                /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$$inlined$filter$1$2", f = "AndroidAdRefresh.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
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

                public AnonymousClass2(ir3 ir3Var, String str) {
                    this.$this_unsafeFlow = ir3Var;
                    this.receiver$inlined = str;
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
                        kotlin.b.b(obj2);
                        ir3 ir3Var = this.$this_unsafeFlow;
                        if (this.receiver$inlined.equals(obj)) {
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
                        kotlin.b.b(obj2);
                    }
                    return Unit.a;
                }
            }

            @Override // defpackage.gr3
            public Object collect(ir3 ir3Var, Continuation continuation2) {
                Object objCollect = broadcastEventChannel.collect(new AnonymousClass2(ir3Var, str), continuation2);
                return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        }, new AnonymousClass3(uq1VarB, adObject, this, null), 1), uq1VarB);
        return Unit.a;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/unity3d/ads/core/domain/AndroidAdRefresh$Companion;", "", "<init>", "()V", "NON_UPDATABLE_STATES", "", "Lcom/unity3d/ads/core/data/model/AdObjectState;", "getNON_UPDATABLE_STATES", "()Ljava/util/Set;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Set<AdObjectState> getNON_UPDATABLE_STATES() {
            return AndroidAdRefresh.NON_UPDATABLE_STATES;
        }

        private Companion() {
        }
    }
}
