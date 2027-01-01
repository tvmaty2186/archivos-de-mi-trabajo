package com.mbridge.msdk.foundation.cache;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.j;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.c1;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.q0;
import defpackage.dv9;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static String e = "BaseCandidateCache";
    public static int f = 4;
    protected com.mbridge.msdk.foundation.db.c a;
    private JSONArray b;
    private JSONObject c;
    private String d;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.cache.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class C0226a implements Comparator<b> {
        public C0226a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            return Double.compare(bVar.b, bVar2.b);
        }
    }

    private List<Map<Integer, String>> b(List<Map<Integer, String>> list, int i2, String str, String str2) {
        if (list == null || list.size() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            Map<Integer, String> map = list.get(i3);
            if (map != null && map.size() > 0) {
                for (Map.Entry<Integer, String> entry : map.entrySet()) {
                    map.put(entry.getKey(), a(entry.getValue(), i2, str, str2));
                }
                arrayList.add(map);
            }
        }
        return arrayList;
    }

    public void a(List<CampaignEx> list, com.mbridge.msdk.foundation.same.report.metrics.c cVar, String str, int i2, String str2, int i3, double d) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        CampaignEx campaignEx = list.get(i4);
                        campaignEx.setReadyState(0);
                        if (cVar != null) {
                            campaignEx.setNLRid(cVar.t());
                        }
                        campaignEx.setNRid(str);
                        campaignEx.setReasond(str2);
                        campaignEx.setTyped(i2);
                        String strB = k0.b(d + "");
                        campaignEx.setNoticeUrl(a(campaignEx.getNoticeUrl(), i3, str, strB));
                        campaignEx.setClickURL(a(campaignEx.getClickURL(), i3, str, strB));
                        campaignEx.setImpressionURL(a(campaignEx.getImpressionURL(), i3, str, strB));
                        campaignEx.setOnlyImpressionURL(a(campaignEx.getOnlyImpressionURL(), i3, str, strB));
                        campaignEx.setAdvImp(a(campaignEx.getAdvImpList(), i3, str, strB));
                        j nativeVideoTracking = campaignEx.getNativeVideoTracking();
                        if (nativeVideoTracking != null) {
                            nativeVideoTracking.d(a(nativeVideoTracking.i(), i3, str, strB));
                            nativeVideoTracking.c(a(nativeVideoTracking.h(), i3, str, strB));
                            nativeVideoTracking.k(a(nativeVideoTracking.p(), i3, str, strB));
                            nativeVideoTracking.s(a(nativeVideoTracking.y(), i3, str, strB));
                            nativeVideoTracking.a(a(nativeVideoTracking.d(), i3, str, strB));
                            nativeVideoTracking.b(a(nativeVideoTracking.g(), i3, str, strB));
                            nativeVideoTracking.e(a(nativeVideoTracking.j(), i3, str, strB));
                            nativeVideoTracking.t(a(nativeVideoTracking.z(), i3, str, strB));
                            nativeVideoTracking.u(a(nativeVideoTracking.z(), i3, str, strB));
                            nativeVideoTracking.v(a(nativeVideoTracking.B(), i3, str, strB));
                            nativeVideoTracking.f(a(nativeVideoTracking.k(), i3, str, strB));
                            nativeVideoTracking.g(a(nativeVideoTracking.l(), i3, str, strB));
                            nativeVideoTracking.h(a(nativeVideoTracking.m(), i3, str, strB));
                            nativeVideoTracking.i(a(nativeVideoTracking.n(), i3, str, strB));
                            nativeVideoTracking.j(a(nativeVideoTracking.o(), i3, str, strB));
                            nativeVideoTracking.l(a(nativeVideoTracking.q(), i3, str, strB));
                            nativeVideoTracking.q(a(nativeVideoTracking.w(), i3, str, strB));
                            nativeVideoTracking.m(a(nativeVideoTracking.r(), i3, str, strB));
                            nativeVideoTracking.r(a(nativeVideoTracking.x(), i3, str, strB));
                            nativeVideoTracking.n(a(nativeVideoTracking.s(), i3, str, strB));
                            nativeVideoTracking.a(b(nativeVideoTracking.t(), i3, str, strB));
                            nativeVideoTracking.p(a(nativeVideoTracking.v(), i3, str, strB));
                            nativeVideoTracking.o(a(nativeVideoTracking.u(), i3, str, strB));
                            campaignEx.setNativeVideoTracking(nativeVideoTracking);
                            campaignEx.setNativeVideoTrackingString(CampaignEx.object2TrackingStr(nativeVideoTracking));
                        }
                        campaignEx.setPv_urls(a(campaignEx.getPv_urls(), i3, str, strB));
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public JSONObject c(String str) {
        JSONArray jSONArray = this.b;
        if (jSONArray == null) {
            return null;
        }
        if (jSONArray.length() <= 1) {
            return this.b.optJSONObject(0);
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (int i2 = 0; i2 < this.b.length(); i2++) {
            try {
                JSONObject jSONObjectOptJSONObject = this.b.optJSONObject(i2);
                if (jSONObjectOptJSONObject != null && str.equals(jSONObjectOptJSONObject.getString("g"))) {
                    this.c = jSONObjectOptJSONObject;
                    return jSONObjectOptJSONObject;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    public String d(String str) {
        c cVarA = a(str);
        if (cVarA != null && cVarA.g() != c.k && cVarA.g() != c.f1325i) {
            String[] strArrSplit = k0.a(str.split("_")[3]).split("\\|");
            if (strArrSplit.length > 1) {
                return strArrSplit[1];
            }
        }
        return "";
    }

    public void e(String str) {
        this.d = str;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class b {
        private com.mbridge.msdk.foundation.cache.b a;
        private double b;

        public b(double d, com.mbridge.msdk.foundation.cache.b bVar) {
            this.b = d;
            this.a = bVar;
        }

        public com.mbridge.msdk.foundation.cache.b a() {
            return this.a;
        }
    }

    public double b(String str) {
        c cVarA = a(str);
        if (cVarA != null && cVarA.g() != c.k && cVarA.g() != c.f1325i) {
            try {
                String[] strArrSplit = k0.a(str.split("_")[3]).split("\\|");
                if (strArrSplit.length > 0) {
                    return Double.parseDouble(strArrSplit[0]);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return -1.0d;
    }

    public c a(String str) {
        c cVar = new c();
        if (!TextUtils.isEmpty(str) && str.split("_").length > 3 && !TextUtils.isEmpty(str.split("_")[3])) {
            JSONArray jSONArray = this.b;
            if (jSONArray != null && jSONArray.length() != 0) {
                String strA = k0.a(str.split("_")[3]);
                if (TextUtils.isEmpty(strA)) {
                    cVar.d("bid token exception:decode error");
                    cVar.a(c.f1325i);
                    return cVar;
                }
                String[] strArrSplit = strA.split("\\|");
                if (strArrSplit.length == 0) {
                    cVar.d("bid token can not get bid price");
                    cVar.a(c.f1325i);
                    return cVar;
                }
                if (strArrSplit.length > 0) {
                    try {
                        Double.parseDouble(strArrSplit[0]);
                    } catch (Exception unused) {
                        cVar.d("bid token can not cast bid price");
                        cVar.a(c.f1325i);
                        return cVar;
                    }
                }
                if (TextUtils.isEmpty(this.d)) {
                    cVar.d("unitId is empty");
                    cVar.a(c.k);
                }
                return cVar;
            }
            cVar.d("config is empty");
            cVar.a(c.f1325i);
            return cVar;
        }
        cVar.d("bid token exception");
        cVar.a(c.f1325i);
        return cVar;
    }

    public void a(JSONArray jSONArray) {
        this.b = jSONArray;
    }

    public void a(int i2) {
        com.mbridge.msdk.foundation.db.c cVar = this.a;
        if (cVar != null) {
            cVar.a(this.d, i2);
            a(f, 1, null, true, "", "", i2, this.d);
        }
    }

    public c a() {
        c cVar = new c();
        try {
            JSONArray jSONArray = this.b;
            if (jSONArray != null && jSONArray.length() != 0) {
                if (this.a == null) {
                    cVar.d("db error");
                    cVar.a(c.k);
                }
                return cVar;
            }
            cVar.d("setting config is null");
            cVar.a(c.f1325i);
            return cVar;
        } catch (Exception unused) {
            cVar.d("checkConfigAndDB exception");
            cVar.a(c.k);
            return cVar;
        }
    }

    public List<com.mbridge.msdk.foundation.cache.b> a(int i2, long j) {
        if (i2 >= 0) {
            a(i2);
        }
        com.mbridge.msdk.foundation.db.c cVar = this.a;
        if (cVar != null) {
            return cVar.a(this.d, j);
        }
        return null;
    }

    public void a(List<b> list, int i2) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    Collections.sort(list, new C0226a());
                    int size = list.size() - i2;
                    if (size > 0) {
                        List<b> listSubList = list.subList(0, size);
                        if (this.a == null || listSubList.size() <= 0) {
                            return;
                        }
                        for (int i3 = 0; i3 < listSubList.size(); i3++) {
                            com.mbridge.msdk.foundation.cache.b bVar = listSubList.get(i3).a;
                            this.a.a(this.d, bVar.e(), bVar.d());
                            a(f, 1, null, true, bVar.e(), bVar.d(), -1, this.d);
                        }
                    }
                }
            } catch (Exception e2) {
                q0.a(e, e2);
            }
        }
    }

    private String a(String str, int i2, String str2, String str3) {
        if (TextUtils.isEmpty(str) || str.contains("ca_sce") || str.contains("real_rid") || str.contains("real_bp")) {
            return str;
        }
        if (c1.c(str) > 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("&ca_sce=");
            sb.append(i2);
            sb.append("&real_rid=");
            sb.append(str2);
            return dv9.l(sb, "&real_bp=", str3);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("?ca_sce=");
        sb2.append(i2);
        sb2.append("&real_rid=");
        sb2.append(str2);
        return dv9.l(sb2, "&real_bp=", str3);
    }

    private String a(Map<Integer, String> map, int i2, String str, String str2) {
        if (map == null || map.size() == 0) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            for (Map.Entry<Integer, String> entry : map.entrySet()) {
                String value = entry.getValue();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(CampaignEx.JSON_AD_IMP_KEY, entry.getKey());
                jSONObject.put("url", a(value, i2, str, str2));
                jSONArray.put(jSONObject);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (jSONArray.length() == 0) {
            return null;
        }
        return jSONArray.toString();
    }

    private String[] a(String[] strArr, int i2, String str, String str2) {
        if (strArr == null || strArr.length == 0) {
            return strArr;
        }
        String[] strArr2 = new String[strArr.length];
        for (int i3 = 0; i3 < strArr.length; i3++) {
            strArr2[i3] = a(strArr[i3], i2, str, str2);
        }
        return strArr2;
    }

    private List<String> a(List<String> list, int i2, String str, String str2) {
        if (list == null || list.size() == 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            arrayList.add(a(list.get(i3), i2, str, str2));
        }
        return arrayList;
    }

    public long a(List<CampaignEx> list, String str) {
        if (list == null || list.size() == 0) {
            return 0L;
        }
        String ecppv = list.get(0).getEcppv();
        if (TextUtils.isEmpty(ecppv)) {
            return 0L;
        }
        String strA = k0.a(ecppv);
        if (TextUtils.isEmpty(strA)) {
            return 0L;
        }
        try {
            if (Double.parseDouble(strA) <= 0.0d) {
                return 0L;
            }
            JSONObject jSONObjectC = c(d(str));
            int iOptInt = jSONObjectC != null ? jSONObjectC.optInt("max_cache_num", 20) : 20;
            com.mbridge.msdk.foundation.db.c cVar = this.a;
            if (cVar == null || iOptInt <= 0) {
                return -1L;
            }
            return cVar.a(list, this.d);
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1L;
        }
    }

    public void a(String str, String str2, int i2, String str3) {
        try {
            if (this.a != null && !TextUtils.isEmpty(str3)) {
                if (i2 == 1) {
                    this.a.a(str2, str, this.d, i2);
                    a(f, 3, null, true, str2, str, -1, this.d);
                } else if (i2 == 2) {
                    this.a.a(this.d, str2, str);
                    a(f, 1, null, true, str2, str, -1, this.d);
                } else {
                    if (i2 != 3) {
                        return;
                    }
                    this.a.b(str2, str, this.d);
                    a(f, 4, null, true, str2, str, -1, this.d);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(int i2, int i3, List<CampaignEx> list, boolean z, String str, String str2, int i4, String str3) {
        String currentLocalRid;
        com.mbridge.msdk.foundation.db.c cVar;
        e eVar = new e();
        try {
            eVar.a("type", i3 + "");
            eVar.a("result", z ? "1" : "2");
            eVar.a("max_usage_limit", i4 + "");
            eVar.a("unit_id", str3 + "");
            eVar.a("scene", "db");
            JSONObject jSONObject = this.c;
            if (jSONObject != null) {
                eVar.a("config", jSONObject.toString());
            }
            if (i3 == 1 && TextUtils.isEmpty(str2) && (cVar = this.a) != null) {
                try {
                    List<com.mbridge.msdk.foundation.cache.b> listA = cVar.a(str3, -1, -1L);
                    JSONArray jSONArray = new JSONArray();
                    if (listA != null && listA.size() > 0) {
                        for (int i5 = 0; i5 < listA.size(); i5++) {
                            com.mbridge.msdk.foundation.cache.b bVar = listA.get(i5);
                            if (bVar != null) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("rid", bVar.e());
                                jSONObject2.put(CampaignEx.JSON_KEY_ST_TS, bVar.h());
                                jSONObject2.put("lrid", bVar.d());
                                jSONObject2.put("ecppv", k0.b(bVar.b() + ""));
                                jSONObject2.put("state", bVar.g());
                                jSONObject2.put("showCount", bVar.f());
                                jSONObject2.put("interval_ts", bVar.c());
                                jSONArray.put(jSONObject2);
                            }
                        }
                    }
                    eVar.a("cache", jSONArray.toString());
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
            com.mbridge.msdk.foundation.same.report.metrics.c cVar2 = null;
            if (list == null || list.size() <= 0) {
                currentLocalRid = str2;
            } else {
                try {
                    JSONArray jSONArray2 = new JSONArray();
                    CampaignEx campaignEx = list.get(0);
                    if (campaignEx != null) {
                        currentLocalRid = campaignEx.getCurrentLocalRid();
                        try {
                            cVar2 = com.mbridge.msdk.foundation.same.report.metrics.d.b().b(currentLocalRid);
                        } catch (JSONException e3) {
                            e = e3;
                            e.printStackTrace();
                        }
                    } else {
                        currentLocalRid = str2;
                    }
                    for (int i6 = 0; i6 < list.size(); i6++) {
                        CampaignEx campaignEx2 = list.get(i6);
                        if (campaignEx2 != null) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("rid", campaignEx2.getRequestId());
                            jSONObject3.put("rid_n", campaignEx2.getRequestIdNotice());
                            jSONArray2.put(jSONObject3);
                        }
                    }
                    eVar.a("c_info", jSONArray2.toString());
                } catch (JSONException e4) {
                    e = e4;
                    currentLocalRid = str2;
                }
            }
            eVar.a("rid", str);
            eVar.a("lrid", currentLocalRid);
            if (cVar2 == null) {
                cVar2 = new com.mbridge.msdk.foundation.same.report.metrics.c();
            }
            cVar2.n(str3);
            cVar2.a("m_candidate_db", eVar);
            com.mbridge.msdk.foundation.same.report.metrics.d.b().a("m_candidate_db", cVar2);
        } catch (Exception e5) {
            e5.printStackTrace();
        }
    }
}
