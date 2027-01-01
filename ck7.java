package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ck7 implements fk7 {
    public final /* synthetic */ MediationBannerAdConfiguration a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ dk7 e;

    public ck7(dk7 dk7Var, MediationBannerAdConfiguration mediationBannerAdConfiguration, Context context, String str, String str2) {
        this.e = dk7Var;
        this.a = mediationBannerAdConfiguration;
        this.b = context;
        this.c = str;
        this.d = str2;
    }

    @Override // defpackage.fk7
    public final void a() {
        PAGBannerSize currentOrientationAnchoredAdaptiveBannerAdSize;
        MediationBannerAdConfiguration mediationBannerAdConfiguration = this.a;
        AdSize adSize = mediationBannerAdConfiguration.getAdSize();
        Context context = this.b;
        if (adSize != null) {
            int width = adSize.getWidth();
            currentOrientationAnchoredAdaptiveBannerAdSize = PAGBannerSize.BANNER_W_320_H_50;
            if (width != currentOrientationAnchoredAdaptiveBannerAdSize.getWidth() || adSize.getHeight() != currentOrientationAnchoredAdaptiveBannerAdSize.getHeight()) {
                int width2 = adSize.getWidth();
                currentOrientationAnchoredAdaptiveBannerAdSize = PAGBannerSize.BANNER_W_300_H_250;
                if (width2 != currentOrientationAnchoredAdaptiveBannerAdSize.getWidth() || adSize.getHeight() != currentOrientationAnchoredAdaptiveBannerAdSize.getHeight()) {
                    int width3 = adSize.getWidth();
                    currentOrientationAnchoredAdaptiveBannerAdSize = PAGBannerSize.BANNER_W_728_H_90;
                    if (width3 != currentOrientationAnchoredAdaptiveBannerAdSize.getWidth() || adSize.getHeight() != currentOrientationAnchoredAdaptiveBannerAdSize.getHeight()) {
                        currentOrientationAnchoredAdaptiveBannerAdSize = PAGBannerSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(context, adSize.getWidth());
                        if (adSize.getWidth() != currentOrientationAnchoredAdaptiveBannerAdSize.getWidth() || adSize.getHeight() != currentOrientationAnchoredAdaptiveBannerAdSize.getHeight()) {
                            currentOrientationAnchoredAdaptiveBannerAdSize = PAGBannerSize.getInlineAdaptiveBannerAdSize(adSize.getWidth(), adSize.getHeight());
                        }
                    }
                }
            }
        } else {
            currentOrientationAnchoredAdaptiveBannerAdSize = null;
        }
        dk7 dk7Var = this.e;
        if (currentOrientationAnchoredAdaptiveBannerAdSize == null) {
            AdError adErrorO = gf8.o(102, "Failed to request banner ad from Pangle. Invalid banner size.");
            adErrorO.toString();
            dk7Var.a.onFailure(adErrorO);
            return;
        }
        dk7Var.e = new FrameLayout(context);
        dk7Var.c.getClass();
        PAGBannerRequest pAGBannerRequest = new PAGBannerRequest(currentOrientationAnchoredAdaptiveBannerAdSize);
        String str = this.c;
        pAGBannerRequest.setAdString(str);
        mq5.V(pAGBannerRequest, str, mediationBannerAdConfiguration);
        pk7 pk7Var = dk7Var.b;
        bk7 bk7Var = new bk7(this);
        pk7Var.getClass();
        PAGBannerAd.loadAd(this.d, pAGBannerRequest, bk7Var);
    }

    @Override // defpackage.fk7
    public final void b(AdError adError) {
        adError.toString();
        this.e.a.onFailure(adError);
    }
}
