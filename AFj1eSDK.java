package com.appsflyer.internal;

import defpackage.a05;
import defpackage.dd1;
import defpackage.jg8;
import defpackage.rn1;
import defpackage.tb9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFj1eSDK {
    private static final List<Object> AFAdRevenueData(JSONArray jSONArray) throws JSONException {
        IntRange intRangeJ = jg8.j(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(dd1.o(intRangeJ, 10));
        Iterator it = intRangeJ.iterator();
        while (it.hasNext()) {
            Object obj = jSONArray.get(((a05) it).nextInt());
            obj.getClass();
            arrayList.add(getMediationNetwork(obj));
        }
        return arrayList;
    }

    @NotNull
    public static final Map<String, Object> getCurrencyIso4217Code(@NotNull JSONObject jSONObject) throws JSONException {
        jSONObject.getClass();
        Iterator<String> itKeys = jSONObject.keys();
        itKeys.getClass();
        rn1 rn1VarC = tb9.c(itKeys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : rn1VarC) {
            Object obj2 = jSONObject.get((String) obj);
            obj2.getClass();
            linkedHashMap.put(obj, getMediationNetwork(obj2));
        }
        return linkedHashMap;
    }

    private static final Object getMediationNetwork(Object obj) {
        if (obj instanceof JSONArray) {
            return AFAdRevenueData((JSONArray) obj);
        }
        if (obj instanceof JSONObject) {
            return getCurrencyIso4217Code((JSONObject) obj);
        }
        if (Intrinsics.b(obj, JSONObject.NULL)) {
            return null;
        }
        return obj;
    }
}
