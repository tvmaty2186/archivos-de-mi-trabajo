package net.premiumads.sdk.admob;

import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.mediation.NativeAdMapper;
import com.google.android.gms.ads.nativead.NativeAd;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class PremiumNativeAdMapper extends NativeAdMapper {
    private NativeAd ad;

    public PremiumNativeAdMapper(@NonNull NativeAd nativeAd) {
        this.ad = nativeAd;
        setAdvertiser(nativeAd.getAdvertiser());
        setBody(nativeAd.getBody());
        setCallToAction(nativeAd.getCallToAction());
        setExtras(nativeAd.getExtras());
        setHasVideoContent(nativeAd.getMediaContent().hasVideoContent());
        setHeadline(nativeAd.getHeadline());
        setIcon(nativeAd.getIcon());
        setImages(nativeAd.getImages());
        setStarRating(nativeAd.getStarRating());
        setMediaContentAspectRatio(nativeAd.getMediaContent().getAspectRatio());
        setStore(nativeAd.getStore());
        setPrice(nativeAd.getPrice());
        setOverrideClickHandling(true);
        setOverrideImpressionRecording(true);
    }

    @Override // com.google.android.gms.ads.mediation.NativeAdMapper
    public void handleClick(@NonNull View view) {
        super.handleClick(view);
    }

    @Override // com.google.android.gms.ads.mediation.NativeAdMapper
    public void recordImpression() {
        super.recordImpression();
    }
}
