package defpackage;

import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.moloco.sdk.publisher.NativeAd;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class um6 implements NativeAd.InteractionListener {
    public final /* synthetic */ MediationNativeAdCallback a;

    public um6(MediationNativeAdCallback mediationNativeAdCallback) {
        this.a = mediationNativeAdCallback;
    }

    @Override // com.moloco.sdk.publisher.NativeAd.InteractionListener
    public final void onGeneralClickHandled() {
        this.a.reportAdClicked();
    }

    @Override // com.moloco.sdk.publisher.NativeAd.InteractionListener
    public final void onImpressionHandled() {
        this.a.reportAdImpression();
    }
}
