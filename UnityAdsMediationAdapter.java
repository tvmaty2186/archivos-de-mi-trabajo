package com.applovin.mediation.adapters;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import com.applovin.mediation.adapter.MaxSignalProvider;
import com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import com.applovin.mediation.adapters.unityads.BuildConfig;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.unity3d.ads.AdFormat;
import com.unity3d.ads.BannerAd;
import com.unity3d.ads.BannerConfiguration;
import com.unity3d.ads.BannerShowListener;
import com.unity3d.ads.BannerSize;
import com.unity3d.ads.InitializationConfiguration;
import com.unity3d.ads.InitializationListener;
import com.unity3d.ads.InterstitialAd;
import com.unity3d.ads.InterstitialShowListener;
import com.unity3d.ads.LoadConfiguration;
import com.unity3d.ads.LoadListener;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.RewardedAd;
import com.unity3d.ads.RewardedShowListener;
import com.unity3d.ads.ShowConfiguration;
import com.unity3d.ads.ShowFinishState;
import com.unity3d.ads.TokenConfiguration;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsError;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.hf6;
import defpackage.ho3;
import defpackage.k5c;
import defpackage.v10;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class UnityAdsMediationAdapter extends MediationAdapterBase implements MaxSignalProvider, MaxInterstitialAdapter, MaxRewardedAdapter, MaxAdViewAdapter {
    private static MaxAdapter.InitializationStatus initializationStatus;
    private static final AtomicBoolean initialized = new AtomicBoolean();
    private BannerAd bannerAd;
    private InterstitialAd interstitialAd;
    private RewardedAd rewardedAd;

    public UnityAdsMediationAdapter(AppLovinSdk appLovinSdk) {
        super(appLovinSdk);
    }

    private LoadConfiguration createLoadConfiguration(MaxAdapterResponseParameters maxAdapterResponseParameters) {
        LoadConfiguration.Builder builderWithMediationInfo = new LoadConfiguration.Builder(maxAdapterResponseParameters.getThirdPartyAdPlacementId()).withMediationInfo(createMediationInfo());
        String bidResponse = maxAdapterResponseParameters.getBidResponse();
        if (AppLovinSdkUtils.isValidString(bidResponse)) {
            builderWithMediationInfo.withAdMarkup(bidResponse);
        }
        return builderWithMediationInfo.build();
    }

    private MediationInfo createMediationInfo() {
        return new MediationInfo("MAX", AppLovinSdk.VERSION, getAdapterVersion());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$collectSignal$0(MaxSignalCollectionListener maxSignalCollectionListener, String str) {
        log("Collected signal");
        maxSignalCollectionListener.onSignalCollected(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    public static MaxAdapterError toMaxError(UnityAdsError unityAdsError) {
        int code = unityAdsError.getCode();
        MaxAdapterError maxAdapterError = MaxAdapterError.UNSPECIFIED;
        if (code == 2) {
            maxAdapterError = MaxAdapterError.TIMEOUT;
        } else if (code != 52104) {
            switch (code) {
                case PUBLIC_ERROR_CODE_LOAD_NO_FILL_VALUE:
                    maxAdapterError = MaxAdapterError.NO_FILL;
                    break;
                case PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED_VALUE:
                    maxAdapterError = MaxAdapterError.NOT_INITIALIZED;
                    break;
                case PUBLIC_ERROR_CODE_LOAD_PLACEMENT_NOT_FOUND_VALUE:
                    maxAdapterError = MaxAdapterError.INVALID_CONFIGURATION;
                    break;
            }
        } else {
            maxAdapterError = MaxAdapterError.INVALID_CONFIGURATION;
        }
        return new MaxAdapterError(maxAdapterError, code, unityAdsError.getMessage());
    }

    private AdFormat toUnityAdFormat(MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters) {
        MaxAdFormat adFormat = maxAdapterSignalCollectionParameters.getAdFormat();
        if (adFormat.isAdViewAd()) {
            return AdFormat.BANNER;
        }
        if (adFormat == MaxAdFormat.INTERSTITIAL) {
            return AdFormat.INTERSTITIAL;
        }
        if (adFormat == MaxAdFormat.REWARDED) {
            return AdFormat.REWARDED;
        }
        ho3.g(adFormat, "Unsupported ad format: ");
        return null;
    }

    private BannerSize toUnityBannerSize(MaxAdFormat maxAdFormat) {
        if (maxAdFormat == MaxAdFormat.BANNER) {
            return new BannerSize(Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 50);
        }
        if (maxAdFormat == MaxAdFormat.LEADER) {
            return new BannerSize(728, 90);
        }
        if (maxAdFormat == MaxAdFormat.MREC) {
            return new BannerSize(300, 250);
        }
        ho3.g(maxAdFormat, "Unsupported ad format: ");
        return null;
    }

    private void updatePrivacyConsent(MaxAdapterParameters maxAdapterParameters) {
        Boolean boolHasUserConsent = maxAdapterParameters.hasUserConsent();
        if (boolHasUserConsent != null) {
            UnityAds.setUserConsent(boolHasUserConsent);
        }
        Boolean boolIsDoNotSell = maxAdapterParameters.isDoNotSell();
        if (boolIsDoNotSell != null) {
            UnityAds.setUserOptOut(boolIsDoNotSell);
        }
        UnityAds.setNonBehavioral(Boolean.FALSE);
    }

    @Override // com.applovin.mediation.adapter.MaxSignalProvider
    public void collectSignal(MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, @Nullable Activity activity, MaxSignalCollectionListener maxSignalCollectionListener) {
        log("Collecting signal...");
        updatePrivacyConsent(maxAdapterSignalCollectionParameters);
        UnityAds.getToken(new TokenConfiguration.Builder(toUnityAdFormat(maxAdapterSignalCollectionParameters)).withMediationInfo(createMediationInfo()).build(), new hf6(13, this, maxSignalCollectionListener));
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public String getAdapterVersion() {
        return BuildConfig.VERSION_NAME;
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public String getSdkVersion() {
        return UnityAds.getVersion();
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public void initialize(MaxAdapterInitializationParameters maxAdapterInitializationParameters, @Nullable Activity activity, final MaxAdapter.OnCompletionListener onCompletionListener) {
        updatePrivacyConsent(maxAdapterInitializationParameters);
        if (!initialized.compareAndSet(false, true)) {
            onCompletionListener.onCompletion(initializationStatus, null);
            return;
        }
        String string = maxAdapterInitializationParameters.getServerParameters().getString("game_id", null);
        log("Initializing UnityAds SDK with game id: " + string + "...");
        initializationStatus = MaxAdapter.InitializationStatus.INITIALIZING;
        UnityAds.initialize(new InitializationConfiguration.Builder(string).withTestMode(maxAdapterInitializationParameters.isTesting()).withMediationInfo(createMediationInfo()).build(), new InitializationListener() { // from class: com.applovin.mediation.adapters.UnityAdsMediationAdapter.1
            @Override // com.unity3d.ads.InitializationListener
            public void onInitializationComplete(@Nullable UnityAdsError unityAdsError) {
                UnityAdsMediationAdapter unityAdsMediationAdapter = UnityAdsMediationAdapter.this;
                if (unityAdsError == null) {
                    unityAdsMediationAdapter.log("UnityAds SDK initialized");
                    MaxAdapter.InitializationStatus initializationStatus2 = MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS;
                    MaxAdapter.InitializationStatus unused = UnityAdsMediationAdapter.initializationStatus = initializationStatus2;
                    onCompletionListener.onCompletion(initializationStatus2, null);
                    return;
                }
                unityAdsMediationAdapter.log("UnityAds SDK failed to initialize with error: " + unityAdsError.getMessage());
                MaxAdapter.InitializationStatus initializationStatus3 = MaxAdapter.InitializationStatus.INITIALIZED_FAILURE;
                MaxAdapter.InitializationStatus unused2 = UnityAdsMediationAdapter.initializationStatus = initializationStatus3;
                onCompletionListener.onCompletion(initializationStatus3, unityAdsError.getMessage());
            }
        });
    }

    @Override // com.applovin.mediation.adapter.MaxAdViewAdapter
    public void loadAdViewAd(MaxAdapterResponseParameters maxAdapterResponseParameters, final MaxAdFormat maxAdFormat, @Nullable Activity activity, final MaxAdViewAdapterListener maxAdViewAdapterListener) {
        final String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder sb = new StringBuilder("Loading ");
        sb.append(AppLovinSdkUtils.isValidString(maxAdapterResponseParameters.getBidResponse()) ? "bidding " : "");
        sb.append(maxAdFormat.getLabel());
        sb.append(" ad for placement \"");
        sb.append(thirdPartyAdPlacementId);
        sb.append("\"...");
        log(sb.toString());
        updatePrivacyConsent(maxAdapterResponseParameters);
        BannerConfiguration.Builder builderWithMediationInfo = new BannerConfiguration.Builder(thirdPartyAdPlacementId, toUnityBannerSize(maxAdFormat), new BannerShowListener() { // from class: com.applovin.mediation.adapters.UnityAdsMediationAdapter.6
            @Override // com.unity3d.ads.BannerShowListener
            public void onClicked(@NonNull BannerAd bannerAd) {
                UnityAdsMediationAdapter unityAdsMediationAdapter = UnityAdsMediationAdapter.this;
                StringBuilder sb2 = new StringBuilder();
                k5c.q(maxAdFormat, sb2, " ad placement \"");
                sb2.append(thirdPartyAdPlacementId);
                sb2.append("\" clicked");
                unityAdsMediationAdapter.log(sb2.toString());
                maxAdViewAdapterListener.onAdViewAdClicked();
            }

            @Override // com.unity3d.ads.BannerShowListener
            public void onFailedToShow(@NonNull BannerAd bannerAd, @NonNull UnityAdsError unityAdsError) {
                UnityAdsMediationAdapter unityAdsMediationAdapter = UnityAdsMediationAdapter.this;
                StringBuilder sb2 = new StringBuilder();
                k5c.q(maxAdFormat, sb2, " ad placement \"");
                sb2.append(thirdPartyAdPlacementId);
                sb2.append("\" failed to show with error: ");
                sb2.append(unityAdsError.getCode());
                sb2.append(": ");
                sb2.append(unityAdsError.getMessage());
                unityAdsMediationAdapter.log(sb2.toString());
                maxAdViewAdapterListener.onAdViewAdDisplayFailed(new MaxAdapterError(MaxAdapterError.AD_DISPLAY_FAILED, unityAdsError.getCode(), unityAdsError.getMessage()));
            }

            @Override // com.unity3d.ads.BannerShowListener
            public void onImpression(@NonNull BannerAd bannerAd) {
                UnityAdsMediationAdapter unityAdsMediationAdapter = UnityAdsMediationAdapter.this;
                StringBuilder sb2 = new StringBuilder();
                k5c.q(maxAdFormat, sb2, " ad placement \"");
                sb2.append(thirdPartyAdPlacementId);
                sb2.append("\" shown");
                unityAdsMediationAdapter.log(sb2.toString());
                maxAdViewAdapterListener.onAdViewAdDisplayed();
            }
        }).withMediationInfo(createMediationInfo());
        String bidResponse = maxAdapterResponseParameters.getBidResponse();
        if (AppLovinSdkUtils.isValidString(bidResponse)) {
            builderWithMediationInfo.withAdMarkup(bidResponse);
        }
        BannerAd.load(builderWithMediationInfo.build(), new LoadListener<BannerAd>() { // from class: com.applovin.mediation.adapters.UnityAdsMediationAdapter.7
            @Override // com.unity3d.ads.LoadListener
            public void onAdLoaded(@Nullable BannerAd bannerAd, @Nullable UnityAdsError unityAdsError) {
                UnityAdsMediationAdapter unityAdsMediationAdapter = UnityAdsMediationAdapter.this;
                if (unityAdsError == null) {
                    StringBuilder sb2 = new StringBuilder();
                    k5c.q(maxAdFormat, sb2, " ad placement \"");
                    sb2.append(thirdPartyAdPlacementId);
                    sb2.append("\" loaded");
                    unityAdsMediationAdapter.log(sb2.toString());
                    UnityAdsMediationAdapter.this.bannerAd = bannerAd;
                    maxAdViewAdapterListener.onAdViewAdLoaded(bannerAd != null ? bannerAd.getView() : null);
                    return;
                }
                StringBuilder sb3 = new StringBuilder();
                k5c.q(maxAdFormat, sb3, " ad placement \"");
                sb3.append(thirdPartyAdPlacementId);
                sb3.append("\" failed to load with error: ");
                sb3.append(unityAdsError.getCode());
                sb3.append(": ");
                sb3.append(unityAdsError.getMessage());
                unityAdsMediationAdapter.log(sb3.toString());
                maxAdViewAdapterListener.onAdViewAdLoadFailed(UnityAdsMediationAdapter.toMaxError(unityAdsError));
            }
        });
    }

    @Override // com.applovin.mediation.adapter.MaxInterstitialAdapter
    public void loadInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, @Nullable Activity activity, final MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        final String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        log(v10.j(new StringBuilder("Loading "), AppLovinSdkUtils.isValidString(maxAdapterResponseParameters.getBidResponse()) ? "bidding " : "", "interstitial ad for placement \"", thirdPartyAdPlacementId, "\"..."));
        updatePrivacyConsent(maxAdapterResponseParameters);
        InterstitialAd.load(createLoadConfiguration(maxAdapterResponseParameters), new LoadListener<InterstitialAd>() { // from class: com.applovin.mediation.adapters.UnityAdsMediationAdapter.2
            @Override // com.unity3d.ads.LoadListener
            public void onAdLoaded(@Nullable InterstitialAd interstitialAd, @Nullable UnityAdsError unityAdsError) {
                UnityAdsMediationAdapter unityAdsMediationAdapter = UnityAdsMediationAdapter.this;
                if (unityAdsError == null) {
                    unityAdsMediationAdapter.log("Interstitial placement \"" + thirdPartyAdPlacementId + "\" loaded");
                    UnityAdsMediationAdapter.this.interstitialAd = interstitialAd;
                    maxInterstitialAdapterListener.onInterstitialAdLoaded();
                    return;
                }
                unityAdsMediationAdapter.log("Interstitial placement \"" + thirdPartyAdPlacementId + "\" failed to load with error: " + unityAdsError.getCode() + ": " + unityAdsError.getMessage());
                maxInterstitialAdapterListener.onInterstitialAdLoadFailed(UnityAdsMediationAdapter.toMaxError(unityAdsError));
            }
        });
    }

    @Override // com.applovin.mediation.adapter.MaxRewardedAdapter
    public void loadRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, @Nullable Activity activity, final MaxRewardedAdapterListener maxRewardedAdapterListener) {
        final String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        log(v10.j(new StringBuilder("Loading "), AppLovinSdkUtils.isValidString(maxAdapterResponseParameters.getBidResponse()) ? "bidding " : "", "rewarded ad for placement \"", thirdPartyAdPlacementId, "\"..."));
        updatePrivacyConsent(maxAdapterResponseParameters);
        RewardedAd.load(createLoadConfiguration(maxAdapterResponseParameters), new LoadListener<RewardedAd>() { // from class: com.applovin.mediation.adapters.UnityAdsMediationAdapter.4
            @Override // com.unity3d.ads.LoadListener
            public void onAdLoaded(@Nullable RewardedAd rewardedAd, @Nullable UnityAdsError unityAdsError) {
                UnityAdsMediationAdapter unityAdsMediationAdapter = UnityAdsMediationAdapter.this;
                if (unityAdsError == null) {
                    unityAdsMediationAdapter.log("Rewarded ad placement \"" + thirdPartyAdPlacementId + "\" loaded");
                    UnityAdsMediationAdapter.this.rewardedAd = rewardedAd;
                    maxRewardedAdapterListener.onRewardedAdLoaded();
                    return;
                }
                unityAdsMediationAdapter.log("Rewarded ad placement \"" + thirdPartyAdPlacementId + "\" failed to load with error: " + unityAdsError.getCode() + ": " + unityAdsError.getMessage());
                maxRewardedAdapterListener.onRewardedAdLoadFailed(UnityAdsMediationAdapter.toMaxError(unityAdsError));
            }
        });
    }

    @Override // com.applovin.mediation.adapter.MaxAdapter
    public void onDestroy() {
        this.interstitialAd = null;
        this.rewardedAd = null;
        if (this.bannerAd != null) {
            this.bannerAd = null;
        }
    }

    @Override // com.applovin.mediation.adapter.MaxInterstitialAdapter
    public void showInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, @Nullable Activity activity, final MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        final String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        log("Showing interstitial ad for placement \"" + thirdPartyAdPlacementId + "\"...");
        InterstitialAd interstitialAd = this.interstitialAd;
        if (interstitialAd != null) {
            interstitialAd.show(activity, new ShowConfiguration.Builder().build(), new InterstitialShowListener() { // from class: com.applovin.mediation.adapters.UnityAdsMediationAdapter.3
                @Override // com.unity3d.ads.ShowListener
                public void onClicked(@NonNull InterstitialAd interstitialAd2) {
                    UnityAdsMediationAdapter.this.log("Interstitial placement \"" + thirdPartyAdPlacementId + "\" clicked");
                    maxInterstitialAdapterListener.onInterstitialAdClicked();
                }

                @Override // com.unity3d.ads.ShowListener
                public void onCompleted(@NonNull InterstitialAd interstitialAd2, @NonNull ShowFinishState showFinishState) {
                    UnityAdsMediationAdapter.this.log("Interstitial placement \"" + thirdPartyAdPlacementId + "\" hidden with completion state: " + showFinishState);
                    maxInterstitialAdapterListener.onInterstitialAdHidden();
                }

                @Override // com.unity3d.ads.ShowListener
                public void onFailed(@NonNull InterstitialAd interstitialAd2, @NonNull UnityAdsError unityAdsError) {
                    UnityAdsMediationAdapter.this.log("Interstitial placement \"" + thirdPartyAdPlacementId + "\" failed to display with error: " + unityAdsError.getCode() + ": " + unityAdsError.getMessage());
                    maxInterstitialAdapterListener.onInterstitialAdDisplayFailed(new MaxAdapterError(MaxAdapterError.AD_DISPLAY_FAILED, unityAdsError.getCode(), unityAdsError.getMessage()));
                }

                @Override // com.unity3d.ads.ShowListener
                public void onStarted(@NonNull InterstitialAd interstitialAd2) {
                    UnityAdsMediationAdapter.this.log("Interstitial placement \"" + thirdPartyAdPlacementId + "\" displayed");
                    maxInterstitialAdapterListener.onInterstitialAdDisplayed();
                }
            });
            return;
        }
        log("Interstitial ad failed to display for placement \"" + thirdPartyAdPlacementId + "\" - ad not ready");
        MaxAdapterError maxAdapterError = MaxAdapterError.AD_DISPLAY_FAILED;
        MaxAdapterError maxAdapterError2 = MaxAdapterError.AD_NOT_READY;
        maxInterstitialAdapterListener.onInterstitialAdDisplayFailed(new MaxAdapterError(maxAdapterError, maxAdapterError2.getCode(), maxAdapterError2.getMessage()));
    }

    @Override // com.applovin.mediation.adapter.MaxRewardedAdapter
    public void showRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, @Nullable Activity activity, final MaxRewardedAdapterListener maxRewardedAdapterListener) {
        final String thirdPartyAdPlacementId = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        log("Showing rewarded ad for placement \"" + thirdPartyAdPlacementId + "\"...");
        configureReward(maxAdapterResponseParameters);
        RewardedAd rewardedAd = this.rewardedAd;
        if (rewardedAd != null) {
            rewardedAd.show(activity, new ShowConfiguration.Builder().build(), new RewardedShowListener() { // from class: com.applovin.mediation.adapters.UnityAdsMediationAdapter.5
                @Override // com.unity3d.ads.ShowListener
                public void onClicked(@NonNull RewardedAd rewardedAd2) {
                    UnityAdsMediationAdapter.this.log("Rewarded ad placement \"" + thirdPartyAdPlacementId + "\" clicked");
                    maxRewardedAdapterListener.onRewardedAdClicked();
                }

                @Override // com.unity3d.ads.ShowListener
                public void onCompleted(@NonNull RewardedAd rewardedAd2, @NonNull ShowFinishState showFinishState) {
                    UnityAdsMediationAdapter.this.log("Rewarded ad placement \"" + thirdPartyAdPlacementId + "\" hidden with completion state: " + showFinishState);
                    if (UnityAdsMediationAdapter.this.shouldAlwaysRewardUser()) {
                        maxRewardedAdapterListener.onUserRewarded(UnityAdsMediationAdapter.this.getReward());
                    }
                    maxRewardedAdapterListener.onRewardedAdHidden();
                }

                @Override // com.unity3d.ads.ShowListener
                public void onFailed(@NonNull RewardedAd rewardedAd2, @NonNull UnityAdsError unityAdsError) {
                    UnityAdsMediationAdapter.this.log("Rewarded ad placement \"" + thirdPartyAdPlacementId + "\" failed to display with error: " + unityAdsError.getCode() + ": " + unityAdsError.getMessage());
                    maxRewardedAdapterListener.onRewardedAdDisplayFailed(new MaxAdapterError(MaxAdapterError.AD_DISPLAY_FAILED, unityAdsError.getCode(), unityAdsError.getMessage()));
                }

                @Override // com.unity3d.ads.RewardedShowListener
                public void onRewarded(@NonNull RewardedAd rewardedAd2) {
                    if (UnityAdsMediationAdapter.this.shouldAlwaysRewardUser()) {
                        return;
                    }
                    maxRewardedAdapterListener.onUserRewarded(UnityAdsMediationAdapter.this.getReward());
                }

                @Override // com.unity3d.ads.ShowListener
                public void onStarted(@NonNull RewardedAd rewardedAd2) {
                    UnityAdsMediationAdapter.this.log("Rewarded ad placement \"" + thirdPartyAdPlacementId + "\" displayed");
                    maxRewardedAdapterListener.onRewardedAdDisplayed();
                }
            });
            return;
        }
        log("Rewarded ad failed to display for placement \"" + thirdPartyAdPlacementId + "\" - ad not ready");
        MaxAdapterError maxAdapterError = MaxAdapterError.AD_DISPLAY_FAILED;
        MaxAdapterError maxAdapterError2 = MaxAdapterError.AD_NOT_READY;
        maxRewardedAdapterListener.onRewardedAdDisplayFailed(new MaxAdapterError(maxAdapterError, maxAdapterError2.getCode(), maxAdapterError2.getMessage()));
    }
}
