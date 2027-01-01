package defpackage;

import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.vungle.ads.AdConfig;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class tkb extends lkb {
    @Override // defpackage.lkb
    public final String a(MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration) {
        mediationAppOpenAdConfiguration.getClass();
        String bidResponse = mediationAppOpenAdConfiguration.getBidResponse();
        bidResponse.getClass();
        return bidResponse;
    }

    @Override // defpackage.lkb
    public final void b(AdConfig adConfig, MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration) {
        mediationAppOpenAdConfiguration.getClass();
        String watermark = mediationAppOpenAdConfiguration.getWatermark();
        watermark.getClass();
        if (watermark.length() > 0) {
            adConfig.setWatermark(watermark);
        }
    }
}
