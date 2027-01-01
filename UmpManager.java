package com.cms.ad.sdk.api.ump;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.api.Logger;
import com.cms.ad.sdk.api.UmpCallback;
import com.cms.ad.sdk.core.AdSdkCore;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.cms.ad.sdk.lifecycle.AppLifecycleMonitor;
import com.cms.ad.sdk.strategy.CoroutineResult;
import com.google.android.ump.ConsentDebugSettings;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentRequestParameters;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.services.core.fid.Constants;
import defpackage.bw4;
import defpackage.cd;
import defpackage.dv9;
import defpackage.hf6;
import defpackage.ig9;
import defpackage.jl5;
import defpackage.l2c;
import defpackage.l7a;
import defpackage.vg;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 92\u00020\u0001:\u000289B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0019\u001a\u00020\rH\u0002J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0016\u0010 \u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0016\u0010!\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ&\u0010%\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+J\u0006\u0010,\u001a\u00020\u001bJ\u0006\u0010-\u001a\u00020\rJ\u0016\u0010.\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010/\u001a\u000200J>\u00101\u001a\u00020\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u00102\u001a\u00020\r2\b\b\u0002\u00103\u001a\u00020\r2\u0016\u00104\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u000306\u0012\u0004\u0012\u00020\u001b05J:\u00107\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u00102\u001a\u00020\r2\u0006\u00103\u001a\u00020\r2\u0016\u00104\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u000306\u0012\u0004\u0012\u00020\u001b05H\u0002R\u0014\u0010\u0006\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000fR\u0011\u0010\u0018\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000f¨\u0006:"}, d2 = {"Lcom/cms/ad/sdk/api/ump/UmpManager;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "TAG", "", "getTAG", "()Ljava/lang/String;", "consentInformation", "Lcom/google/android/ump/ConsentInformation;", "openTest", "", "getOpenTest", "()Z", "setOpenTest", "(Z)V", "testDeviceId", "getTestDeviceId", "setTestDeviceId", "(Ljava/lang/String;)V", "canRequestAds", "getCanRequestAds", "isPrivacyOptionsRequired", "isTest", "gatherConsent", "", "activity", "Landroid/app/Activity;", "onConsentGatheringCompleteListener", "Lcom/cms/ad/sdk/api/ump/UmpManager$OnConsentGatheringCompleteListener;", "loadAndShowConsentFormIfRequired", "showPrivacyOptionsForm", "onConsentFormDismissedListener", "Lcom/google/android/ump/ConsentForm$OnConsentFormDismissedListener;", "showPrivacyOptionsFormWithPrivacyOptions", "requestConsentInfoUpdate", TJAdUnitConstants.String.BEACON_PARAMS, "Lcom/google/android/ump/ConsentRequestParameters;", "successListener", "Lcom/google/android/ump/ConsentInformation$OnConsentInfoUpdateSuccessListener;", "fialureListener", "Lcom/google/android/ump/ConsentInformation$OnConsentInfoUpdateFailureListener;", "reset", "canLoadAd", "outCheckUmp", "callback", "Lcom/cms/ad/sdk/api/UmpCallback;", "checkUmp", "callFromInit", "callFromOut", "checkCallback", "Lkotlin/Function1;", "Lcom/cms/ad/sdk/strategy/CoroutineResult;", "realCheckUmp", "OnConsentGatheringCompleteListener", "Companion", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UmpManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static volatile UmpManager instance;

    @NotNull
    private final String TAG;

    @NotNull
    private final ConsentInformation consentInformation;
    private boolean openTest;

    @NotNull
    private String testDeviceId;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/cms/ad/sdk/api/ump/UmpManager$OnConsentGatheringCompleteListener;", "", "consentGatheringComplete", "", "error", "Lcom/google/android/ump/FormError;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface OnConsentGatheringCompleteListener {
        void consentGatheringComplete(@Nullable FormError error);
    }

    private UmpManager(Context context) {
        this.TAG = "UmpManager";
        ConsentInformation consentInformation = UserMessagingPlatform.getConsentInformation(context);
        consentInformation.getClass();
        this.consentInformation = consentInformation;
        this.testDeviceId = "";
    }

    public static /* synthetic */ void checkUmp$default(UmpManager umpManager, Activity activity, boolean z, boolean z2, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            activity = AppLifecycleMonitor.INSTANCE.getInstance().getCurrentActivity();
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        umpManager.checkUmp(activity, z, z2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gatherConsent$lambda$4(UmpManager umpManager, OnConsentGatheringCompleteListener onConsentGatheringCompleteListener, Activity activity) {
        if (umpManager.getCanRequestAds()) {
            Logger.Companion companion = Logger.INSTANCE;
            String str = umpManager.TAG;
            if (AdSdkCoreKt.getDebugLog()) {
                dv9.w(new StringBuilder(" thread: "), " gatherConsent canRequestAds", jl5.h("CmsAdSdk_", str));
            }
            onConsentGatheringCompleteListener.consentGatheringComplete(new FormError(0, "canRequest"));
            return;
        }
        Logger.Companion companion2 = Logger.INSTANCE;
        String str2 = umpManager.TAG;
        if (AdSdkCoreKt.getDebugLog()) {
            dv9.w(new StringBuilder(" thread: "), " gatherConsent loadAndShowConsentFormIfRequired", jl5.h("CmsAdSdk_", str2));
        }
        umpManager.loadAndShowConsentFormIfRequired(activity, onConsentGatheringCompleteListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gatherConsent$lambda$5(UmpManager umpManager, OnConsentGatheringCompleteListener onConsentGatheringCompleteListener, FormError formError) {
        Logger.Companion companion = Logger.INSTANCE;
        String str = umpManager.TAG;
        if (AdSdkCoreKt.getDebugLog()) {
            String strH = jl5.h("CmsAdSdk_", str);
            StringBuilder sb = new StringBuilder(" thread: ");
            StringBuilder sbK = yz0.k(' ', "gatherConsent error code=", sb);
            sbK.append(formError.getErrorCode());
            sbK.append(" msg=");
            sbK.append(formError.getMessage());
            sb.append(sbK.toString());
            Log.i(strH, sb.toString());
        }
        onConsentGatheringCompleteListener.consentGatheringComplete(formError);
    }

    private final boolean isTest() {
        return this.testDeviceId.length() > 0 && this.openTest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadAndShowConsentFormIfRequired$lambda$1(Activity activity, UmpManager umpManager, OnConsentGatheringCompleteListener onConsentGatheringCompleteListener) {
        UserMessagingPlatform.loadAndShowConsentFormIfRequired(activity, new vg(1, umpManager, onConsentGatheringCompleteListener));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadAndShowConsentFormIfRequired$lambda$1$0(UmpManager umpManager, OnConsentGatheringCompleteListener onConsentGatheringCompleteListener, FormError formError) {
        Logger.Companion companion = Logger.INSTANCE;
        String str = umpManager.TAG;
        if (AdSdkCoreKt.getDebugLog()) {
            String strH = jl5.h("CmsAdSdk_", str);
            StringBuilder sb = new StringBuilder(" thread: ");
            sb.append(Thread.currentThread().getName());
            sb.append(' ');
            sb.append("loadAndShowConsentFormIfRequired formError=" + formError);
            Log.i(strH, sb.toString());
        }
        onConsentGatheringCompleteListener.consentGatheringComplete(formError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit outCheckUmp$lambda$0(UmpCallback umpCallback, CoroutineResult coroutineResult) {
        coroutineResult.getClass();
        if (coroutineResult instanceof CoroutineResult.Success) {
            umpCallback.success();
        } else {
            if (!(coroutineResult instanceof CoroutineResult.Failure)) {
                l2c.g();
                return null;
            }
            umpCallback.fail(((CoroutineResult.Failure) coroutineResult).getAdError());
        }
        return Unit.a;
    }

    private final void realCheckUmp(Activity activity, boolean callFromInit, boolean callFromOut, final Function1<? super CoroutineResult<?>, Unit> checkCallback) {
        AdError.Companion companion;
        Const.ErrorType errorType;
        final AdError adErrorCreate;
        if (callFromOut) {
            adErrorCreate = AdError.INSTANCE.create(Const.ErrorType.CALL_FROM_OUT_PRIVACY);
        } else {
            if (callFromInit) {
                companion = AdError.INSTANCE;
                errorType = Const.ErrorType.INIT_PRIVACY;
            } else {
                companion = AdError.INSTANCE;
                errorType = Const.ErrorType.SHOW_PRIVACY;
            }
            adErrorCreate = companion.create(errorType);
        }
        if (activity != null) {
            gatherConsent(activity, new OnConsentGatheringCompleteListener() { // from class: com.cms.ad.sdk.api.ump.UmpManager.realCheckUmp.1
                @Override // com.cms.ad.sdk.api.ump.UmpManager.OnConsentGatheringCompleteListener
                public void consentGatheringComplete(FormError error) {
                    boolean canRequestAds = UmpManager.this.getCanRequestAds();
                    Function1<CoroutineResult<?>, Unit> function1 = checkCallback;
                    if (!canRequestAds) {
                        function1.invoke(new CoroutineResult.Failure(adErrorCreate, false, 2, null));
                    } else {
                        function1.invoke(new CoroutineResult.Success("", false, 0, 6, null));
                    }
                }
            });
        } else {
            checkCallback.invoke(new CoroutineResult.Failure(AdError.INSTANCE.create(Const.ErrorType.INIT_ACTIVITY_NULL), false, 2, null));
        }
    }

    public final boolean canLoadAd() {
        CmsSdkConfig cmsSdkConfig = AdSdkCore.INSTANCE.getCmsSdkConfig();
        if (cmsSdkConfig != null ? cmsSdkConfig.getUseUmpForInit() : true) {
            return getCanRequestAds();
        }
        return true;
    }

    public final void checkUmp(@Nullable Activity activity, boolean callFromInit, boolean callFromOut, @NotNull Function1<? super CoroutineResult<?>, Unit> checkCallback) {
        checkCallback.getClass();
        if (isTest() && callFromInit) {
            Logger.Companion companion = Logger.INSTANCE;
            String str = this.TAG;
            if (AdSdkCoreKt.getDebugLog()) {
                dv9.w(new StringBuilder(" thread: "), " checkUmp isTest callFromInit", jl5.h("CmsAdSdk_", str));
            }
            realCheckUmp(activity, callFromInit, callFromOut, checkCallback);
            return;
        }
        if (!getCanRequestAds()) {
            Logger.Companion companion2 = Logger.INSTANCE;
            String str2 = this.TAG;
            if (AdSdkCoreKt.getDebugLog()) {
                dv9.w(new StringBuilder(" thread: "), " checkUmp canRequestAds is false", jl5.h("CmsAdSdk_", str2));
            }
            realCheckUmp(activity, callFromInit, callFromOut, checkCallback);
            return;
        }
        Logger.Companion companion3 = Logger.INSTANCE;
        String str3 = this.TAG;
        if (AdSdkCoreKt.getDebugLog()) {
            dv9.w(new StringBuilder(" thread: "), " checkUmp canRequestAds is true", jl5.h("CmsAdSdk_", str3));
        }
        checkCallback.invoke(new CoroutineResult.Success("", false, 0, 6, null));
    }

    public final void gatherConsent(@NotNull Activity activity, @NotNull OnConsentGatheringCompleteListener onConsentGatheringCompleteListener) {
        ConsentRequestParameters consentRequestParametersBuild;
        activity.getClass();
        onConsentGatheringCompleteListener.getClass();
        String str = this.testDeviceId;
        Logger.Companion companion = Logger.INSTANCE;
        String str2 = this.TAG;
        if (AdSdkCoreKt.getDebugLog()) {
            String strH = jl5.h("CmsAdSdk_", str2);
            StringBuilder sb = new StringBuilder(" thread: ");
            sb.append(Thread.currentThread().getName());
            sb.append(' ');
            sb.append("testId=" + str + " openTest=" + this.openTest);
            Log.i(strH, sb.toString());
        }
        if (isTest()) {
            ConsentDebugSettings consentDebugSettingsBuild = new ConsentDebugSettings.Builder(activity).setDebugGeography(1).addTestDeviceHashedId(str).build();
            String str3 = this.TAG;
            if (AdSdkCoreKt.getDebugLog()) {
                dv9.w(new StringBuilder(" thread: "), " 开启ump测试模式", jl5.h("CmsAdSdk_", str3));
            }
            consentRequestParametersBuild = new ConsentRequestParameters.Builder().setConsentDebugSettings(consentDebugSettingsBuild).build();
        } else {
            String str4 = this.TAG;
            if (AdSdkCoreKt.getDebugLog()) {
                dv9.w(new StringBuilder(" thread: "), " 未开ump启测试模式", jl5.h("CmsAdSdk_", str4));
            }
            consentRequestParametersBuild = new ConsentRequestParameters.Builder().build();
        }
        String str5 = this.TAG;
        if (AdSdkCoreKt.getDebugLog()) {
            dv9.w(new StringBuilder(" thread: "), " gatherConsent requestConsentInfoUpdate", jl5.h("CmsAdSdk_", str5));
        }
        this.consentInformation.requestConsentInfoUpdate(activity, consentRequestParametersBuild, new cd(this, 23, onConsentGatheringCompleteListener, activity), new hf6(12, this, onConsentGatheringCompleteListener));
    }

    public final boolean getCanRequestAds() {
        return this.consentInformation.canRequestAds();
    }

    public final boolean getOpenTest() {
        return this.openTest;
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    @NotNull
    public final String getTestDeviceId() {
        return this.testDeviceId;
    }

    public final boolean isPrivacyOptionsRequired() {
        return this.consentInformation.getPrivacyOptionsRequirementStatus() == ConsentInformation.PrivacyOptionsRequirementStatus.REQUIRED;
    }

    public final void loadAndShowConsentFormIfRequired(@NotNull Activity activity, @NotNull OnConsentGatheringCompleteListener onConsentGatheringCompleteListener) {
        activity.getClass();
        onConsentGatheringCompleteListener.getClass();
        Activity currentActivity = AppLifecycleMonitor.INSTANCE.getInstance().getCurrentActivity();
        if (currentActivity != null && !currentActivity.isFinishing() && !currentActivity.isDestroyed()) {
            activity = currentActivity;
        } else if (activity.isFinishing() || activity.isDestroyed()) {
            Logger.Companion companion = Logger.INSTANCE;
            String str = this.TAG;
            if (AdSdkCoreKt.getDebugLog()) {
                dv9.w(new StringBuilder(" thread: "), " loadAndShowConsentFormIfRequired: no valid activity, skip", jl5.h("CmsAdSdk_", str));
            }
            onConsentGatheringCompleteListener.consentGatheringComplete(null);
            return;
        }
        new Handler(Looper.getMainLooper()).post(new bw4(activity, 24, this, onConsentGatheringCompleteListener));
    }

    public final void outCheckUmp(@NotNull Activity activity, @NotNull UmpCallback callback) {
        activity.getClass();
        callback.getClass();
        checkUmp$default(this, activity, false, true, new l7a(callback, 3), 2, null);
    }

    public final void requestConsentInfoUpdate(@NotNull Activity activity, @NotNull ConsentRequestParameters params, @NotNull ConsentInformation.OnConsentInfoUpdateSuccessListener successListener, @NotNull ConsentInformation.OnConsentInfoUpdateFailureListener fialureListener) {
        activity.getClass();
        params.getClass();
        successListener.getClass();
        fialureListener.getClass();
        this.consentInformation.requestConsentInfoUpdate(activity, params, successListener, fialureListener);
    }

    public final void reset() {
        this.consentInformation.reset();
    }

    public final void setOpenTest(boolean z) {
        this.openTest = z;
    }

    public final void setTestDeviceId(@NotNull String str) {
        str.getClass();
        this.testDeviceId = str;
    }

    public final void showPrivacyOptionsForm(@NotNull Activity activity, @NotNull ConsentForm.OnConsentFormDismissedListener onConsentFormDismissedListener) {
        activity.getClass();
        onConsentFormDismissedListener.getClass();
        UserMessagingPlatform.showPrivacyOptionsForm(activity, onConsentFormDismissedListener);
    }

    public final void showPrivacyOptionsFormWithPrivacyOptions(@NotNull Activity activity) {
        activity.getClass();
        if (isPrivacyOptionsRequired()) {
            showPrivacyOptionsForm(activity, new ig9(1));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/cms/ad/sdk/api/ump/UmpManager$Companion;", "", "<init>", "()V", "instance", "Lcom/cms/ad/sdk/api/ump/UmpManager;", Constants.GET_INSTANCE, "context", "Landroid/content/Context;", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final UmpManager getInstance(@NotNull Context context) {
            UmpManager umpManager;
            context.getClass();
            UmpManager umpManager2 = UmpManager.instance;
            if (umpManager2 != null) {
                return umpManager2;
            }
            synchronized (this) {
                umpManager = UmpManager.instance;
                if (umpManager == null) {
                    umpManager = new UmpManager(context, null);
                    UmpManager.instance = umpManager;
                }
            }
            return umpManager;
        }

        private Companion() {
        }
    }

    public /* synthetic */ UmpManager(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPrivacyOptionsFormWithPrivacyOptions$lambda$0(FormError formError) {
    }
}
