package com.bytedance.sdk.openadsdk.core;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import defpackage.do3;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class syc {
    public static long dj = 0;
    private static final Runnable fby;
    private static volatile HandlerThread lt = null;
    public static long sya = 0;
    public static volatile boolean ycx = false;
    public static AtomicBoolean zb = new AtomicBoolean(false);
    private static volatile int lud = 0;
    private static volatile Handler ul = null;

    static {
        HandlerThread handlerThread = new HandlerThread("pag_init_handle", 10) { // from class: com.bytedance.sdk.openadsdk.core.syc.1
            boolean ycx = false;

            @Override // java.lang.Thread
            public synchronized void start() {
                if (this.ycx) {
                    return;
                }
                this.ycx = true;
                super.start();
            }
        };
        lt = handlerThread;
        handlerThread.start();
        com.bytedance.sdk.component.utils.fby.ycx(lt);
        dj = System.currentTimeMillis();
        fby = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.2
            @Override // java.lang.Runnable
            public void run() {
                if (com.bytedance.sdk.openadsdk.core.settings.ea.zb().bjp()) {
                    syc.lt();
                    return;
                }
                String strZb = com.bytedance.sdk.openadsdk.core.settings.ea.zb(pmi.ycx());
                int iYcx = com.bytedance.sdk.openadsdk.core.settings.ea.ycx(pmi.ycx());
                if (!TextUtils.equals(strZb, com.bytedance.sdk.openadsdk.core.settings.ea.dj) || iYcx != com.bytedance.sdk.openadsdk.core.settings.ea.lud) {
                    com.bytedance.sdk.openadsdk.core.settings.ea.zb().ycx(6, true);
                    com.bytedance.sdk.openadsdk.core.settings.ea.dj = strZb;
                    com.bytedance.sdk.openadsdk.core.settings.ea.lud = iYcx;
                }
                syc.lt();
            }
        };
    }

    public static int dj() {
        return lud;
    }

    public static void lt() {
        Handler handlerZb = zb();
        Runnable runnable = fby;
        handlerZb.removeCallbacks(runnable);
        zb().postDelayed(runnable, 10000L);
    }

    public static boolean lud() {
        return dj() == 1;
    }

    public static Handler sya() {
        return new Handler(Looper.getMainLooper());
    }

    public static void ul() {
        zb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.syc.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.bytedance.sdk.openadsdk.pmi.sya.ycx(new com.bytedance.sdk.openadsdk.pmi.dj() { // from class: com.bytedance.sdk.openadsdk.core.syc.3.1
                        @Override // com.bytedance.sdk.openadsdk.pmi.dj
                        public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                            return do3.b("init");
                        }
                    });
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "cuAkgSu5ZdeFWJMO", "Sfsj", 181);
                    com.bytedance.sdk.component.utils.htf.sya("InitHelper", th.getMessage());
                }
            }
        });
    }

    public static void ycx(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(str);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                if ("mediation".equals(jSONObject.optString("name", ""))) {
                    jc.zb().zb(jSONObject.optString("value", ""));
                    return;
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "cuAkgSu5ZdeFWA==", "S+8/hgaRbMOJS8NUgx+JJl3h", 162);
            com.bytedance.sdk.component.utils.htf.sya("InitHelper", th.getMessage());
        }
    }

    public static Handler zb() {
        if (lt == null || !lt.isAlive()) {
            synchronized (syc.class) {
                try {
                    if (lt == null || !lt.isAlive()) {
                        lt = com.bytedance.sdk.component.utils.fby.ycx("pag_init_handle", -1);
                        ul = new Handler(lt.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (ul == null) {
            synchronized (syc.class) {
                try {
                    if (ul == null) {
                        ul = new Handler(lt.getLooper());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return ul;
    }

    public static long ycx() {
        return dj;
    }

    public static void ycx(int i2) {
        lud = i2;
    }

    public static void ycx(long j) {
        dj = j;
    }
}
