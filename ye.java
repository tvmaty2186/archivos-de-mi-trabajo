package defpackage;

import io.bidmachine.rendering.ad.view.AdView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class ye implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AdView b;

    public /* synthetic */ ye(AdView adView, int i2) {
        this.a = i2;
        this.b = adView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        AdView adView = this.b;
        switch (i2) {
            case 0:
                int i3 = AdView.q;
                hf hfVar = adView.adViewListener;
                if (hfVar != null) {
                    hfVar.F(adView);
                }
                break;
            case 1:
                int i4 = AdView.q;
                hf hfVar2 = adView.adViewListener;
                if (hfVar2 != null) {
                    hfVar2.i(adView);
                }
                break;
            case 2:
                int i5 = AdView.q;
                hf hfVar3 = adView.adViewListener;
                if (hfVar3 != null) {
                    hfVar3.onAdExpired(adView);
                }
                break;
            case 3:
                int i6 = AdView.q;
                hf hfVar4 = adView.adViewListener;
                if (hfVar4 != null) {
                    hfVar4.l(adView);
                }
                break;
            case 4:
                int i7 = AdView.q;
                hf hfVar5 = adView.adViewListener;
                if (hfVar5 != null) {
                    hfVar5.onAdLoaded(adView);
                }
                break;
            default:
                int i8 = AdView.q;
                hf hfVar6 = adView.adViewListener;
                if (hfVar6 != null) {
                    hfVar6.k(adView);
                }
                break;
        }
    }
}
