package com.tiktok.appevents;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.crazymaple.eventtracking.ApmOkHttpEventUploader;
import com.crazymaple.eventtracking.TrackingParamKeys;
import com.crazymaple.im.config.CmImConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.edp.EDPConfig;
import com.tiktok.iap.TTInAppPurchaseWrapper;
import com.tiktok.util.HttpRequestUtil;
import com.tiktok.util.JSON;
import com.tiktok.util.LastSessionUtil;
import com.tiktok.util.SystemInfoUtil;
import com.tiktok.util.TTConst;
import com.tiktok.util.TTLogger;
import com.tiktok.util.TTUtil;
import com.tiktok.util.TimeUtil;
import com.tiktok.util.UrlConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
class TTRequest {
    private static final int MAX_EVENT_SIZE = 50;
    private static final Map<String, String> getHeadParamMap;
    private static final Map<String, String> headParamMap;
    private static final String TAG = "TTRequest";
    private static final TTLogger logger = new TTLogger(TAG, TikTokBusinessSdk.getLogLevel());
    private static int toBeSentRequests = 0;
    private static int failedRequests = 0;
    private static int successfulRequests = 0;
    private static final TreeSet<Long> allRequestIds = new TreeSet<>();
    private static final List<TTAppEvent> successfullySentRequests = new CopyOnWriteArrayList();

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        headParamMap = concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        getHeadParamMap = concurrentHashMap2;
        concurrentHashMap.put("Content-Type", ApmOkHttpEventUploader.CONTENT_TYPE_JSON);
        concurrentHashMap.put("Connection", "Keep-Alive");
        String str = "tiktok-business-android-sdk/1.6.1/" + TikTokBusinessSdk.getApiAvailableVersion();
        concurrentHashMap.put("User-Agent", str);
        concurrentHashMap2.put("Connection", "Keep-Alive");
        concurrentHashMap2.put("User-Agent", str);
        concurrentHashMap2.put("Content-Type", ApmOkHttpEventUploader.CONTENT_TYPE_JSON);
    }

    public static <T> List<List<T>> averageAssign(List<T> list, int i2) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            try {
                ArrayList arrayList2 = new ArrayList();
                int size = list.size();
                for (int i3 = 0; i3 < size; i3++) {
                    try {
                        arrayList2.add(list.get(i3));
                        if (arrayList2.size() >= i2 || i3 == size - 1) {
                            arrayList.add(arrayList2);
                            arrayList2 = new ArrayList();
                        }
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable unused2) {
                arrayList.add(list);
            }
        }
        return arrayList;
    }

    public static JSONObject buildConfigParams() {
        JSONObject jSONObjectBuild = JSON.build();
        try {
            JSON.putObject(jSONObjectBuild, MBridgeConstans.DYNAMIC_VIEW_WX_APP, getAppInfo());
            JSONObject jSONObjectBuild2 = JSON.build();
            JSON.putObject(jSONObjectBuild2, "platform", "Android");
            JSON.putObject(jSONObjectBuild2, "version", SystemInfoUtil.getAndroidVersion());
            if (TikTokBusinessSdk.isGaidCollectionEnabled()) {
                try {
                    JSON.putObject(jSONObjectBuild2, "gaid", TTIdentifierFactory.getGoogleAdIdInfo(TikTokBusinessSdk.getApplicationContext()).getAdId());
                } catch (Throwable unused) {
                }
            }
            JSON.putObject(jSONObjectBuild, "device", jSONObjectBuild2);
            if (TikTokBusinessSdk.isInSdkDebugMode().booleanValue()) {
                JSON.putObject(jSONObjectBuild, CmImConfig.ENV_DEBUG, "true");
            }
            JSONObject jSONObjectBuild3 = JSON.build();
            JSON.putObject(jSONObjectBuild3, "name", "tiktok/" + SystemInfoUtil.getLibraryName());
            JSON.putObject(jSONObjectBuild3, "version", SystemInfoUtil.getSDKVersion());
            JSON.putBoolean(jSONObjectBuild3, "smart_sdk_client_flag", TikTokBusinessSdk.isEdpEnable());
            JSON.putInt(jSONObjectBuild3, "auto_iap_track_config", TTInAppPurchaseWrapper.devAutoTrack);
            JSON.putObject(jSONObjectBuild, "library", jSONObjectBuild3);
        } catch (Throwable unused2) {
        }
        return jSONObjectBuild;
    }

    public static HttpRequestUtil.HttpResponse fetchDeferredDeeplinkWithCompletion() {
        return HttpRequestUtil.doPost(UrlConst.getDDLUrl(), headParamMap, TTRequestBuilder.ddlJson().toString(), false);
    }

    public static JSONObject getAppInfo() {
        JSONObject jSONObjectBuild = JSON.build();
        try {
            if (TikTokBusinessSdk.bothIdsProvided()) {
                JSON.putObject(jSONObjectBuild, "id", TikTokBusinessSdk.getAppId());
            }
            JSON.putObject(jSONObjectBuild, "name", SystemInfoUtil.getAppName());
            JSON.putObject(jSONObjectBuild, "namespace", SystemInfoUtil.getPackageName());
            JSON.putObject(jSONObjectBuild, "version", SystemInfoUtil.getAppVersionName());
            JSON.putObject(jSONObjectBuild, "build", SystemInfoUtil.getAppVersionCode() + "");
            JSON.putObject(jSONObjectBuild, "tiktok_app_id", TikTokBusinessSdk.getTTAppId());
            JSON.putObject(jSONObjectBuild, "app_session_id", SystemInfoUtil.getAppSessionId());
            LastSessionUtil.inject2RequestParam(jSONObjectBuild);
        } catch (Throwable unused) {
        }
        return jSONObjectBuild;
    }

    public static JSONObject getBusinessSDKConfig() {
        if (TextUtils.isEmpty(TikTokBusinessSdk.getTTAppId()) || TextUtils.isEmpty(TikTokBusinessSdk.getAppId())) {
            JSONObject jSONObjectBuild = JSON.build();
            JSON.putBoolean(jSONObjectBuild, EDPConfig.ConfigConst.ENABLE_SDK, false);
            logger.debug("config request return by appid or ttAppId", new Object[0]);
            return jSONObjectBuild;
        }
        JSONObject jSONObjectBuildConfigParams = buildConfigParams();
        String configUrl = UrlConst.getConfigUrl();
        try {
            String tTAppId = TikTokBusinessSdk.getTTAppId();
            Uri.Builder builderBuildUpon = Uri.parse(configUrl).buildUpon();
            if (tTAppId == null) {
                tTAppId = "";
            }
            configUrl = builderBuildUpon.appendQueryParameter("tiktok_app_id", tTAppId).appendQueryParameter("sdk_version", SystemInfoUtil.getSDKVersion()).appendQueryParameter("platform", "Android").appendQueryParameter("model", Build.MODEL).appendQueryParameter("app_version", SystemInfoUtil.getAppVersionName()).appendQueryParameter("os_version", SystemInfoUtil.getAndroidVersion()).appendQueryParameter("locale", SystemInfoUtil.getBcp47Language()).appendQueryParameter("namespace", SystemInfoUtil.getPackageName()).build().toString();
        } catch (Throwable unused) {
        }
        HttpRequestUtil.HttpResponse httpResponseDoPost = HttpRequestUtil.doPost(configUrl, getHeadParamMap, jSONObjectBuildConfigParams.toString(), false);
        if (httpResponseDoPost != null) {
            TTLogger tTLogger = logger;
            tTLogger.debug(httpResponseDoPost.url, new Object[0]);
            tTLogger.debug("code=" + String.valueOf(httpResponseDoPost.code), new Object[0]);
            tTLogger.debug("rsp=".concat(String.valueOf(httpResponseDoPost.body)), new Object[0]);
        }
        if (httpResponseDoPost == null || !httpResponseDoPost.isOK()) {
            return null;
        }
        return JSON.getJsonObject(httpResponseDoPost.body, "data");
    }

    public static JSONObject getDebugModeConfig() {
        try {
            HttpRequestUtil.HttpResponse httpResponseDoPost = HttpRequestUtil.doPost(UrlConst.getDebugModeUrl(), getHeadParamMap, buildConfigParams().toString(), false);
            if (httpResponseDoPost == null || !httpResponseDoPost.isOK()) {
                return null;
            }
            return JSON.getJsonObject(httpResponseDoPost.body, "data");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static synchronized List<TTAppEvent> getSuccessfullySentRequests() {
        return successfullySentRequests;
    }

    private static void notifyChange() {
        TikTokBusinessSdk.NetworkListener networkListener = TikTokBusinessSdk.networkListener;
        if (networkListener != null) {
            networkListener.onNetworkChange(toBeSentRequests, successfulRequests, failedRequests, allRequestIds.size() + TTAppEventsQueue.size(), successfullySentRequests.size());
        }
    }

    public static synchronized List<TTAppEvent> reportAppEvent(JSONObject jSONObject, List<TTAppEvent> list, boolean z) {
        try {
            TTUtil.checkThread(TAG);
            if (list != null && !list.isEmpty()) {
                toBeSentRequests = list.size();
                Iterator<TTAppEvent> it = list.iterator();
                while (it.hasNext()) {
                    allRequestIds.add(it.next().getUniqueId());
                }
                failedRequests = 0;
                successfulRequests = 0;
                notifyChange();
                String batchUrl = UrlConst.getBatchUrl();
                ArrayList arrayList = new ArrayList();
                Iterator it2 = averageAssign(list, 50).iterator();
                int size = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        TTLogger tTLogger = logger;
                        tTLogger.debug("Flushed %d events successfully", Integer.valueOf(successfulRequests));
                        if (!arrayList.isEmpty()) {
                            tTLogger.debug("Failed to flush %d events, will save them to disk", new Object[0]);
                        }
                        if (size != 0) {
                            tTLogger.debug("Failed to flush " + size + " events, will discard them", new Object[0]);
                            TTAppEventLogger.totalDumped = TTAppEventLogger.totalDumped + size;
                            TikTokBusinessSdk.DiskStatusListener diskStatusListener = TikTokBusinessSdk.diskListener;
                            if (diskStatusListener != null) {
                                diskStatusListener.onDumped(TTAppEventLogger.totalDumped);
                            }
                        }
                        tTLogger.debug("Failed to flush %d events in total", Integer.valueOf(failedRequests));
                        toBeSentRequests = 0;
                        failedRequests = 0;
                        successfulRequests = 0;
                        notifyChange();
                        return arrayList;
                    }
                    List list2 = (List) it2.next();
                    JSONArray jSONArrayBuildArr = JSON.buildArr();
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        JSONObject jSONObjectTransferJson = transferJson((TTAppEvent) it3.next());
                        if (jSONObjectTransferJson != null) {
                            JSON.putArr(jSONArrayBuildArr, jSONObjectTransferJson);
                        }
                    }
                    if (jSONArrayBuildArr.length() != 0) {
                        JSON.putObject(jSONObject, "batch", null);
                        try {
                            JSON.putObject(jSONObject, "batch", jSONArrayBuildArr);
                            HttpRequestUtil.HttpResponse httpResponseDoPost = HttpRequestUtil.doPost(batchUrl, headParamMap, jSONObject.toString());
                            if (z) {
                                return null;
                            }
                            if (httpResponseDoPost == null || !httpResponseDoPost.isOK()) {
                                arrayList.addAll(list2);
                                failedRequests += list2.size();
                            } else {
                                try {
                                    TTLogger tTLogger2 = logger;
                                    tTLogger2.debug("url=" + String.valueOf(batchUrl), new Object[0]);
                                    tTLogger2.debug("rsp=" + String.valueOf(httpResponseDoPost.body), new Object[0]);
                                    int i2 = httpResponseDoPost.code;
                                    if (TikTokBusinessSdk.isInSdkDebugMode().booleanValue() || i2 == TTConst.ApiErrorCodes.API_ERROR.code.intValue() || i2 == TTConst.ApiErrorCodes.PARTIAL_SUCCESS.code.intValue()) {
                                        size += list2.size();
                                        failedRequests += list2.size();
                                    } else if (i2 != 0) {
                                        arrayList.addAll(list2);
                                        failedRequests += list2.size();
                                    } else {
                                        successfulRequests += list2.size();
                                        successfullySentRequests.addAll(list2);
                                    }
                                } catch (Throwable th) {
                                    failedRequests += list2.size();
                                    arrayList.addAll(list2);
                                    TTCrashHandler.handleCrash(TAG, th, 2);
                                }
                            }
                            notifyChange();
                        } catch (Throwable th2) {
                            if (!z) {
                                arrayList.addAll(list2);
                            }
                            TTCrashHandler.handleCrash(TAG, th2, 2);
                        }
                    }
                }
            }
            return new ArrayList();
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public static HttpRequestUtil.HttpResponse reportMonitorEvent(JSONObject jSONObject) {
        return HttpRequestUtil.doPost(UrlConst.getMonitorUrl(), headParamMap, jSONObject.toString());
    }

    private static JSONObject transferJson(TTAppEvent tTAppEvent) {
        if (tTAppEvent == null) {
            return null;
        }
        try {
            JSONObject jSONObjectBuild = JSON.build();
            JSON.putObject(jSONObjectBuild, "event_id", UUID.randomUUID());
            JSON.putObject(jSONObjectBuild, "tt_event_id", TextUtils.isEmpty(tTAppEvent.getEventId()) ? "" : tTAppEvent.getEventId());
            JSON.putObject(jSONObjectBuild, "type", tTAppEvent.getType());
            if (tTAppEvent.getEventName() != null) {
                JSON.putObject(jSONObjectBuild, NotificationCompat.CATEGORY_EVENT, tTAppEvent.getEventName());
            }
            JSON.putObject(jSONObjectBuild, "timestamp", TimeUtil.getISO8601Timestamp(tTAppEvent.getTimeStamp()));
            if (TikTokBusinessSdk.isInSdkLDUMode().booleanValue()) {
                JSON.putBoolean(jSONObjectBuild, "limited_data_use", true);
            }
            JSONObject jSONObjectBuild2 = JSON.build(tTAppEvent.getPropertiesJson());
            if (jSONObjectBuild2 != null && jSONObjectBuild2.length() > 0) {
                JSON.putObject(jSONObjectBuild, TrackingParamKeys.PROPERTIES, jSONObjectBuild2);
            }
            JSON.putObject(jSONObjectBuild, "context", TTRequestBuilder.getContextForApi(tTAppEvent));
            ReferrerInfo installReferrer = SystemInfoUtil.getInstallReferrer();
            if (installReferrer != null) {
                JSON.putLong(jSONObjectBuild, "gp_referrer_install_ts", installReferrer.getGpReferrerInstallTs());
                JSON.putLong(jSONObjectBuild, "gp_referrer_click_ts", installReferrer.getGpReferrerClickTs());
            }
            String screenShot = tTAppEvent.getScreenShot();
            if (!TextUtils.isEmpty(screenShot)) {
                JSON.putObject(jSONObjectBuild, "screenshot", screenShot);
            }
            return jSONObjectBuild;
        } catch (Throwable th) {
            TTCrashHandler.handleCrash(TAG, th, 2);
            return null;
        }
    }
}
