package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.publisher.MolocoAdKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class f implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ h b;

    public /* synthetic */ f(h hVar, int i2) {
        this.a = i2;
        this.b = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        h hVar = this.b;
        switch (i2) {
            case 0:
                if (hVar.e) {
                    MolocoLogger.debug$default(MolocoLogger.INSTANCE, "RewardedInterstitialAdShowListenerImpl", "onCloseOrSkipButtonShown called - attempt issue reward as skip button is now available (feature flag enabled)", false, 4, null);
                    hVar.a(MolocoAdKt.createAdInfo$default(hVar.d, null, null, 6, null));
                } else {
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "RewardedInterstitialAdShowListenerImpl", "onCloseOrSkipButtonShown called - skip button shown but reward requires user click (feature flag disabled)", null, false, 12, null);
                }
                break;
            default:
                MolocoLogger.debug$default(MolocoLogger.INSTANCE, "RewardedInterstitialAdShowListenerImpl", "onIssueReward called - attempt issue reward as requested by the creative", false, 4, null);
                hVar.a(MolocoAdKt.createAdInfo$default(hVar.d, null, null, 6, null));
                break;
        }
        return Unit.a;
    }
}
