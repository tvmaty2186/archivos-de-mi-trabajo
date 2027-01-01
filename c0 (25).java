package com.facebook.internal;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.tapjoy.TJKeyValueStorageKt;
import defpackage.cd1;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.qub;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {
    public static final c0 a = new c0();
    public static final List b = cd1.i("supports_implicit_sdk_logging", "gdpv4_nux_content", "gdpv4_nux_enabled", "android_dialog_configs", "android_sdk_error_categories", "app_events_session_timeout", "app_events_feature_bitmask", "auto_event_mapping_android", "seamless_login", "smart_login_bookmark_icon_url", "smart_login_menu_icon_url", "restrictive_data_filter_params", "aam_rules", "suggested_events_setting", "protected_mode_rules", "auto_log_app_events_default", "auto_log_app_events_enabled", ij6.i(')', Build.VERSION.RELEASE, new StringBuilder("app_events_config.os_version(")));
    public static final ConcurrentHashMap c = new ConcurrentHashMap();
    public static final AtomicReference d = new AtomicReference(FetchedAppSettingsManager$FetchAppSettingState.NOT_LOADED);
    public static final ConcurrentLinkedQueue e = new ConcurrentLinkedQueue();
    public static boolean f;

    public static JSONObject a() {
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(b);
        bundle.putString("fields", TextUtils.join(",", arrayList));
        String str = com.facebook.q0.j;
        com.facebook.q0 q0VarR = com.facebook.g.r(null, MBridgeConstans.DYNAMIC_VIEW_WX_APP, null);
        q0VarR.f929i = true;
        q0VarR.d = bundle;
        JSONObject jSONObject = q0VarR.c().d;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    public static final a0 b(String str) {
        return (a0) c.get(str);
    }

    public static final HashMap c() {
        JSONObject jSONObject;
        String string = com.facebook.j0.a().getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0).getString(String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{com.facebook.j0.b()}, 1)), null);
        if (!g1.y(string)) {
            if (string != null) {
                try {
                    jSONObject = new JSONObject(string);
                } catch (JSONException unused) {
                    com.facebook.j0 j0Var = com.facebook.j0.a;
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    return h(jSONObject);
                }
            } else {
                j2b.h("Required value was null.");
            }
        }
        return null;
    }

    public static final void d() {
        Context contextA = com.facebook.j0.a();
        String strB = com.facebook.j0.b();
        boolean zY = g1.y(strB);
        c0 c0Var = a;
        AtomicReference atomicReference = d;
        if (zY) {
            atomicReference.set(FetchedAppSettingsManager$FetchAppSettingState.ERROR);
            c0Var.j();
            return;
        }
        if (c.containsKey(strB)) {
            atomicReference.set(FetchedAppSettingsManager$FetchAppSettingState.SUCCESS);
            c0Var.j();
            return;
        }
        FetchedAppSettingsManager$FetchAppSettingState fetchedAppSettingsManager$FetchAppSettingState = FetchedAppSettingsManager$FetchAppSettingState.NOT_LOADED;
        FetchedAppSettingsManager$FetchAppSettingState fetchedAppSettingsManager$FetchAppSettingState2 = FetchedAppSettingsManager$FetchAppSettingState.LOADING;
        if (!qub.A(atomicReference, fetchedAppSettingsManager$FetchAppSettingState, fetchedAppSettingsManager$FetchAppSettingState2) && !qub.A(atomicReference, FetchedAppSettingsManager$FetchAppSettingState.ERROR, fetchedAppSettingsManager$FetchAppSettingState2)) {
            c0Var.j();
        } else {
            com.facebook.j0.d().execute(new x(contextA, String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{strB}, 1)), strB));
        }
    }

    public static a0 e(String str, JSONObject jSONObject) {
        o oVar;
        String strOptString;
        Long lValueOf;
        JSONArray jSONArrayOptJSONArray;
        Map map;
        str.getClass();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("android_sdk_error_categories");
        if (jSONArrayOptJSONArray2 == null) {
            oVar = null;
        } else {
            int length = jSONArrayOptJSONArray2.length();
            HashMap mapU = null;
            HashMap mapU2 = null;
            HashMap mapU3 = null;
            String strOptString2 = null;
            String strOptString3 = null;
            String strOptString4 = null;
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i2);
                if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("name")) != null) {
                    if (strOptString.equalsIgnoreCase("other")) {
                        strOptString2 = jSONObjectOptJSONObject.optString("recovery_message", null);
                        mapU = com.facebook.g.u(jSONObjectOptJSONObject);
                    } else if (strOptString.equalsIgnoreCase("transient")) {
                        strOptString3 = jSONObjectOptJSONObject.optString("recovery_message", null);
                        mapU2 = com.facebook.g.u(jSONObjectOptJSONObject);
                    } else if (strOptString.equalsIgnoreCase("login_recoverable")) {
                        strOptString4 = jSONObjectOptJSONObject.optString("recovery_message", null);
                        mapU3 = com.facebook.g.u(jSONObjectOptJSONObject);
                    }
                }
            }
            oVar = new o(mapU, mapU2, mapU3, strOptString2, strOptString3, strOptString4);
        }
        if (oVar == null) {
            oVar = o.g.g();
        }
        o oVar2 = oVar;
        int iOptInt = jSONObject.optInt("app_events_feature_bitmask", 0);
        boolean z = (iOptInt & 8) != 0;
        boolean z2 = (iOptInt & 16) != 0;
        boolean z3 = (iOptInt & 32) != 0;
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("auto_event_mapping_android");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("app_events_config");
        boolean zOptBoolean = jSONObject.optBoolean("supports_implicit_sdk_logging", false);
        String strOptString5 = jSONObject.optString("gdpv4_nux_content", "");
        strOptString5.getClass();
        boolean zOptBoolean2 = jSONObject.optBoolean("gdpv4_nux_enabled", false);
        int iOptInt2 = jSONObject.optInt("app_events_session_timeout", 60);
        c1 c1Var = SmartLoginOption.Companion;
        long jOptLong = jSONObject.optLong("seamless_login");
        c1Var.getClass();
        EnumSet enumSetA = c1.a(jOptLong);
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("android_dialog_configs");
        HashMap map2 = new HashMap();
        if (jSONObjectOptJSONObject3 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("data")) != null) {
            int length2 = jSONArrayOptJSONArray.length();
            int i3 = 0;
            while (i3 < length2) {
                JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray.optJSONObject(i3);
                jSONObjectOptJSONObject4.getClass();
                z zVarH = v0.h(jSONObjectOptJSONObject4);
                if (zVarH != null) {
                    String strA = zVarH.a();
                    Map map3 = (Map) map2.get(strA);
                    if (map3 == null) {
                        map = new HashMap();
                        map2.put(strA, map);
                    } else {
                        map = map3;
                    }
                    map.put(zVarH.b(), zVarH);
                }
                i3++;
                jSONArrayOptJSONArray = jSONArrayOptJSONArray;
            }
        }
        String strOptString6 = jSONObject.optString("smart_login_bookmark_icon_url");
        strOptString6.getClass();
        String strOptString7 = jSONObject.optString("smart_login_menu_icon_url");
        strOptString7.getClass();
        String strOptString8 = jSONObject.optString("sdk_update_message");
        strOptString8.getClass();
        String strOptString9 = jSONObject.optString("aam_rules");
        String strOptString10 = jSONObject.optString("suggested_events_setting");
        String strOptString11 = jSONObject.optString("restrictive_data_filter_params");
        JSONArray jSONArrayI = i("standard_params", jSONObject.optJSONObject("protected_mode_rules"));
        JSONArray jSONArrayI2 = i("maca_rules", jSONObject.optJSONObject("protected_mode_rules"));
        HashMap mapH = h(jSONObject);
        JSONArray jSONArrayI3 = i("blocklist_events", jSONObject.optJSONObject("protected_mode_rules"));
        JSONArray jSONArrayI4 = i("redacted_events", jSONObject.optJSONObject("protected_mode_rules"));
        JSONArray jSONArrayI5 = i("sensitive_params", jSONObject.optJSONObject("protected_mode_rules"));
        JSONArray jSONArrayI6 = i("standard_params_schema", jSONObject.optJSONObject("protected_mode_rules"));
        JSONArray jSONArrayI7 = i("standard_params_blocked", jSONObject.optJSONObject("protected_mode_rules"));
        ArrayList arrayListF = f("fb_currency", jSONObjectOptJSONObject2);
        ArrayList arrayListF2 = f("_valueToSum", jSONObjectOptJSONObject2);
        ArrayList arrayListG = g(jSONObjectOptJSONObject2, false);
        ArrayList arrayListG2 = g(jSONObjectOptJSONObject2, true);
        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("app_events_config");
        if (jSONObjectOptJSONObject5 != null) {
            try {
                lValueOf = Long.valueOf(jSONObjectOptJSONObject5.optLong("iap_manual_and_auto_log_dedup_window_millis"));
            } catch (Exception unused) {
                lValueOf = null;
            }
        } else {
            lValueOf = null;
        }
        a0 a0Var = new a0(zOptBoolean, strOptString5, zOptBoolean2, iOptInt2, enumSetA, map2, z, oVar2, strOptString6, strOptString7, z2, z3, jSONArrayOptJSONArray3, strOptString8, strOptString9, strOptString10, strOptString11, jSONArrayI, jSONArrayI2, mapH, jSONArrayI3, jSONArrayI4, jSONArrayI5, jSONArrayI6, jSONArrayI7, arrayListF, arrayListF2, arrayListG, arrayListG2, lValueOf);
        c.put(str, a0Var);
        return a0Var;
    }

    public static ArrayList f(String str, JSONObject jSONObject) {
        JSONArray jSONArray;
        if (jSONObject != null) {
            try {
                jSONArray = jSONObject.getJSONArray("iap_manual_and_auto_log_dedup_keys");
            } catch (Exception unused) {
            }
        } else {
            jSONArray = null;
        }
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                if (Intrinsics.b(jSONObject2.getString(TJKeyValueStorageKt.KEY), "prod_keys")) {
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("value");
                    int length2 = jSONArray2.length();
                    for (int i3 = 0; i3 < length2; i3++) {
                        JSONObject jSONObject3 = jSONArray2.getJSONObject(i3);
                        if (Intrinsics.b(jSONObject3.getString(TJKeyValueStorageKt.KEY), str)) {
                            JSONArray jSONArray3 = jSONObject3.getJSONArray("value");
                            ArrayList arrayList = new ArrayList();
                            int length3 = jSONArray3.length();
                            for (int i4 = 0; i4 < length3; i4++) {
                                arrayList.add(jSONArray3.getJSONObject(i4).getString("value"));
                            }
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.addAll(arrayList);
                            return arrayList2;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static ArrayList g(JSONObject jSONObject, boolean z) {
        JSONArray jSONArray;
        if (jSONObject != null) {
            try {
                jSONArray = jSONObject.getJSONArray("iap_manual_and_auto_log_dedup_keys");
            } catch (Exception unused) {
            }
        } else {
            jSONArray = null;
        }
        if (jSONArray == null) {
            return null;
        }
        int length = jSONArray.length();
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
            String string = jSONObject2.getString(TJKeyValueStorageKt.KEY);
            if ((!Intrinsics.b(string, "prod_keys") || !z) && (!Intrinsics.b(string, "test_keys") || z)) {
                JSONArray jSONArray2 = jSONObject2.getJSONArray("value");
                int length2 = jSONArray2.length();
                for (int i3 = 0; i3 < length2; i3++) {
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i3);
                    String string2 = jSONObject3.getString(TJKeyValueStorageKt.KEY);
                    if (!Intrinsics.b(string2, "_valueToSum") && !Intrinsics.b(string2, "fb_currency")) {
                        JSONArray jSONArray3 = jSONObject3.getJSONArray("value");
                        ArrayList arrayList2 = new ArrayList();
                        int length3 = jSONArray3.length();
                        for (int i4 = 0; i4 < length3; i4++) {
                            try {
                                arrayList2.add(jSONArray3.getJSONObject(i4).getString("value"));
                            } catch (Exception unused2) {
                                return null;
                            }
                        }
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(new Pair(string2, arrayList2));
                    }
                }
            }
        }
        return arrayList;
    }

    public static HashMap h(JSONObject jSONObject) {
        HashMap map = new HashMap();
        if (!jSONObject.isNull("auto_log_app_events_default")) {
            try {
                map.put("auto_log_app_events_default", Boolean.valueOf(jSONObject.getBoolean("auto_log_app_events_default")));
            } catch (JSONException unused) {
                com.facebook.j0 j0Var = com.facebook.j0.a;
            }
        }
        if (!jSONObject.isNull("auto_log_app_events_enabled")) {
            try {
                map.put("auto_log_app_events_enabled", Boolean.valueOf(jSONObject.getBoolean("auto_log_app_events_enabled")));
            } catch (JSONException unused2) {
                com.facebook.j0 j0Var2 = com.facebook.j0.a;
            }
        }
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    public static JSONArray i(String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optJSONArray(str);
        }
        return null;
    }

    public static final a0 k(String str, boolean z) {
        str.getClass();
        if (!z) {
            ConcurrentHashMap concurrentHashMap = c;
            if (concurrentHashMap.containsKey(str)) {
                return (a0) concurrentHashMap.get(str);
            }
        }
        a0 a0VarE = e(str, a());
        if (str.equals(com.facebook.j0.b())) {
            d.set(FetchedAppSettingsManager$FetchAppSettingState.SUCCESS);
            a.j();
        }
        return a0VarE;
    }

    public final synchronized void j() {
        FetchedAppSettingsManager$FetchAppSettingState fetchedAppSettingsManager$FetchAppSettingState = (FetchedAppSettingsManager$FetchAppSettingState) d.get();
        if (FetchedAppSettingsManager$FetchAppSettingState.NOT_LOADED != fetchedAppSettingsManager$FetchAppSettingState && FetchedAppSettingsManager$FetchAppSettingState.LOADING != fetchedAppSettingsManager$FetchAppSettingState) {
            a0 a0Var = (a0) c.get(com.facebook.j0.b());
            Handler handler = new Handler(Looper.getMainLooper());
            if (FetchedAppSettingsManager$FetchAppSettingState.ERROR == fetchedAppSettingsManager$FetchAppSettingState) {
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = e;
                    if (concurrentLinkedQueue.isEmpty()) {
                        return;
                    } else {
                        handler.post(new b0((com.facebook.appevents.l) concurrentLinkedQueue.poll()));
                    }
                }
            } else {
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue2 = e;
                    if (concurrentLinkedQueue2.isEmpty()) {
                        return;
                    } else {
                        handler.post(new b0((com.facebook.appevents.l) concurrentLinkedQueue2.poll(), a0Var));
                    }
                }
            }
        }
    }
}
