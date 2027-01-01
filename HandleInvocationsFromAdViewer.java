package com.unity3d.ads.core.domain;

import com.unity3d.ads.adplayer.ExposedFunction;
import com.unity3d.ads.adplayer.ExposedFunctionLocation;
import com.unity3d.ads.core.data.model.AdData;
import com.unity3d.ads.core.data.model.AdDataRefreshToken;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.ImpressionConfig;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.core.domain.attribution.AndroidAttribution;
import com.unity3d.ads.core.domain.events.GetOperativeEventApi;
import com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt;
import com.unity3d.ads.core.domain.offerwall.GetIsOfferwallAdReady;
import com.unity3d.ads.core.domain.offerwall.LoadOfferwallAd;
import com.unity3d.ads.core.domain.om.AndroidOmInteraction;
import com.unity3d.ads.core.domain.om.GetOmData;
import com.unity3d.ads.core.domain.om.IsOMActivated;
import com.unity3d.ads.core.domain.om.OmFinishSession;
import com.unity3d.ads.core.domain.om.OmImpressionOccurred;
import com.unity3d.services.core.di.IServiceComponent;
import com.unity3d.services.core.di.IServiceProvider;
import com.unity3d.services.core.network.model.RequestType;
import defpackage.qy3;
import defpackage.ts2;
import defpackage.vg4;
import defpackage.wq8;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00052\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH\u0086\u0002¨\u0006\u000f"}, d2 = {"Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;", "Lcom/unity3d/services/core/di/IServiceComponent;", "<init>", "()V", "invoke", "", "", "Lkotlin/Function0;", "Lcom/unity3d/ads/adplayer/ExposedFunction;", HandleInvocationsFromAdViewer.KEY_AD_DATA, HandleInvocationsFromAdViewer.KEY_AD_DATA_REFRESH_TOKEN, HandleInvocationsFromAdViewer.KEY_IMPRESSION_CONFIG, "adObject", "Lcom/unity3d/ads/core/data/model/AdObject;", "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HandleInvocationsFromAdViewer implements IServiceComponent {

    @NotNull
    public static final String KEY_ACTION = "action";

    @NotNull
    public static final String KEY_AD_DATA = "adData";

    @NotNull
    public static final String KEY_AD_DATA_REFRESH_TOKEN = "adDataRefreshToken";

    @NotNull
    public static final String KEY_AD_REFRESH_INVALIDATION_REASON = "invalidationReason";

    @NotNull
    public static final String KEY_AD_STRING = "adString";

    @NotNull
    public static final String KEY_AD_TYPE = "type";

    @NotNull
    public static final String KEY_AD_UNIT_ID = "adUnitId";

    @NotNull
    public static final String KEY_DOWNLOAD_PRIORITY = "priority";

    @NotNull
    public static final String KEY_DOWNLOAD_URL = "url";

    @NotNull
    public static final String KEY_EXTRAS = "extras";

    @NotNull
    public static final String KEY_IMPRESSION_CONFIG = "impressionConfig";

    @NotNull
    public static final String KEY_IMPRESSION_OPPORTUNITY_ID = "impressionOpportunityId";

    @NotNull
    public static final String KEY_IS_HEADER_BIDDING = "isHeaderBidding";

    @NotNull
    public static final String KEY_LOAD_OPTIONS = "loadOptions";

    @NotNull
    public static final String KEY_NATIVE_CONTEXT = "nativeContext";

    @NotNull
    public static final String KEY_OMID = "openMeasurement";

    @NotNull
    public static final String KEY_OMJS_SERVICE = "serviceFilePath";

    @NotNull
    public static final String KEY_OMJS_SESSION = "sessionFilePath";

    @NotNull
    public static final String KEY_OM_PARTNER = "partnerName";

    @NotNull
    public static final String KEY_OM_PARTNER_VERSION = "partnerVersion";

    @NotNull
    public static final String KEY_OM_VERSION = "version";

    @NotNull
    public static final String KEY_PACKAGE_NAME = "packageName";

    @NotNull
    public static final String KEY_PAYLOAD = "payload";

    @NotNull
    public static final String KEY_PAYLOAD_VERSION = "payloadVersion";

    @NotNull
    public static final String KEY_PLACEMENT_ID = "placementId";

    @NotNull
    public static final String KEY_PLACEMENT_NAME = "placementName";

    @NotNull
    public static final String KEY_PRIVACY_UPDATE_CONTENT = "content";

    @NotNull
    public static final String KEY_PRIVACY_UPDATE_VERSION = "version";

    @NotNull
    public static final String KEY_QUERY_ID = "queryId";

    @NotNull
    public static final String KEY_TRACKING_TOKEN = "trackingToken";

    @NotNull
    public static final String KEY_USE_ACTIVITY_FOR_RESULT = "useActivityForResult";

    @NotNull
    public static final String KEY_VIDEO_LENGTH = "videoLength";

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$0(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, String str, String str2, String str3, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.m533getAdContextyLuu4LI((AndroidGetAdPlayerContext) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(AndroidGetAdPlayerContext.class)), str, str2, str3, (IsOMActivated) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(IsOMActivated.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$1(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getConnectionType((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(DeviceInfoRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$10(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.sendOperativeEvent((GetOperativeEventApi) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(GetOperativeEventApi.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$18(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getPrivacyFsm((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$19(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.setPrivacyFsm((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$2(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getDeviceVolume((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(DeviceInfoRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$20(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getPrivacy((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$21(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.setPrivacy((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$22(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getAllowedPii((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(DeviceInfoRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$23(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.setAllowedPii((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(DeviceInfoRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$24(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getSessionToken((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$25(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.markCampaignStateShown((CampaignRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(CampaignRepository.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$26(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.refreshAdData((Refresh) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(Refresh.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$27(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.sendAdViewerRequest((SendAdViewerRequest) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(SendAdViewerRequest.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$28(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.updateCampaignState((CampaignRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(CampaignRepository.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$3(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getDeviceMaxVolume((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(DeviceInfoRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$30(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.sendPrivacyUpdateRequest((SendPrivacyUpdateRequest) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(SendPrivacyUpdateRequest.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$31(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.sendDiagnosticEvent((SendDiagnosticEvent) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(SendDiagnosticEvent.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$32(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.incrementBannerImpressionCount((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$33(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.download((CacheFile) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(CacheFile.class)), adObject, (SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$34(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.downloadWithProgress((CacheFile) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(CacheFile.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$35(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.isFileCached((GetIsFileCache) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(GetIsFileCache.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$36(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.omStartSession((AndroidOmInteraction) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(AndroidOmInteraction.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$37(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.omFinishSession((OmFinishSession) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(OmFinishSession.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$38(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.omImpression((OmImpressionOccurred) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(OmImpressionOccurred.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$39(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.omGetData((GetOmData) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(GetOmData.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$4(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getScreenHeight((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(DeviceInfoRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$40(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.isAttributionAvailable((AndroidAttribution) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(AndroidAttribution.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$41(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.attributionRegisterView((AndroidAttribution) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(AndroidAttribution.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$42(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.attributionRegisterClick((AndroidAttribution) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(AndroidAttribution.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$43(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.hbTokenIncrementWins((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(SessionRepository.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$44(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.hbTokenIncrementStarts((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$45(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.hbTokenReset((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$46(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.loadOfferwallAd((LoadOfferwallAd) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(LoadOfferwallAd.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$48(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.isOfferwallAdReady((GetIsOfferwallAdReady) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(GetIsOfferwallAdReady.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$49(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.request(RequestType.GET, (ExecuteAdViewerRequest) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(ExecuteAdViewerRequest.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$5(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getScreenWidth((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(DeviceInfoRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$50(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.request(RequestType.POST, (ExecuteAdViewerRequest) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(ExecuteAdViewerRequest.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$51(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.request(RequestType.HEAD, (ExecuteAdViewerRequest) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(ExecuteAdViewerRequest.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$53(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.getExtra((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(SessionRepository.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$6(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.getBlackPixelPercentage((WebViewScreenCapture) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(WebViewScreenCapture.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$7(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.captureScreenshot((WebViewScreenCapture) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(WebViewScreenCapture.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$8(AdObject adObject, HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.openUrl(adObject, (HandleOpenUrl) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", wq8.a(HandleOpenUrl.class)));
    }

    @Override // com.unity3d.services.core.di.IServiceComponent
    @NotNull
    public IServiceProvider getServiceProvider() {
        return IServiceComponent.DefaultImpls.getServiceProvider(this);
    }

    @NotNull
    public final Map<String, Function0<ExposedFunction>> invoke(@NotNull String adData, @NotNull String adDataRefreshToken, @NotNull String impressionConfig, @NotNull final AdObject adObject) {
        adData.getClass();
        adDataRefreshToken.getClass();
        impressionConfig.getClass();
        adObject.getClass();
        Pair pair = new Pair(ExposedFunctionLocation.GET_AD_CONTEXT, new ts2(this, AdData.m504constructorimpl(adData), ImpressionConfig.m525constructorimpl(impressionConfig), AdDataRefreshToken.m511constructorimpl(adDataRefreshToken), adObject));
        final int i2 = 1;
        Pair pair2 = new Pair(ExposedFunctionLocation.GET_CONNECTION_TYPE, new Function0(this) { // from class: ug4
            public final /* synthetic */ HandleInvocationsFromAdViewer b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = this.b;
                switch (i3) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(handleInvocationsFromAdViewer);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(handleInvocationsFromAdViewer);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(handleInvocationsFromAdViewer);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(handleInvocationsFromAdViewer);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(handleInvocationsFromAdViewer);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(handleInvocationsFromAdViewer);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(handleInvocationsFromAdViewer);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(handleInvocationsFromAdViewer);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(handleInvocationsFromAdViewer);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(handleInvocationsFromAdViewer);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(handleInvocationsFromAdViewer);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(handleInvocationsFromAdViewer);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(handleInvocationsFromAdViewer);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(handleInvocationsFromAdViewer);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(handleInvocationsFromAdViewer);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(handleInvocationsFromAdViewer);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(handleInvocationsFromAdViewer);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(handleInvocationsFromAdViewer);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(handleInvocationsFromAdViewer);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(handleInvocationsFromAdViewer);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(handleInvocationsFromAdViewer);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(handleInvocationsFromAdViewer);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(handleInvocationsFromAdViewer);
                }
            }
        });
        final int i3 = 7;
        final int i4 = 12;
        final int i5 = 18;
        final int i6 = 21;
        int i7 = 17;
        final int i8 = 2;
        final int i9 = 22;
        final int i10 = 0;
        final int i11 = 2;
        final int i12 = 3;
        final int i13 = 4;
        final int i14 = 5;
        final int i15 = 6;
        final int i16 = 0;
        final int i17 = 8;
        final int i18 = 9;
        final int i19 = 10;
        final int i20 = 11;
        final int i21 = 13;
        final int i22 = 14;
        final int i23 = 15;
        final int i24 = 16;
        final int i25 = 17;
        final int i26 = 19;
        final int i27 = 20;
        final int i28 = 1;
        return kotlin.collections.b.h(pair, pair2, new Pair(ExposedFunctionLocation.GET_DEVICE_VOLUME, new Function0(this) { // from class: ug4
            public final /* synthetic */ HandleInvocationsFromAdViewer b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i29 = i3;
                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = this.b;
                switch (i29) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(handleInvocationsFromAdViewer);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(handleInvocationsFromAdViewer);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(handleInvocationsFromAdViewer);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(handleInvocationsFromAdViewer);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(handleInvocationsFromAdViewer);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(handleInvocationsFromAdViewer);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(handleInvocationsFromAdViewer);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(handleInvocationsFromAdViewer);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(handleInvocationsFromAdViewer);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(handleInvocationsFromAdViewer);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(handleInvocationsFromAdViewer);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(handleInvocationsFromAdViewer);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(handleInvocationsFromAdViewer);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(handleInvocationsFromAdViewer);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(handleInvocationsFromAdViewer);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(handleInvocationsFromAdViewer);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(handleInvocationsFromAdViewer);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(handleInvocationsFromAdViewer);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(handleInvocationsFromAdViewer);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(handleInvocationsFromAdViewer);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(handleInvocationsFromAdViewer);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(handleInvocationsFromAdViewer);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(handleInvocationsFromAdViewer);
                }
            }
        }), new Pair(ExposedFunctionLocation.GET_DEVICE_MAX_VOLUME, new Function0(this) { // from class: ug4
            public final /* synthetic */ HandleInvocationsFromAdViewer b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i29 = i4;
                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = this.b;
                switch (i29) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(handleInvocationsFromAdViewer);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(handleInvocationsFromAdViewer);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(handleInvocationsFromAdViewer);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(handleInvocationsFromAdViewer);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(handleInvocationsFromAdViewer);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(handleInvocationsFromAdViewer);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(handleInvocationsFromAdViewer);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(handleInvocationsFromAdViewer);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(handleInvocationsFromAdViewer);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(handleInvocationsFromAdViewer);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(handleInvocationsFromAdViewer);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(handleInvocationsFromAdViewer);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(handleInvocationsFromAdViewer);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(handleInvocationsFromAdViewer);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(handleInvocationsFromAdViewer);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(handleInvocationsFromAdViewer);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(handleInvocationsFromAdViewer);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(handleInvocationsFromAdViewer);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(handleInvocationsFromAdViewer);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(handleInvocationsFromAdViewer);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(handleInvocationsFromAdViewer);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(handleInvocationsFromAdViewer);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(handleInvocationsFromAdViewer);
                }
            }
        }), new Pair(ExposedFunctionLocation.GET_SCREEN_HEIGHT, new Function0(this) { // from class: ug4
            public final /* synthetic */ HandleInvocationsFromAdViewer b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i29 = i5;
                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = this.b;
                switch (i29) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(handleInvocationsFromAdViewer);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(handleInvocationsFromAdViewer);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(handleInvocationsFromAdViewer);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(handleInvocationsFromAdViewer);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(handleInvocationsFromAdViewer);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(handleInvocationsFromAdViewer);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(handleInvocationsFromAdViewer);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(handleInvocationsFromAdViewer);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(handleInvocationsFromAdViewer);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(handleInvocationsFromAdViewer);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(handleInvocationsFromAdViewer);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(handleInvocationsFromAdViewer);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(handleInvocationsFromAdViewer);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(handleInvocationsFromAdViewer);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(handleInvocationsFromAdViewer);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(handleInvocationsFromAdViewer);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(handleInvocationsFromAdViewer);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(handleInvocationsFromAdViewer);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(handleInvocationsFromAdViewer);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(handleInvocationsFromAdViewer);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(handleInvocationsFromAdViewer);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(handleInvocationsFromAdViewer);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(handleInvocationsFromAdViewer);
                }
            }
        }), new Pair(ExposedFunctionLocation.GET_SCREEN_WIDTH, new Function0(this) { // from class: ug4
            public final /* synthetic */ HandleInvocationsFromAdViewer b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i29 = i6;
                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = this.b;
                switch (i29) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(handleInvocationsFromAdViewer);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(handleInvocationsFromAdViewer);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(handleInvocationsFromAdViewer);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(handleInvocationsFromAdViewer);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(handleInvocationsFromAdViewer);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(handleInvocationsFromAdViewer);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(handleInvocationsFromAdViewer);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(handleInvocationsFromAdViewer);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(handleInvocationsFromAdViewer);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(handleInvocationsFromAdViewer);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(handleInvocationsFromAdViewer);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(handleInvocationsFromAdViewer);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(handleInvocationsFromAdViewer);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(handleInvocationsFromAdViewer);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(handleInvocationsFromAdViewer);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(handleInvocationsFromAdViewer);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(handleInvocationsFromAdViewer);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(handleInvocationsFromAdViewer);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(handleInvocationsFromAdViewer);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(handleInvocationsFromAdViewer);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(handleInvocationsFromAdViewer);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(handleInvocationsFromAdViewer);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(handleInvocationsFromAdViewer);
                }
            }
        }), new Pair(ExposedFunctionLocation.GET_BLACK_PIXEL_PERCENTAGE, new vg4(this, adObject, 16)), new Pair(ExposedFunctionLocation.CAPTURE_SCREENSHOT, new vg4(this, adObject, i7)), new Pair(ExposedFunctionLocation.OPEN_URL, new vg4(adObject, this)), new Pair(ExposedFunctionLocation.SET_ORIENTATION, new Function0() { // from class: wg4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i29 = i8;
                AdObject adObject2 = adObject;
                switch (i29) {
                    case 0:
                        return CommonAdViewerExposedFunctionsKt.updateTrackingToken(adObject2);
                    case 1:
                        return CommonAdViewerExposedFunctionsKt.setOpportunityTTL(adObject2);
                    default:
                        return CommonAdViewerExposedFunctionsKt.setOrientation(adObject2);
                }
            }
        }), new Pair(ExposedFunctionLocation.SEND_OPERATIVE_EVENT, new vg4(this, adObject, 3)), new Pair(ExposedFunctionLocation.STORAGE_WRITE, new qy3(14)), new Pair(ExposedFunctionLocation.STORAGE_READ, new qy3(15)), new Pair(ExposedFunctionLocation.STORAGE_DELETE, new qy3(i7)), new Pair(ExposedFunctionLocation.STORAGE_CLEAR, new qy3(18)), new Pair(ExposedFunctionLocation.STORAGE_GET_KEYS, new qy3(19)), new Pair(ExposedFunctionLocation.STORAGE_GET, new qy3(20)), new Pair(ExposedFunctionLocation.STORAGE_SET, new qy3(21)), new Pair(ExposedFunctionLocation.GET_PRIVACY_FSM, new Function0(this) { // from class: ug4
            public final /* synthetic */ HandleInvocationsFromAdViewer b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i29 = i9;
                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = this.b;
                switch (i29) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(handleInvocationsFromAdViewer);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(handleInvocationsFromAdViewer);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(handleInvocationsFromAdViewer);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(handleInvocationsFromAdViewer);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(handleInvocationsFromAdViewer);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(handleInvocationsFromAdViewer);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(handleInvocationsFromAdViewer);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(handleInvocationsFromAdViewer);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(handleInvocationsFromAdViewer);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(handleInvocationsFromAdViewer);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(handleInvocationsFromAdViewer);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(handleInvocationsFromAdViewer);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(handleInvocationsFromAdViewer);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(handleInvocationsFromAdViewer);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(handleInvocationsFromAdViewer);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(handleInvocationsFromAdViewer);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(handleInvocationsFromAdViewer);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(handleInvocationsFromAdViewer);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(handleInvocationsFromAdViewer);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(handleInvocationsFromAdViewer);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(handleInvocationsFromAdViewer);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(handleInvocationsFromAdViewer);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(handleInvocationsFromAdViewer);
                }
            }
        }), new Pair(ExposedFunctionLocation.SET_PRIVACY_FSM, new Function0(this) { // from class: ug4
            public final /* synthetic */ HandleInvocationsFromAdViewer b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i29 = i10;
                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = this.b;
                switch (i29) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(handleInvocationsFromAdViewer);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(handleInvocationsFromAdViewer);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(handleInvocationsFromAdViewer);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(handleInvocationsFromAdViewer);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(handleInvocationsFromAdViewer);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(handleInvocationsFromAdViewer);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(handleInvocationsFromAdViewer);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(handleInvocationsFromAdViewer);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(handleInvocationsFromAdViewer);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(handleInvocationsFromAdViewer);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(handleInvocationsFromAdViewer);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(handleInvocationsFromAdViewer);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(handleInvocationsFromAdViewer);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(handleInvocationsFromAdViewer);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(handleInvocationsFromAdViewer);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(handleInvocationsFromAdViewer);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(handleInvocationsFromAdViewer);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(handleInvocationsFromAdViewer);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(handleInvocationsFromAdViewer);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(handleInvocationsFromAdViewer);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(handleInvocationsFromAdViewer);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(handleInvocationsFromAdViewer);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(handleInvocationsFromAdViewer);
                }
            }
        }), new Pair(ExposedFunctionLocation.GET_PRIVACY, new Function0(this) { // from class: ug4
            public final /* synthetic */ HandleInvocationsFromAdViewer b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i29 = i11;
                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = this.b;
                switch (i29) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(handleInvocationsFromAdViewer);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(handleInvocationsFromAdViewer);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(handleInvocationsFromAdViewer);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(handleInvocationsFromAdViewer);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(handleInvocationsFromAdViewer);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(handleInvocationsFromAdViewer);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(handleInvocationsFromAdViewer);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(handleInvocationsFromAdViewer);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(handleInvocationsFromAdViewer);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(handleInvocationsFromAdViewer);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(handleInvocationsFromAdViewer);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(handleInvocationsFromAdViewer);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(handleInvocationsFromAdViewer);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(handleInvocationsFromAdViewer);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(handleInvocationsFromAdViewer);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(handleInvocationsFromAdViewer);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(handleInvocationsFromAdViewer);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(handleInvocationsFromAdViewer);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(handleInvocationsFromAdViewer);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(handleInvocationsFromAdViewer);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(handleInvocationsFromAdViewer);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(handleInvocationsFromAdViewer);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(handleInvocationsFromAdViewer);
                }
            }
        }), new Pair(ExposedFunctionLocation.SET_PRIVACY, new Function0(this) { // from class: ug4
            public final /* synthetic */ HandleInvocationsFromAdViewer b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i29 = i12;
                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = this.b;
                switch (i29) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(handleInvocationsFromAdViewer);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(handleInvocationsFromAdViewer);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(handleInvocationsFromAdViewer);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(handleInvocationsFromAdViewer);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(handleInvocationsFromAdViewer);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(handleInvocationsFromAdViewer);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(handleInvocationsFromAdViewer);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(handleInvocationsFromAdViewer);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(handleInvocationsFromAdViewer);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(handleInvocationsFromAdViewer);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(handleInvocationsFromAdViewer);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(handleInvocationsFromAdViewer);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(handleInvocationsFromAdViewer);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(handleInvocationsFromAdViewer);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(handleInvocationsFromAdViewer);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(handleInvocationsFromAdViewer);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(handleInvocationsFromAdViewer);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(handleInvocationsFromAdViewer);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(handleInvocationsFromAdViewer);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(handleInvocationsFromAdViewer);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(handleInvocationsFromAdViewer);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(handleInvocationsFromAdViewer);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(handleInvocationsFromAdViewer);
                }
            }
        }), new Pair(ExposedFunctionLocation.GET_ALLOWED_PII, new Function0(this) { // from class: ug4
            public final /* synthetic */ HandleInvocationsFromAdViewer b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i29 = i13;
                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = this.b;
                switch (i29) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(handleInvocationsFromAdViewer);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(handleInvocationsFromAdViewer);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(handleInvocationsFromAdViewer);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(handleInvocationsFromAdViewer);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(handleInvocationsFromAdViewer);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(handleInvocationsFromAdViewer);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(handleInvocationsFromAdViewer);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(handleInvocationsFromAdViewer);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(handleInvocationsFromAdViewer);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(handleInvocationsFromAdViewer);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(handleInvocationsFromAdViewer);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(handleInvocationsFromAdViewer);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(handleInvocationsFromAdViewer);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(handleInvocationsFromAdViewer);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(handleInvocationsFromAdViewer);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(handleInvocationsFromAdViewer);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(handleInvocationsFromAdViewer);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(handleInvocationsFromAdViewer);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(handleInvocationsFromAdViewer);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(handleInvocationsFromAdViewer);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(handleInvocationsFromAdViewer);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(handleInvocationsFromAdViewer);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(handleInvocationsFromAdViewer);
                }
            }
        }), new Pair(ExposedFunctionLocation.SET_ALLOWED_PII, new Function0(this) { // from class: ug4
            public final /* synthetic */ HandleInvocationsFromAdViewer b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i29 = i14;
                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = this.b;
                switch (i29) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(handleInvocationsFromAdViewer);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(handleInvocationsFromAdViewer);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(handleInvocationsFromAdViewer);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(handleInvocationsFromAdViewer);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(handleInvocationsFromAdViewer);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(handleInvocationsFromAdViewer);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(handleInvocationsFromAdViewer);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(handleInvocationsFromAdViewer);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(handleInvocationsFromAdViewer);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(handleInvocationsFromAdViewer);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(handleInvocationsFromAdViewer);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(handleInvocationsFromAdViewer);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(handleInvocationsFromAdViewer);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(handleInvocationsFromAdViewer);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(handleInvocationsFromAdViewer);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(handleInvocationsFromAdViewer);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(handleInvocationsFromAdViewer);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(handleInvocationsFromAdViewer);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(handleInvocationsFromAdViewer);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(handleInvocationsFromAdViewer);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(handleInvocationsFromAdViewer);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(handleInvocationsFromAdViewer);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(handleInvocationsFromAdViewer);
                }
            }
        }), new Pair(ExposedFunctionLocation.GET_SESSION_TOKEN, new Function0(this) { // from class: ug4
            public final /* synthetic */ HandleInvocationsFromAdViewer b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i29 = i15;
                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = this.b;
                switch (i29) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(handleInvocationsFromAdViewer);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(handleInvocationsFromAdViewer);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(handleInvocationsFromAdViewer);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(handleInvocationsFromAdViewer);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(handleInvocationsFromAdViewer);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(handleInvocationsFromAdViewer);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(handleInvocationsFromAdViewer);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(handleInvocationsFromAdViewer);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(handleInvocationsFromAdViewer);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(handleInvocationsFromAdViewer);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(handleInvocationsFromAdViewer);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(handleInvocationsFromAdViewer);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(handleInvocationsFromAdViewer);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(handleInvocationsFromAdViewer);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(handleInvocationsFromAdViewer);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(handleInvocationsFromAdViewer);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(handleInvocationsFromAdViewer);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(handleInvocationsFromAdViewer);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(handleInvocationsFromAdViewer);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(handleInvocationsFromAdViewer);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(handleInvocationsFromAdViewer);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(handleInvocationsFromAdViewer);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(handleInvocationsFromAdViewer);
                }
            }
        }), new Pair(ExposedFunctionLocation.MARK_CAMPAIGN_STATE_SHOWN, new vg4(this, adObject, 0)), new Pair(ExposedFunctionLocation.REFRESH_AD_DATA, new vg4(this, adObject, 1)), new Pair(ExposedFunctionLocation.SEND_AD_VIEWER_REQUEST, new vg4(this, adObject, 2)), new Pair(ExposedFunctionLocation.UPDATE_CAMPAIGN_STATE, new vg4(this, adObject, 4)), new Pair(ExposedFunctionLocation.UPDATE_TRACKING_TOKEN, new Function0() { // from class: wg4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i29 = i16;
                AdObject adObject2 = adObject;
                switch (i29) {
                    case 0:
                        return CommonAdViewerExposedFunctionsKt.updateTrackingToken(adObject2);
                    case 1:
                        return CommonAdViewerExposedFunctionsKt.setOpportunityTTL(adObject2);
                    default:
                        return CommonAdViewerExposedFunctionsKt.setOrientation(adObject2);
                }
            }
        }), new Pair(ExposedFunctionLocation.SEND_PRIVACY_UPDATE_REQUEST, new Function0(this) { // from class: ug4
            public final /* synthetic */ HandleInvocationsFromAdViewer b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i29 = i17;
                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = this.b;
                switch (i29) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(handleInvocationsFromAdViewer);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(handleInvocationsFromAdViewer);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(handleInvocationsFromAdViewer);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(handleInvocationsFromAdViewer);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(handleInvocationsFromAdViewer);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(handleInvocationsFromAdViewer);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(handleInvocationsFromAdViewer);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(handleInvocationsFromAdViewer);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(handleInvocationsFromAdViewer);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(handleInvocationsFromAdViewer);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(handleInvocationsFromAdViewer);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(handleInvocationsFromAdViewer);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(handleInvocationsFromAdViewer);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(handleInvocationsFromAdViewer);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(handleInvocationsFromAdViewer);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(handleInvocationsFromAdViewer);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(handleInvocationsFromAdViewer);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(handleInvocationsFromAdViewer);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(handleInvocationsFromAdViewer);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(handleInvocationsFromAdViewer);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(handleInvocationsFromAdViewer);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(handleInvocationsFromAdViewer);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(handleInvocationsFromAdViewer);
                }
            }
        }), new Pair(ExposedFunctionLocation.SEND_DIAGNOSTIC_EVENT, new vg4(this, adObject, 5)), new Pair(ExposedFunctionLocation.INCREMENT_BANNER_IMPRESSION_COUNT, new Function0(this) { // from class: ug4
            public final /* synthetic */ HandleInvocationsFromAdViewer b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i29 = i18;
                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = this.b;
                switch (i29) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(handleInvocationsFromAdViewer);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(handleInvocationsFromAdViewer);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(handleInvocationsFromAdViewer);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(handleInvocationsFromAdViewer);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(handleInvocationsFromAdViewer);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(handleInvocationsFromAdViewer);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(handleInvocationsFromAdViewer);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(handleInvocationsFromAdViewer);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(handleInvocationsFromAdViewer);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(handleInvocationsFromAdViewer);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(handleInvocationsFromAdViewer);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(handleInvocationsFromAdViewer);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(handleInvocationsFromAdViewer);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(handleInvocationsFromAdViewer);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(handleInvocationsFromAdViewer);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(handleInvocationsFromAdViewer);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(handleInvocationsFromAdViewer);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(handleInvocationsFromAdViewer);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(handleInvocationsFromAdViewer);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(handleInvocationsFromAdViewer);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(handleInvocationsFromAdViewer);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(handleInvocationsFromAdViewer);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(handleInvocationsFromAdViewer);
                }
            }
        }), new Pair(ExposedFunctionLocation.DOWNLOAD, new vg4(this, adObject, 6)), new Pair(ExposedFunctionLocation.DOWNLOAD_WITH_PROGRESS, new vg4(this, adObject, 7)), new Pair(ExposedFunctionLocation.IS_FILE_CACHED, new Function0(this) { // from class: ug4
            public final /* synthetic */ HandleInvocationsFromAdViewer b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i29 = i19;
                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = this.b;
                switch (i29) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(handleInvocationsFromAdViewer);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(handleInvocationsFromAdViewer);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(handleInvocationsFromAdViewer);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(handleInvocationsFromAdViewer);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(handleInvocationsFromAdViewer);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(handleInvocationsFromAdViewer);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(handleInvocationsFromAdViewer);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(handleInvocationsFromAdViewer);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(handleInvocationsFromAdViewer);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(handleInvocationsFromAdViewer);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(handleInvocationsFromAdViewer);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(handleInvocationsFromAdViewer);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(handleInvocationsFromAdViewer);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(handleInvocationsFromAdViewer);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(handleInvocationsFromAdViewer);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(handleInvocationsFromAdViewer);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(handleInvocationsFromAdViewer);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(handleInvocationsFromAdViewer);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(handleInvocationsFromAdViewer);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(handleInvocationsFromAdViewer);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(handleInvocationsFromAdViewer);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(handleInvocationsFromAdViewer);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(handleInvocationsFromAdViewer);
                }
            }
        }), new Pair(ExposedFunctionLocation.OM_START_SESSION, new vg4(this, adObject, 8)), new Pair(ExposedFunctionLocation.OM_FINISH_SESSION, new vg4(this, adObject, 9)), new Pair(ExposedFunctionLocation.OM_IMPRESSION, new vg4(this, adObject, 10)), new Pair(ExposedFunctionLocation.OM_GET_DATA, new Function0(this) { // from class: ug4
            public final /* synthetic */ HandleInvocationsFromAdViewer b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i29 = i20;
                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = this.b;
                switch (i29) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(handleInvocationsFromAdViewer);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(handleInvocationsFromAdViewer);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(handleInvocationsFromAdViewer);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(handleInvocationsFromAdViewer);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(handleInvocationsFromAdViewer);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(handleInvocationsFromAdViewer);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(handleInvocationsFromAdViewer);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(handleInvocationsFromAdViewer);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(handleInvocationsFromAdViewer);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(handleInvocationsFromAdViewer);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(handleInvocationsFromAdViewer);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(handleInvocationsFromAdViewer);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(handleInvocationsFromAdViewer);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(handleInvocationsFromAdViewer);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(handleInvocationsFromAdViewer);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(handleInvocationsFromAdViewer);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(handleInvocationsFromAdViewer);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(handleInvocationsFromAdViewer);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(handleInvocationsFromAdViewer);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(handleInvocationsFromAdViewer);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(handleInvocationsFromAdViewer);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(handleInvocationsFromAdViewer);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(handleInvocationsFromAdViewer);
                }
            }
        }), new Pair(ExposedFunctionLocation.IS_ATTRIBUTION_AVAILABLE, new Function0(this) { // from class: ug4
            public final /* synthetic */ HandleInvocationsFromAdViewer b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i29 = i21;
                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = this.b;
                switch (i29) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(handleInvocationsFromAdViewer);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(handleInvocationsFromAdViewer);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(handleInvocationsFromAdViewer);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(handleInvocationsFromAdViewer);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(handleInvocationsFromAdViewer);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(handleInvocationsFromAdViewer);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(handleInvocationsFromAdViewer);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(handleInvocationsFromAdViewer);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(handleInvocationsFromAdViewer);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(handleInvocationsFromAdViewer);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(handleInvocationsFromAdViewer);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(handleInvocationsFromAdViewer);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(handleInvocationsFromAdViewer);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(handleInvocationsFromAdViewer);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(handleInvocationsFromAdViewer);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(handleInvocationsFromAdViewer);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(handleInvocationsFromAdViewer);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(handleInvocationsFromAdViewer);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(handleInvocationsFromAdViewer);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(handleInvocationsFromAdViewer);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(handleInvocationsFromAdViewer);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(handleInvocationsFromAdViewer);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(handleInvocationsFromAdViewer);
                }
            }
        }), new Pair(ExposedFunctionLocation.ATTRIBUTION_REGISTER_VIEW, new vg4(this, adObject, 11)), new Pair(ExposedFunctionLocation.ATTRIBUTION_REGISTER_CLICK, new vg4(this, adObject, 12)), new Pair(ExposedFunctionLocation.HEADER_BIDDING_TOKEN_INCREMENT_WINS, new vg4(this, adObject, 13)), new Pair(ExposedFunctionLocation.HEADER_BIDDING_TOKEN_INCREMENT_STARTS, new Function0(this) { // from class: ug4
            public final /* synthetic */ HandleInvocationsFromAdViewer b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i29 = i22;
                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = this.b;
                switch (i29) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(handleInvocationsFromAdViewer);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(handleInvocationsFromAdViewer);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(handleInvocationsFromAdViewer);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(handleInvocationsFromAdViewer);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(handleInvocationsFromAdViewer);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(handleInvocationsFromAdViewer);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(handleInvocationsFromAdViewer);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(handleInvocationsFromAdViewer);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(handleInvocationsFromAdViewer);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(handleInvocationsFromAdViewer);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(handleInvocationsFromAdViewer);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(handleInvocationsFromAdViewer);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(handleInvocationsFromAdViewer);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(handleInvocationsFromAdViewer);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(handleInvocationsFromAdViewer);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(handleInvocationsFromAdViewer);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(handleInvocationsFromAdViewer);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(handleInvocationsFromAdViewer);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(handleInvocationsFromAdViewer);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(handleInvocationsFromAdViewer);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(handleInvocationsFromAdViewer);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(handleInvocationsFromAdViewer);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(handleInvocationsFromAdViewer);
                }
            }
        }), new Pair(ExposedFunctionLocation.HEADER_BIDDING_TOKEN_RESET, new Function0(this) { // from class: ug4
            public final /* synthetic */ HandleInvocationsFromAdViewer b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i29 = i23;
                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = this.b;
                switch (i29) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(handleInvocationsFromAdViewer);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(handleInvocationsFromAdViewer);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(handleInvocationsFromAdViewer);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(handleInvocationsFromAdViewer);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(handleInvocationsFromAdViewer);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(handleInvocationsFromAdViewer);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(handleInvocationsFromAdViewer);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(handleInvocationsFromAdViewer);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(handleInvocationsFromAdViewer);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(handleInvocationsFromAdViewer);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(handleInvocationsFromAdViewer);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(handleInvocationsFromAdViewer);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(handleInvocationsFromAdViewer);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(handleInvocationsFromAdViewer);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(handleInvocationsFromAdViewer);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(handleInvocationsFromAdViewer);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(handleInvocationsFromAdViewer);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(handleInvocationsFromAdViewer);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(handleInvocationsFromAdViewer);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(handleInvocationsFromAdViewer);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(handleInvocationsFromAdViewer);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(handleInvocationsFromAdViewer);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(handleInvocationsFromAdViewer);
                }
            }
        }), new Pair(ExposedFunctionLocation.LOAD_OFFERWALL_AD, new vg4(this, adObject, 14)), new Pair(ExposedFunctionLocation.SHOW_OFFERWALL_AD, new qy3(16)), new Pair(ExposedFunctionLocation.IS_OFFERWALL_AD_READY, new Function0(this) { // from class: ug4
            public final /* synthetic */ HandleInvocationsFromAdViewer b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i29 = i24;
                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = this.b;
                switch (i29) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(handleInvocationsFromAdViewer);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(handleInvocationsFromAdViewer);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(handleInvocationsFromAdViewer);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(handleInvocationsFromAdViewer);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(handleInvocationsFromAdViewer);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(handleInvocationsFromAdViewer);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(handleInvocationsFromAdViewer);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(handleInvocationsFromAdViewer);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(handleInvocationsFromAdViewer);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(handleInvocationsFromAdViewer);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(handleInvocationsFromAdViewer);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(handleInvocationsFromAdViewer);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(handleInvocationsFromAdViewer);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(handleInvocationsFromAdViewer);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(handleInvocationsFromAdViewer);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(handleInvocationsFromAdViewer);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(handleInvocationsFromAdViewer);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(handleInvocationsFromAdViewer);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(handleInvocationsFromAdViewer);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(handleInvocationsFromAdViewer);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(handleInvocationsFromAdViewer);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(handleInvocationsFromAdViewer);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(handleInvocationsFromAdViewer);
                }
            }
        }), new Pair(ExposedFunctionLocation.REQUEST_GET, new Function0(this) { // from class: ug4
            public final /* synthetic */ HandleInvocationsFromAdViewer b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i29 = i25;
                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = this.b;
                switch (i29) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(handleInvocationsFromAdViewer);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(handleInvocationsFromAdViewer);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(handleInvocationsFromAdViewer);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(handleInvocationsFromAdViewer);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(handleInvocationsFromAdViewer);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(handleInvocationsFromAdViewer);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(handleInvocationsFromAdViewer);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(handleInvocationsFromAdViewer);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(handleInvocationsFromAdViewer);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(handleInvocationsFromAdViewer);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(handleInvocationsFromAdViewer);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(handleInvocationsFromAdViewer);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(handleInvocationsFromAdViewer);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(handleInvocationsFromAdViewer);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(handleInvocationsFromAdViewer);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(handleInvocationsFromAdViewer);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(handleInvocationsFromAdViewer);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(handleInvocationsFromAdViewer);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(handleInvocationsFromAdViewer);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(handleInvocationsFromAdViewer);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(handleInvocationsFromAdViewer);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(handleInvocationsFromAdViewer);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(handleInvocationsFromAdViewer);
                }
            }
        }), new Pair(ExposedFunctionLocation.REQUEST_POST, new Function0(this) { // from class: ug4
            public final /* synthetic */ HandleInvocationsFromAdViewer b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i29 = i26;
                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = this.b;
                switch (i29) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(handleInvocationsFromAdViewer);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(handleInvocationsFromAdViewer);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(handleInvocationsFromAdViewer);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(handleInvocationsFromAdViewer);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(handleInvocationsFromAdViewer);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(handleInvocationsFromAdViewer);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(handleInvocationsFromAdViewer);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(handleInvocationsFromAdViewer);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(handleInvocationsFromAdViewer);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(handleInvocationsFromAdViewer);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(handleInvocationsFromAdViewer);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(handleInvocationsFromAdViewer);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(handleInvocationsFromAdViewer);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(handleInvocationsFromAdViewer);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(handleInvocationsFromAdViewer);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(handleInvocationsFromAdViewer);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(handleInvocationsFromAdViewer);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(handleInvocationsFromAdViewer);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(handleInvocationsFromAdViewer);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(handleInvocationsFromAdViewer);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(handleInvocationsFromAdViewer);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(handleInvocationsFromAdViewer);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(handleInvocationsFromAdViewer);
                }
            }
        }), new Pair(ExposedFunctionLocation.REQUEST_HEAD, new Function0(this) { // from class: ug4
            public final /* synthetic */ HandleInvocationsFromAdViewer b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i29 = i27;
                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = this.b;
                switch (i29) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(handleInvocationsFromAdViewer);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(handleInvocationsFromAdViewer);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(handleInvocationsFromAdViewer);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(handleInvocationsFromAdViewer);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(handleInvocationsFromAdViewer);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(handleInvocationsFromAdViewer);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(handleInvocationsFromAdViewer);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(handleInvocationsFromAdViewer);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(handleInvocationsFromAdViewer);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(handleInvocationsFromAdViewer);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(handleInvocationsFromAdViewer);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(handleInvocationsFromAdViewer);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(handleInvocationsFromAdViewer);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(handleInvocationsFromAdViewer);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(handleInvocationsFromAdViewer);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(handleInvocationsFromAdViewer);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(handleInvocationsFromAdViewer);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(handleInvocationsFromAdViewer);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(handleInvocationsFromAdViewer);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(handleInvocationsFromAdViewer);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(handleInvocationsFromAdViewer);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(handleInvocationsFromAdViewer);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(handleInvocationsFromAdViewer);
                }
            }
        }), new Pair(ExposedFunctionLocation.SET_OPPORTUNITY_TTL, new Function0() { // from class: wg4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i29 = i28;
                AdObject adObject2 = adObject;
                switch (i29) {
                    case 0:
                        return CommonAdViewerExposedFunctionsKt.updateTrackingToken(adObject2);
                    case 1:
                        return CommonAdViewerExposedFunctionsKt.setOpportunityTTL(adObject2);
                    default:
                        return CommonAdViewerExposedFunctionsKt.setOrientation(adObject2);
                }
            }
        }), new Pair(ExposedFunctionLocation.GET_EXTRA, new vg4(this, adObject, 15)));
    }
}
