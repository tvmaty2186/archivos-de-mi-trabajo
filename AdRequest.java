package io.bidmachine;

import android.content.Context;
import android.os.Handler;
import android.security.NetworkSecurityPolicy;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.ListValue;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Value;
import com.explorestack.protobuf.adcom.Placement;
import com.explorestack.protobuf.openrtb.Openrtb;
import com.explorestack.protobuf.openrtb.Request;
import com.explorestack.protobuf.openrtb.Response;
import com.newleaf.app.android.victor.config.AppConstants;
import defpackage.a23;
import defpackage.ac3;
import defpackage.ae;
import defpackage.az5;
import defpackage.b7a;
import defpackage.b7c;
import defpackage.be;
import defpackage.br7;
import defpackage.c6;
import defpackage.ce;
import defpackage.db0;
import defpackage.dzb;
import defpackage.e8c;
import defpackage.eb0;
import defpackage.ee;
import defpackage.h9c;
import defpackage.j8c;
import defpackage.jr0;
import defpackage.js1;
import defpackage.kd;
import defpackage.kq5;
import defpackage.pra;
import defpackage.qf;
import defpackage.rya;
import defpackage.s12;
import defpackage.sv8;
import defpackage.t6c;
import defpackage.tv;
import defpackage.u7a;
import defpackage.vu8;
import defpackage.w10;
import defpackage.yd;
import defpackage.yj0;
import defpackage.zd;
import io.bidmachine.AdRequest;
import io.bidmachine.AdRequestParameters;
import io.bidmachine.core.NetworkRequest$Method;
import io.bidmachine.protobuf.RequestExtension;
import io.bidmachine.protobuf.ResponsePayload;
import io.bidmachine.protobuf.sdk.MaskedSignals;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AdRequest<SelfType extends AdRequest, AdRequestParametersType extends AdRequestParameters, UnifiedAdRequestParamsType extends pra> {

    @Nullable
    List<AdRequestListener<SelfType>> adRequestListeners;

    @NonNull
    private final AdRequestParametersType adRequestParameters;

    @Nullable
    AdResponse adResponse;

    @NonNull
    private final p adResponseLoader;

    @NonNull
    final Queue<String> auctionUrlQueue;
    private final String id;

    @Nullable
    List<ee> internalAdRequestListeners;
    private final AtomicBoolean isApiRequestCanceled;
    private final AtomicBoolean isApiRequestCompleted;
    private final AtomicBoolean isDestroyed;
    private final AtomicBoolean isLoading;
    private final AtomicBoolean isRequestExpired;

    @Nullable
    private NetworkAdUnitManager networkAdUnitManager;
    private final b7a tag = new b7a("AdRequest");
    private final Runnable timeOutRunnable;

    @NonNull
    private final BidMachineTrackingObject trackingObject;

    @Nullable
    private UnifiedAdRequestParamsType unifiedAdRequestParams;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface AdRequestListener<AdRequestType extends AdRequest> {
        void onRequestExpired(@NonNull AdRequestType adrequesttype);

        void onRequestFailed(@NonNull AdRequestType adrequesttype, @NonNull eb0 eb0Var);

        void onRequestSuccess(@NonNull AdRequestType adrequesttype, @NonNull w10 w10Var);
    }

    public AdRequest(@NonNull AdRequestParametersType adrequestparameterstype) {
        String string = UUID.randomUUID().toString();
        this.id = string;
        this.isLoading = new AtomicBoolean(false);
        this.isApiRequestCanceled = new AtomicBoolean(false);
        this.isApiRequestCompleted = new AtomicBoolean(false);
        this.isRequestExpired = new AtomicBoolean(false);
        this.isDestroyed = new AtomicBoolean(false);
        this.timeOutRunnable = new c6(this, 1);
        this.trackingObject = new BidMachineTrackingObject(string);
        this.adRequestParameters = adrequestparameterstype;
        this.adResponseLoader = new p(string);
        this.auctionUrlQueue = new LinkedList();
    }

    private boolean canProcessApiRequestResult() {
        return (isCompleted() || isCanceled() || isDestroyed()) ? false : true;
    }

    private boolean canSendApiRequest() {
        return !isDestroyed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$build$2(t tVar, RequestExtension.Builder builder) {
        String str = (String) tVar.n.a;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        builder.setIfv(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$build$3(t tVar, MaskedSignals.Builder builder, io.bidmachine.internal.j jVar) {
        String str = (String) tVar.n.a;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        builder.setIfv(jr0.Y(jVar.a(tv.S(str))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$collectNetworkConfig$5(NetworkConfig networkConfig, String str) {
        return js1.i(networkConfig.getNetworkKey(), " was removed from AdRequest: ", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$destroy$8() {
        return "destroy";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$log$12(kq5 kq5Var) {
        return String.format("%s - %s", this.adRequestParameters.getAdsType(), kq5Var.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$logError$13(kq5 kq5Var) {
        return String.format("%s - %s", this.adRequestParameters.getAdsType(), kq5Var.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$notifyMediationLoss$7(String str, Double d) {
        return "notifyMediationLoss (winnerNetworkName - " + str + ", winnerNetworkPrice - " + d + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$notifyMediationWin$6() {
        return "notifyMediationWin";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$processApiRequestSuccess$10(AdResponse adResponse) {
        return String.format("Request success - %s", adResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$processExpired$9() {
        return "Request expired";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$processRequestFail$11(eb0 eb0Var) {
        return "Request fail - " + eb0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void log(@NonNull kq5 kq5Var) {
        az5.b(this.tag, new yd(this, kq5Var, 1));
    }

    private void logError(@NonNull kq5 kq5Var) {
        az5.f(this.tag, new yd(this, kq5Var, 0));
    }

    @NonNull
    private NetworkAdUnitManager obtainNetworkAdUnitManager() {
        if (this.networkAdUnitManager == null) {
            this.networkAdUnitManager = new NetworkAdUnitManager();
        }
        return this.networkAdUnitManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processApiRequestCancel() {
        if (canProcessApiRequestResult()) {
            setLoading(false);
            this.isApiRequestCanceled.set(true);
            unsubscribeTimeOut();
            this.trackingObject.eventFinish(TrackEventType.AuctionRequestCancel, getAdsType(), null, null);
            this.trackingObject.clearEvent(TrackEventType.AuctionRequest);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processRequestObject(@NonNull Context context) {
        prepareUrls();
        Object objBuild = build(context);
        if (objBuild instanceof Request) {
            processRequestBuilder(new ApiRequest.Builder().setRequestData((Request) objBuild).setDataBinder(getAdsType().getBinder()), pollUrl());
        } else {
            processRequestFail(objBuild instanceof eb0 ? (eb0) objBuild : eb0.c("Failed to create ad request"));
        }
    }

    private void setLoading(boolean z) {
        this.isLoading.set(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void subscribeTimeOut() {
        int iObtainTimeOutMs = obtainTimeOutMs();
        if (iObtainTimeOutMs > 0) {
            rya.b.postDelayed(this.timeOutRunnable, iObtainTimeOutMs);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unsubscribeTimeOut() {
        rya.b.removeCallbacks(this.timeOutRunnable);
    }

    public void addInternalListener(@Nullable ee eeVar) {
        if (eeVar != null) {
            if (this.internalAdRequestListeners == null) {
                this.internalAdRequestListeners = new CopyOnWriteArrayList();
            }
            this.internalAdRequestListeners.add(eeVar);
        }
    }

    public void addListener(@Nullable AdRequestListener<SelfType> adRequestListener) {
        if (adRequestListener != null) {
            if (this.adRequestListeners == null) {
                this.adRequestListeners = new CopyOnWriteArrayList();
            }
            this.adRequestListeners.add(adRequestListener);
        }
    }

    @Nullable
    public Object build(@NonNull Context context) {
        try {
            String str = t.c().t;
            if (TextUtils.isEmpty(str)) {
                return eb0.d("SellerId");
            }
            t tVarC = t.c();
            b7c b7cVarD = tVarC.d(context);
            io.bidmachine.internal.k kVar = b7cVarD.f;
            io.bidmachine.internal.j jVar = b7cVarD.f322h;
            zd zdVar = new zd(context, 0);
            kVar.c(zdVar, zdVar, new defpackage.s(3));
            TargetingParams targetingParams = (TargetingParams) sv8.resolveParams(this.adRequestParameters.getTargetingParams(), tVarC.u);
            PriceFloorParams priceFloorParams = this.adRequestParameters.getPriceFloorParams();
            Map<String, Double> priceFloors = (priceFloorParams == null || priceFloorParams.getPriceFloors().isEmpty()) ? tVarC.g.getPriceFloors() : priceFloorParams.getPriceFloors();
            if (priceFloors.isEmpty()) {
                return eb0.d("PriceFloors");
            }
            Request.Builder builderNewBuilder = Request.newBuilder();
            Map<String, Double> map = priceFloors;
            MaskedSignals.Builder builderNewBuilder2 = MaskedSignals.newBuilder();
            Request.Item.Builder builderNewBuilder3 = Request.Item.newBuilder();
            builderNewBuilder3.setId(UUID.randomUUID().toString());
            boolean z = true;
            builderNewBuilder3.setQty(1);
            for (Map.Entry<String, Double> entry : map.entrySet()) {
                boolean z2 = z;
                Request.Item.Deal.Builder builderNewBuilder4 = Request.Item.Deal.newBuilder();
                builderNewBuilder4.setId(entry.getKey());
                builderNewBuilder4.setFlr(entry.getValue().doubleValue());
                builderNewBuilder4.setFlrcur(AppConstants.CURRENCY_TYPE);
                builderNewBuilder3.addDeal(builderNewBuilder4);
                tVarC = tVarC;
                z = z2;
            }
            t tVar = tVarC;
            builderNewBuilder.setContext(Any.pack(RequestDataRetriever.createContext(context, tVar, b7cVarD, targetingParams, builderNewBuilder2, null, getAdsType())));
            builderNewBuilder.setTest(tVar.w);
            builderNewBuilder.addCur(AppConstants.CURRENCY_TYPE);
            builderNewBuilder.setAt(2);
            builderNewBuilder.setTmax(10000);
            Placement.Builder builderNewBuilder5 = Placement.newBuilder();
            builderNewBuilder5.setSsai(0);
            builderNewBuilder5.setSdk(BidMachine.NAME);
            builderNewBuilder5.setSdkver("3.8.0");
            Handler handler = rya.a;
            builderNewBuilder5.setSecure(!NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted());
            for (Message.Builder builder : collectPlacementFormats(context, null, this.adRequestParameters.getAdPlacementConfig())) {
                if (builder instanceof Placement.DisplayPlacement.Builder) {
                    Placement.DisplayPlacement.Builder builder2 = (Placement.DisplayPlacement.Builder) builder;
                    onBeforeSetDisplayPlacementBuilder(builder2);
                    builderNewBuilder5.setDisplay(builder2);
                } else {
                    if (!(builder instanceof Placement.VideoPlacement.Builder)) {
                        throw new IllegalArgumentException("Unsupported display type: " + builder);
                    }
                    Placement.VideoPlacement.Builder builder3 = (Placement.VideoPlacement.Builder) builder;
                    onBeforeSetVideoPlacementBuilder(builder3);
                    builderNewBuilder5.setVideo(builder3);
                }
            }
            Struct.Builder builderNewBuilder6 = Struct.newBuilder();
            AtomicBoolean atomicBoolean = t6c.a;
            builderNewBuilder6.putFields(ProtoExtConstants.Source.OMID_PN, Value.newBuilder().setStringValue("Appodeal").build());
            builderNewBuilder6.putFields(ProtoExtConstants.Source.OMID_PV, Value.newBuilder().setStringValue(BuildConfig.OMSDK_VERSION_NAME).build());
            ListValue.Builder builderNewBuilder7 = ListValue.newBuilder();
            Iterator it = q.a().c(this.adRequestParameters).iterator();
            while (it.hasNext()) {
                builderNewBuilder7.addValues(((AdResponse) it.next()).createBidCacheExtensionValue());
            }
            if (builderNewBuilder7.getValuesCount() > 0) {
                builderNewBuilder6.putFields("bid_cache", Value.newBuilder().setListValue(builderNewBuilder7).build());
            }
            if (builderNewBuilder6.getFieldsCount() > 0) {
                builderNewBuilder5.setExt(builderNewBuilder6);
            }
            onBuildPlacement(builderNewBuilder5);
            builderNewBuilder3.setSpec(Any.pack(builderNewBuilder5.build()));
            builderNewBuilder.addItem(builderNewBuilder3.build());
            Struct.Builder builderNewBuilder8 = Struct.newBuilder();
            Struct privateStruct = ExtraParamsManager.get().getPrivateStruct(context);
            if (privateStruct != null) {
                builderNewBuilder8.putAllFields(privateStruct.getFieldsMap());
            }
            if (builderNewBuilder8.getFieldsCount() > 0) {
                builderNewBuilder.setExt(builderNewBuilder8.build());
            }
            RequestExtension.Builder builderNewBuilder9 = RequestExtension.newBuilder();
            builderNewBuilder9.setSellerId(str);
            builderNewBuilder9.setBmIfv(tVar.e(context));
            int i2 = 0;
            kVar.c(new ae(i2, tVar, builderNewBuilder9), new be(tVar, i2, builderNewBuilder2, jVar), new defpackage.s(4));
            builderNewBuilder9.setSessionId(b7cVarD.a);
            builderNewBuilder.addExtProto(Any.pack(builderNewBuilder9.build()));
            return builderNewBuilder.build();
        } catch (Throwable th) {
            az5.i(th);
            return eb0.e("Exception creating ad request", th);
        }
    }

    public void cancel() {
        p pVar = this.adResponseLoader;
        az5.c(pVar.a, "cancel");
        o oVar = pVar.c;
        if (oVar != null) {
            oVar.a();
            pVar.c = null;
        }
    }

    @Nullable
    public eb0 checkBidPayload(@NonNull ResponsePayload responsePayload) {
        if (responsePayload == ResponsePayload.getDefaultInstance()) {
            return eb0.b("BidPayload is default instance");
        }
        try {
            Placement requestItemSpec = responsePayload.getRequestItemSpec();
            if (requestItemSpec != Placement.getDefaultInstance()) {
                return this.adRequestParameters.checkPlacement(requestItemSpec);
            }
            return null;
        } catch (Throwable th) {
            az5.i(th);
            return eb0.e("Exception validating BidPayload", th);
        }
    }

    public void clearNetworkAdUnits() {
        obtainNetworkAdUnitManager().notifyNetworkClearAuction();
    }

    @NonNull
    public List<NetworkConfig> collectNetworkConfig(@NonNull Context context, @NonNull AdsType adsType, @Nullable List<String> list) {
        HashMap map = new HashMap();
        List<NetworkConfig> networkConfigList = this.adRequestParameters.getNetworkConfigList();
        if (networkConfigList == null) {
            Map<String, NetworkConfig> mapCopyOrNullInitializedNetworkConfigs = NetworkRegistry.copyOrNullInitializedNetworkConfigs(adsType);
            Handler handler = rya.a;
            if (mapCopyOrNullInitializedNetworkConfigs != null) {
                map.putAll(mapCopyOrNullInitializedNetworkConfigs);
            }
        } else {
            map.putAll(NetworkRegistry.createInitNetworkConfigMap());
            for (NetworkConfig networkConfig : networkConfigList) {
                String strCheckAndPutNetwork = NetworkRegistry.checkAndPutNetwork(context, adsType, networkConfig, map);
                if (strCheckAndPutNetwork != null) {
                    logError(new defpackage.j(1, (Object) networkConfig, strCheckAndPutNetwork));
                }
            }
        }
        if (list != null) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                if (!list.contains((String) ((Map.Entry) it.next()).getKey())) {
                    it.remove();
                }
            }
        }
        Map<String, NetworkConfig> mapCopyOrNullInitializedCoreNetworkConfigs = NetworkRegistry.copyOrNullInitializedCoreNetworkConfigs(adsType);
        Handler handler2 = rya.a;
        if (mapCopyOrNullInitializedCoreNetworkConfigs != null) {
            map.putAll(mapCopyOrNullInitializedCoreNetworkConfigs);
        }
        return new ArrayList(map.values());
    }

    @NonNull
    public List<Message.Builder> collectPlacementFormats(@NonNull Context context, @Nullable List<String> list, @Nullable AdPlacementConfig adPlacementConfig) throws IllegalStateException {
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        AdsType adsType = getAdsType();
        adsType.collectPlacements(new SimpleContextProvider(context), this, obtainUnifiedRequestParams(context), collectNetworkConfig(context, adsType, list), arrayList, copyOnWriteArrayList, adPlacementConfig, t.c().y);
        this.networkAdUnitManager = new NetworkAdUnitManager(copyOnWriteArrayList);
        return arrayList;
    }

    @NonNull
    public abstract UnifiedAdRequestParamsType createUnifiedAdRequestParams(@NonNull AdRequestParametersType adrequestparameterstype, @NonNull u7a u7aVar, @NonNull s12 s12Var);

    public void destroy() {
        if (this.isDestroyed.compareAndSet(false, true)) {
            log(new a23(28));
            this.trackingObject.eventFinish(TrackEventType.AuctionRequestDestroy, false, getAdsType(), this.adResponse, null);
            cancel();
            unsubscribeTimeOut();
            this.trackingObject.clear();
            BidMachineFetcher.release(this);
            notifyRequestDestroyed();
            this.unifiedAdRequestParams = null;
            AdResponse adResponse = this.adResponse;
            if (adResponse != null) {
                adResponse.detachAdRequest(this);
                this.adResponse = null;
            }
        }
    }

    @NonNull
    public AdRequestParametersType getAdRequestParameters() {
        return this.adRequestParameters;
    }

    @Nullable
    public AdResponse getAdResponse() {
        return this.adResponse;
    }

    @NonNull
    public final AdsType getAdsType() {
        return this.adRequestParameters.getAdsType();
    }

    @Nullable
    public w10 getAuctionResult() {
        AdResponse adResponse = this.adResponse;
        if (adResponse != null) {
            return adResponse.getAuctionResult();
        }
        return null;
    }

    public boolean isAdResponseExpired() {
        AdResponse adResponse = this.adResponse;
        return adResponse != null && adResponse.isExpired();
    }

    public boolean isCanceled() {
        return this.isApiRequestCanceled.get();
    }

    public boolean isCompleted() {
        return this.isApiRequestCompleted.get();
    }

    public boolean isDestroyed() {
        return this.isDestroyed.get();
    }

    public boolean isExpired() {
        return isAdResponseExpired() || this.isRequestExpired.get();
    }

    public boolean isLoading() {
        return this.isLoading.get();
    }

    public boolean isPlacementBuilderMatch(@NonNull br7 br7Var) {
        return true;
    }

    public void notifyMediationLoss(@Nullable String str, @Nullable Double d) {
        eb0 eb0Var;
        if (isCompleted()) {
            log(new defpackage.j(2, str, d));
            AdResponse adResponse = this.adResponse;
            if (adResponse != null) {
                adResponse.processMediationLoss();
            }
            if (isDestroyed()) {
                eb0Var = eb0.j;
            } else {
                eb0Var = isExpired() ? eb0.f2671i : null;
            }
            ac3 ac3Var = new ac3();
            ac3Var.b = str;
            ac3Var.c = d;
            this.trackingObject.eventFinish(TrackEventType.MediationLoss, getAdsType(), ac3Var, eb0Var);
        }
    }

    public void notifyMediationWin() {
        eb0 eb0Var;
        if (isCompleted()) {
            log(new a23(27));
            if (isDestroyed()) {
                eb0Var = eb0.j;
            } else {
                eb0Var = isExpired() ? eb0.f2671i : null;
            }
            this.trackingObject.eventFinish(TrackEventType.MediationWin, false, getAdsType(), this.adResponse, eb0Var);
        }
    }

    public void notifyRequestDestroyed() {
        List<ee> list = this.internalAdRequestListeners;
        if (list != null) {
            Iterator<ee> it = list.iterator();
            while (it.hasNext()) {
                BidMachineAd bidMachineAd = ((yj0) it.next()).a;
                if (this == bidMachineAd.adRequest) {
                    bidMachineAd.destroy();
                }
            }
        }
    }

    public int obtainTimeOutMs() {
        Integer timeOutMs;
        int i2 = t.c().x;
        return (i2 > 0 || (timeOutMs = this.adRequestParameters.getTimeOutMs()) == null || timeOutMs.intValue() <= 0) ? i2 : timeOutMs.intValue();
    }

    @NonNull
    public final UnifiedAdRequestParamsType obtainUnifiedRequestParams(@NonNull Context context) {
        if (this.unifiedAdRequestParams == null) {
            t tVarC = t.c();
            TargetingParams targetingParams = (TargetingParams) sv8.resolveParams(this.adRequestParameters.getTargetingParams(), tVarC.u);
            b7c b7cVarD = tVarC.d(context);
            this.unifiedAdRequestParams = (UnifiedAdRequestParamsType) createUnifiedAdRequestParams(this.adRequestParameters, new TargetingInfoImpl(targetingParams), b7cVarD.g);
        }
        return this.unifiedAdRequestParams;
    }

    public String pollUrl() {
        if (this.auctionUrlQueue.isEmpty()) {
            this.auctionUrlQueue.addAll(UrlProvider.getAuctionUrlQueue());
        }
        return this.auctionUrlQueue.poll();
    }

    public void prepareUrls() {
        this.auctionUrlQueue.clear();
        this.auctionUrlQueue.addAll(UrlProvider.getAuctionUrlQueue());
    }

    public void processApiRequestFail(@Nullable eb0 eb0Var, boolean z) {
        if (canProcessApiRequestResult()) {
            setLoading(false);
            this.isApiRequestCompleted.set(true);
            if (eb0Var == null) {
                eb0Var = eb0.r;
            }
            processRequestFail(eb0Var, z);
        }
    }

    public void processApiRequestLoadedFail(@NonNull ApiRequest.Builder<Request, Response> builder, @Nullable eb0 eb0Var) {
        String strPoll;
        if (canProcessApiRequestResult()) {
            if (eb0Var == eb0.r || (strPoll = this.auctionUrlQueue.poll()) == null) {
                processApiRequestFail(eb0Var);
            } else {
                processRequestBuilder(builder, strPoll);
            }
        }
    }

    public void processApiRequestSuccess(@NonNull AdResponse adResponse) {
        if (!canProcessApiRequestResult()) {
            adResponse.detachAdRequest(this);
            return;
        }
        setLoading(false);
        this.isApiRequestCompleted.set(true);
        unsubscribeTimeOut();
        log(new kd(1, adResponse));
        setAdResponse(adResponse);
        adResponse.attachAdRequest(this);
        List<AdRequestListener<SelfType>> list = this.adRequestListeners;
        if (list != null) {
            Iterator<AdRequestListener<SelfType>> it = list.iterator();
            while (it.hasNext()) {
                it.next().onRequestSuccess(this, adResponse.getAuctionResult());
            }
        }
        Iterator it2 = t.c().m.iterator();
        while (it2.hasNext()) {
            ((AdRequestListener) it2.next()).onRequestSuccess(this, adResponse.getAuctionResult());
        }
        this.trackingObject.eventFinish(TrackEventType.AuctionRequest, false, getAdsType(), adResponse, null);
    }

    public void processBidPayload(@NonNull ResponsePayload responsePayload) {
        eb0 eb0VarCheckBidPayload = checkBidPayload(responsePayload);
        if (eb0VarCheckBidPayload != null) {
            eb0 eb0VarB = eb0.b("BidPayload does not match with AdRequest");
            processRequestFail(new eb0(101, eb0VarB.b, eb0VarB.c, eb0VarCheckBidPayload));
            return;
        }
        Openrtb responseCache = responsePayload.getResponseCache();
        if (responseCache != null && responseCache != Openrtb.getDefaultInstance()) {
            db0.a(this.adRequestParameters, obtainNetworkAdUnitManager(), responseCache.getResponse(), new h9c(this, 3));
            return;
        }
        String responseCacheUrl = responsePayload.getResponseCacheUrl();
        if (TextUtils.isEmpty(responseCacheUrl) || !rya.i(responseCacheUrl)) {
            processRequestFail(eb0.b("BidPayload does not contain Response or URL"));
        } else {
            retrieveBody(responseCacheUrl);
        }
    }

    public void processExpired() {
        log(new a23(29));
        this.isRequestExpired.set(true);
        List<AdRequestListener<SelfType>> list = this.adRequestListeners;
        if (list != null) {
            Iterator<AdRequestListener<SelfType>> it = list.iterator();
            while (it.hasNext()) {
                it.next().onRequestExpired(this);
            }
        }
        Iterator it2 = t.c().m.iterator();
        while (it2.hasNext()) {
            ((AdRequestListener) it2.next()).onRequestExpired(this);
        }
        this.trackingObject.eventFinish(TrackEventType.AuctionRequestExpired, false, getAdsType(), this.adResponse, null);
    }

    public void processRequestBuilder(@NonNull ApiRequest.Builder<Request, Response> builder, @NonNull String str) {
        if (canSendApiRequest()) {
            builder.url(str);
            p pVar = this.adResponseLoader;
            AdRequestParametersType adrequestparameterstype = this.adRequestParameters;
            NetworkAdUnitManager networkAdUnitManagerObtainNetworkAdUnitManager = obtainNetworkAdUnitManager();
            b bVar = new b(this, str, builder);
            az5.c(pVar.a, "load");
            o oVar = pVar.c;
            if (oVar != null) {
                oVar.a();
            }
            o oVar2 = new o(pVar.b, builder.getUrl(), adrequestparameterstype, networkAdUnitManagerObtainNetworkAdUnitManager, bVar);
            pVar.c = oVar2;
            builder.setCallback(oVar2);
            builder.setCancelCallback(pVar.c);
            j8c j8cVarH = j8c.h();
            String str2 = pVar.b;
            ApiRequest<Request, Response> apiRequestRequest = builder.request();
            synchronized (j8cVarH.a) {
                ((HashMap) j8cVarH.b).put(str2, apiRequestRequest);
            }
        }
    }

    public void processRequestFail(@NonNull eb0 eb0Var, boolean z) {
        log(new ce(eb0Var, 0));
        unsubscribeTimeOut();
        if (z) {
            clearNetworkAdUnits();
        }
        List<AdRequestListener<SelfType>> list = this.adRequestListeners;
        if (list != null) {
            Iterator<AdRequestListener<SelfType>> it = list.iterator();
            while (it.hasNext()) {
                it.next().onRequestFailed(this, eb0Var);
            }
        }
        Iterator it2 = t.c().m.iterator();
        while (it2.hasNext()) {
            ((AdRequestListener) it2.next()).onRequestFailed(this, eb0Var);
        }
        this.trackingObject.eventFinish(TrackEventType.AuctionRequest, getAdsType(), null, eb0Var);
    }

    public void removeInternalListener(@Nullable ee eeVar) {
        List<ee> list = this.internalAdRequestListeners;
        if (list == null || eeVar == null) {
            return;
        }
        list.remove(eeVar);
    }

    public void removeListener(@Nullable AdRequestListener<SelfType> adRequestListener) {
        List<AdRequestListener<SelfType>> list = this.adRequestListeners;
        if (list == null || adRequestListener == null) {
            return;
        }
        list.remove(adRequestListener);
    }

    public void request(@NonNull Context context) {
        if (!t.c().c.get()) {
            processRequestFail(eb0.c("BidMachine not initialized"));
            return;
        }
        if (isDestroyed()) {
            processRequestFail(eb0.j);
            return;
        }
        eb0 eb0VarVerifyRequest = verifyRequest();
        if (eb0VarVerifyRequest != null) {
            processRequestFail(eb0VarVerifyRequest);
            return;
        }
        if (isLoading()) {
            return;
        }
        setLoading(true);
        Context applicationContext = context.getApplicationContext();
        if (dzb.b == null) {
            synchronized (dzb.class) {
                try {
                    if (dzb.b == null) {
                        int iAvailableProcessors = Runtime.getRuntime().availableProcessors() * 2;
                        dzb.b = new dzb(iAvailableProcessors, iAvailableProcessors, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        dzb.b.execute(new a(this, applicationContext));
    }

    public void retrieveBody(@NonNull String str) {
        processRequestBuilder(new ApiRequest.Builder().setMethod(NetworkRequest$Method.Get).setDataBinder(new ApiRequest.ApiResponseAuctionDataBinder()), str);
    }

    public void setAdResponse(@Nullable AdResponse adResponse) {
        this.adResponse = adResponse;
        this.trackingObject.setAdResponse(adResponse);
    }

    public void setAuctionUrl(@NonNull String str) {
        this.auctionUrlQueue.clear();
        this.auctionUrlQueue.add(str);
    }

    @NonNull
    public String toString() {
        return this.tag.toString();
    }

    public eb0 verifyRequest() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$build$1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$build$4() {
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static abstract class AdRequestBuilderImpl<SelfType extends vu8, ReturnType extends AdRequest<ReturnType, AdRequestParametersType, ?>, AdRequestParametersType extends AdRequestParameters> implements vu8 {

        @NonNull
        protected AdPlacementConfig adPlacementConfig;

        @Nullable
        ResponsePayload bidPayload;

        @Nullable
        AdRequestListener<ReturnType> listener;

        @Nullable
        List<NetworkConfig> networkConfigList;

        @Nullable
        PriceFloorParams priceFloorParams;

        @Nullable
        TargetingParams targetingParams;

        @Nullable
        Integer timeOutMs;

        public AdRequestBuilderImpl(@NonNull AdPlacementConfig adPlacementConfig) {
            this.adPlacementConfig = adPlacementConfig;
        }

        private void fillAdRequestParameters(@NonNull AdRequestParametersType adrequestparameterstype) {
            adrequestparameterstype.setAdPlacementConfig(this.adPlacementConfig);
            adrequestparameterstype.setPriceFloorParams(this.priceFloorParams);
            adrequestparameterstype.setTargetingParams(this.targetingParams);
            adrequestparameterstype.setNetworkConfigList(this.networkConfigList);
            adrequestparameterstype.setTimeOutMs(this.timeOutMs);
            adrequestparameterstype.setBidPayload(this.bidPayload);
        }

        @NonNull
        public ReturnType build() {
            String stringValue;
            ResponsePayload responsePayload = this.bidPayload;
            BidMachineTrackingObject bidMachineTrackingObject = u.a;
            AdRequest adRequest = null;
            if (responsePayload != null) {
                try {
                    Value value = responsePayload.getResponseCache().getResponse().getExt().getFieldsMap().get("tokenHashValue");
                    stringValue = value == null ? null : value.getStringValue();
                } catch (Throwable unused) {
                }
                az5.b("BidTokenManager", new qf(stringValue, 18));
                if (!TextUtils.isEmpty(stringValue)) {
                    BidToken bidTokenC = u.c(stringValue);
                    if (bidTokenC == null) {
                        az5.b("BidTokenManager", new qf(stringValue, 19));
                    } else {
                        adRequest = bidTokenC.getAdRequest();
                    }
                }
            }
            if (adRequest == null) {
                adRequest = (ReturnType) build(createAdRequestParameters());
            }
            fillAdRequestParameters(adRequest.getAdRequestParameters());
            adRequest.addListener(this.listener);
            return (ReturnType) adRequest;
        }

        @NonNull
        public abstract ReturnType build(@NonNull AdRequestParametersType adrequestparameterstype);

        @NonNull
        public abstract AdRequestParametersType createAdRequestParameters();

        public void fillNetworkConfigs(@Nullable List<NetworkConfig> list) {
            if (list == null) {
                this.networkConfigList = new ArrayList();
            } else {
                this.networkConfigList = list;
            }
        }

        @NonNull
        public SelfType setBidPayload(@Nullable String str) {
            if (str == null) {
                this.bidPayload = null;
                return this;
            }
            try {
                this.bidPayload = ResponsePayload.parseFrom(Base64.decode(str, 0));
            } catch (Throwable th) {
                az5.i(th);
            }
            if (this.bidPayload == null) {
                this.bidPayload = ResponsePayload.getDefaultInstance();
            }
            return this;
        }

        @NonNull
        @Deprecated(since = "3.5.0")
        public SelfType setCustomParams(@Nullable CustomParams customParams) {
            this.adPlacementConfig = this.adPlacementConfig.newBuilder().withCustomParams(customParams).build();
            return this;
        }

        @NonNull
        public SelfType setListener(@Nullable AdRequestListener<ReturnType> adRequestListener) {
            this.listener = adRequestListener;
            return this;
        }

        @NonNull
        public SelfType setLoadingTimeOut(@Nullable Integer num) {
            this.timeOutMs = num;
            return this;
        }

        @NonNull
        public SelfType setNetworks(@Nullable String str) {
            List<NetworkConfig> list = null;
            if (!TextUtils.isEmpty(str)) {
                try {
                    ArrayList arrayList = new ArrayList();
                    try {
                        JSONArray jSONArray = new JSONArray(str);
                        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                            NetworkConfig networkConfigB = e8c.b(t.c().s, jSONArray.getJSONObject(i2));
                            if (networkConfigB != null) {
                                arrayList.add(networkConfigB);
                            }
                        }
                        list = arrayList;
                    } catch (Exception e) {
                        e = e;
                        list = arrayList;
                        az5.i(e);
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
            fillNetworkConfigs(list);
            return this;
        }

        @NonNull
        @Deprecated(since = "3.5.0")
        public SelfType setPlacementId(@Nullable String str) {
            this.adPlacementConfig = this.adPlacementConfig.newBuilder().withPlacementId(str).build();
            return this;
        }

        @NonNull
        public SelfType setPriceFloorParams(@Nullable PriceFloorParams priceFloorParams) {
            this.priceFloorParams = priceFloorParams;
            return this;
        }

        @NonNull
        public SelfType setTargetingParams(@Nullable TargetingParams targetingParams) {
            this.targetingParams = targetingParams;
            return this;
        }

        @NonNull
        @Deprecated
        public SelfType setSessionAdParams(@Nullable SessionAdParams sessionAdParams) {
            return this;
        }

        @NonNull
        public SelfType setNetworks(@Nullable List<NetworkConfig> list) {
            fillNetworkConfigs(list);
            return this;
        }
    }

    public void onBeforeSetDisplayPlacementBuilder(@NonNull Placement.DisplayPlacement.Builder builder) {
    }

    public void onBeforeSetVideoPlacementBuilder(@NonNull Placement.VideoPlacement.Builder builder) {
    }

    public void onBuildPlacement(@NonNull Placement.Builder builder) {
    }

    public void processApiRequestFail(@Nullable eb0 eb0Var) {
        processApiRequestFail(eb0Var, true);
    }

    public void notifyMediationLoss() {
        notifyMediationLoss(null, null);
    }

    public void processRequestFail(@NonNull eb0 eb0Var) {
        processRequestFail(eb0Var, true);
    }
}
