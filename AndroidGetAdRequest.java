package com.unity3d.ads.core.domain;

import com.appsflyer.AdRevenueScheme;
import com.google.protobuf.ByteString;
import com.google.protobuf.kotlin.ByteStringsKt;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.core.data.datasource.WebviewConfigurationDataSource;
import com.unity3d.ads.core.data.model.LoadAdType;
import com.unity3d.ads.core.data.model.LoadConfigurationInternal;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.data.repository.TcfRepository;
import com.unity3d.ads.datastore.WebviewConfigurationStore;
import defpackage.j2b;
import defpackage.m55;
import gatewayprotocol.v1.AdRequestKt;
import gatewayprotocol.v1.AdRequestOuterClass;
import gatewayprotocol.v1.StaticDeviceInfoOuterClass;
import gatewayprotocol.v1.UniversalRequestKt;
import gatewayprotocol.v1.UniversalRequestOuterClass;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0096B¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/unity3d/ads/core/domain/AndroidGetAdRequest;", "Lcom/unity3d/ads/core/domain/GetAdRequest;", "getUniversalRequestForPayLoad", "Lcom/unity3d/ads/core/domain/GetUniversalRequestForPayLoad;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "campaignRepository", "Lcom/unity3d/ads/core/data/repository/CampaignRepository;", "webViewConfigurationDataSource", "Lcom/unity3d/ads/core/data/datasource/WebviewConfigurationDataSource;", "tcfRepository", "Lcom/unity3d/ads/core/data/repository/TcfRepository;", "<init>", "(Lcom/unity3d/ads/core/domain/GetUniversalRequestForPayLoad;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/data/repository/CampaignRepository;Lcom/unity3d/ads/core/data/datasource/WebviewConfigurationDataSource;Lcom/unity3d/ads/core/data/repository/TcfRepository;)V", "invoke", "Lgatewayprotocol/v1/UniversalRequestOuterClass$UniversalRequest;", AdRevenueScheme.PLACEMENT, "", "impressionOpportunity", "Lcom/google/protobuf/ByteString;", TJAdUnitConstants.String.SIZE, "Lgatewayprotocol/v1/AdRequestOuterClass$BannerSize;", "loadConfiguration", "Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;", "(Ljava/lang/String;Lcom/google/protobuf/ByteString;Lgatewayprotocol/v1/AdRequestOuterClass$BannerSize;Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidGetAdRequest implements GetAdRequest {

    @NotNull
    private final CampaignRepository campaignRepository;

    @NotNull
    private final DeviceInfoRepository deviceInfoRepository;

    @NotNull
    private final GetUniversalRequestForPayLoad getUniversalRequestForPayLoad;

    @NotNull
    private final SessionRepository sessionRepository;

    @NotNull
    private final TcfRepository tcfRepository;

    @NotNull
    private final WebviewConfigurationDataSource webViewConfigurationDataSource;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidGetAdRequest$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidGetAdRequest", f = "AndroidGetAdRequest.kt", i = {0, 0, 0, 0, 0, 1, 1, 1}, l = {37, 42, 73}, m = "invoke", n = {AdRevenueScheme.PLACEMENT, "impressionOpportunity", TJAdUnitConstants.String.SIZE, "loadConfiguration", "$this$invoke_u24lambda_u243", TJAdUnitConstants.String.SIZE, "loadConfiguration", "$this$invoke_u24lambda_u243"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$0", "L$1", "L$3"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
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
            return AndroidGetAdRequest.this.invoke(null, null, null, null, this);
        }
    }

    public AndroidGetAdRequest(@NotNull GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, @NotNull SessionRepository sessionRepository, @NotNull DeviceInfoRepository deviceInfoRepository, @NotNull CampaignRepository campaignRepository, @NotNull WebviewConfigurationDataSource webviewConfigurationDataSource, @NotNull TcfRepository tcfRepository) {
        getUniversalRequestForPayLoad.getClass();
        sessionRepository.getClass();
        deviceInfoRepository.getClass();
        campaignRepository.getClass();
        webviewConfigurationDataSource.getClass();
        tcfRepository.getClass();
        this.getUniversalRequestForPayLoad = getUniversalRequestForPayLoad;
        this.sessionRepository = sessionRepository;
        this.deviceInfoRepository = deviceInfoRepository;
        this.campaignRepository = campaignRepository;
        this.webViewConfigurationDataSource = webviewConfigurationDataSource;
        this.tcfRepository = tcfRepository;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:30:0x00fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:32:0x0103  */
    /* JADX WARN: Code duplicated, block: B:35:0x0108  */
    /* JADX WARN: Code duplicated, block: B:36:0x010e  */
    /* JADX WARN: Code duplicated, block: B:39:0x011b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0124  */
    /* JADX WARN: Code duplicated, block: B:42:0x0129  */
    /* JADX WARN: Code duplicated, block: B:49:0x0139  */
    /* JADX WARN: Code duplicated, block: B:51:0x013f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0181 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.domain.GetAdRequest
    @Nullable
    public Object invoke(@NotNull String str, @NotNull ByteString byteString, @Nullable AdRequestOuterClass.BannerSize bannerSize, @Nullable LoadConfigurationInternal loadConfigurationInternal, @NotNull Continuation<? super UniversalRequestOuterClass.UniversalRequest> continuation) {
        AnonymousClass1 anonymousClass1;
        AdRequestKt.Dsl dsl_create;
        Object objStaticDeviceInfo;
        String str2;
        ByteString byteString2;
        AdRequestKt.Dsl dsl;
        final AdRequestKt.Dsl dsl2;
        AdRequestOuterClass.BannerSize bannerSize2;
        AdRequestKt.Dsl dsl3;
        AdRequestKt.Dsl dsl4;
        LoadAdType adType;
        String tcfString;
        LoadAdType adType2;
        Object objInvoke;
        String mediationAdUnitId;
        String userIdentifier;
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
        if (i3 == 0) {
            kotlin.b.b(obj);
            AdRequestKt.Dsl.Companion companion = AdRequestKt.Dsl.INSTANCE;
            AdRequestOuterClass.AdRequest.Builder builderNewBuilder = AdRequestOuterClass.AdRequest.newBuilder();
            builderNewBuilder.getClass();
            dsl_create = companion._create(builderNewBuilder);
            dsl_create.setSessionCounters(this.sessionRepository.getSessionCounters());
            DeviceInfoRepository deviceInfoRepository = this.deviceInfoRepository;
            anonymousClass1.L$0 = str;
            anonymousClass1.L$1 = byteString;
            anonymousClass1.L$2 = bannerSize;
            anonymousClass1.L$3 = loadConfigurationInternal;
            anonymousClass1.L$4 = dsl_create;
            anonymousClass1.L$5 = dsl_create;
            anonymousClass1.L$6 = dsl_create;
            anonymousClass1.label = 1;
            objStaticDeviceInfo = deviceInfoRepository.staticDeviceInfo(anonymousClass1);
            if (objStaticDeviceInfo != coroutine_suspended) {
                str2 = str;
                byteString2 = byteString;
                dsl = dsl_create;
                dsl2 = dsl;
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            dsl = (AdRequestKt.Dsl) anonymousClass1.L$6;
            dsl2 = (AdRequestKt.Dsl) anonymousClass1.L$5;
            AdRequestKt.Dsl dsl5 = (AdRequestKt.Dsl) anonymousClass1.L$4;
            loadConfigurationInternal = (LoadConfigurationInternal) anonymousClass1.L$3;
            AdRequestOuterClass.BannerSize bannerSize3 = (AdRequestOuterClass.BannerSize) anonymousClass1.L$2;
            byteString2 = (ByteString) anonymousClass1.L$1;
            str2 = (String) anonymousClass1.L$0;
            kotlin.b.b(obj);
            dsl_create = dsl5;
            bannerSize = bannerSize3;
            objStaticDeviceInfo = obj;
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    kotlin.b.b(obj);
                    return obj;
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dsl4 = (AdRequestKt.Dsl) anonymousClass1.L$4;
            dsl2 = (AdRequestKt.Dsl) anonymousClass1.L$3;
            dsl3 = (AdRequestKt.Dsl) anonymousClass1.L$2;
            loadConfigurationInternal = (LoadConfigurationInternal) anonymousClass1.L$1;
            bannerSize2 = (AdRequestOuterClass.BannerSize) anonymousClass1.L$0;
            kotlin.b.b(obj);
        }
        dsl4.setWebviewVersion(((WebviewConfigurationStore.WebViewConfigurationStore) obj).getVersion());
        dsl2.setCampaignState(this.campaignRepository.getCampaignState());
        if (bannerSize2 != null) {
            dsl2.setAdRequestType(AdRequestOuterClass.AdRequestType.AD_REQUEST_TYPE_BANNER);
            dsl2.setBannerSize(bannerSize2);
        } else {
            if (loadConfigurationInternal != null) {
                adType = loadConfigurationInternal.getAdType();
            } else {
                adType = null;
            }
            if (adType == LoadAdType.REWARDED_OFFERS) {
                dsl2.setAdRequestType(AdRequestOuterClass.AdRequestType.AD_REQUEST_TYPE_REWARDED_OFFERS);
            } else {
                dsl2.setAdRequestType(AdRequestOuterClass.AdRequestType.AD_REQUEST_TYPE_FULLSCREEN);
            }
        }
        tcfString = this.tcfRepository.getTcfString();
        if (tcfString != null) {
            dsl2.setTcf(ByteStringsKt.toByteStringUtf8(tcfString));
        }
        if (loadConfigurationInternal != null) {
            adType2 = loadConfigurationInternal.getAdType();
        } else {
            adType2 = null;
        }
        if (adType2 == LoadAdType.REWARDED_OFFERS && (userIdentifier = UnityAds.getUserIdentifier()) != null) {
            dsl2.setExternalUserIdentifier(userIdentifier);
        }
        if (loadConfigurationInternal != null) {
            mediationAdUnitId = loadConfigurationInternal.getMediationAdUnitId();
            if (mediationAdUnitId != null) {
                new MutablePropertyReference0Impl(dsl2) { // from class: com.unity3d.ads.core.domain.AndroidGetAdRequest$invoke$request$1$3$2
                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((AdRequestKt.Dsl) this.receiver).getMediationAdUnitId();
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                    public void set(Object obj2) {
                        ((AdRequestKt.Dsl) this.receiver).setMediationAdUnitId((String) obj2);
                    }
                }.set(mediationAdUnitId);
            }
            dsl2.putAllExtras(dsl2.getExtrasMap(), loadConfigurationInternal.getExtras());
        }
        AdRequestOuterClass.AdRequest adRequest_build = dsl3._build();
        UniversalRequestKt universalRequestKt = UniversalRequestKt.INSTANCE;
        UniversalRequestKt.PayloadKt.Dsl.Companion companion2 = UniversalRequestKt.PayloadKt.Dsl.INSTANCE;
        UniversalRequestOuterClass.UniversalRequest.Payload.Builder builderNewBuilder2 = UniversalRequestOuterClass.UniversalRequest.Payload.newBuilder();
        builderNewBuilder2.getClass();
        UniversalRequestKt.PayloadKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        dsl_create2.setAdRequest(adRequest_build);
        UniversalRequestOuterClass.UniversalRequest.Payload payload_build = dsl_create2._build();
        GetUniversalRequestForPayLoad getUniversalRequestForPayLoad = this.getUniversalRequestForPayLoad;
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.L$2 = null;
        anonymousClass1.L$3 = null;
        anonymousClass1.L$4 = null;
        anonymousClass1.label = 3;
        objInvoke = getUniversalRequestForPayLoad.invoke(payload_build, anonymousClass1);
        if (objInvoke != coroutine_suspended) {
            return coroutine_suspended;
        }
        return objInvoke;
        dsl.setStaticDeviceInfo((StaticDeviceInfoOuterClass.StaticDeviceInfo) objStaticDeviceInfo);
        dsl2.setDynamicDeviceInfo(this.deviceInfoRepository.getDynamicDeviceInfo());
        dsl2.setImpressionOpportunityId(byteString2);
        dsl2.setPlacementId(str2);
        dsl2.setRequestImpressionConfiguration(true);
        WebviewConfigurationDataSource webviewConfigurationDataSource = this.webViewConfigurationDataSource;
        anonymousClass1.L$0 = bannerSize;
        anonymousClass1.L$1 = loadConfigurationInternal;
        anonymousClass1.L$2 = dsl_create;
        anonymousClass1.L$3 = dsl2;
        anonymousClass1.L$4 = dsl2;
        anonymousClass1.L$5 = null;
        anonymousClass1.L$6 = null;
        anonymousClass1.label = 2;
        Object obj2 = webviewConfigurationDataSource.get(anonymousClass1);
        if (obj2 != coroutine_suspended) {
            bannerSize2 = bannerSize;
            dsl3 = dsl_create;
            obj = obj2;
            dsl4 = dsl2;
            dsl4.setWebviewVersion(((WebviewConfigurationStore.WebViewConfigurationStore) obj).getVersion());
            dsl2.setCampaignState(this.campaignRepository.getCampaignState());
            if (bannerSize2 != null) {
                dsl2.setAdRequestType(AdRequestOuterClass.AdRequestType.AD_REQUEST_TYPE_BANNER);
                dsl2.setBannerSize(bannerSize2);
            } else {
                if (loadConfigurationInternal != null) {
                    adType = loadConfigurationInternal.getAdType();
                } else {
                    adType = null;
                }
                if (adType == LoadAdType.REWARDED_OFFERS) {
                    dsl2.setAdRequestType(AdRequestOuterClass.AdRequestType.AD_REQUEST_TYPE_REWARDED_OFFERS);
                } else {
                    dsl2.setAdRequestType(AdRequestOuterClass.AdRequestType.AD_REQUEST_TYPE_FULLSCREEN);
                }
            }
            tcfString = this.tcfRepository.getTcfString();
            if (tcfString != null) {
                dsl2.setTcf(ByteStringsKt.toByteStringUtf8(tcfString));
            }
            if (loadConfigurationInternal != null) {
                adType2 = loadConfigurationInternal.getAdType();
            } else {
                adType2 = null;
            }
            if (adType2 == LoadAdType.REWARDED_OFFERS) {
                dsl2.setExternalUserIdentifier(userIdentifier);
            }
            if (loadConfigurationInternal != null) {
                mediationAdUnitId = loadConfigurationInternal.getMediationAdUnitId();
                if (mediationAdUnitId != null) {
                    new MutablePropertyReference0Impl(dsl2) { // from class: com.unity3d.ads.core.domain.AndroidGetAdRequest$invoke$request$1$3$2
                        @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                        public Object get() {
                            return ((AdRequestKt.Dsl) this.receiver).getMediationAdUnitId();
                        }

                        @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                        public void set(Object obj3) {
                            ((AdRequestKt.Dsl) this.receiver).setMediationAdUnitId((String) obj3);
                        }
                    }.set(mediationAdUnitId);
                }
                dsl2.putAllExtras(dsl2.getExtrasMap(), loadConfigurationInternal.getExtras());
            }
            AdRequestOuterClass.AdRequest adRequest_build2 = dsl3._build();
            UniversalRequestKt universalRequestKt2 = UniversalRequestKt.INSTANCE;
            UniversalRequestKt.PayloadKt.Dsl.Companion companion3 = UniversalRequestKt.PayloadKt.Dsl.INSTANCE;
            UniversalRequestOuterClass.UniversalRequest.Payload.Builder builderNewBuilder3 = UniversalRequestOuterClass.UniversalRequest.Payload.newBuilder();
            builderNewBuilder3.getClass();
            UniversalRequestKt.PayloadKt.Dsl dsl_create3 = companion3._create(builderNewBuilder3);
            dsl_create3.setAdRequest(adRequest_build2);
            UniversalRequestOuterClass.UniversalRequest.Payload payload_build2 = dsl_create3._build();
            GetUniversalRequestForPayLoad getUniversalRequestForPayLoad2 = this.getUniversalRequestForPayLoad;
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.L$2 = null;
            anonymousClass1.L$3 = null;
            anonymousClass1.L$4 = null;
            anonymousClass1.label = 3;
            objInvoke = getUniversalRequestForPayLoad2.invoke(payload_build2, anonymousClass1);
            if (objInvoke != coroutine_suspended) {
                return objInvoke;
            }
        }
        return coroutine_suspended;
    }
}
