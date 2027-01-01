package com.bytedance.sdk.openadsdk.core;

import android.os.Build;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class hf {
    private static final AtomicInteger dj;
    private static final AtomicInteger sya;
    private static final AtomicInteger ycx;
    private static final AtomicInteger zb;

    static {
        AtomicInteger atomicInteger = new AtomicInteger();
        ycx = atomicInteger;
        AtomicInteger atomicInteger2 = new AtomicInteger();
        zb = atomicInteger2;
        AtomicInteger atomicInteger3 = new AtomicInteger();
        sya = atomicInteger3;
        AtomicInteger atomicInteger4 = new AtomicInteger();
        dj = atomicInteger4;
        atomicInteger.addAndGet(com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("encrypt_statistics_file", "encrypt_success_count", 0));
        atomicInteger2.addAndGet(com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("encrypt_statistics_file", "encrypt_fail_count", 0));
        atomicInteger3.addAndGet(com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("encrypt_statistics_file", "decrypt_success_count", 0));
        atomicInteger4.addAndGet(com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("encrypt_statistics_file", "decrypt_fail_count", 0));
    }

    public static void ycx() {
        try {
            long jYcx = com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("encrypt_statistics_file", "upload_time_key", 0L);
            if (jYcx <= 0 || System.currentTimeMillis() - jYcx < 86400000) {
                if (jYcx > 0 && jYcx <= System.currentTimeMillis()) {
                    return;
                }
                com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("encrypt_statistics_file", "upload_time_key", Long.valueOf(System.currentTimeMillis()));
                return;
            }
            zb();
            synchronized (hf.class) {
                ycx.set(0);
                zb.set(0);
                sya.set(0);
                dj.set(0);
                com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("encrypt_statistics_file");
                com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("encrypt_statistics_file", "upload_time_key", Long.valueOf(System.currentTimeMillis()));
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "a+khsA2/e96QXuRJjQWpO0/nLoYruWXXhVg=", "Ses9mhGo", 63);
        }
    }

    public static synchronized void zb(boolean z) {
        try {
            if (z) {
                com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("encrypt_statistics_file", "encrypt_success_count", Integer.valueOf(ycx.incrementAndGet()));
            } else {
                com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("encrypt_statistics_file", "encrypt_fail_count", Integer.valueOf(zb.incrementAndGet()));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private static void zb() {
        final int i2 = ycx.get();
        final int i3 = zb.get();
        final int i4 = sya.get();
        final int i5 = dj.get();
        com.bytedance.sdk.openadsdk.dy.dj.ycx("crypt_v4_statistics", false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.core.hf.1
            @Override // com.bytedance.sdk.openadsdk.dy.zb
            @Nullable
            public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("encrypt_success_count", i2);
                    jSONObject.put("encrypt_fail_count", i3);
                    jSONObject.put("decrypt_success_count", i4);
                    jSONObject.put("decrypt_fail_count", i5);
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "a+khsA2/e96QXuRJjQWpO0/nLoYruWXXhViTDA==", "XOs5uQy7WtOBXsQ=", 84);
                }
                return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("crypt_v4_statistics").zb(jSONObject.toString());
            }
        });
    }

    public static void ycx(final int i2, final PangleEncryptConstant.CryptDataScene cryptDataScene, final int i3) {
        com.bytedance.sdk.openadsdk.dy.dj.ycx("crypt_v4_fail", false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.core.hf.2
            @Override // com.bytedance.sdk.openadsdk.dy.zb
            @Nullable
            public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("crypt", i2);
                    jSONObject.put("scene", cryptDataScene.value());
                    jSONObject.put("reason", i3);
                    if (i3 == 6) {
                        jSONObject.put("model", Build.MODEL);
                        jSONObject.put("vendor", Build.MANUFACTURER);
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "a+khsA2/e96QXuRJjQWpO0/nLoYruWXXhViTDw==", "XOs5uQy7WtOBXsQ=", 108);
                }
                return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("crypt_v4_fail").zb(jSONObject.toString());
            }
        });
    }

    public static synchronized void ycx(boolean z) {
        try {
            if (z) {
                com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("encrypt_statistics_file", "decrypt_success_count", Integer.valueOf(sya.incrementAndGet()));
            } else {
                com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("encrypt_statistics_file", "decrypt_fail_count", Integer.valueOf(sya.incrementAndGet()));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void ycx(JSONObject jSONObject) {
        zb(jSONObject != null && jSONObject.optInt("cypher") == 4);
    }
}
