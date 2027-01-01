package defpackage;

import com.applovin.sdk.AppLovinMediationProvider;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnUserEarnedRewardListener;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public interface uc extends OnUserEarnedRewardListener {
    static /* synthetic */ void f(uc ucVar, String str, String str2, int i2) {
        if ((i2 & 2) != 0) {
            str2 = AppLovinMediationProvider.ADMOB;
        }
        ucVar.d(str, str2, AdFormat.REWARDED);
    }

    static /* synthetic */ void n(uc ucVar, AdError adError, String str, AdFormat adFormat, int i2) {
        String str2 = (i2 & 4) != 0 ? AppLovinMediationProvider.ADMOB : "rs_ad";
        if ((i2 & 8) != 0) {
            adFormat = AdFormat.REWARDED;
        }
        ucVar.v(adError, str, str2, adFormat);
    }

    static /* synthetic */ void p(uc ucVar, String str, String str2, AdFormat adFormat, int i2) {
        if ((i2 & 2) != 0) {
            str2 = AppLovinMediationProvider.ADMOB;
        }
        if ((i2 & 4) != 0) {
            adFormat = AdFormat.REWARDED;
        }
        ucVar.u(str, str2, adFormat);
    }

    static /* synthetic */ void q(uc ucVar, String str, String str2, AdFormat adFormat, int i2) {
        if ((i2 & 2) != 0) {
            str2 = AppLovinMediationProvider.ADMOB;
        }
        if ((i2 & 4) != 0) {
            adFormat = AdFormat.REWARDED;
        }
        ucVar.h(str, str2, adFormat);
    }

    void A(String str, double d, String str2, AdFormat adFormat);

    default void d(String str, String str2, AdFormat adFormat) {
        ij6.v(str, str2, adFormat);
    }

    default void h(String str, String str2, AdFormat adFormat) {
        ij6.v(str, str2, adFormat);
    }

    void s(LoadAdError loadAdError, String str, AdFormat adFormat);

    void t(String str);

    void u(String str, String str2, AdFormat adFormat);

    default void v(AdError adError, String str, String str2, AdFormat adFormat) {
        ij6.v(str, str2, adFormat);
    }
}
