package io.bidmachine;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.az5;
import defpackage.jd;
import defpackage.kd;
import defpackage.md;
import defpackage.nra;
import defpackage.ora;
import defpackage.oz6;
import defpackage.pra;
import defpackage.vfb;
import io.bidmachine.AdRequest;
import io.bidmachine.core.VisibilitySource;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AdObjectImpl<AdRequestType extends AdRequest<AdRequestType, ?, UnifiedAdRequestParamsType>, AdObjectParamsType extends md, UnifiedAdType extends nra, UnifiedAdCallbackType extends ora, UnifiedAdRequestParamsType extends pra> implements jd {

    @NonNull
    private final AdObjectParamsType adObjectParams;

    @NonNull
    private final AdProcessCallback adProcessCallback;

    @NonNull
    private final AdRequestType adRequest;

    @NonNull
    private final ContextProvider contextProvider;

    @NonNull
    private final UnifiedAdType unifiedAd;

    @NonNull
    private final UnifiedAdCallbackType unifiedAdCallback;

    @NonNull
    private final vfb viewabilityHandler;

    public AdObjectImpl(@NonNull ContextProvider contextProvider, @NonNull AdProcessCallback adProcessCallback, @NonNull AdRequestType adrequesttype, @NonNull AdObjectParamsType adobjectparamstype, @NonNull UnifiedAdType unifiedadtype) {
        this.contextProvider = contextProvider;
        this.adProcessCallback = adProcessCallback;
        this.adRequest = adrequesttype;
        this.adObjectParams = adobjectparamstype;
        this.unifiedAd = unifiedadtype;
        this.unifiedAdCallback = (UnifiedAdCallbackType) createUnifiedCallback(adProcessCallback);
        this.viewabilityHandler = new vfb(adobjectparamstype.a, (io.bidmachine.util.visibilitytracking.a) io.bidmachine.util.visibilitytracking.a.a.getValue(), new oz6(this, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$startViewabilityTracker$0(AdResponse adResponse) {
        return String.format("Can't start viewability tracker! Check ad settings! (%s)", adResponse);
    }

    @Override // defpackage.jd
    @NotNull
    public abstract /* synthetic */ ora createUnifiedCallback(@NotNull AdProcessCallback adProcessCallback);

    @Nullable
    public Activity getActivity() {
        return this.contextProvider.getActivity();
    }

    @NonNull
    public AdProcessCallback getAdProcessCallback() {
        return this.adProcessCallback;
    }

    @NonNull
    public AdRequestType getAdRequest() {
        return this.adRequest;
    }

    @NonNull
    public Context getApplicationContext() {
        return this.contextProvider.getApplicationContext();
    }

    @Override // defpackage.jd
    @Nullable
    public Map<String, Object> getCustomParams() {
        return getUnifiedAd().a();
    }

    @Override // defpackage.jd
    @NonNull
    public AdObjectParamsType getParams() {
        return this.adObjectParams;
    }

    @NonNull
    public UnifiedAdType getUnifiedAd() {
        return this.unifiedAd;
    }

    @NonNull
    public UnifiedAdCallbackType getUnifiedAdCallback() {
        return this.unifiedAdCallback;
    }

    @Override // defpackage.jd
    public void load(@NonNull ContextProvider contextProvider, @NonNull UnifiedAdRequestParamsType unifiedadrequestparamstype, @NonNull NetworkAdUnit networkAdUnit) throws Throwable {
        this.unifiedAd.b(contextProvider, this.unifiedAdCallback, unifiedadrequestparamstype, this.adObjectParams.c, networkAdUnit);
    }

    @Override // defpackage.jd
    @Nullable
    public Boolean onClicked() {
        getUnifiedAd().getClass();
        return null;
    }

    @Override // defpackage.jd
    public void onClosed(boolean z) {
        getUnifiedAd();
    }

    @Override // defpackage.jd
    public void onDestroy() {
        getUnifiedAd().c();
        this.viewabilityHandler.a();
    }

    @Override // defpackage.jd
    public void onExpired() {
        getUnifiedAd().getClass();
    }

    @Override // defpackage.jd
    public void onFinished() {
        getUnifiedAd();
    }

    @Override // defpackage.jd
    public void onShowFailed() {
        getUnifiedAd().getClass();
    }

    @Override // defpackage.jd
    public void onShown() {
        getUnifiedAd().d();
    }

    public void startViewabilityTracker(@NonNull View view) {
        AdResponse adResponse = getAdRequest().getAdResponse();
        VisibilitySource visibilitySource = adResponse != null ? adResponse.getVisibilitySource() : null;
        if (visibilitySource == VisibilitySource.BidMachine || visibilitySource == VisibilitySource.All) {
            vfb vfbVar = this.viewabilityHandler;
            vfbVar.getClass();
            view.getClass();
            io.bidmachine.util.viewabilitytracker.a aVar = vfbVar.b;
            if (aVar != null) {
                aVar.a(view);
            }
            vfbVar.c.a(view);
            if (this.adObjectParams.a == null) {
                az5.f(this.adRequest.getAdsType(), new kd(0, adResponse));
            }
        }
    }

    public void stopViewabilityTracker() {
        vfb vfbVar = this.viewabilityHandler;
        io.bidmachine.util.viewabilitytracker.a aVar = vfbVar.b;
        if (aVar != null) {
            aVar.b();
        }
        vfbVar.c.b();
        vfbVar.e.set(false);
    }

    @Override // defpackage.jd
    public void hide() {
    }
}
