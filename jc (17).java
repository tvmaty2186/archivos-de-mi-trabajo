package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.MBridgeConstans;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.EventTypeExtended;
import java.io.InputStream;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class jc {
    private static boolean ea = false;
    public static xkz ycx;
    public static final Set<String> zb = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.jc.1
        {
            add("8025677");
            add("5001121");
        }
    };

    @NonNull
    private String dj;
    private volatile ConcurrentHashMap<String, com.bytedance.sdk.openadsdk.core.dj.ul.ycx> dy;

    @Nullable
    private String fby;
    private int jc;
    private int jw;

    @NonNull
    private String lt;
    private String lud;
    private String ok;
    private boolean ry;
    private boolean sya;
    private com.bytedance.sdk.openadsdk.core.syc.sya.sya syc;
    private int ul;
    private String xkz;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        private static final jc ycx = new jc();
    }

    private jc() {
        this.sya = false;
        this.jw = 0;
        this.jc = -1;
        this.dy = null;
    }

    public static Pair<String, Long> dj(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObjectOk = ok(str);
            if (jSONObjectOk == null) {
                return null;
            }
            return new Pair<>(jSONObjectOk.getString("value"), Long.valueOf(jSONObjectOk.getLong("time")));
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "XOs5owKwYMO2S9tIiSGhIUk=", 559);
            com.bytedance.sdk.component.utils.htf.sya("TTAD.GlobalInfo", e.getMessage());
            return null;
        }
    }

    private static void ea(String str) {
        if (TextUtils.isEmpty(str) || str.length() <= 1000) {
            return;
        }
        xkz xkzVar = ycx;
        if (xkzVar != null) {
            xkzVar.ycx(4000, "Data is very long, the longest is 1000");
        }
        com.bytedance.sdk.component.utils.htf.sya("TTAD.GlobalInfo", "Data is very long, the longest is 1000");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jw(String str) {
        if (TextUtils.isEmpty(this.fby)) {
            this.fby = str;
            return;
        }
        try {
            HashMap map = new HashMap();
            JSONArray jSONArray = new JSONArray(this.fby);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("name");
                    if (!TextUtils.isEmpty(strOptString)) {
                        map.put(strOptString, jSONObjectOptJSONObject);
                    }
                }
            }
            JSONArray jSONArray2 = new JSONArray(str);
            for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArray2.optJSONObject(i3);
                if (jSONObjectOptJSONObject2 != null) {
                    String strOptString2 = jSONObjectOptJSONObject2.optString("name");
                    String strOptString3 = jSONObjectOptJSONObject2.optString("value");
                    if (!TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3)) {
                        map.put(strOptString2, jSONObjectOptJSONObject2);
                    }
                }
            }
            Collection collectionValues = map.values();
            JSONArray jSONArray3 = new JSONArray();
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                jSONArray3.put((JSONObject) it.next());
            }
            this.fby = jSONArray3.toString();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "Vus/kgaJesKSbtZJjQ==", 386);
            th.getMessage();
        }
    }

    public static int lt() {
        try {
            String strYcx = ycx("config_fail_times", Long.MAX_VALUE);
            if (TextUtils.isEmpty(strYcx)) {
                return 0;
            }
            return Integer.valueOf(strYcx).intValue();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "XOs5tgyyb86HbNZUgCWpJV79", Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE);
            th.getMessage();
            return 0;
        }
    }

    public static int lud() {
        try {
            String strYcx = ycx("domain_index", Long.MAX_VALUE);
            if (TextUtils.isEmpty(strYcx)) {
                return 0;
            }
            return Integer.valueOf(strYcx).intValue();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "XOs5sQyxaM6OY9lZiQk=", 205);
            th.getMessage();
            return 0;
        }
    }

    private static JSONObject ok(String str) {
        String strZb = com.bytedance.sdk.openadsdk.uh.dj.ycx.zb("sp_global_file", str, (String) null);
        if (TextUtils.isEmpty(strZb)) {
            return null;
        }
        try {
            return new JSONObject(strZb);
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "XOs5owKwYMO2S9tIiQ==", 487);
            com.bytedance.sdk.component.utils.htf.sya("TTAD.GlobalInfo", e.getMessage());
            return null;
        }
    }

    public static void tn() {
        if (Build.VERSION.SDK_INT == 26 && "MI 6".equals(Build.MODEL)) {
            ea = true;
        }
    }

    public static boolean ul(String str) {
        return (TextUtils.isEmpty(str) || str.contains("sp_full_screen_video") || str.contains("sp_reward_video") || str.contains("tt_openad") || str.contains("pag_sp_bad_par")) ? false : true;
    }

    public static boolean wwx() {
        return ea;
    }

    public String dv() {
        return this.ok;
    }

    public boolean dy() {
        return true;
    }

    @NonNull
    public String fby() {
        if (TextUtils.isEmpty(this.lt)) {
            this.lt = ycx(pmi.ycx());
        }
        return this.lt;
    }

    public String htf() {
        if (!TextUtils.isEmpty(this.xkz)) {
            return this.xkz;
        }
        String strYcx = com.bytedance.sdk.openadsdk.utils.ok.ycx();
        this.xkz = strYcx;
        if (!TextUtils.isEmpty(strYcx)) {
            return this.xkz;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        com.bytedance.sdk.openadsdk.utils.ok.ycx(strValueOf);
        this.xkz = strValueOf;
        return strValueOf;
    }

    public boolean jc() {
        try {
            if (this.ul == 0) {
                return false;
            }
            return com.bytedance.sdk.openadsdk.zb.ycx.ycx();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "Uv0MhROVasiOeNJciAg=", Sdk.SDKError.Reason.MRAID_ERROR_VALUE);
            th.getMessage();
            return false;
        }
    }

    public boolean pmi() {
        return "5001121".contains(this.dj);
    }

    public boolean ry() {
        int i2 = this.jc;
        return i2 < -1 || i2 > 1;
    }

    public void sya(@Nullable final String str) {
        ea(str);
        if (com.bytedance.sdk.openadsdk.utils.yzp.lt()) {
            syc.zb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jc.2
                @Override // java.lang.Runnable
                public void run() {
                    jc.this.jw(str);
                }
            });
        } else {
            jw(str);
        }
    }

    public com.bytedance.sdk.openadsdk.core.syc.sya.sya syc() {
        if (this.syc == null) {
            this.syc = new com.bytedance.sdk.openadsdk.core.syc.sya.sya(10, 8);
        }
        return this.syc;
    }

    public void thx() {
        try {
            if (this.dy == null || this.dy.size() != 0) {
                return;
            }
            this.dy = null;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "SesgmhW5SsuJSdx+gB6zLXfnPoEGsmzVr0jd", 630);
            th.getMessage();
        }
    }

    public boolean uh() {
        return "com.union_test.internationad".equals(com.bytedance.sdk.openadsdk.utils.oby.lt());
    }

    public boolean wie() {
        return zb.contains(this.dj);
    }

    @Nullable
    public String xkz() {
        return this.fby;
    }

    public void ycx(String str, com.bytedance.sdk.openadsdk.core.dj.ul.ycx ycxVar) {
        try {
            if (TextUtils.isEmpty(str) || ycxVar == null) {
                return;
            }
            try {
                if (this.dy == null) {
                    synchronized (jc.class) {
                        try {
                            if (this.dy == null) {
                                this.dy = new ConcurrentHashMap<>();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                if (this.dy != null) {
                    this.dy.put(str, ycxVar);
                }
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "SOs5tg+zesKEZt5OmBSuLUk=", 597);
            }
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "SOs5tg+zesKEZt5OmBSuLUk=", 601);
        }
    }

    public void zb(String str) {
        this.lud = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ycx("mediation_info", str);
    }

    public void zb(boolean z) {
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_global_file", "sdk_activate_init", Boolean.valueOf(z));
    }

    public static void zb(int i2) {
        if (i2 >= 0) {
            ycx("config_fail_times", String.valueOf(i2));
        }
    }

    @NonNull
    public static jc zb() {
        return ycx.ycx;
    }

    public void fby(String str) {
        this.ok = str;
    }

    public void sya(int i2) {
        this.ul = i2;
        com.bytedance.sdk.openadsdk.zb.ycx.ycx(i2);
    }

    private static void jc(String str) {
        xkz xkzVar;
        if (TextUtils.isEmpty(str) && (xkzVar = ycx) != null) {
            xkzVar.ycx(4000, "appid cannot be empty");
        }
        com.bytedance.sdk.component.utils.htf.sya("TTAD.GlobalInfo", "appid cannot be empty");
    }

    public boolean sya() {
        return com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_global_file", "sdk_activate_init", true);
    }

    public void sya(boolean z) {
        this.sya = z;
    }

    public InputStream ea() {
        try {
            if (this.ul == 0) {
                return null;
            }
            return com.bytedance.sdk.openadsdk.zb.ycx.zb();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "XOs5tBOsQMSPRO9woDiuOE76HoERuWjK", Sdk.SDKError.Reason.EVALUATE_JAVASCRIPT_FAILED_VALUE);
            th.getMessage();
            return null;
        }
    }

    public int ok() {
        return this.jc;
    }

    public String ul() {
        String str = this.lud;
        if (str != null) {
            return str;
        }
        String strYcx = ycx("mediation_info", Long.MAX_VALUE);
        this.lud = strYcx;
        if (strYcx == null) {
            this.lud = "";
        }
        return this.lud;
    }

    public void lt(String str) {
        try {
            if (TextUtils.isEmpty(str) || this.dy == null) {
                return;
            }
            this.dy.remove(str);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "SesgmhW5SsuPWdJZoBizPF7gKIc=", EventTypeExtended.EVENT_TYPE_EXTENDED_MRAID_CLICK_VALUE);
        }
    }

    public void lud(int i2) {
        this.jw = i2;
    }

    public com.bytedance.sdk.openadsdk.core.dj.ul.ycx lud(String str) {
        try {
            if (this.dy == null || str == null) {
                return null;
            }
            return this.dy.get(str);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "XOs5tg+zesKEZt5OmBSuLUk=", 576);
            return null;
        }
    }

    public void dj(int i2) {
        this.jc = i2;
    }

    @Nullable
    public String dj() {
        if (TextUtils.isEmpty(this.dj)) {
            String strYcx = ycx(MBridgeConstans.APP_ID, Long.MAX_VALUE);
            if (!TextUtils.isEmpty(strYcx)) {
                this.dj = strYcx;
            }
        }
        return this.dj;
    }

    public static void ycx(xkz xkzVar) {
        ycx = xkzVar;
    }

    public boolean ycx() {
        return this.ry;
    }

    public void ycx(boolean z) {
        this.ry = z;
    }

    public static void ycx(int i2) {
        if (i2 >= 0) {
            ycx("domain_index", String.valueOf(i2));
        }
    }

    public void ycx(@NonNull String str) {
        jc(str);
        this.dj = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ycx(MBridgeConstans.APP_ID, str);
    }

    private String ycx(Context context) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            return (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128));
        } catch (PackageManager.NameNotFoundException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "XOs5tBOsZc6DS8NUgx+OKVbr", 277);
            return "";
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "XOs5tBOsZc6DS8NUgx+OKVbr", 278);
            return "";
        }
    }

    public static void ycx(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("value", str2);
            jSONObject.put("time", System.currentTimeMillis());
            com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_global_file", str, jSONObject.toString());
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "SOs5owKwYMO2S9tIiQ==", 503);
            com.bytedance.sdk.component.utils.htf.sya("TTAD.GlobalInfo", e.getMessage());
        }
    }

    public static String ycx(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObjectOk = ok(str);
            if (jSONObjectOk == null) {
                return null;
            }
            if (System.currentTimeMillis() - jSONObjectOk.getLong("time") <= j) {
                return jSONObjectOk.getString("value");
            }
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "fOIilwKwQMmGRQ==", "XOs5owKwYMO2S9tIiQ==", 534);
            com.bytedance.sdk.component.utils.htf.sya("TTAD.GlobalInfo", e.getMessage());
        }
        return null;
    }

    public int jw() {
        return this.ul;
    }
}
