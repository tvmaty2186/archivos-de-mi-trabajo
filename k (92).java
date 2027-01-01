package com.applovin.impl.sdk;

import android.os.Bundle;
import android.view.View;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorPublisher;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.a4;
import com.applovin.impl.c3;
import com.applovin.impl.c5;
import com.applovin.impl.communicator.CommunicatorMessageImpl;
import com.applovin.impl.f3;
import com.applovin.impl.g3;
import com.applovin.impl.h3;
import com.applovin.impl.i6;
import com.applovin.impl.k8;
import com.applovin.impl.l3;
import com.applovin.impl.n5;
import com.applovin.impl.n7;
import com.applovin.impl.o0;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.u7;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.facebook.AccessToken;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import defpackage.k5c;
import defpackage.yz0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class k implements AppLovinCommunicatorSubscriber, AppLovinCommunicatorPublisher {
    private final l a;
    private final AppLovinCommunicator b;

    public k(l lVar) {
        this.a = lVar;
        AppLovinCommunicator appLovinCommunicator = AppLovinCommunicator.getInstance(l.p());
        this.b = appLovinCommunicator;
        if (((Boolean) lVar.a(c5.A7)).booleanValue()) {
            appLovinCommunicator.a(lVar);
            appLovinCommunicator.subscribe(this, n7.a);
        }
    }

    public void a(JSONObject jSONObject, boolean z) {
        if (b("safedk_init") && com.applovin.impl.j.c()) {
            Bundle bundle = new Bundle();
            bundle.putString(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.a.k0());
            bundle.putString("applovin_random_token", this.a.j0());
            bundle.putString("compass_random_token", this.a.v());
            bundle.putString("device_type", AppLovinSdkUtils.isTablet(l.p()) ? "tablet" : "phone");
            bundle.putString("init_success", String.valueOf(z));
            bundle.putParcelableArrayList("installed_mediation_adapters", JsonUtils.toBundle(a4.b(this.a)));
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "communicator_settings", (JSONObject) null);
            Bundle bundle2 = (Bundle) bundle.clone();
            bundle2.putString(AccessToken.USER_ID_KEY, this.a.z0().e());
            JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONObject2, "safedk_settings", new JSONObject());
            if (!((Boolean) this.a.a(c5.B7)).booleanValue()) {
                JSONObject jSONObject4 = new JSONObject();
                JsonUtils.putBoolean(jSONObject4, "deactivated", true);
                JsonUtils.putJSONObject(jSONObject3, "safeDKDeactivation", jSONObject4);
            }
            bundle2.putBundle("settings", JsonUtils.toBundle(jSONObject3));
            this.a.Q();
            if (p.a()) {
                this.a.Q().a("CommunicatorService", "Sending \"safedk_init\" message: " + bundle);
            }
            a(bundle2, "safedk_init");
        }
    }

    public void b(c3 c3Var, String str) {
        if (b("max_ad_events")) {
            Bundle bundleA = a(c3Var);
            bundleA.putString("type", str);
            this.a.Q();
            if (p.a()) {
                this.a.Q().a("CommunicatorService", "Sending \"max_ad_events\" message: " + bundleA);
            }
            a(bundleA, "max_ad_events");
        }
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "applovin_sdk";
    }

    /* JADX WARN: Code duplicated, block: B:42:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:43:0x0202  */
    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        Map<String, Object> map;
        JSONObject jSONObject;
        Map<String, Object> map2;
        if (((Boolean) this.a.a(c5.A7)).booleanValue()) {
            if ("send_http_request".equalsIgnoreCase(appLovinCommunicatorMessage.getTopic())) {
                Bundle messageData = appLovinCommunicatorMessage.getMessageData();
                Map<String, String> stringMap = BundleUtils.toStringMap(messageData.getBundle("query_params"));
                Map<String, Object> map3 = BundleUtils.toMap(messageData.getBundle("post_body"));
                Map<String, String> stringMap2 = BundleUtils.toStringMap(messageData.getBundle("headers"));
                String string = messageData.getString("id", "");
                if (!map3.containsKey(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY)) {
                    map3.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.a.k0());
                }
                this.a.h0().e(new com.applovin.impl.sdk.network.d.b().d(messageData.getString("url")).a(messageData.getString("backup_url")).b(stringMap).c(map3).a(stringMap2).a(((Boolean) this.a.a(c5.x5)).booleanValue()).b(string).a());
                return;
            }
            if (!"send_http_request_v2".equalsIgnoreCase(appLovinCommunicatorMessage.getTopic())) {
                if ("set_ad_request_query_params".equalsIgnoreCase(appLovinCommunicatorMessage.getTopic())) {
                    this.a.l().addCustomQueryParams(u7.a((Map) BundleUtils.toMap(appLovinCommunicatorMessage.getMessageData())));
                    return;
                } else if ("set_ad_request_post_body".equalsIgnoreCase(appLovinCommunicatorMessage.getTopic())) {
                    this.a.l().setCustomPostBody(BundleUtils.toJSONObject(appLovinCommunicatorMessage.getMessageData()));
                    return;
                } else {
                    if ("set_mediate_request_post_body_data".equalsIgnoreCase(appLovinCommunicatorMessage.getTopic())) {
                        this.a.Z().setCustomPostBodyData(BundleUtils.toJSONObject(appLovinCommunicatorMessage.getMessageData()));
                        return;
                    }
                    return;
                }
            }
            Bundle messageData2 = appLovinCommunicatorMessage.getMessageData();
            String string2 = messageData2.getString("http_method", "POST");
            boolean zContainsKey = messageData2.containsKey("timeout_sec");
            TimeUnit timeUnit = TimeUnit.SECONDS;
            long millis = zContainsKey ? timeUnit.toMillis(messageData2.getLong("timeout_sec")) : ((Long) this.a.a(c5.t3)).longValue();
            int i2 = messageData2.getInt("retry_count", ((Integer) this.a.a(c5.u3)).intValue());
            long millis2 = messageData2.containsKey("retry_delay_sec") ? timeUnit.toMillis(messageData2.getLong("retry_delay_sec")) : ((Long) this.a.a(c5.v3)).longValue();
            Map<String, String> stringMap3 = BundleUtils.toStringMap(messageData2.getBundle("query_params"));
            if (!"GET".equalsIgnoreCase(string2)) {
                map = BundleUtils.toMap(messageData2.getBundle("post_body"));
                if (messageData2.getBoolean("include_data_collector_info", true)) {
                    Map mapH = this.a.B().H();
                    Map mapP = this.a.B().p();
                    if (mapP.containsKey("idfv") && mapP.containsKey("idfv_scope")) {
                        String str = (String) mapP.get("idfv");
                        Integer num = (Integer) mapP.get("idfv_scope");
                        num.getClass();
                        mapP.remove("idfv");
                        mapP.remove("idfv_scope");
                        mapH.put("idfv", str);
                        mapH.put("idfv_scope", num);
                    }
                    mapH.put("server_installed_at", this.a.a(c5.o));
                    mapH.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.a.k0());
                    map.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, mapH);
                    map.put("device", mapP);
                }
                com.applovin.impl.sdk.network.a.C0032a c0032aA = com.applovin.impl.sdk.network.a.a(this.a).b(messageData2.getString("url")).a(messageData2.getString("backup_url")).b(stringMap3).c(string2).a((Map) BundleUtils.toStringMap(messageData2.getBundle("headers")));
                if (map != null) {
                    jSONObject = new JSONObject(map);
                } else {
                    jSONObject = null;
                }
                this.a.s0().a((n5) new o0(appLovinCommunicatorMessage.getPublisherId(), c0032aA.a(jSONObject).c((int) millis).a(i2).b((int) millis2).a((Object) new JSONObject()).a(messageData2.getBoolean("is_encoding_enabled", false)).a(), this.a), i6.b.OTHER);
            }
            if (messageData2.getBoolean("include_data_collector_info", true)) {
                map2 = null;
                stringMap3.putAll(BundleUtils.toStringMap(CollectionUtils.toBundle(this.a.B().a((Map) null, false, false))));
            } else {
                map2 = null;
            }
            map = map2;
            i2 = i2;
            com.applovin.impl.sdk.network.a.C0032a c0032aA2 = com.applovin.impl.sdk.network.a.a(this.a).b(messageData2.getString("url")).a(messageData2.getString("backup_url")).b(stringMap3).c(string2).a((Map) BundleUtils.toStringMap(messageData2.getBundle("headers")));
            if (map != null) {
                jSONObject = new JSONObject(map);
            } else {
                jSONObject = null;
            }
            this.a.s0().a((n5) new o0(appLovinCommunicatorMessage.getPublisherId(), c0032aA2.a(jSONObject).c((int) millis).a(i2).b((int) millis2).a((Object) new JSONObject()).a(messageData2.getBoolean("is_encoding_enabled", false)).a(), this.a), i6.b.OTHER);
        }
    }

    public void b(String str, String str2) {
        if (b("user_info") && com.applovin.impl.j.c()) {
            Bundle bundle = new Bundle(2);
            bundle.putString(AccessToken.USER_ID_KEY, StringUtils.emptyIfNull(str));
            bundle.putString("applovin_random_token", str2);
            a(bundle, "user_info");
        }
    }

    public void b(c3 c3Var) {
        if (b("max_revenue_events")) {
            Bundle bundleA = a(c3Var);
            bundleA.putAll(JsonUtils.toBundle(c3Var.S()));
            bundleA.putString("country_code", this.a.w().getCountryCode());
            a(bundleA, "max_revenue_events");
        }
    }

    public void b(List list) {
        if (b("test_mode_networks_updated")) {
            if (list == null || list.isEmpty()) {
                a(Bundle.EMPTY, "test_mode_networks_updated");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("test_mode_networks", new ArrayList<>(list));
            a(bundle, "test_mode_networks_updated");
        }
    }

    private boolean b(String str) {
        if (((Boolean) this.a.a(c5.A7)).booleanValue()) {
            return this.a.c(c5.z7).contains(str) || this.b.hasSubscriber(str);
        }
        return false;
    }

    public void a(c3 c3Var, String str) {
        if (b("ad_callback_blocked_after_hidden")) {
            Bundle bundleA = a(c3Var);
            bundleA.putString("callback_name", str);
            a(bundleA, "ad_callback_blocked_after_hidden");
        }
    }

    public void a(MaxAdapter.InitializationStatus initializationStatus, String str) {
        if (b("adapter_initialization_status")) {
            Bundle bundleF = k5c.f("adapter_class", str);
            bundleF.putInt("init_status", initializationStatus.getCode());
            a(bundleF, "adapter_initialization_status");
        }
    }

    public void a() {
        if (b("privacy_setting_updated")) {
            a(new Bundle(), "privacy_setting_updated");
        }
    }

    public void a(String str, String str2) {
        if (b("network_sdk_version_updated")) {
            a(yz0.c("adapter_class", str2, "sdk_version", str), "network_sdk_version_updated");
        }
    }

    public void a(List list) {
        if (b("live_networks_updated")) {
            if (list == null || list.isEmpty()) {
                a(Bundle.EMPTY, "live_networks_updated");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("live_networks", new ArrayList<>(list));
            a(bundle, "live_networks_updated");
        }
    }

    public void a(String str, String str2, String str3) {
        if (b("responses")) {
            String strMaybeConvertToIndentedString = JsonUtils.maybeConvertToIndentedString(str3, 2);
            String strMaybeConvertToIndentedString2 = JsonUtils.maybeConvertToIndentedString(str, 2);
            Bundle bundleC = yz0.c("request_url", str2, "request_body", strMaybeConvertToIndentedString);
            bundleC.putString("response", strMaybeConvertToIndentedString2);
            a(bundleC, "responses");
        }
    }

    public void a(String str, String str2, int i2, Object obj, String str3, boolean z) {
        if (b("receive_http_response")) {
            Bundle bundleC = yz0.c("id", str, "url", str2);
            bundleC.putInt("code", i2);
            bundleC.putBundle(TtmlNode.TAG_BODY, JsonUtils.toBundle(obj));
            bundleC.putBoolean("success", z);
            BundleUtils.putString("error_message", str3, bundleC);
            a(bundleC, "receive_http_response");
        }
    }

    public void a(Bundle bundle, String str) {
        if (b(str)) {
            this.b.getMessagingService().publish(CommunicatorMessageImpl.create(bundle, str, this, this.a.c(c5.z7).contains(str)));
        }
    }

    public boolean a(String str) {
        return n7.a.contains(str);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00a0  */
    private Bundle a(c3 c3Var) {
        View viewV0;
        Bundle bundle = new Bundle();
        bundle.putString("id", c3Var.T());
        bundle.putString("network_name", c3Var.c());
        bundle.putString("max_ad_unit_id", c3Var.getAdUnitId());
        bundle.putString("third_party_ad_placement_id", c3Var.U());
        bundle.putString("ad_format", c3Var.getFormat().getLabel());
        BundleUtils.putStringIfValid(CampaignEx.JSON_KEY_CREATIVE_ID, c3Var.getCreativeId(), bundle);
        BundleUtils.putStringIfValid("adomain", c3Var.v(), bundle);
        BundleUtils.putStringIfValid("dsp_name", c3Var.getDspName(), bundle);
        if ("CUSTOM_NETWORK_SDK".equalsIgnoreCase(c3Var.c())) {
            bundle.putString("custom_sdk_network_name", c3Var.getNetworkName());
        }
        bundle.putAll(JsonUtils.toBundle(c3Var.y()));
        if (c3Var instanceof l3) {
            if (c3Var instanceof f3) {
                viewV0 = ((f3) c3Var).z();
            } else if (c3Var instanceof h3) {
                h3 h3Var = (h3) c3Var;
                if (h3Var.A0()) {
                    viewV0 = null;
                } else {
                    viewV0 = h3Var.v0() != null ? h3Var.v0() : h3Var.w0();
                }
            } else {
                viewV0 = null;
            }
            bundle.putString("ad_view", viewV0 != null ? k8.a(viewV0) : "N/A");
            return bundle;
        }
        if (c3Var instanceof g3) {
            Bundle bundle2 = ((g3) c3Var).t0().getBundle("applovin_ad_view_info");
            bundle.putString("ad_view", BundleUtils.getString("ad_view_address", "N/A", bundle2));
            bundle.putString("video_view", BundleUtils.getString("video_view_address", "N/A", bundle2));
        }
        return bundle;
    }
}
