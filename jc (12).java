package com.bytedance.sdk.openadsdk.ok.ycx;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.core.kgy;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class jc extends com.bytedance.sdk.component.ycx.pmi<JSONObject, JSONObject> {
    public static final HashSet<String> ycx = new HashSet<>(Arrays.asList("appInfo", "adInfo", "sendLog", "playable_style", "getTemplateInfo", "getTeMaiAds", "isViewable", "getScreenSize", "getCloseButtonInfo", "getVolume", "removeLoading", "sendReward", "subscribe_app_ad", "download_app_ad", "cancel_download_app_ad", "unsubscribe_app_ad", "landscape_click", "clickEvent", "renderDidFinish", "dynamicTrack", "skipVideo", "muteVideo", "changeVideoState", "getCurrentVideoState", "send_temai_product_ids", "getMaterialMeta", "endcard_load", "pauseWebView", "pauseWebViewTimers", "webview_time_track", "getDownloadStatus", "openPrivacy", "openAdLandPageLinks", "getNativeSiteCustomData", "close"));
    private final kgy zb;

    public jc(kgy kgyVar) {
        this.zb = kgyVar;
    }

    @Override // com.bytedance.sdk.component.ycx.dj
    @Nullable
    public JSONObject ycx(String str, @NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.ycx.lud ludVar) throws Exception {
        kgy.sya syaVar = new kgy.sya();
        syaVar.ycx = NotificationCompat.CATEGORY_CALL;
        syaVar.sya = str;
        syaVar.dj = jSONObject;
        return this.zb.ycx(syaVar, 3);
    }

    public static void ycx(com.bytedance.sdk.component.ycx.syc sycVar, kgy kgyVar) {
        sycVar.ycx(ycx, new jc(kgyVar));
    }
}
