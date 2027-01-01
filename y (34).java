package com.facebook.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.tapjoy.TJKeyValueStorageKt;
import defpackage.aa4;
import defpackage.k5c;
import defpackage.n64;
import defpackage.wq8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y {
    public static final AtomicBoolean a;
    public static final ConcurrentLinkedQueue b;
    public static final ConcurrentHashMap c;
    public static Long d;
    public static aa4 e;

    static {
        wq8.a(y.class).getSimpleName();
        a = new AtomicBoolean(false);
        b = new ConcurrentLinkedQueue();
        c = new ConcurrentHashMap();
    }

    public static JSONObject a() {
        Bundle bundleF = k5c.f("platform", "android");
        com.facebook.j0 j0Var = com.facebook.j0.a;
        bundleF.putString("sdk_version", "18.0.3");
        bundleF.putString("fields", "gatekeepers");
        String str = com.facebook.q0.j;
        com.facebook.q0 q0VarR = com.facebook.g.r(null, String.format("app/%s", Arrays.copyOf(new Object[]{"mobile_sdk_gk"}, 1)), null);
        q0VarR.d = bundleF;
        JSONObject jSONObject = q0VarR.c().d;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    public static final boolean b(String str, String str2, boolean z) {
        HashMap map;
        ConcurrentHashMap concurrentHashMap;
        Boolean bool;
        str.getClass();
        ArrayList arrayList = null;
        c(null);
        ConcurrentHashMap concurrentHashMap2 = c;
        if (concurrentHashMap2.containsKey(str2)) {
            aa4 aa4Var = e;
            if (aa4Var != null && (concurrentHashMap = (ConcurrentHashMap) ((ConcurrentHashMap) aa4Var.b).get(str2)) != null) {
                arrayList = new ArrayList(concurrentHashMap.size());
                Iterator it = concurrentHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add((n64) ((Map.Entry) it.next()).getValue());
                }
            }
            int i2 = 0;
            if (arrayList != null) {
                map = new HashMap();
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    n64 n64Var = (n64) obj;
                    map.put(n64Var.a, Boolean.valueOf(n64Var.b));
                }
            } else {
                HashMap map2 = new HashMap();
                JSONObject jSONObject = (JSONObject) concurrentHashMap2.get(str2);
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    next.getClass();
                    map2.put(next, Boolean.valueOf(jSONObject.optBoolean(next)));
                }
                aa4 aa4Var2 = e;
                if (aa4Var2 == null) {
                    aa4Var2 = new aa4(17);
                }
                ArrayList arrayList2 = new ArrayList(map2.size());
                for (Map.Entry entry : map2.entrySet()) {
                    arrayList2.add(new n64((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue()));
                }
                ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
                int size2 = arrayList2.size();
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    n64 n64Var2 = (n64) obj2;
                    concurrentHashMap3.put(n64Var2.a, n64Var2);
                }
                ((ConcurrentHashMap) aa4Var2.b).put(str2, concurrentHashMap3);
                e = aa4Var2;
                map = map2;
            }
        } else {
            map = new HashMap();
        }
        return (map.containsKey(str) && (bool = (Boolean) map.get(str)) != null) ? bool.booleanValue() : z;
    }

    public static final synchronized void c(v vVar) {
        if (vVar != null) {
            try {
                b.add(vVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        String strB = com.facebook.j0.b();
        Long l = d;
        if (l != null && System.currentTimeMillis() - l.longValue() < 3600000 && c.containsKey(strB)) {
            e();
            return;
        }
        Context contextA = com.facebook.j0.a();
        String str = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{strB}, 1));
        JSONObject jSONObject = null;
        String string = contextA.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).getString(str, null);
        if (!g1.y(string)) {
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException unused) {
                com.facebook.j0 j0Var = com.facebook.j0.a;
            }
            if (jSONObject != null) {
                d(strB, jSONObject);
            }
        }
        Executor executorD = com.facebook.j0.d();
        if (a.compareAndSet(false, true)) {
            executorD.execute(new x(strB, contextA, str));
        }
    }

    public static final synchronized JSONObject d(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        try {
            jSONObject2 = (JSONObject) c.get(str);
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.optJSONObject(0) : null;
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("gatekeepers");
            if (jSONArrayOptJSONArray2 == null) {
                jSONArrayOptJSONArray2 = new JSONArray();
            }
            int length = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length; i2++) {
                try {
                    JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i2);
                    jSONObject2.put(jSONObject3.getString(TJKeyValueStorageKt.KEY), jSONObject3.getBoolean("value"));
                } catch (JSONException unused) {
                    com.facebook.j0 j0Var = com.facebook.j0.a;
                }
            }
            c.put(str, jSONObject2);
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject2;
    }

    public static void e() {
        Handler handler = new Handler(Looper.getMainLooper());
        while (true) {
            ConcurrentLinkedQueue concurrentLinkedQueue = b;
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            v vVar = (v) concurrentLinkedQueue.poll();
            if (vVar != null) {
                handler.post(new com.appsflyer.a(vVar, 5));
            }
        }
    }
}
