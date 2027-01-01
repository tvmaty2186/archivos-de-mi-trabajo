package io.bidmachine;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.az5;
import defpackage.b7a;
import defpackage.eb0;
import defpackage.ee;
import defpackage.in7;
import defpackage.j4c;
import defpackage.jd;
import defpackage.md;
import defpackage.pra;
import defpackage.rya;
import defpackage.w10;
import defpackage.yj0;
import io.bidmachine.AdListener;
import io.bidmachine.AdRequest;
import io.bidmachine.IAd;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class BidMachineAd<SelfType extends IAd, AdRequestType extends AdRequest<AdRequestType, ?, UnifiedAdRequestParamsType>, AdObjectType extends jd, AdObjectParamsType extends md, UnifiedAdRequestParamsType extends pra, AdListenerType extends AdListener<SelfType>> implements IAd<SelfType, AdRequestType> {

    @Nullable
    AdRequestType adRequest;

    @NonNull
    private final AdsType adsType;

    @NonNull
    private final ContextProvider contextProvider;

    @Nullable
    private AdListenerType listener;

    @Nullable
    protected RendererConfiguration rendererConfiguration;
    private final b7a tag = new b7a("BidMachineAd");

    @NonNull
    private d currentState = d.a;
    private final AdRequest.AdRequestListener<AdRequestType> adRequestListener = new e(this);
    private final ee internalAdRequestListener = new yj0(this);
    final AdProcessCallback adProcessCallback = new g(this);

    @NonNull
    final BidMachineTrackingObject trackingObject = new BidMachineTrackingObject();

    @NonNull
    protected final AtomicBoolean isFinishTracked = new AtomicBoolean(false);

    @NonNull
    protected final AtomicBoolean isCloseTracked = new AtomicBoolean(false);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class d {
        public static final d a;
        public static final d b;
        public static final d c;
        public static final d d;
        public static final d e;
        public static final d f;
        public static final d g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final /* synthetic */ d[] f3114h;

        static {
            d dVar = new d("Idle", 0);
            a = dVar;
            d dVar2 = new d("Requesting", 1);
            b = dVar2;
            d dVar3 = new d("Loading", 2);
            c = dVar3;
            d dVar4 = new d("Success", 3);
            d = dVar4;
            d dVar5 = new d("Failed", 4);
            e = dVar5;
            d dVar6 = new d("Destroyed", 5);
            f = dVar6;
            d dVar7 = new d("Expired", 6);
            g = dVar7;
            f3114h = new d[]{dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7};
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) f3114h.clone();
        }
    }

    public BidMachineAd(@NonNull Context context, @NonNull AdsType adsType) {
        this.contextProvider = new SimpleContextProvider(context);
        this.adsType = adsType;
    }

    private void attachRequest(@Nullable AdRequestType adrequesttype) {
        if (adrequesttype != null) {
            adrequesttype.addListener(this.adRequestListener);
            adrequesttype.addInternalListener(this.internalAdRequestListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void destroyAdRequest() {
        AdRequestType adrequesttype = this.adRequest;
        this.adRequest = null;
        if (adrequesttype != null) {
            detachRequest(adrequesttype);
            adrequesttype.destroy();
        }
    }

    private void detachRequest(@Nullable AdRequestType adrequesttype) {
        if (adrequesttype != null) {
            adrequesttype.removeListener(this.adRequestListener);
            adrequesttype.removeInternalListener(this.internalAdRequestListener);
        }
    }

    private boolean isNetworkAvailableDuringShow() {
        if (in7.f3036i) {
            return true;
        }
        NetworkInfo activeNetworkInfo = null;
        try {
            ConnectivityManager connectivityManagerG = rya.g(getContext());
            if (connectivityManagerG != null) {
                activeNetworkInfo = connectivityManagerG.getActiveNetworkInfo();
            }
        } catch (Throwable th) {
            az5.i(th);
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String lambda$log$0(String str) {
        StringBuilder sb = new StringBuilder(this.adsType.name());
        w10 auctionResult = getAuctionResult();
        if (auctionResult != null) {
            sb.append(" (");
            sb.append(((j4c) auctionResult).g);
            sb.append(")");
        }
        return ((Object) sb) + " - " + str;
    }

    @Nullable
    private AdObjectType prepareShow(boolean z) {
        processPrepareShow();
        if (!isNetworkAvailableDuringShow()) {
            processShowFail(eb0.e);
            return null;
        }
        if (isDestroyed()) {
            processShowFail(eb0.n);
            return null;
        }
        if (isExpired()) {
            processShowFail(eb0.m);
            return null;
        }
        if (!isLoaded()) {
            processShowFail(eb0.c("Ad not loaded"));
            return null;
        }
        if (!z || isCanShowAd()) {
            return (AdObjectType) getLoadedAdObject();
        }
        processShowFail(eb0.l);
        return null;
    }

    private void processRequest(@NonNull AdRequestType adrequesttype) {
        log("process request start");
        if (getAuctionResult() != null) {
            processRequestSuccess(adrequesttype);
        } else {
            this.currentState = d.b;
            adrequesttype.request(getContext());
        }
    }

    private void trackEvent(@NonNull TrackEventType trackEventType, @Nullable eb0 eb0Var) {
        this.trackingObject.eventFinish(trackEventType, false, getAdsType(), getAdResponse(), eb0Var);
    }

    @Override // io.bidmachine.IAd
    public boolean canShow() {
        return isLoaded() && isCanShowAd() && isNetworkAvailableDuringShow();
    }

    public abstract AdObjectType createAdObject(@NonNull ContextProvider contextProvider, @NonNull AdRequestType adrequesttype, @NonNull NetworkAdapter networkAdapter, @NonNull md mdVar, @NonNull AdProcessCallback adProcessCallback);

    @Override // io.bidmachine.IAd
    public void destroy() {
        this.adProcessCallback.processDestroy();
        this.trackingObject.clear();
    }

    @Nullable
    public final AdResponse getAdResponse() {
        AdRequestType adrequesttype = this.adRequest;
        if (adrequesttype != null) {
            return adrequesttype.getAdResponse();
        }
        return null;
    }

    @NonNull
    public AdsType getAdsType() {
        return this.adsType;
    }

    @Override // io.bidmachine.IAd
    @Nullable
    public w10 getAuctionResult() {
        AdRequestType adrequesttype = this.adRequest;
        if (adrequesttype != null) {
            return adrequesttype.getAuctionResult();
        }
        return null;
    }

    @NonNull
    public Context getContext() {
        return this.contextProvider.getApplicationContext();
    }

    @NonNull
    public ContextProvider getContextProvider() {
        return this.contextProvider;
    }

    @Nullable
    public final AdObjectType getLoadedAdObject() {
        AdResponse adResponse = getAdResponse();
        if (adResponse == null) {
            return null;
        }
        try {
            return (AdObjectType) adResponse.getAdObject();
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean isCanShowAd() {
        AdResponse adResponse = getAdResponse();
        return (adResponse == null || adResponse.wasShown()) ? false : true;
    }

    @Override // io.bidmachine.IAd
    public boolean isDestroyed() {
        return this.currentState == d.f;
    }

    public abstract boolean isDuplicateShowDisabled();

    @Override // io.bidmachine.IAd
    public boolean isExpired() {
        return this.currentState == d.g;
    }

    @Override // io.bidmachine.IAd
    public boolean isLoaded() {
        return getLoadedAdObject() != null && this.currentState == d.d;
    }

    @Override // io.bidmachine.IAd
    public boolean isLoading() {
        d dVar = this.currentState;
        return dVar == d.b || dVar == d.c;
    }

    @Override // io.bidmachine.IAd
    @NonNull
    public SelfType load(AdRequestType adrequesttype) {
        log("load requested");
        this.trackingObject.eventStart(TrackEventType.Load);
        if (!t.c().c.get()) {
            processRequestFail(eb0.c("BidMachine not initialized"));
            return this;
        }
        if (this.currentState != d.a) {
            log("request process abort because it's already processing");
            return this;
        }
        if (adrequesttype == null) {
            processRequestFail(eb0.d("AdRequest"));
            return this;
        }
        detachRequest(this.adRequest);
        this.adRequest = adrequesttype;
        attachRequest(adrequesttype);
        processRequest(adrequesttype);
        return this;
    }

    public final void log(@NonNull String str) {
        az5.b(this.tag, new defpackage.j(12, (Object) this, str));
    }

    public void processPrepareShow() {
        trackEvent(TrackEventType.ImpressionOpportunity, null);
    }

    public void processRequestFail(@NonNull eb0 eb0Var) {
        if (this.currentState.ordinal() > d.c.ordinal()) {
            return;
        }
        trackEvent(TrackEventType.Load, eb0Var);
        this.adProcessCallback.processLoadFail(eb0Var);
    }

    public void processRequestSuccess(@NonNull AdRequestType adrequesttype) {
        int iOrdinal = this.currentState.ordinal();
        d dVar = d.c;
        if (iOrdinal > dVar.ordinal()) {
            return;
        }
        this.currentState = dVar;
        AdResponse adResponse = adrequesttype.getAdResponse();
        this.trackingObject.setAdResponse(adResponse);
        if (adResponse == null) {
            processRequestFail(eb0.b("AdResponse is null"));
        } else {
            log("start loading");
            adResponse.loadAdObject(this.contextProvider, adrequesttype, this, this.adProcessCallback);
        }
    }

    public void processShowFail(@NonNull eb0 eb0Var) {
        trackEvent(TrackEventType.Show, eb0Var);
        this.adProcessCallback.processShowFail(eb0Var);
    }

    @NonNull
    public SelfType setListener(@Nullable AdListenerType adlistenertype) {
        this.listener = adlistenertype;
        return this;
    }

    @Override // io.bidmachine.IAd
    @NonNull
    public SelfType setRendererConfiguration(@Nullable RendererConfiguration rendererConfiguration) {
        this.rendererConfiguration = rendererConfiguration;
        return this;
    }

    @NonNull
    public String toString() {
        return this.tag + ", state - " + this.currentState + ", auctionResult - " + getAuctionResult();
    }

    @Nullable
    public AdObjectType prepareShow() {
        return (AdObjectType) prepareShow(isDuplicateShowDisabled());
    }
}
