package defpackage;

import android.text.TextUtils;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.vungle.ads.AdConfig;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class vkb extends qkb {
    @Override // defpackage.qkb
    public final String a(MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration) {
        return mediationInterstitialAdConfiguration.getBidResponse();
    }

    @Override // defpackage.qkb
    public final void b(AdConfig adConfig, MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration) {
        String watermark = mediationInterstitialAdConfiguration.getWatermark();
        if (TextUtils.isEmpty(watermark)) {
            return;
        }
        adConfig.setWatermark(watermark);
    }
}
