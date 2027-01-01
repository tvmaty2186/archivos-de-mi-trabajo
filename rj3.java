package defpackage;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.facebook.ads.Ad;
import com.facebook.ads.AdListener;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.NativeBannerAd;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class rj3 implements AdListener, NativeAdListener {
    public final NativeAdBase a;
    public final /* synthetic */ sj3 b;

    public rj3(sj3 sj3Var, NativeAdBase nativeAdBase) {
        this.b = sj3Var;
        this.a = nativeAdBase;
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdClicked(Ad ad) {
        sj3 sj3Var = this.b;
        sj3Var.c.reportAdClicked();
        sj3Var.c.onAdOpened();
        sj3Var.c.onAdLeftApplication();
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdLoaded(Ad ad) {
        sj3 sj3Var = this.b;
        MediationAdLoadCallback mediationAdLoadCallback = sj3Var.a;
        if (ad != this.a) {
            AdError adError = new AdError(106, "Ad Loaded is not a Native Ad.", FacebookMediationAdapter.ERROR_DOMAIN);
            Log.e(FacebookMediationAdapter.TAG, adError.getMessage());
            mediationAdLoadCallback.onFailure(adError);
            return;
        }
        NativeAdBase nativeAdBase = sj3Var.b;
        boolean z = false;
        boolean z2 = (nativeAdBase.getAdHeadline() == null || nativeAdBase.getAdBodyText() == null || nativeAdBase.getAdIcon() == null || nativeAdBase.getAdCallToAction() == null) ? false : true;
        if (nativeAdBase instanceof NativeBannerAd) {
            z = z2;
        } else if (z2 && nativeAdBase.getAdCoverImage() != null && sj3Var.d != null) {
            z = true;
        }
        if (!z) {
            AdError adError2 = new AdError(108, "Ad from Meta Audience Network doesn't have all required assets.", FacebookMediationAdapter.ERROR_DOMAIN);
            adError2.getMessage();
            adError2.getMessage();
            mediationAdLoadCallback.onFailure(adError2);
            return;
        }
        sj3Var.setHeadline(sj3Var.b.getAdHeadline());
        if (sj3Var.b.getAdCoverImage() != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new qj3(Uri.parse(sj3Var.b.getAdCoverImage().getUrl())));
            sj3Var.setImages(arrayList);
        }
        sj3Var.setBody(sj3Var.b.getAdBodyText());
        Drawable preloadedIconViewDrawable = sj3Var.b.getPreloadedIconViewDrawable();
        NativeAdBase nativeAdBase2 = sj3Var.b;
        if (preloadedIconViewDrawable != null) {
            Drawable preloadedIconViewDrawable2 = nativeAdBase2.getPreloadedIconViewDrawable();
            qj3 qj3Var = new qj3();
            qj3Var.a = preloadedIconViewDrawable2;
            sj3Var.setIcon(qj3Var);
        } else if (nativeAdBase2.getAdIcon() == null) {
            sj3Var.setIcon(new qj3());
        } else {
            sj3Var.setIcon(new qj3(Uri.parse(sj3Var.b.getAdIcon().getUrl())));
        }
        sj3Var.setCallToAction(sj3Var.b.getAdCallToAction());
        sj3Var.setAdvertiser(sj3Var.b.getAdvertiserName());
        sj3Var.d.setListener(new wt9(sj3Var, 23));
        sj3Var.setHasVideoContent(true);
        sj3Var.setMediaView(sj3Var.d);
        Bundle bundle = new Bundle();
        bundle.putCharSequence("id", sj3Var.b.getId());
        bundle.putCharSequence(FacebookMediationAdapter.KEY_SOCIAL_CONTEXT_ASSET, sj3Var.b.getAdSocialContext());
        sj3Var.setExtras(bundle);
        sj3Var.c = (MediationNativeAdCallback) mediationAdLoadCallback.onSuccess(sj3Var);
    }

    @Override // com.facebook.ads.AdListener
    public final void onError(Ad ad, com.facebook.ads.AdError adError) {
        AdError adError2 = FacebookMediationAdapter.getAdError(adError);
        adError2.getMessage();
        this.b.a.onFailure(adError2);
    }

    @Override // com.facebook.ads.AdListener
    public final void onLoggingImpression(Ad ad) {
    }

    @Override // com.facebook.ads.NativeAdListener
    public final void onMediaDownloaded(Ad ad) {
    }
}
