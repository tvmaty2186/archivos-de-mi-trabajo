package com.bytedance.sdk.openadsdk.utils;

import android.os.Looper;
import android.text.TextUtils;
import com.cms.ad.sdk.api.Const;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.unity3d.ads.BuildConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class yzp {
    private static volatile com.bytedance.sdk.component.fby.zb.ul dj;
    private static volatile com.bytedance.sdk.component.fby.zb.ul ea;
    private static volatile com.bytedance.sdk.component.fby.zb.ul fby;
    private static volatile com.bytedance.sdk.component.fby.zb.ul jc;
    private static volatile com.bytedance.sdk.component.fby.zb.ul jw;
    private static volatile com.bytedance.sdk.component.fby.zb.ul lt;
    private static volatile com.bytedance.sdk.component.fby.zb.ul lud;
    private static volatile com.bytedance.sdk.component.fby.zb.ul ok;
    private static volatile com.bytedance.sdk.component.fby.zb.ul ry;
    private static volatile boolean sya;
    private static volatile com.bytedance.sdk.component.fby.zb.ul ul;
    private static volatile com.bytedance.sdk.component.fby.zb.ul xkz;
    private static volatile ScheduledExecutorService ycx;
    private static volatile ThreadPoolExecutor zb;

    static {
        com.bytedance.sdk.component.fby.zb.dj.ycx(new com.bytedance.sdk.component.fby.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.utils.yzp.1
            @Override // com.bytedance.sdk.component.fby.zb.ycx
            public void ycx(com.bytedance.sdk.component.fby.zb.ul ulVar, com.bytedance.sdk.component.fby.zb.sya syaVar) {
                syaVar.getName();
                new RuntimeException();
            }
        });
        com.bytedance.sdk.component.fby.ycx.ycx(new com.bytedance.sdk.component.ycx() { // from class: com.bytedance.sdk.openadsdk.utils.yzp.2
            @Override // com.bytedance.sdk.component.ycx
            public void ycx(Runnable runnable) {
                yzp.sya(runnable);
            }
        });
        zb = null;
        sya = false;
    }

    public static void dj(com.bytedance.sdk.component.fby.zb.sya syaVar) {
        if (kgy.ycx) {
            return;
        }
        xkz().execute(syaVar);
    }

    private static com.bytedance.sdk.component.fby.zb.ul dy() {
        com.bytedance.sdk.component.fby.zb.ul ulVar;
        com.bytedance.sdk.component.fby.zb.ul ulVar2 = fby;
        if (!ycx(ulVar2)) {
            return ulVar2;
        }
        synchronized (yzp.class) {
            try {
                if (ycx(fby)) {
                    try {
                        fby = ycx("image", fby);
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+Y/kAK4XNOJRsQ=", "XOs5vA69bsK0QsVYjRWQJ1Ti", 353);
                        th.getMessage();
                    }
                    if (fby == null) {
                        fby = uh();
                    }
                }
                ulVar = fby;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return ulVar;
    }

    public static ExecutorService ea() {
        com.bytedance.sdk.component.fby.zb.ul ulVar;
        com.bytedance.sdk.component.fby.zb.ul ulVar2 = xkz;
        if (!ycx(ulVar2)) {
            return ulVar2;
        }
        synchronized (yzp.class) {
            try {
                if (ycx(xkz)) {
                    try {
                        xkz = ycx("ad_log_save", xkz);
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+Y/kAK4XNOJRsQ=", "XOs5tAeQZsCHT8VujQelHFP8KJQHjGbIjA==", 456);
                        th.getMessage();
                    }
                    if (xkz == null) {
                        xkz = uh();
                    }
                }
                ulVar = xkz;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return ulVar;
    }

    public static ExecutorService fby() {
        return wie();
    }

    public static com.bytedance.sdk.component.fby.zb.ul jc() {
        com.bytedance.sdk.component.fby.zb.ul ulVar;
        com.bytedance.sdk.component.fby.zb.ul ulVar2 = jw;
        if (!ycx(ulVar2)) {
            return ulVar2;
        }
        synchronized (yzp.class) {
            try {
                if (ycx(jw)) {
                    try {
                        jw = ycx("express", jw);
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+Y/kAK4XNOJRsQ=", "XOs5sBuse8KTWeNVnhShLGvhIpk=", 374);
                        th.getMessage();
                    }
                    if (jw == null) {
                        jw = uh();
                    }
                }
                ulVar = jw;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return ulVar;
    }

    public static com.bytedance.sdk.component.fby.zb.ul jw() {
        com.bytedance.sdk.component.fby.zb.ul ulVar;
        com.bytedance.sdk.component.fby.zb.ul ulVar2 = lt;
        if (!ycx(ulVar2)) {
            return ulVar2;
        }
        synchronized (yzp.class) {
            try {
                if (ycx(lt)) {
                    try {
                        lt = ycx("cache", lt);
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+Y/kAK4XNOJRsQ=", "XOs5tgK/YcK0QsVYjRWQJ1Ti", 289);
                        th.getMessage();
                    }
                    if (lt == null) {
                        lt = uh();
                    }
                }
                ulVar = lt;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return ulVar;
    }

    public static boolean lt() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public static void lud(com.bytedance.sdk.component.fby.zb.sya syaVar) {
        ry().execute(syaVar);
    }

    public static com.bytedance.sdk.component.fby.zb.ul ok() {
        com.bytedance.sdk.component.fby.zb.ul ulVar;
        com.bytedance.sdk.component.fby.zb.ul ulVar2 = ry;
        if (!ycx(ulVar2)) {
            return ulVar2;
        }
        synchronized (yzp.class) {
            try {
                if (ycx(ry)) {
                    try {
                        ry = ycx("ad_log_up", ry);
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+Y/kAK4XNOJRsQ=", "XOs5tAeQZsCHT8VonB2vKV/aJYcGvW33j0Xb", 479);
                        th.getMessage();
                    }
                    if (ry == null) {
                        ry = uh();
                    }
                }
                ulVar = ry;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return ulVar;
    }

    private static com.bytedance.sdk.component.fby.zb.ul pmi() {
        com.bytedance.sdk.component.fby.zb.ul ulVar;
        com.bytedance.sdk.component.fby.zb.ul ulVar2 = ea;
        if (!ycx(ulVar2)) {
            return ulVar2;
        }
        synchronized (yzp.class) {
            try {
                if (ycx(ea)) {
                    try {
                        ea = ycx("imgdisk", ea);
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+Y/kAK4XNOJRsQ=", "XOs5vA67Tc6TQeNVnhShLGvhIpk=", 436);
                        th.getMessage();
                    }
                    if (ea == null) {
                        ea = uh();
                    }
                }
                ulVar = ea;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return ulVar;
    }

    public static com.bytedance.sdk.component.fby.zb.ul ry() {
        com.bytedance.sdk.component.fby.zb.ul ulVar;
        com.bytedance.sdk.component.fby.zb.ul ulVar2 = jc;
        if (!ycx(ulVar2)) {
            return ulVar2;
        }
        synchronized (yzp.class) {
            try {
                if (ycx(jc)) {
                    try {
                        jc = ycx("net", jc);
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+Y/kAK4XNOJRsQ=", "XOs5uwaoXc+ST9ZZvB6vJA==", 499);
                        th.getMessage();
                    }
                    if (jc == null) {
                        jc = uh();
                    }
                }
                ulVar = jc;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return ulVar;
    }

    public static void sya(com.bytedance.sdk.component.fby.zb.sya syaVar) {
        if (syaVar == null || kgy.ycx) {
            return;
        }
        xkz().execute(syaVar);
    }

    private static com.bytedance.sdk.component.fby.zb.ul syc() {
        com.bytedance.sdk.component.fby.zb.ul ulVar;
        com.bytedance.sdk.component.fby.zb.ul ulVar2 = lud;
        if (!ycx(ulVar2)) {
            return ulVar2;
        }
        synchronized (yzp.class) {
            try {
                if (ycx(lud)) {
                    try {
                        lud = ycx("log", lud);
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+Y/kAK4XNOJRsQ=", "XOs5uQy7Xc+ST9ZZvB6vJA==", Sdk.SDKError.Reason.DEEPLINK_OPEN_FAILED_VALUE);
                        th.getMessage();
                    }
                    if (lud == null) {
                        lud = uh();
                    }
                }
                ulVar = lud;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return ulVar;
    }

    private static com.bytedance.sdk.component.fby.zb.ul uh() {
        com.bytedance.sdk.component.fby.zb.ul ulVar;
        com.bytedance.sdk.component.fby.zb.ul ulVar2 = ok;
        if (ulVar2 != null) {
            return ulVar2;
        }
        synchronized (yzp.class) {
            try {
                if (ok == null) {
                    try {
                        ok = zb(BuildConfig.FLAVOR).ycx();
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+Y/kAK4XNOJRsQ=", "XOs5sQa6aNKMXuNVnhShLGvhIpk=", 522);
                        th.getMessage();
                    }
                }
                ulVar = ok;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return ulVar;
    }

    public static boolean ul() {
        String name = Thread.currentThread().getName();
        if (TextUtils.isEmpty(name)) {
            return false;
        }
        return name.startsWith("pag_log");
    }

    private static com.bytedance.sdk.component.fby.zb.ul wie() {
        com.bytedance.sdk.component.fby.zb.ul ulVar;
        com.bytedance.sdk.component.fby.zb.ul ulVar2 = ul;
        if (!ycx(ulVar2)) {
            return ulVar2;
        }
        synchronized (yzp.class) {
            try {
                if (ycx(ul)) {
                    try {
                        ul = ycx("io", ul);
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+Y/kAK4XNOJRsQ=", "XOs5vCyIYdWFS9Ntgx6s", 395);
                        th.getMessage();
                    }
                    if (ul == null) {
                        ul = uh();
                    }
                }
                ulVar = ul;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return ulVar;
    }

    private static ThreadPoolExecutor xkz() {
        com.bytedance.sdk.component.fby.zb.ul ulVar;
        com.bytedance.sdk.component.fby.zb.ul ulVar2 = dj;
        if (!ycx(ulVar2)) {
            return ulVar2;
        }
        synchronized (yzp.class) {
            try {
                if (ycx(dj)) {
                    try {
                        dj = ycx("ad", dj);
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+Y/kAK4XNOJRsQ=", "XOs5tCeIYdWFS9Ntgx6s", 268);
                        th.getMessage();
                    }
                    if (dj == null) {
                        dj = uh();
                    }
                }
                ulVar = dj;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return ulVar;
    }

    private static com.bytedance.sdk.component.fby.zb.ul.ycx ycx(String str) {
        com.bytedance.sdk.component.fby.zb.ul.ycx ycxVarZb = zb(str);
        try {
            if (com.bytedance.sdk.openadsdk.core.settings.ea.row()) {
                ycxVarZb.zb(true);
                JSONObject jSONObjectNzi = com.bytedance.sdk.openadsdk.core.settings.ea.zb().nzi();
                JSONObject jSONObjectOptJSONObject = jSONObjectNzi != null ? jSONObjectNzi.optJSONObject(str) : null;
                if (jSONObjectOptJSONObject != null) {
                    ycxVarZb.zb(true);
                    if (jSONObjectOptJSONObject.has("coreSize")) {
                        ycxVarZb.ycx(jSONObjectOptJSONObject.optInt("coreSize"));
                    }
                    if (jSONObjectOptJSONObject.has("maxSize")) {
                        ycxVarZb.zb(jSONObjectOptJSONObject.optInt("maxSize"));
                    }
                    if (jSONObjectOptJSONObject.has("createSize")) {
                        ycxVarZb.sya(jSONObjectOptJSONObject.optInt("createSize"));
                    }
                    if (jSONObjectOptJSONObject.has("keepAlive")) {
                        ycxVarZb.ycx(jSONObjectOptJSONObject.optInt("keepAlive"));
                    }
                    if (jSONObjectOptJSONObject.has("allowCoreTimeOut")) {
                        ycxVarZb.ycx(jSONObjectOptJSONObject.optBoolean("allowCoreTimeOut"));
                    }
                    if (jSONObjectOptJSONObject.has("reportLogThreshold")) {
                        jSONObjectOptJSONObject.optInt("reportLogThreshold");
                    }
                    if (jSONObjectOptJSONObject.has("logTaskCount")) {
                        jSONObjectOptJSONObject.optInt("logTaskCount");
                    }
                }
            }
            return ycxVarZb;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+Y/kAK4XNOJRsQ=", "XOs5oQuubMaEethSgDKvJl3nKg==", 591);
            th.getMessage();
            return ycxVarZb;
        }
    }

    private static com.bytedance.sdk.component.fby.zb.ul.ycx zb(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "unknown";
        }
        com.bytedance.sdk.component.fby.zb.ul.ycx ycxVar = new com.bytedance.sdk.component.fby.zb.ul.ycx();
        str.getClass();
        switch (str) {
            case "express":
                return ycxVar.ycx(str).ycx(2).zb(4).sya(0).ycx(10000L).ycx(true).lud(-1).dj(10).zb(false);
            case "ad":
                return ycxVar.ycx(str).ycx(4).zb(4).sya(0).ycx(Const.REPORT_TIME_INTERVAL).ycx(true).lud(-1).dj(10).zb(false);
            case "io":
                return ycxVar.ycx(str).ycx(4).zb(10).sya(0).ycx(Const.REPORT_TIME_INTERVAL).ycx(true).lud(-1).dj(10).zb(false);
            case "log":
                return ycxVar.ycx(str).ycx(4).zb(6).sya(2).ycx(Const.REPORT_TIME_INTERVAL).ycx(true).lud(-1).dj(10).zb(false);
            case "net":
                return ycxVar.ycx(str).ycx(10).zb(10).sya(0).ycx(10000L).ycx(true).lud(-1).dj(10).zb(false);
            case "aidl":
                return ycxVar.ycx(str).ycx(2).zb(4).sya(0).ycx(10000L).ycx(true).lud(-1).dj(10).zb(false);
            case "cache":
                return ycxVar.ycx(str).ycx(0).zb(0).sya(0).ycx(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS).ycx(true).lud(-1).dj(20).zb(false);
            case "image":
                return ycxVar.ycx(str).ycx(3).zb(3).sya(0).ycx(Const.REPORT_TIME_INTERVAL).ycx(true).lud(-1).dj(10).zb(false);
            case "ad_log_up":
                return ycxVar.ycx(str).ycx(1).zb(4).sya(0).ycx(10000L).ycx(true).lud(-1).dj(10).zb(false);
            case "monitor":
                return ycxVar.ycx(str).ycx(2).zb(2).sya(0).ycx(10000L).ycx(true).lud(-1).dj(10).zb(false);
            case "ad_log_save":
                return ycxVar.ycx(str).ycx(1).zb(4).sya(0).ycx(10000L).ycx(new PriorityBlockingQueue()).ycx(true).lud(-1).dj(10).zb(false);
            case "imgdisk":
                return ycxVar.ycx(str).ycx(1).zb(2).sya(3).ycx(10000L).ycx(true).lud(-1).dj(10).zb(false);
            default:
                return ycxVar.ycx(str).ycx(8).zb(16).sya(2).ycx(Const.REPORT_TIME_INTERVAL).ycx(true).lud(-1).dj(10).zb(false);
        }
    }

    public static ExecutorService lud() {
        return jw();
    }

    public static ExecutorService dj() {
        return syc();
    }

    public static void sya(Runnable runnable) {
        if (kgy.ycx) {
            return;
        }
        wie().execute(runnable);
    }

    public static ExecutorService sya() {
        return pmi();
    }

    public static void ycx(Runnable runnable) {
        if (runnable == null || kgy.ycx) {
            return;
        }
        if (lt()) {
            runnable.run();
        } else {
            com.bytedance.sdk.openadsdk.core.syc.sya().post(runnable);
        }
    }

    public static void ycx(com.bytedance.sdk.component.fby.zb.sya syaVar) {
        if (kgy.ycx) {
            return;
        }
        jw().execute(syaVar);
    }

    public static void ycx(com.bytedance.sdk.component.fby.zb.sya syaVar, int i2) {
        if (syaVar == null || kgy.ycx) {
            return;
        }
        syaVar.setPriority(i2);
        wie().execute(syaVar);
    }

    private static boolean ycx(com.bytedance.sdk.component.fby.zb.ul ulVar) {
        if (ulVar != null) {
            return !ulVar.zb() && com.bytedance.sdk.openadsdk.core.settings.ea.row();
        }
        return true;
    }

    private static com.bytedance.sdk.component.fby.zb.ul ycx(String str, com.bytedance.sdk.component.fby.zb.ul ulVar) {
        com.bytedance.sdk.component.fby.zb.ul.ycx ycxVarYcx = ycx(str);
        if (ulVar == null) {
            return ycxVarYcx.ycx();
        }
        ulVar.ycx(ycxVarYcx);
        return ulVar;
    }

    public static ScheduledExecutorService ycx() {
        if (ycx == null) {
            synchronized (yzp.class) {
                try {
                    if (ycx == null) {
                        ycx = Executors.newSingleThreadScheduledExecutor(new com.bytedance.sdk.component.fby.zb.lud("scheduled"));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ycx;
    }

    public static void zb(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.syc.sya().removeCallbacks(runnable);
    }

    public static void zb(com.bytedance.sdk.component.fby.zb.sya syaVar) {
        if (syaVar == null || kgy.ycx) {
            return;
        }
        syc().execute(syaVar);
    }

    public static void zb(com.bytedance.sdk.component.fby.zb.sya syaVar, int i2) {
        if (syaVar == null || kgy.ycx) {
            return;
        }
        syaVar.setPriority(i2);
        syc().execute(syaVar);
    }

    public static ExecutorService zb() {
        return dy();
    }
}
