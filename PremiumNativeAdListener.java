package net.premiumads.sdk.admob;

import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.nativead.NativeAd;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public interface PremiumNativeAdListener {
    void onAdFetchFailed(LoadAdError loadAdError);

    /* JADX INFO: renamed from: onNativeAdFetched */
    void lambda$loadNativeAdMapper$0(NativeAd nativeAd);
}
