package com.google.ads.mediation.mintegral;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.applovin.mediation.adapters.mintegral.BuildConfig;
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
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.net.Aa;
import com.mbridge.msdk.mbbid.out.BidManager;
import com.mbridge.msdk.newinterstitial.out.MBBidNewInterstitialHandler;
import com.mbridge.msdk.newinterstitial.out.MBNewInterstitialHandler;
import com.mbridge.msdk.out.BannerSize;
import com.mbridge.msdk.out.MBBannerView;
import com.mbridge.msdk.out.MBBidNativeHandler;
import com.mbridge.msdk.out.MBBidRewardVideoHandler;
import com.mbridge.msdk.out.MBConfiguration;
import com.mbridge.msdk.out.MBNativeHandler;
import com.mbridge.msdk.out.MBRewardVideoHandler;
import com.mbridge.msdk.out.MBSplashHandler;
import com.mbridge.msdk.out.MBridgeSDKFactory;
import com.mbridge.msdk.system.MBridgeSDKImpl;
import defpackage.al6;
import defpackage.bl6;
import defpackage.bw4;
import defpackage.bxb;
import defpackage.cl6;
import defpackage.dl6;
import defpackage.du4;
import defpackage.el6;
import defpackage.fo4;
import defpackage.gb6;
import defpackage.mf9;
import defpackage.ph6;
import defpackage.si5;
import defpackage.t57;
import defpackage.wk6;
import defpackage.xk6;
import defpackage.yk6;
import defpackage.yzb;
import defpackage.zk6;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class MintegralMediationAdapter extends RtbAdapter {
    public static final String TAG = "MintegralMediationAdapter";
    public static MBridgeSDKImpl d;
    public static final Map<cl6, WeakReference<Object>> loadedSlotIdentifiers = new ConcurrentHashMap();
    public final ExecutorService a = Executors.newCachedThreadPool();
    public final t57 b = new t57(10);
    public final mf9 c = new mf9(13);

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void collectSignals(@NonNull RtbSignalData rtbSignalData, @NonNull SignalCallbacks signalCallbacks) {
        this.b.getClass();
        if (t57.k()) {
            int i2 = yzb.r;
            ArrayList arrayList = new ArrayList();
            for (MediationConfiguration mediationConfiguration : rtbSignalData.getConfigurations()) {
                String string = mediationConfiguration.getServerParameters().getString("ad_unit_id");
                String string2 = mediationConfiguration.getServerParameters().getString("placement_id");
                if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                    arrayList.add(new cl6(string, string2));
                }
            }
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                WeakReference<Object> weakReference = loadedSlotIdentifiers.get((cl6) obj);
                if (weakReference != null && weakReference.get() != null) {
                    signalCallbacks.onFailure(new AdError(106, "An ad for the Mintegral slot is already loaded and is yet to be shown.", "com.google.ads.mediation.mintegral"));
                    return;
                }
            }
        }
        signalCallbacks.onSuccess(BidManager.getBuyerUid(rtbSignalData.getContext()));
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    @NonNull
    public VersionInfo getSDKVersionInfo() {
        int i2 = yzb.r;
        String[] strArrSplit = MBConfiguration.SDK_VERSION.split("_");
        if (strArrSplit.length > 1) {
            String[] strArrSplit2 = strArrSplit[1].split("\\.");
            if (strArrSplit2.length >= 3) {
                return new VersionInfo(Integer.parseInt(strArrSplit2[0]), Integer.parseInt(strArrSplit2[1]), Integer.parseInt(strArrSplit2[2]));
            }
        }
        return new VersionInfo(0, 0, 0);
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    @NonNull
    public VersionInfo getVersionInfo() {
        int i2 = yzb.r;
        String[] strArrSplit = BuildConfig.VERSION_NAME.split("\\.");
        if (strArrSplit.length < 4) {
            return new VersionInfo(0, 0, 0);
        }
        return new VersionInfo(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[3]) + (Integer.parseInt(strArrSplit[2]) * 100));
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void initialize(@NonNull Context context, @NonNull InitializationCompleteCallback initializationCompleteCallback, @NonNull List<MediationConfiguration> list) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        Iterator<MediationConfiguration> it = list.iterator();
        while (it.hasNext()) {
            Bundle serverParameters = it.next().getServerParameters();
            String string = serverParameters.getString(MBridgeConstans.APP_ID);
            String string2 = serverParameters.getString("app_key");
            if (!TextUtils.isEmpty(string)) {
                hashSet.add(string);
            }
            if (!TextUtils.isEmpty(string2)) {
                hashSet2.add(string2);
            }
        }
        int size = hashSet.size();
        int size2 = hashSet2.size();
        if (size <= 0 || size2 <= 0) {
            AdError adErrorS = bxb.s(101, "Missing or invalid App ID or App Key configured for this ad source instance in the AdMob or Ad Manager UI");
            Log.e(TAG, adErrorS.toString());
            initializationCompleteCallback.onInitializationFailed(adErrorS.toString());
            return;
        }
        String str = (String) hashSet.iterator().next();
        if (size > 1) {
            String.format("Found multiple app IDs in %s. Using %s to initialize Mintegral SDK.", hashSet, str);
        }
        String str2 = (String) hashSet2.iterator().next();
        if (size2 > 1) {
            String.format("Found multiple App Keys in %s. Using %s to initialize Mintegral SDK.", hashSet2, str2);
        }
        MBridgeSDKImpl mBridgeSDK = MBridgeSDKFactory.getMBridgeSDK();
        d = mBridgeSDK;
        Map<String, String> mBConfigurationMap = mBridgeSDK.getMBConfigurationMap(str, str2);
        try {
            Aa aa = new Aa();
            Method declaredMethod = Aa.class.getDeclaredMethod("b", String.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(aa, "Y+H6DFttYrPQYcIBiQKwJQKQYrN=");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        d.setConsentStatus(context);
        this.a.submit(new bw4(this, mBConfigurationMap, context, initializationCompleteCallback));
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadAppOpenAd(@NonNull MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, @NonNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback) {
        Bundle serverParameters = mediationAppOpenAdConfiguration.getServerParameters();
        t57 t57Var = this.b;
        t57Var.getClass();
        t57.g(serverParameters);
        dl6 dl6Var = new dl6(mediationAdLoadCallback, t57Var);
        Bundle serverParameters2 = mediationAppOpenAdConfiguration.getServerParameters();
        String string = serverParameters2.getString("ad_unit_id");
        String string2 = serverParameters2.getString("placement_id");
        AdError adErrorO = yzb.O(string, string2);
        MediationAdLoadCallback mediationAdLoadCallback2 = dl6Var.a;
        if (adErrorO != null) {
            mediationAdLoadCallback2.onFailure(adErrorO);
            return;
        }
        dl6Var.e.getClass();
        if (t57.k()) {
            cl6 cl6Var = new cl6(string, string2);
            dl6Var.b = cl6Var;
            Map<cl6, WeakReference<Object>> map = loadedSlotIdentifiers;
            WeakReference<Object> weakReference = map.get(cl6Var);
            if (weakReference != null && weakReference.get() != null) {
                mediationAdLoadCallback2.onFailure(new AdError(106, "An ad for the Mintegral slot is already loaded and is yet to be shown.", "com.google.ads.mediation.mintegral"));
                return;
            }
            map.put(dl6Var.b, new WeakReference<>(dl6Var));
        }
        ph6 ph6Var = new ph6(1, false);
        dl6Var.d = ph6Var;
        string2.getClass();
        string.getClass();
        ph6Var.b = new MBSplashHandler(string2, string, true, 5);
        MBSplashHandler mBSplashHandler = (MBSplashHandler) dl6Var.d.b;
        if (mBSplashHandler != null) {
            mBSplashHandler.setSplashLoadListener(dl6Var);
        }
        MBSplashHandler mBSplashHandler2 = (MBSplashHandler) dl6Var.d.b;
        if (mBSplashHandler2 != null) {
            mBSplashHandler2.setSplashShowListener(dl6Var);
        }
        MBSplashHandler mBSplashHandler3 = (MBSplashHandler) dl6Var.d.b;
        if (mBSplashHandler3 != null) {
            mBSplashHandler3.preLoad();
        }
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadBannerAd(@NonNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        Bundle serverParameters = mediationBannerAdConfiguration.getServerParameters();
        this.b.getClass();
        t57.g(serverParameters);
        yk6 yk6Var = new yk6(mediationAdLoadCallback);
        BannerSize bannerSizeA = yk6.a(mediationBannerAdConfiguration.getAdSize(), mediationBannerAdConfiguration.getContext(), false, this.c);
        MediationAdLoadCallback mediationAdLoadCallback2 = yk6Var.a;
        if (bannerSizeA == null) {
            AdError adErrorS = bxb.s(102, "The requested banner size: " + mediationBannerAdConfiguration.getAdSize() + " is not supported by Mintegral SDK.");
            Log.e(TAG, adErrorS.toString());
            mediationAdLoadCallback2.onFailure(adErrorS);
            return;
        }
        String string = mediationBannerAdConfiguration.getServerParameters().getString("ad_unit_id");
        String string2 = mediationBannerAdConfiguration.getServerParameters().getString("placement_id");
        AdError adErrorO = yzb.O(string, string2);
        if (adErrorO != null) {
            mediationAdLoadCallback2.onFailure(adErrorO);
            return;
        }
        MBBannerView mBBannerView = new MBBannerView(mediationBannerAdConfiguration.getContext());
        yk6Var.b = mBBannerView;
        mBBannerView.init(bannerSizeA, string2, string);
        yk6Var.b.setLayoutParams(new FrameLayout.LayoutParams(yzb.j(mediationBannerAdConfiguration.getContext(), bannerSizeA.getWidth()), yzb.j(mediationBannerAdConfiguration.getContext(), bannerSizeA.getHeight())));
        yk6Var.b.setBannerAdListener(yk6Var);
        yk6Var.b.load();
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadInterstitialAd(@NonNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback) {
        Bundle serverParameters = mediationInterstitialAdConfiguration.getServerParameters();
        t57 t57Var = this.b;
        t57Var.getClass();
        t57.g(serverParameters);
        zk6 zk6Var = new zk6(mediationInterstitialAdConfiguration, mediationAdLoadCallback, t57Var, 1);
        String string = mediationInterstitialAdConfiguration.getServerParameters().getString("ad_unit_id");
        String string2 = mediationInterstitialAdConfiguration.getServerParameters().getString("placement_id");
        AdError adErrorO = yzb.O(string, string2);
        MediationAdLoadCallback mediationAdLoadCallback2 = zk6Var.a;
        if (adErrorO != null) {
            mediationAdLoadCallback2.onFailure(adErrorO);
            return;
        }
        zk6Var.e.getClass();
        if (t57.k()) {
            cl6 cl6Var = new cl6(string, string2);
            zk6Var.b = cl6Var;
            Map<cl6, WeakReference<Object>> map = loadedSlotIdentifiers;
            WeakReference<Object> weakReference = map.get(cl6Var);
            if (weakReference != null && weakReference.get() != null) {
                mediationAdLoadCallback2.onFailure(new AdError(106, "An ad for the Mintegral slot is already loaded and is yet to be shown.", "com.google.ads.mediation.mintegral"));
                return;
            }
            map.put(zk6Var.b, new WeakReference<>(zk6Var));
        }
        fo4 fo4Var = new fo4();
        zk6Var.g = fo4Var;
        Context context = mediationInterstitialAdConfiguration.getContext();
        context.getClass();
        string2.getClass();
        string.getClass();
        fo4Var.a = new MBNewInterstitialHandler(context, string2, string);
        fo4 fo4Var2 = (fo4) zk6Var.g;
        fo4Var2.getClass();
        MBNewInterstitialHandler mBNewInterstitialHandler = (MBNewInterstitialHandler) fo4Var2.a;
        if (mBNewInterstitialHandler != null) {
            mBNewInterstitialHandler.setInterstitialVideoListener(zk6Var);
        }
        MBNewInterstitialHandler mBNewInterstitialHandler2 = (MBNewInterstitialHandler) ((fo4) zk6Var.g).a;
        if (mBNewInterstitialHandler2 != null) {
            mBNewInterstitialHandler2.load();
        }
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadNativeAd(@NonNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback) {
        Bundle serverParameters = mediationNativeAdConfiguration.getServerParameters();
        this.b.getClass();
        t57.g(serverParameters);
        el6 el6Var = new el6(mediationNativeAdConfiguration, mediationAdLoadCallback);
        String string = mediationNativeAdConfiguration.getServerParameters().getString("ad_unit_id");
        String string2 = mediationNativeAdConfiguration.getServerParameters().getString("placement_id");
        AdError adErrorO = yzb.O(string, string2);
        MediationAdLoadCallback mediationAdLoadCallback2 = el6Var.b;
        if (adErrorO != null) {
            mediationAdLoadCallback2.onFailure(adErrorO);
            return;
        }
        Map<String, Object> nativeProperties = MBBidNativeHandler.getNativeProperties(string2, string);
        nativeProperties.put(MBridgeConstans.NATIVE_VIDEO_SUPPORT, Boolean.TRUE);
        nativeProperties.put("ad_num", 1);
        MBNativeHandler mBNativeHandler = new MBNativeHandler(nativeProperties, mediationNativeAdConfiguration.getContext());
        el6Var.e = mBNativeHandler;
        mBNativeHandler.setAdListener(new wk6(el6Var, mediationNativeAdConfiguration.getContext(), mediationAdLoadCallback2));
        el6Var.e.load();
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadRewardedAd(@NonNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        Bundle serverParameters = mediationRewardedAdConfiguration.getServerParameters();
        t57 t57Var = this.b;
        t57Var.getClass();
        t57.g(serverParameters);
        bl6 bl6Var = new bl6(mediationRewardedAdConfiguration, mediationAdLoadCallback, t57Var, 1);
        String string = mediationRewardedAdConfiguration.getServerParameters().getString("ad_unit_id");
        String string2 = mediationRewardedAdConfiguration.getServerParameters().getString("placement_id");
        AdError adErrorO = yzb.O(string, string2);
        MediationAdLoadCallback mediationAdLoadCallback2 = bl6Var.a;
        if (adErrorO != null) {
            mediationAdLoadCallback2.onFailure(adErrorO);
            return;
        }
        bl6Var.e.getClass();
        if (t57.k()) {
            cl6 cl6Var = new cl6(string, string2);
            bl6Var.b = cl6Var;
            Map<cl6, WeakReference<Object>> map = loadedSlotIdentifiers;
            WeakReference<Object> weakReference = map.get(cl6Var);
            if (weakReference != null && weakReference.get() != null) {
                mediationAdLoadCallback2.onFailure(new AdError(106, "An ad for the Mintegral slot is already loaded and is yet to be shown.", "com.google.ads.mediation.mintegral"));
                return;
            }
            map.put(bl6Var.b, new WeakReference<>(bl6Var));
        }
        du4 du4Var = new du4();
        bl6Var.g = du4Var;
        Context context = mediationRewardedAdConfiguration.getContext();
        context.getClass();
        string2.getClass();
        string.getClass();
        du4Var.a = new MBRewardVideoHandler(context, string2, string);
        du4 du4Var2 = (du4) bl6Var.g;
        du4Var2.getClass();
        MBRewardVideoHandler mBRewardVideoHandler = (MBRewardVideoHandler) du4Var2.a;
        if (mBRewardVideoHandler != null) {
            mBRewardVideoHandler.setRewardVideoListener(bl6Var);
        }
        MBRewardVideoHandler mBRewardVideoHandler2 = (MBRewardVideoHandler) ((du4) bl6Var.g).a;
        if (mBRewardVideoHandler2 != null) {
            mBRewardVideoHandler2.load();
        }
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbAppOpenAd(@NonNull MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, @NonNull MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback) {
        Bundle serverParameters = mediationAppOpenAdConfiguration.getServerParameters();
        t57 t57Var = this.b;
        t57Var.getClass();
        t57.g(serverParameters);
        xk6 xk6Var = new xk6(mediationAdLoadCallback, t57Var);
        Bundle serverParameters2 = mediationAppOpenAdConfiguration.getServerParameters();
        String string = serverParameters2.getString("ad_unit_id");
        String string2 = serverParameters2.getString("placement_id");
        String bidResponse = mediationAppOpenAdConfiguration.getBidResponse();
        xk6Var.f = bidResponse;
        AdError adErrorP = yzb.P(string, string2, bidResponse);
        if (adErrorP != null) {
            xk6Var.a.onFailure(adErrorP);
            return;
        }
        xk6Var.e.getClass();
        if (t57.k()) {
            cl6 cl6Var = new cl6(string, string2);
            xk6Var.b = cl6Var;
            loadedSlotIdentifiers.put(cl6Var, new WeakReference<>(xk6Var));
        }
        xk6Var.d = new ph6(1, false);
        String watermark = mediationAppOpenAdConfiguration.getWatermark();
        if (!TextUtils.isEmpty(watermark)) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(MBridgeConstans.EXTRA_KEY_WM, watermark);
                ph6 ph6Var = xk6Var.d;
                ph6Var.getClass();
                MBSplashHandler mBSplashHandler = (MBSplashHandler) ph6Var.b;
                if (mBSplashHandler != null) {
                    mBSplashHandler.setExtraInfo(jSONObject);
                }
            } catch (JSONException unused) {
            }
        }
        ph6 ph6Var2 = xk6Var.d;
        ph6Var2.getClass();
        string2.getClass();
        string.getClass();
        ph6Var2.b = new MBSplashHandler(string2, string, true, 5);
        MBSplashHandler mBSplashHandler2 = (MBSplashHandler) xk6Var.d.b;
        if (mBSplashHandler2 != null) {
            mBSplashHandler2.setSplashLoadListener(xk6Var);
        }
        MBSplashHandler mBSplashHandler3 = (MBSplashHandler) xk6Var.d.b;
        if (mBSplashHandler3 != null) {
            mBSplashHandler3.setSplashShowListener(xk6Var);
        }
        ph6 ph6Var3 = xk6Var.d;
        String str = xk6Var.f;
        ph6Var3.getClass();
        str.getClass();
        MBSplashHandler mBSplashHandler4 = (MBSplashHandler) ph6Var3.b;
        if (mBSplashHandler4 != null) {
            mBSplashHandler4.preLoadByToken(str);
        }
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbBannerAd(@NonNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        Bundle serverParameters = mediationBannerAdConfiguration.getServerParameters();
        this.b.getClass();
        t57.g(serverParameters);
        yk6 yk6Var = new yk6(mediationAdLoadCallback);
        BannerSize bannerSizeA = yk6.a(mediationBannerAdConfiguration.getAdSize(), mediationBannerAdConfiguration.getContext(), true, this.c);
        MediationAdLoadCallback mediationAdLoadCallback2 = yk6Var.a;
        if (bannerSizeA == null) {
            AdError adErrorS = bxb.s(102, "The requested banner size: " + mediationBannerAdConfiguration.getAdSize() + " is not supported by Mintegral SDK.");
            Log.e(TAG, adErrorS.toString());
            mediationAdLoadCallback2.onFailure(adErrorS);
            return;
        }
        String string = mediationBannerAdConfiguration.getServerParameters().getString("ad_unit_id");
        String string2 = mediationBannerAdConfiguration.getServerParameters().getString("placement_id");
        String bidResponse = mediationBannerAdConfiguration.getBidResponse();
        AdError adErrorP = yzb.P(string, string2, bidResponse);
        if (adErrorP != null) {
            mediationAdLoadCallback2.onFailure(adErrorP);
            return;
        }
        Context context = mediationBannerAdConfiguration.getContext();
        context.getClass();
        MBBannerView mBBannerView = new MBBannerView(context);
        yk6Var.b = mBBannerView;
        mBBannerView.init(bannerSizeA, string2, string);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MBridgeConstans.EXTRA_KEY_WM, mediationBannerAdConfiguration.getWatermark());
            yk6Var.b.setExtraInfo(jSONObject);
        } catch (JSONException unused) {
        }
        yk6Var.b.setLayoutParams(new FrameLayout.LayoutParams(yzb.j(mediationBannerAdConfiguration.getContext(), bannerSizeA.getWidth()), yzb.j(mediationBannerAdConfiguration.getContext(), bannerSizeA.getHeight())));
        yk6Var.b.setBannerAdListener(yk6Var);
        yk6Var.b.loadFromBid(bidResponse);
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbInterstitialAd(@NonNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback) {
        Bundle serverParameters = mediationInterstitialAdConfiguration.getServerParameters();
        t57 t57Var = this.b;
        t57Var.getClass();
        t57.g(serverParameters);
        zk6 zk6Var = new zk6(mediationInterstitialAdConfiguration, mediationAdLoadCallback, t57Var, 0);
        String string = mediationInterstitialAdConfiguration.getServerParameters().getString("ad_unit_id");
        String string2 = mediationInterstitialAdConfiguration.getServerParameters().getString("placement_id");
        String bidResponse = mediationInterstitialAdConfiguration.getBidResponse();
        AdError adErrorP = yzb.P(string, string2, bidResponse);
        if (adErrorP != null) {
            zk6Var.a.onFailure(adErrorP);
            return;
        }
        zk6Var.e.getClass();
        if (t57.k()) {
            cl6 cl6Var = new cl6(string, string2);
            zk6Var.b = cl6Var;
            loadedSlotIdentifiers.put(cl6Var, new WeakReference<>(zk6Var));
        }
        gb6 gb6Var = new gb6();
        zk6Var.g = gb6Var;
        Context context = mediationInterstitialAdConfiguration.getContext();
        context.getClass();
        string2.getClass();
        string.getClass();
        gb6Var.a = new MBBidNewInterstitialHandler(context, string2, string);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MBridgeConstans.EXTRA_KEY_WM, mediationInterstitialAdConfiguration.getWatermark());
            gb6 gb6Var2 = (gb6) zk6Var.g;
            gb6Var2.getClass();
            MBBidNewInterstitialHandler mBBidNewInterstitialHandler = (MBBidNewInterstitialHandler) gb6Var2.a;
            if (mBBidNewInterstitialHandler != null) {
                mBBidNewInterstitialHandler.setExtraInfo(jSONObject);
            }
        } catch (JSONException unused) {
        }
        gb6 gb6Var3 = (gb6) zk6Var.g;
        gb6Var3.getClass();
        MBBidNewInterstitialHandler mBBidNewInterstitialHandler2 = (MBBidNewInterstitialHandler) gb6Var3.a;
        if (mBBidNewInterstitialHandler2 != null) {
            mBBidNewInterstitialHandler2.setInterstitialVideoListener(zk6Var);
        }
        gb6 gb6Var4 = (gb6) zk6Var.g;
        gb6Var4.getClass();
        bidResponse.getClass();
        MBBidNewInterstitialHandler mBBidNewInterstitialHandler3 = (MBBidNewInterstitialHandler) gb6Var4.a;
        if (mBBidNewInterstitialHandler3 != null) {
            mBBidNewInterstitialHandler3.loadFromBid(bidResponse);
        }
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbNativeAd(@NonNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback) {
        Bundle serverParameters = mediationNativeAdConfiguration.getServerParameters();
        this.b.getClass();
        t57.g(serverParameters);
        al6 al6Var = new al6(mediationNativeAdConfiguration, mediationAdLoadCallback);
        String string = mediationNativeAdConfiguration.getServerParameters().getString("ad_unit_id");
        String string2 = mediationNativeAdConfiguration.getServerParameters().getString("placement_id");
        String bidResponse = mediationNativeAdConfiguration.getBidResponse();
        AdError adErrorP = yzb.P(string, string2, bidResponse);
        MediationAdLoadCallback mediationAdLoadCallback2 = al6Var.b;
        if (adErrorP != null) {
            mediationAdLoadCallback2.onFailure(adErrorP);
            return;
        }
        Map<String, Object> nativeProperties = MBBidNativeHandler.getNativeProperties(string2, string);
        nativeProperties.put(MBridgeConstans.NATIVE_VIDEO_SUPPORT, Boolean.TRUE);
        nativeProperties.put("ad_num", 1);
        al6Var.e = new MBBidNativeHandler(nativeProperties, mediationNativeAdConfiguration.getContext());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MBridgeConstans.EXTRA_KEY_WM, mediationNativeAdConfiguration.getWatermark());
            al6Var.e.setExtraInfo(jSONObject);
        } catch (JSONException unused) {
        }
        al6Var.e.setAdListener(new wk6(al6Var, mediationNativeAdConfiguration.getContext(), mediationAdLoadCallback2));
        al6Var.e.bidLoad(bidResponse);
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbRewardedAd(@NonNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        Bundle serverParameters = mediationRewardedAdConfiguration.getServerParameters();
        t57 t57Var = this.b;
        t57Var.getClass();
        t57.g(serverParameters);
        bl6 bl6Var = new bl6(mediationRewardedAdConfiguration, mediationAdLoadCallback, t57Var, 0);
        String string = mediationRewardedAdConfiguration.getServerParameters().getString("ad_unit_id");
        String string2 = mediationRewardedAdConfiguration.getServerParameters().getString("placement_id");
        String bidResponse = mediationRewardedAdConfiguration.getBidResponse();
        AdError adErrorP = yzb.P(string, string2, bidResponse);
        if (adErrorP != null) {
            bl6Var.a.onFailure(adErrorP);
            return;
        }
        bl6Var.e.getClass();
        if (t57.k()) {
            cl6 cl6Var = new cl6(string, string2);
            bl6Var.b = cl6Var;
            loadedSlotIdentifiers.put(cl6Var, new WeakReference<>(bl6Var));
        }
        si5 si5Var = new si5(5);
        bl6Var.g = si5Var;
        Context context = mediationRewardedAdConfiguration.getContext();
        context.getClass();
        string2.getClass();
        string.getClass();
        si5Var.b = new MBBidRewardVideoHandler(context, string2, string);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MBridgeConstans.EXTRA_KEY_WM, mediationRewardedAdConfiguration.getWatermark());
            si5 si5Var2 = (si5) bl6Var.g;
            si5Var2.getClass();
            MBBidRewardVideoHandler mBBidRewardVideoHandler = (MBBidRewardVideoHandler) si5Var2.b;
            if (mBBidRewardVideoHandler != null) {
                mBBidRewardVideoHandler.setExtraInfo(jSONObject);
            }
        } catch (JSONException unused) {
        }
        si5 si5Var3 = (si5) bl6Var.g;
        si5Var3.getClass();
        MBBidRewardVideoHandler mBBidRewardVideoHandler2 = (MBBidRewardVideoHandler) si5Var3.b;
        if (mBBidRewardVideoHandler2 != null) {
            mBBidRewardVideoHandler2.setRewardVideoListener(bl6Var);
        }
        si5 si5Var4 = (si5) bl6Var.g;
        si5Var4.getClass();
        bidResponse.getClass();
        MBBidRewardVideoHandler mBBidRewardVideoHandler3 = (MBBidRewardVideoHandler) si5Var4.b;
        if (mBBidRewardVideoHandler3 != null) {
            mBBidRewardVideoHandler3.loadFromBid(bidResponse);
        }
    }
}
