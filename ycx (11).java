package com.bytedance.sdk.openadsdk.lud;

import android.text.TextUtils;
import com.bytedance.sdk.component.fby.zb.sya;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.factory.IADLoader;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.bytedance.sdk.openadsdk.component.reward.jw;
import com.bytedance.sdk.openadsdk.component.reward.lt;
import com.bytedance.sdk.openadsdk.component.reward.ul;
import com.bytedance.sdk.openadsdk.component.reward.wie;
import com.bytedance.sdk.openadsdk.core.jc.fby;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.zb;
import com.bytedance.sdk.openadsdk.ycx.zb.lud;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx implements IADTypeLoaderFactory {
    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGBannerRequest, PAGBannerAdLoadListener> createBannerAdLoader() {
        return new IADLoader<PAGBannerRequest, PAGBannerAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.lud.ycx.2
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, final PAGBannerRequest pAGBannerRequest, PAGBannerAdLoadListener pAGBannerAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.ycx.ycx.ycx(str, pAGBannerRequest, pAGBannerAdLoadListener)) {
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setCodeId(str);
                com.bytedance.sdk.openadsdk.ycx.ycx.ycx(codeId, pAGBannerRequest);
                if (!TextUtils.isEmpty(pAGBannerRequest.getAdString())) {
                    codeId.withBid(pAGBannerRequest.getAdString());
                }
                final PAGBannerSize adSize = pAGBannerRequest.getAdSize();
                if (adSize != null) {
                    if (adSize.getType() == 3) {
                        codeId.setExpressViewAcceptedSize(adSize.getWidth(), adSize.getMaxHeight());
                    } else {
                        codeId.setExpressViewAcceptedSize(adSize.getWidth(), adSize.getHeight());
                    }
                    codeId.setBannerType(adSize.getType());
                }
                final AdSlot adSlotBuild = codeId.setRequestExtraMap(pAGBannerRequest.getExtraInfo()).build();
                final com.bytedance.sdk.openadsdk.ycx.ycx.ycx ycxVar = new com.bytedance.sdk.openadsdk.ycx.ycx.ycx(pAGBannerAdLoadListener);
                com.bytedance.sdk.openadsdk.ycx.ycx.ycx(new sya("loadBannerExpressAd") { // from class: com.bytedance.sdk.openadsdk.lud.ycx.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!pmi.dj().syc() && oby.bhi()) {
                            ycxVar.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.ycx.ycx.ycx(ycxVar)) {
                            return;
                        }
                        PAGBannerSize pAGBannerSize = adSize;
                        if (pAGBannerSize != null && ((pAGBannerSize.getType() == 2 || adSize.getType() == 3) && TextUtils.isEmpty(pAGBannerRequest.getAdString()))) {
                            int iLud = dc.lud(pmi.ycx());
                            int iFby = dc.fby(pmi.ycx());
                            int type = adSize.getType();
                            PAGBannerSize pAGBannerSize2 = adSize;
                            int height = type == 2 ? pAGBannerSize2.getHeight() : pAGBannerSize2.getMaxHeight();
                            if (adSize.getWidth() > iLud || adSize.getWidth() <= 0 || height > iFby || height < 0) {
                                ycxVar.onError(-19, "The banner size invalid width=" + adSize.getWidth() + ",height=" + height);
                                return;
                            }
                        }
                        AdSlot adSlot = adSlotBuild;
                        if (adSlot == null) {
                            ycxVar.onError(-4, "adslot is null");
                        } else {
                            adSlot.setDurationSlotType(1);
                            fby.ycx(pmi.ycx()).ycx(adSlotBuild, 1, ycxVar);
                        }
                    }
                }, ycxVar, adSlotBuild);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGInterstitialRequest, PAGInterstitialAdLoadListener> createInterstitialAdLoader() {
        return new IADLoader<PAGInterstitialRequest, PAGInterstitialAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.lud.ycx.5
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, PAGInterstitialRequest pAGInterstitialRequest, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.ycx.ycx.ycx(str, pAGInterstitialRequest, pAGInterstitialAdLoadListener)) {
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setRequestExtraMap(pAGInterstitialRequest.getExtraInfo()).setCodeId(str);
                com.bytedance.sdk.openadsdk.ycx.ycx.ycx(codeId, pAGInterstitialRequest);
                if (!TextUtils.isEmpty(pAGInterstitialRequest.getAdString())) {
                    codeId.withBid(pAGInterstitialRequest.getAdString());
                }
                final AdSlot adSlotBuild = codeId.build();
                final com.bytedance.sdk.openadsdk.ycx.sya.ycx ycxVar = new com.bytedance.sdk.openadsdk.ycx.sya.ycx(pAGInterstitialAdLoadListener);
                com.bytedance.sdk.openadsdk.ycx.ycx.ycx(new sya("loadInterstitialAd") { // from class: com.bytedance.sdk.openadsdk.lud.ycx.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!pmi.dj().syc() && oby.bhi()) {
                            ycxVar.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.ycx.ycx.ycx(ycxVar)) {
                            return;
                        }
                        AdSlot adSlot = adSlotBuild;
                        if (adSlot == null) {
                            ycxVar.onError(-4, "adslot is null");
                            return;
                        }
                        try {
                            adSlot.setDurationSlotType(8);
                            if (zb.sya()) {
                                ul.ycx(pmi.ycx()).ycx(adSlotBuild, new com.bytedance.sdk.openadsdk.component.sya.zb(ycxVar));
                            } else {
                                lt.ycx(pmi.ycx()).ycx(adSlotBuild, new com.bytedance.sdk.openadsdk.component.sya.zb(ycxVar));
                            }
                        } catch (Throwable th) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4oQozxU/DQ=", "esoDswK/fciSU5MIyEA=", "Sfsj", Sdk.SDKError.Reason.AD_CLOSED_MISSING_HEARTBEAT_VALUE);
                        }
                    }
                }, ycxVar, adSlotBuild);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGNativeRequest, PAGNativeAdLoadListener> createNativeAdLoader() {
        return new IADLoader<PAGNativeRequest, PAGNativeAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.lud.ycx.3
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, PAGNativeRequest pAGNativeRequest, PAGNativeAdLoadListener pAGNativeAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.ycx.ycx.ycx(str, pAGNativeRequest, pAGNativeAdLoadListener)) {
                    return;
                }
                final lud ludVar = new lud(pAGNativeAdLoadListener);
                AdSlot.Builder builderWithBid = new AdSlot.Builder().setCodeId(str).withBid(pAGNativeRequest != null ? pAGNativeRequest.getAdString() : null);
                com.bytedance.sdk.openadsdk.ycx.ycx.ycx(builderWithBid, pAGNativeRequest);
                final AdSlot adSlotBuild = builderWithBid.setRequestExtraMap(pAGNativeRequest.getExtraInfo()).build();
                com.bytedance.sdk.openadsdk.ycx.ycx.ycx(new sya("loadFeedAd") { // from class: com.bytedance.sdk.openadsdk.lud.ycx.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!pmi.dj().syc() && oby.bhi()) {
                            ludVar.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.ycx.ycx.ycx(ludVar)) {
                            return;
                        }
                        AdSlot adSlot = adSlotBuild;
                        if (adSlot == null) {
                            ludVar.onError(-4, "adslot is null");
                            return;
                        }
                        try {
                            adSlot.setDurationSlotType(5);
                            com.bytedance.sdk.openadsdk.component.zb.ycx.ycx().ycx(pmi.ycx(), adSlotBuild, ludVar);
                        } catch (Throwable th) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4oQozxU/DQ=", "esoDswK/fciSU5MOyEA=", "Sfsj", 208);
                        }
                    }
                }, ludVar, adSlotBuild);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGAppOpenRequest, PAGAppOpenAdLoadListener> createOpenAdLoader() {
        return new IADLoader<PAGAppOpenRequest, PAGAppOpenAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.lud.ycx.1
            private int zb;

            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, PAGAppOpenRequest pAGAppOpenRequest, PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.ycx.ycx.ycx(str, pAGAppOpenRequest, pAGAppOpenAdLoadListener)) {
                    return;
                }
                AdSlot.Builder builder = new AdSlot.Builder();
                com.bytedance.sdk.openadsdk.ycx.ycx.ycx(builder, pAGAppOpenRequest);
                if (!TextUtils.isEmpty(pAGAppOpenRequest.getAdString())) {
                    builder.withBid(pAGAppOpenRequest.getAdString());
                }
                final AdSlot adSlotBuild = builder.setCodeId(str).setRequestExtraMap(pAGAppOpenRequest.getExtraInfo()).build();
                this.zb = pAGAppOpenRequest.getTimeout();
                final com.bytedance.sdk.openadsdk.ycx.dj.ycx ycxVar = new com.bytedance.sdk.openadsdk.ycx.dj.ycx(pAGAppOpenAdLoadListener);
                com.bytedance.sdk.openadsdk.ycx.ycx.ycx(new sya("loadSplashAd") { // from class: com.bytedance.sdk.openadsdk.lud.ycx.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (!pmi.dj().syc() && oby.bhi()) {
                                ycxVar.onError(-18, "Blind mode does not allow requesting ads");
                                return;
                            }
                            if (com.bytedance.sdk.openadsdk.ycx.ycx.ycx(ycxVar)) {
                                return;
                            }
                            AdSlot adSlot = adSlotBuild;
                            if (adSlot == null) {
                                ycxVar.onError(-4, "adslot is null");
                            } else {
                                adSlot.setDurationSlotType(3);
                                com.bytedance.sdk.openadsdk.component.ul.ycx(pmi.ycx()).ycx(adSlotBuild, ycxVar, AnonymousClass1.this.zb);
                            }
                        } catch (Throwable th) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4oQozxU/DQ=", "esoDswK/fciSU5MMyEA=", "Sfsj", 97);
                            htf.ycx("ADNFactory", "open component maybe not exist, please check", th);
                        }
                    }
                }, ycxVar, adSlotBuild);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGRewardedRequest, PAGRewardedAdLoadListener> createRewardAdLoader() {
        return new IADLoader<PAGRewardedRequest, PAGRewardedAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.lud.ycx.4
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
            public void loadAd(String str, PAGRewardedRequest pAGRewardedRequest, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.ycx.ycx.ycx(str, pAGRewardedRequest, pAGRewardedAdLoadListener)) {
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setCodeId(str);
                if (!TextUtils.isEmpty(pAGRewardedRequest.getAdString())) {
                    codeId.withBid(pAGRewardedRequest.getAdString());
                }
                com.bytedance.sdk.openadsdk.ycx.ycx.ycx(codeId, pAGRewardedRequest);
                final AdSlot adSlotBuild = codeId.setRequestExtraMap(pAGRewardedRequest.getExtraInfo()).build();
                final com.bytedance.sdk.openadsdk.ycx.lud.zb zbVar = new com.bytedance.sdk.openadsdk.ycx.lud.zb(pAGRewardedAdLoadListener);
                com.bytedance.sdk.openadsdk.ycx.ycx.ycx(new sya("loadRewardVideoAd") { // from class: com.bytedance.sdk.openadsdk.lud.ycx.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!pmi.dj().syc() && oby.bhi()) {
                            zbVar.onError(-18, "Blind mode does not allow requesting ads");
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.ycx.ycx.ycx(zbVar)) {
                            return;
                        }
                        AdSlot adSlot = adSlotBuild;
                        if (adSlot == null) {
                            zbVar.onError(-4, "adslot is null");
                            return;
                        }
                        try {
                            adSlot.setDurationSlotType(7);
                            if (zb.sya()) {
                                com.bytedance.sdk.openadsdk.component.reward.pmi.ycx(pmi.ycx()).ycx(adSlotBuild, new jw(zbVar));
                            } else {
                                wie.ycx(pmi.ycx()).ycx(adSlotBuild, new jw(zbVar));
                            }
                        } catch (Throwable th) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4oQozxU/DQ=", "esoDswK/fciSU5MJyEA=", "Sfsj", 265);
                        }
                    }
                }, zbVar, adSlotBuild);
            }
        };
    }
}
