package com.bytedance.sdk.openadsdk.uh.dj;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.thx;
import com.bytedance.sdk.component.zb;
import com.bytedance.sdk.openadsdk.core.jc;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.oty.sya;
import com.explorestack.protobuf.openrtb.LossReason;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.ij6;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    public static HashSet<String> ycx = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.uh.dj.ycx.1
        {
            add(MBridgeConstans.APP_ID);
            add("extra_data");
            add("sdk_app_sha1");
            add("uuid");
            add("android_system_ua");
            add("sdk_local_web_ua");
            add("sdk_local_rom_info");
        }
    };
    private static SoftReference<ConcurrentHashMap<String, Map<String, Object>>> zb;

    private static void sya(String str) {
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap;
        Map<String, Object> map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = zb;
        if (softReference == null || (concurrentHashMap = softReference.get()) == null || (map = concurrentHashMap.get(zb(str))) == null) {
            return;
        }
        map.clear();
    }

    private static <T> void ycx(String str, String str2, T t) {
        String strYcx = ycx(pmi.ycx(), str, str2);
        if (jc.ul(strYcx)) {
            if (t.equals(zb(strYcx, str2))) {
                return;
            }
            zb.sya syaVarZb = zb.ycx(pmi.ycx(), zb(strYcx)).zb();
            ycx(syaVarZb, str2, (Object) t);
            syaVarZb.apply();
            zb(strYcx, str2, t);
            return;
        }
        SharedPreferences sharedPreferencesYcx = ycx(pmi.ycx(), zb(strYcx));
        if (sharedPreferencesYcx == null || t.equals(zb(strYcx, str2))) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesYcx.edit();
        ycx(editorEdit, str2, t);
        editorEdit.apply();
        zb(strYcx, str2, t);
    }

    private static void zb(Context context, String str, String str2) {
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap;
        Map<String, Object> map;
        try {
            String strYcx = ycx(context, str, str2);
            if (jc.ul(strYcx)) {
                zb.ycx(context, strYcx).zb().remove(str2).apply();
                return;
            }
            SharedPreferences sharedPreferencesYcx = ycx(context, strYcx);
            if (sharedPreferencesYcx == null) {
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferencesYcx.edit();
            editorEdit.remove(str2);
            editorEdit.apply();
            SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = zb;
            if (softReference != null && (concurrentHashMap = softReference.get()) != null && (map = concurrentHashMap.get(zb(strYcx))) != null && map.size() != 0) {
                map.remove(str2);
            }
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTa95", "b9oelBW5QcKMWtJP", "SesgmhW5", 244);
        }
    }

    private static boolean ycx() {
        return pmi.ycx() == null;
    }

    public static void ycx(String str, String str2, Boolean bool) {
        if (ycx()) {
            return;
        }
        ycx(zb(str), str2, bool);
    }

    public static String zb(String str, String str2, String str3) {
        return ycx() ? str3 : ycx(pmi.ycx(), zb(str), str2, str3);
    }

    public static void ycx(String str, String str2, Long l) {
        if (ycx()) {
            return;
        }
        ycx(zb(str), str2, l);
    }

    private static String zb(String str) {
        return TextUtils.isEmpty(str) ? "tt_sp" : str;
    }

    public static void ycx(String str, String str2, String str3) {
        if (ycx()) {
            return;
        }
        ycx(zb(str), str2, str3);
    }

    private static void zb(Context context, String str) {
        String strYcx = ycx(pmi.ycx(), str, "");
        if (jc.ul(strYcx)) {
            zb.ycx(context, strYcx).zb().clear().apply();
            sya(strYcx);
            return;
        }
        SharedPreferences sharedPreferencesYcx = ycx(context, strYcx);
        if (sharedPreferencesYcx == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesYcx.edit();
        editorEdit.clear();
        editorEdit.apply();
        sya(strYcx);
    }

    public static void ycx(String str, String str2, Integer num) {
        if (ycx()) {
            return;
        }
        ycx(zb(str), str2, num);
    }

    public static int ycx(String str, String str2, int i2) {
        return ycx() ? i2 : ycx(pmi.ycx(), zb(str), str2, i2);
    }

    private static int ycx(Context context, String str, String str2, int i2) {
        String strYcx = ycx(context, str, str2);
        if (jc.ul(strYcx)) {
            return zb.ycx(context, strYcx).ycx(str2, i2);
        }
        SharedPreferences sharedPreferencesYcx = ycx(context, strYcx);
        return sharedPreferencesYcx == null ? i2 : sharedPreferencesYcx.getInt(str2, i2);
    }

    private static Object zb(String str, String str2) {
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap;
        Map<String, Object> map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = zb;
        if (softReference == null || (concurrentHashMap = softReference.get()) == null || (map = concurrentHashMap.get(zb(str))) == null) {
            return null;
        }
        return map.get(str2);
    }

    public static boolean ycx(String str, String str2, boolean z) {
        return ycx() ? z : ycx(pmi.ycx(), zb(str), str2, z);
    }

    private static boolean ycx(Context context, String str, String str2, boolean z) {
        String strYcx = ycx(context, str, str2);
        if (jc.ul(strYcx)) {
            return zb.ycx(context, strYcx).ycx(str2, z);
        }
        SharedPreferences sharedPreferencesYcx = ycx(context, strYcx);
        return sharedPreferencesYcx == null ? z : sharedPreferencesYcx.getBoolean(str2, z);
    }

    private static void zb(String str, String str2, Object obj) {
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = zb;
        if (softReference == null || softReference.get() == null) {
            zb = new SoftReference<>(new ConcurrentHashMap());
        }
        String strZb = zb(str);
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap = zb.get();
        if (concurrentHashMap == null) {
            return;
        }
        Map<String, Object> map = concurrentHashMap.get(strZb);
        if (map == null) {
            map = new HashMap<>();
            concurrentHashMap.put(strZb, map);
        }
        map.put(str2, obj);
    }

    public static long ycx(String str, String str2, long j) {
        return ycx() ? j : ycx(pmi.ycx(), zb(str), str2, j);
    }

    private static long ycx(Context context, String str, String str2, long j) {
        String strYcx = ycx(context, str, str2);
        if (jc.ul(strYcx)) {
            return zb.ycx(context, strYcx).ycx(str2, j);
        }
        SharedPreferences sharedPreferencesYcx = ycx(context, strYcx);
        return sharedPreferencesYcx == null ? j : sharedPreferencesYcx.getLong(str2, j);
    }

    private static String ycx(Context context, String str, String str2, String str3) {
        String strYcx = ycx(context, str, str2);
        if (jc.ul(strYcx)) {
            return zb.ycx(context, strYcx).ycx(str2, str3);
        }
        SharedPreferences sharedPreferencesYcx = ycx(context, strYcx);
        return sharedPreferencesYcx == null ? str3 : sharedPreferencesYcx.getString(str2, str3);
    }

    public static void ycx(String str, String str2) {
        if (ycx()) {
            return;
        }
        try {
            zb(pmi.ycx(), zb(str), str2);
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTa95", "b9oelBW5QcKMWtJP", "SesgmhW5", LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE);
        }
    }

    public static void ycx(String str) {
        if (ycx()) {
            return;
        }
        try {
            zb(pmi.ycx(), zb(str));
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTa95", "b9oelBW5QcKMWtJP", "WOIolBE=", 254);
        }
    }

    private static String ycx(Context context, String str, String str2) {
        if (ycx.contains(str2)) {
            str = "pag_sp_bad_par";
        }
        if (thx.ycx(context)) {
            return str;
        }
        StringBuilder sbS = ij6.s(str, "_");
        sbS.append(thx.sya(context));
        return sbS.toString();
    }

    @Nullable
    public static SharedPreferences ycx(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            return context.getSharedPreferences(zb(str), 0);
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTa95", "b9oelBW5QcKMWtJP", "XOs5pjM=", 353);
            htf.sya("TTAD.TTSaveHelper", "getSharedPreferences error ", th.getMessage());
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void ycx(zb.sya syaVar, String str, T t) {
        if (t instanceof Integer) {
            syaVar.putInt(str, ((Integer) t).intValue());
        }
        if (t instanceof Long) {
            syaVar.putLong(str, ((Long) t).longValue());
        }
        if (t instanceof Float) {
            syaVar.putFloat(str, ((Float) t).floatValue());
        }
        if (t instanceof Boolean) {
            syaVar.putBoolean(str, ((Boolean) t).booleanValue());
        }
        if (t instanceof String) {
            syaVar.putString(str, (String) t);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void ycx(SharedPreferences.Editor editor, String str, T t) {
        if (t instanceof Integer) {
            editor.putInt(str, ((Integer) t).intValue());
        }
        if (t instanceof Long) {
            editor.putLong(str, ((Long) t).longValue());
        }
        if (t instanceof Float) {
            editor.putFloat(str, ((Float) t).floatValue());
        }
        if (t instanceof Boolean) {
            editor.putBoolean(str, ((Boolean) t).booleanValue());
        }
        if (t instanceof String) {
            editor.putString(str, (String) t);
        }
    }
}
