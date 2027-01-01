package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest;
import com.bytedance.sdk.openadsdk.api.init.PAGBidCallback;
import com.bytedance.sdk.openadsdk.api.init.PAGBidError;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.PlayerErrorConstant;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj extends rmy {
    private static volatile ArrayList<String> ycx;
    private int zb = 12288;

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject ea(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("adx_id", str);
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "eecpkQqybvOPQdJTqxSuLUnvOZoR", "XOsjkBG9fcKlUsNPjQ==", 229);
            return jSONObject;
        }
    }

    private void fby(final String str) {
        try {
            com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.dj.1
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVar = new com.bytedance.sdk.openadsdk.pmi.zb.ycx();
                    ycxVar.zb("bidding_token");
                    ycxVar.lud("new");
                    ycxVar.ul(dj.this.ea(str).toString());
                    return ycxVar;
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "eecpkQqybvOPQdJTqxSuLUnvOZoR", "Ses9mhGoXciLT9l7jRis", 186);
            com.bytedance.sdk.component.utils.htf.sya("BiddingTokenGenerator", th.getMessage());
        }
    }

    private void jc(final String str) {
        try {
            com.bytedance.sdk.openadsdk.pmi.sya.zb(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.dj.3
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVar = new com.bytedance.sdk.openadsdk.pmi.zb.ycx();
                    ycxVar.zb("bidding_token");
                    ycxVar.lud("new");
                    ycxVar.ul(dj.this.ea(str).toString());
                    return ycxVar;
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "eecpkQqybvOPQdJTqxSuLUnvOZoR", "Ses9mhGoXciLT9lumRKjLUj9", Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE);
            com.bytedance.sdk.component.utils.htf.sya("BiddingTokenGenerator", th.getMessage());
        }
    }

    private void jw(final String str) {
        try {
            com.bytedance.sdk.openadsdk.pmi.sya.ycx(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.dj.2
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVar = new com.bytedance.sdk.openadsdk.pmi.zb.ycx();
                    ycxVar.zb("bidding_token");
                    ycxVar.lud("new");
                    ycxVar.ul(dj.this.ea(str).toString());
                    return ycxVar;
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "eecpkQqybvOPQdJTqxSuLUnvOZoR", "Ses9mhGoXciLT9lumBCyPA==", 203);
            com.bytedance.sdk.component.utils.htf.sya("BiddingTokenGenerator", th.getMessage());
        }
    }

    private static void ycx(JSONObject jSONObject, PAGBiddingRequest pAGBiddingRequest, String str) throws Throwable {
        jSONObject.put("is_init", syc.lud() ? 1 : 0);
        String strJw = pmi.dj().jw();
        String strBhi = pmi.dj().bhi();
        if (strJw != null && strBhi != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("version", strJw);
            jSONObject2.put("param", strBhi);
            jSONObject.put("abtest", jSONObject2);
        }
        jSONObject.put(Keys.Auth.LANGUAGE, ry.zb());
        jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
        jSONObject.put(CampaignEx.JSON_KEY_PACKAGE_NAME, com.bytedance.sdk.openadsdk.utils.oby.lt());
        if (pAGBiddingRequest != null) {
            jSONObject.put("user_data", dv.ycx(TextUtils.isEmpty(pAGBiddingRequest.getSlotId()) ? null : new AdSlot.Builder().setCodeId(pAGBiddingRequest.getSlotId()).build()));
        }
        jSONObject.put(CampaignEx.JSON_KEY_ST_TS, System.currentTimeMillis() / 1000);
        String strZb = com.bytedance.sdk.openadsdk.uh.dj.ycx.zb("ttopenadsdk", PglSSConfig.CUSTOMINFO_KEY_IPV6, "");
        if (strZb.isEmpty()) {
            String strZb2 = com.bytedance.sdk.openadsdk.uh.dj.ycx.zb("ttopenadsdk", "key_ipv4", "");
            if (!strZb2.isEmpty()) {
                jSONObject.put("ipv4", strZb2);
            }
        } else {
            jSONObject.put("ipv6", strZb);
        }
        jSONObject.put("adx_id", str);
        jSONObject.put("target_region", pmi.dj().pg());
        com.bytedance.sdk.openadsdk.thx.ycx.zb.ycx.ycx().ycx(jSONObject);
        String strYcx = ry.ycx(pmi.ycx());
        if (!TextUtils.isEmpty(strYcx)) {
            try {
                jSONObject.put("did", Long.parseLong(strYcx));
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "eecpkQqybvOPQdJTqxSuLUnvOZoR", "WuopsQKoaPOPaN5ZiBiuL2/hJpAN", Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE);
            }
        }
        if (pAGBiddingRequest != null) {
            jSONObject.put("banner", rmy.ycx(pAGBiddingRequest));
        }
        com.bytedance.sdk.openadsdk.core.settings.ea eaVarDj = pmi.dj();
        jSONObject.put("app_reg", com.bytedance.sdk.openadsdk.core.ea.zb.ycx().lt() ? 1 : 0);
        Context contextYcx = pmi.ycx();
        jSONObject.put("apk-sign", com.bytedance.sdk.openadsdk.common.sya.jw());
        jSONObject.put("screen_scale", dc.ul(contextYcx));
        jSONObject.put("app_set_id_scope", com.bytedance.sdk.openadsdk.core.settings.dj.zb());
        jSONObject.put("app_set_id", com.bytedance.sdk.openadsdk.core.settings.dj.sya());
        jSONObject.put("installed_source", com.bytedance.sdk.openadsdk.core.settings.dj.dj());
        jSONObject.put("app_running_time", (System.currentTimeMillis() - syc.ycx()) / 1000);
        jSONObject.put("js_render_ver", com.bytedance.sdk.openadsdk.core.jc.ry.sya());
        jSONObject.put("js_render_v3_ver", com.bytedance.sdk.openadsdk.core.jc.ry.dj());
        jSONObject.put("gp_v_name", DeviceUtils.lud(contextYcx));
        jSONObject.put("gp_v_code", DeviceUtils.lt(contextYcx));
        jSONObject.put("vendor", Build.MANUFACTURER);
        jSONObject.put("model", Build.MODEL);
        jSONObject.put("user_agent_device", com.bytedance.sdk.openadsdk.utils.oby.zb());
        jSONObject.put("user_agent_webview", com.bytedance.sdk.openadsdk.utils.oby.dj());
        jSONObject.put("sys_compiling_time", ry.zb(contextYcx));
        jSONObject.put("screen_height", dc.lt(contextYcx));
        jSONObject.put("screen_width", dc.dj(contextYcx));
        jSONObject.put("rom_version", com.bytedance.sdk.openadsdk.utils.bhi.ycx());
        jSONObject.put("carrier_name", com.bytedance.sdk.openadsdk.utils.rmf.ycx());
        jSONObject.put("os_version", Build.VERSION.RELEASE);
        jSONObject.put("conn_type", com.bytedance.sdk.openadsdk.utils.oby.fby(contextYcx));
        if (eaVarDj.bhi("boot")) {
            jSONObject.put("boot", String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
        }
        com.bytedance.sdk.openadsdk.utils.oby.ycx(jSONObject);
        jSONObject.put("board", Build.BOARD);
        jSONObject.put("timezone", com.bytedance.sdk.openadsdk.utils.oby.tru());
        jSONObject.put("device_city", com.bytedance.sdk.openadsdk.utils.oby.dv());
        jSONObject.put("cpu_num", com.bytedance.sdk.openadsdk.utils.jc.zb());
        jSONObject.put("density", dc.jw(contextYcx));
        DeviceUtils.ycx(jSONObject);
        com.bytedance.sdk.openadsdk.core.ok.sya.ycx(jSONObject);
        com.bytedance.sdk.openadsdk.utils.fby.ycx(jSONObject, contextYcx);
        jSONObject.put("is_multi", !com.bytedance.sdk.component.utils.thx.ycx(contextYcx));
        com.bytedance.sdk.openadsdk.utils.fby.zb(jSONObject, contextYcx);
        com.bytedance.sdk.openadsdk.lt.zb.ycx().ycx(jSONObject);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx extends JSONObject {
        private ArrayList<String> ycx;

        public ycx(boolean z) {
            if (z) {
                this.ycx = new ArrayList<>();
            }
        }

        @Override // org.json.JSONObject
        @NonNull
        public JSONObject put(@NonNull String str, boolean z) throws JSONException {
            ArrayList<String> arrayList = this.ycx;
            if (arrayList != null) {
                arrayList.add(str);
            }
            return super.put(str, z);
        }

        @Override // org.json.JSONObject
        @NonNull
        public JSONObject putOpt(@Nullable String str, @Nullable Object obj) throws JSONException {
            ArrayList<String> arrayList = this.ycx;
            if (arrayList != null) {
                arrayList.add(str);
            }
            return super.putOpt(str, obj);
        }

        public ArrayList<String> ycx() {
            return this.ycx;
        }

        @Override // org.json.JSONObject
        @NonNull
        public JSONObject put(@NonNull String str, double d) throws JSONException {
            ArrayList<String> arrayList = this.ycx;
            if (arrayList != null) {
                arrayList.add(str);
            }
            return super.put(str, d);
        }

        @Override // org.json.JSONObject
        @NonNull
        public JSONObject put(@NonNull String str, int i2) throws JSONException {
            ArrayList<String> arrayList = this.ycx;
            if (arrayList != null) {
                arrayList.add(str);
            }
            return super.put(str, i2);
        }

        @Override // org.json.JSONObject
        @NonNull
        public JSONObject put(@NonNull String str, long j) throws JSONException {
            ArrayList<String> arrayList = this.ycx;
            if (arrayList != null) {
                arrayList.add(str);
            }
            return super.put(str, j);
        }

        @Override // org.json.JSONObject
        @NonNull
        public JSONObject put(@NonNull String str, @Nullable Object obj) throws JSONException {
            ArrayList<String> arrayList = this.ycx;
            if (arrayList != null) {
                arrayList.add(str);
            }
            return super.put(str, obj);
        }
    }

    private void ycx(final int i2, final int i3, final String str, final String str2) {
        com.bytedance.sdk.openadsdk.dy.dj.ycx("bid_tok_len_over_lim", false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.core.dj.4
            @Override // com.bytedance.sdk.openadsdk.dy.zb
            @Nullable
            public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("len_bef_rm", i2);
                jSONObject.put("len_af_rm", i3);
                jSONObject.put("len_lm", dj.this.zb);
                jSONObject.put("re_f_key", str2);
                jSONObject.put("adx_id", str);
                return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("bid_tok_len_over_lim").zb(jSONObject.toString());
            }
        });
    }

    public boolean ycx() {
        JSONObject jSONObject = (JSONObject) com.bytedance.sdk.openadsdk.dv.lud.ycx("bid_tok_con", (Object) null, com.bytedance.sdk.openadsdk.dv.zb.ycx);
        if (jSONObject == null) {
            return false;
        }
        this.zb = jSONObject.optInt("en_m_l", this.zb);
        return jSONObject.optInt("enable", 0) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.rmy, com.bytedance.sdk.openadsdk.core.aeu
    public void ycx(PAGBiddingRequest pAGBiddingRequest, PAGBidCallback pAGBidCallback) {
        PAGBidError pAGBidError;
        int length;
        String adxId = "";
        if (pAGBidCallback == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.utils.oby.ok("getBiddingToken");
            if (pAGBiddingRequest != null && pAGBiddingRequest.getAdxId() != null) {
                adxId = pAGBiddingRequest.getAdxId();
            }
            jw(adxId);
            String strRl = pmi.dj().rl();
            String str = null;
            if (!com.bytedance.sdk.openadsdk.core.ea.zb.ycx().lt()) {
                pAGBidError = new PAGBidError(40060, jw.ycx(40060));
            } else if (com.bytedance.sdk.openadsdk.core.ea.zb.ycx().dj()) {
                pAGBidError = new PAGBidError(10007, jw.ycx(10007));
            } else if (!com.bytedance.sdk.openadsdk.core.ea.zb.ycx().jw()) {
                pAGBidError = new PAGBidError(10008, jw.ycx(10008));
            } else if (TextUtils.isEmpty(strRl)) {
                pAGBidError = new PAGBidError(10011, jw.ycx(10011));
                ycx(5, pAGBiddingRequest);
            } else if (!rmy.lt(strRl) || pmi.dj().av(adxId)) {
                pAGBidError = null;
            } else {
                pAGBidError = new PAGBidError(10006, jw.ycx(10006));
                ycx(2, pAGBiddingRequest);
            }
            if (pAGBidError != null) {
                pAGBidCallback.onBiddingTokenFailed(pAGBidError);
                fby(adxId);
                return;
            }
            if (com.bytedance.sdk.openadsdk.core.ea.zb.ycx().ea() && jc.zb().ry()) {
                pAGBidCallback.onBiddingTokenFailed(new PAGBidError(10004, jw.ycx(10004)));
                fby(adxId);
                ycx(3, pAGBiddingRequest);
                return;
            }
            com.bytedance.sdk.openadsdk.core.ok.sya.ycx();
            ycx ycxVar = new ycx(ycx == null);
            ycx(ycxVar, pAGBiddingRequest, adxId);
            ArrayList<String> arrayListYcx = ycxVar.ycx();
            if (arrayListYcx != null) {
                ycx = arrayListYcx;
            }
            JSONObject jSONObjectYcx = rmy.ycx(ycxVar);
            int i2 = -1;
            int size = ycx != null ? ycx.size() - 1 : -1;
            while (true) {
                length = jSONObjectYcx.toString().getBytes().length;
                if (length > this.zb) {
                    if (i2 < 0) {
                        i2 = length;
                    }
                    if (size < 0) {
                        break;
                    }
                    str = ycx.get(size);
                    ycxVar.remove(str);
                    size--;
                    jSONObjectYcx = rmy.ycx(ycxVar);
                } else {
                    break;
                }
            }
            if (jSONObjectYcx.length() > 0) {
                jSONObjectYcx.put("target_region", pmi.dj().pg());
            }
            pAGBidCallback.onBiddingTokenCollected(jSONObjectYcx.toString());
            jc(adxId);
            if (i2 >= 0) {
                ycx(i2, length, adxId, str);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "eecpkQqybvOPQdJTqxSuLUnvOZoR", "XOs5twq4bc6OTeNShxSu", 386);
            pAGBidCallback.onBiddingTokenFailed(new PAGBidError(10010, PlayerErrorConstant.UNKNOW_ERROR));
            ycx(4, pAGBiddingRequest);
            fby("");
        }
    }
}
