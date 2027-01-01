package com.google.ads.mediation.pangle;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.applovin.mediation.adapters.bytedance.BuildConfig;
import com.appsflyer.AppsFlyerProperties;
import com.bytedance.sdk.openadsdk.api.PAGConstant;
import com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbSignalData;
import com.google.android.gms.ads.mediation.rtb.SignalCallbacks;
import defpackage.ak7;
import defpackage.ck7;
import defpackage.dk7;
import defpackage.ek7;
import defpackage.fo4;
import defpackage.gf8;
import defpackage.gk7;
import defpackage.ik7;
import defpackage.jk7;
import defpackage.mk7;
import defpackage.ok7;
import defpackage.pk7;
import defpackage.zj7;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class PangleMediationAdapter extends RtbAdapter {
    public static final String TAG = "PangleMediationAdapter";
    public final gk7 a;
    public final pk7 b;
    public final ek7 c;

    public PangleMediationAdapter() {
        if (gk7.f == null) {
            gk7.f = new gk7();
        }
        this.a = gk7.f;
        this.b = new pk7();
        this.c = new ek7();
    }

    public static int getPAConsent() {
        return PAGConfig.getPAConsent();
    }

    public static void setPAConsent(@PAGConstant.PAGPAConsentType int i2) {
        if (i2 == 1 || i2 == 0) {
            PAGConfig.setPAConsent(i2);
        }
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void collectSignals(@NonNull RtbSignalData rtbSignalData, @NonNull SignalCallbacks signalCallbacks) {
        if (gf8.D()) {
            signalCallbacks.onFailure(gf8.p());
            return;
        }
        Bundle networkExtras = rtbSignalData.getNetworkExtras();
        pk7 pk7Var = this.b;
        if (networkExtras != null && networkExtras.containsKey("user_data")) {
            String string = networkExtras.getString("user_data", "");
            pk7Var.getClass();
            PAGConfig.setUserData(string);
        }
        PAGBiddingRequest pAGBiddingRequest = new PAGBiddingRequest();
        pAGBiddingRequest.setAdxId("207");
        Context context = rtbSignalData.getContext();
        fo4 fo4Var = new fo4(signalCallbacks);
        pk7Var.getClass();
        PAGSdk.getBiddingToken(context, pAGBiddingRequest, fo4Var);
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    @NonNull
    public VersionInfo getSDKVersionInfo() {
        this.b.getClass();
        String sDKVersion = PAGSdk.getSDKVersion();
        String[] strArrSplit = sDKVersion.split("\\.");
        if (strArrSplit.length < 3) {
            StringBuilder sb = new StringBuilder("Unexpected SDK version format: ");
            sb.append(sDKVersion);
            sb.append(". Returning 0.0.0 for SDK version.");
            return new VersionInfo(0, 0, 0);
        }
        int i2 = Integer.parseInt(strArrSplit[0]);
        int i3 = Integer.parseInt(strArrSplit[1]);
        int i4 = Integer.parseInt(strArrSplit[2]);
        if (strArrSplit.length >= 4) {
            i4 = (i4 * 100) + Integer.parseInt(strArrSplit[3]);
        }
        return new VersionInfo(i2, i3, i4);
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    @NonNull
    public VersionInfo getVersionInfo() {
        String[] strArrSplit = BuildConfig.VERSION_NAME.split("\\.");
        if (strArrSplit.length < 4) {
            return new VersionInfo(0, 0, 0);
        }
        int i2 = Integer.parseInt(strArrSplit[0]);
        int i3 = Integer.parseInt(strArrSplit[1]);
        int i4 = Integer.parseInt(strArrSplit[3]) + (Integer.parseInt(strArrSplit[2]) * 100);
        if (strArrSplit.length >= 5) {
            i4 = (i4 * 100) + Integer.parseInt(strArrSplit[4]);
        }
        return new VersionInfo(i2, i3, i4);
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void initialize(@NonNull Context context, @NonNull InitializationCompleteCallback initializationCompleteCallback, @NonNull List<MediationConfiguration> list) {
        if (gf8.D()) {
            initializationCompleteCallback.onInitializationFailed("MobileAds.getRequestConfiguration() indicates the user is a child. Pangle SDK V71 or higher does not support child users.");
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator<MediationConfiguration> it = list.iterator();
        while (it.hasNext()) {
            String string = it.next().getServerParameters().getString(AppsFlyerProperties.APP_ID);
            if (!TextUtils.isEmpty(string)) {
                hashSet.add(string);
            }
        }
        int size = hashSet.size();
        if (size <= 0) {
            AdError adErrorO = gf8.o(101, "Missing or invalid App ID.");
            adErrorO.toString();
            initializationCompleteCallback.onInitializationFailed(adErrorO.toString());
        } else {
            String str = (String) hashSet.iterator().next();
            if (size > 1) {
                String.format("Found multiple app IDs in %s. Using %s to initialize Pangle SDK.", hashSet, str);
            }
            this.a.a(context, str, new jk7(initializationCompleteCallback));
        }
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadAppOpenAd(@NonNull MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, @NonNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback) {
        if (gf8.D()) {
            mediationAdLoadCallback.onFailure(gf8.p());
            return;
        }
        ek7 ek7Var = this.c;
        ek7Var.getClass();
        gk7 gk7Var = this.a;
        ak7 ak7Var = new ak7(mediationAdLoadCallback, gk7Var, this.b, ek7Var);
        Bundle serverParameters = mediationAppOpenAdConfiguration.getServerParameters();
        String string = serverParameters.getString("placementid");
        if (!TextUtils.isEmpty(string)) {
            gk7Var.a(mediationAppOpenAdConfiguration.getContext(), serverParameters.getString(AppsFlyerProperties.APP_ID), new zj7(ak7Var, mediationAppOpenAdConfiguration.getBidResponse(), mediationAppOpenAdConfiguration, string, 0));
        } else {
            AdError adErrorO = gf8.o(101, "Failed to load app open ad from Pangle. Missing or invalid Placement ID.");
            Log.e(TAG, adErrorO.toString());
            mediationAdLoadCallback.onFailure(adErrorO);
        }
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadBannerAd(@NonNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        if (gf8.D()) {
            mediationAdLoadCallback.onFailure(gf8.p());
            return;
        }
        ek7 ek7Var = this.c;
        ek7Var.getClass();
        gk7 gk7Var = this.a;
        dk7 dk7Var = new dk7(mediationAdLoadCallback, gk7Var, this.b, ek7Var);
        Bundle serverParameters = mediationBannerAdConfiguration.getServerParameters();
        String string = serverParameters.getString("placementid");
        if (TextUtils.isEmpty(string)) {
            AdError adErrorO = gf8.o(101, "Failed to load banner ad from Pangle. Missing or invalid Placement ID.");
            Log.e(TAG, adErrorO.toString());
            mediationAdLoadCallback.onFailure(adErrorO);
        } else {
            String bidResponse = mediationBannerAdConfiguration.getBidResponse();
            Context context = mediationBannerAdConfiguration.getContext();
            gk7Var.a(context, serverParameters.getString(AppsFlyerProperties.APP_ID), new ck7(dk7Var, mediationBannerAdConfiguration, context, bidResponse, string));
        }
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadInterstitialAd(@NonNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback) {
        if (gf8.D()) {
            mediationAdLoadCallback.onFailure(gf8.p());
            return;
        }
        ek7 ek7Var = this.c;
        ek7Var.getClass();
        gk7 gk7Var = this.a;
        ik7 ik7Var = new ik7(mediationAdLoadCallback, gk7Var, this.b, ek7Var);
        Bundle serverParameters = mediationInterstitialAdConfiguration.getServerParameters();
        String string = serverParameters.getString("placementid");
        if (!TextUtils.isEmpty(string)) {
            gk7Var.a(mediationInterstitialAdConfiguration.getContext(), serverParameters.getString(AppsFlyerProperties.APP_ID), new zj7(ik7Var, mediationInterstitialAdConfiguration.getBidResponse(), mediationInterstitialAdConfiguration, string, 1));
        } else {
            AdError adErrorO = gf8.o(101, "Failed to load interstitial ad from Pangle. Missing or invalid Placement ID.");
            Log.e(TAG, adErrorO.toString());
            mediationAdLoadCallback.onFailure(adErrorO);
        }
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadNativeAd(@NonNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback) {
        if (gf8.D()) {
            mediationAdLoadCallback.onFailure(gf8.p());
            return;
        }
        ek7 ek7Var = this.c;
        ek7Var.getClass();
        mk7 mk7Var = new mk7(mediationAdLoadCallback, this.a, this.b, ek7Var);
        Bundle serverParameters = mediationNativeAdConfiguration.getServerParameters();
        String string = serverParameters.getString("placementid");
        if (TextUtils.isEmpty(string)) {
            AdError adErrorO = gf8.o(101, "Failed to load native ad from Pangle. Missing or invalid Placement ID.");
            Log.e(TAG, adErrorO.toString());
            mk7Var.a.onFailure(adErrorO);
        } else {
            String bidResponse = mediationNativeAdConfiguration.getBidResponse();
            mk7Var.b.a(mediationNativeAdConfiguration.getContext(), serverParameters.getString(AppsFlyerProperties.APP_ID), new zj7(mk7Var, bidResponse, mediationNativeAdConfiguration, string, 2));
        }
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadRewardedAd(@NonNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        if (gf8.D()) {
            mediationAdLoadCallback.onFailure(gf8.p());
            return;
        }
        ek7 ek7Var = this.c;
        ek7Var.getClass();
        gk7 gk7Var = this.a;
        ok7 ok7Var = new ok7(mediationAdLoadCallback, gk7Var, this.b, ek7Var);
        Bundle serverParameters = mediationRewardedAdConfiguration.getServerParameters();
        String string = serverParameters.getString("placementid");
        if (!TextUtils.isEmpty(string)) {
            gk7Var.a(mediationRewardedAdConfiguration.getContext(), serverParameters.getString(AppsFlyerProperties.APP_ID), new zj7(ok7Var, mediationRewardedAdConfiguration.getBidResponse(), mediationRewardedAdConfiguration, string, 3));
        } else {
            AdError adErrorO = gf8.o(101, "Failed to load rewarded ad from Pangle. Missing or invalid Placement ID.");
            Log.e(TAG, adErrorO.toString());
            mediationAdLoadCallback.onFailure(adErrorO);
        }
    }
}
