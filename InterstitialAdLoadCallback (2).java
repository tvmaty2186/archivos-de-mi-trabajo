package com.cms.ad.sdk.api.interstitial;

import com.cms.ad.sdk.api.BaseAdLoadCallback;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/cms/ad/sdk/api/interstitial/InterstitialAdLoadCallback;", "Lcom/cms/ad/sdk/api/BaseAdLoadCallback;", "onLoad", "", "interstitialAd", "Lcom/cms/ad/sdk/api/interstitial/InterstitialAd;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface InterstitialAdLoadCallback extends BaseAdLoadCallback {
    void onLoad(@NotNull InterstitialAd interstitialAd);
}
