package defpackage;

import com.google.ads.interactivemedia.v3.api.AdsLoader;
import com.google.ads.interactivemedia.v3.api.AdsManager;
import com.google.ads.interactivemedia.v3.api.AdsManagerLoadedEvent;
import com.google.ads.interactivemedia.v3.api.AdsRenderingSettings;
import com.google.ads.interactivemedia.v3.api.ImaSdkFactory;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class qo4 implements AdsLoader.AdsLoadedListener {
    public final /* synthetic */ to4 a;

    public qo4(to4 to4Var) {
        this.a = to4Var;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader.AdsLoadedListener
    public final void onAdsManagerLoaded(AdsManagerLoadedEvent adsManagerLoadedEvent) {
        adsManagerLoadedEvent.getClass();
        to4 to4Var = this.a;
        to4Var.l = false;
        AdsManager adsManager = adsManagerLoadedEvent.getAdsManager();
        to4Var.f4217h = adsManager;
        if (adsManager != null) {
            adsManager.addAdErrorListener(new po4(to4Var, 1));
        }
        AdsManager adsManager2 = to4Var.f4217h;
        if (adsManager2 != null) {
            adsManager2.addAdEventListener(to4Var.q);
        }
        AdsRenderingSettings adsRenderingSettingsCreateAdsRenderingSettings = ImaSdkFactory.getInstance().createAdsRenderingSettings();
        adsRenderingSettingsCreateAdsRenderingSettings.getClass();
        adsRenderingSettingsCreateAdsRenderingSettings.setEnablePreloading(true);
        adsRenderingSettingsCreateAdsRenderingSettings.setLoadVideoTimeout(8000);
        adsRenderingSettingsCreateAdsRenderingSettings.setMimeTypes(a.b(MimeTypes.VIDEO_MP4));
        AdsManager adsManager3 = to4Var.f4217h;
        if (adsManager3 != null) {
            adsManager3.init(adsRenderingSettingsCreateAdsRenderingSettings);
        }
    }
}
