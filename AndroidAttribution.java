package com.unity3d.ads.core.domain.attribution;

import android.adservices.AdServicesState;
import android.adservices.measurement.MeasurementManager;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.OutcomeReceiver;
import android.os.ext.SdkExtensions;
import android.view.InputEvent;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.WebViewContainer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.domain.ISDKDispatchers;
import defpackage.c0;
import defpackage.cv9;
import defpackage.m55;
import defpackage.my5;
import defpackage.px8;
import defpackage.v39;
import defpackage.xz8;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0012J\u001e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010\u0018J\u001e\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010\u0018J\u0012\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u0004\u0018\u00010\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/unity3d/ads/core/domain/attribution/AndroidAttribution;", "", "context", "Landroid/content/Context;", "dispatchers", "Lcom/unity3d/services/core/domain/ISDKDispatchers;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "<init>", "(Landroid/content/Context;Lcom/unity3d/services/core/domain/ISDKDispatchers;Lcom/unity3d/ads/core/data/repository/SessionRepository;)V", "measurementManager", "Landroid/adservices/measurement/MeasurementManager;", "getMeasurementManager", "()Landroid/adservices/measurement/MeasurementManager;", "measurementManager$delegate", "Lkotlin/Lazy;", "isAvailable", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerView", "url", "", "adObject", "Lcom/unity3d/ads/core/data/model/AdObject;", "(Ljava/lang/String;Lcom/unity3d/ads/core/data/model/AdObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerClick", "getUri", "Landroid/net/Uri;", "baseUrl", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"NewApi", "MissingPermission"})
public final class AndroidAttribution {

    @NotNull
    private final ISDKDispatchers dispatchers;

    /* JADX INFO: renamed from: measurementManager$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy measurementManager;

    @NotNull
    private final SessionRepository sessionRepository;

    public AndroidAttribution(@NotNull Context context, @NotNull ISDKDispatchers iSDKDispatchers, @NotNull SessionRepository sessionRepository) {
        context.getClass();
        iSDKDispatchers.getClass();
        sessionRepository.getClass();
        this.dispatchers = iSDKDispatchers;
        this.sessionRepository = sessionRepository;
        this.measurementManager = a.b(new c0(7, this, context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MeasurementManager getMeasurementManager(Context context) {
        if (Device.getApiLevel() >= 33 && SdkExtensions.getExtensionVersion(1000000) >= 4) {
            return my5.e(context.getSystemService(my5.g()));
        }
        return null;
    }

    private final Uri getUri(String baseUrl, AdObject adObject) {
        Uri uri = Uri.parse(baseUrl);
        uri.getClass();
        Uri uriBuild = uri.buildUpon().appendQueryParameter("sessionToken", ProtobufExtensionsKt.toBase64$default(this.sessionRepository.getSessionToken(), false, 1, null)).appendQueryParameter(HandleInvocationsFromAdViewer.KEY_TRACKING_TOKEN, ProtobufExtensionsKt.toBase64$default(adObject.getTrackingToken(), false, 1, null)).build();
        uriBuild.getClass();
        return uriBuild;
    }

    @Nullable
    public final Object isAvailable(@NotNull Continuation<? super Boolean> continuation) {
        if (Device.getApiLevel() < 33) {
            return Boxing.boxBoolean(false);
        }
        if (SdkExtensions.getExtensionVersion(1000000) < 4) {
            return Boxing.boxBoolean(false);
        }
        if (getMeasurementManager() == null) {
            return Boxing.boxBoolean(false);
        }
        if (!AdServicesState.isAdServicesStateEnabled()) {
            return Boxing.boxBoolean(false);
        }
        final v39 v39Var = new v39(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        MeasurementManager measurementManager = getMeasurementManager();
        if (measurementManager != null) {
            measurementManager.getMeasurementApiStatus(xz8.c(this.dispatchers.getDefault()), new OutcomeReceiver() { // from class: com.unity3d.ads.core.domain.attribution.AndroidAttribution$isAvailable$2$1
                public void onError(Exception error) {
                    error.getClass();
                    Continuation<Boolean> continuation2 = v39Var;
                    px8 px8Var = Result.Companion;
                    continuation2.resumeWith(Result.m806constructorimpl(Boolean.FALSE));
                }

                public void onResult(int status) {
                    Continuation<Boolean> continuation2 = v39Var;
                    px8 px8Var = Result.Companion;
                    continuation2.resumeWith(Result.m806constructorimpl(Boolean.valueOf(status == 1)));
                }

                public /* bridge */ /* synthetic */ void onResult(Object obj) {
                    onResult(((Number) obj).intValue());
                }
            });
        } else {
            px8 px8Var = Result.Companion;
            v39Var.resumeWith(Result.m806constructorimpl(Boxing.boxBoolean(false)));
        }
        Object orThrow = v39Var.getOrThrow();
        if (orThrow == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Nullable
    public final Object registerClick(@NotNull String str, @NotNull AdObject adObject, @NotNull Continuation<? super Boolean> continuation) {
        WebViewContainer webViewContainer;
        cv9 lastInputEvent;
        InputEvent inputEvent;
        if (getMeasurementManager() == null) {
            return Boxing.boxBoolean(false);
        }
        AdPlayer adPlayer = adObject.getAdPlayer();
        if (adPlayer == null || (webViewContainer = adPlayer.getWebViewContainer()) == null || (lastInputEvent = webViewContainer.getLastInputEvent()) == null || (inputEvent = (InputEvent) lastInputEvent.getValue()) == null) {
            return Boxing.boxBoolean(false);
        }
        final v39 v39Var = new v39(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        MeasurementManager measurementManager = getMeasurementManager();
        if (measurementManager != null) {
            measurementManager.registerSource(getUri(str, adObject), inputEvent, xz8.c(this.dispatchers.getDefault()), new OutcomeReceiver() { // from class: com.unity3d.ads.core.domain.attribution.AndroidAttribution$registerClick$2$1
                public void onError(Exception error) {
                    error.getClass();
                    Continuation<Boolean> continuation2 = v39Var;
                    px8 px8Var = Result.Companion;
                    continuation2.resumeWith(Result.m806constructorimpl(Boolean.FALSE));
                }

                public void onResult(Object p0) {
                    p0.getClass();
                    Continuation<Boolean> continuation2 = v39Var;
                    px8 px8Var = Result.Companion;
                    continuation2.resumeWith(Result.m806constructorimpl(Boolean.TRUE));
                }
            });
        } else {
            px8 px8Var = Result.Companion;
            v39Var.resumeWith(Result.m806constructorimpl(Boxing.boxBoolean(false)));
        }
        Object orThrow = v39Var.getOrThrow();
        if (orThrow == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Nullable
    public final Object registerView(@NotNull String str, @NotNull AdObject adObject, @NotNull Continuation<? super Boolean> continuation) {
        if (getMeasurementManager() == null) {
            return Boxing.boxBoolean(false);
        }
        final v39 v39Var = new v39(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        MeasurementManager measurementManager = getMeasurementManager();
        if (measurementManager != null) {
            measurementManager.registerSource(getUri(str, adObject), null, xz8.c(this.dispatchers.getDefault()), new OutcomeReceiver() { // from class: com.unity3d.ads.core.domain.attribution.AndroidAttribution$registerView$2$1
                public void onError(Exception error) {
                    error.getClass();
                    Continuation<Boolean> continuation2 = v39Var;
                    px8 px8Var = Result.Companion;
                    continuation2.resumeWith(Result.m806constructorimpl(Boolean.FALSE));
                }

                public void onResult(Object p0) {
                    p0.getClass();
                    Continuation<Boolean> continuation2 = v39Var;
                    px8 px8Var = Result.Companion;
                    continuation2.resumeWith(Result.m806constructorimpl(Boolean.TRUE));
                }
            });
        } else {
            px8 px8Var = Result.Companion;
            v39Var.resumeWith(Result.m806constructorimpl(Boxing.boxBoolean(false)));
        }
        Object orThrow = v39Var.getOrThrow();
        if (orThrow == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    private final MeasurementManager getMeasurementManager() {
        return my5.e(this.measurementManager.getValue());
    }
}
