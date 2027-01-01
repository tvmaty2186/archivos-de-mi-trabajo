package com.unity3d.ads.core.domain;

import android.content.Context;
import com.appsflyer.AdRevenueScheme;
import com.google.protobuf.ByteString;
import com.google.protobuf.kotlin.ByteStringsKt;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAdsErrorKt;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.LoadAdType;
import com.unity3d.ads.core.data.model.LoadConfigurationInternal;
import com.unity3d.ads.core.data.model.LoadResult;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import com.unity3d.ads.core.data.model.exception.NetworkTimeoutException;
import com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.extensions.ErrorExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.bn6;
import defpackage.cda;
import defpackage.d33;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.m55;
import defpackage.ns1;
import defpackage.px8;
import defpackage.ws1;
import defpackage.xca;
import defpackage.yca;
import gatewayprotocol.v1.AdFormatOuterClass;
import gatewayprotocol.v1.AdPlayerConfigResponseOuterClass;
import gatewayprotocol.v1.AdRequestOuterClass;
import gatewayprotocol.v1.AdResponseKt;
import gatewayprotocol.v1.AdResponseOuterClass;
import gatewayprotocol.v1.CampaignMetadataOuterClass;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.ErrorOuterClass;
import gatewayprotocol.v1.HeaderBiddingAdMarkupOuterClass;
import gatewayprotocol.v1.UniversalRequestOuterClass;
import gatewayprotocol.v1.UniversalResponseOuterClass;
import gatewayprotocol.v1.WebviewConfiguration;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u001eH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u001eH\u0002¢\u0006\u0004\b%\u0010$J7\u00100\u001a\u00020/2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b0\u00101JB\u00109\u001a\u0002082\u0006\u00103\u001a\u0002022\u0006\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&2\u0006\u00105\u001a\u0002042\b\u00107\u001a\u0004\u0018\u0001062\u0006\u0010.\u001a\u00020-H\u0096B¢\u0006\u0004\b9\u0010:R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010;R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010=R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010>R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010?R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010@R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010AR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010BR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010CR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010D¨\u0006E"}, d2 = {"Lcom/unity3d/ads/core/domain/AndroidLoad;", "Lcom/unity3d/ads/core/domain/Load;", "Lns1;", "defaultDispatcher", "Lcom/unity3d/ads/core/domain/GetAdRequest;", "getAdRequest", "Lcom/unity3d/ads/core/domain/GetAdPlayerConfigRequest;", "getAdPlayerConfigRequest", "Lcom/unity3d/ads/core/domain/GetRequestPolicy;", "getRequestPolicy", "Lcom/unity3d/ads/core/domain/HandleGatewayAdResponse;", "handleGatewayAdResponse", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/ads/gatewayclient/GatewayClient;", "gatewayClient", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "adRepository", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/ValidateExtrasSize;", "validateExtrasSize", "<init>", "(Lns1;Lcom/unity3d/ads/core/domain/GetAdRequest;Lcom/unity3d/ads/core/domain/GetAdPlayerConfigRequest;Lcom/unity3d/ads/core/domain/GetRequestPolicy;Lcom/unity3d/ads/core/domain/HandleGatewayAdResponse;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/gatewayclient/GatewayClient;Lcom/unity3d/ads/core/data/repository/AdRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/domain/ValidateExtrasSize;)V", "Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException;", "e", "Lcom/unity3d/ads/core/data/model/LoadResult$Failure;", "handleGatewayException", "(Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException;)Lcom/unity3d/ads/core/data/model/LoadResult$Failure;", "failure", "", "isCachePhaseFailure", "(Lcom/unity3d/ads/core/data/model/LoadResult$Failure;)Z", "isBanner", "", "incrementLoadRequestCount", "(Z)V", "incrementLoadRequestAdmCount", "Lcom/google/protobuf/ByteString;", "opportunityId", "", AdRevenueScheme.PLACEMENT, HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, "Lgatewayprotocol/v1/DiagnosticEventRequestOuterClass$DiagnosticAdType;", "adType", "Lcom/unity3d/ads/UnityAdsLoadOptions;", HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "Lcom/unity3d/ads/core/data/model/AdObject;", "getTmpAdObject", "(Lcom/google/protobuf/ByteString;Ljava/lang/String;ZLgatewayprotocol/v1/DiagnosticEventRequestOuterClass$DiagnosticAdType;Lcom/unity3d/ads/UnityAdsLoadOptions;)Lcom/unity3d/ads/core/data/model/AdObject;", "Landroid/content/Context;", "context", "Lgatewayprotocol/v1/HeaderBiddingAdMarkupOuterClass$HeaderBiddingAdMarkup;", "headerBiddingAdMarkup", "Lgatewayprotocol/v1/AdRequestOuterClass$BannerSize;", "bannerSize", "Lcom/unity3d/ads/core/data/model/LoadResult;", "invoke", "(Landroid/content/Context;Ljava/lang/String;Lcom/google/protobuf/ByteString;Lgatewayprotocol/v1/HeaderBiddingAdMarkupOuterClass$HeaderBiddingAdMarkup;Lgatewayprotocol/v1/AdRequestOuterClass$BannerSize;Lcom/unity3d/ads/UnityAdsLoadOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lns1;", "Lcom/unity3d/ads/core/domain/GetAdRequest;", "Lcom/unity3d/ads/core/domain/GetAdPlayerConfigRequest;", "Lcom/unity3d/ads/core/domain/GetRequestPolicy;", "Lcom/unity3d/ads/core/domain/HandleGatewayAdResponse;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/ads/gatewayclient/GatewayClient;", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Lcom/unity3d/ads/core/domain/ValidateExtrasSize;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidLoad implements Load {

    @NotNull
    private final AdRepository adRepository;

    @NotNull
    private final ns1 defaultDispatcher;

    @NotNull
    private final GatewayClient gatewayClient;

    @NotNull
    private final GetAdPlayerConfigRequest getAdPlayerConfigRequest;

    @NotNull
    private final GetAdRequest getAdRequest;

    @NotNull
    private final GetRequestPolicy getRequestPolicy;

    @NotNull
    private final HandleGatewayAdResponse handleGatewayAdResponse;

    @NotNull
    private final SendDiagnosticEvent sendDiagnosticEvent;

    @NotNull
    private final SessionRepository sessionRepository;

    @NotNull
    private final ValidateExtrasSize validateExtrasSize;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidLoad$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lcom/unity3d/ads/core/data/model/LoadResult;", "<anonymous>", "(Lws1;)Lcom/unity3d/ads/core/data/model/LoadResult;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidLoad$invoke$2", f = "AndroidLoad.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4}, l = {101, 105, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, 127, 170}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u249", "adType", "tmpAdObject", "isBanner", "isRewardedOffers", "loadStartTime", HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, "adType", "tmpAdObject", "isBanner", "isRewardedOffers", "loadStartTime", HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, "mark$iv$iv", "$this$invokeSuspend_u24lambda_u249", "adType", "tmpAdObject", "isBanner", "isRewardedOffers", "loadStartTime", HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, "adType", "tmpAdObject", "isBanner", "isRewardedOffers", "loadStartTime", HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, "mark$iv$iv", "isBanner", "isRewardedOffers", "loadStartTime"}, s = {"L$5", "L$6", "L$7", "I$0", "I$1", "J$0", "I$2", "L$5", "L$6", "I$0", "I$1", "J$0", "I$2", "J$1", "L$6", "L$7", "L$8", "I$0", "I$1", "J$0", "I$2", "L$6", "L$7", "I$0", "I$1", "J$0", "I$2", "J$1", "I$0", "I$1", "J$0"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super LoadResult>, Object> {
        final /* synthetic */ AdRequestOuterClass.BannerSize $bannerSize;
        final /* synthetic */ Context $context;
        final /* synthetic */ HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup $headerBiddingAdMarkup;
        final /* synthetic */ UnityAdsLoadOptions $loadOptions;
        final /* synthetic */ ByteString $opportunityId;
        final /* synthetic */ String $placement;
        int I$0;
        int I$1;
        int I$2;
        long J$0;
        long J$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        final /* synthetic */ AndroidLoad this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AdRequestOuterClass.BannerSize bannerSize, UnityAdsLoadOptions unityAdsLoadOptions, AndroidLoad androidLoad, HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup, ByteString byteString, String str, Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$bannerSize = bannerSize;
            this.$loadOptions = unityAdsLoadOptions;
            this.this$0 = androidLoad;
            this.$headerBiddingAdMarkup = headerBiddingAdMarkup;
            this.$opportunityId = byteString;
            this.$placement = str;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$bannerSize, this.$loadOptions, this.this$0, this.$headerBiddingAdMarkup, this.$opportunityId, this.$placement, this.$context, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super LoadResult> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:107:0x03a6  */
        /* JADX WARN: Code duplicated, block: B:108:0x03a9  */
        /* JADX WARN: Code duplicated, block: B:111:0x03bb A[Catch: UnityAdsNetworkException -> 0x03c2, TryCatch #1 {UnityAdsNetworkException -> 0x03c2, blocks: (B:169:0x0563, B:173:0x058b, B:175:0x059b, B:177:0x05a4, B:179:0x05c4, B:181:0x05db, B:186:0x05e8, B:187:0x060d, B:189:0x0672, B:190:0x067c, B:192:0x0689, B:193:0x069a, B:105:0x0383, B:109:0x03ab, B:111:0x03bb, B:115:0x03c9), top: B:260:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:114:0x03c7  */
        /* JADX WARN: Code duplicated, block: B:154:0x04e2  */
        /* JADX WARN: Code duplicated, block: B:171:0x0586  */
        /* JADX WARN: Code duplicated, block: B:172:0x0589  */
        /* JADX WARN: Code duplicated, block: B:175:0x059b A[Catch: UnityAdsNetworkException -> 0x03c2, TryCatch #1 {UnityAdsNetworkException -> 0x03c2, blocks: (B:169:0x0563, B:173:0x058b, B:175:0x059b, B:177:0x05a4, B:179:0x05c4, B:181:0x05db, B:186:0x05e8, B:187:0x060d, B:189:0x0672, B:190:0x067c, B:192:0x0689, B:193:0x069a, B:105:0x0383, B:109:0x03ab, B:111:0x03bb, B:115:0x03c9), top: B:260:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:176:0x05a2  */
        /* JADX WARN: Code duplicated, block: B:179:0x05c4 A[Catch: UnityAdsNetworkException -> 0x03c2, TryCatch #1 {UnityAdsNetworkException -> 0x03c2, blocks: (B:169:0x0563, B:173:0x058b, B:175:0x059b, B:177:0x05a4, B:179:0x05c4, B:181:0x05db, B:186:0x05e8, B:187:0x060d, B:189:0x0672, B:190:0x067c, B:192:0x0689, B:193:0x069a, B:105:0x0383, B:109:0x03ab, B:111:0x03bb, B:115:0x03c9), top: B:260:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:181:0x05db A[Catch: UnityAdsNetworkException -> 0x03c2, TryCatch #1 {UnityAdsNetworkException -> 0x03c2, blocks: (B:169:0x0563, B:173:0x058b, B:175:0x059b, B:177:0x05a4, B:179:0x05c4, B:181:0x05db, B:186:0x05e8, B:187:0x060d, B:189:0x0672, B:190:0x067c, B:192:0x0689, B:193:0x069a, B:105:0x0383, B:109:0x03ab, B:111:0x03bb, B:115:0x03c9), top: B:260:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:185:0x05e5  */
        /* JADX WARN: Code duplicated, block: B:187:0x060d A[Catch: UnityAdsNetworkException -> 0x03c2, TryCatch #1 {UnityAdsNetworkException -> 0x03c2, blocks: (B:169:0x0563, B:173:0x058b, B:175:0x059b, B:177:0x05a4, B:179:0x05c4, B:181:0x05db, B:186:0x05e8, B:187:0x060d, B:189:0x0672, B:190:0x067c, B:192:0x0689, B:193:0x069a, B:105:0x0383, B:109:0x03ab, B:111:0x03bb, B:115:0x03c9), top: B:260:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:189:0x0672 A[Catch: UnityAdsNetworkException -> 0x03c2, TryCatch #1 {UnityAdsNetworkException -> 0x03c2, blocks: (B:169:0x0563, B:173:0x058b, B:175:0x059b, B:177:0x05a4, B:179:0x05c4, B:181:0x05db, B:186:0x05e8, B:187:0x060d, B:189:0x0672, B:190:0x067c, B:192:0x0689, B:193:0x069a, B:105:0x0383, B:109:0x03ab, B:111:0x03bb, B:115:0x03c9), top: B:260:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:192:0x0689 A[Catch: UnityAdsNetworkException -> 0x03c2, TryCatch #1 {UnityAdsNetworkException -> 0x03c2, blocks: (B:169:0x0563, B:173:0x058b, B:175:0x059b, B:177:0x05a4, B:179:0x05c4, B:181:0x05db, B:186:0x05e8, B:187:0x060d, B:189:0x0672, B:190:0x067c, B:192:0x0689, B:193:0x069a, B:105:0x0383, B:109:0x03ab, B:111:0x03bb, B:115:0x03c9), top: B:260:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:197:0x06a9  */
        /* JADX WARN: Code duplicated, block: B:198:0x06ac  */
        /* JADX WARN: Code duplicated, block: B:205:0x06d5  */
        /* JADX WARN: Code duplicated, block: B:208:0x06de A[Catch: UnityAdsNetworkException -> 0x0700, TryCatch #6 {UnityAdsNetworkException -> 0x0700, blocks: (B:206:0x06d8, B:208:0x06de, B:210:0x06e8, B:213:0x0704, B:214:0x070b, B:217:0x0716, B:218:0x071b), top: B:269:0x06d8 }] */
        /* JADX WARN: Code duplicated, block: B:210:0x06e8 A[Catch: UnityAdsNetworkException -> 0x0700, TryCatch #6 {UnityAdsNetworkException -> 0x0700, blocks: (B:206:0x06d8, B:208:0x06de, B:210:0x06e8, B:213:0x0704, B:214:0x070b, B:217:0x0716, B:218:0x071b), top: B:269:0x06d8 }] */
        /* JADX WARN: Code duplicated, block: B:213:0x0704 A[Catch: UnityAdsNetworkException -> 0x0700, TryCatch #6 {UnityAdsNetworkException -> 0x0700, blocks: (B:206:0x06d8, B:208:0x06de, B:210:0x06e8, B:213:0x0704, B:214:0x070b, B:217:0x0716, B:218:0x071b), top: B:269:0x06d8 }] */
        /* JADX WARN: Code duplicated, block: B:214:0x070b A[Catch: UnityAdsNetworkException -> 0x0700, TryCatch #6 {UnityAdsNetworkException -> 0x0700, blocks: (B:206:0x06d8, B:208:0x06de, B:210:0x06e8, B:213:0x0704, B:214:0x070b, B:217:0x0716, B:218:0x071b), top: B:269:0x06d8 }] */
        /* JADX WARN: Code duplicated, block: B:217:0x0716 A[Catch: UnityAdsNetworkException -> 0x0700, TryCatch #6 {UnityAdsNetworkException -> 0x0700, blocks: (B:206:0x06d8, B:208:0x06de, B:210:0x06e8, B:213:0x0704, B:214:0x070b, B:217:0x0716, B:218:0x071b), top: B:269:0x06d8 }] */
        /* JADX WARN: Code duplicated, block: B:246:0x075c A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:249:0x0775  */
        /* JADX WARN: Code duplicated, block: B:250:0x077f  */
        /* JADX WARN: Code duplicated, block: B:252:0x0783  */
        /* JADX WARN: Code duplicated, block: B:254:0x0797  */
        /* JADX WARN: Code duplicated, block: B:255:0x07a1  */
        /* JADX WARN: Code duplicated, block: B:319:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:320:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:322:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:90:0x030c  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v11 */
        /* JADX WARN: Type inference failed for: r10v12 */
        /* JADX WARN: Type inference failed for: r10v13 */
        /* JADX WARN: Type inference failed for: r10v14, types: [long] */
        /* JADX WARN: Type inference failed for: r10v15, types: [com.unity3d.ads.core.domain.AndroidLoad] */
        /* JADX WARN: Type inference failed for: r10v30 */
        /* JADX WARN: Type inference failed for: r10v31 */
        /* JADX WARN: Type inference failed for: r10v32 */
        /* JADX WARN: Type inference failed for: r10v33 */
        /* JADX WARN: Type inference failed for: r10v37 */
        /* JADX WARN: Type inference failed for: r10v5 */
        /* JADX WARN: Type inference failed for: r10v6 */
        /* JADX WARN: Type inference failed for: r10v7, types: [com.unity3d.ads.core.domain.AndroidLoad] */
        /* JADX WARN: Type inference failed for: r12v0 */
        /* JADX WARN: Type inference failed for: r12v1, types: [long] */
        /* JADX WARN: Type inference failed for: r12v15 */
        /* JADX WARN: Type inference failed for: r12v16 */
        /* JADX WARN: Type inference failed for: r12v17 */
        /* JADX WARN: Type inference failed for: r12v2 */
        /* JADX WARN: Type inference failed for: r12v23 */
        /* JADX WARN: Type inference failed for: r12v30 */
        /* JADX WARN: Type inference failed for: r12v31 */
        /* JADX WARN: Type inference failed for: r12v38 */
        /* JADX WARN: Type inference failed for: r15v22, types: [com.unity3d.ads.core.domain.AndroidLoad, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v18, types: [long] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v22 */
        /* JADX WARN: Type inference failed for: r1v50 */
        /* JADX WARN: Type inference failed for: r1v52 */
        /* JADX WARN: Type inference failed for: r1v57 */
        /* JADX WARN: Type inference failed for: r1v72 */
        /* JADX WARN: Type inference failed for: r24v8, types: [long] */
        /* JADX WARN: Type inference failed for: r25v10 */
        /* JADX WARN: Type inference failed for: r25v12 */
        /* JADX WARN: Type inference failed for: r25v13 */
        /* JADX WARN: Type inference failed for: r25v14 */
        /* JADX WARN: Type inference failed for: r25v15 */
        /* JADX WARN: Type inference failed for: r25v16 */
        /* JADX WARN: Type inference failed for: r25v17 */
        /* JADX WARN: Type inference failed for: r25v18 */
        /* JADX WARN: Type inference failed for: r25v4 */
        /* JADX WARN: Type inference failed for: r25v45 */
        /* JADX WARN: Type inference failed for: r25v5 */
        /* JADX WARN: Type inference failed for: r25v6 */
        /* JADX WARN: Type inference failed for: r6v0 */
        /* JADX WARN: Type inference failed for: r6v1 */
        /* JADX WARN: Type inference failed for: r6v10 */
        /* JADX WARN: Type inference failed for: r6v13 */
        /* JADX WARN: Type inference failed for: r6v16 */
        /* JADX WARN: Type inference failed for: r6v17 */
        /* JADX WARN: Type inference failed for: r6v18 */
        /* JADX WARN: Type inference failed for: r6v19 */
        /* JADX WARN: Type inference failed for: r6v2, types: [com.unity3d.ads.core.domain.AndroidLoad] */
        /* JADX WARN: Type inference failed for: r6v20 */
        /* JADX WARN: Type inference failed for: r6v21 */
        /* JADX WARN: Type inference failed for: r6v23 */
        /* JADX WARN: Type inference failed for: r6v24 */
        /* JADX WARN: Type inference failed for: r6v26 */
        /* JADX WARN: Type inference failed for: r6v27 */
        /* JADX WARN: Type inference failed for: r6v28 */
        /* JADX WARN: Type inference failed for: r6v29 */
        /* JADX WARN: Type inference failed for: r6v30 */
        /* JADX WARN: Type inference failed for: r6v32, types: [com.unity3d.ads.core.domain.AndroidLoad] */
        /* JADX WARN: Type inference failed for: r6v33 */
        /* JADX WARN: Type inference failed for: r6v35 */
        /* JADX WARN: Type inference failed for: r6v36 */
        /* JADX WARN: Type inference failed for: r6v39 */
        /* JADX WARN: Type inference failed for: r6v41 */
        /* JADX WARN: Type inference failed for: r6v46 */
        /* JADX WARN: Type inference failed for: r6v54 */
        /* JADX WARN: Type inference failed for: r6v55 */
        /* JADX WARN: Type inference failed for: r6v56 */
        /* JADX WARN: Type inference failed for: r6v57 */
        /* JADX WARN: Type inference failed for: r6v58 */
        /* JADX WARN: Type inference failed for: r6v59 */
        /* JADX WARN: Type inference failed for: r6v7 */
        /* JADX WARN: Type inference failed for: r7v1 */
        /* JADX WARN: Type inference failed for: r7v12 */
        /* JADX WARN: Type inference failed for: r7v17 */
        /* JADX WARN: Type inference failed for: r7v2 */
        /* JADX WARN: Type inference failed for: r7v3 */
        /* JADX WARN: Type inference failed for: r7v35 */
        /* JADX WARN: Type inference failed for: r7v36 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i2;
            int i3;
            ?? r12;
            LoadResult loadResultHandleGatewayException;
            int i4;
            ?? r7;
            ?? r13;
            ?? r8;
            LoadResult failure;
            String str;
            String str2;
            int i5;
            AdObject adObject;
            String str3;
            ByteString byteString;
            int i6;
            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType;
            Object objInvoke;
            Object obj2;
            AndroidLoad androidLoad;
            Context context;
            UnityAdsLoadOptions unityAdsLoadOptions;
            long j;
            long j2;
            int i7;
            int i8;
            int i9;
            AdObject adObject2;
            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType2;
            UnityAdsLoadOptions unityAdsLoadOptions2;
            String str4;
            ByteString byteString2;
            Context context2;
            UnityAdsLoadOptions unityAdsLoadOptions3;
            ByteString byteString3;
            boolean z;
            int i10;
            Object obj3;
            long j3;
            Object objRequest$default;
            Object obj4;
            AndroidLoad androidLoad2;
            UnityAdsLoadOptions unityAdsLoadOptions4;
            Object objInvoke2;
            int i11;
            String str5;
            HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup;
            AdObject adObject3;
            ByteString byteString4;
            Object obj5;
            AndroidLoad androidLoad3;
            int i12;
            Context context3;
            ?? r14;
            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType3;
            long j4;
            int i13;
            int i14;
            int i15;
            Context context4;
            String str6;
            ByteString byteString5;
            ?? r25;
            Object obj6;
            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType4;
            UnityAdsLoadOptions unityAdsLoadOptions5;
            HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup2;
            Object objRequest$default2;
            Object obj7;
            AndroidLoad androidLoad4;
            AdObject adObject4;
            ?? r10;
            ByteString byteString6;
            Object objInvoke3;
            Object objM806constructorimpl;
            ?? r11;
            AdObject adObject5;
            ?? r6;
            Object obj8;
            Object value;
            String str7;
            Throwable thM809exceptionOrNullimpl;
            ByteString errorTokenOrNull;
            UniversalResponseOuterClass.UniversalResponse universalResponse;
            AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse adPlayerConfigResponse;
            AdResponseKt.Dsl dsl_create;
            ByteString adData;
            AdResponseOuterClass.AdResponse adResponse_build;
            ErrorOuterClass.PublicErrorCode errorCode;
            String loadErrorMsg;
            ?? r9;
            ?? r24;
            long jB;
            Context context5;
            String str8;
            ByteString byteString7;
            HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup3;
            ?? r26;
            long j5;
            Object obj9;
            Object objM806constructorimpl2;
            ?? r15;
            AdObject adObject6;
            long j6;
            LoadResult success;
            AdObject ad;
            Object obj10;
            ?? r16;
            ?? r17;
            int i16;
            ?? r18;
            ?? r19;
            int i17;
            boolean z2;
            AnonymousClass2 anonymousClass2;
            Object obj11;
            Object value2;
            String str9;
            Throwable thM809exceptionOrNullimpl2;
            ByteString errorTokenOrNull2;
            long j7;
            long jB2;
            long j8;
            Object obj12;
            Object obj13;
            Context context6;
            AndroidLoad androidLoad5;
            Object obj14;
            AnonymousClass2 anonymousClass3 = this;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i18 = anonymousClass3.label;
            ?? r1 = 3;
            ?? r20 = 2;
            try {
                if (i18 != 0) {
                    try {
                        if (i18 == 1) {
                            int i19 = anonymousClass3.I$2;
                            long j9 = anonymousClass3.J$0;
                            int i20 = anonymousClass3.I$1;
                            int i21 = anonymousClass3.I$0;
                            AdObject adObject7 = (AdObject) anonymousClass3.L$7;
                            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType5 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) anonymousClass3.L$6;
                            Context context7 = (Context) anonymousClass3.L$4;
                            UnityAdsLoadOptions unityAdsLoadOptions6 = (UnityAdsLoadOptions) anonymousClass3.L$3;
                            String str10 = (String) anonymousClass3.L$2;
                            ByteString byteString8 = (ByteString) anonymousClass3.L$1;
                            AndroidLoad androidLoad6 = (AndroidLoad) anonymousClass3.L$0;
                            kotlin.b.b(obj);
                            str = "native_load_config_failure_time";
                            str2 = "native_load_config_success_time";
                            i5 = i21;
                            adObject = adObject7;
                            str3 = str10;
                            byteString = byteString8;
                            i6 = i19;
                            diagnosticAdType = diagnosticAdType5;
                            objInvoke = obj;
                            i4 = i20;
                            obj2 = coroutine_suspended;
                            androidLoad = androidLoad6;
                            context = context7;
                            unityAdsLoadOptions = unityAdsLoadOptions6;
                            j = j9;
                            try {
                                UniversalRequestOuterClass.UniversalRequest universalRequest = (UniversalRequestOuterClass.UniversalRequest) objInvoke;
                                RequestPolicy requestPolicyInvoke = androidLoad.getRequestPolicy.invoke();
                                yca.a.getClass();
                                bn6.a.getClass();
                                byteString3 = byteString;
                                jB2 = bn6.b();
                                try {
                                    px8 px8Var = Result.Companion;
                                    GatewayClient gatewayClient = androidLoad.gatewayClient;
                                    OperationType operationType = OperationType.LOAD;
                                    anonymousClass3.L$0 = androidLoad;
                                    obj13 = obj2;
                                    try {
                                        anonymousClass3.L$1 = byteString3;
                                        anonymousClass3.L$2 = str3;
                                        anonymousClass3.L$3 = unityAdsLoadOptions;
                                        anonymousClass3.L$4 = context;
                                        anonymousClass3.L$5 = diagnosticAdType;
                                        anonymousClass3.L$6 = adObject;
                                        context6 = context;
                                        try {
                                            anonymousClass3.L$7 = null;
                                            anonymousClass3.I$0 = i5;
                                            anonymousClass3.I$1 = i4;
                                            anonymousClass3.J$0 = j;
                                            anonymousClass3.I$2 = i6;
                                            anonymousClass3.J$1 = jB2;
                                            anonymousClass3.label = 2;
                                            j8 = jB2;
                                            unityAdsLoadOptions3 = unityAdsLoadOptions;
                                            i10 = i6;
                                            obj12 = obj13;
                                            z = true;
                                            context2 = context6;
                                            byteString3 = byteString3;
                                            str4 = str3;
                                            try {
                                                objRequest$default = GatewayClient.DefaultImpls.request$default(gatewayClient, null, universalRequest, requestPolicyInvoke, operationType, anonymousClass3, 1, null);
                                                if (objRequest$default == obj12) {
                                                    return obj12;
                                                }
                                                i8 = i4;
                                                j7 = j;
                                                diagnosticAdType2 = diagnosticAdType;
                                                unityAdsLoadOptions2 = unityAdsLoadOptions3;
                                                i7 = i10 == true ? 1 : 0;
                                                byteString2 = byteString3;
                                                j2 = j8;
                                                i9 = i5;
                                                adObject2 = adObject;
                                                androidLoad2 = androidLoad;
                                                obj4 = obj12;
                                                objM806constructorimpl2 = Result.m806constructorimpl((UniversalResponseOuterClass.UniversalResponse) objRequest$default);
                                                adObject6 = adObject2;
                                                byteString3 = byteString2;
                                                i10 = i7;
                                                i3 = i8;
                                                i2 = i9;
                                                j6 = j7;
                                                r15 = androidLoad2;
                                                obj11 = obj4;
                                                cda cdaVar = new cda(Result.m805boximpl(objM806constructorimpl2), xca.b(j2), null);
                                                Object obj15 = cdaVar.a;
                                                value2 = ((Result) obj15).getValue();
                                                long j10 = cdaVar.b;
                                                SendDiagnosticEvent sendDiagnosticEvent = ((AndroidLoad) r15).sendDiagnosticEvent;
                                                if (Result.m813isSuccessimpl(value2)) {
                                                    str9 = str2;
                                                } else {
                                                    str9 = str;
                                                }
                                                Double dBoxDouble = Boxing.boxDouble(d33.j(j10, DurationUnit.MILLISECONDS));
                                                thM809exceptionOrNullimpl2 = Result.m809exceptionOrNullimpl(value2);
                                                if (thM809exceptionOrNullimpl2 != null) {
                                                    errorTokenOrNull2 = ErrorExtensionsKt.getErrorTokenOrNull(thM809exceptionOrNullimpl2);
                                                } else {
                                                    errorTokenOrNull2 = null;
                                                }
                                                SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, str9, dBoxDouble, (Map) null, (Map) null, adObject6, (Integer) null, errorTokenOrNull2, (MediationInfo) null, 172, (Object) null);
                                                Object value3 = ((Result) obj15).getValue();
                                                kotlin.b.b(value3);
                                                adResponse_build = ((UniversalResponseOuterClass.UniversalResponse) value3).getPayload().getAdResponse();
                                                r17 = j6;
                                                r16 = r15;
                                                obj10 = obj11;
                                                i16 = i3;
                                                UnityAdsLoadOptions unityAdsLoadOptions7 = unityAdsLoadOptions2;
                                                byteString6 = byteString3;
                                                AdResponseOuterClass.AdResponse adResponse = adResponse_build;
                                                r18 = r16;
                                                r19 = r17;
                                                DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType6 = diagnosticAdType2;
                                                i17 = i2;
                                                Context context8 = context2;
                                                HandleGatewayAdResponse handleGatewayAdResponse = ((AndroidLoad) r18).handleGatewayAdResponse;
                                                adResponse.getClass();
                                                if (i10 != 0) {
                                                    z2 = z;
                                                } else {
                                                    z2 = false;
                                                }
                                                anonymousClass3.L$0 = r18;
                                                anonymousClass3.L$1 = byteString6;
                                                anonymousClass3.L$2 = null;
                                                anonymousClass3.L$3 = null;
                                                anonymousClass3.L$4 = null;
                                                anonymousClass3.L$5 = null;
                                                anonymousClass3.L$6 = null;
                                                anonymousClass3.L$7 = null;
                                                anonymousClass3.L$8 = null;
                                                anonymousClass3.I$0 = i17 == true ? 1 : 0;
                                                anonymousClass3.I$1 = i16;
                                                anonymousClass3.J$0 = r19;
                                                anonymousClass3.label = 5;
                                                anonymousClass2 = anonymousClass3;
                                                objInvoke3 = handleGatewayAdResponse.invoke(unityAdsLoadOptions7, byteString6, adResponse, context8, str4, diagnosticAdType6, z2, false, anonymousClass2);
                                                anonymousClass3 = anonymousClass2;
                                                if (objInvoke3 == obj10) {
                                                    return obj10;
                                                }
                                                i3 = i16;
                                                i2 = i17 == true ? 1 : 0;
                                                r20 = r18;
                                                r10 = r19;
                                                success = (LoadResult) objInvoke3;
                                                if (success instanceof LoadResult.Success) {
                                                    ad = ((AndroidLoad) r20).adRepository.getAd(byteString6);
                                                    if (ad == null) {
                                                        success = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, LoadResult.MSG_AD_OBJECT, null, "ad_object_not_found", null, null, 52, null);
                                                    } else {
                                                        success = new LoadResult.Success(ad);
                                                    }
                                                } else if (!(success instanceof LoadResult.Failure)) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                r12 = r10;
                                                loadResultHandleGatewayException = success;
                                                r7 = i2;
                                                i4 = i3;
                                            } catch (Throwable th) {
                                                th = th;
                                                i2 = i5;
                                                r20 = androidLoad;
                                                i3 = i4;
                                                j2 = j8;
                                                j3 = j;
                                                obj3 = obj12;
                                                px8 px8Var2 = Result.Companion;
                                                objM806constructorimpl2 = Result.m806constructorimpl(new Result.Failure(th));
                                                r15 = r20;
                                                adObject6 = adObject;
                                                j6 = j3;
                                                diagnosticAdType2 = diagnosticAdType;
                                                unityAdsLoadOptions2 = unityAdsLoadOptions3;
                                                obj11 = obj3;
                                                cda cdaVar2 = new cda(Result.m805boximpl(objM806constructorimpl2), xca.b(j2), null);
                                                Object obj16 = cdaVar2.a;
                                                value2 = ((Result) obj16).getValue();
                                                long j11 = cdaVar2.b;
                                                SendDiagnosticEvent sendDiagnosticEvent2 = ((AndroidLoad) r15).sendDiagnosticEvent;
                                                if (Result.m813isSuccessimpl(value2)) {
                                                    str9 = str2;
                                                } else {
                                                    str9 = str;
                                                }
                                                Double dBoxDouble2 = Boxing.boxDouble(d33.j(j11, DurationUnit.MILLISECONDS));
                                                thM809exceptionOrNullimpl2 = Result.m809exceptionOrNullimpl(value2);
                                                if (thM809exceptionOrNullimpl2 != null) {
                                                    errorTokenOrNull2 = ErrorExtensionsKt.getErrorTokenOrNull(thM809exceptionOrNullimpl2);
                                                } else {
                                                    errorTokenOrNull2 = null;
                                                }
                                                SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent2, str9, dBoxDouble2, (Map) null, (Map) null, adObject6, (Integer) null, errorTokenOrNull2, (MediationInfo) null, 172, (Object) null);
                                                Object value4 = ((Result) obj16).getValue();
                                                kotlin.b.b(value4);
                                                adResponse_build = ((UniversalResponseOuterClass.UniversalResponse) value4).getPayload().getAdResponse();
                                                r17 = j6;
                                                r16 = r15;
                                                obj10 = obj11;
                                                i16 = i3;
                                                UnityAdsLoadOptions unityAdsLoadOptions8 = unityAdsLoadOptions2;
                                                byteString6 = byteString3;
                                                AdResponseOuterClass.AdResponse adResponse2 = adResponse_build;
                                                r18 = r16;
                                                r19 = r17;
                                                DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType7 = diagnosticAdType2;
                                                i17 = i2;
                                                Context context9 = context2;
                                                HandleGatewayAdResponse handleGatewayAdResponse2 = ((AndroidLoad) r18).handleGatewayAdResponse;
                                                adResponse2.getClass();
                                                if (i10 != 0) {
                                                    z2 = z;
                                                } else {
                                                    z2 = false;
                                                }
                                                anonymousClass3.L$0 = r18;
                                                anonymousClass3.L$1 = byteString6;
                                                anonymousClass3.L$2 = null;
                                                anonymousClass3.L$3 = null;
                                                anonymousClass3.L$4 = null;
                                                anonymousClass3.L$5 = null;
                                                anonymousClass3.L$6 = null;
                                                anonymousClass3.L$7 = null;
                                                anonymousClass3.L$8 = null;
                                                anonymousClass3.I$0 = i17 == true ? 1 : 0;
                                                anonymousClass3.I$1 = i16;
                                                anonymousClass3.J$0 = r19;
                                                anonymousClass3.label = 5;
                                                anonymousClass2 = anonymousClass3;
                                                objInvoke3 = handleGatewayAdResponse2.invoke(unityAdsLoadOptions8, byteString6, adResponse2, context9, str4, diagnosticAdType7, z2, false, anonymousClass2);
                                                anonymousClass3 = anonymousClass2;
                                                if (objInvoke3 == obj10) {
                                                    return obj10;
                                                }
                                                i3 = i16;
                                                i2 = i17 == true ? 1 : 0;
                                                r20 = r18;
                                                r10 = r19;
                                                success = (LoadResult) objInvoke3;
                                                if (success instanceof LoadResult.Success) {
                                                    ad = ((AndroidLoad) r20).adRepository.getAd(byteString6);
                                                    if (ad == null) {
                                                        success = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, LoadResult.MSG_AD_OBJECT, null, "ad_object_not_found", null, null, 52, null);
                                                    } else {
                                                        success = new LoadResult.Success(ad);
                                                    }
                                                } else if (!(success instanceof LoadResult.Failure)) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                r12 = r10;
                                                loadResultHandleGatewayException = success;
                                                r7 = i2;
                                                i4 = i3;
                                                failure = loadResultHandleGatewayException;
                                                r8 = r7;
                                                r13 = r12;
                                                if (r8 == 0) {
                                                    anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) TimeExtensionsKt.elapsedMillis(new xca(r13)));
                                                    if (failure instanceof LoadResult.Success) {
                                                        anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                                    } else {
                                                        if (failure instanceof LoadResult.Failure) {
                                                            l2c.g();
                                                            return null;
                                                        }
                                                        anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                                        if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                            anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                                        }
                                                    }
                                                }
                                                return failure;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            unityAdsLoadOptions3 = unityAdsLoadOptions;
                                            str4 = str3;
                                            j8 = jB2;
                                            i10 = i6;
                                            context2 = context6;
                                            obj12 = obj13;
                                            z = true;
                                            byteString3 = byteString3;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        context2 = context;
                                        unityAdsLoadOptions3 = unityAdsLoadOptions;
                                        byteString3 = byteString3;
                                        str4 = str3;
                                        j8 = jB2;
                                        i10 = i6;
                                        obj12 = obj13;
                                        z = true;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    context2 = context;
                                    unityAdsLoadOptions3 = unityAdsLoadOptions;
                                    str4 = str3;
                                    j8 = jB2;
                                    i10 = i6;
                                    z = true;
                                    obj12 = obj2;
                                }
                            } catch (UnityAdsNetworkException e) {
                                e = e;
                                i2 = i5;
                                obj9 = androidLoad;
                                j5 = j;
                                r20 = obj9;
                                j3 = j5;
                                i3 = i4;
                                r1 = j3;
                                r12 = r1;
                                loadResultHandleGatewayException = r20.handleGatewayException(e);
                                i4 = i3;
                                r7 = i2;
                                failure = loadResultHandleGatewayException;
                                r8 = r7;
                                r13 = r12;
                                if (r8 == 0) {
                                    anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) TimeExtensionsKt.elapsedMillis(new xca(r13)));
                                    if (failure instanceof LoadResult.Success) {
                                        anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                    } else {
                                        if (failure instanceof LoadResult.Failure) {
                                            l2c.g();
                                            return null;
                                        }
                                        anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                        if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                            anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                        }
                                    }
                                }
                                return failure;
                            }
                        } else if (i18 == 2) {
                            j2 = anonymousClass3.J$1;
                            i7 = anonymousClass3.I$2;
                            long j12 = anonymousClass3.J$0;
                            i8 = anonymousClass3.I$1;
                            i9 = anonymousClass3.I$0;
                            adObject2 = (AdObject) anonymousClass3.L$6;
                            diagnosticAdType2 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) anonymousClass3.L$5;
                            Context context10 = (Context) anonymousClass3.L$4;
                            unityAdsLoadOptions2 = (UnityAdsLoadOptions) anonymousClass3.L$3;
                            str4 = (String) anonymousClass3.L$2;
                            byteString2 = (ByteString) anonymousClass3.L$1;
                            AndroidLoad androidLoad7 = (AndroidLoad) anonymousClass3.L$0;
                            try {
                                kotlin.b.b(obj);
                                objRequest$default = obj;
                                str2 = "native_load_config_success_time";
                                context2 = context10;
                                z = true;
                                obj4 = coroutine_suspended;
                                androidLoad2 = androidLoad7;
                                str = "native_load_config_failure_time";
                                j7 = j12;
                                try {
                                    objM806constructorimpl2 = Result.m806constructorimpl((UniversalResponseOuterClass.UniversalResponse) objRequest$default);
                                    adObject6 = adObject2;
                                    byteString3 = byteString2;
                                    i10 = i7;
                                    i3 = i8;
                                    i2 = i9;
                                    j6 = j7;
                                    r15 = androidLoad2;
                                    obj11 = obj4;
                                } catch (Throwable th5) {
                                    th = th5;
                                    adObject = adObject2;
                                    unityAdsLoadOptions3 = unityAdsLoadOptions2;
                                    byteString3 = byteString2;
                                    i10 = i7;
                                    i3 = i8;
                                    i2 = i9;
                                    diagnosticAdType = diagnosticAdType2;
                                    j3 = j7;
                                    r20 = androidLoad2;
                                    obj3 = obj4;
                                    try {
                                        px8 px8Var3 = Result.Companion;
                                        objM806constructorimpl2 = Result.m806constructorimpl(new Result.Failure(th));
                                        r15 = r20;
                                        adObject6 = adObject;
                                        j6 = j3;
                                        diagnosticAdType2 = diagnosticAdType;
                                        unityAdsLoadOptions2 = unityAdsLoadOptions3;
                                        obj11 = obj3;
                                    } catch (UnityAdsNetworkException e2) {
                                        e = e2;
                                        r1 = j3;
                                        r12 = r1;
                                        loadResultHandleGatewayException = r20.handleGatewayException(e);
                                        i4 = i3;
                                        r7 = i2;
                                        failure = loadResultHandleGatewayException;
                                        r8 = r7;
                                        r13 = r12;
                                        if (r8 == 0) {
                                            anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) TimeExtensionsKt.elapsedMillis(new xca(r13)));
                                            if (failure instanceof LoadResult.Success) {
                                                anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                            } else {
                                                if (failure instanceof LoadResult.Failure) {
                                                    l2c.g();
                                                    return null;
                                                }
                                                anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                                if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                    anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                                }
                                            }
                                        }
                                        return failure;
                                    }
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                str2 = "native_load_config_success_time";
                                adObject = adObject2;
                                context2 = context10;
                                unityAdsLoadOptions3 = unityAdsLoadOptions2;
                                byteString3 = byteString2;
                                z = true;
                                i10 = i7;
                                i3 = i8;
                                obj3 = coroutine_suspended;
                                i2 = i9;
                                diagnosticAdType = diagnosticAdType2;
                                j3 = j12;
                                r20 = androidLoad7;
                                str = "native_load_config_failure_time";
                                px8 px8Var4 = Result.Companion;
                                objM806constructorimpl2 = Result.m806constructorimpl(new Result.Failure(th));
                                r15 = r20;
                                adObject6 = adObject;
                                j6 = j3;
                                diagnosticAdType2 = diagnosticAdType;
                                unityAdsLoadOptions2 = unityAdsLoadOptions3;
                                obj11 = obj3;
                                cda cdaVar3 = new cda(Result.m805boximpl(objM806constructorimpl2), xca.b(j2), null);
                                Object obj17 = cdaVar3.a;
                                value2 = ((Result) obj17).getValue();
                                long j13 = cdaVar3.b;
                                SendDiagnosticEvent sendDiagnosticEvent3 = ((AndroidLoad) r15).sendDiagnosticEvent;
                                if (Result.m813isSuccessimpl(value2)) {
                                    str9 = str2;
                                } else {
                                    str9 = str;
                                }
                                Double dBoxDouble3 = Boxing.boxDouble(d33.j(j13, DurationUnit.MILLISECONDS));
                                thM809exceptionOrNullimpl2 = Result.m809exceptionOrNullimpl(value2);
                                if (thM809exceptionOrNullimpl2 != null) {
                                    errorTokenOrNull2 = ErrorExtensionsKt.getErrorTokenOrNull(thM809exceptionOrNullimpl2);
                                } else {
                                    errorTokenOrNull2 = null;
                                }
                                SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent3, str9, dBoxDouble3, (Map) null, (Map) null, adObject6, (Integer) null, errorTokenOrNull2, (MediationInfo) null, 172, (Object) null);
                                Object value5 = ((Result) obj17).getValue();
                                kotlin.b.b(value5);
                                adResponse_build = ((UniversalResponseOuterClass.UniversalResponse) value5).getPayload().getAdResponse();
                                r17 = j6;
                                r16 = r15;
                                obj10 = obj11;
                                i16 = i3;
                                UnityAdsLoadOptions unityAdsLoadOptions9 = unityAdsLoadOptions2;
                                byteString6 = byteString3;
                                AdResponseOuterClass.AdResponse adResponse3 = adResponse_build;
                                r18 = r16;
                                r19 = r17;
                                DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType8 = diagnosticAdType2;
                                i17 = i2;
                                Context context11 = context2;
                                HandleGatewayAdResponse handleGatewayAdResponse3 = ((AndroidLoad) r18).handleGatewayAdResponse;
                                adResponse3.getClass();
                                if (i10 != 0) {
                                    z2 = z;
                                } else {
                                    z2 = false;
                                }
                                anonymousClass3.L$0 = r18;
                                anonymousClass3.L$1 = byteString6;
                                anonymousClass3.L$2 = null;
                                anonymousClass3.L$3 = null;
                                anonymousClass3.L$4 = null;
                                anonymousClass3.L$5 = null;
                                anonymousClass3.L$6 = null;
                                anonymousClass3.L$7 = null;
                                anonymousClass3.L$8 = null;
                                anonymousClass3.I$0 = i17 == true ? 1 : 0;
                                anonymousClass3.I$1 = i16;
                                anonymousClass3.J$0 = r19;
                                anonymousClass3.label = 5;
                                anonymousClass2 = anonymousClass3;
                                objInvoke3 = handleGatewayAdResponse3.invoke(unityAdsLoadOptions9, byteString6, adResponse3, context11, str4, diagnosticAdType8, z2, false, anonymousClass2);
                                anonymousClass3 = anonymousClass2;
                                if (objInvoke3 == obj10) {
                                    return obj10;
                                }
                                i3 = i16;
                                i2 = i17 == true ? 1 : 0;
                                r20 = r18;
                                r10 = r19;
                                success = (LoadResult) objInvoke3;
                                if (success instanceof LoadResult.Success) {
                                    ad = ((AndroidLoad) r20).adRepository.getAd(byteString6);
                                    if (ad == null) {
                                        success = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, LoadResult.MSG_AD_OBJECT, null, "ad_object_not_found", null, null, 52, null);
                                    } else {
                                        success = new LoadResult.Success(ad);
                                    }
                                } else if (!(success instanceof LoadResult.Failure)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                r12 = r10;
                                loadResultHandleGatewayException = success;
                                r7 = i2;
                                i4 = i3;
                                failure = loadResultHandleGatewayException;
                                r8 = r7;
                                r13 = r12;
                                if (r8 == 0) {
                                    anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) TimeExtensionsKt.elapsedMillis(new xca(r13)));
                                    if (failure instanceof LoadResult.Success) {
                                        anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                    } else {
                                        if (failure instanceof LoadResult.Failure) {
                                            l2c.g();
                                            return null;
                                        }
                                        anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                        if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                            anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                        }
                                    }
                                }
                                return failure;
                            }
                            cda cdaVar4 = new cda(Result.m805boximpl(objM806constructorimpl2), xca.b(j2), null);
                            Object obj18 = cdaVar4.a;
                            value2 = ((Result) obj18).getValue();
                            long j14 = cdaVar4.b;
                            SendDiagnosticEvent sendDiagnosticEvent4 = ((AndroidLoad) r15).sendDiagnosticEvent;
                            if (Result.m813isSuccessimpl(value2)) {
                                str9 = str2;
                            } else {
                                str9 = str;
                            }
                            Double dBoxDouble4 = Boxing.boxDouble(d33.j(j14, DurationUnit.MILLISECONDS));
                            thM809exceptionOrNullimpl2 = Result.m809exceptionOrNullimpl(value2);
                            if (thM809exceptionOrNullimpl2 != null) {
                                errorTokenOrNull2 = ErrorExtensionsKt.getErrorTokenOrNull(thM809exceptionOrNullimpl2);
                            } else {
                                errorTokenOrNull2 = null;
                            }
                            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent4, str9, dBoxDouble4, (Map) null, (Map) null, adObject6, (Integer) null, errorTokenOrNull2, (MediationInfo) null, 172, (Object) null);
                            Object value6 = ((Result) obj18).getValue();
                            kotlin.b.b(value6);
                            adResponse_build = ((UniversalResponseOuterClass.UniversalResponse) value6).getPayload().getAdResponse();
                            r17 = j6;
                            r16 = r15;
                            obj10 = obj11;
                            i16 = i3;
                            UnityAdsLoadOptions unityAdsLoadOptions10 = unityAdsLoadOptions2;
                            byteString6 = byteString3;
                            AdResponseOuterClass.AdResponse adResponse4 = adResponse_build;
                            r18 = r16;
                            r19 = r17;
                            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType9 = diagnosticAdType2;
                            i17 = i2;
                            Context context12 = context2;
                            HandleGatewayAdResponse handleGatewayAdResponse4 = ((AndroidLoad) r18).handleGatewayAdResponse;
                            adResponse4.getClass();
                            if (i10 != 0) {
                                z2 = z;
                            } else {
                                z2 = false;
                            }
                            anonymousClass3.L$0 = r18;
                            anonymousClass3.L$1 = byteString6;
                            anonymousClass3.L$2 = null;
                            anonymousClass3.L$3 = null;
                            anonymousClass3.L$4 = null;
                            anonymousClass3.L$5 = null;
                            anonymousClass3.L$6 = null;
                            anonymousClass3.L$7 = null;
                            anonymousClass3.L$8 = null;
                            anonymousClass3.I$0 = i17 == true ? 1 : 0;
                            anonymousClass3.I$1 = i16;
                            anonymousClass3.J$0 = r19;
                            anonymousClass3.label = 5;
                            anonymousClass2 = anonymousClass3;
                            objInvoke3 = handleGatewayAdResponse4.invoke(unityAdsLoadOptions10, byteString6, adResponse4, context12, str4, diagnosticAdType9, z2, false, anonymousClass2);
                            anonymousClass3 = anonymousClass2;
                            if (objInvoke3 == obj10) {
                                return obj10;
                            }
                            i3 = i16;
                            i2 = i17 == true ? 1 : 0;
                            r20 = r18;
                            r10 = r19;
                            success = (LoadResult) objInvoke3;
                            if (success instanceof LoadResult.Success) {
                                ad = ((AndroidLoad) r20).adRepository.getAd(byteString6);
                                if (ad == null) {
                                    success = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, LoadResult.MSG_AD_OBJECT, null, "ad_object_not_found", null, null, 52, null);
                                } else {
                                    success = new LoadResult.Success(ad);
                                }
                            } else if (!(success instanceof LoadResult.Failure)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            r12 = r10;
                            loadResultHandleGatewayException = success;
                            r7 = i2;
                            i4 = i3;
                        } else if (i18 != 3) {
                            try {
                                if (i18 == 4) {
                                    j4 = anonymousClass3.J$1;
                                    i13 = anonymousClass3.I$2;
                                    long j15 = anonymousClass3.J$0;
                                    i14 = anonymousClass3.I$1;
                                    i15 = anonymousClass3.I$0;
                                    AdObject adObject8 = (AdObject) anonymousClass3.L$7;
                                    DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType10 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) anonymousClass3.L$6;
                                    context4 = (Context) anonymousClass3.L$5;
                                    UnityAdsLoadOptions unityAdsLoadOptions11 = (UnityAdsLoadOptions) anonymousClass3.L$4;
                                    str6 = (String) anonymousClass3.L$3;
                                    byteString5 = (ByteString) anonymousClass3.L$2;
                                    HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup4 = (HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup) anonymousClass3.L$1;
                                    AndroidLoad androidLoad8 = (AndroidLoad) anonymousClass3.L$0;
                                    try {
                                        kotlin.b.b(obj);
                                        objRequest$default2 = obj;
                                        obj7 = coroutine_suspended;
                                        z = true;
                                        diagnosticAdType4 = diagnosticAdType10;
                                        unityAdsLoadOptions5 = unityAdsLoadOptions11;
                                        androidLoad4 = androidLoad8;
                                        str2 = "native_load_config_success_time";
                                        headerBiddingAdMarkup2 = headerBiddingAdMarkup4;
                                        str = "native_load_config_failure_time";
                                        adObject4 = adObject8;
                                        r9 = j15;
                                        try {
                                            objM806constructorimpl = Result.m806constructorimpl((UniversalResponseOuterClass.UniversalResponse) objRequest$default2);
                                            ByteString byteString9 = byteString5;
                                            i10 = i13;
                                            i3 = i14;
                                            i2 = i15;
                                            unityAdsLoadOptions2 = unityAdsLoadOptions5;
                                            byteString3 = byteString9;
                                            adObject5 = adObject4;
                                            context2 = context4;
                                            str4 = str6;
                                            diagnosticAdType2 = diagnosticAdType4;
                                            r6 = r9;
                                            r11 = androidLoad4;
                                            obj8 = obj7;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            AdObject adObject9 = adObject4;
                                            i12 = i13;
                                            i3 = i14;
                                            i2 = i15;
                                            adObject3 = adObject9;
                                            r25 = r9;
                                            r20 = androidLoad4;
                                            obj6 = obj7;
                                            try {
                                                px8 px8Var5 = Result.Companion;
                                                objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
                                                r11 = r20;
                                                adObject5 = adObject3;
                                                unityAdsLoadOptions2 = unityAdsLoadOptions5;
                                                r6 = r25;
                                                byteString3 = byteString5;
                                                i10 = i12;
                                                diagnosticAdType2 = diagnosticAdType4;
                                                context2 = context4;
                                                str4 = str6;
                                                obj8 = obj6;
                                            } catch (UnityAdsNetworkException e3) {
                                                e = e3;
                                                r1 = r25;
                                                r12 = r1;
                                                loadResultHandleGatewayException = r20.handleGatewayException(e);
                                                i4 = i3;
                                                r7 = i2;
                                                failure = loadResultHandleGatewayException;
                                                r8 = r7;
                                                r13 = r12;
                                                if (r8 == 0) {
                                                    anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) TimeExtensionsKt.elapsedMillis(new xca(r13)));
                                                    if (failure instanceof LoadResult.Success) {
                                                        anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                                    } else {
                                                        if (failure instanceof LoadResult.Failure) {
                                                            l2c.g();
                                                            return null;
                                                        }
                                                        anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                                        if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                            anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                                        }
                                                    }
                                                }
                                                return failure;
                                            }
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        r25 = j15;
                                        obj6 = coroutine_suspended;
                                        z = true;
                                        diagnosticAdType4 = diagnosticAdType10;
                                        unityAdsLoadOptions5 = unityAdsLoadOptions11;
                                        r20 = androidLoad8;
                                        str2 = "native_load_config_success_time";
                                        headerBiddingAdMarkup2 = headerBiddingAdMarkup4;
                                        str = "native_load_config_failure_time";
                                        i12 = i13;
                                        i3 = i14;
                                        i2 = i15;
                                        adObject3 = adObject8;
                                        px8 px8Var6 = Result.Companion;
                                        objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
                                        r11 = r20;
                                        adObject5 = adObject3;
                                        unityAdsLoadOptions2 = unityAdsLoadOptions5;
                                        r6 = r25;
                                        byteString3 = byteString5;
                                        i10 = i12;
                                        diagnosticAdType2 = diagnosticAdType4;
                                        context2 = context4;
                                        str4 = str6;
                                        obj8 = obj6;
                                        cda cdaVar5 = new cda(Result.m805boximpl(objM806constructorimpl), xca.b(j4), null);
                                        Object obj19 = cdaVar5.a;
                                        value = ((Result) obj19).getValue();
                                        long j16 = cdaVar5.b;
                                        SendDiagnosticEvent sendDiagnosticEvent5 = ((AndroidLoad) r11).sendDiagnosticEvent;
                                        if (Result.m813isSuccessimpl(value)) {
                                            str7 = str2;
                                        } else {
                                            str7 = str;
                                        }
                                        Double dBoxDouble5 = Boxing.boxDouble(d33.j(j16, DurationUnit.MILLISECONDS));
                                        thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(value);
                                        if (thM809exceptionOrNullimpl != null) {
                                            errorTokenOrNull = ErrorExtensionsKt.getErrorTokenOrNull(thM809exceptionOrNullimpl);
                                        } else {
                                            errorTokenOrNull = null;
                                        }
                                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent5, str7, dBoxDouble5, (Map) null, (Map) null, adObject5, (Integer) null, errorTokenOrNull, (MediationInfo) null, 172, (Object) null);
                                        Object value7 = ((Result) obj19).getValue();
                                        kotlin.b.b(value7);
                                        universalResponse = (UniversalResponseOuterClass.UniversalResponse) value7;
                                        if (universalResponse.hasError()) {
                                            ErrorOuterClass.PublicErrorCode errorCode2 = universalResponse.getError().getErrorCode();
                                            errorCode2.getClass();
                                            errorCode = universalResponse.getError().getErrorCode();
                                            if (errorCode != null) {
                                                loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                                            } else {
                                                loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                                            }
                                            String str11 = loadErrorMsg;
                                            String errorText = universalResponse.getError().getErrorText();
                                            ErrorOuterClass.Error error = universalResponse.getError();
                                            error.getClass();
                                            i4 = i3;
                                            r13 = r6;
                                            failure = new LoadResult.Failure(errorCode2, str11, null, "gateway", errorText, ErrorExtensionsKt.getErrorTokenOrNull(error), 4, null);
                                            r8 = i2;
                                        } else {
                                            adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                                            AdResponseKt.Dsl.Companion companion = AdResponseKt.Dsl.INSTANCE;
                                            AdResponseOuterClass.AdResponse.Builder builderNewBuilder = AdResponseOuterClass.AdResponse.newBuilder();
                                            builderNewBuilder.getClass();
                                            dsl_create = companion._create(builderNewBuilder);
                                            ByteString adData2 = headerBiddingAdMarkup2.getAdData();
                                            adData2.getClass();
                                            dsl_create.setAdData(adData2);
                                            dsl_create.setAdDataVersion(headerBiddingAdMarkup2.getAdDataVersion());
                                            ByteString trackingToken = adPlayerConfigResponse.getTrackingToken();
                                            trackingToken.getClass();
                                            dsl_create.setTrackingToken(trackingToken);
                                            ByteString impressionConfiguration = adPlayerConfigResponse.getImpressionConfiguration();
                                            impressionConfiguration.getClass();
                                            dsl_create.setImpressionConfiguration(impressionConfiguration);
                                            dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                                            WebviewConfiguration.WebViewConfiguration webviewConfiguration = adPlayerConfigResponse.getWebviewConfiguration();
                                            webviewConfiguration.getClass();
                                            dsl_create.setWebviewConfiguration(webviewConfiguration);
                                            ByteString adDataRefreshToken = adPlayerConfigResponse.getAdDataRefreshToken();
                                            adDataRefreshToken.getClass();
                                            dsl_create.setAdDataRefreshToken(adDataRefreshToken);
                                            CampaignMetadataOuterClass.CampaignMetadata campaignMetadata = adPlayerConfigResponse.getCampaignMetadata();
                                            campaignMetadata.getClass();
                                            dsl_create.setCampaignMetadata(campaignMetadata);
                                            if (adPlayerConfigResponse.hasError()) {
                                                ErrorOuterClass.Error error2 = adPlayerConfigResponse.getError();
                                                error2.getClass();
                                                dsl_create.setError(error2);
                                            }
                                            adData = adPlayerConfigResponse.getAdData();
                                            adData.getClass();
                                            if (ByteStringsKt.isNotEmpty(adData)) {
                                                ByteString adData3 = adPlayerConfigResponse.getAdData();
                                                adData3.getClass();
                                                dsl_create.setAdData(adData3);
                                                dsl_create.setAdDataVersion(adPlayerConfigResponse.getAdDataVersion());
                                            }
                                            adResponse_build = dsl_create._build();
                                            r17 = r6;
                                            r16 = r11;
                                            obj10 = obj8;
                                            i16 = i3;
                                            UnityAdsLoadOptions unityAdsLoadOptions12 = unityAdsLoadOptions2;
                                            byteString6 = byteString3;
                                            AdResponseOuterClass.AdResponse adResponse5 = adResponse_build;
                                            r18 = r16;
                                            r19 = r17;
                                            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType11 = diagnosticAdType2;
                                            i17 = i2;
                                            Context context13 = context2;
                                            try {
                                                HandleGatewayAdResponse handleGatewayAdResponse5 = ((AndroidLoad) r18).handleGatewayAdResponse;
                                                adResponse5.getClass();
                                                if (i10 != 0) {
                                                    z2 = z;
                                                } else {
                                                    z2 = false;
                                                }
                                                anonymousClass3.L$0 = r18;
                                                anonymousClass3.L$1 = byteString6;
                                                anonymousClass3.L$2 = null;
                                                anonymousClass3.L$3 = null;
                                                anonymousClass3.L$4 = null;
                                                anonymousClass3.L$5 = null;
                                                anonymousClass3.L$6 = null;
                                                anonymousClass3.L$7 = null;
                                                anonymousClass3.L$8 = null;
                                                anonymousClass3.I$0 = i17 == true ? 1 : 0;
                                                anonymousClass3.I$1 = i16;
                                                anonymousClass3.J$0 = r19;
                                                anonymousClass3.label = 5;
                                                anonymousClass2 = anonymousClass3;
                                                try {
                                                    objInvoke3 = handleGatewayAdResponse5.invoke(unityAdsLoadOptions12, byteString6, adResponse5, context13, str4, diagnosticAdType11, z2, false, anonymousClass2);
                                                    anonymousClass3 = anonymousClass2;
                                                    if (objInvoke3 == obj10) {
                                                        return obj10;
                                                    }
                                                    i3 = i16;
                                                    i2 = i17 == true ? 1 : 0;
                                                    r20 = r18;
                                                    r10 = r19;
                                                    success = (LoadResult) objInvoke3;
                                                    if (success instanceof LoadResult.Success) {
                                                        ad = ((AndroidLoad) r20).adRepository.getAd(byteString6);
                                                        if (ad == null) {
                                                            success = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, LoadResult.MSG_AD_OBJECT, null, "ad_object_not_found", null, null, 52, null);
                                                        } else {
                                                            success = new LoadResult.Success(ad);
                                                        }
                                                    } else if (!(success instanceof LoadResult.Failure)) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    r12 = r10;
                                                    loadResultHandleGatewayException = success;
                                                    r7 = i2;
                                                    i4 = i3;
                                                    failure = loadResultHandleGatewayException;
                                                    r8 = r7;
                                                    r13 = r12;
                                                } catch (UnityAdsNetworkException e4) {
                                                    e = e4;
                                                    anonymousClass3 = anonymousClass2;
                                                    r1 = r19;
                                                    i3 = i16;
                                                    i2 = i17 == true ? 1 : 0;
                                                    r20 = r18;
                                                    r12 = r1;
                                                    loadResultHandleGatewayException = r20.handleGatewayException(e);
                                                    i4 = i3;
                                                    r7 = i2;
                                                    failure = loadResultHandleGatewayException;
                                                    r8 = r7;
                                                    r13 = r12;
                                                    if (r8 == 0) {
                                                        anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) TimeExtensionsKt.elapsedMillis(new xca(r13)));
                                                        if (failure instanceof LoadResult.Success) {
                                                            anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                                        } else {
                                                            if (failure instanceof LoadResult.Failure) {
                                                                l2c.g();
                                                                return null;
                                                            }
                                                            anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                                            if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                                anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                                            }
                                                        }
                                                    }
                                                    return failure;
                                                }
                                            } catch (UnityAdsNetworkException e5) {
                                                e = e5;
                                            }
                                        }
                                        if (r8 == 0) {
                                            anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) TimeExtensionsKt.elapsedMillis(new xca(r13)));
                                            if (failure instanceof LoadResult.Success) {
                                                anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                            } else {
                                                if (failure instanceof LoadResult.Failure) {
                                                    l2c.g();
                                                    return null;
                                                }
                                                anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                                if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                    anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                                }
                                            }
                                        }
                                        return failure;
                                    }
                                    cda cdaVar6 = new cda(Result.m805boximpl(objM806constructorimpl), xca.b(j4), null);
                                    Object obj110 = cdaVar6.a;
                                    value = ((Result) obj110).getValue();
                                    long j17 = cdaVar6.b;
                                    SendDiagnosticEvent sendDiagnosticEvent6 = ((AndroidLoad) r11).sendDiagnosticEvent;
                                    if (Result.m813isSuccessimpl(value)) {
                                        str7 = str2;
                                    } else {
                                        str7 = str;
                                    }
                                    Double dBoxDouble6 = Boxing.boxDouble(d33.j(j17, DurationUnit.MILLISECONDS));
                                    thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(value);
                                    if (thM809exceptionOrNullimpl != null) {
                                        errorTokenOrNull = ErrorExtensionsKt.getErrorTokenOrNull(thM809exceptionOrNullimpl);
                                    } else {
                                        errorTokenOrNull = null;
                                    }
                                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent6, str7, dBoxDouble6, (Map) null, (Map) null, adObject5, (Integer) null, errorTokenOrNull, (MediationInfo) null, 172, (Object) null);
                                    Object value8 = ((Result) obj110).getValue();
                                    kotlin.b.b(value8);
                                    universalResponse = (UniversalResponseOuterClass.UniversalResponse) value8;
                                    if (universalResponse.hasError()) {
                                        ErrorOuterClass.PublicErrorCode errorCode3 = universalResponse.getError().getErrorCode();
                                        errorCode3.getClass();
                                        errorCode = universalResponse.getError().getErrorCode();
                                        if (errorCode != null || (loadErrorMsg = UnityAdsErrorKt.getLoadErrorMsg(errorCode)) == null) {
                                            loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                                        }
                                        String str12 = loadErrorMsg;
                                        String errorText2 = universalResponse.getError().getErrorText();
                                        ErrorOuterClass.Error error3 = universalResponse.getError();
                                        error3.getClass();
                                        i4 = i3;
                                        r13 = r6;
                                        failure = new LoadResult.Failure(errorCode3, str12, null, "gateway", errorText2, ErrorExtensionsKt.getErrorTokenOrNull(error3), 4, null);
                                        r8 = i2;
                                    } else {
                                        adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                                        AdResponseKt.Dsl.Companion companion2 = AdResponseKt.Dsl.INSTANCE;
                                        AdResponseOuterClass.AdResponse.Builder builderNewBuilder2 = AdResponseOuterClass.AdResponse.newBuilder();
                                        builderNewBuilder2.getClass();
                                        dsl_create = companion2._create(builderNewBuilder2);
                                        ByteString adData4 = headerBiddingAdMarkup2.getAdData();
                                        adData4.getClass();
                                        dsl_create.setAdData(adData4);
                                        dsl_create.setAdDataVersion(headerBiddingAdMarkup2.getAdDataVersion());
                                        ByteString trackingToken2 = adPlayerConfigResponse.getTrackingToken();
                                        trackingToken2.getClass();
                                        dsl_create.setTrackingToken(trackingToken2);
                                        ByteString impressionConfiguration2 = adPlayerConfigResponse.getImpressionConfiguration();
                                        impressionConfiguration2.getClass();
                                        dsl_create.setImpressionConfiguration(impressionConfiguration2);
                                        dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                                        WebviewConfiguration.WebViewConfiguration webviewConfiguration2 = adPlayerConfigResponse.getWebviewConfiguration();
                                        webviewConfiguration2.getClass();
                                        dsl_create.setWebviewConfiguration(webviewConfiguration2);
                                        ByteString adDataRefreshToken2 = adPlayerConfigResponse.getAdDataRefreshToken();
                                        adDataRefreshToken2.getClass();
                                        dsl_create.setAdDataRefreshToken(adDataRefreshToken2);
                                        CampaignMetadataOuterClass.CampaignMetadata campaignMetadata2 = adPlayerConfigResponse.getCampaignMetadata();
                                        campaignMetadata2.getClass();
                                        dsl_create.setCampaignMetadata(campaignMetadata2);
                                        if (adPlayerConfigResponse.hasError()) {
                                            ErrorOuterClass.Error error4 = adPlayerConfigResponse.getError();
                                            error4.getClass();
                                            dsl_create.setError(error4);
                                        }
                                        adData = adPlayerConfigResponse.getAdData();
                                        adData.getClass();
                                        if (ByteStringsKt.isNotEmpty(adData)) {
                                            ByteString adData5 = adPlayerConfigResponse.getAdData();
                                            adData5.getClass();
                                            dsl_create.setAdData(adData5);
                                            dsl_create.setAdDataVersion(adPlayerConfigResponse.getAdDataVersion());
                                        }
                                        adResponse_build = dsl_create._build();
                                        r17 = r6;
                                        r16 = r11;
                                        obj10 = obj8;
                                        i16 = i3;
                                        UnityAdsLoadOptions unityAdsLoadOptions13 = unityAdsLoadOptions2;
                                        byteString6 = byteString3;
                                        AdResponseOuterClass.AdResponse adResponse6 = adResponse_build;
                                        r18 = r16;
                                        r19 = r17;
                                        DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType12 = diagnosticAdType2;
                                        i17 = i2;
                                        Context context14 = context2;
                                        HandleGatewayAdResponse handleGatewayAdResponse6 = ((AndroidLoad) r18).handleGatewayAdResponse;
                                        adResponse6.getClass();
                                        if (i10 != 0) {
                                            z2 = z;
                                        } else {
                                            z2 = false;
                                        }
                                        anonymousClass3.L$0 = r18;
                                        anonymousClass3.L$1 = byteString6;
                                        anonymousClass3.L$2 = null;
                                        anonymousClass3.L$3 = null;
                                        anonymousClass3.L$4 = null;
                                        anonymousClass3.L$5 = null;
                                        anonymousClass3.L$6 = null;
                                        anonymousClass3.L$7 = null;
                                        anonymousClass3.L$8 = null;
                                        anonymousClass3.I$0 = i17 == true ? 1 : 0;
                                        anonymousClass3.I$1 = i16;
                                        anonymousClass3.J$0 = r19;
                                        anonymousClass3.label = 5;
                                        anonymousClass2 = anonymousClass3;
                                        objInvoke3 = handleGatewayAdResponse6.invoke(unityAdsLoadOptions13, byteString6, adResponse6, context14, str4, diagnosticAdType12, z2, false, anonymousClass2);
                                        anonymousClass3 = anonymousClass2;
                                        if (objInvoke3 == obj10) {
                                            return obj10;
                                        }
                                        i3 = i16;
                                        i2 = i17 == true ? 1 : 0;
                                        r20 = r18;
                                        r10 = r19;
                                    }
                                    if (r8 == 0 && i4 == 0) {
                                        anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) TimeExtensionsKt.elapsedMillis(new xca(r13)));
                                        if (failure instanceof LoadResult.Success) {
                                            anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                        } else {
                                            if (failure instanceof LoadResult.Failure) {
                                                l2c.g();
                                                return null;
                                            }
                                            anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                            if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                            }
                                        }
                                    }
                                    return failure;
                                }
                                if (i18 != 5) {
                                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                long j18 = anonymousClass3.J$0;
                                i3 = anonymousClass3.I$1;
                                i2 = anonymousClass3.I$0;
                                ByteString byteString10 = (ByteString) anonymousClass3.L$1;
                                AndroidLoad androidLoad9 = (AndroidLoad) anonymousClass3.L$0;
                                kotlin.b.b(obj);
                                r10 = j18;
                                byteString6 = byteString10;
                                objInvoke3 = obj;
                                r20 = androidLoad9;
                                success = (LoadResult) objInvoke3;
                                if (success instanceof LoadResult.Success) {
                                    ad = ((AndroidLoad) r20).adRepository.getAd(byteString6);
                                    if (ad == null) {
                                        success = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, LoadResult.MSG_AD_OBJECT, null, "ad_object_not_found", null, null, 52, null);
                                    } else {
                                        success = new LoadResult.Success(ad);
                                    }
                                } else if (!(success instanceof LoadResult.Failure)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                r12 = r10;
                                loadResultHandleGatewayException = success;
                                r7 = i2;
                                i4 = i3;
                            } catch (UnityAdsNetworkException e6) {
                                e = e6;
                                r1 = r10;
                                r12 = r1;
                                loadResultHandleGatewayException = r20.handleGatewayException(e);
                                i4 = i3;
                                r7 = i2;
                            }
                        } else {
                            int i22 = anonymousClass3.I$2;
                            r1 = anonymousClass3.J$0;
                            i3 = anonymousClass3.I$1;
                            i2 = anonymousClass3.I$0;
                            AdObject adObject10 = (AdObject) anonymousClass3.L$8;
                            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType13 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) anonymousClass3.L$7;
                            Context context15 = (Context) anonymousClass3.L$5;
                            UnityAdsLoadOptions unityAdsLoadOptions14 = (UnityAdsLoadOptions) anonymousClass3.L$4;
                            String str13 = (String) anonymousClass3.L$3;
                            ByteString byteString11 = (ByteString) anonymousClass3.L$2;
                            HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup5 = (HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup) anonymousClass3.L$1;
                            AndroidLoad androidLoad10 = (AndroidLoad) anonymousClass3.L$0;
                            try {
                                kotlin.b.b(obj);
                                i4 = i3;
                                unityAdsLoadOptions4 = unityAdsLoadOptions14;
                                objInvoke2 = obj;
                                str2 = "native_load_config_success_time";
                                z = true;
                                i11 = i2;
                                str5 = str13;
                                headerBiddingAdMarkup = headerBiddingAdMarkup5;
                                adObject3 = adObject10;
                                byteString4 = byteString11;
                                obj5 = coroutine_suspended;
                                androidLoad3 = androidLoad10;
                                str = "native_load_config_failure_time";
                                i12 = i22;
                                context3 = context15;
                                r14 = r1;
                                diagnosticAdType3 = diagnosticAdType13;
                                try {
                                    UniversalRequestOuterClass.UniversalRequest universalRequest2 = (UniversalRequestOuterClass.UniversalRequest) objInvoke2;
                                    RequestPolicy requestPolicyInvoke2 = androidLoad3.getRequestPolicy.invoke();
                                    yca.a.getClass();
                                    bn6.a.getClass();
                                    r24 = r14;
                                    try {
                                        jB = bn6.b();
                                        try {
                                            px8 px8Var7 = Result.Companion;
                                            GatewayClient gatewayClient2 = androidLoad3.gatewayClient;
                                            OperationType operationType2 = OperationType.LOAD_HEADER_BIDDING;
                                            anonymousClass3.L$0 = androidLoad3;
                                            anonymousClass3.L$1 = headerBiddingAdMarkup;
                                            anonymousClass3.L$2 = byteString4;
                                            anonymousClass3.L$3 = str5;
                                            anonymousClass3.L$4 = unityAdsLoadOptions4;
                                            anonymousClass3.L$5 = context3;
                                            anonymousClass3.L$6 = diagnosticAdType3;
                                            anonymousClass3.L$7 = adObject3;
                                            diagnosticAdType4 = diagnosticAdType3;
                                            try {
                                                anonymousClass3.L$8 = null;
                                                anonymousClass3.I$0 = i11;
                                                anonymousClass3.I$1 = i4;
                                                context5 = context3;
                                                try {
                                                    anonymousClass3.J$0 = r24;
                                                    anonymousClass3.I$2 = i12 == true ? 1 : 0;
                                                    anonymousClass3.J$1 = jB;
                                                    anonymousClass3.label = 4;
                                                    headerBiddingAdMarkup3 = headerBiddingAdMarkup;
                                                    byteString7 = byteString4;
                                                    str8 = str5;
                                                    r26 = r24;
                                                    unityAdsLoadOptions5 = unityAdsLoadOptions4;
                                                    try {
                                                        objRequest$default2 = GatewayClient.DefaultImpls.request$default(gatewayClient2, null, universalRequest2, requestPolicyInvoke2, operationType2, anonymousClass3, 1, null);
                                                        if (objRequest$default2 == obj5) {
                                                            return obj5;
                                                        }
                                                        byteString5 = byteString7;
                                                        str6 = str8;
                                                        i13 = i12 == true ? 1 : 0;
                                                        i14 = i4;
                                                        j4 = jB;
                                                        adObject4 = adObject3;
                                                        r9 = r26;
                                                        i15 = i11;
                                                        headerBiddingAdMarkup2 = headerBiddingAdMarkup3;
                                                        context4 = context5;
                                                        androidLoad4 = androidLoad3;
                                                        obj7 = obj5;
                                                        objM806constructorimpl = Result.m806constructorimpl((UniversalResponseOuterClass.UniversalResponse) objRequest$default2);
                                                        ByteString byteString12 = byteString5;
                                                        i10 = i13;
                                                        i3 = i14;
                                                        i2 = i15;
                                                        unityAdsLoadOptions2 = unityAdsLoadOptions5;
                                                        byteString3 = byteString12;
                                                        adObject5 = adObject4;
                                                        context2 = context4;
                                                        str4 = str6;
                                                        diagnosticAdType2 = diagnosticAdType4;
                                                        r6 = r9;
                                                        r11 = androidLoad4;
                                                        obj8 = obj7;
                                                        cda cdaVar7 = new cda(Result.m805boximpl(objM806constructorimpl), xca.b(j4), null);
                                                        Object obj111 = cdaVar7.a;
                                                        value = ((Result) obj111).getValue();
                                                        long j19 = cdaVar7.b;
                                                        SendDiagnosticEvent sendDiagnosticEvent7 = ((AndroidLoad) r11).sendDiagnosticEvent;
                                                        if (Result.m813isSuccessimpl(value)) {
                                                            str7 = str2;
                                                        } else {
                                                            str7 = str;
                                                        }
                                                        Double dBoxDouble7 = Boxing.boxDouble(d33.j(j19, DurationUnit.MILLISECONDS));
                                                        thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(value);
                                                        if (thM809exceptionOrNullimpl != null) {
                                                            errorTokenOrNull = ErrorExtensionsKt.getErrorTokenOrNull(thM809exceptionOrNullimpl);
                                                        } else {
                                                            errorTokenOrNull = null;
                                                        }
                                                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent7, str7, dBoxDouble7, (Map) null, (Map) null, adObject5, (Integer) null, errorTokenOrNull, (MediationInfo) null, 172, (Object) null);
                                                        Object value9 = ((Result) obj111).getValue();
                                                        kotlin.b.b(value9);
                                                        universalResponse = (UniversalResponseOuterClass.UniversalResponse) value9;
                                                        if (universalResponse.hasError()) {
                                                            ErrorOuterClass.PublicErrorCode errorCode4 = universalResponse.getError().getErrorCode();
                                                            errorCode4.getClass();
                                                            errorCode = universalResponse.getError().getErrorCode();
                                                            if (errorCode != null) {
                                                                loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                                                            } else {
                                                                loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                                                            }
                                                            String str14 = loadErrorMsg;
                                                            String errorText3 = universalResponse.getError().getErrorText();
                                                            ErrorOuterClass.Error error5 = universalResponse.getError();
                                                            error5.getClass();
                                                            i4 = i3;
                                                            r13 = r6;
                                                            failure = new LoadResult.Failure(errorCode4, str14, null, "gateway", errorText3, ErrorExtensionsKt.getErrorTokenOrNull(error5), 4, null);
                                                            r8 = i2;
                                                        } else {
                                                            adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                                                            AdResponseKt.Dsl.Companion companion3 = AdResponseKt.Dsl.INSTANCE;
                                                            AdResponseOuterClass.AdResponse.Builder builderNewBuilder3 = AdResponseOuterClass.AdResponse.newBuilder();
                                                            builderNewBuilder3.getClass();
                                                            dsl_create = companion3._create(builderNewBuilder3);
                                                            ByteString adData6 = headerBiddingAdMarkup2.getAdData();
                                                            adData6.getClass();
                                                            dsl_create.setAdData(adData6);
                                                            dsl_create.setAdDataVersion(headerBiddingAdMarkup2.getAdDataVersion());
                                                            ByteString trackingToken3 = adPlayerConfigResponse.getTrackingToken();
                                                            trackingToken3.getClass();
                                                            dsl_create.setTrackingToken(trackingToken3);
                                                            ByteString impressionConfiguration3 = adPlayerConfigResponse.getImpressionConfiguration();
                                                            impressionConfiguration3.getClass();
                                                            dsl_create.setImpressionConfiguration(impressionConfiguration3);
                                                            dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                                                            WebviewConfiguration.WebViewConfiguration webviewConfiguration3 = adPlayerConfigResponse.getWebviewConfiguration();
                                                            webviewConfiguration3.getClass();
                                                            dsl_create.setWebviewConfiguration(webviewConfiguration3);
                                                            ByteString adDataRefreshToken3 = adPlayerConfigResponse.getAdDataRefreshToken();
                                                            adDataRefreshToken3.getClass();
                                                            dsl_create.setAdDataRefreshToken(adDataRefreshToken3);
                                                            CampaignMetadataOuterClass.CampaignMetadata campaignMetadata3 = adPlayerConfigResponse.getCampaignMetadata();
                                                            campaignMetadata3.getClass();
                                                            dsl_create.setCampaignMetadata(campaignMetadata3);
                                                            if (adPlayerConfigResponse.hasError()) {
                                                                ErrorOuterClass.Error error6 = adPlayerConfigResponse.getError();
                                                                error6.getClass();
                                                                dsl_create.setError(error6);
                                                            }
                                                            adData = adPlayerConfigResponse.getAdData();
                                                            adData.getClass();
                                                            if (ByteStringsKt.isNotEmpty(adData)) {
                                                                ByteString adData7 = adPlayerConfigResponse.getAdData();
                                                                adData7.getClass();
                                                                dsl_create.setAdData(adData7);
                                                                dsl_create.setAdDataVersion(adPlayerConfigResponse.getAdDataVersion());
                                                            }
                                                            adResponse_build = dsl_create._build();
                                                            r17 = r6;
                                                            r16 = r11;
                                                            obj10 = obj8;
                                                            i16 = i3;
                                                            UnityAdsLoadOptions unityAdsLoadOptions15 = unityAdsLoadOptions2;
                                                            byteString6 = byteString3;
                                                            AdResponseOuterClass.AdResponse adResponse7 = adResponse_build;
                                                            r18 = r16;
                                                            r19 = r17;
                                                            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType14 = diagnosticAdType2;
                                                            i17 = i2;
                                                            Context context16 = context2;
                                                            HandleGatewayAdResponse handleGatewayAdResponse7 = ((AndroidLoad) r18).handleGatewayAdResponse;
                                                            adResponse7.getClass();
                                                            if (i10 != 0) {
                                                                z2 = z;
                                                            } else {
                                                                z2 = false;
                                                            }
                                                            anonymousClass3.L$0 = r18;
                                                            anonymousClass3.L$1 = byteString6;
                                                            anonymousClass3.L$2 = null;
                                                            anonymousClass3.L$3 = null;
                                                            anonymousClass3.L$4 = null;
                                                            anonymousClass3.L$5 = null;
                                                            anonymousClass3.L$6 = null;
                                                            anonymousClass3.L$7 = null;
                                                            anonymousClass3.L$8 = null;
                                                            anonymousClass3.I$0 = i17 == true ? 1 : 0;
                                                            anonymousClass3.I$1 = i16;
                                                            anonymousClass3.J$0 = r19;
                                                            anonymousClass3.label = 5;
                                                            anonymousClass2 = anonymousClass3;
                                                            objInvoke3 = handleGatewayAdResponse7.invoke(unityAdsLoadOptions15, byteString6, adResponse7, context16, str4, diagnosticAdType14, z2, false, anonymousClass2);
                                                            anonymousClass3 = anonymousClass2;
                                                            if (objInvoke3 == obj10) {
                                                                return obj10;
                                                            }
                                                            i3 = i16;
                                                            i2 = i17 == true ? 1 : 0;
                                                            r20 = r18;
                                                            r10 = r19;
                                                            success = (LoadResult) objInvoke3;
                                                            if (success instanceof LoadResult.Success) {
                                                                ad = ((AndroidLoad) r20).adRepository.getAd(byteString6);
                                                                if (ad == null) {
                                                                    success = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, LoadResult.MSG_AD_OBJECT, null, "ad_object_not_found", null, null, 52, null);
                                                                } else {
                                                                    success = new LoadResult.Success(ad);
                                                                }
                                                            } else if (!(success instanceof LoadResult.Failure)) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            r12 = r10;
                                                            loadResultHandleGatewayException = success;
                                                            r7 = i2;
                                                            i4 = i3;
                                                        }
                                                        if (r8 == 0) {
                                                            anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) TimeExtensionsKt.elapsedMillis(new xca(r13)));
                                                            if (failure instanceof LoadResult.Success) {
                                                                anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                                            } else {
                                                                if (failure instanceof LoadResult.Failure) {
                                                                    l2c.g();
                                                                    return null;
                                                                }
                                                                anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                                                if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                                    anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                                                }
                                                            }
                                                        }
                                                        return failure;
                                                    } catch (Throwable th9) {
                                                        th = th9;
                                                        String str15 = str8;
                                                        byteString5 = byteString7;
                                                        str6 = str15;
                                                        i2 = i11;
                                                        r20 = androidLoad3;
                                                        i3 = i4;
                                                        j4 = jB;
                                                        headerBiddingAdMarkup2 = headerBiddingAdMarkup3;
                                                        context4 = context5;
                                                        obj6 = obj5;
                                                        r25 = r26;
                                                        px8 px8Var8 = Result.Companion;
                                                        objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
                                                        r11 = r20;
                                                        adObject5 = adObject3;
                                                        unityAdsLoadOptions2 = unityAdsLoadOptions5;
                                                        r6 = r25;
                                                        byteString3 = byteString5;
                                                        i10 = i12;
                                                        diagnosticAdType2 = diagnosticAdType4;
                                                        context2 = context4;
                                                        str4 = str6;
                                                        obj8 = obj6;
                                                        cda cdaVar8 = new cda(Result.m805boximpl(objM806constructorimpl), xca.b(j4), null);
                                                        Object obj112 = cdaVar8.a;
                                                        value = ((Result) obj112).getValue();
                                                        long j110 = cdaVar8.b;
                                                        SendDiagnosticEvent sendDiagnosticEvent8 = ((AndroidLoad) r11).sendDiagnosticEvent;
                                                        if (Result.m813isSuccessimpl(value)) {
                                                            str7 = str2;
                                                        } else {
                                                            str7 = str;
                                                        }
                                                        Double dBoxDouble8 = Boxing.boxDouble(d33.j(j110, DurationUnit.MILLISECONDS));
                                                        thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(value);
                                                        if (thM809exceptionOrNullimpl != null) {
                                                            errorTokenOrNull = ErrorExtensionsKt.getErrorTokenOrNull(thM809exceptionOrNullimpl);
                                                        } else {
                                                            errorTokenOrNull = null;
                                                        }
                                                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent8, str7, dBoxDouble8, (Map) null, (Map) null, adObject5, (Integer) null, errorTokenOrNull, (MediationInfo) null, 172, (Object) null);
                                                        Object value10 = ((Result) obj112).getValue();
                                                        kotlin.b.b(value10);
                                                        universalResponse = (UniversalResponseOuterClass.UniversalResponse) value10;
                                                        if (universalResponse.hasError()) {
                                                            ErrorOuterClass.PublicErrorCode errorCode5 = universalResponse.getError().getErrorCode();
                                                            errorCode5.getClass();
                                                            errorCode = universalResponse.getError().getErrorCode();
                                                            if (errorCode != null) {
                                                                loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                                                            } else {
                                                                loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                                                            }
                                                            String str16 = loadErrorMsg;
                                                            String errorText4 = universalResponse.getError().getErrorText();
                                                            ErrorOuterClass.Error error7 = universalResponse.getError();
                                                            error7.getClass();
                                                            i4 = i3;
                                                            r13 = r6;
                                                            failure = new LoadResult.Failure(errorCode5, str16, null, "gateway", errorText4, ErrorExtensionsKt.getErrorTokenOrNull(error7), 4, null);
                                                            r8 = i2;
                                                        } else {
                                                            adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                                                            AdResponseKt.Dsl.Companion companion4 = AdResponseKt.Dsl.INSTANCE;
                                                            AdResponseOuterClass.AdResponse.Builder builderNewBuilder4 = AdResponseOuterClass.AdResponse.newBuilder();
                                                            builderNewBuilder4.getClass();
                                                            dsl_create = companion4._create(builderNewBuilder4);
                                                            ByteString adData8 = headerBiddingAdMarkup2.getAdData();
                                                            adData8.getClass();
                                                            dsl_create.setAdData(adData8);
                                                            dsl_create.setAdDataVersion(headerBiddingAdMarkup2.getAdDataVersion());
                                                            ByteString trackingToken4 = adPlayerConfigResponse.getTrackingToken();
                                                            trackingToken4.getClass();
                                                            dsl_create.setTrackingToken(trackingToken4);
                                                            ByteString impressionConfiguration4 = adPlayerConfigResponse.getImpressionConfiguration();
                                                            impressionConfiguration4.getClass();
                                                            dsl_create.setImpressionConfiguration(impressionConfiguration4);
                                                            dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                                                            WebviewConfiguration.WebViewConfiguration webviewConfiguration4 = adPlayerConfigResponse.getWebviewConfiguration();
                                                            webviewConfiguration4.getClass();
                                                            dsl_create.setWebviewConfiguration(webviewConfiguration4);
                                                            ByteString adDataRefreshToken4 = adPlayerConfigResponse.getAdDataRefreshToken();
                                                            adDataRefreshToken4.getClass();
                                                            dsl_create.setAdDataRefreshToken(adDataRefreshToken4);
                                                            CampaignMetadataOuterClass.CampaignMetadata campaignMetadata4 = adPlayerConfigResponse.getCampaignMetadata();
                                                            campaignMetadata4.getClass();
                                                            dsl_create.setCampaignMetadata(campaignMetadata4);
                                                            if (adPlayerConfigResponse.hasError()) {
                                                                ErrorOuterClass.Error error8 = adPlayerConfigResponse.getError();
                                                                error8.getClass();
                                                                dsl_create.setError(error8);
                                                            }
                                                            adData = adPlayerConfigResponse.getAdData();
                                                            adData.getClass();
                                                            if (ByteStringsKt.isNotEmpty(adData)) {
                                                                ByteString adData9 = adPlayerConfigResponse.getAdData();
                                                                adData9.getClass();
                                                                dsl_create.setAdData(adData9);
                                                                dsl_create.setAdDataVersion(adPlayerConfigResponse.getAdDataVersion());
                                                            }
                                                            adResponse_build = dsl_create._build();
                                                            r17 = r6;
                                                            r16 = r11;
                                                            obj10 = obj8;
                                                            i16 = i3;
                                                            UnityAdsLoadOptions unityAdsLoadOptions16 = unityAdsLoadOptions2;
                                                            byteString6 = byteString3;
                                                            AdResponseOuterClass.AdResponse adResponse8 = adResponse_build;
                                                            r18 = r16;
                                                            r19 = r17;
                                                            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType15 = diagnosticAdType2;
                                                            i17 = i2;
                                                            Context context17 = context2;
                                                            HandleGatewayAdResponse handleGatewayAdResponse8 = ((AndroidLoad) r18).handleGatewayAdResponse;
                                                            adResponse8.getClass();
                                                            if (i10 != 0) {
                                                                z2 = z;
                                                            } else {
                                                                z2 = false;
                                                            }
                                                            anonymousClass3.L$0 = r18;
                                                            anonymousClass3.L$1 = byteString6;
                                                            anonymousClass3.L$2 = null;
                                                            anonymousClass3.L$3 = null;
                                                            anonymousClass3.L$4 = null;
                                                            anonymousClass3.L$5 = null;
                                                            anonymousClass3.L$6 = null;
                                                            anonymousClass3.L$7 = null;
                                                            anonymousClass3.L$8 = null;
                                                            anonymousClass3.I$0 = i17 == true ? 1 : 0;
                                                            anonymousClass3.I$1 = i16;
                                                            anonymousClass3.J$0 = r19;
                                                            anonymousClass3.label = 5;
                                                            anonymousClass2 = anonymousClass3;
                                                            objInvoke3 = handleGatewayAdResponse8.invoke(unityAdsLoadOptions16, byteString6, adResponse8, context17, str4, diagnosticAdType15, z2, false, anonymousClass2);
                                                            anonymousClass3 = anonymousClass2;
                                                            if (objInvoke3 == obj10) {
                                                                return obj10;
                                                            }
                                                            i3 = i16;
                                                            i2 = i17 == true ? 1 : 0;
                                                            r20 = r18;
                                                            r10 = r19;
                                                            success = (LoadResult) objInvoke3;
                                                            if (success instanceof LoadResult.Success) {
                                                                ad = ((AndroidLoad) r20).adRepository.getAd(byteString6);
                                                                if (ad == null) {
                                                                    success = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, LoadResult.MSG_AD_OBJECT, null, "ad_object_not_found", null, null, 52, null);
                                                                } else {
                                                                    success = new LoadResult.Success(ad);
                                                                }
                                                            } else if (!(success instanceof LoadResult.Failure)) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            r12 = r10;
                                                            loadResultHandleGatewayException = success;
                                                            r7 = i2;
                                                            i4 = i3;
                                                            failure = loadResultHandleGatewayException;
                                                            r8 = r7;
                                                            r13 = r12;
                                                        }
                                                        if (r8 == 0) {
                                                            anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) TimeExtensionsKt.elapsedMillis(new xca(r13)));
                                                            if (failure instanceof LoadResult.Success) {
                                                                anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                                            } else {
                                                                if (failure instanceof LoadResult.Failure) {
                                                                    l2c.g();
                                                                    return null;
                                                                }
                                                                anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                                                if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                                    anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                                                }
                                                            }
                                                        }
                                                        return failure;
                                                    }
                                                } catch (Throwable th10) {
                                                    th = th10;
                                                    r26 = r24;
                                                    unityAdsLoadOptions5 = unityAdsLoadOptions4;
                                                    str8 = str5;
                                                    byteString7 = byteString4;
                                                    headerBiddingAdMarkup3 = headerBiddingAdMarkup;
                                                }
                                            } catch (Throwable th11) {
                                                th = th11;
                                                context5 = context3;
                                                str8 = str5;
                                                byteString7 = byteString4;
                                                headerBiddingAdMarkup3 = headerBiddingAdMarkup;
                                                r26 = r24;
                                                unityAdsLoadOptions5 = unityAdsLoadOptions4;
                                                String str17 = str8;
                                                byteString5 = byteString7;
                                                str6 = str17;
                                                i2 = i11;
                                                r20 = androidLoad3;
                                                i3 = i4;
                                                j4 = jB;
                                                headerBiddingAdMarkup2 = headerBiddingAdMarkup3;
                                                context4 = context5;
                                                obj6 = obj5;
                                                r25 = r26;
                                                px8 px8Var9 = Result.Companion;
                                                objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
                                                r11 = r20;
                                                adObject5 = adObject3;
                                                unityAdsLoadOptions2 = unityAdsLoadOptions5;
                                                r6 = r25;
                                                byteString3 = byteString5;
                                                i10 = i12;
                                                diagnosticAdType2 = diagnosticAdType4;
                                                context2 = context4;
                                                str4 = str6;
                                                obj8 = obj6;
                                                cda cdaVar9 = new cda(Result.m805boximpl(objM806constructorimpl), xca.b(j4), null);
                                                Object obj113 = cdaVar9.a;
                                                value = ((Result) obj113).getValue();
                                                long j111 = cdaVar9.b;
                                                SendDiagnosticEvent sendDiagnosticEvent9 = ((AndroidLoad) r11).sendDiagnosticEvent;
                                                if (Result.m813isSuccessimpl(value)) {
                                                    str7 = str2;
                                                } else {
                                                    str7 = str;
                                                }
                                                Double dBoxDouble9 = Boxing.boxDouble(d33.j(j111, DurationUnit.MILLISECONDS));
                                                thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(value);
                                                if (thM809exceptionOrNullimpl != null) {
                                                    errorTokenOrNull = ErrorExtensionsKt.getErrorTokenOrNull(thM809exceptionOrNullimpl);
                                                } else {
                                                    errorTokenOrNull = null;
                                                }
                                                SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent9, str7, dBoxDouble9, (Map) null, (Map) null, adObject5, (Integer) null, errorTokenOrNull, (MediationInfo) null, 172, (Object) null);
                                                Object value11 = ((Result) obj113).getValue();
                                                kotlin.b.b(value11);
                                                universalResponse = (UniversalResponseOuterClass.UniversalResponse) value11;
                                                if (universalResponse.hasError()) {
                                                    ErrorOuterClass.PublicErrorCode errorCode6 = universalResponse.getError().getErrorCode();
                                                    errorCode6.getClass();
                                                    errorCode = universalResponse.getError().getErrorCode();
                                                    if (errorCode != null) {
                                                        loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                                                    } else {
                                                        loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                                                    }
                                                    String str18 = loadErrorMsg;
                                                    String errorText5 = universalResponse.getError().getErrorText();
                                                    ErrorOuterClass.Error error9 = universalResponse.getError();
                                                    error9.getClass();
                                                    i4 = i3;
                                                    r13 = r6;
                                                    failure = new LoadResult.Failure(errorCode6, str18, null, "gateway", errorText5, ErrorExtensionsKt.getErrorTokenOrNull(error9), 4, null);
                                                    r8 = i2;
                                                } else {
                                                    adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                                                    AdResponseKt.Dsl.Companion companion5 = AdResponseKt.Dsl.INSTANCE;
                                                    AdResponseOuterClass.AdResponse.Builder builderNewBuilder5 = AdResponseOuterClass.AdResponse.newBuilder();
                                                    builderNewBuilder5.getClass();
                                                    dsl_create = companion5._create(builderNewBuilder5);
                                                    ByteString adData10 = headerBiddingAdMarkup2.getAdData();
                                                    adData10.getClass();
                                                    dsl_create.setAdData(adData10);
                                                    dsl_create.setAdDataVersion(headerBiddingAdMarkup2.getAdDataVersion());
                                                    ByteString trackingToken5 = adPlayerConfigResponse.getTrackingToken();
                                                    trackingToken5.getClass();
                                                    dsl_create.setTrackingToken(trackingToken5);
                                                    ByteString impressionConfiguration5 = adPlayerConfigResponse.getImpressionConfiguration();
                                                    impressionConfiguration5.getClass();
                                                    dsl_create.setImpressionConfiguration(impressionConfiguration5);
                                                    dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                                                    WebviewConfiguration.WebViewConfiguration webviewConfiguration5 = adPlayerConfigResponse.getWebviewConfiguration();
                                                    webviewConfiguration5.getClass();
                                                    dsl_create.setWebviewConfiguration(webviewConfiguration5);
                                                    ByteString adDataRefreshToken5 = adPlayerConfigResponse.getAdDataRefreshToken();
                                                    adDataRefreshToken5.getClass();
                                                    dsl_create.setAdDataRefreshToken(adDataRefreshToken5);
                                                    CampaignMetadataOuterClass.CampaignMetadata campaignMetadata5 = adPlayerConfigResponse.getCampaignMetadata();
                                                    campaignMetadata5.getClass();
                                                    dsl_create.setCampaignMetadata(campaignMetadata5);
                                                    if (adPlayerConfigResponse.hasError()) {
                                                        ErrorOuterClass.Error error10 = adPlayerConfigResponse.getError();
                                                        error10.getClass();
                                                        dsl_create.setError(error10);
                                                    }
                                                    adData = adPlayerConfigResponse.getAdData();
                                                    adData.getClass();
                                                    if (ByteStringsKt.isNotEmpty(adData)) {
                                                        ByteString adData11 = adPlayerConfigResponse.getAdData();
                                                        adData11.getClass();
                                                        dsl_create.setAdData(adData11);
                                                        dsl_create.setAdDataVersion(adPlayerConfigResponse.getAdDataVersion());
                                                    }
                                                    adResponse_build = dsl_create._build();
                                                    r17 = r6;
                                                    r16 = r11;
                                                    obj10 = obj8;
                                                    i16 = i3;
                                                    UnityAdsLoadOptions unityAdsLoadOptions17 = unityAdsLoadOptions2;
                                                    byteString6 = byteString3;
                                                    AdResponseOuterClass.AdResponse adResponse9 = adResponse_build;
                                                    r18 = r16;
                                                    r19 = r17;
                                                    DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType16 = diagnosticAdType2;
                                                    i17 = i2;
                                                    Context context18 = context2;
                                                    HandleGatewayAdResponse handleGatewayAdResponse9 = ((AndroidLoad) r18).handleGatewayAdResponse;
                                                    adResponse9.getClass();
                                                    if (i10 != 0) {
                                                        z2 = z;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    anonymousClass3.L$0 = r18;
                                                    anonymousClass3.L$1 = byteString6;
                                                    anonymousClass3.L$2 = null;
                                                    anonymousClass3.L$3 = null;
                                                    anonymousClass3.L$4 = null;
                                                    anonymousClass3.L$5 = null;
                                                    anonymousClass3.L$6 = null;
                                                    anonymousClass3.L$7 = null;
                                                    anonymousClass3.L$8 = null;
                                                    anonymousClass3.I$0 = i17 == true ? 1 : 0;
                                                    anonymousClass3.I$1 = i16;
                                                    anonymousClass3.J$0 = r19;
                                                    anonymousClass3.label = 5;
                                                    anonymousClass2 = anonymousClass3;
                                                    objInvoke3 = handleGatewayAdResponse9.invoke(unityAdsLoadOptions17, byteString6, adResponse9, context18, str4, diagnosticAdType16, z2, false, anonymousClass2);
                                                    anonymousClass3 = anonymousClass2;
                                                    if (objInvoke3 == obj10) {
                                                        return obj10;
                                                    }
                                                    i3 = i16;
                                                    i2 = i17 == true ? 1 : 0;
                                                    r20 = r18;
                                                    r10 = r19;
                                                    success = (LoadResult) objInvoke3;
                                                    if (success instanceof LoadResult.Success) {
                                                        ad = ((AndroidLoad) r20).adRepository.getAd(byteString6);
                                                        if (ad == null) {
                                                            success = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, LoadResult.MSG_AD_OBJECT, null, "ad_object_not_found", null, null, 52, null);
                                                        } else {
                                                            success = new LoadResult.Success(ad);
                                                        }
                                                    } else if (!(success instanceof LoadResult.Failure)) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    r12 = r10;
                                                    loadResultHandleGatewayException = success;
                                                    r7 = i2;
                                                    i4 = i3;
                                                    failure = loadResultHandleGatewayException;
                                                    r8 = r7;
                                                    r13 = r12;
                                                }
                                                if (r8 == 0) {
                                                    anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) TimeExtensionsKt.elapsedMillis(new xca(r13)));
                                                    if (failure instanceof LoadResult.Success) {
                                                        anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                                    } else {
                                                        if (failure instanceof LoadResult.Failure) {
                                                            l2c.g();
                                                            return null;
                                                        }
                                                        anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                                        if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                            anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                                        }
                                                    }
                                                }
                                                return failure;
                                            }
                                        } catch (Throwable th12) {
                                            th = th12;
                                            diagnosticAdType4 = diagnosticAdType3;
                                        }
                                    } catch (UnityAdsNetworkException e7) {
                                        e = e7;
                                        r25 = r24;
                                        i2 = i11;
                                        r20 = androidLoad3;
                                        i3 = i4;
                                        r1 = r25;
                                        r12 = r1;
                                        loadResultHandleGatewayException = r20.handleGatewayException(e);
                                        i4 = i3;
                                        r7 = i2;
                                        failure = loadResultHandleGatewayException;
                                        r8 = r7;
                                        r13 = r12;
                                        if (r8 == 0) {
                                            anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) TimeExtensionsKt.elapsedMillis(new xca(r13)));
                                            if (failure instanceof LoadResult.Success) {
                                                anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                            } else {
                                                if (failure instanceof LoadResult.Failure) {
                                                    l2c.g();
                                                    return null;
                                                }
                                                anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                                if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                    anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                                }
                                            }
                                        }
                                        return failure;
                                    }
                                } catch (UnityAdsNetworkException e8) {
                                    e = e8;
                                    r25 = r14;
                                }
                            } catch (UnityAdsNetworkException e9) {
                                e = e9;
                                r20 = androidLoad10;
                                r12 = r1;
                                loadResultHandleGatewayException = r20.handleGatewayException(e);
                                i4 = i3;
                                r7 = i2;
                                failure = loadResultHandleGatewayException;
                                r8 = r7;
                                r13 = r12;
                                if (r8 == 0) {
                                    anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) TimeExtensionsKt.elapsedMillis(new xca(r13)));
                                    if (failure instanceof LoadResult.Success) {
                                        anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                    } else {
                                        if (failure instanceof LoadResult.Failure) {
                                            l2c.g();
                                            return null;
                                        }
                                        anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                        if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                            anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                        }
                                    }
                                }
                                return failure;
                            }
                        }
                    } catch (UnityAdsNetworkException e10) {
                        e = e10;
                    }
                } else {
                    kotlin.b.b(obj);
                    ws1 ws1Var = (ws1) anonymousClass3.L$0;
                    boolean z3 = anonymousClass3.$bannerSize != null;
                    LoadConfigurationInternal loadConfigurationInternal = anonymousClass3.$loadOptions.loadConfiguration;
                    i4 = (loadConfigurationInternal != null ? loadConfigurationInternal.getAdType() : null) == LoadAdType.REWARDED_OFFERS ? 1 : 0;
                    yca.a.getClass();
                    bn6.a.getClass();
                    long jB3 = bn6.b();
                    AndroidLoad androidLoad11 = anonymousClass3.this$0;
                    HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup6 = anonymousClass3.$headerBiddingAdMarkup;
                    ByteString byteString13 = anonymousClass3.$opportunityId;
                    String str19 = anonymousClass3.$placement;
                    UnityAdsLoadOptions unityAdsLoadOptions18 = anonymousClass3.$loadOptions;
                    AdRequestOuterClass.BannerSize bannerSize = anonymousClass3.$bannerSize;
                    Context context19 = anonymousClass3.$context;
                    try {
                        try {
                            if (androidLoad11.sessionRepository.isSdkInitialized()) {
                                DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType17 = z3 ? DiagnosticEventRequestOuterClass.DiagnosticAdType.DIAGNOSTIC_AD_TYPE_BANNER : DiagnosticEventRequestOuterClass.DiagnosticAdType.DIAGNOSTIC_AD_TYPE_FULLSCREEN;
                                boolean zIsEmpty = headerBiddingAdMarkup6.getAdData().isEmpty();
                                boolean z4 = !zIsEmpty;
                                try {
                                    AdObject tmpAdObject = androidLoad11.getTmpAdObject(byteString13, str19, z4, diagnosticAdType17, unityAdsLoadOptions18);
                                    str = "native_load_config_failure_time";
                                    str2 = "native_load_config_success_time";
                                    try {
                                        LoadConfigurationInternal loadConfigurationInternal2 = unityAdsLoadOptions18.loadConfiguration;
                                        if (loadConfigurationInternal2 != null) {
                                            try {
                                                ValidateExtrasSize validateExtrasSize = androidLoad11.validateExtrasSize;
                                                Map<String, String> extras = loadConfigurationInternal2.getExtras();
                                                validateExtrasSize.invoke(extras, "load", tmpAdObject);
                                                Unit unit = Unit.a;
                                                obj14 = extras;
                                            } catch (UnityAdsNetworkException e11) {
                                                e = e11;
                                                androidLoad11 = androidLoad11;
                                                i2 = z3 ? 1 : 0;
                                                r20 = androidLoad11;
                                                j3 = jB3;
                                                i3 = i4;
                                                r1 = j3;
                                                r12 = r1;
                                                loadResultHandleGatewayException = r20.handleGatewayException(e);
                                                i4 = i3;
                                                r7 = i2;
                                                failure = loadResultHandleGatewayException;
                                                r8 = r7;
                                                r13 = r12;
                                                if (r8 == 0) {
                                                    anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) TimeExtensionsKt.elapsedMillis(new xca(r13)));
                                                    if (failure instanceof LoadResult.Success) {
                                                        anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                                    } else {
                                                        if (failure instanceof LoadResult.Failure) {
                                                            l2c.g();
                                                            return null;
                                                        }
                                                        anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                                        if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                            anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                                        }
                                                    }
                                                }
                                                return failure;
                                            }
                                        } else {
                                            obj14 = coroutine_suspended;
                                        }
                                        try {
                                            if (zIsEmpty) {
                                                if (i4 == 0) {
                                                    androidLoad11.incrementLoadRequestCount(z3);
                                                }
                                                try {
                                                    GetAdRequest getAdRequest = androidLoad11.getAdRequest;
                                                    LoadConfigurationInternal loadConfigurationInternal3 = unityAdsLoadOptions18.loadConfiguration;
                                                    anonymousClass3.L$0 = androidLoad11;
                                                    anonymousClass3.L$1 = byteString13;
                                                    anonymousClass3.L$2 = str19;
                                                    anonymousClass3.L$3 = unityAdsLoadOptions18;
                                                    anonymousClass3.L$4 = context19;
                                                    anonymousClass3.L$5 = ws1Var;
                                                    anonymousClass3.L$6 = diagnosticAdType17;
                                                    anonymousClass3.L$7 = tmpAdObject;
                                                    anonymousClass3.I$0 = z3 ? 1 : 0;
                                                    anonymousClass3.I$1 = i4;
                                                    anonymousClass3.J$0 = jB3;
                                                    i6 = z4 ? 1 : 0;
                                                    anonymousClass3.I$2 = i6 == true ? 1 : 0;
                                                    anonymousClass3.label = 1;
                                                    androidLoad = androidLoad11;
                                                    objInvoke = getAdRequest.invoke(str19, byteString13, bannerSize, loadConfigurationInternal3, anonymousClass3);
                                                    Object obj20 = coroutine_suspended;
                                                    if (objInvoke == obj20) {
                                                        return obj20;
                                                    }
                                                    boolean z5 = z3 ? 1 : 0;
                                                    byteString = byteString13;
                                                    unityAdsLoadOptions = unityAdsLoadOptions18;
                                                    i5 = z5 ? 1 : 0;
                                                    str3 = str19;
                                                    context = context19;
                                                    diagnosticAdType = diagnosticAdType17;
                                                    adObject = tmpAdObject;
                                                    obj2 = obj20;
                                                    j = jB3;
                                                    UniversalRequestOuterClass.UniversalRequest universalRequest3 = (UniversalRequestOuterClass.UniversalRequest) objInvoke;
                                                    RequestPolicy requestPolicyInvoke3 = androidLoad.getRequestPolicy.invoke();
                                                    yca.a.getClass();
                                                    bn6.a.getClass();
                                                    byteString3 = byteString;
                                                    jB2 = bn6.b();
                                                    px8 px8Var10 = Result.Companion;
                                                    GatewayClient gatewayClient3 = androidLoad.gatewayClient;
                                                    OperationType operationType3 = OperationType.LOAD;
                                                    anonymousClass3.L$0 = androidLoad;
                                                    obj13 = obj2;
                                                    anonymousClass3.L$1 = byteString3;
                                                    anonymousClass3.L$2 = str3;
                                                    anonymousClass3.L$3 = unityAdsLoadOptions;
                                                    anonymousClass3.L$4 = context;
                                                    anonymousClass3.L$5 = diagnosticAdType;
                                                    anonymousClass3.L$6 = adObject;
                                                    context6 = context;
                                                    anonymousClass3.L$7 = null;
                                                    anonymousClass3.I$0 = i5;
                                                    anonymousClass3.I$1 = i4;
                                                    anonymousClass3.J$0 = j;
                                                    anonymousClass3.I$2 = i6;
                                                    anonymousClass3.J$1 = jB2;
                                                    anonymousClass3.label = 2;
                                                    j8 = jB2;
                                                    unityAdsLoadOptions3 = unityAdsLoadOptions;
                                                    i10 = i6;
                                                    obj12 = obj13;
                                                    z = true;
                                                    context2 = context6;
                                                    byteString3 = byteString3;
                                                    str4 = str3;
                                                    objRequest$default = GatewayClient.DefaultImpls.request$default(gatewayClient3, null, universalRequest3, requestPolicyInvoke3, operationType3, anonymousClass3, 1, null);
                                                    if (objRequest$default == obj12) {
                                                        return obj12;
                                                    }
                                                    i8 = i4;
                                                    j7 = j;
                                                    diagnosticAdType2 = diagnosticAdType;
                                                    unityAdsLoadOptions2 = unityAdsLoadOptions3;
                                                    i7 = i10 == true ? 1 : 0;
                                                    byteString2 = byteString3;
                                                    j2 = j8;
                                                    i9 = i5;
                                                    adObject2 = adObject;
                                                    androidLoad2 = androidLoad;
                                                    obj4 = obj12;
                                                    objM806constructorimpl2 = Result.m806constructorimpl((UniversalResponseOuterClass.UniversalResponse) objRequest$default);
                                                    adObject6 = adObject2;
                                                    byteString3 = byteString2;
                                                    i10 = i7;
                                                    i3 = i8;
                                                    i2 = i9;
                                                    j6 = j7;
                                                    r15 = androidLoad2;
                                                    obj11 = obj4;
                                                    cda cdaVar10 = new cda(Result.m805boximpl(objM806constructorimpl2), xca.b(j2), null);
                                                    Object obj114 = cdaVar10.a;
                                                    value2 = ((Result) obj114).getValue();
                                                    long j112 = cdaVar10.b;
                                                    SendDiagnosticEvent sendDiagnosticEvent10 = ((AndroidLoad) r15).sendDiagnosticEvent;
                                                    if (Result.m813isSuccessimpl(value2)) {
                                                        str9 = str2;
                                                    } else {
                                                        str9 = str;
                                                    }
                                                    Double dBoxDouble10 = Boxing.boxDouble(d33.j(j112, DurationUnit.MILLISECONDS));
                                                    thM809exceptionOrNullimpl2 = Result.m809exceptionOrNullimpl(value2);
                                                    if (thM809exceptionOrNullimpl2 != null) {
                                                        errorTokenOrNull2 = ErrorExtensionsKt.getErrorTokenOrNull(thM809exceptionOrNullimpl2);
                                                    } else {
                                                        errorTokenOrNull2 = null;
                                                    }
                                                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent10, str9, dBoxDouble10, (Map) null, (Map) null, adObject6, (Integer) null, errorTokenOrNull2, (MediationInfo) null, 172, (Object) null);
                                                    Object value12 = ((Result) obj114).getValue();
                                                    kotlin.b.b(value12);
                                                    adResponse_build = ((UniversalResponseOuterClass.UniversalResponse) value12).getPayload().getAdResponse();
                                                    r17 = j6;
                                                    r16 = r15;
                                                    obj10 = obj11;
                                                    i16 = i3;
                                                    UnityAdsLoadOptions unityAdsLoadOptions19 = unityAdsLoadOptions2;
                                                    byteString6 = byteString3;
                                                    AdResponseOuterClass.AdResponse adResponse10 = adResponse_build;
                                                    r18 = r16;
                                                    r19 = r17;
                                                    DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType18 = diagnosticAdType2;
                                                    i17 = i2;
                                                    Context context110 = context2;
                                                    HandleGatewayAdResponse handleGatewayAdResponse10 = ((AndroidLoad) r18).handleGatewayAdResponse;
                                                    adResponse10.getClass();
                                                    if (i10 != 0) {
                                                        z2 = z;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    anonymousClass3.L$0 = r18;
                                                    anonymousClass3.L$1 = byteString6;
                                                    anonymousClass3.L$2 = null;
                                                    anonymousClass3.L$3 = null;
                                                    anonymousClass3.L$4 = null;
                                                    anonymousClass3.L$5 = null;
                                                    anonymousClass3.L$6 = null;
                                                    anonymousClass3.L$7 = null;
                                                    anonymousClass3.L$8 = null;
                                                    anonymousClass3.I$0 = i17 == true ? 1 : 0;
                                                    anonymousClass3.I$1 = i16;
                                                    anonymousClass3.J$0 = r19;
                                                    anonymousClass3.label = 5;
                                                    anonymousClass2 = anonymousClass3;
                                                    objInvoke3 = handleGatewayAdResponse10.invoke(unityAdsLoadOptions19, byteString6, adResponse10, context110, str4, diagnosticAdType18, z2, false, anonymousClass2);
                                                    anonymousClass3 = anonymousClass2;
                                                    if (objInvoke3 == obj10) {
                                                        return obj10;
                                                    }
                                                    i3 = i16;
                                                    i2 = i17 == true ? 1 : 0;
                                                    r20 = r18;
                                                    r10 = r19;
                                                    success = (LoadResult) objInvoke3;
                                                    if (success instanceof LoadResult.Success) {
                                                        ad = ((AndroidLoad) r20).adRepository.getAd(byteString6);
                                                        if (ad == null) {
                                                            success = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, LoadResult.MSG_AD_OBJECT, null, "ad_object_not_found", null, null, 52, null);
                                                        } else {
                                                            success = new LoadResult.Success(ad);
                                                        }
                                                    } else if (!(success instanceof LoadResult.Failure)) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    r12 = r10;
                                                    loadResultHandleGatewayException = success;
                                                    r7 = i2;
                                                    i4 = i3;
                                                } catch (UnityAdsNetworkException e12) {
                                                    e = e12;
                                                    obj14 = androidLoad11;
                                                    i2 = z3 ? 1 : 0;
                                                    obj9 = obj14;
                                                    j5 = jB3;
                                                    r20 = obj9;
                                                    j3 = j5;
                                                    i3 = i4;
                                                    r1 = j3;
                                                    r12 = r1;
                                                    loadResultHandleGatewayException = r20.handleGatewayException(e);
                                                    i4 = i3;
                                                    r7 = i2;
                                                    failure = loadResultHandleGatewayException;
                                                    r8 = r7;
                                                    r13 = r12;
                                                    if (r8 == 0) {
                                                        anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) TimeExtensionsKt.elapsedMillis(new xca(r13)));
                                                        if (failure instanceof LoadResult.Success) {
                                                            anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                                        } else {
                                                            if (failure instanceof LoadResult.Failure) {
                                                                l2c.g();
                                                                return null;
                                                            }
                                                            anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                                            if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                                anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                                            }
                                                        }
                                                    }
                                                    return failure;
                                                }
                                            } else {
                                                Object obj21 = coroutine_suspended;
                                                z = true;
                                                try {
                                                    androidLoad11.incrementLoadRequestAdmCount(z3);
                                                    GetAdPlayerConfigRequest getAdPlayerConfigRequest = androidLoad11.getAdPlayerConfigRequest;
                                                    ByteString configurationToken = headerBiddingAdMarkup6.getConfigurationToken();
                                                    configurationToken.getClass();
                                                    AdFormatOuterClass.AdFormat adFormat = bannerSize != null ? AdFormatOuterClass.AdFormat.AD_FORMAT_BANNER : null;
                                                    LoadConfigurationInternal loadConfigurationInternal4 = unityAdsLoadOptions18.loadConfiguration;
                                                    anonymousClass3.L$0 = androidLoad11;
                                                    androidLoad5 = androidLoad11;
                                                    try {
                                                        anonymousClass3.L$1 = headerBiddingAdMarkup6;
                                                        anonymousClass3.L$2 = byteString13;
                                                        anonymousClass3.L$3 = str19;
                                                        anonymousClass3.L$4 = unityAdsLoadOptions18;
                                                        anonymousClass3.L$5 = context19;
                                                        anonymousClass3.L$6 = ws1Var;
                                                        anonymousClass3.L$7 = diagnosticAdType17;
                                                        anonymousClass3.L$8 = tmpAdObject;
                                                        anonymousClass3.I$0 = z3 ? 1 : 0;
                                                        anonymousClass3.I$1 = i4;
                                                        anonymousClass3.J$0 = jB3;
                                                        anonymousClass3.I$2 = z4 ? 1 : 0;
                                                        anonymousClass3.label = 3;
                                                        try {
                                                            objInvoke2 = getAdPlayerConfigRequest.invoke(str19, byteString13, configurationToken, adFormat, loadConfigurationInternal4, anonymousClass3);
                                                            anonymousClass3 = anonymousClass3;
                                                            if (objInvoke2 == obj21) {
                                                                return obj21;
                                                            }
                                                            str5 = str19;
                                                            byteString4 = byteString13;
                                                            unityAdsLoadOptions4 = unityAdsLoadOptions18;
                                                            diagnosticAdType3 = diagnosticAdType17;
                                                            context3 = context19;
                                                            adObject3 = tmpAdObject;
                                                            i12 = z4 ? 1 : 0;
                                                            i11 = z3 ? 1 : 0;
                                                            headerBiddingAdMarkup = headerBiddingAdMarkup6;
                                                            androidLoad3 = androidLoad5;
                                                            r14 = jB3;
                                                            obj5 = obj21;
                                                            UniversalRequestOuterClass.UniversalRequest universalRequest4 = (UniversalRequestOuterClass.UniversalRequest) objInvoke2;
                                                            RequestPolicy requestPolicyInvoke4 = androidLoad3.getRequestPolicy.invoke();
                                                            yca.a.getClass();
                                                            bn6.a.getClass();
                                                            r24 = r14;
                                                            jB = bn6.b();
                                                            px8 px8Var11 = Result.Companion;
                                                            GatewayClient gatewayClient4 = androidLoad3.gatewayClient;
                                                            OperationType operationType4 = OperationType.LOAD_HEADER_BIDDING;
                                                            anonymousClass3.L$0 = androidLoad3;
                                                            anonymousClass3.L$1 = headerBiddingAdMarkup;
                                                            anonymousClass3.L$2 = byteString4;
                                                            anonymousClass3.L$3 = str5;
                                                            anonymousClass3.L$4 = unityAdsLoadOptions4;
                                                            anonymousClass3.L$5 = context3;
                                                            anonymousClass3.L$6 = diagnosticAdType3;
                                                            anonymousClass3.L$7 = adObject3;
                                                            diagnosticAdType4 = diagnosticAdType3;
                                                            anonymousClass3.L$8 = null;
                                                            anonymousClass3.I$0 = i11;
                                                            anonymousClass3.I$1 = i4;
                                                            context5 = context3;
                                                            anonymousClass3.J$0 = r24;
                                                            anonymousClass3.I$2 = i12 == true ? 1 : 0;
                                                            anonymousClass3.J$1 = jB;
                                                            anonymousClass3.label = 4;
                                                            headerBiddingAdMarkup3 = headerBiddingAdMarkup;
                                                            byteString7 = byteString4;
                                                            str8 = str5;
                                                            r26 = r24;
                                                            unityAdsLoadOptions5 = unityAdsLoadOptions4;
                                                            objRequest$default2 = GatewayClient.DefaultImpls.request$default(gatewayClient4, null, universalRequest4, requestPolicyInvoke4, operationType4, anonymousClass3, 1, null);
                                                            if (objRequest$default2 == obj5) {
                                                                return obj5;
                                                            }
                                                            byteString5 = byteString7;
                                                            str6 = str8;
                                                            i13 = i12 == true ? 1 : 0;
                                                            i14 = i4;
                                                            j4 = jB;
                                                            adObject4 = adObject3;
                                                            r9 = r26;
                                                            i15 = i11;
                                                            headerBiddingAdMarkup2 = headerBiddingAdMarkup3;
                                                            context4 = context5;
                                                            androidLoad4 = androidLoad3;
                                                            obj7 = obj5;
                                                            objM806constructorimpl = Result.m806constructorimpl((UniversalResponseOuterClass.UniversalResponse) objRequest$default2);
                                                            ByteString byteString14 = byteString5;
                                                            i10 = i13;
                                                            i3 = i14;
                                                            i2 = i15;
                                                            unityAdsLoadOptions2 = unityAdsLoadOptions5;
                                                            byteString3 = byteString14;
                                                            adObject5 = adObject4;
                                                            context2 = context4;
                                                            str4 = str6;
                                                            diagnosticAdType2 = diagnosticAdType4;
                                                            r6 = r9;
                                                            r11 = androidLoad4;
                                                            obj8 = obj7;
                                                            cda cdaVar11 = new cda(Result.m805boximpl(objM806constructorimpl), xca.b(j4), null);
                                                            Object obj115 = cdaVar11.a;
                                                            value = ((Result) obj115).getValue();
                                                            long j113 = cdaVar11.b;
                                                            SendDiagnosticEvent sendDiagnosticEvent11 = ((AndroidLoad) r11).sendDiagnosticEvent;
                                                            if (Result.m813isSuccessimpl(value)) {
                                                                str7 = str2;
                                                            } else {
                                                                str7 = str;
                                                            }
                                                            Double dBoxDouble11 = Boxing.boxDouble(d33.j(j113, DurationUnit.MILLISECONDS));
                                                            thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(value);
                                                            if (thM809exceptionOrNullimpl != null) {
                                                                errorTokenOrNull = ErrorExtensionsKt.getErrorTokenOrNull(thM809exceptionOrNullimpl);
                                                            } else {
                                                                errorTokenOrNull = null;
                                                            }
                                                            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent11, str7, dBoxDouble11, (Map) null, (Map) null, adObject5, (Integer) null, errorTokenOrNull, (MediationInfo) null, 172, (Object) null);
                                                            Object value13 = ((Result) obj115).getValue();
                                                            kotlin.b.b(value13);
                                                            universalResponse = (UniversalResponseOuterClass.UniversalResponse) value13;
                                                            if (universalResponse.hasError()) {
                                                                ErrorOuterClass.PublicErrorCode errorCode7 = universalResponse.getError().getErrorCode();
                                                                errorCode7.getClass();
                                                                errorCode = universalResponse.getError().getErrorCode();
                                                                if (errorCode != null) {
                                                                    loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                                                                } else {
                                                                    loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                                                                }
                                                                String str110 = loadErrorMsg;
                                                                String errorText6 = universalResponse.getError().getErrorText();
                                                                ErrorOuterClass.Error error11 = universalResponse.getError();
                                                                error11.getClass();
                                                                i4 = i3;
                                                                r13 = r6;
                                                                failure = new LoadResult.Failure(errorCode7, str110, null, "gateway", errorText6, ErrorExtensionsKt.getErrorTokenOrNull(error11), 4, null);
                                                                r8 = i2;
                                                            } else {
                                                                adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                                                                AdResponseKt.Dsl.Companion companion6 = AdResponseKt.Dsl.INSTANCE;
                                                                AdResponseOuterClass.AdResponse.Builder builderNewBuilder6 = AdResponseOuterClass.AdResponse.newBuilder();
                                                                builderNewBuilder6.getClass();
                                                                dsl_create = companion6._create(builderNewBuilder6);
                                                                ByteString adData12 = headerBiddingAdMarkup2.getAdData();
                                                                adData12.getClass();
                                                                dsl_create.setAdData(adData12);
                                                                dsl_create.setAdDataVersion(headerBiddingAdMarkup2.getAdDataVersion());
                                                                ByteString trackingToken6 = adPlayerConfigResponse.getTrackingToken();
                                                                trackingToken6.getClass();
                                                                dsl_create.setTrackingToken(trackingToken6);
                                                                ByteString impressionConfiguration6 = adPlayerConfigResponse.getImpressionConfiguration();
                                                                impressionConfiguration6.getClass();
                                                                dsl_create.setImpressionConfiguration(impressionConfiguration6);
                                                                dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                                                                WebviewConfiguration.WebViewConfiguration webviewConfiguration6 = adPlayerConfigResponse.getWebviewConfiguration();
                                                                webviewConfiguration6.getClass();
                                                                dsl_create.setWebviewConfiguration(webviewConfiguration6);
                                                                ByteString adDataRefreshToken6 = adPlayerConfigResponse.getAdDataRefreshToken();
                                                                adDataRefreshToken6.getClass();
                                                                dsl_create.setAdDataRefreshToken(adDataRefreshToken6);
                                                                CampaignMetadataOuterClass.CampaignMetadata campaignMetadata6 = adPlayerConfigResponse.getCampaignMetadata();
                                                                campaignMetadata6.getClass();
                                                                dsl_create.setCampaignMetadata(campaignMetadata6);
                                                                if (adPlayerConfigResponse.hasError()) {
                                                                    ErrorOuterClass.Error error12 = adPlayerConfigResponse.getError();
                                                                    error12.getClass();
                                                                    dsl_create.setError(error12);
                                                                }
                                                                adData = adPlayerConfigResponse.getAdData();
                                                                adData.getClass();
                                                                if (ByteStringsKt.isNotEmpty(adData)) {
                                                                    ByteString adData13 = adPlayerConfigResponse.getAdData();
                                                                    adData13.getClass();
                                                                    dsl_create.setAdData(adData13);
                                                                    dsl_create.setAdDataVersion(adPlayerConfigResponse.getAdDataVersion());
                                                                }
                                                                adResponse_build = dsl_create._build();
                                                                r17 = r6;
                                                                r16 = r11;
                                                                obj10 = obj8;
                                                                i16 = i3;
                                                                UnityAdsLoadOptions unityAdsLoadOptions110 = unityAdsLoadOptions2;
                                                                byteString6 = byteString3;
                                                                AdResponseOuterClass.AdResponse adResponse11 = adResponse_build;
                                                                r18 = r16;
                                                                r19 = r17;
                                                                DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType19 = diagnosticAdType2;
                                                                i17 = i2;
                                                                Context context111 = context2;
                                                                HandleGatewayAdResponse handleGatewayAdResponse11 = ((AndroidLoad) r18).handleGatewayAdResponse;
                                                                adResponse11.getClass();
                                                                if (i10 != 0) {
                                                                    z2 = z;
                                                                } else {
                                                                    z2 = false;
                                                                }
                                                                anonymousClass3.L$0 = r18;
                                                                anonymousClass3.L$1 = byteString6;
                                                                anonymousClass3.L$2 = null;
                                                                anonymousClass3.L$3 = null;
                                                                anonymousClass3.L$4 = null;
                                                                anonymousClass3.L$5 = null;
                                                                anonymousClass3.L$6 = null;
                                                                anonymousClass3.L$7 = null;
                                                                anonymousClass3.L$8 = null;
                                                                anonymousClass3.I$0 = i17 == true ? 1 : 0;
                                                                anonymousClass3.I$1 = i16;
                                                                anonymousClass3.J$0 = r19;
                                                                anonymousClass3.label = 5;
                                                                anonymousClass2 = anonymousClass3;
                                                                objInvoke3 = handleGatewayAdResponse11.invoke(unityAdsLoadOptions110, byteString6, adResponse11, context111, str4, diagnosticAdType19, z2, false, anonymousClass2);
                                                                anonymousClass3 = anonymousClass2;
                                                                if (objInvoke3 == obj10) {
                                                                    return obj10;
                                                                }
                                                                i3 = i16;
                                                                i2 = i17 == true ? 1 : 0;
                                                                r20 = r18;
                                                                r10 = r19;
                                                                success = (LoadResult) objInvoke3;
                                                                if (success instanceof LoadResult.Success) {
                                                                    ad = ((AndroidLoad) r20).adRepository.getAd(byteString6);
                                                                    if (ad == null) {
                                                                        success = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, LoadResult.MSG_AD_OBJECT, null, "ad_object_not_found", null, null, 52, null);
                                                                    } else {
                                                                        success = new LoadResult.Success(ad);
                                                                    }
                                                                } else if (!(success instanceof LoadResult.Failure)) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                                r12 = r10;
                                                                loadResultHandleGatewayException = success;
                                                                r7 = i2;
                                                                i4 = i3;
                                                            }
                                                            if (r8 == 0) {
                                                                anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) TimeExtensionsKt.elapsedMillis(new xca(r13)));
                                                                if (failure instanceof LoadResult.Success) {
                                                                    anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                                                } else {
                                                                    if (failure instanceof LoadResult.Failure) {
                                                                        l2c.g();
                                                                        return null;
                                                                    }
                                                                    anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                                                    if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                                        anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                                                    }
                                                                }
                                                            }
                                                            return failure;
                                                        } catch (UnityAdsNetworkException e13) {
                                                            e = e13;
                                                            anonymousClass3 = anonymousClass3;
                                                            i2 = z3 ? 1 : 0;
                                                            i3 = i4;
                                                            r1 = jB3;
                                                            r20 = androidLoad5;
                                                            r12 = r1;
                                                            loadResultHandleGatewayException = r20.handleGatewayException(e);
                                                            i4 = i3;
                                                            r7 = i2;
                                                            failure = loadResultHandleGatewayException;
                                                            r8 = r7;
                                                            r13 = r12;
                                                            if (r8 == 0) {
                                                                anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) TimeExtensionsKt.elapsedMillis(new xca(r13)));
                                                                if (failure instanceof LoadResult.Success) {
                                                                    anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                                                                } else {
                                                                    if (failure instanceof LoadResult.Failure) {
                                                                        l2c.g();
                                                                        return null;
                                                                    }
                                                                    anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                                                                    if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                                                                        anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                                                                    }
                                                                }
                                                            }
                                                            return failure;
                                                        }
                                                    } catch (UnityAdsNetworkException e14) {
                                                        e = e14;
                                                    }
                                                } catch (UnityAdsNetworkException e15) {
                                                    e = e15;
                                                    androidLoad5 = androidLoad11;
                                                }
                                            }
                                        } catch (UnityAdsNetworkException e16) {
                                            e = e16;
                                        }
                                    } catch (UnityAdsNetworkException e17) {
                                        e = e17;
                                        androidLoad5 = androidLoad11;
                                    }
                                } catch (UnityAdsNetworkException e18) {
                                    e = e18;
                                    androidLoad5 = androidLoad11;
                                }
                            } else {
                                loadResultHandleGatewayException = new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED, UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_SDK_NOT_INITIALIZED, null, "not_initialized", null, null, 52, null);
                                r7 = z3;
                                r12 = jB3;
                            }
                        } catch (UnityAdsNetworkException e19) {
                            e = e19;
                        }
                    } catch (UnityAdsNetworkException e20) {
                        e = e20;
                    }
                }
            } catch (UnityAdsNetworkException e21) {
                e = e21;
                r1 = 2;
                r20 = coroutine_suspended;
            }
            failure = loadResultHandleGatewayException;
            r8 = r7;
            r13 = r12;
            if (r8 == 0) {
                anonymousClass3.this$0.sessionRepository.setLastLoadLatency((int) TimeExtensionsKt.elapsedMillis(new xca(r13)));
                if (failure instanceof LoadResult.Success) {
                    anonymousClass3.this$0.sessionRepository.incrementSuccessCount();
                } else {
                    if (failure instanceof LoadResult.Failure) {
                        l2c.g();
                        return null;
                    }
                    anonymousClass3.this$0.sessionRepository.incrementAllErrorsCount();
                    if (anonymousClass3.this$0.isCachePhaseFailure((LoadResult.Failure) failure)) {
                        anonymousClass3.this$0.sessionRepository.incrementCacheTimeoutErrorsCount();
                    }
                }
            }
            return failure;
        }
    }

    public AndroidLoad(@NotNull ns1 ns1Var, @NotNull GetAdRequest getAdRequest, @NotNull GetAdPlayerConfigRequest getAdPlayerConfigRequest, @NotNull GetRequestPolicy getRequestPolicy, @NotNull HandleGatewayAdResponse handleGatewayAdResponse, @NotNull SessionRepository sessionRepository, @NotNull GatewayClient gatewayClient, @NotNull AdRepository adRepository, @NotNull SendDiagnosticEvent sendDiagnosticEvent, @NotNull ValidateExtrasSize validateExtrasSize) {
        ns1Var.getClass();
        getAdRequest.getClass();
        getAdPlayerConfigRequest.getClass();
        getRequestPolicy.getClass();
        handleGatewayAdResponse.getClass();
        sessionRepository.getClass();
        gatewayClient.getClass();
        adRepository.getClass();
        sendDiagnosticEvent.getClass();
        validateExtrasSize.getClass();
        this.defaultDispatcher = ns1Var;
        this.getAdRequest = getAdRequest;
        this.getAdPlayerConfigRequest = getAdPlayerConfigRequest;
        this.getRequestPolicy = getRequestPolicy;
        this.handleGatewayAdResponse = handleGatewayAdResponse;
        this.sessionRepository = sessionRepository;
        this.gatewayClient = gatewayClient;
        this.adRepository = adRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.validateExtrasSize = validateExtrasSize;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdObject getTmpAdObject(ByteString opportunityId, String placement, boolean isHeaderBidding, DiagnosticEventRequestOuterClass.DiagnosticAdType adType, UnityAdsLoadOptions loadOptions) {
        return SendDiagnosticEvent.INSTANCE.getTmpAdObjectForEventSending(opportunityId, placement, isHeaderBidding, loadOptions, adType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LoadResult.Failure handleGatewayException(UnityAdsNetworkException e) {
        ErrorOuterClass.PublicErrorCode errorCode;
        String loadErrorMsg;
        ErrorOuterClass.PublicErrorCode errorCode2;
        boolean z = e instanceof NetworkTimeoutException;
        if (z) {
            errorCode = ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_TIMEOUT;
        } else if (!(e instanceof GatewayException) || (errorCode = ((GatewayException) e).getErrorCode()) == null) {
            errorCode = ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NETWORK;
        }
        ErrorOuterClass.PublicErrorCode publicErrorCode = errorCode;
        if (z) {
            loadErrorMsg = UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_TIME_OUT;
        } else if (!(e instanceof GatewayException) || (errorCode2 = ((GatewayException) e).getErrorCode()) == null || (loadErrorMsg = UnityAdsErrorKt.getLoadErrorMsg(errorCode2)) == null) {
            loadErrorMsg = UnityAdsErrorKt.getLoadErrorMsg(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NETWORK);
        }
        return new LoadResult.Failure(publicErrorCode, loadErrorMsg, e, z ? "timeout" : "gateway", e.getMessage(), e instanceof GatewayException ? ((GatewayException) e).getErrorToken() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void incrementLoadRequestAdmCount(boolean isBanner) {
        SessionRepository sessionRepository = this.sessionRepository;
        if (isBanner) {
            sessionRepository.incrementBannerLoadRequestAdmCount();
        } else {
            sessionRepository.incrementLoadRequestAdmCount();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void incrementLoadRequestCount(boolean isBanner) {
        SessionRepository sessionRepository = this.sessionRepository;
        if (isBanner) {
            sessionRepository.incrementBannerLoadRequestCount();
        } else {
            sessionRepository.incrementLoadRequestCount();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCachePhaseFailure(LoadResult.Failure failure) {
        String reason = failure.getReason();
        int iHashCode = reason.hashCode();
        if (iHashCode == -1131560769) {
            return reason.equals("no_webview_entry_point");
        }
        if (iHashCode != -952823001) {
            return iHashCode == -711698443 && reason.equals("adviewer");
        }
        return reason.equals("invalid_url");
    }

    @Override // com.unity3d.ads.core.domain.Load
    @Nullable
    public Object invoke(@NotNull Context context, @NotNull String str, @NotNull ByteString byteString, @NotNull HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup, @Nullable AdRequestOuterClass.BannerSize bannerSize, @NotNull UnityAdsLoadOptions unityAdsLoadOptions, @NotNull Continuation<? super LoadResult> continuation) {
        return ki1.S(this.defaultDispatcher, new AnonymousClass2(bannerSize, unityAdsLoadOptions, this, headerBiddingAdMarkup, byteString, str, context, null), continuation);
    }
}
