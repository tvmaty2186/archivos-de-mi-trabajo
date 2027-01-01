package com.moloco.sdk.publisher;

import android.content.Intent;
import android.content.pm.PackageManager;
import io.ktor.client.plugins.HttpRetryDelayContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class c implements Function2 {
    public final /* synthetic */ int a;

    public /* synthetic */ c(int i2) {
        this.a = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return MolocoSamplesKt.MolocoCreateRewardedInterstitialAd$lambda$10((RewardedInterstitialAd) obj, (MolocoAdError.AdCreateError) obj2);
            case 1:
                return MolocoSamplesKt.MolocoCreateNativeAd$lambda$8((NativeAd) obj, (MolocoAdError.AdCreateError) obj2);
            case 2:
                return MolocoSamplesKt.MolocoCreateInterstitialAd$lambda$9((InterstitialAd) obj, (MolocoAdError.AdCreateError) obj2);
            case 3:
                ((Integer) obj2).intValue();
                ((HttpRetryDelayContext) obj).getClass();
                return 100L;
            case 4:
                ((Integer) obj2).intValue();
                ((HttpRetryDelayContext) obj).getClass();
                return 100L;
            default:
                PackageManager packageManager = (PackageManager) obj;
                Intent intent = (Intent) obj2;
                packageManager.getClass();
                intent.getClass();
                return Boolean.valueOf(intent.resolveActivity(packageManager) != null);
        }
    }
}
