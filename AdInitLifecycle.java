package com.cms.ad.sdk.core;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.zg0;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J,\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014H&J\u001a\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000b\u001a\u00020\fH&J6\u0010\u0018\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014H&J\u001a\u0010\u0015\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u000b\u001a\u00020\fH&J4\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&J\u0018\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0010H&J*\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001c\u001a\u00020\u0010H&J.\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001a2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0!2\b\b\u0002\u0010\"\u001a\u00020\u001aH&J,\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u001a2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0!H&J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0014H&J\u0010\u0010'\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0014H&J\u0010\u0010(\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0014H&J\u0010\u0010)\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0014H&J\u0010\u0010*\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u001aH&¨\u0006,À\u0006\u0003"}, d2 = {"Lcom/cms/ad/sdk/core/AdInitLifecycle;", "", "appStart", "", "startType", "Lcom/cms/ad/sdk/api/Const$StartSdkType;", "startInitAdSdk", "context", "Landroid/content/Context;", "config", "Lcom/cms/ad/sdk/api/CmsSdkConfig;", "startTime", "", "endInitAdSdk", "endTime", "success", "", "adError", "Lcom/cms/ad/sdk/api/AdError;", "json", "Lorg/json/JSONObject;", "startInitChannel", "adServiceConfig", "Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;", "endInitChannel", "channelName", "", "startGetConfig", "retry", "endGetConfig", HandleInvocationsFromAdViewer.KEY_ACTION, NotificationCompat.CATEGORY_EVENT, "data", "", "eventName", "errorEvent", "type", NotificationCompat.CATEGORY_MESSAGE, "updateUserStart", "updateUserEnd", "updateDeviceStart", "updateDeviceEnd", "showAdPage", "pageName", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AdInitLifecycle {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void action$default(AdInitLifecycle adInitLifecycle, String str, Map map, String str2, int i2, Object obj) {
        if (obj != null) {
            zg0.v("Super calls with default arguments not supported in this target, function: action");
            return;
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        adInitLifecycle.action(str, map, str2);
    }

    static /* synthetic */ void endInitAdSdk$default(AdInitLifecycle adInitLifecycle, long j, boolean z, AdError adError, JSONObject jSONObject, int i2, Object obj) {
        if (obj != null) {
            zg0.v("Super calls with default arguments not supported in this target, function: endInitAdSdk");
            return;
        }
        if ((i2 & 8) != 0) {
            jSONObject = new JSONObject();
        }
        adInitLifecycle.endInitAdSdk(j, z, adError, jSONObject);
    }

    static /* synthetic */ void endInitChannel$default(AdInitLifecycle adInitLifecycle, AdServiceConfig adServiceConfig, long j, boolean z, AdError adError, JSONObject jSONObject, int i2, Object obj) {
        if (obj != null) {
            zg0.v("Super calls with default arguments not supported in this target, function: endInitChannel");
            return;
        }
        if ((i2 & 16) != 0) {
            jSONObject = new JSONObject();
        }
        adInitLifecycle.endInitChannel(adServiceConfig, j, z, adError, jSONObject);
    }

    void action(@NotNull String event, @NotNull Map<String, String> data, @NotNull String eventName);

    void appStart(@NotNull Const.StartSdkType startType);

    void endGetConfig(long endTime, boolean success, @Nullable AdError adError, boolean retry);

    void endInitAdSdk(long endTime, boolean success, @Nullable AdError adError, @NotNull JSONObject json);

    void endInitChannel(@Nullable AdServiceConfig adServiceConfig, long endTime, boolean success, @Nullable AdError adError, @NotNull JSONObject json);

    void endInitChannel(@Nullable String channelName, long startTime, long endTime, boolean success, @Nullable AdError adError);

    void errorEvent(@NotNull String type, @NotNull String msg, @NotNull Map<String, String> data);

    void showAdPage(@NotNull String pageName);

    void startGetConfig(long startTime, boolean retry);

    void startInitAdSdk(@NotNull Context context, @NotNull CmsSdkConfig config, long startTime);

    void startInitChannel(@Nullable AdServiceConfig adServiceConfig, long startTime);

    void startInitChannel(@Nullable String channelName, long startTime);

    void updateDeviceEnd(@NotNull JSONObject data);

    void updateDeviceStart(@NotNull JSONObject data);

    void updateUserEnd(@NotNull JSONObject data);

    void updateUserStart(@NotNull JSONObject data);
}
