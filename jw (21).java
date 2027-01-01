package com.bytedance.sdk.openadsdk.core.settings;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.appsflyer.AppsFlyerProperties;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.utils.hf;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.dv;
import com.bytedance.sdk.openadsdk.core.ok;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.ry;
import com.bytedance.sdk.openadsdk.core.xz;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.rmf;
import com.bytedance.sdk.openadsdk.utils.tn;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.do3;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class jw extends com.bytedance.sdk.component.fby.zb.sya {
    private final Set<lud> sya;
    private final ycx ycx;
    private final fby zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        void ycx(boolean z);
    }

    public jw(ycx ycxVar, fby fbyVar, lud... ludVarArr) {
        super("SetF");
        HashSet hashSet = new HashSet();
        this.sya = hashSet;
        this.ycx = ycxVar;
        this.zb = fbyVar;
        hashSet.addAll(Arrays.asList(ludVarArr));
    }

    public static JSONObject ycx(int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            ea eaVarDj = pmi.dj();
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("device_city", oby.dv());
            com.bytedance.sdk.openadsdk.thx.ycx.zb.ycx.ycx().ycx(jSONObject);
            if (com.bytedance.sdk.openadsdk.core.ea.zb.ycx().ea()) {
                jSONObject.put("pa_consent", com.bytedance.sdk.openadsdk.core.jc.zb().ok());
            }
            if (eaVarDj.bhi("mcc")) {
                jSONObject.put("mcc", rmf.zb());
            }
            Context contextYcx = pmi.ycx();
            jSONObject.put("conn_type", oby.ul(i2));
            jSONObject.put("os", 1);
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("aos_api_level", Build.VERSION.SDK_INT);
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put(Keys.Auth.LANGUAGE, ry.zb());
            jSONObject.put("time_zone", oby.tru());
            jSONObject.put(CampaignEx.JSON_KEY_PACKAGE_NAME, oby.lt());
            jSONObject.put(RequestParameters.POSITION, oby.ycx() ? 1 : 2);
            jSONObject.put("app_version", oby.fby());
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("uuid", ry.sya(contextYcx));
            String strDj = com.bytedance.sdk.openadsdk.core.jc.zb().dj();
            if (strDj != null) {
                jSONObject.put(MBridgeConstans.APP_ID, strDj);
            }
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject.put(CampaignEx.JSON_KEY_ST_TS, jCurrentTimeMillis);
            jSONObject.put("req_sign", com.bytedance.sdk.component.utils.lud.ycx(strDj != null ? strDj.concat(String.valueOf(jCurrentTimeMillis)).concat(BuildConfig.VERSION_NAME) : ""));
            jSONObject.put("tcstring", ea.zb(contextYcx));
            jSONObject.put("tcf_gdpr", ea.ycx(contextYcx));
            jSONObject.put("lmt", DeviceUtils.sya());
            jSONObject.put("locale_language", DeviceUtils.dj());
            jSONObject.put(AppsFlyerProperties.CHANNEL, "main");
            JSONObject jSONObjectLt = eaVarDj.lt();
            if (jSONObjectLt != null) {
                jSONObject.put("digest", jSONObjectLt);
            }
            jSONObject.put("data_time", eaVarDj.ul());
            jSONObject.put("app_set_id_scope", dj.zb());
            jSONObject.put("app_set_id", dj.sya());
            jSONObject.put("installed_source", dj.dj());
            jSONObject.put("did", ry.ycx(pmi.ycx()));
            jSONObject.put("gaid", com.bytedance.sdk.openadsdk.thx.ycx.zb.ycx.ycx().zb());
            String strUl = com.bytedance.sdk.openadsdk.core.jc.zb().ul();
            if (!TextUtils.isEmpty(strUl)) {
                jSONObject.put("mediation", strUl);
            }
            jSONObject.put("device", DeviceUtils.ycx(contextYcx, true));
            jSONObject.put("adx_id", com.bytedance.sdk.openadsdk.core.jc.zb().dv());
            jSONObject.put("user_compliance_status", com.bytedance.sdk.openadsdk.core.ea.zb.ycx().fby());
            return jSONObject;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "aOs5gQqybtSmT8NehCWhO1A=", "XOs5pQKuaMqT", 392);
            return jSONObject;
        }
    }

    private JSONObject zb(JSONObject jSONObject) {
        return dv.ycx(PangleEncryptConstant.CryptDataScene.SETTINGS, jSONObject);
    }

    @Override // java.lang.Runnable
    public void run() {
        int iYcx = hf.ycx(pmi.ycx(), 0L);
        if (iYcx == 0) {
            this.ycx.ycx(false);
            return;
        }
        JSONObject jSONObjectYcx = ycx(iYcx);
        com.bytedance.sdk.component.ul.zb.dj djVarZb = com.bytedance.sdk.openadsdk.htf.zb.zb().sya().zb();
        try {
            djVarZb.sya(com.bytedance.sdk.openadsdk.jw.dj.ycx(djVarZb, oby.ycx("/api/ad/union/sdk/settings/", false, true)));
            djVarZb.zb("User-Agent", oby.dj());
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "aOs5gQqybtSmT8NehCWhO1A=", "Sfsj", 90);
        }
        String string = zb(jSONObjectYcx).toString();
        if (pmi.dj().uz() && xz.ycx().dj() == 1) {
            oby.ycx("Pangle_Debug_Mode", string, pmi.ycx());
        }
        djVarZb.ycx(string, pmi.dj().dy());
        djVarZb.ycx(6);
        djVarZb.zb("setting");
        if (com.bytedance.sdk.openadsdk.utils.zb.ycx()) {
            djVarZb.ycx(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.settings.jw.1
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    return do3.b("settings_fetch");
                }
            });
        } else {
            com.bytedance.sdk.openadsdk.pmi.sya.ycx(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.settings.jw.2
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    return do3.b("settings_fetch");
                }
            });
        }
        djVarZb.zb(new com.bytedance.sdk.component.ul.ycx.ycx() { // from class: com.bytedance.sdk.openadsdk.core.settings.jw.3
            @Override // com.bytedance.sdk.component.ul.ycx.ycx
            public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, com.bytedance.sdk.component.ul.zb zbVar) {
                JSONObject jSONObject;
                int iYcx2 = zbVar.ycx();
                String strDj = zbVar.dj();
                if (pmi.dj().uz() && xz.ycx().dj() == 1) {
                    oby.ycx("Pangle_Debug_Mode", strDj, pmi.ycx());
                }
                if (zbVar.lt() && !TextUtils.isEmpty(strDj)) {
                    try {
                        jSONObject = new JSONObject(strDj);
                    } catch (JSONException e2) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "aOs5gQqybtSmT8NehCWhO1Cqfg==", "VOAfkBCsZsmTTw==", 141);
                        jSONObject = null;
                    }
                    if (jSONObject != null) {
                        String strYcx = dv.ycx(jSONObject.optInt("cypher", -1), jSONObject.optString("message"));
                        if (!TextUtils.isEmpty(strYcx)) {
                            try {
                                jSONObject = new JSONObject(strYcx);
                            } catch (JSONException e3) {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(e3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "aOs5gQqybtSmT8NehCWhO1Cqfg==", "VOAfkBCsZsmTTw==", 161);
                            }
                        }
                        try {
                            jw.this.ycx(strYcx, zbVar.sya());
                        } catch (Throwable th) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "aOs5gQqybtSmT8NehCWhO1Cqfg==", "VOAfkBCsZsmTTw==", 171);
                        }
                        try {
                            jw.this.ycx(jSONObject);
                            pmi.dj().ycx(System.currentTimeMillis());
                            if (!com.bytedance.sdk.openadsdk.utils.zb.ycx()) {
                                com.bytedance.sdk.openadsdk.pmi.sya.zb(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.settings.jw.3.1
                                    @Override // com.bytedance.sdk.openadsdk.pmi.dj
                                    public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                                        return do3.b("settings_fetch");
                                    }
                                });
                            }
                            tn.zb();
                        } catch (Throwable th2) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "aOs5gQqybtSmT8NehCWhO1Cqfg==", "VOAfkBCsZsmTTw==", 197);
                        }
                        jw.this.ycx.ycx(true);
                        return;
                    }
                } else if (syaVar != null) {
                    tn.ycx(syaVar.lt());
                }
                if (!com.bytedance.sdk.openadsdk.utils.zb.ycx()) {
                    com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.settings.jw.3.2
                        @Override // com.bytedance.sdk.openadsdk.pmi.dj
                        public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                            return do3.b("settings_fetch");
                        }
                    });
                }
                if (!zbVar.lt()) {
                    com.bytedance.sdk.openadsdk.dy.ycx.lud.ycx("settings_fetch", syaVar.lt(), iYcx2, zbVar.zb(), null, null);
                }
                jw.this.ycx.ycx(false);
            }

            @Override // com.bytedance.sdk.component.ul.ycx.ycx
            public void ycx(com.bytedance.sdk.component.ul.zb.sya syaVar, IOException iOException) {
                jw.this.ycx.ycx(false);
                if (!com.bytedance.sdk.openadsdk.utils.zb.ycx()) {
                    com.bytedance.sdk.openadsdk.pmi.sya.sya(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.settings.jw.3.3
                        @Override // com.bytedance.sdk.openadsdk.pmi.dj
                        public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                            return do3.b("settings_fetch");
                        }
                    });
                }
                if (syaVar != null) {
                    tn.ycx(syaVar.lt());
                    com.bytedance.sdk.openadsdk.dy.ycx.lud.ycx("settings_fetch", syaVar.lt(), -1, iOException != null ? iOException.getMessage() : null, null, null);
                }
            }
        });
        ok.zb(ry.ycx(pmi.ycx()));
        DeviceUtils.ok();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(String str, Map<String, String> map) {
        int i2 = 1;
        try {
            if (!TextUtils.isEmpty(str) && map != null) {
                HashMap map2 = new HashMap();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        map2.put(key.toLowerCase(Locale.US), entry.getValue());
                    }
                }
                String str2 = (String) map2.get("active-control");
                if (str2 != null) {
                    int i3 = Integer.parseInt(str2);
                    String str3 = (String) map2.get(CampaignEx.JSON_KEY_ST_TS);
                    if (str3 != null) {
                        long j = Long.parseLong(str3);
                        String str4 = (String) map2.get("pst");
                        String strYcx = com.bykv.vk.openvk.ycx.ycx.ycx.ul.zb.ycx(str + i3 + j);
                        if (strYcx != null && strYcx.equalsIgnoreCase(str4)) {
                            i2 = i3;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "aOs5gQqybtSmT8NehCWhO1A=", "U+8jkQ+5WsOLecBUmBKoLUk=", 294);
        }
        ul.ycx(i2);
    }

    public boolean ycx(@NonNull JSONObject jSONObject) {
        this.zb.ycx(jSONObject);
        for (lud ludVar : this.sya) {
            if (ludVar != null) {
                ludVar.ycx(jSONObject);
            }
        }
        return this.zb.sya;
    }
}
