package com.bytedance.sdk.openadsdk.dy;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.dv.lud;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya {
    private static volatile boolean lud;
    private static volatile boolean sya;
    private static final HashMap<String, Integer> ycx = new HashMap<>();
    private static volatile int zb = 10000;
    private static volatile boolean dj = true;

    public static void ycx() {
        String strYcx = lud.ycx("stats_control", "");
        if (!TextUtils.isEmpty(strYcx)) {
            try {
                JSONObject jSONObject = new JSONObject(strYcx);
                zb = jSONObject.optInt("sampling_def", 10000);
                String strOptString = jSONObject.optString("sampling");
                if (!TextUtils.isEmpty(strOptString)) {
                    JSONObject jSONObject2 = new JSONObject(strOptString);
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        ycx.put(next, Integer.valueOf(jSONObject2.optInt(next, zb)));
                    }
                }
            } catch (Exception unused) {
            }
        }
        dj = false;
        sya = false;
        if (zb == 10000 && ycx.isEmpty()) {
            dj = true;
        } else if (zb == 0 && ycx.isEmpty()) {
            sya = true;
        }
        lud = true;
    }

    public static int zb(String str, int i2) {
        if (sya) {
            return 0;
        }
        if (!lud) {
            return i2;
        }
        Integer numValueOf = ycx.get(str);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(i2);
        }
        return numValueOf.intValue();
    }

    public static boolean zb() {
        return sya;
    }

    public static boolean ycx(String str, int i2) {
        if (dj || !lud) {
            return true;
        }
        if (sya) {
            return false;
        }
        if (i2 < 0) {
            i2 = zb;
        }
        Integer numValueOf = ycx.get(str);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(i2);
        }
        if (numValueOf.intValue() <= 0) {
            return false;
        }
        return numValueOf.intValue() >= 10000 || ((int) ((Math.random() * 10000.0d) + 1.0d)) <= numValueOf.intValue();
    }
}
