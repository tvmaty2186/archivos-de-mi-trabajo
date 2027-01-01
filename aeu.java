package com.bytedance.sdk.openadsdk.utils;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class aeu {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class ycx {
        static final aeu ycx = new aeu();
    }

    private void ycx(String str, JSONArray jSONArray) {
        if (TextUtils.isEmpty(str) || jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = jSONArray.length();
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < length; i2++) {
            String strOptString = jSONArray.optString(i2);
            if (TextUtils.isEmpty(strOptString) || ycx(strOptString)) {
                if (i2 == length - 1) {
                    z2 = true;
                }
            } else {
                ycx(str, z, SystemClock.elapsedRealtime() - jElapsedRealtime);
            }
        }
        z = z2;
        ycx(str, z, SystemClock.elapsedRealtime() - jElapsedRealtime);
    }

    public void zb() {
        try {
            final JSONObject jSONObject = (JSONObject) com.bytedance.sdk.openadsdk.dv.lud.ycx("detect_cls_config", (Object) null, com.bytedance.sdk.openadsdk.dv.zb.ycx);
            if (jSONObject.optBoolean("enable", false)) {
                com.bytedance.sdk.openadsdk.core.syc.zb().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.aeu.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            aeu.this.ycx(jSONObject);
                        } catch (Throwable unused) {
                        }
                    }
                }, jSONObject.optLong("delay", DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS));
            }
        } catch (Throwable unused) {
        }
    }

    private aeu() {
    }

    public static aeu ycx() {
        return ycx.ycx;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                if (!TextUtils.isEmpty(next) && !"enable".equalsIgnoreCase(next) && !"delay".equalsIgnoreCase(next)) {
                    ycx(next, jSONObject.optJSONArray(next));
                }
            } catch (Throwable unused) {
            }
        }
    }

    private void ycx(final String str, final boolean z, final long j) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.dy.dj.ycx("detect_some_sdk", false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.utils.aeu.2
            @Override // com.bytedance.sdk.openadsdk.dy.zb
            @Nullable
            public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("name", str);
                jSONObject.putOpt("duration", Long.valueOf(j));
                jSONObject.putOpt("exist", Integer.valueOf(z ? 1 : 0));
                return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("detect_some_sdk").zb(jSONObject.toString());
            }
        });
    }

    private static boolean ycx(String str) {
        try {
            Class.forName(str).toString();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
