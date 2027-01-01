package com.bytedance.sdk.openadsdk.fby;

import android.app.Application;
import android.content.Context;
import android.content.pm.ShortcutManager;
import android.os.Build;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.utils.bhi;
import com.bytedance.sdk.component.utils.fby;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.oty;
import com.bytedance.sdk.component.utils.thx;
import com.bytedance.sdk.component.utils.tn;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.InitConfig;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGBidCallback;
import com.bytedance.sdk.openadsdk.api.init.PAGBidError;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.bytedance.sdk.openadsdk.common.lt;
import com.bytedance.sdk.openadsdk.core.dy;
import com.bytedance.sdk.openadsdk.core.jc;
import com.bytedance.sdk.openadsdk.core.jc.ry;
import com.bytedance.sdk.openadsdk.core.jw;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.settings.ea;
import com.bytedance.sdk.openadsdk.core.settings.ul;
import com.bytedance.sdk.openadsdk.core.syc;
import com.bytedance.sdk.openadsdk.core.xkz;
import com.bytedance.sdk.openadsdk.core.xz;
import com.bytedance.sdk.openadsdk.dv.lud;
import com.bytedance.sdk.openadsdk.oty.sya;
import com.bytedance.sdk.openadsdk.pmi.dj;
import com.bytedance.sdk.openadsdk.ul.zb;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.aeu;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.kgy;
import com.bytedance.sdk.openadsdk.utils.nji;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.tru;
import com.bytedance.sdk.openadsdk.utils.uh;
import com.bytedance.sdk.openadsdk.utils.wie;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.facebook.imageutils.TiffUtil;
import defpackage.do3;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    public static final List<PAGSdk.PAGInitCallback> ycx = new ArrayList();
    private static long zb = 0;

    private static void dj(Context context, InitConfig initConfig) {
        if (ul.ycx()) {
            zb.sya();
            syc.zb.set(true);
            try {
                com.bytedance.sdk.component.adexpress.ycx.ycx.ycx.ycx().ycx(new com.bytedance.sdk.openadsdk.jc.ycx());
            } catch (Exception e) {
                sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4QUrDhe/A==", "a88KvA21fe+FRsdYng==", "UuAkgS6petOiT/RcgB0=", TTAdConstant.TARGET_URL_NOT_CONTAINS_TTCLID_CODE);
                htf.sya("PAGSdk", e.getMessage());
            }
            sya(initConfig);
            zb(context, initConfig);
            com.bykv.vk.openvk.ycx.ycx.ycx.sya.ycx(context, null);
            com.bykv.vk.openvk.ycx.ycx.ycx.sya.ycx(com.bytedance.sdk.openadsdk.htf.zb.zb().sya().fby());
        }
    }

    private static void lt() {
        syc.ycx(1);
        try {
            List<PAGSdk.PAGInitCallback> list = ycx;
            synchronized (list) {
                try {
                    Iterator<PAGSdk.PAGInitCallback> it = list.iterator();
                    while (it.hasNext()) {
                        PAGSdk.PAGInitCallback next = it.next();
                        if (next != null) {
                            it.remove();
                            next.success();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            com.bytedance.sdk.openadsdk.pmi.sya.zb(new dj() { // from class: com.bytedance.sdk.openadsdk.fby.ycx.7
                @Override // com.bytedance.sdk.openadsdk.pmi.dj
                public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                    return do3.b("init");
                }
            });
        } catch (Throwable th2) {
            sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4QUrDhe/A==", "a88KvA21fe+FRsdYng==", "UuAkgTCpasSFWcQ=", 644);
            htf.sya(th2.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lud() {
        ShortcutManager shortcutManager;
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                Context contextYcx = pmi.ycx();
                if (contextYcx == null || (shortcutManager = (ShortcutManager) contextYcx.getSystemService(ShortcutManager.class)) == null) {
                    return;
                }
                jc.zb().ycx(shortcutManager.isRequestPinShortcutSupported());
            } catch (Throwable th) {
                sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4QUrDhe/A==", "a88KvA21fe+FRsdYng==", "UuAkgSeo", 560);
            }
        }
    }

    private static void sya(Context context, InitConfig initConfig) {
        if (TextUtils.isEmpty(initConfig.getPackageName())) {
            wwx.ycx((String) null);
            com.bytedance.adsdk.ugeno.fby.dj.ycx((String) null);
        } else {
            wwx.ycx(initConfig.getPackageName());
            com.bytedance.adsdk.ugeno.fby.dj.ycx(initConfig.getPackageName());
        }
        com.bytedance.sdk.openadsdk.uh.ycx.ycx(context);
        try {
            if (zb(initConfig)) {
                xz.ycx().zb();
                uh.ycx();
            }
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4QUrDhe/A==", "a88KvA21fe+FRsdYng==", "UuAkgS6petOiT/RcgB2JJnbvJJs=", 395);
        }
        pmi.zb(context);
        ry.ycx();
        com.bytedance.sdk.openadsdk.core.ry.dj.ycx(context);
    }

    public static void ycx(Context context, InitConfig initConfig, PAGSdk.PAGInitCallback pAGInitCallback) {
        Context applicationContext;
        int pa;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        zb = jElapsedRealtime;
        syc.sya = jElapsedRealtime;
        pmi.zb(context);
        if (pAGInitCallback != null) {
            List<PAGSdk.PAGInitCallback> list = ycx;
            synchronized (list) {
                if (!list.contains(pAGInitCallback)) {
                    list.add(pAGInitCallback);
                    if (syc.dj() == 3) {
                        return;
                    }
                }
            }
        }
        if (lt.ycx()) {
            zb(-1, "DisableSDK is called, interrupt initialization");
            return;
        }
        if (PAGSdk.isInitSuccess()) {
            lt();
            sya(initConfig);
            return;
        }
        if (initConfig == null) {
            zb(4000, "PAGConfig is null, please check.");
            return;
        }
        syc.ycx(3);
        if (com.bytedance.sdk.openadsdk.core.ea.zb.ycx().ea() && ((pa = initConfig.getPA()) < -1 || pa > 1)) {
            zb(10004, jw.ycx(10004));
            return;
        }
        if (context == null) {
            zb(4000, "Context is null, please check. ");
            return;
        }
        if (!(context instanceof Application) && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        sya(context, initConfig);
        try {
            ApmHelper.initApm(context, initConfig.getAppId());
            jc.ycx(new xkz() { // from class: com.bytedance.sdk.openadsdk.fby.ycx.3
                @Override // com.bytedance.sdk.openadsdk.core.xkz
                public void ycx(int i2, String str) {
                    ycx.zb(i2, str);
                }
            });
            try {
                wwx.ycx(pmi.ycx(), "tt_ad_logo_txt");
                if (wwx.dj(context, "tt_ad_logo") == 0) {
                    ycx(initConfig, pAGInitCallback);
                    return;
                }
                if (PAGSdk.isInitSuccess()) {
                    if (pAGInitCallback != null) {
                        lt();
                    }
                } else {
                    final com.bytedance.sdk.openadsdk.lud.ycx ycxVar = new com.bytedance.sdk.openadsdk.lud.ycx();
                    SDKTypeConfig.setSdkTypeFactory(new ISDKTypeFactory() { // from class: com.bytedance.sdk.openadsdk.fby.ycx.4
                        @Override // com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory
                        public IADTypeLoaderFactory createADTypeLoaderFactory(String str) {
                            return ycxVar;
                        }
                    });
                    ycx(context, initConfig);
                }
            } catch (Throwable th) {
                sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4QUrDhe/A==", "a88KvA21fe+FRsdYng==", "X+EEmwqo", 285);
                ycx(initConfig, pAGInitCallback);
            }
        } catch (Throwable th2) {
            sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4QUrDhe/A==", "a88KvA21fe+FRsdYng==", "X+EEmwqo", TiffUtil.TIFF_TAG_ORIENTATION);
            zb(4000, "Internal Error, setting exception. ");
        }
    }

    private static void zb(Context context, InitConfig initConfig) {
        syc.ycx = true;
        xz.ycx().ycx(initConfig.getAppId()).dj(initConfig.getPA()).sya(oty.ycx(context)).ycx(initConfig.getTitleBarTheme()).sya(initConfig.getAdxId());
        jc.tn();
        if (initConfig instanceof PAGConfig) {
            xz.ycx().zb(((PAGConfig) initConfig).getDebugLog() ? 1 : 0);
        }
        com.bytedance.sdk.component.utils.jw.ycx();
    }

    private static void lud(final Context context, final InitConfig initConfig) {
        yzp.ycx(new com.bytedance.sdk.component.fby.zb.sya("init_sync") { // from class: com.bytedance.sdk.openadsdk.fby.ycx.5
            @Override // java.lang.Runnable
            public void run() {
                syc.ycx(initConfig.getData());
                lud.ycx(context, initConfig.getAppId());
                lud.zb();
                com.bytedance.sdk.openadsdk.pmi.sya.ycx();
                com.bytedance.sdk.openadsdk.pmi.sya.zb();
                new wie();
                com.bytedance.sdk.component.adexpress.ycx.zb.lt.ycx(com.bytedance.sdk.openadsdk.utils.wwx.ycx() * 10);
                com.bytedance.sdk.openadsdk.dj.ycx.zb.ycx(context);
                dy.ycx().zb();
                com.bytedance.sdk.openadsdk.core.ok.sya.ycx();
                com.bytedance.sdk.openadsdk.core.ry.dj.ycx();
                ea.lud = ea.ycx(context);
                ea.dj = ea.zb(context);
                com.bytedance.sdk.openadsdk.oty.zb.ul.zb();
                com.bykv.vk.openvk.ycx.ycx.zb.ycx.ycx((JSONObject) lud.ycx("video_cache_config", (Object) null, com.bytedance.sdk.openadsdk.dv.zb.ycx));
                com.bykv.vk.openvk.ycx.ycx.zb.ycx.ycx(CacheDirFactory.getICacheDir());
                ea eaVarDj = pmi.dj();
                if (!eaVarDj.ui()) {
                    synchronized (eaVarDj) {
                        try {
                            if (!eaVarDj.ui()) {
                                eaVarDj.sya();
                                eaVarDj.ifb();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                syc.lt();
                DeviceUtils.ea();
                ycx.ycx(context);
                DeviceUtils.ycx(context);
                DeviceUtils.ea(context);
                DeviceUtils.ok(context);
                com.bytedance.sdk.openadsdk.dy.ycx.ycx();
                com.bytedance.sdk.openadsdk.core.settings.dj.ycx();
                com.bytedance.sdk.openadsdk.dy.dj.dj();
                oby.jw(context);
                com.bytedance.sdk.openadsdk.dj.sya.ycx();
                ycx.lud();
                com.bytedance.sdk.openadsdk.core.ok.sya.zb();
                com.bytedance.sdk.openadsdk.core.lud.ycx.ycx().zb();
                com.bytedance.sdk.component.fby.zb.dj.ycx(syc.zb());
                if (com.bytedance.sdk.openadsdk.component.ul.ycx.lud()) {
                    com.bytedance.sdk.openadsdk.common.pmi.ycx().dj();
                }
                com.bytedance.sdk.component.utils.zb.ycx(new com.bytedance.sdk.component.utils.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.fby.ycx.5.1
                    @Override // com.bytedance.sdk.component.utils.zb.ycx
                    public ExecutorService sya() {
                        return yzp.jw();
                    }

                    @Override // com.bytedance.sdk.component.utils.zb.ycx
                    public boolean ycx() {
                        return lud.ycx("start_activity_async", 0) == 1;
                    }

                    @Override // com.bytedance.sdk.component.utils.zb.ycx
                    public boolean zb() {
                        return lud.ycx("start_act_asy", 0) == 1;
                    }
                });
                oby.sya();
                tn.ycx(new tn.zb() { // from class: com.bytedance.sdk.openadsdk.fby.ycx.5.2
                    @Override // com.bytedance.sdk.component.utils.tn.zb
                    public void ycx(final String str, boolean z, final tn.ycx ycxVar) {
                        com.bytedance.sdk.openadsdk.dy.dj.ycx(str, z, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.fby.ycx.5.2.1
                            @Override // com.bytedance.sdk.openadsdk.dy.zb
                            public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                                return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx(str).zb(ycxVar.zb());
                            }
                        });
                    }
                });
                bhi.ycx(lud.ycx("webview_reuse_config", (String) null));
                com.bykv.vk.openvk.ycx.ycx.zb.ycx.ycx(lud.ycx("video_play_config", (String) null));
                com.bytedance.sdk.openadsdk.dy.sya.ycx();
                com.bytedance.sdk.openadsdk.component.dj.ycx.ycx();
                aeu.ycx().zb();
            }
        });
    }

    public static void zb() {
        pmi.dj();
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_compliance_file", "a", 0);
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("ttopenadsdk", "a", 0);
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_global_file", "a", 0);
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_global_app_id", "a", 0);
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tpl_fetch_model", "a", 0);
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("tt_sp", "a", 0);
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("pag_sp_bad_par", "did");
        com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("pag_sp_bad_par", "gaid");
    }

    private static void sya(InitConfig initConfig) {
        if (initConfig == null) {
            return;
        }
        if (!TextUtils.isEmpty(initConfig.getData())) {
            jc.zb().sya(initConfig.getData());
        }
        jc.zb().sya(zb(initConfig));
    }

    private static void dj() {
        com.bytedance.sdk.openadsdk.core.sya.ycx().ycx("uuid", tru.ycx());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zb(InitConfig initConfig) {
        return ((PAGConfig) initConfig).getDebugLog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zb(int i2, String str) {
        syc.ycx(2);
        try {
            List<PAGSdk.PAGInitCallback> list = ycx;
            synchronized (list) {
                try {
                    Iterator<PAGSdk.PAGInitCallback> it = list.iterator();
                    while (it.hasNext()) {
                        PAGSdk.PAGInitCallback next = it.next();
                        if (next != null) {
                            it.remove();
                            next.fail(i2, str);
                        }
                    }
                    com.bytedance.sdk.openadsdk.pmi.sya.sya(new dj() { // from class: com.bytedance.sdk.openadsdk.fby.ycx.8
                        @Override // com.bytedance.sdk.openadsdk.pmi.dj
                        public com.bytedance.sdk.openadsdk.pmi.zb.ycx ycx() {
                            return do3.b("init");
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4QUrDhe/A==", "a88KvA21fe+FRsdYng==", "UuAkgSW9YMs=", 675);
            htf.sya(th2.getMessage(), new Object[0]);
        }
    }

    public static final void ycx() {
        try {
            com.bytedance.sdk.component.zb.ycx(new com.bytedance.sdk.component.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.fby.ycx.1
                @Override // com.bytedance.sdk.component.zb.ycx
                public ExecutorService ycx() {
                    return yzp.lud();
                }

                @Override // com.bytedance.sdk.component.zb.ycx
                public HandlerThread ycx(String str, int i2) {
                    return fby.ycx(str, i2);
                }
            });
            yzp.ycx(new com.bytedance.sdk.component.fby.zb.sya("tt_init_memory_data") { // from class: com.bytedance.sdk.openadsdk.fby.ycx.2
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.thx.ycx.zb.ycx.ycx().ycx(false);
                    ApmHelper.initAPM();
                    ycx.zb();
                }
            });
            syc.ycx(System.currentTimeMillis());
            syc.zb();
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4QUrDhe/A==", "a88KvA21fe+FRsdYng==", "UuAkgSW1e9SU", 151);
            Log.i("PAGSdk", th.getMessage());
        }
    }

    public static void ycx(Context context) {
        com.bytedance.sdk.openadsdk.core.ycx.ycx.ycx(context);
        kgy.ycx();
        dc.ycx(context);
        dj();
        pmi.lud();
        String strYcx = com.bytedance.sdk.openadsdk.core.ry.ycx(context);
        com.bytedance.sdk.openadsdk.core.ok.sya.zb(strYcx);
        com.bytedance.sdk.openadsdk.dj.ycx.zb.ycx(strYcx, true);
        ry.zb();
        com.bytedance.sdk.openadsdk.core.syc.sya.ycx.ycx().zb();
    }

    private static void ycx(InitConfig initConfig, PAGSdk.PAGInitCallback pAGInitCallback) {
        syc.ycx(2);
        if (pAGInitCallback != null) {
            if (initConfig instanceof PAGConfig) {
                zb(4000, "resources not found, if you use aab please call PAGConfig.setPackageName");
            } else {
                zb(4000, "resources not found, if you use aab please call TTAdConfig.setPackageName");
            }
        }
    }

    private static void ycx(Context context, InitConfig initConfig) {
        long j;
        try {
            if (PAGSdk.isInitSuccess()) {
                lt();
                return;
            }
            dj(context, initConfig);
            long jElapsedRealtime = SystemClock.elapsedRealtime() - zb;
            lt();
            lud(context, initConfig);
            j = jElapsedRealtime;
            ycx(context, PAGSdk.isInitSuccess(), initConfig, SystemClock.elapsedRealtime() - zb, j);
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4QUrDhe/A==", "a88KvA21fe+FRsdYng==", "UuAkgTC4Yg==", 331);
            th.getMessage();
            htf.sya("PAGSdk", th.getMessage());
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - zb;
            zb(4000, th.getMessage());
            j = jElapsedRealtime2;
        }
    }

    private static void ycx(final Context context, final boolean z, final InitConfig initConfig, final long j, final long j2) {
        com.bytedance.sdk.openadsdk.dy.dj.ycx("pangle_sdk_init", false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.fby.ycx.6
            @Override // com.bytedance.sdk.openadsdk.dy.zb
            public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    boolean zSya = jc.zb().sya();
                    jSONObject.put("duration", j);
                    jSONObject.put("sdk_init_time", j2);
                    jSONObject.put("is_async", true);
                    jSONObject.put("is_multi_process", true ^ thx.ycx(context));
                    jSONObject.put("is_debug", ycx.zb(initConfig));
                    jSONObject.put("is_use_texture_view", initConfig.isUseTextureView());
                    jSONObject.put("is_activate_init", zSya);
                    jSONObject.put("minSdkVersion", oby.ul(context));
                    jSONObject.put("targetSdkVersion", oby.lt(context));
                    jSONObject.put("apm_is_init", ApmHelper.isIsInit());
                    jSONObject.put("is_success", z);
                    jSONObject.put("support_hevc_levels", com.bykv.vk.openvk.ycx.ycx.ycx.ul.dj.ycx());
                    jc.zb().zb(false);
                } catch (Exception e) {
                    sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4QUrDhe/A==", "a88KvA21fe+FRsdYnlX2", "XOs5uQy7WtOBXsQ=", 600);
                    htf.ycx("PAGSdk", "run: ", e);
                }
                try {
                    jSONObject.put("old_ad_sdk_version", nji.ycx());
                } catch (Throwable th) {
                    sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4QUrDhe/A==", "a88KvA21fe+FRsdYnlX2", "XOs5uQy7WtOBXsQ=", EventTypeExtended.EVENT_TYPE_EXTENDED_UNMUTE_VALUE);
                }
                return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("pangle_sdk_init").zb(jSONObject.toString());
            }
        });
    }

    public static void ycx(PAGBiddingRequest pAGBiddingRequest, PAGBidCallback pAGBidCallback) {
        if (pAGBidCallback == null) {
            return;
        }
        if (lt.ycx()) {
            pAGBidCallback.onBiddingTokenFailed(new PAGBidError(10009, jw.ycx(10009)));
            return;
        }
        if (pmi.ycx() == null) {
            pAGBidCallback.onBiddingTokenFailed(new PAGBidError(10010, "Context is null, please check."));
            return;
        }
        com.bytedance.sdk.openadsdk.core.aeu aeuVarYcx = xz.ycx();
        if (aeuVarYcx != null) {
            aeuVarYcx.ycx(pAGBiddingRequest, pAGBidCallback);
        } else {
            pAGBidCallback.onBiddingTokenFailed(new PAGBidError(10010, "Internal exception"));
        }
    }
}
