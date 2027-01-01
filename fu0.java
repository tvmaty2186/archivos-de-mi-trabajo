package defpackage;

import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.util.g;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class fu0 {
    public static String c;
    public static final fu0 a = new fu0();
    public static final List b = cd1.i(1, 2, 3);
    public static final HashMap d = new HashMap();
    public static final HashMap e = new HashMap();

    public static HashMap b() {
        l lVar = xxa.a;
        String strA = lVar.A();
        boolean zB = Intrinsics.b(c, strA);
        HashMap map = d;
        if (zB) {
            return map;
        }
        map.clear();
        c = strA;
        try {
            g gVar = g.a;
            String strE = g.F().e("bundle_popup_freq_" + lVar.A());
            if (strE.length() != 0) {
                JSONObject jSONObject = new JSONObject(strE);
                Iterator<String> itKeys = jSONObject.keys();
                itKeys.getClass();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("date");
                        strOptString.getClass();
                        int iOptInt = jSONObjectOptJSONObject.optInt("day_count");
                        int iOptInt2 = jSONObjectOptJSONObject.optInt("total_count");
                        int iOptInt3 = jSONObjectOptJSONObject.optInt("unpaid_panel_count");
                        String strOptString2 = jSONObjectOptJSONObject.optString("unpaid_panel_date");
                        strOptString2.getClass();
                        map.put(next, new eu0(iOptInt, iOptInt2, iOptInt3, jSONObjectOptJSONObject.optLong("update_time"), strOptString, strOptString2));
                    }
                }
            }
            return map;
        } catch (Exception e2) {
            jl5.t("load records failed: ", e2.getMessage(), "BundlePopupFrequency");
            return map;
        }
    }

    public static String c(String str) {
        return js1.i(xxa.a.A(), SubSlotAdStatusManager.SPLIT_S, str);
    }

    public static mna d() {
        JSONObject jSONObjectOptJSONObject;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        try {
            g gVar = g.a;
            String strE = g.F().e("bundle_discount_arrive_" + xxa.a.A());
            if (strE.length() == 0) {
                return new mna("", hashSet, map);
            }
            JSONObject jSONObject = new JSONObject(strE);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("met");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    hashSet.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i2)));
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("counts");
            if (jSONObjectOptJSONObject2 != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                itKeys.getClass();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    next.getClass();
                    Integer intOrNull = StringsKt.toIntOrNull(next);
                    if (intOrNull != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject(next)) != null) {
                        HashMap map2 = new HashMap();
                        Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                        itKeys2.getClass();
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            next2.getClass();
                            Integer intOrNull2 = StringsKt.toIntOrNull(next2);
                            if (intOrNull2 != null) {
                                map2.put(Integer.valueOf(intOrNull2.intValue()), Integer.valueOf(jSONObjectOptJSONObject.optInt(next2)));
                            }
                        }
                        map.put(intOrNull, map2);
                    }
                }
            }
            String strOptString = jSONObject.optString("shelf_id");
            strOptString.getClass();
            return new mna(strOptString, hashSet, map);
        } catch (Exception e2) {
            rv.C("BundlePopupFrequency", "load discount arrive failed: " + e2.getMessage());
            return new mna("", hashSet, map);
        }
    }

    public static Pair e() {
        HashMap map = new HashMap();
        try {
            g gVar = g.a;
            String strE = g.F().e("bundle_retain_cancel_" + xxa.a.A());
            if (strE.length() == 0) {
                return new Pair("", map);
            }
            JSONObject jSONObject = new JSONObject(strE);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("counts");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                itKeys.getClass();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    next.getClass();
                    Integer intOrNull = StringsKt.toIntOrNull(next);
                    if (intOrNull != null) {
                        map.put(Integer.valueOf(intOrNull.intValue()), Integer.valueOf(jSONObjectOptJSONObject.optInt(next)));
                    }
                }
            }
            return new Pair(jSONObject.optString("shelf_id"), map);
        } catch (Exception e2) {
            rv.C("BundlePopupFrequency", "load retain cancel failed: " + e2.getMessage());
            return new Pair("", map);
        }
    }

    public static void h() {
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : d.entrySet()) {
                String str = (String) entry.getKey();
                eu0 eu0Var = (eu0) entry.getValue();
                jSONObject.put(str, new JSONObject().put("date", eu0Var.a).put("day_count", eu0Var.b).put("total_count", eu0Var.c).put("unpaid_panel_count", eu0Var.d).put("unpaid_panel_date", eu0Var.e).put("update_time", eu0Var.f));
            }
            g gVar = g.a;
            g.F().j("bundle_popup_freq_" + xxa.a.A(), jSONObject.toString());
        } catch (Exception e2) {
            jl5.t("persist records failed: ", e2.getMessage(), "BundlePopupFrequency");
        }
    }

    public static void j(mna mnaVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : ((HashMap) mnaVar.d).entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                HashMap map = (HashMap) entry.getValue();
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry entry2 : map.entrySet()) {
                    jSONObject2.put(String.valueOf(((Number) entry2.getKey()).intValue()), ((Number) entry2.getValue()).intValue());
                }
                jSONObject.put(String.valueOf(iIntValue), jSONObject2);
            }
            JSONObject jSONObjectPut = new JSONObject().put("shelf_id", (String) mnaVar.b).put("met", new JSONArray((Collection) CollectionsKt.q0((HashSet) mnaVar.c))).put("counts", jSONObject);
            g gVar = g.a;
            g.F().j("bundle_discount_arrive_" + xxa.a.A(), jSONObjectPut.toString());
        } catch (Exception e2) {
            jl5.t("save discount arrive failed: ", e2.getMessage(), "BundlePopupFrequency");
        }
    }

    public static void k(String str, HashMap map) {
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put(String.valueOf(((Number) entry.getKey()).intValue()), ((Number) entry.getValue()).intValue());
            }
            JSONObject jSONObjectPut = new JSONObject().put("shelf_id", str).put("counts", jSONObject);
            g gVar = g.a;
            g.F().j("bundle_retain_cancel_" + xxa.a.A(), jSONObjectPut.toString());
        } catch (Exception e2) {
            jl5.t("save retain cancel failed: ", e2.getMessage(), "BundlePopupFrequency");
        }
    }

    public static String l() {
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
        str.getClass();
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0047  */
    /* JADX WARN: Code duplicated, block: B:30:0x0049 A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:3:0x0001, B:10:0x0010, B:12:0x001c, B:24:0x0031, B:26:0x003f, B:30:0x0049, B:33:0x004e, B:35:0x005a), top: B:44:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x004d  */
    public final synchronized boolean a(int i2, int i3, String str) {
        try {
            str.getClass();
            boolean z = false;
            if (str.length() == 0 || i3 <= 0) {
                return false;
            }
            eu0 eu0Var = (eu0) b().get(str);
            if (eu0Var == null) {
                eu0Var = new eu0();
            }
            if (i2 == 1) {
                if ((Intrinsics.b(eu0Var.a, l()) ? eu0Var.b : 0) < i3) {
                    z = true;
                }
            } else if (i2 == 2) {
                if (eu0Var.c < i3) {
                    z = true;
                }
            } else if (i2 == 3) {
                Integer num = (Integer) e.get(c(str));
                if ((num != null ? num.intValue() : 0) < i3) {
                    z = true;
                }
            } else if (i2 == 4) {
                if (eu0Var.c < i3) {
                    z = true;
                }
            }
            return z;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void f(int i2, String str) {
        if (str.length() != 0 && i2 != 1 && b.contains(Integer.valueOf(i2))) {
            mna mnaVarD = d();
            if (!Intrinsics.b((String) mnaVarD.b, str)) {
                mnaVarD = new mna(str, new HashSet(), new HashMap());
            }
            if (((HashSet) mnaVarD.c).add(Integer.valueOf(i2))) {
                j(mnaVarD);
            }
        }
    }

    public final synchronized void g(String str) {
        try {
            str.getClass();
            if (str.length() == 0) {
                return;
            }
            eu0 eu0Var = (eu0) b().get(str);
            if (eu0Var == null) {
                eu0Var = new eu0();
            }
            String strL = l();
            eu0Var.b = Intrinsics.b(eu0Var.a, strL) ? eu0Var.b + 1 : 1;
            eu0Var.a = strL;
            eu0Var.c++;
            HashMap map = e;
            String strC = c(str);
            Integer num = (Integer) map.get(c(str));
            map.put(strC, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
            eu0Var.f = System.currentTimeMillis();
            b().put(str, eu0Var);
            h();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void i(int i2, String str) {
        try {
            if (str.length() == 0) {
                return;
            }
            mna mnaVarD = d();
            if (!Intrinsics.b((String) mnaVarD.b, str)) {
                mnaVarD = new mna(str, new HashSet(), new HashMap());
            }
            HashMap map = (HashMap) mnaVarD.d;
            Integer numValueOf = Integer.valueOf(i2);
            Object map2 = map.get(numValueOf);
            if (map2 == null) {
                map2 = new HashMap();
                map.put(numValueOf, map2);
            }
            HashMap map3 = (HashMap) map2;
            Iterator it = b.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (iIntValue == 1 || ((HashSet) mnaVarD.c).contains(Integer.valueOf(iIntValue))) {
                    Integer numValueOf2 = Integer.valueOf(iIntValue);
                    Integer num = (Integer) map3.get(Integer.valueOf(iIntValue));
                    map3.put(numValueOf2, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                }
            }
            j(mnaVarD);
        } catch (Throwable th) {
            throw th;
        }
    }
}
