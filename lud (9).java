package com.bytedance.sdk.openadsdk.utils;

import android.os.SystemClock;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lud {
    private static boolean sya;
    private static WeakReference<com.bytedance.sdk.openadsdk.core.model.tn> ycx;
    private static long zb;

    public static boolean sya() {
        WeakReference<com.bytedance.sdk.openadsdk.core.model.tn> weakReference = ycx;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        sya = true;
        return true;
    }

    public static void ycx() {
        if (ycx == null || sya) {
            return;
        }
        if (zb > 0) {
            zb(SystemClock.elapsedRealtime() - zb);
        }
        ycx = null;
        zb = 0L;
    }

    private static void zb(final long j) {
        com.bytedance.sdk.openadsdk.core.model.tn tnVar;
        WeakReference<com.bytedance.sdk.openadsdk.core.model.tn> weakReference = ycx;
        if (weakReference == null || j <= 0 || (tnVar = weakReference.get()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), tnVar, tnVar.lud(), "store_duration", new com.bytedance.sdk.openadsdk.dy.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.utils.lud.1
            @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
            public JSONObject zb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", j);
                    return jSONObject;
                } catch (JSONException e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "ev49pheze8KvWtJTrhSoKU3nIoc3rmjEi0/FGd0=", "XOs5sBuoQ9SPRA==", 64);
                    return jSONObject;
                }
            }
        });
        ycx = null;
        sya = false;
    }

    public static void ycx(long j) {
        zb(j);
    }

    public static void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        com.bytedance.sdk.openadsdk.core.model.lt ltVarZnc = tnVar.znc();
        if (ltVarZnc == null || TextUtils.isEmpty(ltVarZnc.ycx())) {
            return;
        }
        ycx = new WeakReference<>(tnVar);
    }

    public static void zb() {
        if (ycx == null || sya) {
            return;
        }
        zb = SystemClock.elapsedRealtime();
    }
}
