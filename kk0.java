package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.google.ads.mediation.bidmachine.BidMachineMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.NativeAdMapper;
import io.bidmachine.AdListener;
import io.bidmachine.AdPlacementConfig;
import io.bidmachine.AdRequest;
import io.bidmachine.IAd;
import io.bidmachine.ImageData;
import io.bidmachine.RendererConfiguration;
import io.bidmachine.nativead.view.NativeMediaView;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class kk0 extends NativeAdMapper implements AdRequest.AdRequestListener, AdListener {
    public final Context a;
    public final MediationAdLoadCallback b;
    public final String c;
    public final String d;
    public MediationNativeAdCallback e;
    public final cx6 f;
    public xu6 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public NativeMediaView f3505h;

    public kk0(Context context, MediationAdLoadCallback mediationAdLoadCallback, String str, String str2, AdPlacementConfig adPlacementConfig) {
        this.a = context;
        this.b = mediationAdLoadCallback;
        this.c = str;
        this.d = str2;
        this.f = new cx6(adPlacementConfig);
    }

    @Override // io.bidmachine.AdListener
    public final void onAdClicked(IAd iAd) {
        ((xu6) iAd).getClass();
        MediationNativeAdCallback mediationNativeAdCallback = this.e;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.reportAdClicked();
        }
        MediationNativeAdCallback mediationNativeAdCallback2 = this.e;
        if (mediationNativeAdCallback2 != null) {
            mediationNativeAdCallback2.onAdOpened();
        }
        MediationNativeAdCallback mediationNativeAdCallback3 = this.e;
        if (mediationNativeAdCallback3 != null) {
            mediationNativeAdCallback3.onAdLeftApplication();
        }
    }

    @Override // io.bidmachine.AdListener
    public final void onAdExpired(IAd iAd) {
        ((xu6) iAd).getClass();
    }

    @Override // io.bidmachine.AdListener
    public final void onAdImpression(IAd iAd) {
        ((xu6) iAd).getClass();
        MediationNativeAdCallback mediationNativeAdCallback = this.e;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.reportAdImpression();
        }
    }

    @Override // io.bidmachine.AdListener
    public final void onAdLoadFailed(IAd iAd, eb0 eb0Var) {
        ((xu6) iAd).getClass();
        eb0Var.getClass();
        this.b.onFailure(new AdError(eb0Var.a, eb0Var.b, "io.bidmachine"));
        xu6 xu6Var = this.g;
        if (xu6Var != null) {
            xu6Var.destroy();
        } else {
            Intrinsics.h("bidMachineNativeAd");
            throw null;
        }
    }

    @Override // io.bidmachine.AdListener
    public final void onAdLoaded(IAd iAd) {
        ((xu6) iAd).getClass();
        xu6 xu6Var = this.g;
        if (xu6Var == null) {
            Intrinsics.h("bidMachineNativeAd");
            throw null;
        }
        bx6 bx6Var = (bx6) xu6Var.getLoadedAdObject();
        MediationAdLoadCallback mediationAdLoadCallback = this.b;
        if (bx6Var == null) {
            mediationAdLoadCallback.onFailure(new AdError(106, BidMachineMediationAdapter.ERROR_MSG_EMPTY_NATIVE_AD_DATA, BidMachineMediationAdapter.ADAPTER_ERROR_DOMAIN));
            return;
        }
        setHeadline(bx6Var.getTitle());
        setBody(bx6Var.getDescription());
        setCallToAction(bx6Var.getCallToAction());
        ImageData icon = bx6Var.getIcon();
        Drawable image = icon != null ? icon.getImage() : null;
        ImageData icon2 = bx6Var.getIcon();
        setIcon(new jk0(image, icon2 != null ? icon2.getLocalUri() : null));
        setStarRating(Double.valueOf(bx6Var.getRating()));
        NativeMediaView nativeMediaView = new NativeMediaView(this.a);
        this.f3505h = nativeMediaView;
        setMediaView(nativeMediaView);
        this.e = (MediationNativeAdCallback) mediationAdLoadCallback.onSuccess(this);
    }

    @Override // io.bidmachine.AdListener
    public final void onAdShowFailed(IAd iAd, eb0 eb0Var) {
        ((xu6) iAd).getClass();
        eb0Var.getClass();
    }

    @Override // io.bidmachine.AdRequest.AdRequestListener
    public final void onRequestExpired(AdRequest adRequest) {
        ex6 ex6Var = (ex6) adRequest;
        ex6Var.getClass();
        this.b.onFailure(new AdError(104, BidMachineMediationAdapter.ERROR_MSG_AD_REQUEST_EXPIRED, BidMachineMediationAdapter.ADAPTER_ERROR_DOMAIN));
        ex6Var.destroy();
    }

    @Override // io.bidmachine.AdRequest.AdRequestListener
    public final void onRequestFailed(AdRequest adRequest, eb0 eb0Var) {
        ex6 ex6Var = (ex6) adRequest;
        ex6Var.getClass();
        eb0Var.getClass();
        this.b.onFailure(new AdError(eb0Var.a, eb0Var.b, "io.bidmachine"));
        ex6Var.destroy();
    }

    @Override // io.bidmachine.AdRequest.AdRequestListener
    public final void onRequestSuccess(AdRequest adRequest, w10 w10Var) {
        ex6 ex6Var = (ex6) adRequest;
        ex6Var.getClass();
        w10Var.getClass();
        if (ex6Var.isExpired()) {
            this.b.onFailure(new AdError(104, BidMachineMediationAdapter.ERROR_MSG_AD_REQUEST_EXPIRED, BidMachineMediationAdapter.ADAPTER_ERROR_DOMAIN));
            ex6Var.destroy();
            return;
        }
        xu6 xu6Var = this.g;
        if (xu6Var == null) {
            Intrinsics.h("bidMachineNativeAd");
            throw null;
        }
        xu6Var.setRendererConfiguration(new RendererConfiguration(qub.n("google_watermark", this.d)));
        xu6 xu6Var2 = this.g;
        if (xu6Var2 != null) {
            xu6Var2.load(ex6Var);
        } else {
            Intrinsics.h("bidMachineNativeAd");
            throw null;
        }
    }

    @Override // com.google.android.gms.ads.mediation.NativeAdMapper
    public final void trackViews(View view, Map map, Map map2) {
        view.getClass();
        map.getClass();
        map2.getClass();
        xu6 xu6Var = this.g;
        if (xu6Var != null) {
            xu6Var.f((ViewGroup) view, getAdChoicesContent(), this.f3505h, CollectionsKt.t0(map.values()));
        } else {
            Intrinsics.h("bidMachineNativeAd");
            throw null;
        }
    }
}
