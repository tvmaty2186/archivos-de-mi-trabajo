package com.bytedance.sdk.openadsdk.dj;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.tru;
import com.facebook.imageutils.TiffUtil;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import com.mbridge.msdk.MBridgeConstans;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx implements com.bytedance.sdk.component.lt.ycx.dj.ycx.zb {
    private static final Set<String> ea = new HashSet(Arrays.asList("insight_log"));
    private static final Map<String, String> ok = new HashMap<String, String>() { // from class: com.bytedance.sdk.openadsdk.dj.ycx.1
        {
            put("id", "extra_id");
            put("source", "extra_source");
            put("url", "extra_url");
            put("toolType", "extra_tool_type");
            put("storeOpenType", "store_open_type");
            put(ErrorResponseData.JSON_ERROR_CODE, "error_code");
            put("md5", "extra_md5");
            put("areaType", "area_type");
            put("rectInfo", "rect_info");
        }
    };
    private long dj;
    private int dv;
    private String dy;
    private int fby;
    private List<String> hf;
    private String htf;
    private int jc;
    private int jw;
    private final String lt;
    private long lud;
    private String oty;
    private String pmi;
    private final AtomicBoolean ry;
    private boolean sya;
    private String syc;
    private com.bytedance.sdk.openadsdk.dj.zb.ycx thx;
    private String tn;
    private String uh;
    private int ul;
    private String wie;
    private String wwx;
    private JSONObject xkz;
    public final String ycx;
    protected final JSONObject zb;

    public ycx(C0128ycx c0128ycx) {
        this.lt = "adiff";
        this.ry = new AtomicBoolean(false);
        this.xkz = new JSONObject();
        if (TextUtils.isEmpty(c0128ycx.zb)) {
            this.ycx = tru.ycx();
        } else {
            this.ycx = c0128ycx.zb;
        }
        this.thx = c0128ycx.syc;
        this.tn = c0128ycx.lt;
        this.syc = c0128ycx.sya;
        this.dy = c0128ycx.dj;
        if (TextUtils.isEmpty(c0128ycx.lud)) {
            this.wie = "app_union";
        } else {
            this.wie = c0128ycx.lud;
        }
        this.wwx = c0128ycx.ea;
        this.pmi = c0128ycx.fby;
        this.htf = c0128ycx.jw;
        this.uh = c0128ycx.ul;
        this.dv = c0128ycx.ok;
        this.oty = c0128ycx.ry;
        this.xkz = c0128ycx.jc = c0128ycx.jc != null ? c0128ycx.jc : new JSONObject();
        JSONObject jSONObject = new JSONObject();
        this.zb = jSONObject;
        if (!TextUtils.isEmpty(c0128ycx.ry)) {
            try {
                jSONObject.put("app_log_url", c0128ycx.ry);
            } catch (JSONException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "B+cjnBfi", 454);
                htf.sya("AdEvent", e.getMessage());
            }
        }
        this.hf = c0128ycx.thx;
        if (c0128ycx.thx != null && !c0128ycx.thx.isEmpty()) {
            try {
                this.zb.putOpt("app_log_url_back", new JSONArray((Collection) c0128ycx.thx));
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "B+cjnBfi", 463);
                htf.sya("AdEvent", th.getMessage());
            }
        }
        this.ul = c0128ycx.wie;
        this.fby = c0128ycx.pmi;
        this.jw = c0128ycx.ycx;
        this.sya = c0128ycx.uh;
        this.lud = System.currentTimeMillis();
        jw();
    }

    private void jc() throws JSONException {
        this.zb.putOpt("app_log_url", this.oty);
        List<String> list = this.hf;
        if (list != null && !list.isEmpty()) {
            try {
                this.zb.putOpt("app_log_url_back", new JSONArray((Collection) this.hf));
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "WuoptgyxZMiOetZPjRyz", 341);
                htf.sya("AdEvent", th.getMessage());
            }
        }
        this.zb.putOpt("tag", this.syc);
        this.zb.putOpt("label", this.dy);
        this.zb.putOpt("category", this.wie);
        if (!TextUtils.isEmpty(this.pmi)) {
            try {
                this.zb.putOpt("value", Long.valueOf(Long.parseLong(this.pmi)));
            } catch (NumberFormatException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "WuoptgyxZMiOetZPjRyz", 351);
                this.zb.putOpt("value", 0L);
            }
        }
        if (!TextUtils.isEmpty(this.htf)) {
            try {
                this.zb.putOpt("ext_value", Long.valueOf(Long.parseLong(this.htf)));
            } catch (Exception e2) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "WuoptgyxZMiOetZPjRyz", 359);
            }
        }
        if (!TextUtils.isEmpty(this.tn)) {
            this.zb.putOpt("log_extra", this.tn);
        }
        if (!TextUtils.isEmpty(this.wwx)) {
            try {
                this.zb.putOpt("ua_policy", Integer.valueOf(Integer.parseInt(this.wwx)));
            } catch (NumberFormatException e3) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "WuoptgyxZMiOetZPjRyz", 371);
            }
        }
        ycx(this.zb, this.dy);
        try {
            if (!this.zb.has("nt")) {
                this.zb.putOpt("nt", Integer.valueOf(this.dv));
            }
        } catch (Exception e4) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e4, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "WuoptgyxZMiOetZPjRyz", 380);
        }
        Iterator<String> itKeys = this.xkz.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            this.zb.putOpt(next, this.xkz.opt(next));
        }
    }

    private void jw() {
        JSONObject jSONObject = this.xkz;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("value");
            String strOptString2 = this.xkz.optString("category");
            String strOptString3 = this.xkz.optString("log_extra");
            if (ycx(this.pmi, this.wie, this.tn)) {
                if (!TextUtils.isEmpty(strOptString) && TextUtils.equals(strOptString, MBridgeConstans.ENDCARD_URL_TYPE_PL)) {
                    return;
                }
                if (!TextUtils.isEmpty(strOptString2) && !zb(strOptString2)) {
                    return;
                }
            } else {
                if ((TextUtils.isEmpty(strOptString) || TextUtils.equals(strOptString, MBridgeConstans.ENDCARD_URL_TYPE_PL)) && (TextUtils.isEmpty(this.pmi) || TextUtils.equals(this.pmi, MBridgeConstans.ENDCARD_URL_TYPE_PL))) {
                    return;
                }
                if ((TextUtils.isEmpty(this.wie) || !zb(this.wie)) && (TextUtils.isEmpty(strOptString2) || !zb(strOptString2))) {
                    return;
                }
                if (TextUtils.isEmpty(this.tn) && TextUtils.isEmpty(strOptString3)) {
                    return;
                }
            }
        } else if (!ycx(this.pmi, this.wie, this.tn)) {
            return;
        }
        this.dj = com.bytedance.sdk.openadsdk.dj.ycx.zb.sya.incrementAndGet();
    }

    private JSONObject ycx(JSONObject jSONObject) {
        try {
            if (!jSONObject.has("adiff")) {
                jSONObject.put("adiff", this.ycx);
            }
            if (this.sya) {
                if (!jSONObject.has("interaction_method")) {
                    jSONObject.put("interaction_method", this.ul);
                }
                if (!jSONObject.has("real_interaction_method")) {
                    jSONObject.put("real_interaction_method", this.fby);
                }
                if (!jSONObject.has("image_mode")) {
                    jSONObject.put("image_mode", this.jw);
                }
            }
            zb(jSONObject);
            if (!jSONObject.has("pangle_client_unique_id")) {
                jSONObject.put("pangle_client_unique_id", "pangle-" + this.ycx + "-" + System.currentTimeMillis());
            }
            if (com.bytedance.sdk.openadsdk.dj.ycx.ycx.lt.zb()) {
                String strOptString = jSONObject.optString("pag_json_data");
                if (!TextUtils.isEmpty(strOptString)) {
                    this.jc = new JSONObject(strOptString).optInt("_l_s_t");
                }
            }
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "VP45lCK4TN+UWNZ5jQWh", 204);
            htf.sya("AdEvent", th.getMessage() == null ? "error " : th.getMessage());
            return jSONObject;
        }
    }

    private boolean zb(String str) {
        str.getClass();
        switch (str) {
            case "umeng":
            case "event_v1":
            case "event_v3":
            case "app_union":
                return true;
            default:
                return false;
        }
    }

    public JSONObject dj() {
        if (this.ry.get()) {
            return this.zb;
        }
        try {
            jc();
            if (this.zb.has("ad_extra_data")) {
                Object objOpt = this.zb.opt("ad_extra_data");
                if (objOpt != null) {
                    try {
                        if (objOpt instanceof JSONObject) {
                            this.zb.put("ad_extra_data", ycx((JSONObject) objOpt).toString());
                        } else if (objOpt instanceof String) {
                            this.zb.put("ad_extra_data", ycx(new JSONObject((String) objOpt)).toString());
                        }
                    } catch (JSONException e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "XOs5sBW5Z9M=", 261);
                        htf.sya("AdEvent", "json error", e.getMessage());
                    }
                }
            } else {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("adiff", this.ycx);
                    if (this.sya) {
                        jSONObject.put("interaction_method", this.ul);
                        jSONObject.put("real_interaction_method", this.fby);
                        jSONObject.put("image_mode", this.jw);
                    }
                    this.zb.put("ad_extra_data", jSONObject.toString());
                } catch (JSONException e2) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "XOs5sBW5Z9M=", TiffUtil.TIFF_TAG_ORIENTATION);
                    htf.sya("AdEvent", "json error", e2.getMessage());
                }
            }
            this.ry.set(true);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "XOs5sBW5Z9M=", 281);
        }
        return this.zb;
    }

    public boolean fby() {
        Set<String> setOk;
        if (this.zb == null || (setOk = com.bytedance.sdk.openadsdk.core.pmi.dj().ok()) == null) {
            return false;
        }
        String strOptString = this.zb.optString("label");
        if (!TextUtils.isEmpty(strOptString)) {
            return setOk.contains(strOptString);
        }
        if (TextUtils.isEmpty(this.dy)) {
            return false;
        }
        return setOk.contains(this.dy);
    }

    public String lt() {
        if (!TextUtils.isEmpty(this.dy)) {
            return this.dy;
        }
        JSONObject jSONObject = this.zb;
        return jSONObject != null ? jSONObject.optString("label") : "";
    }

    public JSONObject lud() {
        JSONObject jSONObjectDj = dj();
        try {
            JSONObject jSONObject = new JSONObject(jSONObjectDj.toString());
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(TJAdUnitConstants.String.BEACON_PARAMS);
            if (jSONObjectOptJSONObject == null) {
                return jSONObject;
            }
            jSONObjectOptJSONObject.remove("app_log_url");
            jSONObjectOptJSONObject.remove("app_log_url_back");
            return jSONObject;
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "XOs5sBW5Z9O3Q8NVowS0CUv+AZoEiXvL", 297);
            htf.sya("AdEvent", e.getMessage());
            return jSONObjectDj;
        }
    }

    public int sya() {
        return this.jc;
    }

    public String ul() {
        return this.ycx;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.dj.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0128ycx {
        private String dj;
        private final long dy;
        private String ea;
        private String fby;
        private String htf;
        private JSONObject jc;
        private String jw;
        private String lt;
        private String lud;
        private final int ok;
        private int pmi;
        private String ry;
        private String sya;
        private com.bytedance.sdk.openadsdk.dj.zb.ycx syc;
        private List<String> thx;
        private boolean uh;
        private String ul;
        private int wie;
        private com.bytedance.sdk.openadsdk.dj.zb.zb xkz;
        public int ycx;
        private String zb;

        public C0128ycx(long j, tn tnVar) {
            this.wie = -1;
            this.pmi = -1;
            this.ycx = -1;
            if (tnVar != null) {
                this.uh = av.zb(tnVar);
                this.wie = tnVar.dqs();
                this.pmi = tnVar.iq();
                this.ycx = tnVar.pk();
            }
            this.dy = j;
            this.ok = com.bytedance.sdk.component.utils.pmi.sya(com.bytedance.sdk.openadsdk.core.pmi.ycx());
        }

        public void ycx(com.bytedance.sdk.openadsdk.dj.zb.ycx ycxVar) {
            com.bytedance.sdk.openadsdk.lt.zb.ycx().ycx(this.dj, this.htf, this.ul, this.sya);
            this.syc = ycxVar;
            ycx ycxVar2 = new ycx(this);
            try {
                com.bytedance.sdk.openadsdk.dj.zb.zb zbVar = this.xkz;
                if (zbVar != null) {
                    zbVar.ycx(ycxVar2.zb, this.dy);
                } else {
                    new com.bytedance.sdk.openadsdk.dj.zb.sya().ycx(ycxVar2.zb, this.dy);
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfYOhTvJLiR+0Ck7nIZEGrg==", "SOsjkQ==", 622);
            }
            com.bytedance.sdk.openadsdk.dj.ycx.zb.ycx(ycxVar2);
        }

        public C0128ycx dj(String str) {
            this.lud = str;
            return this;
        }

        public C0128ycx fby(String str) {
            this.htf = str;
            return this;
        }

        public C0128ycx lt(String str) {
            this.jw = str;
            return this;
        }

        public C0128ycx lud(String str) {
            this.fby = str;
            return this;
        }

        public C0128ycx sya(String str) {
            this.dj = str;
            return this;
        }

        public C0128ycx ul(String str) {
            this.ul = str;
            return this;
        }

        public C0128ycx zb(String str) {
            this.sya = str;
            return this;
        }

        public C0128ycx ycx(String str) {
            this.ry = str;
            return this;
        }

        public C0128ycx ycx(List<String> list) {
            this.thx = list;
            return this;
        }

        public C0128ycx ycx(JSONObject jSONObject) {
            if (jSONObject == null) {
                return this;
            }
            this.jc = jSONObject;
            return this;
        }
    }

    private void zb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        for (String str : ok.keySet()) {
            try {
                if (jSONObject.has(str)) {
                    Object objOpt = jSONObject.opt(str);
                    jSONObject.remove(str);
                    jSONObject.put(ok.get(str), objOpt);
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "SesjlA65QsKZWQ==", Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE);
            }
        }
    }

    @Override // com.bytedance.sdk.component.lt.ycx.dj.ycx.zb
    public long zb() {
        return this.dj;
    }

    private boolean ycx(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, MBridgeConstans.ENDCARD_URL_TYPE_PL) || TextUtils.isEmpty(str3)) {
            return false;
        }
        str2.getClass();
        switch (str2) {
            case "umeng":
            case "event_v1":
            case "event_v3":
            case "app_union":
                return true;
            default:
                return false;
        }
    }

    @Override // com.bytedance.sdk.component.lt.ycx.dj.ycx.zb
    public JSONObject ycx(String str) {
        return dj();
    }

    @Override // com.bytedance.sdk.component.lt.ycx.dj.ycx.zb
    public long ycx() {
        return this.lud;
    }

    private static void ycx(JSONObject jSONObject, String str) {
        try {
            Set<String> set = ea;
            if (!set.contains(str) && !set.contains(jSONObject.get("label"))) {
                jSONObject.putOpt("is_ad_event", "1");
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "euoIgwayfQ==", "Uv0MkQedbeKWT9lJ", 695);
            htf.sya("AdEvent", th);
        }
    }

    public ycx(String str, JSONObject jSONObject) {
        this.lt = "adiff";
        this.ry = new AtomicBoolean(false);
        this.xkz = new JSONObject();
        this.ycx = str;
        this.zb = jSONObject;
    }
}
