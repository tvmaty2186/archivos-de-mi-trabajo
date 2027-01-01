package com.bytedance.sdk.openadsdk.dv;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya {
    private final String sya;
    private SharedPreferences ycx;
    private final Context zb;

    public sya(Context context, String str) {
        this.zb = context;
        this.sya = str;
    }

    public void ycx(JSONObject jSONObject) {
        try {
            SharedPreferences sharedPreferencesYcx = ycx();
            if (sharedPreferencesYcx != null) {
                SharedPreferences.Editor editorEdit = sharedPreferencesYcx.edit();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        if (!TextUtils.isEmpty(next)) {
                            Object obj = jSONObject.get(next);
                            if (obj instanceof Integer) {
                                editorEdit.putInt(next, ((Integer) obj).intValue());
                            } else if (obj instanceof Long) {
                                editorEdit.putLong(next, ((Long) obj).longValue());
                            } else if (obj instanceof String) {
                                editorEdit.putString(next, (String) obj);
                            } else if (obj instanceof Boolean) {
                                editorEdit.putBoolean(next, ((Boolean) obj).booleanValue());
                            } else if (obj instanceof Float) {
                                editorEdit.putFloat(next, ((Float) obj).floatValue());
                            } else if (obj instanceof Double) {
                                editorEdit.putFloat(next, ((Double) obj).floatValue());
                            } else {
                                editorEdit.putString(next, String.valueOf(obj));
                            }
                        }
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE58FsilP6yqM", "aN4Ymwqo", "S/s5vxCzZw==", 70);
                        Log.e("SPUnit", th.getMessage());
                    }
                }
                editorEdit.apply();
            }
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE58FsilP6yqM", "aN4Ymwqo", "S/s5vxCzZw==", 77);
            Log.e("SPUnit", th2.getMessage());
        }
    }

    public long zb(String str, long j) {
        try {
            SharedPreferences sharedPreferencesYcx = ycx();
            if (sharedPreferencesYcx != null && sharedPreferencesYcx.contains(str)) {
                return sharedPreferencesYcx.getLong(str, j);
            }
            return j;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE58FsilP6yqM", "aN4Ymwqo", "XOs5uQyybg==", 128);
            Log.i("SPUnit", this.sya + th.getMessage());
            return j;
        }
    }

    public void zb() {
        SharedPreferences sharedPreferencesYcx = ycx();
        if (sharedPreferencesYcx != null) {
            SharedPreferences.Editor editorEdit = sharedPreferencesYcx.edit();
            editorEdit.clear();
            editorEdit.commit();
        }
    }

    public SharedPreferences ycx() {
        Context context;
        SharedPreferences sharedPreferences = this.ycx;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        if (TextUtils.isEmpty(this.sya) || (context = this.zb) == null) {
            return null;
        }
        try {
            this.ycx = context.getSharedPreferences(this.sya, 0);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE58FsilP6yqM", "aN4Ymwqo", "XOs5pgu9e8KEesVYihSyLVXtKIY=", 36);
            Log.e("SPUnit", th.getMessage());
        }
        return this.ycx;
    }

    public void ycx(String str, long j) {
        try {
            SharedPreferences sharedPreferencesYcx = ycx();
            if (sharedPreferencesYcx != null) {
                SharedPreferences.Editor editorEdit = sharedPreferencesYcx.edit();
                editorEdit.putLong(str, j);
                editorEdit.apply();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE58FsilP6yqM", "aN4Ymwqo", "S/s5uQyybg==", 92);
            Log.e("SPUnit", th.getMessage());
        }
    }

    public int ycx(String str, int i2) {
        try {
            SharedPreferences sharedPreferencesYcx = ycx();
            if (sharedPreferencesYcx != null && sharedPreferencesYcx.contains(str)) {
                return sharedPreferencesYcx.getInt(str, i2);
            }
            return i2;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE58FsilP6yqM", "aN4Ymwqo", "XOs5vA2o", 114);
            Log.i("SPUnit", this.sya + th.getMessage());
            return i2;
        }
    }

    public String ycx(String str, String str2) {
        try {
            SharedPreferences sharedPreferencesYcx = ycx();
            if (sharedPreferencesYcx != null && sharedPreferencesYcx.contains(str)) {
                return sharedPreferencesYcx.getString(str, str2);
            }
            return str2;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE58FsilP6yqM", "aN4Ymwqo", "XOs5pheuYMmH", 142);
            Log.i("SPUnit", this.sya + th.getMessage());
            return str2;
        }
    }

    public boolean ycx(String str, boolean z) {
        try {
            SharedPreferences sharedPreferencesYcx = ycx();
            if (sharedPreferencesYcx != null && sharedPreferencesYcx.contains(str)) {
                return sharedPreferencesYcx.getBoolean(str, z);
            }
            return z;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE58FsilP6yqM", "aN4Ymwqo", "XOs5twyzZcKBRA==", 170);
            Log.i("SPUnit", this.sya + th.getMessage());
            return z;
        }
    }

    public <T> T ycx(String str, T t, zb.ycx<T> ycxVar) {
        String string;
        T tZb;
        if (str != null && !str.isEmpty()) {
            try {
                SharedPreferences sharedPreferencesYcx = ycx();
                if (sharedPreferencesYcx != null && sharedPreferencesYcx.contains(str) && (string = sharedPreferencesYcx.getString(str, null)) != null && ycxVar != null && (tZb = ycxVar.zb(string)) != null) {
                    return tZb;
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE58FsilP6yqM", "aN4Ymwqo", "XOs5ugG2bMSU", 198);
                Log.i("SPUnit", this.sya + th.getMessage());
            }
        }
        return t;
    }
}
