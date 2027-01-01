package com.moloco.sdk.internal.unity_bridge;

import android.content.Context;
import android.os.Handler;
import com.facebook.imageformat.d;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.publisher.w;
import com.moloco.sdk.internal.unity_bridge.internal.e;
import com.moloco.sdk.publisher.Initialization;
import com.moloco.sdk.publisher.InterstitialAd;
import com.moloco.sdk.publisher.MediationInfo;
import com.moloco.sdk.publisher.Moloco;
import com.moloco.sdk.publisher.MolocoInitStatus;
import com.moloco.sdk.publisher.MolocoInitializationListener;
import com.moloco.sdk.publisher.init.MolocoInitParams;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.a2c;
import defpackage.abc;
import defpackage.as6;
import defpackage.nm6;
import defpackage.yz0;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.f0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/moloco/sdk/internal/unity_bridge/MolocoUnityPlugin;", "", "<init>", "()V", "", "appKey", "mediationName", "Lcom/moloco/sdk/internal/unity_bridge/MolocoUnityInitCallback;", "callback", "", "initializeSdk", "(Ljava/lang/String;Ljava/lang/String;Lcom/moloco/sdk/internal/unity_bridge/MolocoUnityInitCallback;)V", "mediation", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "bidResponse", "Lcom/moloco/sdk/internal/unity_bridge/MolocoUnityLoadCallback;", "loadInterstitial", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moloco/sdk/internal/unity_bridge/MolocoUnityLoadCallback;)V", "Lcom/moloco/sdk/internal/unity_bridge/MolocoUnityShowCallback;", "showInterstitial", "(Ljava/lang/String;Lcom/moloco/sdk/internal/unity_bridge/MolocoUnityShowCallback;)V", "callingMethod", "logUninitializedAccessError", "(Ljava/lang/String;)V", "Las6;", "", "initState", "Las6;", "Landroid/content/Context;", "context$delegate", "Lkotlin/Lazy;", "getContext", "()Landroid/content/Context;", "context", "Lcom/moloco/sdk/internal/unity_bridge/internal/e;", "adManager$delegate", "getAdManager", "()Lcom/moloco/sdk/internal/unity_bridge/internal/e;", "adManager", "TAG", "Ljava/lang/String;", "moloco-sdk_release"}, k = 1, mv = {2, 0, 0})
public final class MolocoUnityPlugin {

    @NotNull
    private static final String TAG = "MolocoUnityPlugin";

    @NotNull
    public static final MolocoUnityPlugin INSTANCE = new MolocoUnityPlugin();

    @NotNull
    private static final as6 initState = abc.d(Boolean.FALSE);

    /* JADX INFO: renamed from: context$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy context = kotlin.a.b(new d(26));

    /* JADX INFO: renamed from: adManager$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy adManager = kotlin.a.b(new d(27));
    public static final int $stable = 8;

    private MolocoUnityPlugin() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e adManager_delegate$lambda$1() {
        return new e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context context_delegate$lambda$0() {
        return w.b(null);
    }

    private final e getAdManager() {
        return (e) adManager.getValue();
    }

    private final Context getContext() {
        return (Context) context.getValue();
    }

    public static final void initializeSdk(@NotNull final String appKey, @NotNull final String mediationName, @NotNull final MolocoUnityInitCallback callback) {
        appKey.getClass();
        mediationName.getClass();
        callback.getClass();
        Moloco.initialize(new MolocoInitParams(INSTANCE.getContext(), appKey, new MediationInfo(mediationName)), new MolocoInitializationListener() { // from class: com.moloco.sdk.internal.unity_bridge.a
            @Override // com.moloco.sdk.publisher.MolocoInitializationListener
            public final void onMolocoInitializationStatus(MolocoInitStatus molocoInitStatus) {
                MolocoUnityPlugin.initializeSdk$lambda$3(appKey, mediationName, callback, molocoInitStatus);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeSdk$lambda$3(String str, String str2, MolocoUnityInitCallback molocoUnityInitCallback, MolocoInitStatus molocoInitStatus) {
        molocoInitStatus.getClass();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, TAG, "initialized " + str + ' ' + str2 + ' ' + molocoInitStatus.getInitialization(), null, false, 12, null);
        boolean z = molocoInitStatus.getInitialization() == Initialization.SUCCESS;
        as6 as6Var = initState;
        Boolean boolValueOf = Boolean.valueOf(z);
        f0 f0Var = (f0) as6Var;
        f0Var.getClass();
        f0Var.k(null, boolValueOf);
        molocoUnityInitCallback.onInitialized(z);
    }

    public static final void loadInterstitial(@NotNull String mediation, @NotNull String adUnitId, @NotNull String bidResponse, @NotNull MolocoUnityLoadCallback callback) {
        mediation.getClass();
        adUnitId.getClass();
        bidResponse.getClass();
        callback.getClass();
        if (!((Boolean) ((f0) initState).getValue()).booleanValue()) {
            INSTANCE.logUninitializedAccessError("loadInterstitial");
            return;
        }
        e adManager2 = INSTANCE.getAdManager();
        String string = StringsKt.x0(mediation).toString();
        String string2 = StringsKt.x0(adUnitId).toString();
        adManager2.getClass();
        string.getClass();
        string2.getClass();
        Moloco.createInterstitial$default(new MediationInfo(string), string2, null, new nm6(e.a(), adManager2, string2, bidResponse, callback, 1), 4, null);
    }

    private final void logUninitializedAccessError(String callingMethod) {
        MolocoLogger.error$default(MolocoLogger.INSTANCE, TAG, yz0.h("ERROR: Failed to execute ", callingMethod, "() - please ensure the Moloco Unity Plugin has been initialized by calling 'MolocoSdk.InitializeSdk();'!"), null, false, 12, null);
    }

    public static final void showInterstitial(@NotNull String adUnitId, @NotNull MolocoUnityShowCallback callback) {
        adUnitId.getClass();
        callback.getClass();
        if (!((Boolean) ((f0) initState).getValue()).booleanValue()) {
            INSTANCE.logUninitializedAccessError("showInterstitial");
            return;
        }
        e adManager2 = INSTANCE.getAdManager();
        String string = StringsKt.x0(adUnitId).toString();
        adManager2.getClass();
        string.getClass();
        Handler handlerA = e.a();
        InterstitialAd interstitialAd = (InterstitialAd) adManager2.a.a.get(string);
        if (interstitialAd != null && interstitialAd.isLoaded()) {
            interstitialAd.show(new com.moloco.sdk.internal.unity_bridge.internal.d(handlerA, callback));
            return;
        }
        if (interstitialAd != null) {
            interstitialAd.destroy();
        }
        handlerA.post(new a2c(9, callback, string));
    }
}
