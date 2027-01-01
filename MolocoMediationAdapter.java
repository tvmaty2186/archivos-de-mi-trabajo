package com.google.ads.mediation.moloco;

import android.content.Context;
import android.os.Bundle;
import com.applovin.mediation.adapters.moloco.BuildConfig;
import com.google.ads.mediation.moloco.MolocoMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AgeRestrictedTreatment;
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
import com.moloco.sdk.publisher.BannerAdSize;
import com.moloco.sdk.publisher.Initialization;
import com.moloco.sdk.publisher.InterstitialAd;
import com.moloco.sdk.publisher.MediationInfo;
import com.moloco.sdk.publisher.Moloco;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.MolocoBidTokenListener;
import com.moloco.sdk.publisher.MolocoInitStatus;
import com.moloco.sdk.publisher.MolocoInitializationListener;
import com.moloco.sdk.publisher.NativeAd;
import com.moloco.sdk.publisher.RewardedInterstitialAd;
import com.moloco.sdk.publisher.init.MolocoInitParams;
import com.moloco.sdk.publisher.privacy.MolocoPrivacy;
import defpackage.jm6;
import defpackage.km6;
import defpackage.lm6;
import defpackage.px8;
import defpackage.rm6;
import defpackage.vm6;
import defpackage.wm6;
import defpackage.wq8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 12\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00182\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010#\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u001aH\u0016¢\u0006\u0004\b#\u0010$J+\u0010)\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0\u001aH\u0016¢\u0006\u0004\b)\u0010*J+\u0010/\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020+2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.0\u001aH\u0016¢\u0006\u0004\b/\u00100¨\u00063"}, d2 = {"Lcom/google/ads/mediation/moloco/MolocoMediationAdapter;", "Lcom/google/android/gms/ads/mediation/rtb/RtbAdapter;", "<init>", "()V", "Lcom/google/android/gms/ads/VersionInfo;", "getSDKVersionInfo", "()Lcom/google/android/gms/ads/VersionInfo;", "getVersionInfo", "Landroid/content/Context;", "context", "Lcom/google/android/gms/ads/mediation/InitializationCompleteCallback;", "initializationCompleteCallback", "", "Lcom/google/android/gms/ads/mediation/MediationConfiguration;", "mediationConfigurations", "", "initialize", "(Landroid/content/Context;Lcom/google/android/gms/ads/mediation/InitializationCompleteCallback;Ljava/util/List;)V", "Lcom/google/android/gms/ads/mediation/rtb/RtbSignalData;", "signalData", "Lcom/google/android/gms/ads/mediation/rtb/SignalCallbacks;", "callback", "collectSignals", "(Lcom/google/android/gms/ads/mediation/rtb/RtbSignalData;Lcom/google/android/gms/ads/mediation/rtb/SignalCallbacks;)V", "Lcom/google/android/gms/ads/mediation/MediationBannerAdConfiguration;", "mediationBannerAdConfiguration", "Lcom/google/android/gms/ads/mediation/MediationAdLoadCallback;", "Lcom/google/android/gms/ads/mediation/MediationBannerAd;", "Lcom/google/android/gms/ads/mediation/MediationBannerAdCallback;", "loadRtbBannerAd", "(Lcom/google/android/gms/ads/mediation/MediationBannerAdConfiguration;Lcom/google/android/gms/ads/mediation/MediationAdLoadCallback;)V", "Lcom/google/android/gms/ads/mediation/MediationInterstitialAdConfiguration;", "mediationInterstitialAdConfiguration", "Lcom/google/android/gms/ads/mediation/MediationInterstitialAd;", "Lcom/google/android/gms/ads/mediation/MediationInterstitialAdCallback;", "loadRtbInterstitialAd", "(Lcom/google/android/gms/ads/mediation/MediationInterstitialAdConfiguration;Lcom/google/android/gms/ads/mediation/MediationAdLoadCallback;)V", "Lcom/google/android/gms/ads/mediation/MediationRewardedAdConfiguration;", "mediationRewardedAdConfiguration", "Lcom/google/android/gms/ads/mediation/MediationRewardedAd;", "Lcom/google/android/gms/ads/mediation/MediationRewardedAdCallback;", "loadRtbRewardedAd", "(Lcom/google/android/gms/ads/mediation/MediationRewardedAdConfiguration;Lcom/google/android/gms/ads/mediation/MediationAdLoadCallback;)V", "Lcom/google/android/gms/ads/mediation/MediationNativeAdConfiguration;", "mediationNativeAdConfiguration", "Lcom/google/android/gms/ads/mediation/NativeAdMapper;", "Lcom/google/android/gms/ads/mediation/MediationNativeAdCallback;", "loadRtbNativeAdMapper", "(Lcom/google/android/gms/ads/mediation/MediationNativeAdConfiguration;Lcom/google/android/gms/ads/mediation/MediationAdLoadCallback;)V", "Companion", "rm6", "moloco_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MolocoMediationAdapter extends RtbAdapter {

    @NotNull
    public static final String ADAPTER_ERROR_DOMAIN = "com.google.ads.mediation.moloco";

    @NotNull
    public static final rm6 Companion = new rm6();
    public static final int ERROR_CODE_AD_IS_NULL = 103;
    public static final int ERROR_CODE_MISSING_AD_UNIT = 102;
    public static final int ERROR_CODE_MISSING_APP_KEY = 101;

    @NotNull
    public static final String ERROR_MSG_AD_IS_NULL = "Moloco ad object returned was null.";

    @NotNull
    public static final String ERROR_MSG_MISSING_AD_UNIT = "Missing or invalid Ad Unit configured for this ad source instance in the AdMob or Ad Manager UI.";

    @NotNull
    public static final String ERROR_MSG_MISSING_APP_KEY = "Missing or invalid App Key configured for this ad source instance in the AdMob or Ad Manager UI.";

    @NotNull
    public static final String KEY_AD_UNIT_ID = "ad_unit_id";

    @NotNull
    public static final String KEY_APP_KEY = "app_key";

    @NotNull
    public static final String MEDIATION_PLATFORM_NAME = "AdMob";

    @NotNull
    public static final String SDK_ERROR_DOMAIN = "com.moloco.sdk";

    static {
        wq8.a(MolocoMediationAdapter.class).getSimpleName();
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void collectSignals(@NotNull RtbSignalData signalData, @NotNull final SignalCallbacks callback) {
        signalData.getClass();
        callback.getClass();
        MediationInfo mediationInfo = new MediationInfo(MEDIATION_PLATFORM_NAME);
        Context context = signalData.getContext();
        context.getClass();
        Moloco.getBidToken(mediationInfo, context, new MolocoBidTokenListener() { // from class: mm6
            @Override // com.moloco.sdk.publisher.MolocoBidTokenListener
            public final void onBidTokenResult(String str, MolocoAdError.ErrorType errorType) {
                rm6 rm6Var = MolocoMediationAdapter.Companion;
                str.getClass();
                SignalCallbacks signalCallbacks = callback;
                if (errorType != null) {
                    signalCallbacks.onFailure(new AdError(errorType.getErrorCode(), errorType.getDescription(), "com.moloco.sdk"));
                } else {
                    signalCallbacks.onSuccess(str);
                }
            }
        });
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    @NotNull
    public VersionInfo getSDKVersionInfo() {
        return new VersionInfo(4, 11, 1);
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    @NotNull
    public VersionInfo getVersionInfo() {
        Collection collectionL0;
        List<String> listSplit = new Regex("\\.").split(BuildConfig.VERSION_NAME, 0);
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
            String.format("Unexpected adapter version format: %s. Returning 0.0.0 for adapter version.", Arrays.copyOf(new Object[]{BuildConfig.VERSION_NAME}, 1));
            return new VersionInfo(0, 0, 0);
        }
        return new VersionInfo(Integer.parseInt(strArr[0]), Integer.parseInt(strArr[1]), Integer.parseInt(strArr[3]) + (Integer.parseInt(strArr[2]) * 100));
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void initialize(@NotNull Context context, @NotNull final InitializationCompleteCallback initializationCompleteCallback, @NotNull List<? extends MediationConfiguration> mediationConfigurations) {
        context.getClass();
        initializationCompleteCallback.getClass();
        mediationConfigurations.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = mediationConfigurations.iterator();
        while (it.hasNext()) {
            String string = ((MediationConfiguration) it.next()).getServerParameters().getString("app_key");
            if (string == null || string.length() == 0) {
                string = null;
            }
            if (string != null) {
                arrayList.add(string);
            }
        }
        if (arrayList.isEmpty()) {
            initializationCompleteCallback.onInitializationFailed(ERROR_MSG_MISSING_APP_KEY);
            return;
        }
        String str = (String) arrayList.get(0);
        if (arrayList.size() > 1) {
            arrayList.toString();
        }
        MediationInfo mediationInfo = new MediationInfo(MEDIATION_PLATFORM_NAME);
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        Moloco.initialize(new MolocoInitParams(applicationContext, str, mediationInfo), new MolocoInitializationListener(this) { // from class: om6
            @Override // com.moloco.sdk.publisher.MolocoInitializationListener
            public final void onMolocoInitializationStatus(MolocoInitStatus molocoInitStatus) {
                rm6 rm6Var = MolocoMediationAdapter.Companion;
                molocoInitStatus.getClass();
                Initialization initialization = molocoInitStatus.getInitialization();
                Initialization initialization2 = Initialization.SUCCESS;
                InitializationCompleteCallback initializationCompleteCallback2 = initializationCompleteCallback;
                if (initialization == initialization2) {
                    boolean z = MobileAds.getRequestConfiguration().getTagForChildDirectedTreatment() == 1 || MobileAds.getRequestConfiguration().getTagForUnderAgeOfConsent() == 1 || (jna.b0() && MobileAds.getRequestConfiguration().getAgeRestrictedTreatment() == AgeRestrictedTreatment.CHILD);
                    MolocoPrivacy molocoPrivacy = MolocoPrivacy.INSTANCE;
                    MolocoPrivacy.setPrivacy(new MolocoPrivacy.PrivacySettings(molocoPrivacy.getPrivacySettings().getIsUserConsent(), Boolean.valueOf(z), molocoPrivacy.getPrivacySettings().getIsDoNotSell()));
                    initializationCompleteCallback2.onInitializationSucceeded();
                    return;
                }
                initializationCompleteCallback2.onInitializationFailed("Moloco SDK failed to initialize: " + molocoInitStatus.getDescription() + ".");
            }
        });
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbBannerAd(@NotNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NotNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> callback) {
        Object objM806constructorimpl;
        BannerAdSize anchoredAdaptive;
        mediationBannerAdConfiguration.getClass();
        callback.getClass();
        Bundle serverParameters = mediationBannerAdConfiguration.getServerParameters();
        serverParameters.getClass();
        AdSize adSize = mediationBannerAdConfiguration.getAdSize();
        adSize.getClass();
        String string = serverParameters.getString("ad_unit_id");
        if (string == null || string.length() == 0) {
            AdError adError = new AdError(102, ERROR_MSG_MISSING_AD_UNIT, ADAPTER_ERROR_DOMAIN);
            callback.onFailure(adError);
            px8 px8Var = Result.Companion;
            objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(new NoSuchElementException(adError.getMessage())));
        } else {
            String bidResponse = mediationBannerAdConfiguration.getBidResponse();
            bidResponse.getClass();
            String watermark = mediationBannerAdConfiguration.getWatermark();
            watermark.getClass();
            objM806constructorimpl = Result.m806constructorimpl(new km6(callback, adSize, string, bidResponse, watermark));
        }
        if (Result.m813isSuccessimpl(objM806constructorimpl)) {
            km6 km6Var = (km6) objM806constructorimpl;
            if (km6Var == null) {
                Intrinsics.h("bannerAd");
                throw null;
            }
            Context context = mediationBannerAdConfiguration.getContext();
            context.getClass();
            jm6 jm6Var = new jm6(km6Var);
            MediationInfo mediationInfo = new MediationInfo(MEDIATION_PLATFORM_NAME);
            String str = km6Var.c;
            AdSize adSize2 = km6Var.b;
            adSize2.getClass();
            if (adSize2.getHeight() == 0) {
                anchoredAdaptive = new BannerAdSize.InlineAdaptive(Integer.valueOf(adSize2.getWidth()));
            } else if (adSize2.equals(AdSize.BANNER)) {
                anchoredAdaptive = BannerAdSize.Standard.INSTANCE;
            } else if (adSize2.equals(AdSize.MEDIUM_RECTANGLE)) {
                anchoredAdaptive = BannerAdSize.MREC.INSTANCE;
            } else if (adSize2.equals(AdSize.LEADERBOARD)) {
                anchoredAdaptive = BannerAdSize.Tablet.INSTANCE;
            } else {
                try {
                    anchoredAdaptive = (adSize2.getHeight() == AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(context, adSize2.getWidth()).getHeight() || adSize2.getHeight() == AdSize.getPortraitAnchoredAdaptiveBannerAdSize(context, adSize2.getWidth()).getHeight() || adSize2.getHeight() == AdSize.getLandscapeAnchoredAdaptiveBannerAdSize(context, adSize2.getWidth()).getHeight()) ? new BannerAdSize.AnchoredAdaptive(Integer.valueOf(adSize2.getWidth())) : new BannerAdSize.InlineAdaptive(Integer.valueOf(adSize2.getWidth()));
                } catch (Exception unused) {
                }
            }
            Moloco.createMolocoBanner(mediationInfo, str, anchoredAdaptive, km6Var.e, jm6Var);
        }
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbInterstitialAd(@NotNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NotNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> callback) {
        Object objM806constructorimpl;
        mediationInterstitialAdConfiguration.getClass();
        callback.getClass();
        Bundle serverParameters = mediationInterstitialAdConfiguration.getServerParameters();
        serverParameters.getClass();
        String string = serverParameters.getString("ad_unit_id");
        if (string == null || string.length() == 0) {
            AdError adError = new AdError(102, ERROR_MSG_MISSING_AD_UNIT, ADAPTER_ERROR_DOMAIN);
            callback.onFailure(adError);
            px8 px8Var = Result.Companion;
            objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(new NoSuchElementException(adError.getMessage())));
        } else {
            String bidResponse = mediationInterstitialAdConfiguration.getBidResponse();
            bidResponse.getClass();
            String watermark = mediationInterstitialAdConfiguration.getWatermark();
            watermark.getClass();
            objM806constructorimpl = Result.m806constructorimpl(new lm6(callback, string, bidResponse, watermark));
        }
        if (Result.m813isSuccessimpl(objM806constructorimpl)) {
            final lm6 lm6Var = (lm6) objM806constructorimpl;
            if (lm6Var != null) {
                Moloco.createInterstitial(new MediationInfo(MEDIATION_PLATFORM_NAME), lm6Var.b, lm6Var.d, new Function2<InterstitialAd, MolocoAdError.AdCreateError, Unit>() { // from class: com.google.ads.mediation.moloco.MolocoInterstitialAd$loadAd$1
                    {
                        super(2);
                    }

                    public final void invoke(InterstitialAd interstitialAd, MolocoAdError.AdCreateError adCreateError) {
                        if (adCreateError != null) {
                            lm6Var.a.onFailure(new AdError(adCreateError.getErrorCode(), adCreateError.getDescription(), "com.moloco.sdk"));
                        } else if (interstitialAd == null) {
                            lm6Var.a.onFailure(new AdError(103, MolocoMediationAdapter.ERROR_MSG_AD_IS_NULL, MolocoMediationAdapter.ADAPTER_ERROR_DOMAIN));
                        } else {
                            lm6 lm6Var2 = lm6Var;
                            lm6Var2.e = interstitialAd;
                            interstitialAd.load(lm6Var2.c, lm6Var2);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterstitialAd) obj, (MolocoAdError.AdCreateError) obj2);
                        return Unit.a;
                    }
                });
            } else {
                Intrinsics.h("interstitialAd");
                throw null;
            }
        }
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbNativeAdMapper(@NotNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NotNull MediationAdLoadCallback<NativeAdMapper, MediationNativeAdCallback> callback) {
        Object objM806constructorimpl;
        mediationNativeAdConfiguration.getClass();
        callback.getClass();
        Bundle serverParameters = mediationNativeAdConfiguration.getServerParameters();
        serverParameters.getClass();
        String string = serverParameters.getString("ad_unit_id");
        if (string == null || string.length() == 0) {
            AdError adError = new AdError(102, ERROR_MSG_MISSING_AD_UNIT, ADAPTER_ERROR_DOMAIN);
            callback.onFailure(adError);
            px8 px8Var = Result.Companion;
            objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(new NoSuchElementException(adError.getMessage())));
        } else {
            String bidResponse = mediationNativeAdConfiguration.getBidResponse();
            bidResponse.getClass();
            String watermark = mediationNativeAdConfiguration.getWatermark();
            watermark.getClass();
            px8 px8Var2 = Result.Companion;
            objM806constructorimpl = Result.m806constructorimpl(new vm6(callback, string, bidResponse, watermark));
        }
        if (Result.m813isSuccessimpl(objM806constructorimpl)) {
            final vm6 vm6Var = (vm6) objM806constructorimpl;
            if (vm6Var != null) {
                Moloco.createNativeAd(new MediationInfo(MEDIATION_PLATFORM_NAME), vm6Var.a, vm6Var.c, new Function2<NativeAd, MolocoAdError.AdCreateError, Unit>() { // from class: com.google.ads.mediation.moloco.MolocoNativeAd$loadAd$1
                    {
                        super(2);
                    }

                    public final void invoke(NativeAd nativeAd, MolocoAdError.AdCreateError adCreateError) {
                        if (nativeAd == null) {
                            vm6Var.d.onFailure(adCreateError != null ? new AdError(adCreateError.getErrorCode(), adCreateError.getDescription(), "com.moloco.sdk") : new AdError(103, MolocoMediationAdapter.ERROR_MSG_AD_IS_NULL, MolocoMediationAdapter.ADAPTER_ERROR_DOMAIN));
                            return;
                        }
                        vm6 vm6Var2 = vm6Var;
                        vm6Var2.e = nativeAd;
                        nativeAd.load(vm6Var2.b, vm6Var2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((NativeAd) obj, (MolocoAdError.AdCreateError) obj2);
                        return Unit.a;
                    }
                });
            } else {
                Intrinsics.h("nativeAd");
                throw null;
            }
        }
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbRewardedAd(@NotNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NotNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> callback) {
        Object objM806constructorimpl;
        mediationRewardedAdConfiguration.getClass();
        callback.getClass();
        Bundle serverParameters = mediationRewardedAdConfiguration.getServerParameters();
        serverParameters.getClass();
        String string = serverParameters.getString("ad_unit_id");
        if (string == null || string.length() == 0) {
            AdError adError = new AdError(102, ERROR_MSG_MISSING_AD_UNIT, ADAPTER_ERROR_DOMAIN);
            callback.onFailure(adError);
            px8 px8Var = Result.Companion;
            objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(new NoSuchElementException(adError.getMessage())));
        } else {
            String bidResponse = mediationRewardedAdConfiguration.getBidResponse();
            bidResponse.getClass();
            String watermark = mediationRewardedAdConfiguration.getWatermark();
            watermark.getClass();
            objM806constructorimpl = Result.m806constructorimpl(new wm6(callback, string, bidResponse, watermark));
        }
        if (Result.m813isSuccessimpl(objM806constructorimpl)) {
            final wm6 wm6Var = (wm6) objM806constructorimpl;
            if (wm6Var != null) {
                Moloco.createRewardedInterstitial(new MediationInfo(MEDIATION_PLATFORM_NAME), wm6Var.b, wm6Var.d, new Function2<RewardedInterstitialAd, MolocoAdError.AdCreateError, Unit>() { // from class: com.google.ads.mediation.moloco.MolocoRewardedAd$loadAd$1
                    {
                        super(2);
                    }

                    public final void invoke(RewardedInterstitialAd rewardedInterstitialAd, MolocoAdError.AdCreateError adCreateError) {
                        if (adCreateError != null) {
                            wm6Var.a.onFailure(new AdError(adCreateError.getErrorCode(), adCreateError.getDescription(), "com.moloco.sdk"));
                        } else if (rewardedInterstitialAd == null) {
                            wm6Var.a.onFailure(new AdError(103, MolocoMediationAdapter.ERROR_MSG_AD_IS_NULL, MolocoMediationAdapter.ADAPTER_ERROR_DOMAIN));
                        } else {
                            wm6 wm6Var2 = wm6Var;
                            wm6Var2.e = rewardedInterstitialAd;
                            rewardedInterstitialAd.load(wm6Var2.c, wm6Var2);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((RewardedInterstitialAd) obj, (MolocoAdError.AdCreateError) obj2);
                        return Unit.a;
                    }
                });
            } else {
                Intrinsics.h("rewardedAd");
                throw null;
            }
        }
    }
}
