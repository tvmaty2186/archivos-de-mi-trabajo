package com.moloco.sdk.publisher;

import android.widget.FrameLayout;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class e implements Function2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ FrameLayout b;

    public /* synthetic */ e(FrameLayout frameLayout, int i2) {
        this.a = i2;
        this.b = frameLayout;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.a;
        Banner banner = (Banner) obj;
        MolocoAdError.AdCreateError adCreateError = (MolocoAdError.AdCreateError) obj2;
        FrameLayout frameLayout = this.b;
        switch (i2) {
            case 0:
                return MolocoSamplesKt.MolocoCreateMREC$lambda$4(frameLayout, banner, adCreateError);
            case 1:
                return MolocoSamplesKt.MolocoCreateBanner$lambda$2(frameLayout, banner, adCreateError);
            case 2:
                return MolocoSamplesKt.MolocoCreateBannerTablet$lambda$3(frameLayout, banner, adCreateError);
            case 3:
                return MolocoSamplesKt.MolocoCreateMolocoBanner$lambda$5(frameLayout, banner, adCreateError);
            case 4:
                return MolocoSamplesKt.MolocoCreateMolocoBanner$lambda$6(frameLayout, banner, adCreateError);
            default:
                return MolocoSamplesKt.MolocoCreateMolocoBanner$lambda$7(frameLayout, banner, adCreateError);
        }
    }
}
