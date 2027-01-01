package com.facebook.internal;

import android.os.Bundle;
import defpackage.l2c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f {
    public static final HashMap a;

    static {
        HashMap map = new HashMap();
        a = map;
        map.put(Boolean.class, new e(0));
        map.put(Integer.class, new e(1));
        map.put(Long.class, new e(2));
        map.put(Double.class, new e(3));
        map.put(String.class, new e(4));
        map.put(String[].class, new e(5));
        map.put(JSONArray.class, new e(6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Bundle a(JSONObject jSONObject) throws JSONException {
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (obj != JSONObject.NULL) {
                if (!(obj instanceof JSONObject)) {
                    e eVar = (e) a.get(obj.getClass());
                    if (eVar == null) {
                        l2c.h(obj.getClass(), "Unsupported type: ");
                        return null;
                    }
                    next.getClass();
                    int i2 = eVar.a;
                    next.getClass();
                    switch (i2) {
                        case 0:
                            bundle.putBoolean(next, ((Boolean) obj).booleanValue());
                            break;
                        case 1:
                            bundle.putInt(next, ((Integer) obj).intValue());
                            break;
                        case 2:
                            bundle.putLong(next, ((Long) obj).longValue());
                            break;
                        case 3:
                            bundle.putDouble(next, ((Double) obj).doubleValue());
                            break;
                        case 4:
                            bundle.putString(next, (String) obj);
                            break;
                        case 5:
                            throw new IllegalArgumentException("Unexpected type from JSON");
                        default:
                            JSONArray jSONArray = (JSONArray) obj;
                            ArrayList arrayList = new ArrayList();
                            if (jSONArray.length() != 0) {
                                int length = jSONArray.length();
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= length) {
                                        bundle.putStringArrayList(next, arrayList);
                                        break;
                                    }
                                    Object obj2 = jSONArray.get(i3);
                                    if (!(obj2 instanceof String)) {
                                        l2c.h(obj2.getClass(), "Unexpected type in an array: ");
                                        break;
                                    }
                                    arrayList.add(obj2);
                                    i3++;
                                }
                            } else {
                                bundle.putStringArrayList(next, arrayList);
                            }
                            break;
                    }
                } else {
                    bundle.putBundle(next, a((JSONObject) obj));
                }
            }
        }
        return bundle;
    }
}
