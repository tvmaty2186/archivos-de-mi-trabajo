package io.bidmachine;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Value;
import com.explorestack.protobuf.adcom.Ad;
import com.explorestack.protobuf.openrtb.Response;
import com.facebook.AuthenticationTokenClaims;
import defpackage.a91;
import defpackage.az5;
import defpackage.b7a;
import defpackage.c5c;
import defpackage.eb0;
import defpackage.he;
import defpackage.j4c;
import defpackage.jd;
import defpackage.kd;
import defpackage.lb0;
import defpackage.md;
import defpackage.qub;
import defpackage.rya;
import defpackage.w10;
import io.bidmachine.core.VisibilitySource;
import io.bidmachine.protobuf.AdCacheControl;
import io.bidmachine.protobuf.AdExtension;
import io.bidmachine.util.SystemComponent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class AdResponse implements ExpirationHandler.Listener {

    @NonNull
    private static final String CLICK_BROWSER = "clickbrowser";

    @NonNull
    private static final String CLICK_X = "click_x";

    @NonNull
    private static final String CLICK_Y = "click_y";
    private static final long DEF_EXPIRATION_TIME_SEC = 1740;

    @NonNull
    private static final String VIEWPORT_HEIGHT = "viewport_height";

    @NonNull
    private static final String VIEWPORT_WIDTH = "viewport_width";

    @NonNull
    private final Ad ad;

    @Nullable
    private final AdCacheControl adCacheControl;

    @Nullable
    private volatile jd adObject;

    @NonNull
    final AdResponseAdProcessCallback adProcessCallback;

    @NonNull
    private final AdRequestParameters adRequestParameters;

    @NonNull
    private final w10 auctionResult;
    private final String bidId;
    private final long createTimeMs;

    @Nullable
    private final AdExtension.EventConfiguration eventConfiguration;

    @NonNull
    private final ExpirationHandler expirationHandler;
    private final long expirationTimeMs;

    @NonNull
    final AtomicBoolean isCached;
    final boolean isCridMonitoringEnabled;

    @Nullable
    ExpirationHandler loadExpirationHandler;

    @NonNull
    private final NetworkAdUnitManager networkAdUnitManager;

    @NonNull
    final String responseId;
    private final Struct seatBidExt;

    @NonNull
    final b7a tag;

    @NonNull
    final BidMachineTrackingObject trackingObject;

    @NonNull
    private final NetworkAdUnit winnerNetworkAdUnit;
    final Map<TrackEventType, List<String>> trackUrlsMap = new EnumMap(TrackEventType.class);

    @NonNull
    private final AtomicBoolean isExpired = new AtomicBoolean(false);

    @NonNull
    final List<WeakReference<AdRequest<?, ?, ?>>> weakAdRequestList = new CopyOnWriteArrayList();
    private volatile d status = d.a;

    public AdResponse(@NonNull AdRequestParameters adRequestParameters, @NonNull NetworkAdUnitManager networkAdUnitManager, @NonNull Response response, @NonNull Response.Seatbid seatbid, @NonNull Response.Seatbid.Bid bid, @NonNull Ad ad, @NonNull NetworkAdapter networkAdapter) {
        AdExtension adExtension;
        boolean z = false;
        AdResponseAdProcessCallback adResponseAdProcessCallback = new AdResponseAdProcessCallback(this);
        this.adProcessCallback = adResponseAdProcessCallback;
        this.isCached = new AtomicBoolean(false);
        this.tag = new b7a("AdResponse");
        this.createTimeMs = System.currentTimeMillis();
        this.adRequestParameters = adRequestParameters;
        this.networkAdUnitManager = networkAdUnitManager;
        this.responseId = response.getId();
        this.seatBidExt = seatbid.getExt();
        this.bidId = bid.getId();
        this.ad = ad;
        ad.getClass();
        int extProtoCount = ad.getExtProtoCount();
        int i2 = 0;
        while (true) {
            if (i2 >= extProtoCount) {
                adExtension = null;
                break;
            }
            try {
                Any extProto = ad.getExtProto(i2);
                if (extProto.is(AdExtension.class)) {
                    adExtension = (AdExtension) extProto.unpack(AdExtension.class);
                    break;
                }
                continue;
            } catch (Throwable th) {
                az5.i(th);
            }
            i2++;
        }
        j4c j4cVar = new j4c(adRequestParameters.getAdsType(), seatbid, bid, ad, networkAdapter, adExtension);
        this.auctionResult = j4cVar;
        this.eventConfiguration = findEventConfiguration(adExtension);
        this.adCacheControl = findAdCacheControl(adExtension);
        long exp = bid.getExp();
        long exp2 = Response.Seatbid.Bid.getDefaultInstance().getExp();
        long j = DEF_EXPIRATION_TIME_SEC;
        Handler handler = rya.a;
        long j2 = (exp == exp2 ? j : exp) * 1000;
        this.expirationTimeMs = j2;
        BidMachineTrackingObject bidMachineTrackingObject = new BidMachineTrackingObject(j4cVar.a);
        this.trackingObject = bidMachineTrackingObject;
        bidMachineTrackingObject.setAdResponse(this);
        this.winnerNetworkAdUnit = networkAdUnitManager.findOrAddWinnerNetworkAdUnit(networkAdapter, adRequestParameters.getAdsFormat(), j4cVar.f3366h);
        this.expirationHandler = new ExpirationHandler(j2, this);
        int creativeLoadingTimeout = adExtension != null ? adExtension.getCreativeLoadingTimeout() : 0;
        this.loadExpirationHandler = creativeLoadingTimeout > 0 ? new ExpirationHandler(creativeLoadingTimeout, new c5c(adResponseAdProcessCallback)) : null;
        if (adExtension != null && adExtension.getCridMonitoringEnabled()) {
            z = true;
        }
        this.isCridMonitoringEnabled = z;
        extractTrackUrls(bid);
        subscribeExpireTracker();
    }

    private boolean canBeUsedInFuture() {
        return (wasShown() || isExpired()) ? false : true;
    }

    private void extractTrackUrls(@NonNull Response.Seatbid.Bid bid) {
        lb0.c(this.trackUrlsMap, TrackEventType.MediationWin, bid.getPurl());
        lb0.c(this.trackUrlsMap, TrackEventType.MediationLoss, bid.getLurl());
    }

    @Nullable
    private AdCacheControl findAdCacheControl(@Nullable AdExtension adExtension) {
        AdCacheControl adCacheControl;
        if (adExtension == null || (adCacheControl = adExtension.getAdCacheControl()) == AdCacheControl.UNRECOGNIZED) {
            return null;
        }
        return adCacheControl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$attachAdRequest$0() {
        return String.format("attachRequest - %s", this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$destroy$3() {
        return String.format("destroy - %s", this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$destroy$4() {
        try {
            jd adObject = getAdObject();
            if (adObject != null) {
                adObject.onDestroy();
            }
        } catch (Throwable th) {
            az5.i(th);
        }
        this.adObject = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$detachAdRequest$1() {
        return String.format("detachRequest - %s", this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$notifyExpired$5() {
        return String.format("notifyExpired - %s", this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$onAdLoadStart$2() {
        return String.format("onLoadStart - %s", this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$release$6() {
        return String.format("release - %s", this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$7() {
        try {
            jd adObject = getAdObject();
            if (adObject != null) {
                adObject.hide();
            }
        } catch (Throwable th) {
            az5.i(th);
        }
    }

    private void subscribeExpireTracker() {
        this.expirationHandler.start();
    }

    public void attachAdRequest(@Nullable AdRequest<?, ?, ?> adRequest) {
        if (adRequest == null) {
            return;
        }
        az5.b(this.tag, new kd(5, this));
        this.weakAdRequestList.add(new WeakReference<>(adRequest));
    }

    public long calculateExpirationLeftMs() {
        return this.expirationTimeMs - (System.currentTimeMillis() - this.createTimeMs);
    }

    public boolean canCache() {
        return this.adCacheControl == AdCacheControl.AD_CACHE_CONTROL_ENABLED;
    }

    public void clearAdRequestList() {
        Iterator<WeakReference<AdRequest<?, ?, ?>>> it = this.weakAdRequestList.iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.weakAdRequestList.clear();
    }

    public void clearCreativeLoadingTimeout() {
        ExpirationHandler expirationHandler = this.loadExpirationHandler;
        if (expirationHandler != null) {
            expirationHandler.stop();
        }
        this.loadExpirationHandler = null;
    }

    @NonNull
    public Value createBidCacheExtensionValue() {
        Struct.Builder builderPutFields = Struct.newBuilder().putFields("price", Value.newBuilder().setNumberValue(((j4c) this.auctionResult).c).build()).putFields(AuthenticationTokenClaims.JSON_KEY_EXP, Value.newBuilder().setNumberValue(calculateExpirationLeftMs()).build()).putFields("request_id", Value.newBuilder().setStringValue(this.responseId).build()).putFields("bid_id", Value.newBuilder().setStringValue(this.bidId).build());
        if (this.seatBidExt.getFieldsCount() > 0) {
            builderPutFields.putFields("seat", Value.newBuilder().setStructValue(this.seatBidExt).build());
        }
        return Value.newBuilder().setStructValue(builderPutFields).build();
    }

    public void destroy() {
        az5.b(this.tag, new kd(6, this));
        q.a().d(this);
        clearCreativeLoadingTimeout();
        clearAdRequestList();
        unsubscribeExpireTracker();
        this.adProcessCallback.destroy();
        this.trackUrlsMap.clear();
        this.networkAdUnitManager.notifyNetworkClearAuction();
        int i2 = 0;
        if (this.adProcessCallback.isLoading()) {
            eventFinish(TrackEventType.Load, false, eb0.n);
        }
        if (this.adObject != null) {
            eventFinish(TrackEventType.Destroy, false);
        }
        this.trackingObject.clear();
        rya.l(new he(i2, this));
    }

    public void detachAdRequest(@Nullable AdRequest<?, ?, ?> adRequest) {
        if (adRequest == null) {
            return;
        }
        az5.b(this.tag, new kd(2, this));
        ArrayList arrayList = new ArrayList();
        for (WeakReference<AdRequest<?, ?, ?>> weakReference : this.weakAdRequestList) {
            AdRequest<?, ?, ?> adRequest2 = weakReference.get();
            if (adRequest2 == null || adRequest2 == adRequest) {
                arrayList.add(weakReference);
            }
        }
        this.weakAdRequestList.removeAll(arrayList);
        if (this.weakAdRequestList.isEmpty()) {
            release();
        }
    }

    public void eventFinish(@NonNull TrackEventType trackEventType, boolean z, @Nullable eb0 eb0Var, @Nullable Map<String, Object> map) {
        this.trackingObject.eventFinish(trackEventType, z, getAdsType(), this, eb0Var, map);
    }

    public void expireAdRequests(@Nullable AdRequest<?, ?, ?> adRequest) {
        Iterator<WeakReference<AdRequest<?, ?, ?>>> it = this.weakAdRequestList.iterator();
        while (it.hasNext()) {
            AdRequest<?, ?, ?> adRequest2 = it.next().get();
            if (adRequest2 != null && adRequest2 != adRequest) {
                adRequest2.processExpired();
            }
        }
    }

    @Nullable
    public AdExtension.EventConfiguration findEventConfiguration(@Nullable AdExtension adExtension) {
        AdExtension.EventConfiguration eventConfiguration;
        if (adExtension == null || (eventConfiguration = adExtension.getEventConfiguration()) == AdExtension.EventConfiguration.getDefaultInstance()) {
            return null;
        }
        return eventConfiguration;
    }

    @NonNull
    public Ad getAd() {
        return this.ad;
    }

    @Nullable
    public jd getAdObject() {
        return this.adObject;
    }

    @NonNull
    public AdRequestParameters getAdRequestParameters() {
        return this.adRequestParameters;
    }

    @NonNull
    public AdsType getAdsType() {
        return this.adRequestParameters.getAdsType();
    }

    @NonNull
    public w10 getAuctionResult() {
        return this.auctionResult;
    }

    @Nullable
    public CreativeFormat getCreativeFormat() {
        return ((j4c) this.auctionResult).f3367i;
    }

    @Nullable
    public AdExtension.EventConfiguration getEventConfiguration() {
        return this.eventConfiguration;
    }

    public double getPrice() {
        return ((j4c) this.auctionResult).c;
    }

    public synchronized d getStatus() {
        return this.status;
    }

    @Nullable
    public List<String> getTrackUrlListByEvent(@NonNull TrackEventType trackEventType) {
        return this.trackUrlsMap.get(trackEventType);
    }

    @NonNull
    public VisibilitySource getVisibilitySource() {
        return this.adProcessCallback.visibilitySource;
    }

    @NonNull
    public NetworkAdUnit getWinnerNetworkAdUnit() {
        return this.winnerNetworkAdUnit;
    }

    public boolean isAdLoaded() {
        return getAdObject() != null && this.adProcessCallback.isLoaded();
    }

    public boolean isCached() {
        return this.isCached.get();
    }

    public boolean isExpired() {
        return this.isExpired.get();
    }

    public synchronized void loadAdObject(@NonNull ContextProvider contextProvider, @NonNull AdRequest adRequest, @NonNull BidMachineAd bidMachineAd, @NonNull AdProcessCallback adProcessCallback) {
        onAdLoadStart(adRequest);
        this.adProcessCallback.appendCallback(adProcessCallback);
        if (isAdLoaded()) {
            adProcessCallback.processLoadSuccess();
            return;
        }
        if (!this.adProcessCallback.onLoading()) {
            return;
        }
        this.trackingObject.eventStart(TrackEventType.Load);
        if (isExpired()) {
            this.adProcessCallback.processLoadFail(eb0.k);
            return;
        }
        if (wasShown()) {
            this.adProcessCallback.processLoadFail(eb0.l);
            return;
        }
        try {
            NetworkAdapter networkAdapterFindNetworkAdapter = adRequest.getAdsType().findNetworkAdapter(this.ad);
            if (networkAdapterFindNetworkAdapter == null) {
                this.adProcessCallback.processLoadFail(eb0.b("Failed to get adapter by response"));
                return;
            }
            md mdVarCreateAdObjectParams = adRequest.getAdsType().createAdObjectParams(this.bidId, this.ad);
            if (mdVarCreateAdObjectParams != null && mdVarCreateAdObjectParams.b()) {
                jd jdVarCreateAdObject = bidMachineAd.createAdObject(contextProvider, adRequest, networkAdapterFindNetworkAdapter, mdVarCreateAdObjectParams, this.adProcessCallback);
                if (jdVarCreateAdObject == null) {
                    this.adProcessCallback.processLoadFail(eb0.b("Failed to create ad object by response"));
                    return;
                }
                this.adObject = jdVarCreateAdObject;
                this.trackUrlsMap.putAll(mdVarCreateAdObjectParams.b);
                startCreativeLoadingTimeout();
                jdVarCreateAdObject.load(contextProvider, adRequest.obtainUnifiedRequestParams(contextProvider.getApplicationContext()), this.winnerNetworkAdUnit);
                return;
            }
            this.adProcessCallback.processLoadFail(eb0.b("Failed to get parameters by response"));
        } catch (Throwable th) {
            az5.i(th);
            this.adProcessCallback.processLoadFail(eb0.e("Exception processing response", th));
        }
    }

    public void notifyExpired(boolean z) {
        az5.b(this.tag, new kd(3, this));
        this.isExpired.set(true);
        unsubscribeExpireTracker();
        expireAdRequests(null);
        if (z) {
            destroy();
        }
    }

    public void onAdLoadStart(@Nullable AdRequest<?, ?, ?> adRequest) {
        az5.b(this.tag, new kd(4, this));
        expireAdRequests(adRequest);
    }

    @Override // io.bidmachine.ExpirationHandler.Listener
    public void onExpired() {
        this.adProcessCallback.processExpired();
    }

    public void processClickVerified(@Nullable SystemComponent systemComponent, @Nullable a91 a91Var) {
        String str = (systemComponent == null || systemComponent != SystemComponent.InlineInstall) ? null : "inline_install";
        if (str == null) {
            str = "default_browser";
        }
        HashMap mapL = qub.l(CLICK_BROWSER, str);
        if (a91Var != null) {
            mapL.put(CLICK_X, Integer.valueOf(a91Var.a));
            mapL.put(CLICK_Y, Integer.valueOf(a91Var.b));
            mapL.put(VIEWPORT_WIDTH, Integer.valueOf(a91Var.c));
            mapL.put(VIEWPORT_HEIGHT, Integer.valueOf(a91Var.d));
        }
        eventFinish(TrackEventType.Click, false, (Map<String, Object>) mapL);
    }

    public boolean processClicked() {
        jd adObject = getAdObject();
        return adObject == null || adObject.onClicked() == null;
    }

    public void processClosed(boolean z) {
        jd adObject = getAdObject();
        if (adObject != null) {
            adObject.onClosed(z);
        }
        eventFinish(TrackEventType.Close, false);
    }

    public void processExpired() {
        jd adObject = getAdObject();
        if (adObject != null) {
            adObject.onExpired();
        }
        eventFinish(TrackEventType.Expired, false);
    }

    public void processFillAd() {
        q.a().d(this);
        eventFinish(TrackEventType.FillAd, false);
    }

    public void processFinished() {
        jd adObject = getAdObject();
        if (adObject != null) {
            adObject.onFinished();
        }
    }

    public void processLoadFail(@NonNull eb0 eb0Var) {
        clearCreativeLoadingTimeout();
        eventFinish(TrackEventType.Load, false, eb0Var);
    }

    public void processLoadSuccess() {
        clearCreativeLoadingTimeout();
        eventFinish(TrackEventType.Load, false);
    }

    public void processMediationLoss() {
        q.a().d(this);
    }

    public void processShowFail(@NonNull eb0 eb0Var) {
        jd adObject = getAdObject();
        if (adObject != null) {
            adObject.onShowFailed();
        }
        eventFinish(TrackEventType.Show, false, eb0Var);
    }

    public void processShown() {
        unsubscribeExpireTracker();
        q.a().d(this);
        jd adObject = getAdObject();
        if (adObject != null) {
            adObject.onShown();
        }
    }

    public void release() {
        boolean zContains;
        az5.b(this.tag, new kd(7, this));
        q qVarA = q.a();
        if (canBeUsedInFuture()) {
            synchronized (qVarA.a) {
                zContains = qVarA.b.contains(this);
            }
            if (zContains) {
                clearAdRequestList();
                setStatus(d.a);
                rya.l(new he(1, this));
                return;
            }
        }
        destroy();
    }

    public void removeCallback(@NonNull AdProcessCallback adProcessCallback) {
        this.adProcessCallback.removeCallback(adProcessCallback);
    }

    public synchronized void setCached(boolean z) {
        this.isCached.set(z);
    }

    public synchronized void setStatus(@NonNull d dVar) {
        this.status = dVar;
    }

    public void startCreativeLoadingTimeout() {
        ExpirationHandler expirationHandler = this.loadExpirationHandler;
        if (expirationHandler != null) {
            expirationHandler.start();
        }
    }

    @NonNull
    public String toString() {
        return this.auctionResult.toString();
    }

    public void unsubscribeExpireTracker() {
        this.expirationHandler.stop();
    }

    public boolean wasShown() {
        return this.adProcessCallback.isShownTracked();
    }

    public void eventFinish(@NonNull TrackEventType trackEventType, boolean z, @Nullable Map<String, Object> map) {
        eventFinish(trackEventType, z, null, map);
    }

    public void eventFinish(@NonNull TrackEventType trackEventType, boolean z, @Nullable eb0 eb0Var) {
        eventFinish(trackEventType, z, eb0Var, null);
    }

    public void eventFinish(@NonNull TrackEventType trackEventType, boolean z) {
        eventFinish(trackEventType, z, null, null);
    }
}
