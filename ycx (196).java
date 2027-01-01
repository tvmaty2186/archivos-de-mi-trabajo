package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;
import com.newleaf.app.android.victor.config.ExtrasKt;
import defpackage.do3;
import java.security.SecureRandom;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx {

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class C0076ycx {
        static final Random ycx = ycx.sya();
    }

    public static String sya(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 49) {
            return str;
        }
        String strYcx = ycx(str.substring(1, 33), 32);
        return strYcx != null ? com.bytedance.sdk.component.dj.ycx.zb(str.substring(49), str.substring(33, 49), strYcx) : str;
    }

    public static JSONObject ycx(String str) {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(str)) {
            try {
                String strZb = zb(str);
                if (TextUtils.isEmpty(strZb)) {
                    jSONObject.put("message", str);
                    jSONObject.put("cypher", 0);
                    return jSONObject;
                }
                jSONObject.put("message", strZb);
                jSONObject.put("cypher", 3);
                return jSONObject;
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "esseoBe1ZdQ=", "XuAuhxqsffSUWPVSiAiXIU/mDrcg", 64);
                try {
                    jSONObject.put("message", str);
                    jSONObject.put("cypher", 0);
                } catch (Throwable th2) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "esseoBe1ZdQ=", "XuAuhxqsffSUWPVSiAiXIU/mDrcg", 68);
                    th2.getMessage();
                }
            }
        }
        return jSONObject;
    }

    public static String zb(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strYcx = ycx();
        String strYcx2 = ycx(strYcx, 32);
        String strZb = zb();
        return do3.j(ExtrasKt.KISS_TYPE_COMIC_STR, strYcx, strZb, (strYcx2 == null || strZb == null) ? null : com.bytedance.sdk.component.dj.ycx.ycx(str, strZb, strYcx2));
    }

    public static String zb() {
        String strYcx = ycx(8);
        if (strYcx == null || strYcx.length() != 16) {
            return null;
        }
        return strYcx;
    }

    public static Random sya() {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                return SecureRandom.getInstanceStrong();
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "esseoBe1ZdQ=", "XOs5pwKybciNY9lOmBCuK14=", 180);
                return new SecureRandom();
            }
        }
        return new SecureRandom();
    }

    public static JSONObject ycx(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        return ycx(jSONObject.toString());
    }

    public static String ycx() {
        String strYcx = ycx(16);
        if (strYcx == null || strYcx.length() != 32) {
            return null;
        }
        return strYcx;
    }

    public static String ycx(String str, int i2) {
        if (str == null || str.length() != i2) {
            return null;
        }
        int i3 = i2 / 2;
        return str.substring(i3, i2).concat(str.substring(0, i3));
    }

    public static String ycx(int i2) {
        try {
            byte[] bArr = new byte[i2];
            C0076ycx.ycx.nextBytes(bArr);
            return lud.ycx(bArr);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "esseoBe1ZdQ=", "S/wikRa/bPWBRNNSgSK0Og==", 170);
            return null;
        }
    }
}
