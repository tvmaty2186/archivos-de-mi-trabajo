package com.bytedance.sdk.component.adexpress.ycx.sya;

import android.text.TextUtils;
import android.util.Pair;
import com.applovin.sdk.AppLovinEventTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx {
    private List<C0069ycx> dj;
    private String lt;
    private zb lud;
    private String sya;
    private Map<String, ycx> ul = new ConcurrentHashMap();
    private String ycx;
    private String zb;

    public static ycx lud(String str) {
        if (str == null) {
            return null;
        }
        try {
            return ycx(new JSONObject(str));
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCHK8sXuI=", "b+sghTO3buqPTtJR", "S+8/hgau", 327);
            return null;
        }
    }

    public static ycx ycx(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null) {
            return null;
        }
        ycx ycxVar = new ycx();
        ycxVar.ycx(jSONObject.optString("name"));
        ycxVar.zb(jSONObject.optString("version"));
        ycxVar.sya(jSONObject.optString("main"));
        ycxVar.dj(jSONObject.optString("template_fetch_url", ""));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("resources");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i2);
                C0069ycx c0069ycx = new C0069ycx();
                c0069ycx.ycx(jSONObjectOptJSONObject2.optString("url"));
                c0069ycx.zb(jSONObjectOptJSONObject2.optString("md5"));
                c0069ycx.ycx(jSONObjectOptJSONObject2.optInt(AppLovinEventTypes.USER_COMPLETED_LEVEL));
                arrayList.add(c0069ycx);
            }
        }
        ycxVar.ycx(arrayList);
        try {
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("engines");
            if (jSONObjectOptJSONObject3 != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject3.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    ycx ycxVarYcx = ycx(jSONObjectOptJSONObject3.optJSONObject(next));
                    if (ycxVarYcx != null) {
                        ycxVar.ycx().put(next, ycxVarYcx);
                    }
                }
            }
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCHK8sXuI=", "b+sghTO3buqPTtJR", "S+8/hgau", 373);
            e.getMessage();
        }
        if (jSONObject.has("resources_archive") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("resources_archive")) != null) {
            zb zbVar = new zb();
            zbVar.ycx(jSONObjectOptJSONObject.optString("url"));
            zbVar.zb(jSONObjectOptJSONObject.optString("md5"));
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("map");
            if (jSONObjectOptJSONObject4 != null) {
                Iterator<String> itKeys2 = jSONObjectOptJSONObject4.keys();
                ArrayList arrayList2 = new ArrayList();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    arrayList2.add(new Pair(next2, jSONObjectOptJSONObject4.optString(next2)));
                }
                zbVar.ycx(arrayList2);
            }
            ycxVar.ycx(zbVar);
        }
        if (ycxVar.fby()) {
            return ycxVar;
        }
        return null;
    }

    public String dj() {
        return this.sya;
    }

    public boolean fby() {
        return (TextUtils.isEmpty(dj()) || TextUtils.isEmpty(sya()) || TextUtils.isEmpty(zb())) ? false : true;
    }

    public String jc() {
        JSONObject jSONObjectJw;
        if (!fby() || (jSONObjectJw = jw()) == null) {
            return null;
        }
        return jSONObjectJw.toString();
    }

    public JSONObject jw() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("name", zb());
            jSONObject.putOpt("version", sya());
            jSONObject.putOpt("main", dj());
            if (!TextUtils.isEmpty(this.lt)) {
                jSONObject.put("template_fetch_url", this.lt);
            }
            JSONArray jSONArray = new JSONArray();
            if (lt() != null) {
                for (C0069ycx c0069ycx : lt()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("url", c0069ycx.ycx());
                    jSONObject2.putOpt("md5", c0069ycx.zb());
                    jSONObject2.putOpt(AppLovinEventTypes.USER_COMPLETED_LEVEL, Integer.valueOf(c0069ycx.sya()));
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.putOpt("resources", jSONArray);
            if (!this.ul.isEmpty()) {
                JSONObject jSONObject3 = new JSONObject();
                boolean z = false;
                for (String str : this.ul.keySet()) {
                    ycx ycxVar = this.ul.get(str);
                    if (ycxVar != null) {
                        jSONObject3.put(str, ycxVar.jw());
                        z = true;
                    }
                }
                if (z) {
                    jSONObject.put("engines", jSONObject3);
                }
            }
            zb zbVarLud = lud();
            if (zbVarLud != null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("url", zbVarLud.ycx);
                jSONObject4.put("md5", zbVarLud.zb);
                JSONObject jSONObject5 = new JSONObject();
                List<Pair<String, String>> listZb = zbVarLud.zb();
                if (listZb != null) {
                    for (Pair<String, String> pair : listZb) {
                        jSONObject5.put((String) pair.first, pair.second);
                    }
                }
                jSONObject4.put("map", jSONObject5);
                jSONObject.putOpt("resources_archive", jSONObject4);
            }
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCHK8sXuI=", "b+sghTO3buqPTtJR", "T+EAmge5Ze2TRdk=", 233);
            return null;
        }
    }

    public List<C0069ycx> lt() {
        if (this.dj == null) {
            this.dj = new ArrayList();
        }
        return this.dj;
    }

    public String sya() {
        return this.zb;
    }

    public String ul() {
        return this.lt;
    }

    public String zb() {
        return this.ycx;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.ycx.sya.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class C0069ycx {
        private int sya;
        private String ycx;
        private String zb;

        public boolean equals(Object obj) {
            String str;
            if (!(obj instanceof C0069ycx)) {
                return this == obj;
            }
            String str2 = this.ycx;
            if (str2 != null) {
                C0069ycx c0069ycx = (C0069ycx) obj;
                if (str2.equals(c0069ycx.ycx()) && (str = this.zb) != null && str.equals(c0069ycx.zb())) {
                    return true;
                }
            }
            return false;
        }

        public int sya() {
            return this.sya;
        }

        public String ycx() {
            return this.ycx;
        }

        public String zb() {
            return this.zb;
        }

        public void ycx(String str) {
            this.ycx = str;
        }

        public void zb(String str) {
            this.zb = str;
        }

        public void ycx(int i2) {
            this.sya = i2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class zb {
        private List<Pair<String, String>> sya;
        private String ycx;
        private String zb;

        public String ycx() {
            return this.ycx;
        }

        public void zb(String str) {
            this.zb = str;
        }

        public void ycx(String str) {
            this.ycx = str;
        }

        public List<Pair<String, String>> zb() {
            return this.sya;
        }

        public void ycx(List<Pair<String, String>> list) {
            this.sya = list;
        }
    }

    public void dj(String str) {
        this.lt = str;
    }

    public void sya(String str) {
        this.sya = str;
    }

    public void zb(String str) {
        this.zb = str;
    }

    public zb lud() {
        return this.lud;
    }

    public void ycx(String str) {
        this.ycx = str;
    }

    public void ycx(zb zbVar) {
        this.lud = zbVar;
    }

    public void ycx(List<C0069ycx> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.dj = list;
    }

    public Map<String, ycx> ycx() {
        return this.ul;
    }
}
