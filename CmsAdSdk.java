package com.cms.ad.sdk.api;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.cms.ad.sdk.BuildConfig;
import com.cms.ad.sdk.api.interstitial.InterstitialAd;
import com.cms.ad.sdk.api.nativeAd.NativeAd;
import com.cms.ad.sdk.api.reward.RewardAd;
import com.cms.ad.sdk.api.splash.SplashAd;
import com.cms.ad.sdk.api.ump.UmpManager;
import com.cms.ad.sdk.core.AdLoadInfo;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.core.BookPackageContextManager;
import com.cms.ad.sdk.core.LoadInfoCallback;
import com.cms.ad.sdk.lifecycle.AppLifecycleMonitor;
import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import com.cms.ad.sdk.strategy.AdStrategy;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.m55;
import defpackage.yz0;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.b;
import kotlin.collections.EmptyList;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cms/ad/sdk/api/CmsAdSdk;", "", "<init>", "()V", "Companion", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CmsAdSdk {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String TAG = Logger.TAG;

    private CmsAdSdk() {
    }

    @Nullable
    public static final Object call(int i2, @Nullable Object obj) {
        return INSTANCE.call(i2, obj);
    }

    public static final void configUpdate(@Nullable ConfigUpdateListener configUpdateListener) {
        INSTANCE.configUpdate(configUpdateListener);
    }

    @NotNull
    public static final String getConfigJson() {
        return INSTANCE.getConfigJson();
    }

    @Nullable
    public static final Object getInterstitialInstance(@NotNull String str, @NotNull Continuation<? super InterstitialAd> continuation) {
        return INSTANCE.getInterstitialInstance(str, continuation);
    }

    @Nullable
    public static final Object getNativeInstance(@NotNull String str, @NotNull Continuation<? super NativeAd> continuation) {
        return INSTANCE.getNativeInstance(str, continuation);
    }

    @Nullable
    public static final Object getRewardInstance(@NotNull String str, @NotNull Continuation<? super RewardAd> continuation) {
        return INSTANCE.getRewardInstance(str, continuation);
    }

    @Nullable
    public static final Const.ChannelType getSdkChannel() {
        return INSTANCE.getSdkChannel();
    }

    @NotNull
    public static final String getSdkVersion() {
        return INSTANCE.getSdkVersion();
    }

    @Nullable
    public static final Object getSplashInstance(@NotNull String str, @NotNull Continuation<? super SplashAd> continuation) {
        return INSTANCE.getSplashInstance(str, continuation);
    }

    @NotNull
    public static final String getStrategy(@NotNull String str) {
        return INSTANCE.getStrategy(str);
    }

    @Nullable
    public static final UserInfo getUserInfo() {
        return INSTANCE.getUserInfo();
    }

    public static final boolean hasBookPackageInfo(@NotNull String str) {
        return INSTANCE.hasBookPackageInfo(str);
    }

    public static final void init(@NotNull Context context, @NotNull CmsSdkConfig cmsSdkConfig, @Nullable InitCallback initCallback) {
        INSTANCE.init(context, cmsSdkConfig, initCallback);
    }

    public static final boolean isInit() {
        return INSTANCE.isInit();
    }

    public static final void loadAdsByAdType(@NotNull Const.AdType adType) {
        INSTANCE.loadAdsByAdType(adType);
    }

    public static final void loadAdsByAdTypes(@NotNull Collection<? extends Const.AdType> collection) {
        INSTANCE.loadAdsByAdTypes(collection);
    }

    public static final void loadAdsBySubDisplayPointId(@NotNull String str) {
        INSTANCE.loadAdsBySubDisplayPointId(str);
    }

    public static final void loadAdsBySubDisplayPointIds(@NotNull Collection<String> collection) {
        INSTANCE.loadAdsBySubDisplayPointIds(collection);
    }

    public static final void openUmpTest(@NotNull Context context, @NotNull String str) {
        INSTANCE.openUmpTest(context, str);
    }

    public static final void registerLoadInfo(@NotNull List<String> list, @NotNull LoadInfoCallback loadInfoCallback) {
        INSTANCE.registerLoadInfo(list, loadInfoCallback);
    }

    public static final void showAdPage(@NotNull String str) {
        INSTANCE.showAdPage(str);
    }

    public static final void showChannelTestPage(@NotNull Context context) {
        INSTANCE.showChannelTestPage(context);
    }

    public static final void showUmpPrivacyOptionsForm(@NotNull Activity activity) {
        INSTANCE.showUmpPrivacyOptionsForm(activity);
    }

    public static final void umpCheck(@Nullable Activity activity, @NotNull UmpCallback umpCallback) {
        INSTANCE.umpCheck(activity, umpCallback);
    }

    public static final void umpRest(@NotNull Context context) {
        INSTANCE.umpRest(context);
    }

    public static final void updateBookPackageInfo(@NotNull String str, @NotNull List<Long> list) {
        INSTANCE.updateBookPackageInfo(str, list);
    }

    public static final void updateDeviceInfo(@NotNull String str) throws JSONException {
        INSTANCE.updateDeviceInfo(str);
    }

    public static final void updateLanguage(@NotNull String str) {
        INSTANCE.updateLanguage(str);
    }

    public static final void updateUserInfo(@NotNull UserInfo userInfo) {
        INSTANCE.updateUserInfo(userInfo);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0016\u0010\u0013\u001a\u00020\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015H\u0007J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0005H\u0007J\u0016\u0010\u0018\u001a\u00020\t2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015H\u0007J\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0017\u001a\u00020\u0005H\u0087@¢\u0006\u0002\u0010\u001cJ\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0017\u001a\u00020\u0005H\u0087@¢\u0006\u0002\u0010\u001cJ\u0018\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010\u0017\u001a\u00020\u0005H\u0087@¢\u0006\u0002\u0010\u001cJ\u001e\u0010\u001f\u001a\u0004\u0018\u00010 2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050!H\u0087@¢\u0006\u0002\u0010\"J\u0018\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010\u0017\u001a\u00020\u0005H\u0087@¢\u0006\u0002\u0010\u001cJ\u0010\u0010%\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u001e\u0010&\u001a\u0004\u0018\u00010\u00012\u0006\u0010'\u001a\u00020(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0001H\u0007J\u0014\u0010*\u001a\u00020\t2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,H\u0007J\b\u0010-\u001a\u00020\u0005H\u0007J\b\u0010.\u001a\u00020\u0005H\u0007J\u0010\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u000201H\u0007J\n\u00102\u001a\u0004\u0018\u000101H\u0007J\u0010\u00103\u001a\u00020\t2\u0006\u00104\u001a\u00020\u0005H\u0007J\u0010\u00105\u001a\u00020\t2\u0006\u00106\u001a\u00020\u0005H\u0007J\u0010\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u0005H\u0007J\u001e\u0010:\u001a\u00020\t2\u0006\u00109\u001a\u00020\u00052\f\u0010;\u001a\b\u0012\u0004\u0012\u00020<0!H\u0007J\u0010\u0010=\u001a\u00020\t2\u0006\u0010>\u001a\u00020\u0005H\u0007J\b\u0010?\u001a\u000208H\u0007J\u0010\u0010@\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u0005H\u0007J \u0010B\u001a\u00020\t2\u000e\b\u0002\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00050!2\u0006\u0010\u000e\u001a\u00020DH\u0007J\n\u0010E\u001a\u0004\u0018\u00010FH\u0007J\u0010\u0010G\u001a\u00020\t2\u0006\u0010H\u001a\u00020IH\u0007J\u0018\u0010J\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010K\u001a\u00020\u0005H\u0007J\u0010\u0010L\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u001c\u0010M\u001a\u00020\t2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010I2\u0006\u0010\u000e\u001a\u00020NH\u0007R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006O"}, d2 = {"Lcom/cms/ad/sdk/api/CmsAdSdk$Companion;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "init", "", "context", "Landroid/content/Context;", "config", "Lcom/cms/ad/sdk/api/CmsSdkConfig;", "callback", "Lcom/cms/ad/sdk/api/InitCallback;", "loadAdsByAdType", "adType", "Lcom/cms/ad/sdk/api/Const$AdType;", "loadAdsByAdTypes", "adTypes", "", "loadAdsBySubDisplayPointId", "subDisplayPointId", "loadAdsBySubDisplayPointIds", "subDisplayPointIds", "getRewardInstance", "Lcom/cms/ad/sdk/api/reward/RewardAd;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInterstitialInstance", "Lcom/cms/ad/sdk/api/interstitial/InterstitialAd;", "getSplashInstance", "Lcom/cms/ad/sdk/api/splash/SplashAd;", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNativeInstance", "Lcom/cms/ad/sdk/api/nativeAd/NativeAd;", "showChannelTestPage", NotificationCompat.CATEGORY_CALL, "code", "", "any", "configUpdate", "configUpdateListener", "Lcom/cms/ad/sdk/api/ConfigUpdateListener;", "getConfigJson", "getSdkVersion", "updateUserInfo", "userInfo", "Lcom/cms/ad/sdk/api/UserInfo;", "getUserInfo", "updateDeviceInfo", "appDeviceId", "updateLanguage", Keys.WebAuth.QUERY_LANGUAGE, "hasBookPackageInfo", "", "tBookId", "updateBookPackageInfo", "bookPackageIds", "", "showAdPage", "pageName", "isInit", "getStrategy", "subDpId", "registerLoadInfo", "unitList", "Lcom/cms/ad/sdk/core/LoadInfoCallback;", "getSdkChannel", "Lcom/cms/ad/sdk/api/Const$ChannelType;", "showUmpPrivacyOptionsForm", "activity", "Landroid/app/Activity;", "openUmpTest", "testDeviceId", "umpRest", "umpCheck", "Lcom/cms/ad/sdk/api/UmpCallback;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Object call$default(Companion companion, int i2, Object obj, int i3, Object obj2) {
            if ((i3 & 2) != 0) {
                obj = null;
            }
            return companion.call(i2, obj);
        }

        public static /* synthetic */ void configUpdate$default(Companion companion, ConfigUpdateListener configUpdateListener, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                configUpdateListener = null;
            }
            companion.configUpdate(configUpdateListener);
        }

        public static /* synthetic */ void init$default(Companion companion, Context context, CmsSdkConfig cmsSdkConfig, InitCallback initCallback, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                initCallback = null;
            }
            companion.init(context, cmsSdkConfig, initCallback);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static void registerLoadInfo$default(Companion companion, List list, LoadInfoCallback loadInfoCallback, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = EmptyList.INSTANCE;
            }
            companion.registerLoadInfo(list, loadInfoCallback);
        }

        public static /* synthetic */ void umpCheck$default(Companion companion, Activity activity, UmpCallback umpCallback, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                activity = null;
            }
            companion.umpCheck(activity, umpCallback);
        }

        @Nullable
        public final Object call(int code, @Nullable Object any) {
            return AdSdkCore.INSTANCE.call(code, any);
        }

        public final void configUpdate(@Nullable ConfigUpdateListener configUpdateListener) {
            AdSdkCore.INSTANCE.setConfigUpdateListener(configUpdateListener);
        }

        @NotNull
        public final String getConfigJson() {
            String json;
            AdServiceConfig adServiceConfig = AdSdkCore.INSTANCE.getAdServiceConfig();
            return (adServiceConfig == null || (json = adServiceConfig.getJson()) == null) ? "" : json;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Nullable
        public final Object getInterstitialInstance(@NotNull String str, @NotNull Continuation<? super InterstitialAd> continuation) {
            CmsAdSdk$Companion$getInterstitialInstance$1 cmsAdSdk$Companion$getInterstitialInstance$1;
            if (continuation instanceof CmsAdSdk$Companion$getInterstitialInstance$1) {
                cmsAdSdk$Companion$getInterstitialInstance$1 = (CmsAdSdk$Companion$getInterstitialInstance$1) continuation;
                int i2 = cmsAdSdk$Companion$getInterstitialInstance$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    cmsAdSdk$Companion$getInterstitialInstance$1.label = i2 - Integer.MIN_VALUE;
                } else {
                    cmsAdSdk$Companion$getInterstitialInstance$1 = new CmsAdSdk$Companion$getInterstitialInstance$1(this, continuation);
                }
            } else {
                cmsAdSdk$Companion$getInterstitialInstance$1 = new CmsAdSdk$Companion$getInterstitialInstance$1(this, continuation);
            }
            Object adSdkCore = cmsAdSdk$Companion$getInterstitialInstance$1.result;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i3 = cmsAdSdk$Companion$getInterstitialInstance$1.label;
            if (i3 == 0) {
                b.b(adSdkCore);
                AdSdkCore adSdkCore2 = AdSdkCore.INSTANCE;
                cmsAdSdk$Companion$getInterstitialInstance$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                cmsAdSdk$Companion$getInterstitialInstance$1.label = 1;
                adSdkCore = adSdkCore2.getInstance(str, cmsAdSdk$Companion$getInterstitialInstance$1);
                if (adSdkCore == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(adSdkCore);
            }
            if (adSdkCore instanceof InterstitialAd) {
                return (InterstitialAd) adSdkCore;
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Nullable
        public final Object getNativeInstance(@NotNull String str, @NotNull Continuation<? super NativeAd> continuation) {
            CmsAdSdk$Companion$getNativeInstance$1 cmsAdSdk$Companion$getNativeInstance$1;
            if (continuation instanceof CmsAdSdk$Companion$getNativeInstance$1) {
                cmsAdSdk$Companion$getNativeInstance$1 = (CmsAdSdk$Companion$getNativeInstance$1) continuation;
                int i2 = cmsAdSdk$Companion$getNativeInstance$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    cmsAdSdk$Companion$getNativeInstance$1.label = i2 - Integer.MIN_VALUE;
                } else {
                    cmsAdSdk$Companion$getNativeInstance$1 = new CmsAdSdk$Companion$getNativeInstance$1(this, continuation);
                }
            } else {
                cmsAdSdk$Companion$getNativeInstance$1 = new CmsAdSdk$Companion$getNativeInstance$1(this, continuation);
            }
            Object adSdkCore = cmsAdSdk$Companion$getNativeInstance$1.result;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i3 = cmsAdSdk$Companion$getNativeInstance$1.label;
            if (i3 == 0) {
                b.b(adSdkCore);
                AdSdkCore adSdkCore2 = AdSdkCore.INSTANCE;
                cmsAdSdk$Companion$getNativeInstance$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                cmsAdSdk$Companion$getNativeInstance$1.label = 1;
                adSdkCore = adSdkCore2.getInstance(str, cmsAdSdk$Companion$getNativeInstance$1);
                if (adSdkCore == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(adSdkCore);
            }
            if (adSdkCore instanceof NativeAd) {
                return (NativeAd) adSdkCore;
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Nullable
        public final Object getRewardInstance(@NotNull String str, @NotNull Continuation<? super RewardAd> continuation) {
            CmsAdSdk$Companion$getRewardInstance$1 cmsAdSdk$Companion$getRewardInstance$1;
            if (continuation instanceof CmsAdSdk$Companion$getRewardInstance$1) {
                cmsAdSdk$Companion$getRewardInstance$1 = (CmsAdSdk$Companion$getRewardInstance$1) continuation;
                int i2 = cmsAdSdk$Companion$getRewardInstance$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    cmsAdSdk$Companion$getRewardInstance$1.label = i2 - Integer.MIN_VALUE;
                } else {
                    cmsAdSdk$Companion$getRewardInstance$1 = new CmsAdSdk$Companion$getRewardInstance$1(this, continuation);
                }
            } else {
                cmsAdSdk$Companion$getRewardInstance$1 = new CmsAdSdk$Companion$getRewardInstance$1(this, continuation);
            }
            Object adSdkCore = cmsAdSdk$Companion$getRewardInstance$1.result;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i3 = cmsAdSdk$Companion$getRewardInstance$1.label;
            if (i3 == 0) {
                b.b(adSdkCore);
                AdSdkCore adSdkCore2 = AdSdkCore.INSTANCE;
                cmsAdSdk$Companion$getRewardInstance$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                cmsAdSdk$Companion$getRewardInstance$1.label = 1;
                adSdkCore = adSdkCore2.getInstance(str, cmsAdSdk$Companion$getRewardInstance$1);
                if (adSdkCore == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(adSdkCore);
            }
            if (adSdkCore instanceof RewardAd) {
                return (RewardAd) adSdkCore;
            }
            return null;
        }

        @Nullable
        public final Const.ChannelType getSdkChannel() {
            Const.ChannelType sdkType;
            AdSdkCore adSdkCore = AdSdkCore.INSTANCE;
            AdStrategy strategy = adSdkCore.getStrategy();
            if (strategy != null && (sdkType = strategy.getSdkType()) != null) {
                return sdkType;
            }
            AdServiceConfig adServiceConfig = adSdkCore.getAdServiceConfig();
            if (adServiceConfig == null || !adServiceConfig.hasGamUnit()) {
                return null;
            }
            return Const.ChannelType.ADMOB_GAM;
        }

        @NotNull
        public final String getSdkVersion() {
            return BuildConfig.SDK_VERSION;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0056  */
        /* JADX WARN: Code duplicated, block: B:19:0x0085 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x0086  */
        /* JADX WARN: Code duplicated, block: B:23:0x008e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:24:0x008f  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0086 -> B:21:0x008a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @org.jetbrains.annotations.Nullable
        public final java.lang.Object getSplashInstance(@org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.cms.ad.sdk.api.splash.SplashAd> r13) {
            /*
                r11 = this;
                boolean r0 = r13 instanceof com.cms.ad.sdk.api.CmsAdSdk$Companion$getSplashInstance$2
                if (r0 == 0) goto L13
                r0 = r13
                com.cms.ad.sdk.api.CmsAdSdk$Companion$getSplashInstance$2 r0 = (com.cms.ad.sdk.api.CmsAdSdk$Companion$getSplashInstance$2) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.cms.ad.sdk.api.CmsAdSdk$Companion$getSplashInstance$2 r0 = new com.cms.ad.sdk.api.CmsAdSdk$Companion$getSplashInstance$2
                r0.<init>(r11, r13)
            L18:
                java.lang.Object r11 = r0.result
                java.lang.Object r13 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r1 = r0.label
                r2 = 0
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L43
                if (r1 != r4) goto L3d
                int r12 = r0.I$0
                java.lang.Object r1 = r0.L$4
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object r1 = r0.L$2
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r5 = r0.L$1
                java.lang.Iterable r5 = (java.lang.Iterable) r5
                java.lang.Object r6 = r0.L$0
                java.util.List r6 = (java.util.List) r6
                kotlin.b.b(r11)
                goto L8a
            L3d:
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r11)
                return r2
            L43:
                kotlin.b.b(r11)
                k86 r11 = defpackage.id1.A(r12)
                java.util.Iterator r1 = r11.iterator()
                r5 = r11
                r11 = r3
            L50:
                boolean r6 = r1.hasNext()
                if (r6 == 0) goto L92
                java.lang.Object r6 = r1.next()
                r7 = r6
                java.lang.String r7 = (java.lang.String) r7
                com.cms.ad.sdk.api.CmsAdSdk$Companion r8 = com.cms.ad.sdk.api.CmsAdSdk.INSTANCE
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
                r0.L$0 = r9
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                r0.L$1 = r9
                r0.L$2 = r1
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r0.L$3 = r6
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$4 = r6
                r0.I$0 = r11
                r0.I$1 = r3
                r0.label = r4
                java.lang.Object r6 = r8.getSplashInstance(r7, r0)
                if (r6 != r13) goto L86
                return r13
            L86:
                r10 = r12
                r12 = r11
                r11 = r6
                r6 = r10
            L8a:
                com.cms.ad.sdk.api.splash.SplashAd r11 = (com.cms.ad.sdk.api.splash.SplashAd) r11
                if (r11 == 0) goto L8f
                return r11
            L8f:
                r11 = r12
                r12 = r6
                goto L50
            L92:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cms.ad.sdk.api.CmsAdSdk.Companion.getSplashInstance(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @NotNull
        public final String getStrategy(@NotNull String subDpId) {
            subDpId.getClass();
            return AdSdkCore.INSTANCE.getStrategy(subDpId);
        }

        @NotNull
        public final String getTAG() {
            return CmsAdSdk.TAG;
        }

        @Nullable
        public final UserInfo getUserInfo() {
            return AdSdkCore.INSTANCE.getUserInfo();
        }

        public final boolean hasBookPackageInfo(@NotNull String tBookId) {
            tBookId.getClass();
            return BookPackageContextManager.INSTANCE.has(tBookId);
        }

        public final void init(@NotNull Context context, @NotNull CmsSdkConfig config, @Nullable InitCallback callback) {
            context.getClass();
            config.getClass();
            Logger.Companion companion = Logger.INSTANCE;
            String tag = getTAG();
            if (AdSdkCoreKt.getDebugLog()) {
                String strH = jl5.h("CmsAdSdk_", tag);
                StringBuilder sb = new StringBuilder(" thread: ");
                StringBuilder sbK = yz0.k(' ', "CMS Ad SDK v", sb);
                sbK.append(CmsAdSdk.INSTANCE.getSdkVersion());
                sbK.append(" initializing...");
                sb.append(sbK.toString());
                Log.i(strH, sb.toString());
            }
            AdSdkCore.INSTANCE.initSdk(context, config, callback);
        }

        public final boolean isInit() {
            return AdSdkCore.INSTANCE.getInitState() == Const.InitType.SUCCESS;
        }

        public final void loadAdsByAdType(@NotNull Const.AdType adType) {
            adType.getClass();
            loadAdsByAdTypes(a.b(adType));
        }

        public final void loadAdsByAdTypes(@NotNull Collection<? extends Const.AdType> adTypes) {
            adTypes.getClass();
            Application applicationContext = AdSdkCoreKt.getApplicationContext();
            if (applicationContext != null) {
                AdSdkCore.INSTANCE.getAdRequestManager().loadAdsByTypes(applicationContext, adTypes);
            }
        }

        public final void loadAdsBySubDisplayPointId(@NotNull String subDisplayPointId) {
            subDisplayPointId.getClass();
            loadAdsBySubDisplayPointIds(a.b(subDisplayPointId));
        }

        public final void loadAdsBySubDisplayPointIds(@NotNull Collection<String> subDisplayPointIds) {
            subDisplayPointIds.getClass();
            Application applicationContext = AdSdkCoreKt.getApplicationContext();
            if (applicationContext != null) {
                AdSdkCore.INSTANCE.getAdRequestManager().loadAdsBySubSlotIds(applicationContext, subDisplayPointIds);
            }
        }

        public final void openUmpTest(@NotNull Context context, @NotNull String testDeviceId) {
            context.getClass();
            testDeviceId.getClass();
            UmpManager.Companion companion = UmpManager.INSTANCE;
            companion.getInstance(context).setOpenTest(true);
            companion.getInstance(context).setTestDeviceId(testDeviceId);
        }

        public final void registerLoadInfo(@NotNull List<String> unitList, @NotNull LoadInfoCallback callback) {
            unitList.getClass();
            callback.getClass();
            AdSdkCore.INSTANCE.setAdLoadInfo(new AdLoadInfo(unitList, callback));
        }

        public final void showAdPage(@NotNull String pageName) {
            pageName.getClass();
            AdSdkCore.INSTANCE.getAdInitLifecycle().showAdPage(pageName);
        }

        public final void showChannelTestPage(@NotNull Context context) {
            context.getClass();
            AdSdkCore.INSTANCE.showDebug(context);
        }

        public final void showUmpPrivacyOptionsForm(@NotNull Activity activity) {
            activity.getClass();
            UmpManager.Companion companion = UmpManager.INSTANCE;
            Context applicationContext = activity.getApplicationContext();
            applicationContext.getClass();
            companion.getInstance(applicationContext).showPrivacyOptionsFormWithPrivacyOptions(activity);
        }

        public final void umpCheck(@Nullable Activity activity, @NotNull UmpCallback callback) {
            callback.getClass();
            if (activity == null) {
                activity = AppLifecycleMonitor.INSTANCE.getInstance().getCurrentActivity();
            }
            if (activity != null) {
                UmpManager.Companion companion = UmpManager.INSTANCE;
                Application application = activity.getApplication();
                application.getClass();
                companion.getInstance(application).outCheckUmp(activity, callback);
            }
        }

        public final void umpRest(@NotNull Context context) {
            context.getClass();
            UmpManager.INSTANCE.getInstance(context).reset();
        }

        public final void updateBookPackageInfo(@NotNull String tBookId, @NotNull List<Long> bookPackageIds) {
            tBookId.getClass();
            bookPackageIds.getClass();
            BookPackageContextManager.INSTANCE.update(tBookId, bookPackageIds);
        }

        public final void updateDeviceInfo(@NotNull String appDeviceId) throws JSONException {
            appDeviceId.getClass();
            AdSdkCore.INSTANCE.updateDeviceInfo(appDeviceId);
        }

        public final void updateLanguage(@NotNull String lang) {
            lang.getClass();
            AdSdkCore.INSTANCE.updateLanguage(lang);
        }

        public final void updateUserInfo(@NotNull UserInfo userInfo) {
            userInfo.getClass();
            AdSdkCore.INSTANCE.updateUserInfo(userInfo);
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Nullable
        public final Object getSplashInstance(@NotNull String str, @NotNull Continuation<? super SplashAd> continuation) {
            CmsAdSdk$Companion$getSplashInstance$1 cmsAdSdk$Companion$getSplashInstance$1;
            if (continuation instanceof CmsAdSdk$Companion$getSplashInstance$1) {
                cmsAdSdk$Companion$getSplashInstance$1 = (CmsAdSdk$Companion$getSplashInstance$1) continuation;
                int i2 = cmsAdSdk$Companion$getSplashInstance$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    cmsAdSdk$Companion$getSplashInstance$1.label = i2 - Integer.MIN_VALUE;
                } else {
                    cmsAdSdk$Companion$getSplashInstance$1 = new CmsAdSdk$Companion$getSplashInstance$1(this, continuation);
                }
            } else {
                cmsAdSdk$Companion$getSplashInstance$1 = new CmsAdSdk$Companion$getSplashInstance$1(this, continuation);
            }
            Object adSdkCore = cmsAdSdk$Companion$getSplashInstance$1.result;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i3 = cmsAdSdk$Companion$getSplashInstance$1.label;
            if (i3 == 0) {
                b.b(adSdkCore);
                AdSdkCore adSdkCore2 = AdSdkCore.INSTANCE;
                cmsAdSdk$Companion$getSplashInstance$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                cmsAdSdk$Companion$getSplashInstance$1.label = 1;
                adSdkCore = adSdkCore2.getInstance(str, cmsAdSdk$Companion$getSplashInstance$1);
                if (adSdkCore == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(adSdkCore);
            }
            if (adSdkCore instanceof SplashAd) {
                return (SplashAd) adSdkCore;
            }
            return null;
        }
    }

    @Nullable
    public static final Object getSplashInstance(@NotNull List<String> list, @NotNull Continuation<? super SplashAd> continuation) {
        return INSTANCE.getSplashInstance(list, continuation);
    }
}
