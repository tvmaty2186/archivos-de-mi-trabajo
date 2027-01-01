package defpackage;

import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.admanager.AdManagerInterstitialAd;
import com.google.android.gms.ads.admanager.AdManagerInterstitialAdLoadCallback;
import io.bidmachine.ExpirationHandler;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class w1c extends AdManagerInterstitialAdLoadCallback {
    public final /* synthetic */ int a;
    public final Object b;
    public final ExpirationHandler.Listener c;

    public /* synthetic */ w1c(ExpirationHandler.Listener listener, Object obj, int i2) {
        this.a = i2;
        this.c = listener;
        this.b = obj;
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        int i2 = this.a;
        ExpirationHandler.Listener listener = this.c;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((m2c) listener).g(new yrb(26, this, loadAdError));
                break;
            case 1:
                ((n2c) listener).g(new yrb(21, this, loadAdError));
                break;
            case 2:
                ((o2c) listener).g(new yrb(25, this, loadAdError));
                break;
            case 3:
                new eb0(eb0.p, loadAdError.getCode(), loadAdError.getMessage());
                ((z54) obj).a();
                break;
            case 4:
                new eb0(eb0.p, loadAdError.getCode(), loadAdError.getMessage());
                ((z54) obj).a();
                break;
            default:
                new eb0(eb0.p, loadAdError.getCode(), loadAdError.getMessage());
                ((z54) obj).a();
                break;
        }
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void onAdLoaded(AdManagerInterstitialAd adManagerInterstitialAd) {
        int i2 = this.a;
        Object obj = this.b;
        ExpirationHandler.Listener listener = this.c;
        switch (i2) {
            case 0:
                AdManagerInterstitialAd adManagerInterstitialAd2 = adManagerInterstitialAd;
                m2c m2cVar = (m2c) listener;
                adManagerInterstitialAd2.setOnPaidEventListener(new z1c(m2cVar));
                m2cVar.k = adManagerInterstitialAd2;
                m2cVar.g(new yrb(23, this, adManagerInterstitialAd2));
                break;
            case 1:
                AdManagerInterstitialAd adManagerInterstitialAd3 = adManagerInterstitialAd;
                n2c n2cVar = (n2c) listener;
                adManagerInterstitialAd3.setOnPaidEventListener(new x1c(n2cVar));
                n2cVar.k = adManagerInterstitialAd3;
                n2cVar.g(new yrb(24, this, adManagerInterstitialAd3));
                break;
            case 2:
                AdManagerInterstitialAd adManagerInterstitialAd4 = adManagerInterstitialAd;
                o2c o2cVar = (o2c) listener;
                adManagerInterstitialAd4.setOnPaidEventListener(new y1c(o2cVar));
                o2cVar.k = adManagerInterstitialAd4;
                o2cVar.g(new yrb(22, this, adManagerInterstitialAd4));
                break;
            case 3:
                w2c w2cVar = (w2c) listener;
                w2cVar.f4444i = adManagerInterstitialAd;
                w2cVar.e();
                ((z54) obj).b();
                break;
            case 4:
                w2c w2cVar2 = (w2c) listener;
                w2cVar2.f4444i = adManagerInterstitialAd;
                w2cVar2.e();
                ((z54) obj).b();
                break;
            default:
                w2c w2cVar3 = (w2c) listener;
                w2cVar3.f4444i = adManagerInterstitialAd;
                w2cVar3.e();
                ((z54) obj).b();
                break;
        }
    }
}
