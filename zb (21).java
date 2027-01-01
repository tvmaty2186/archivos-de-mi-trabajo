package com.bytedance.sdk.openadsdk.utils;

import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.SoftReference;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    private static Boolean dj;
    private static volatile com.bytedance.sdk.component.ul.sya.lud fby;
    private static Boolean lt;
    private static Boolean lud;
    private static Boolean sya;
    private static Boolean ul;
    public static SoftReference<com.bytedance.sdk.openadsdk.core.model.tn> ycx;
    private static Boolean zb;

    public static boolean dj() {
        try {
            if (lud == null) {
                lud = Boolean.valueOf(com.bytedance.sdk.openadsdk.dv.lud.ycx("lp_redirect_monitor", false));
            }
            return lud.booleanValue();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "euoYgQqweg==", "Uv0Amg21fciSb9lcjh2lLA==", 88);
            return false;
        }
    }

    public static com.bytedance.sdk.component.ul.sya.lud fby() {
        if (fby != null) {
            return fby;
        }
        com.bytedance.sdk.component.ul.sya.lud ludVar = new com.bytedance.sdk.component.ul.sya.lud();
        try {
            JSONObject jSONObject = (JSONObject) com.bytedance.sdk.openadsdk.dv.lud.ycx("net_multi_domain_config", (Object) null, com.bytedance.sdk.openadsdk.dv.zb.ycx);
            if (jSONObject != null) {
                ludVar.ycx = jSONObject.optInt("enable", 0) == 1;
                ludVar.zb = jSONObject.optInt("fail_count", 10);
                ludVar.sya = jSONObject.optLong("interval", 1800000L);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "euoYgQqweg==", "XOs5uwaoTciNS95Trx6uLlLp", 165);
            th.getMessage();
        }
        fby = ludVar;
        Objects.toString(fby);
        return fby;
    }

    public static boolean lt() {
        try {
            if (ul == null) {
                ul = Boolean.valueOf(com.bytedance.sdk.openadsdk.dv.lud.ycx("progress_bar_fix", 0) == 1);
            }
            return ul.booleanValue();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "euoYgQqweg==", "XuAslw+5WdWPTcVYnwKCKUnIJI0=", Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE);
            return true;
        }
    }

    public static boolean lud() {
        try {
            if (lt == null) {
                lt = Boolean.valueOf(com.bytedance.sdk.openadsdk.dv.lud.ycx("lp_optimize", false));
            }
            return lt.booleanValue();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "euoYgQqweg==", "XuAslw+5R8KXZuc=", 105);
            return false;
        }
    }

    public static boolean sya() {
        try {
            if (dj == null) {
                boolean z = true;
                if (com.bytedance.sdk.openadsdk.dv.lud.ycx("iv_rv_load_show_new", 0) != 1) {
                    z = false;
                }
                dj = Boolean.valueOf(z);
            }
            return dj.booleanValue();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "euoYgQqweg==", "XuAslw+5RciBTvZZohS3", 73);
            return false;
        }
    }

    public static com.bytedance.sdk.openadsdk.core.model.tn ul() {
        SoftReference<com.bytedance.sdk.openadsdk.core.model.tn> softReference = ycx;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    public static boolean ycx() {
        if (zb == null) {
            try {
                zb = Boolean.valueOf(com.bytedance.sdk.openadsdk.dv.lud.ycx("stability_sinking", 0) == 1);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "euoYgQqweg==", "Uv0PgBCRZsmJXthPqR+hKlfrKQ==", 36);
                zb = Boolean.FALSE;
            }
        }
        return zb.booleanValue();
    }

    public static boolean zb() {
        try {
            if (sya == null) {
                boolean z = true;
                if (com.bytedance.sdk.openadsdk.dv.lud.ycx("net_opt_multiple_domain_retry", 0) != 1) {
                    z = false;
                }
                sya = Boolean.valueOf(z);
            }
            return sya.booleanValue();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "euoYgQqweg==", "XuAslw+5RNKMXt5NgBSEJ1bvJJsxuX3VmQ==", 57);
            return false;
        }
    }

    public static void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        if (tnVar == null) {
            return;
        }
        ycx = new SoftReference<>(tnVar);
    }
}
