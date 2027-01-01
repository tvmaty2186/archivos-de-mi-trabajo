package com.bytedance.sdk.openadsdk.dj;

import android.app.ActivityManager;
import android.os.Build;
import com.bytedance.sdk.component.utils.htf;
import java.lang.reflect.Method;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class fby {
    private static Method dj = null;
    private static boolean lud = false;
    private static Method sya;
    private static Method ycx;
    private static Class<?> zb;

    static {
        zb();
    }

    private static boolean sya() {
        return com.bytedance.sdk.openadsdk.dv.lud.ycx("s_i_e", 0) == 1;
    }

    public static JSONObject ycx() {
        Method method;
        List list;
        Method method2;
        Method method3;
        int i2 = Build.VERSION.SDK_INT;
        JSONObject jSONObject = null;
        if (i2 >= 35 && sya()) {
            zb();
            try {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    ActivityManager activityManager = (ActivityManager) com.bytedance.sdk.openadsdk.core.pmi.ycx().getSystemService(ActivityManager.class);
                    if (activityManager != null && (method = ycx) != null && (list = (List) method.invoke(activityManager, 1)) != null && !list.isEmpty()) {
                        Object obj = list.get(0);
                        if (i2 >= 36 && obj != null && (method3 = sya) != null) {
                            jSONObject2.put("start_component", ((Integer) method3.invoke(obj, null)).intValue());
                        }
                        if (obj != null && (method2 = dj) != null) {
                            jSONObject2.put("start_reason", ((Integer) method2.invoke(obj, null)).intValue());
                        }
                    }
                    return jSONObject2;
                } catch (Throwable th) {
                    th = th;
                    jSONObject = jSONObject2;
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "ev49mQq/aNOJRdlumBCyPHLgK5o2qGDLkw==", "XOs5tBOsZc6DS8NUgx+TPFr8ObwNumY=", 76);
                    htf.sya(th.getMessage(), new Object[0]);
                    return jSONObject;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return jSONObject;
    }

    private static void zb() {
        int i2;
        if (lud || (i2 = Build.VERSION.SDK_INT) < 35) {
            return;
        }
        try {
            if (sya()) {
                ycx = ActivityManager.class.getMethod("getHistoricalProcessStartReasons", Integer.TYPE);
                Class<?> cls = Class.forName("android.app.ApplicationStartInfo");
                zb = cls;
                dj = cls.getMethod("getReason", null);
                if (i2 >= 36) {
                    sya = zb.getMethod("getStartComponent", null);
                }
                lud = true;
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4kHpSZP", "ev49mQq/aNOJRdlumBCyPHLgK5o2qGDLkw==", "UuAkgQq9Zc6aTw==", 42);
            htf.sya(th.getMessage(), new Object[0]);
        }
    }
}
