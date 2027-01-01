package net.premiumads.sdk;

import com.google.android.gms.ads.MobileAds;
import net.premiumads.sdk.admob.PremiumAdsUtils;
import net.premiumads.sdk.admob.VersionInfo;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class PremiumAdSDK {
    public static VersionInfo getVersion() {
        return new VersionInfo(2, 2, 6);
    }

    public static void setDebug(boolean z) {
        PremiumAdsUtils.debugMode = z;
        if (z) {
            PremiumAdsUtils.logDebug("Google Mobile Ads SDK Version: " + MobileAds.getVersion());
        }
    }
}
