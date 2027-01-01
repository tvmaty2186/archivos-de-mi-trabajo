package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest;
import com.bytedance.sdk.openadsdk.api.init.PAGBidCallback;
import com.bytedance.sdk.openadsdk.api.init.PAGBidError;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.PlayerErrorConstant;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.do3;
import defpackage.qub;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class rmy implements aeu {
    private static final Map<Integer, String> zb = new HashMap<Integer, String>(59) { // from class: com.bytedance.sdk.openadsdk.core.rmy.1
        {
            qub.q(1, this, "is_init", 2, "abtest");
            qub.q(3, this, Keys.Auth.LANGUAGE, 4, "ad_sdk_version");
            qub.q(5, this, CampaignEx.JSON_KEY_PACKAGE_NAME, 6, "user_data");
            qub.q(7, this, CampaignEx.JSON_KEY_ST_TS, 8, "ipv4");
            qub.q(9, this, "ipv6", 10, "adx_id");
            qub.q(11, this, "target_region", 12, "gaid");
            qub.q(13, this, "did", 14, "banner");
            qub.q(15, this, "app_reg", 16, "apk-sign");
            qub.q(17, this, "screen_scale", 18, "app_set_id_scope");
            qub.q(19, this, "app_set_id", 20, "installed_source");
            qub.q(21, this, "app_running_time", 22, "js_render_ver");
            qub.q(23, this, "js_render_v3_ver", 24, "gp_v_name");
            qub.q(25, this, "gp_v_code", 26, "vendor");
            qub.q(27, this, "model", 28, "user_agent_device");
            qub.q(29, this, "user_agent_webview", 30, "sys_compiling_time");
            qub.q(31, this, "screen_height", 32, "screen_width");
            qub.q(33, this, "rom_version", 34, "carrier_name");
            qub.q(35, this, "os_version", 36, "conn_type");
            qub.q(37, this, "boot", 38, "oem_store");
            qub.q(39, this, "board", 40, "timezone");
            qub.q(41, this, "device_city", 42, "cpu_num");
            qub.q(43, this, "density", 44, "bt_time");
            qub.q(45, this, "bt_id", 46, "sec_did");
            qub.q(47, this, "X-Armors", 48, "url");
            qub.q(49, this, "pangle_m", 50, "ec");
            qub.q(51, this, "pglx", 52, "md");
            qub.q(53, this, "bp", 54, "t_ver");
            qub.q(55, this, "is_fold", 56, CampaignEx.JSON_KEY_AAB);
            qub.q(57, this, "abi", 58, "is_multi");
            qub.q(59, this, "w_ver", 60, "feature_data");
        }
    };
    private final AtomicReference<JSONObject> ycx = new AtomicReference<>();
    private int sya = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject ea(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("adx_id", str);
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "b9oMkS69Z8aHT8V0gQGs", "XOsjkBG9fcKlUsNPjQ==", 621);
            return jSONObject;
        }
    }

    private static void fby(final String str) {
        try {
            com.bytedance.sdk.openadsdk.pmi.sya.ycx(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.rmy.4
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("bidding_token");
                    ycxVarB.ul(rmy.ea(str).toString());
                    return ycxVarB;
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "b9oMkS69Z8aHT8V0gQGs", "Ses9mhGoXciLT9lumBCyPA==", 580);
            com.bytedance.sdk.component.utils.htf.sya("TTAdManagerImpl", th.getMessage());
        }
    }

    private static void jc(final String str) {
        try {
            com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.rmy.6
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("bidding_token");
                    ycxVarB.ul(rmy.ea(str).toString());
                    return ycxVarB;
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "b9oMkS69Z8aHT8V0gQGs", "Ses9mhGoXciLT9l7jRis", EventTypeExtended.EVENT_TYPE_EXTENDED_EXPAND_VALUE);
            com.bytedance.sdk.component.utils.htf.sya("TTAdManagerImpl", th.getMessage());
        }
    }

    private static void jw(final String str) {
        try {
            com.bytedance.sdk.openadsdk.pmi.sya.zb(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.rmy.5
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    com.bytedance.sdk.openadsdk.pmi.zb.ycx ycxVarB = do3.b("bidding_token");
                    ycxVarB.ul(rmy.ea(str).toString());
                    return ycxVarB;
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "b9oMkS69Z8aHT8V0gQGs", "Ses9mhGoXciLT9lumRKjLUj9", 596);
            com.bytedance.sdk.component.utils.htf.sya("TTAdManagerImpl", th.getMessage());
        }
    }

    public static boolean lt(String str) {
        return "TX".equals(str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.aeu
    /* JADX INFO: renamed from: dj, reason: merged with bridge method [inline-methods] */
    public rmy ycx(String str) {
        jc.zb().ycx(str);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.aeu
    public int lud() {
        return jc.zb().ok();
    }

    @Override // com.bytedance.sdk.openadsdk.core.aeu
    public aeu sya(int i2) {
        jc.zb().sya(i2);
        return this;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.bytedance.sdk.openadsdk.core.aeu
    public void ycx(PAGBiddingRequest pAGBiddingRequest, PAGBidCallback pAGBidCallback) {
        PAGBidError pAGBidError;
        int size;
        com.bytedance.sdk.openadsdk.core.settings.ea eaVar;
        String str = "";
        if (pAGBidCallback == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.utils.oby.ok("getBiddingToken");
            String adxId = (pAGBiddingRequest == null || pAGBiddingRequest.getAdxId() == null) ? "" : pAGBiddingRequest.getAdxId();
            try {
                fby(adxId);
                String strRl = pmi.dj().rl();
                if (!com.bytedance.sdk.openadsdk.core.ea.zb.ycx().lt()) {
                    pAGBidError = new PAGBidError(40060, jw.ycx(40060));
                } else if (com.bytedance.sdk.openadsdk.core.ea.zb.ycx().dj()) {
                    pAGBidError = new PAGBidError(10007, jw.ycx(10007));
                } else if (!com.bytedance.sdk.openadsdk.core.ea.zb.ycx().jw()) {
                    pAGBidError = new PAGBidError(10008, jw.ycx(10008));
                } else if (TextUtils.isEmpty(strRl)) {
                    pAGBidError = new PAGBidError(10011, jw.ycx(10011));
                    ycx(5, pAGBiddingRequest);
                } else if (!lt(strRl) || pmi.dj().av(adxId)) {
                    pAGBidError = null;
                } else {
                    pAGBidError = new PAGBidError(10006, jw.ycx(10006));
                    ycx(2, pAGBiddingRequest);
                }
                if (pAGBidError != null) {
                    pAGBidCallback.onBiddingTokenFailed(pAGBidError);
                    jc(adxId);
                    return;
                }
                if (com.bytedance.sdk.openadsdk.core.ea.zb.ycx().ea() && jc.zb().ry()) {
                    pAGBidCallback.onBiddingTokenFailed(new PAGBidError(10004, jw.ycx(10004)));
                    jc(adxId);
                    ycx(3, pAGBiddingRequest);
                    return;
                }
                com.bytedance.sdk.openadsdk.core.ok.sya.ycx();
                JSONObject jSONObject = new JSONObject();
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
                jSONObject.put("adx_id", adxId);
                Object objPg = pmi.dj().pg();
                jSONObject.put("target_region", objPg);
                if (jSONObject.toString().getBytes().length <= 2680) {
                    com.bytedance.sdk.openadsdk.core.settings.ea eaVarDj = pmi.dj();
                    com.bytedance.sdk.openadsdk.thx.ycx.zb.ycx.ycx().ycx(jSONObject);
                    String strYcx = ry.ycx(pmi.ycx());
                    if (TextUtils.isEmpty(strYcx)) {
                        eaVar = eaVarDj;
                    } else {
                        eaVar = eaVarDj;
                        try {
                            jSONObject.put("did", Long.parseLong(strYcx));
                        } catch (Throwable th) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "b9oMkS69Z8aHT8V0gQGs", "XOs5twq4bc6OTeNShxSu", 361);
                        }
                    }
                    if (pAGBiddingRequest != null) {
                        jSONObject.put("banner", ycx(pAGBiddingRequest));
                    }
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
                    if (eaVar.bhi("boot")) {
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
                    size = zb.size();
                } else {
                    size = 2;
                }
                while (size > 0 && jSONObject.toString().getBytes().length > 2680) {
                    jSONObject.remove(zb.get(Integer.valueOf(size)));
                    size--;
                }
                com.bytedance.sdk.openadsdk.lt.zb.ycx().ycx(jSONObject);
                JSONObject jSONObjectYcx = ycx(jSONObject);
                while (size > 0 && jSONObjectYcx.toString().getBytes().length > 12288) {
                    jSONObject.remove(zb.get(Integer.valueOf(size)));
                    jSONObjectYcx = ycx(jSONObject);
                    size--;
                }
                if (jSONObjectYcx.length() > 0) {
                    jSONObjectYcx.put("target_region", objPg);
                }
                if (com.bytedance.sdk.component.utils.syc.sya()) {
                    jSONObjectYcx.toString();
                    int length = jSONObjectYcx.toString().getBytes().length;
                }
                jSONObjectYcx.toString();
                pAGBidCallback.onBiddingTokenCollected(jSONObjectYcx.toString());
                jw(adxId);
            } catch (Throwable th2) {
                th = th2;
                str = adxId;
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "b9oMkS69Z8aHT8V0gQGs", "XOs5twq4bc6OTeNShxSu", 443);
                pAGBidCallback.onBiddingTokenFailed(new PAGBidError(10010, PlayerErrorConstant.UNKNOW_ERROR));
                ycx(4, pAGBiddingRequest);
                jc(str);
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.aeu
    public aeu zb() {
        com.bytedance.sdk.component.utils.syc.ycx("PangleSDK-8204");
        com.bykv.vk.openvk.ycx.ycx.ycx.ul.sya.ycx("PangleSDK-8204");
        com.bytedance.sdk.component.utils.htf.ycx("PangleSDK-8204");
        com.bytedance.sdk.component.utils.syc.ycx();
        com.bytedance.sdk.component.ul.ycx.ycx();
        com.bykv.vk.openvk.ycx.ycx.ycx.ul.sya.ycx();
        com.bytedance.sdk.component.utils.htf.ycx();
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.aeu
    public aeu dj(int i2) {
        jc.zb().dj(i2);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.aeu
    public String sya() {
        return BuildConfig.VERSION_NAME;
    }

    @Override // com.bytedance.sdk.openadsdk.core.aeu
    public int dj() {
        return this.sya;
    }

    @Override // com.bytedance.sdk.openadsdk.core.aeu
    /* JADX INFO: renamed from: lud, reason: merged with bridge method [inline-methods] */
    public rmy zb(String str) {
        jc.zb().sya(str);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.aeu
    public aeu sya(String str) {
        jc.zb().fby(str);
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.aeu
    public aeu zb(int i2) {
        this.sya = i2;
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.core.aeu
    public aeu ycx(int i2) {
        jc.zb().lud(i2);
        return this;
    }

    public void ycx(int i2, PAGBiddingRequest pAGBiddingRequest) {
        try {
            String strDv = jc.zb().dv();
            String str = "";
            String adxId = pAGBiddingRequest != null ? pAGBiddingRequest.getAdxId() : "";
            boolean zTe = pmi.dj().te();
            Set<String> setNc = pmi.dj().nc();
            JSONArray jSONArray = new JSONArray();
            if (setNc != null) {
                Iterator<String> it = setNc.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
            }
            String strRl = com.bytedance.sdk.openadsdk.core.settings.ea.zb().rl();
            int iLud = lud();
            int iDj = syc.dj();
            final JSONObject jSONObject = new JSONObject();
            jSONObject.put("init_adx_id", strDv);
            jSONObject.put("bidding_adx_id", adxId);
            jSONObject.put("token_enable", zTe ? 1 : 0);
            if (!TextUtils.isEmpty(strRl)) {
                str = strRl;
            }
            jSONObject.put("setting_dc", str);
            jSONObject.put("setting_token_adx_ids", jSONArray);
            jSONObject.put("init_pa_consent", iLud);
            jSONObject.put("init_state", iDj);
            jSONObject.put("reason", i2);
            if (syc.lud()) {
                com.bytedance.sdk.openadsdk.dy.dj.ycx("biddingtoken_error", false, 1, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.core.rmy.2
                    @Override // com.bytedance.sdk.openadsdk.dy.zb
                    public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                        return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("biddingtoken_error").zb(jSONObject.toString());
                    }
                });
                final JSONObject andSet = this.ycx.getAndSet(null);
                if (andSet != null) {
                    com.bytedance.sdk.openadsdk.dy.dj.ycx("biddingtoken_error", false, 1, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.core.rmy.3
                        @Override // com.bytedance.sdk.openadsdk.dy.zb
                        public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                            return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("biddingtoken_error").zb(andSet.toString());
                        }
                    });
                    return;
                }
                return;
            }
            AtomicReference<JSONObject> atomicReference = this.ycx;
            while (!atomicReference.compareAndSet(null, jSONObject) && atomicReference.get() == null) {
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "b9oMkS69Z8aHT8V0gQGs", "Ses9mhGoTMqQXs5/hRWkIVXpGZoIuWf1hUvEUoI=", EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE);
            th.getMessage();
        }
    }

    public static JSONObject ycx(PAGBiddingRequest pAGBiddingRequest) {
        try {
            PAGBannerSize bannerSize = pAGBiddingRequest.getBannerSize();
            if (bannerSize == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TJAdUnitConstants.String.WIDTH, bannerSize.getWidth());
            if (bannerSize.getType() == 3) {
                jSONObject.put(TJAdUnitConstants.String.HEIGHT, bannerSize.getMaxHeight());
            } else {
                jSONObject.put(TJAdUnitConstants.String.HEIGHT, bannerSize.getHeight());
            }
            jSONObject.put("type", bannerSize.getType());
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "b9oMkS69Z8aHT8V0gQGs", "XOs5twKyZ8KSYMRSgg==", 530);
            return null;
        }
    }

    public static JSONObject ycx(JSONObject jSONObject) {
        JSONObject jSONObjectEncryptType4 = PangleEncryptManager.encryptType4(jSONObject, new oty(PangleEncryptConstant.CryptDataScene.BIDDING_TOKEN));
        hf.ycx(jSONObjectEncryptType4);
        return jSONObjectEncryptType4 != null ? jSONObjectEncryptType4 : new JSONObject();
    }
}
