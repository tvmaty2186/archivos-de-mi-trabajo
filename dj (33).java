package com.bytedance.sdk.openadsdk.dy.ycx;

import android.os.Build;
import android.text.TextUtils;
import com.appsflyer.AppsFlyerProperties;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.pmi;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.jc;
import com.bytedance.sdk.openadsdk.dy.ycx.dj;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.tru;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj<T extends dj> implements sya {
    private String ea;
    private String jc;
    private String jw;
    private String ok;
    private String ry;
    private String sya;
    private String ul;
    private String ycx;
    private String zb;
    private final String dj = BuildConfig.VERSION_NAME;
    private long lud = System.currentTimeMillis() / 1000;
    private int lt = 0;
    private int fby = 0;

    private dj() {
        try {
            this.ry = tru.ycx();
        } catch (Throwable unused) {
            this.ry = com.unity3d.ads.BuildConfig.FLAVOR;
        }
    }

    private JSONObject syc() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("os", 1);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put(CampaignEx.JSON_KEY_PACKAGE_NAME, oby.lt());
            jSONObject.put("ua", oby.dj());
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public T dj(String str) {
        this.sya = str;
        return (T) dy();
    }

    public int ea() {
        return this.fby;
    }

    public T fby(String str) {
        this.ok = str;
        return (T) dy();
    }

    public String jc() {
        return this.ul;
    }

    public int jw() {
        return this.lt;
    }

    public T lt(String str) {
        this.jw = str;
        return (T) dy();
    }

    public T lud(String str) {
        this.ul = str;
        return (T) dy();
    }

    public String ok() {
        return this.jw;
    }

    public String ry() {
        return this.jc;
    }

    public T sya(String str) {
        this.zb = str;
        return (T) dy();
    }

    public String ul() {
        return TextUtils.isEmpty(BuildConfig.VERSION_NAME) ? "" : BuildConfig.VERSION_NAME;
    }

    public String xkz() {
        return this.ok;
    }

    @Override // com.bytedance.sdk.openadsdk.dy.ycx.sya
    public JSONObject ycx() {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("ad_sdk_version", ul());
            jSONObject2.put("app_version", oby.fby());
            jSONObject2.put("timestamp", fby());
            jSONObject2.put("conn_type", pmi.zb(com.bytedance.sdk.openadsdk.core.pmi.ycx()));
            jSONObject2.put(AppsFlyerProperties.APP_ID, TextUtils.isEmpty(jc.zb().dj()) ? "" : jc.zb().dj());
            jSONObject2.put("device_info", syc());
            if (!TextUtils.isEmpty(sya())) {
                jSONObject2.put("type", sya());
            }
            jSONObject2.put("error_code", ea());
            if (!TextUtils.isEmpty(ok())) {
                jSONObject2.put("error_msg", ok());
            }
            if (!TextUtils.isEmpty(lud())) {
                jSONObject2.put("rit", lud());
            }
            if (!TextUtils.isEmpty(lt())) {
                jSONObject2.put(CampaignEx.JSON_KEY_CREATIVE_ID, lt());
            }
            if (jw() > 0) {
                jSONObject2.put("adtype", jw());
            }
            if (!TextUtils.isEmpty(jc())) {
                jSONObject2.put("req_id", jc());
            }
            if (!TextUtils.isEmpty(ry())) {
                jSONObject2.put("extra", ry());
            }
            String strDj = dj();
            if (TextUtils.isEmpty(strDj)) {
                jSONObject = new JSONObject();
            } else {
                try {
                    jSONObject = new JSONObject(strDj);
                } catch (Throwable unused) {
                    jSONObject = null;
                }
            }
            if (jSONObject != null) {
                jSONObject.put("os_version_int", Build.VERSION.SDK_INT);
                jSONObject.put("pangle_client_unique_id", "pangle-" + this.ry + "-" + System.currentTimeMillis());
                jSONObject2.put("event_extra", jSONObject.toString());
            } else if (!TextUtils.isEmpty(strDj)) {
                jSONObject2.put("event_extra", strDj);
            }
            if (!TextUtils.isEmpty(xkz())) {
                jSONObject2.put("duration", xkz());
            }
        } catch (Throwable th) {
            htf.sya("LogStatsBase", th.getMessage());
        }
        return jSONObject2;
    }

    public T zb(String str) {
        this.ea = str;
        return (T) dy();
    }

    public static dj<dj> zb() {
        return new dj<>();
    }

    public String dj() {
        return this.ea;
    }

    public long fby() {
        return this.lud;
    }

    public String lt() {
        return this.sya;
    }

    public String lud() {
        return this.zb;
    }

    public String sya() {
        return this.ycx;
    }

    public T zb(int i2) {
        this.fby = i2;
        return (T) dy();
    }

    public T ul(String str) {
        this.jc = str;
        return (T) dy();
    }

    private T dy() {
        return this;
    }

    public T ycx(String str) {
        this.ycx = str;
        return (T) dy();
    }

    public T ycx(int i2) {
        this.lt = i2;
        return (T) dy();
    }
}
