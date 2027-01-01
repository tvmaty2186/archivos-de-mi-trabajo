package com.google.ads.mediation.bidmachine;

import android.content.Context;
import com.google.ads.mediation.bidmachine.BidMachineMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AgeRestrictedTreatment;
import com.google.android.gms.ads.MediationUtils;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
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
import com.google.android.gms.ads.mediation.NativeAdMapper;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbSignalData;
import com.google.android.gms.ads.mediation.rtb.SignalCallbacks;
import defpackage.az8;
import defpackage.bk0;
import defpackage.cd1;
import defpackage.ck0;
import defpackage.cx6;
import defpackage.dz8;
import defpackage.e55;
import defpackage.ex6;
import defpackage.ez8;
import defpackage.f55;
import defpackage.fk0;
import defpackage.hk0;
import defpackage.ik0;
import defpackage.jna;
import defpackage.kk0;
import defpackage.lc0;
import defpackage.lg6;
import defpackage.lk0;
import defpackage.nc0;
import defpackage.px8;
import defpackage.wq8;
import defpackage.xu6;
import defpackage.z45;
import defpackage.zc;
import io.bidmachine.AdPlacementConfig;
import io.bidmachine.AdRequest;
import io.bidmachine.BannerAdSize;
import io.bidmachine.BidMachine;
import io.bidmachine.InitializationCallback;
import io.bidmachine.banner.BannerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 >2\u00020\u0001:\u0001?B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ-\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J+\u0010%\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020!2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u001cH\u0016¢\u0006\u0004\b%\u0010&J+\u0010+\u001a\u00020\u00112\u0006\u0010(\u001a\u00020'2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020*0\u001cH\u0016¢\u0006\u0004\b+\u0010,J+\u00101\u001a\u00020\u00112\u0006\u0010.\u001a\u00020-2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u0002000\u001cH\u0016¢\u0006\u0004\b1\u00102J+\u00103\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001cH\u0016¢\u0006\u0004\b3\u0010 J+\u00104\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020!2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u001cH\u0016¢\u0006\u0004\b4\u0010&J+\u00105\u001a\u00020\u00112\u0006\u0010(\u001a\u00020'2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020*0\u001cH\u0016¢\u0006\u0004\b5\u0010,J+\u00106\u001a\u00020\u00112\u0006\u0010.\u001a\u00020-2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u0002000\u001cH\u0016¢\u0006\u0004\b6\u00102R\"\u00108\u001a\u0002078\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006@"}, d2 = {"Lcom/google/ads/mediation/bidmachine/BidMachineMediationAdapter;", "Lcom/google/android/gms/ads/mediation/rtb/RtbAdapter;", "Llg6;", "mediationUtils", "<init>", "(Llg6;)V", "Lcom/google/android/gms/ads/VersionInfo;", "getSDKVersionInfo", "()Lcom/google/android/gms/ads/VersionInfo;", "getVersionInfo", "Landroid/content/Context;", "context", "Lcom/google/android/gms/ads/mediation/InitializationCompleteCallback;", "initializationCompleteCallback", "", "Lcom/google/android/gms/ads/mediation/MediationConfiguration;", "mediationConfigurations", "", "initialize", "(Landroid/content/Context;Lcom/google/android/gms/ads/mediation/InitializationCompleteCallback;Ljava/util/List;)V", "Lcom/google/android/gms/ads/mediation/rtb/RtbSignalData;", "signalData", "Lcom/google/android/gms/ads/mediation/rtb/SignalCallbacks;", "callback", "collectSignals", "(Lcom/google/android/gms/ads/mediation/rtb/RtbSignalData;Lcom/google/android/gms/ads/mediation/rtb/SignalCallbacks;)V", "Lcom/google/android/gms/ads/mediation/MediationBannerAdConfiguration;", "mediationBannerAdConfiguration", "Lcom/google/android/gms/ads/mediation/MediationAdLoadCallback;", "Lcom/google/android/gms/ads/mediation/MediationBannerAd;", "Lcom/google/android/gms/ads/mediation/MediationBannerAdCallback;", "loadBannerAd", "(Lcom/google/android/gms/ads/mediation/MediationBannerAdConfiguration;Lcom/google/android/gms/ads/mediation/MediationAdLoadCallback;)V", "Lcom/google/android/gms/ads/mediation/MediationInterstitialAdConfiguration;", "mediationInterstitialAdConfiguration", "Lcom/google/android/gms/ads/mediation/MediationInterstitialAd;", "Lcom/google/android/gms/ads/mediation/MediationInterstitialAdCallback;", "loadInterstitialAd", "(Lcom/google/android/gms/ads/mediation/MediationInterstitialAdConfiguration;Lcom/google/android/gms/ads/mediation/MediationAdLoadCallback;)V", "Lcom/google/android/gms/ads/mediation/MediationRewardedAdConfiguration;", "mediationRewardedAdConfiguration", "Lcom/google/android/gms/ads/mediation/MediationRewardedAd;", "Lcom/google/android/gms/ads/mediation/MediationRewardedAdCallback;", "loadRewardedAd", "(Lcom/google/android/gms/ads/mediation/MediationRewardedAdConfiguration;Lcom/google/android/gms/ads/mediation/MediationAdLoadCallback;)V", "Lcom/google/android/gms/ads/mediation/MediationNativeAdConfiguration;", "mediationNativeAdConfiguration", "Lcom/google/android/gms/ads/mediation/NativeAdMapper;", "Lcom/google/android/gms/ads/mediation/MediationNativeAdCallback;", "loadNativeAdMapper", "(Lcom/google/android/gms/ads/mediation/MediationNativeAdConfiguration;Lcom/google/android/gms/ads/mediation/MediationAdLoadCallback;)V", "loadRtbBannerAd", "loadRtbInterstitialAd", "loadRtbRewardedAd", "loadRtbNativeAdMapper", "Lck0;", "bannerAd", "Lck0;", "getBannerAd", "()Lck0;", "setBannerAd", "(Lck0;)V", "Companion", "hk0", "bidmachine_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BidMachineMediationAdapter extends RtbAdapter {

    @NotNull
    public static final String ADAPTER_ERROR_DOMAIN = "com.google.ads.mediation.bidmachine";

    @NotNull
    public static final hk0 Companion = new hk0();
    public static final int ERROR_CODE_AD_REQUEST_EXPIRED = 104;
    public static final int ERROR_CODE_COULD_NOT_SHOW_FULLSCREEN_AD = 105;
    public static final int ERROR_CODE_EMPTY_NATIVE_AD_DATA = 106;
    public static final int ERROR_CODE_EMPTY_SIGNAL_CONFIGURATIONS = 101;
    public static final int ERROR_CODE_INVALID_AD_FORMAT = 102;
    public static final int ERROR_CODE_INVALID_AD_SIZE = 103;
    public static final int ERROR_CODE_NO_PLACEMENT_ID = 100;

    @NotNull
    public static final String ERROR_MSG_AD_REQUEST_EXPIRED = "Loaded BidMachine ad request has expired.";

    @NotNull
    public static final String ERROR_MSG_COULD_NOT_SHOW_FULLSCREEN_AD = "Fullscreen ad could not be shown.";

    @NotNull
    public static final String ERROR_MSG_EMPTY_NATIVE_AD_DATA = "Native Ad Data received was null.";

    @NotNull
    public static final String ERROR_MSG_EMPTY_SIGNAL_CONFIGURATIONS = "Error during signal collection: No Signal Data Configuration found.";

    @NotNull
    public static final String ERROR_MSG_INVALID_AD_FORMAT = "Invalid Ad Format received during signal collection.";

    @NotNull
    public static final String ERROR_MSG_INVALID_AD_SIZE = "Requested ad size could not be mapped to bidmachine.BannerSize";

    @NotNull
    public static final String ERROR_MSG_MISSING_SOURCE_ID = "Source Id is missing or empty";

    @NotNull
    public static final String ERROR_MSG_NO_PLACEMENT_ID = "Invalid or empty placement id received.";

    @NotNull
    public static final String PLACEMENT_ID_KEY = "placement_id";

    @NotNull
    public static final String SDK_ERROR_DOMAIN = "io.bidmachine";

    @NotNull
    public static final String SOURCE_ID_KEY = "source_id";

    @NotNull
    public static final String WATERMARK_KEY = "google_watermark";
    public static String e;
    public static String f;
    public final lg6 a;
    public fk0 b;
    public ck0 bannerAd;
    public lk0 c;
    public kk0 d;

    static {
        wq8.a(BidMachineMediationAdapter.class).getSimpleName();
    }

    public BidMachineMediationAdapter(lg6 lg6Var, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new lg6() : lg6Var);
    }

    public static VersionInfo a(String str) {
        Collection collectionL0;
        List<String> listSplit = new Regex("\\.").split(str, 0);
        if (!listSplit.isEmpty()) {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    collectionL0 = EmptyList.INSTANCE;
                    break;
                }
                if (listIterator.previous().length() != 0) {
                    collectionL0 = CollectionsKt.l0(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
        } else {
            collectionL0 = EmptyList.INSTANCE;
            break;
        }
        String[] strArr = (String[]) collectionL0.toArray(new String[0]);
        if (strArr.length >= 3) {
            return new VersionInfo(Integer.parseInt(strArr[0]), Integer.parseInt(strArr[1]), Integer.parseInt(strArr[2]));
        }
        String.format("Unexpected SDK version format: %s. Returning 0.0.0 for SDK version.", Arrays.copyOf(new Object[]{str}, 1));
        return new VersionInfo(0, 0, 0);
    }

    public static VersionInfo b(String str) {
        Collection collectionL0;
        List<String> listSplit = new Regex("\\.").split(str, 0);
        if (!listSplit.isEmpty()) {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    collectionL0 = EmptyList.INSTANCE;
                    break;
                }
                if (listIterator.previous().length() != 0) {
                    collectionL0 = CollectionsKt.l0(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
        } else {
            collectionL0 = EmptyList.INSTANCE;
            break;
        }
        String[] strArr = (String[]) collectionL0.toArray(new String[0]);
        if (strArr.length < 4) {
            String.format("Unexpected adapter version format: %s. Returning 0.0.0 for adapter version.", Arrays.copyOf(new Object[]{str}, 1));
            return new VersionInfo(0, 0, 0);
        }
        return new VersionInfo(Integer.parseInt(strArr[0]), Integer.parseInt(strArr[1]), Integer.parseInt(strArr[3]) + (Integer.parseInt(strArr[2]) * 100));
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void collectSignals(@NotNull RtbSignalData signalData, @NotNull SignalCallbacks callback) {
        BannerAdSize bannerAdSize;
        signalData.getClass();
        callback.getClass();
        if (signalData.getConfigurations().isEmpty()) {
            callback.onFailure(new AdError(101, ERROR_MSG_EMPTY_SIGNAL_CONFIGURATIONS, ADAPTER_ERROR_DOMAIN));
            return;
        }
        Context context = signalData.getContext();
        context.getClass();
        AdFormat format = signalData.getConfigurations().get(0).getFormat();
        format.getClass();
        AdSize adSize = signalData.getAdSize();
        int i2 = ik0.$EnumSwitchMapping$0[format.ordinal()];
        AdPlacementConfig.Builder builderBannerBuilder = null;
        if (i2 != 1) {
            if (i2 == 2) {
                builderBannerBuilder = AdPlacementConfig.Companion.interstitialBuilder$default(AdPlacementConfig.INSTANCE, null, 1, null);
            } else if (i2 == 3) {
                builderBannerBuilder = AdPlacementConfig.Companion.rewardedBuilder$default(AdPlacementConfig.INSTANCE, null, 1, null);
            } else if (i2 == 4) {
                builderBannerBuilder = AdPlacementConfig.Companion.nativeBuilder$default(AdPlacementConfig.INSTANCE, null, 1, null);
            }
        } else if (adSize != null) {
            this.a.getClass();
            AdSize adSize2 = AdSize.BANNER;
            AdSize adSize3 = AdSize.MEDIUM_RECTANGLE;
            AdSize adSize4 = AdSize.LEADERBOARD;
            List listI = cd1.i(adSize2, adSize3, adSize4);
            listI.getClass();
            AdSize adSizeFindClosestSize = MediationUtils.findClosestSize(context, adSize, listI);
            if (Intrinsics.b(adSizeFindClosestSize, adSize2)) {
                bannerAdSize = BannerAdSize.Banner;
            } else if (Intrinsics.b(adSizeFindClosestSize, adSize3)) {
                bannerAdSize = BannerAdSize.MediumRectangle;
            } else {
                bannerAdSize = Intrinsics.b(adSizeFindClosestSize, adSize4) ? BannerAdSize.Leaderboard : BannerAdSize.Banner;
            }
            if (bannerAdSize != null) {
                builderBannerBuilder = AdPlacementConfig.INSTANCE.bannerBuilder(bannerAdSize);
            }
        }
        if (builderBannerBuilder == null) {
            callback.onFailure(new AdError(102, ERROR_MSG_INVALID_AD_FORMAT, ADAPTER_ERROR_DOMAIN));
        } else {
            builderBannerBuilder.withPlacementId(signalData.getConfigurations().get(0).getServerParameters().getString("placement_id"));
            BidMachine.getBidToken(signalData.getContext(), builderBannerBuilder.build(), new zc(callback, 16));
        }
    }

    @NotNull
    public final ck0 getBannerAd() {
        ck0 ck0Var = this.bannerAd;
        if (ck0Var != null) {
            return ck0Var;
        }
        Intrinsics.h("bannerAd");
        throw null;
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    @NotNull
    public VersionInfo getSDKVersionInfo() {
        String str = e;
        return str != null ? a(str) : a("3.8.0");
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    @NotNull
    public VersionInfo getVersionInfo() {
        String str = f;
        return str != null ? b(str) : b("3.8.0.1");
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void initialize(@NotNull Context context, @NotNull final InitializationCompleteCallback initializationCompleteCallback, @NotNull List<? extends MediationConfiguration> mediationConfigurations) {
        context.getClass();
        initializationCompleteCallback.getClass();
        mediationConfigurations.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = mediationConfigurations.iterator();
        while (it.hasNext()) {
            String string = ((MediationConfiguration) it.next()).getServerParameters().getString(SOURCE_ID_KEY);
            if (string == null || string.length() == 0) {
                string = null;
            }
            if (string != null) {
                arrayList.add(string);
            }
        }
        if (arrayList.isEmpty()) {
            initializationCompleteCallback.onInitializationFailed(ERROR_MSG_MISSING_SOURCE_ID);
            return;
        }
        boolean z = false;
        String str = (String) arrayList.get(0);
        if (str.length() == 0) {
            initializationCompleteCallback.onInitializationFailed(ERROR_MSG_MISSING_SOURCE_ID);
            return;
        }
        if (arrayList.size() > 1) {
            arrayList.toString();
        }
        int tagForChildDirectedTreatment = MobileAds.getRequestConfiguration().getTagForChildDirectedTreatment();
        int tagForUnderAgeOfConsent = MobileAds.getRequestConfiguration().getTagForUnderAgeOfConsent();
        if (jna.b0() && MobileAds.getRequestConfiguration().getAgeRestrictedTreatment() == AgeRestrictedTreatment.CHILD) {
            z = true;
        }
        if (tagForChildDirectedTreatment == 1 || tagForUnderAgeOfConsent == 1 || z) {
            BidMachine.setCoppa(Boolean.TRUE);
        } else if (tagForChildDirectedTreatment == 0 || tagForUnderAgeOfConsent == 0) {
            BidMachine.setCoppa(Boolean.FALSE);
        }
        BidMachine.initialize(context, str, new InitializationCallback() { // from class: gk0
            @Override // io.bidmachine.InitializationCallback
            public final void onInitialized() {
                hk0 hk0Var = BidMachineMediationAdapter.Companion;
                initializationCompleteCallback.onInitializationSucceeded();
            }
        });
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadBannerAd(@NotNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NotNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> callback) {
        mediationBannerAdConfiguration.getClass();
        callback.getClass();
        Object objA = bk0.a(mediationBannerAdConfiguration, callback, false, this.a);
        if (Result.m813isSuccessimpl(objA)) {
            setBannerAd((ck0) objA);
            BannerView bannerView = new BannerView(mediationBannerAdConfiguration.getContext());
            ck0 bannerAd = getBannerAd();
            Context context = mediationBannerAdConfiguration.getContext();
            context.getClass();
            bannerAd.getClass();
            AdRequest adRequestBuild = ((lc0) bannerAd.e.setListener(bannerAd)).build();
            adRequestBuild.getClass();
            bannerAd.f = bannerView;
            bannerView.setListener(bannerAd);
            ((nc0) adRequestBuild).request(context);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadInterstitialAd(@NotNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NotNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> callback) {
        mediationInterstitialAdConfiguration.getClass();
        callback.getClass();
        String bidResponse = mediationInterstitialAdConfiguration.getBidResponse();
        bidResponse.getClass();
        String watermark = mediationInterstitialAdConfiguration.getWatermark();
        watermark.getClass();
        AdPlacementConfig adPlacementConfigBuild = AdPlacementConfig.Companion.interstitialBuilder$default(AdPlacementConfig.INSTANCE, null, 1, null).withPlacementId(mediationInterstitialAdConfiguration.getServerParameters().getString("placement_id")).build();
        px8 px8Var = Result.Companion;
        Object objM806constructorimpl = Result.m806constructorimpl(new fk0(callback, bidResponse, watermark, adPlacementConfigBuild));
        if (Result.m813isSuccessimpl(objM806constructorimpl)) {
            this.b = (fk0) objM806constructorimpl;
            z45 z45Var = new z45(mediationInterstitialAdConfiguration.getContext());
            fk0 fk0Var = this.b;
            if (fk0Var == null) {
                Intrinsics.h("interstitialAd");
                throw null;
            }
            Context context = mediationInterstitialAdConfiguration.getContext();
            context.getClass();
            ReturnType returntypeBuild = ((e55) fk0Var.d.setListener(fk0Var)).build();
            returntypeBuild.getClass();
            fk0Var.e = z45Var;
            ((f55) returntypeBuild).request(context);
        }
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadNativeAdMapper(@NotNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NotNull MediationAdLoadCallback<NativeAdMapper, MediationNativeAdCallback> callback) {
        mediationNativeAdConfiguration.getClass();
        callback.getClass();
        Context context = mediationNativeAdConfiguration.getContext();
        context.getClass();
        String bidResponse = mediationNativeAdConfiguration.getBidResponse();
        bidResponse.getClass();
        String watermark = mediationNativeAdConfiguration.getWatermark();
        watermark.getClass();
        AdPlacementConfig adPlacementConfigBuild = AdPlacementConfig.Companion.nativeBuilder$default(AdPlacementConfig.INSTANCE, null, 1, null).withPlacementId(mediationNativeAdConfiguration.getServerParameters().getString("placement_id")).build();
        px8 px8Var = Result.Companion;
        Object objM806constructorimpl = Result.m806constructorimpl(new kk0(context, callback, bidResponse, watermark, adPlacementConfigBuild));
        if (Result.m813isSuccessimpl(objM806constructorimpl)) {
            this.d = (kk0) objM806constructorimpl;
            xu6 xu6Var = new xu6(mediationNativeAdConfiguration.getContext());
            kk0 kk0Var = this.d;
            if (kk0Var == null) {
                Intrinsics.h("nativeAd");
                throw null;
            }
            AdRequest adRequestBuild = ((cx6) kk0Var.f.setListener(kk0Var)).build();
            adRequestBuild.getClass();
            kk0Var.g = xu6Var;
            xu6Var.setListener(kk0Var);
            ((ex6) adRequestBuild).request(kk0Var.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadRewardedAd(@NotNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NotNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> callback) {
        mediationRewardedAdConfiguration.getClass();
        callback.getClass();
        String bidResponse = mediationRewardedAdConfiguration.getBidResponse();
        bidResponse.getClass();
        String watermark = mediationRewardedAdConfiguration.getWatermark();
        watermark.getClass();
        AdPlacementConfig adPlacementConfigBuild = AdPlacementConfig.Companion.rewardedBuilder$default(AdPlacementConfig.INSTANCE, null, 1, null).withPlacementId(mediationRewardedAdConfiguration.getServerParameters().getString("placement_id")).build();
        px8 px8Var = Result.Companion;
        Object objM806constructorimpl = Result.m806constructorimpl(new lk0(callback, bidResponse, watermark, adPlacementConfigBuild));
        if (Result.m813isSuccessimpl(objM806constructorimpl)) {
            this.c = (lk0) objM806constructorimpl;
            az8 az8Var = new az8(mediationRewardedAdConfiguration.getContext());
            lk0 lk0Var = this.c;
            if (lk0Var == null) {
                Intrinsics.h("rewardedAd");
                throw null;
            }
            Context context = mediationRewardedAdConfiguration.getContext();
            context.getClass();
            ReturnType returntypeBuild = ((dz8) lk0Var.d.setListener(lk0Var)).build();
            returntypeBuild.getClass();
            lk0Var.e = az8Var;
            ((ez8) returntypeBuild).request(context);
        }
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbBannerAd(@NotNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NotNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> callback) {
        mediationBannerAdConfiguration.getClass();
        callback.getClass();
        Object objA = bk0.a(mediationBannerAdConfiguration, callback, true, this.a);
        if (Result.m813isSuccessimpl(objA)) {
            setBannerAd((ck0) objA);
            BannerView bannerView = new BannerView(mediationBannerAdConfiguration.getContext());
            ck0 bannerAd = getBannerAd();
            Context context = mediationBannerAdConfiguration.getContext();
            context.getClass();
            bannerAd.getClass();
            AdRequest adRequestBuild = ((lc0) ((lc0) bannerAd.e.setBidPayload(bannerAd.b)).setListener(bannerAd)).build();
            adRequestBuild.getClass();
            bannerAd.f = bannerView;
            bannerView.setListener(bannerAd);
            ((nc0) adRequestBuild).request(context);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbInterstitialAd(@NotNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NotNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> callback) {
        mediationInterstitialAdConfiguration.getClass();
        callback.getClass();
        String bidResponse = mediationInterstitialAdConfiguration.getBidResponse();
        bidResponse.getClass();
        String watermark = mediationInterstitialAdConfiguration.getWatermark();
        watermark.getClass();
        AdPlacementConfig adPlacementConfigBuild = AdPlacementConfig.Companion.interstitialBuilder$default(AdPlacementConfig.INSTANCE, null, 1, null).withPlacementId(mediationInterstitialAdConfiguration.getServerParameters().getString("placement_id")).build();
        px8 px8Var = Result.Companion;
        Object objM806constructorimpl = Result.m806constructorimpl(new fk0(callback, bidResponse, watermark, adPlacementConfigBuild));
        if (Result.m813isSuccessimpl(objM806constructorimpl)) {
            this.b = (fk0) objM806constructorimpl;
            z45 z45Var = new z45(mediationInterstitialAdConfiguration.getContext());
            fk0 fk0Var = this.b;
            if (fk0Var == null) {
                Intrinsics.h("interstitialAd");
                throw null;
            }
            Context context = mediationInterstitialAdConfiguration.getContext();
            context.getClass();
            ReturnType returntypeBuild = ((e55) ((e55) fk0Var.d.setBidPayload(fk0Var.b)).setListener(fk0Var)).build();
            returntypeBuild.getClass();
            fk0Var.e = z45Var;
            ((f55) returntypeBuild).request(context);
        }
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbNativeAdMapper(@NotNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NotNull MediationAdLoadCallback<NativeAdMapper, MediationNativeAdCallback> callback) {
        mediationNativeAdConfiguration.getClass();
        callback.getClass();
        Context context = mediationNativeAdConfiguration.getContext();
        context.getClass();
        String bidResponse = mediationNativeAdConfiguration.getBidResponse();
        bidResponse.getClass();
        String watermark = mediationNativeAdConfiguration.getWatermark();
        watermark.getClass();
        AdPlacementConfig adPlacementConfigBuild = AdPlacementConfig.Companion.nativeBuilder$default(AdPlacementConfig.INSTANCE, null, 1, null).withPlacementId(mediationNativeAdConfiguration.getServerParameters().getString("placement_id")).build();
        px8 px8Var = Result.Companion;
        Object objM806constructorimpl = Result.m806constructorimpl(new kk0(context, callback, bidResponse, watermark, adPlacementConfigBuild));
        if (Result.m813isSuccessimpl(objM806constructorimpl)) {
            this.d = (kk0) objM806constructorimpl;
            xu6 xu6Var = new xu6(mediationNativeAdConfiguration.getContext());
            kk0 kk0Var = this.d;
            if (kk0Var == null) {
                Intrinsics.h("nativeAd");
                throw null;
            }
            AdRequest adRequestBuild = ((cx6) ((cx6) kk0Var.f.setBidPayload(kk0Var.c)).setListener(kk0Var)).build();
            adRequestBuild.getClass();
            kk0Var.g = xu6Var;
            xu6Var.setListener(kk0Var);
            ((ex6) adRequestBuild).request(kk0Var.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbRewardedAd(@NotNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NotNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> callback) {
        mediationRewardedAdConfiguration.getClass();
        callback.getClass();
        String bidResponse = mediationRewardedAdConfiguration.getBidResponse();
        bidResponse.getClass();
        String watermark = mediationRewardedAdConfiguration.getWatermark();
        watermark.getClass();
        AdPlacementConfig adPlacementConfigBuild = AdPlacementConfig.Companion.rewardedBuilder$default(AdPlacementConfig.INSTANCE, null, 1, null).withPlacementId(mediationRewardedAdConfiguration.getServerParameters().getString("placement_id")).build();
        px8 px8Var = Result.Companion;
        Object objM806constructorimpl = Result.m806constructorimpl(new lk0(callback, bidResponse, watermark, adPlacementConfigBuild));
        if (Result.m813isSuccessimpl(objM806constructorimpl)) {
            this.c = (lk0) objM806constructorimpl;
            az8 az8Var = new az8(mediationRewardedAdConfiguration.getContext());
            lk0 lk0Var = this.c;
            if (lk0Var == null) {
                Intrinsics.h("rewardedAd");
                throw null;
            }
            Context context = mediationRewardedAdConfiguration.getContext();
            context.getClass();
            ReturnType returntypeBuild = ((dz8) ((dz8) lk0Var.d.setBidPayload(lk0Var.b)).setListener(lk0Var)).build();
            returntypeBuild.getClass();
            lk0Var.e = az8Var;
            ((ez8) returntypeBuild).request(context);
        }
    }

    public final void setBannerAd(@NotNull ck0 ck0Var) {
        ck0Var.getClass();
        this.bannerAd = ck0Var;
    }

    public BidMachineMediationAdapter() {
        this(null, 1, null);
    }

    public BidMachineMediationAdapter(@NotNull lg6 lg6Var) {
        lg6Var.getClass();
        this.a = lg6Var;
    }
}
