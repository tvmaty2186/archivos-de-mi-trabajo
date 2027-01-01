package com.bytedance.sdk.openadsdk.core.settings;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.utils.ry;
import java.io.File;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya {
    private static final ConcurrentHashMap<String, zb> ycx = new ConcurrentHashMap<>();

    public static void ycx(JSONArray jSONArray) throws Throwable {
        if (jSONArray == null) {
            return;
        }
        File fileYcx = ycx();
        File file = new File(fileYcx.getParent(), fileYcx.getName() + ".tmp");
        FileWriter fileWriter = null;
        try {
            try {
                if (file.exists()) {
                    file.delete();
                }
                FileWriter fileWriter2 = new FileWriter(file);
                try {
                    fileWriter2.write(jSONArray.toString());
                    file.renameTo(fileYcx);
                    if (file.exists()) {
                        file.delete();
                    }
                    ry.ycx(fileWriter2);
                } catch (Exception e) {
                    e = e;
                    fileWriter = fileWriter2;
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "euoemQyoWsKUXt5TiwI=", "SO87kCK4WsuPXuNSoB6jKVc=", 139);
                    Log.e("SdkSettings.AdSlot", "saveAdSlotToLocal: ", e);
                    if (file.exists()) {
                        file.delete();
                    }
                    ry.ycx(fileWriter);
                } catch (Throwable th) {
                    th = th;
                    fileWriter = fileWriter2;
                    if (file.exists()) {
                        file.delete();
                    }
                    ry.ycx(fileWriter);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        HashMap<String, zb> mapZb = zb(jSONArray);
        if (mapZb.isEmpty()) {
            return;
        }
        for (Map.Entry<String, zb> entry : mapZb.entrySet()) {
            ycx.put(entry.getKey(), entry.getValue());
        }
    }

    @NonNull
    private static HashMap<String, zb> zb(JSONArray jSONArray) {
        HashMap<String, zb> map = new HashMap<>();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                zb zbVarYcx = ycx(jSONArray.getJSONObject(i2));
                if (zbVarYcx != null) {
                    map.put(zbVarYcx.ycx, zbVarYcx);
                }
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "euoemQyoWsKUXt5TiwI=", "S+8/hgaWWuiu", 75);
                return map;
            }
        }
        return map;
    }

    private static zb zb(String str) {
        return new zb(str, 1);
    }

    public static void zb() {
        File fileYcx = ycx();
        if (fileYcx.exists()) {
            fileYcx.delete();
        }
    }

    @NonNull
    public static File ycx() {
        return com.bytedance.sdk.component.utils.ul.ycx(pmi.ycx(), pmi.ycx().getFilesDir(), "tt_ads_conf_sr");
    }

    private static zb ycx(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return new zb(jSONObject);
    }

    @NonNull
    public static zb ycx(String str) {
        zb zbVar = ycx.get(str);
        return zbVar == null ? zb(str) : zbVar;
    }

    public static void ycx(boolean z) {
        File fileYcx = ycx();
        if (fileYcx.exists()) {
            try {
                HashMap<String, zb> mapZb = zb(new JSONArray(new String(com.bytedance.sdk.component.utils.ul.dj(fileYcx))));
                if (mapZb.isEmpty()) {
                    return;
                }
                for (Map.Entry<String, zb> entry : mapZb.entrySet()) {
                    ycx.put(entry.getKey(), entry.getValue());
                }
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "euoemQyoWsKUXt5TiwI=", "V+EskSWuZsqsRdRcgA==", 57);
            }
        }
    }
}
