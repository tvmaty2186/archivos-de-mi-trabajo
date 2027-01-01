package com.cms.ad.sdk.core;

import android.app.Application;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.cms.ad.sdk.api.AdError;
import com.cms.ad.sdk.api.CmsSdkConfig;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.cache.AdUnitCacheManager;
import com.cms.ad.sdk.report.ReportManager;
import com.cms.ad.sdk.report.ReportManagerKt;
import com.cms.ad.sdk.serviceconfig.AdServiceConfig;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.ki1;
import defpackage.qub;
import defpackage.t76;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.b;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000W\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\u0002\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J*\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u001a\u0010\u0004\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J4\u0010\u0019\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u001a\u0010\u0004\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J4\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0018\u0010\u0005\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0012H\u0016J*\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001c\u001a\u00020\u0012H\u0016J,\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001b2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0!2\u0006\u0010\"\u001a\u00020\u001bH\u0016J,\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u001b2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0!H\u0016J\u0010\u0010&\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0016H\u0016J\u0010\u0010'\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0016H\u0016J\u0010\u0010(\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0016H\u0016J\u0010\u0010)\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0016H\u0016J\u0010\u0010*\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u001bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"com/cms/ad/sdk/core/AdSdkCore$adInitLifecycle$1", "Lcom/cms/ad/sdk/core/AdInitLifecycle;", "startInitAdSdk", "", "startInitChannel", "startGetConfig", "appStart", "", "startType", "Lcom/cms/ad/sdk/api/Const$StartSdkType;", "context", "Landroid/content/Context;", "config", "Lcom/cms/ad/sdk/api/CmsSdkConfig;", "startTime", "endInitAdSdk", "endTime", "success", "", "adError", "Lcom/cms/ad/sdk/api/AdError;", "json", "Lorg/json/JSONObject;", "adServiceConfig", "Lcom/cms/ad/sdk/serviceconfig/AdServiceConfig;", "endInitChannel", "channelName", "", "retry", "endGetConfig", HandleInvocationsFromAdViewer.KEY_ACTION, NotificationCompat.CATEGORY_EVENT, "data", "", "eventName", "errorEvent", "type", NotificationCompat.CATEGORY_MESSAGE, "updateUserStart", "updateUserEnd", "updateDeviceStart", "updateDeviceEnd", "showAdPage", "pageName", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdSdkCore$adInitLifecycle$1 implements AdInitLifecycle {
    private long startGetConfig;
    private long startInitAdSdk;
    private long startInitChannel;

    @Override // com.cms.ad.sdk.core.AdInitLifecycle
    public void action(String event, Map<String, String> data, String eventName) {
        event.getClass();
        data.getClass();
        eventName.getClass();
        if (eventName.length() == 0) {
            ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_ACTION, b.h(new Pair(HandleInvocationsFromAdViewer.KEY_ACTION, event), new Pair("data", data)));
        } else {
            ReportManager.INSTANCE.getInstance().addPoint(eventName, t76.c(new Pair("data", data)));
        }
    }

    @Override // com.cms.ad.sdk.core.AdInitLifecycle
    public void appStart(Const.StartSdkType startType) {
        startType.getClass();
        if (AdSdkCore.INSTANCE.getInitState() == Const.InitType.SUCCESS) {
            ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_APP_START, t76.c(new Pair("start_type", startType.getValue())));
        } else {
            ReportManagerKt.setAppStartPair(new Pair(ReportManager.EVENT_SDK_C_APP_START, qub.n("start_type", startType.getValue())));
        }
        if (startType == Const.StartSdkType.COLD) {
            AdSdkCoreKt.setStartCold(true);
            AdUnitCacheManager.INSTANCE.setFastAdUnitShow(false);
        }
    }

    @Override // com.cms.ad.sdk.core.AdInitLifecycle
    public void endGetConfig(long endTime, boolean success, AdError adError, boolean retry) {
        if (success) {
            ki1.C(AdSdkCoreKt.getCoroutineIOScope(), null, null, new AdSdkCore$adInitLifecycle$1$endGetConfig$1(endTime, this, retry, null), 3);
        } else {
            ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_GET_INIT_CONFIG_END, b.h(new Pair("code", String.valueOf(adError != null ? Integer.valueOf(adError.getCode()) : null)), new Pair(NotificationCompat.CATEGORY_MESSAGE, String.valueOf(adError != null ? adError.getMessage() : null)), new Pair("duration", String.valueOf(endTime - this.startGetConfig)), new Pair("is_retry", Integer.valueOf(retry ? 2 : 1))));
        }
    }

    @Override // com.cms.ad.sdk.core.AdInitLifecycle
    public void endInitAdSdk(long endTime, boolean success, AdError adError, JSONObject json) {
        json.getClass();
        if (success) {
            ReportManager companion = ReportManager.INSTANCE.getInstance();
            Pair pair = new Pair("code", "200");
            Pair pair2 = new Pair("duration", String.valueOf(endTime - this.startInitAdSdk));
            AdServiceConfig adServiceConfig = AdSdkCore.INSTANCE.getAdServiceConfig();
            companion.addPoint(ReportManager.EVENT_SDK_C_INIT_END, b.h(pair, pair2, new Pair(ReportManager.KEY_SLOT_CHANNEL_NAME, String.valueOf(adServiceConfig != null ? adServiceConfig.getChannelNameEnable() : null)), new Pair("data", json)));
            return;
        }
        ReportManager companion2 = ReportManager.INSTANCE.getInstance();
        Pair pair3 = new Pair("code", String.valueOf(adError != null ? Integer.valueOf(adError.getCode()) : null));
        Pair pair4 = new Pair(NotificationCompat.CATEGORY_MESSAGE, String.valueOf(adError != null ? adError.getMessage() : null));
        Pair pair5 = new Pair("duration", String.valueOf(endTime - this.startInitAdSdk));
        AdServiceConfig adServiceConfig2 = AdSdkCore.INSTANCE.getAdServiceConfig();
        companion2.addPoint(ReportManager.EVENT_SDK_C_INIT_END, b.h(pair3, pair4, pair5, new Pair(ReportManager.KEY_SLOT_CHANNEL_NAME, String.valueOf(adServiceConfig2 != null ? adServiceConfig2.getChannelNameEnable() : null)), new Pair("data", json)));
    }

    @Override // com.cms.ad.sdk.core.AdInitLifecycle
    public void endInitChannel(AdServiceConfig adServiceConfig, long endTime, boolean success, AdError adError, JSONObject json) {
        json.getClass();
        if (success) {
            ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_INIT_MEDIATION_END, b.h(new Pair("code", "200"), new Pair("duration", String.valueOf(endTime - this.startInitChannel)), new Pair(ReportManager.KEY_SLOT_CHANNEL_NAME, String.valueOf(adServiceConfig != null ? adServiceConfig.getChannelName() : null)), new Pair("data", json)));
        } else {
            ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_INIT_MEDIATION_END, b.h(new Pair("code", String.valueOf(adError != null ? Integer.valueOf(adError.getCode()) : null)), new Pair(NotificationCompat.CATEGORY_MESSAGE, String.valueOf(adError != null ? adError.getMessage() : null)), new Pair("duration", String.valueOf(endTime - this.startInitChannel)), new Pair(ReportManager.KEY_SLOT_CHANNEL_NAME, String.valueOf(adServiceConfig != null ? adServiceConfig.getChannelName() : null)), new Pair("data", json)));
        }
    }

    @Override // com.cms.ad.sdk.core.AdInitLifecycle
    public void errorEvent(String type, String msg, Map<String, String> data) {
        type.getClass();
        msg.getClass();
        data.getClass();
        ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_ERROR_EVENT, b.h(new Pair("type", type), new Pair(NotificationCompat.CATEGORY_MESSAGE, msg), new Pair("data", data)));
    }

    @Override // com.cms.ad.sdk.core.AdInitLifecycle
    public void showAdPage(String pageName) {
        pageName.getClass();
        ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SHOW_AD_PAGE, t76.c(new Pair("page_name", pageName)));
    }

    @Override // com.cms.ad.sdk.core.AdInitLifecycle
    public void startGetConfig(long startTime, boolean retry) {
        this.startGetConfig = startTime;
        ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_GET_INIT_CONFIG_START, t76.c(new Pair("is_retry", Integer.valueOf(retry ? 2 : 1))));
    }

    @Override // com.cms.ad.sdk.core.AdInitLifecycle
    public void startInitAdSdk(Context context, CmsSdkConfig config, long startTime) {
        context.getClass();
        config.getClass();
        this.startInitAdSdk = startTime;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        AdSdkCoreKt.setApplicationContext((Application) applicationContext);
        ReportManager.addPoint$default(ReportManager.INSTANCE.getInstance(), ReportManager.EVENT_SDK_C_INIT_START, null, 2, null);
    }

    @Override // com.cms.ad.sdk.core.AdInitLifecycle
    public void startInitChannel(AdServiceConfig adServiceConfig, long startTime) {
        this.startInitChannel = startTime;
        ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_INIT_MEDIATION_START, t76.c(new Pair(ReportManager.KEY_SLOT_CHANNEL_NAME, String.valueOf(adServiceConfig != null ? adServiceConfig.getChannelName() : null))));
    }

    @Override // com.cms.ad.sdk.core.AdInitLifecycle
    public void updateDeviceEnd(JSONObject data) {
        data.getClass();
        ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_UPDATE_DEVICE_INFO_END, t76.c(new Pair("data", data)));
    }

    @Override // com.cms.ad.sdk.core.AdInitLifecycle
    public void updateDeviceStart(JSONObject data) {
        data.getClass();
        ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_UPDATE_DEVICE_INFO_START, t76.c(new Pair("data", data)));
    }

    @Override // com.cms.ad.sdk.core.AdInitLifecycle
    public void updateUserEnd(JSONObject data) {
        data.getClass();
        ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_UPDATE_USER_INFO_END, t76.c(new Pair("data", data)));
    }

    @Override // com.cms.ad.sdk.core.AdInitLifecycle
    public void updateUserStart(JSONObject data) {
        data.getClass();
        ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_UPDATE_USER_INFO_START, t76.c(new Pair("data", data)));
    }

    @Override // com.cms.ad.sdk.core.AdInitLifecycle
    public void startInitChannel(String channelName, long startTime) {
        ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_INIT_MEDIATION_START, t76.c(new Pair(ReportManager.KEY_SLOT_CHANNEL_NAME, String.valueOf(channelName))));
    }

    @Override // com.cms.ad.sdk.core.AdInitLifecycle
    public void endInitChannel(String channelName, long startTime, long endTime, boolean success, AdError adError) {
        LinkedHashMap linkedHashMapI = b.i(new Pair("duration", String.valueOf(endTime - startTime)), new Pair(ReportManager.KEY_SLOT_CHANNEL_NAME, String.valueOf(channelName)));
        if (success) {
            linkedHashMapI.put("code", "200");
        } else {
            linkedHashMapI.put("code", String.valueOf(adError != null ? Integer.valueOf(adError.getCode()) : null));
            linkedHashMapI.put(NotificationCompat.CATEGORY_MESSAGE, String.valueOf(adError != null ? adError.getMessage() : null));
        }
        ReportManager.INSTANCE.getInstance().addPoint(ReportManager.EVENT_SDK_C_INIT_MEDIATION_END, linkedHashMapI);
    }
}
