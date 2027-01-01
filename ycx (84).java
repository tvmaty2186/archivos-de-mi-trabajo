package com.bytedance.sdk.openadsdk.dj.ycx;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.ry;
import com.bytedance.sdk.openadsdk.core.settings.ea;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.bhi;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.hf;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.rmf;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.open.sdk.auth.constants.Keys;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    private static volatile ycx lt;
    private final boolean dj = sya();
    private final String lud;
    private Context sya;
    private long ycx;
    private int zb;

    private ycx() {
        Context contextYcx = pmi.ycx();
        if (contextYcx != null) {
            this.sya = contextYcx.getApplicationContext();
        }
        this.lud = lud();
    }

    private int dj() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    private String lt() {
        StringBuilder sb = new StringBuilder();
        try {
            if (bhi.lt()) {
                sb.append("MIUI-");
            } else if (bhi.sya()) {
                sb.append("FLYME-");
            } else {
                String strSyc = bhi.syc();
                if (bhi.ycx(strSyc)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(strSyc)) {
                    sb.append(strSyc);
                    sb.append("-");
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    private String lud() {
        if (DeviceUtils.sya(this.sya)) {
            return "tv";
        }
        return DeviceUtils.zb(this.sya) ? "android_pad" : "android";
    }

    private boolean sya() {
        try {
            return new File("/system/bin/su").exists() || new File("/system/xbin/su").exists();
        } catch (Exception unused) {
            return false;
        }
    }

    public List<com.bytedance.sdk.openadsdk.dj.ycx> ycx(List<com.bytedance.sdk.openadsdk.dj.ycx> list, int i2) {
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.sdk.openadsdk.dj.ycx ycxVar : list) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObjectDj = ycxVar.dj();
                jSONObject.putOpt(NotificationCompat.CATEGORY_EVENT, jSONObjectDj.optString("label"));
                long jOptLong = jSONObjectDj.optLong("event_ts", System.currentTimeMillis());
                jSONObject.putOpt("local_time_ms", Long.valueOf(jOptLong));
                jSONObject.putOpt("datetime", com.bytedance.sdk.openadsdk.dj.lt.sya.format(new Date(jOptLong)));
                JSONObject jSONObject2 = new JSONObject();
                Iterator<String> itKeys = jSONObjectDj.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!TextUtils.equals(next, "label")) {
                        jSONObject2.putOpt(next, jSONObjectDj.opt(next));
                    }
                }
                if (i2 > 0 && ycxVar.sya() == 3) {
                    jSONObject2.put("_ad_staging_flag", i2);
                }
                jSONObject.putOpt(TJAdUnitConstants.String.BEACON_PARAMS, jSONObject2);
                arrayList.add(new com.bytedance.sdk.openadsdk.dj.lt(ycxVar.ycx, jSONObject));
            } catch (Exception e) {
                htf.sya("AdLogParamsGenerate", e.getMessage());
            }
        }
        return arrayList;
    }

    @SuppressLint({"HardwareIds"})
    public JSONObject zb() {
        Context contextYcx;
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.sya == null && (contextYcx = pmi.ycx()) != null) {
                this.sya = contextYcx.getApplicationContext();
            }
            jSONObject.put("ua", oby.dj());
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("app_version", oby.fby());
            jSONObject.put("sim_op", ycx(this.sya));
            jSONObject.put("root", this.dj ? 1 : 0);
            jSONObject.put("timezone", dj());
            jSONObject.put("access", hf.ycx(this.sya));
            jSONObject.put("os", "Android");
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("device_type", this.lud);
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put("device_brand", Build.BRAND);
            jSONObject.put("device_manufacturer", Build.MANUFACTURER);
            jSONObject.put(Keys.Auth.LANGUAGE, Locale.getDefault().getLanguage());
            jSONObject.put("resolution", dc.lt(this.sya) + "x" + dc.dj(this.sya));
            jSONObject.put("display_density", ycx(dc.ea(this.sya)));
            jSONObject.put("density_dpi", dc.ea(this.sya));
            jSONObject.put("aid", "1371");
            jSONObject.put("device_id", ry.ycx(this.sya));
            jSONObject.put("rom", lt());
            jSONObject.put("cpu_abi", Build.CPU_ABI);
            jSONObject.put("ut", this.zb);
            jSONObject.put("uid", this.ycx);
            jSONObject.put("google_aid", com.bytedance.sdk.openadsdk.thx.ycx.zb.ycx.ycx().zb());
            jSONObject.put("locale_language", DeviceUtils.dj());
            jSONObject.put("screen_bright", Math.ceil(DeviceUtils.lud() * 10.0f) / 10.0d);
            jSONObject.put("is_screen_off", !DeviceUtils.zb() ? 1 : 0);
            ea eaVarDj = pmi.dj();
            Context context = this.sya;
            if (context != null) {
                jSONObject.put("force_language", wwx.ycx(context, "tt_choose_language"));
            }
            if (eaVarDj.bhi("mnc")) {
                jSONObject.put("mnc", rmf.sya());
            }
            if (eaVarDj.bhi("mcc")) {
                jSONObject.put("mcc", rmf.zb());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public String ycx(List<com.bytedance.sdk.openadsdk.dj.ycx> list) {
        String strOptString;
        if (list.size() > 0 && list.get(0) != null && list.get(0).dj() != null) {
            strOptString = list.get(0).dj().optString("app_log_url");
        } else {
            strOptString = "";
        }
        return oby.lud(strOptString);
    }

    private void ycx(com.bytedance.sdk.openadsdk.dj.ycx ycxVar) {
        if (ycxVar == null) {
            return;
        }
        try {
            String strOptString = ycxVar.dj().optJSONObject(TJAdUnitConstants.String.BEACON_PARAMS).optString("log_extra", "");
            long jYcx = tn.ycx(strOptString);
            int iDj = tn.dj(strOptString);
            if (jYcx == 0) {
                jYcx = this.ycx;
            }
            this.ycx = jYcx;
            if (iDj == 0) {
                iDj = this.zb;
            }
            this.zb = iDj;
        } catch (Exception e) {
            htf.sya("AdLogParamsGenerate", "getInfoFromLogExtra exception", e.getMessage());
        }
    }

    public JSONObject ycx(List<com.bytedance.sdk.openadsdk.dj.ycx> list, long j, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            ycx(list.get(0));
            jSONObject2.put("header", jSONObject);
            JSONArray jSONArray = new JSONArray();
            Iterator<com.bytedance.sdk.openadsdk.dj.ycx> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().lud());
            }
            jSONObject2.put("event_v3", jSONArray);
            jSONObject2.put("magic_tag", "ss_app_log");
            jSONObject2.put("_gen_time", j);
            jSONObject2.put("local_time", j / 1000);
        } catch (JSONException unused) {
        }
        return jSONObject2;
    }

    public static ycx ycx() {
        if (lt == null) {
            synchronized (ycx.class) {
                try {
                    if (lt == null) {
                        lt = new ycx();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return lt;
    }

    private String ycx(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return "";
            }
            return telephonyManager.getSimOperator();
        } catch (Throwable unused) {
            return "";
        }
    }

    private String ycx(int i2) {
        if (i2 == 120) {
            return "ldpi";
        }
        if (i2 == 160) {
            return "mdpi";
        }
        if (i2 == 240) {
            return "hdpi";
        }
        if (i2 == 320) {
            return "xhdpi";
        }
        if (i2 == 480) {
            return "xxhdpi";
        }
        if (i2 != 640) {
            return "mdpi";
        }
        return "xxxhdpi";
    }

    public List<String> zb(List<com.bytedance.sdk.openadsdk.dj.ycx> list) {
        JSONArray jSONArrayOptJSONArray = (list.isEmpty() || list.get(0) == null || list.get(0).dj() == null) ? null : list.get(0).dj().optJSONArray("app_log_url_back");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                String strLt = oby.lt(jSONArrayOptJSONArray.optString(i2));
                if (!TextUtils.isEmpty(strLt)) {
                    arrayList.add(strLt);
                }
            }
        }
        return arrayList;
    }
}
