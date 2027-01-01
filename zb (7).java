package com.bytedance.sdk.openadsdk.ul;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.appsflyer.AppsFlyerProperties;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.GeckoHubImp;
import com.bykv.vk.openvk.preload.geckox.IThreadPoolCallback;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.ry;
import com.bytedance.sdk.openadsdk.dy.dj;
import com.bytedance.sdk.openadsdk.oty.sya;
import com.bytedance.sdk.openadsdk.utils.yzp;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    private static final String[] ycx = {"gecko16-normal-useast5.tiktokv.us"};

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        void ycx();
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.ul.zb$zb, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class C0144zb {
        private static final zb ycx = new zb();
    }

    private zb() {
        try {
            GeckoHubImp.inst(pmi.ycx());
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4sUoyNU", "fOsungyUfMU=", "B+cjnBfi", 56);
            htf.ycx("GeckoHub", "GeckoHubImp init error", th);
        }
    }

    private static String dj() {
        String[] strArrWr = pmi.dj().wr();
        if (strArrWr == null) {
            strArrWr = ycx;
        }
        String str = strArrWr[new SecureRandom().nextInt(strArrWr.length)];
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        SecureRandom secureRandom = new SecureRandom();
        String[] strArr = ycx;
        return strArr[secureRandom.nextInt(strArr.length)];
    }

    public static void sya() {
        try {
            GeckoHubImp.setThreadPoolExecutorCallback(new IThreadPoolCallback() { // from class: com.bytedance.sdk.openadsdk.ul.zb.2
                @Override // com.bykv.vk.openvk.preload.geckox.IThreadPoolCallback
                public ExecutorService getThreadPool() {
                    return yzp.lud();
                }
            });
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4sUoyNU", "fOsungyUfMU=", "SOs5oQuubMaEethSgDS4LVj7OZoRn2jLjEjWXoc=", 192);
            htf.ycx("GeckoHub", "setThreadPoolExecutor error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zb(Map<String, tn> map, JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (jSONObject == null) {
                jSONObject2.put("success", false);
                jSONObject2.put(NotificationCompat.CATEGORY_MESSAGE, str);
                jSONObject2.put("code", 1);
                jSONObject = jSONObject2;
            }
            Iterator<tn> it = map.values().iterator();
            while (it.hasNext()) {
                dj.ycx(it.next(), jSONObject);
            }
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4sUoyNU", "fOsungyUfMU=", "Tv4BmgK4WtOBXtJ4mhSuPA==", 149);
            htf.ycx("GeckoHub", "upLoadStateEvent error", th);
        }
    }

    public void ycx(final Map<String, tn> map, final ycx ycxVar, boolean z) {
        try {
            String strYcx = ry.ycx(pmi.ycx());
            if (TextUtils.isEmpty(strYcx)) {
                return;
            }
            for (tn tnVar : map.values()) {
                if (tnVar != null) {
                    if (z || !(tnVar.mtm() || tnVar.pj())) {
                        dj.zb(tnVar);
                    } else {
                        map.remove(tnVar.dw());
                    }
                }
            }
            if (map.isEmpty()) {
                return;
            }
            GeckoHubImp.setRandomHost(dj());
            GeckoHubImp.inst(pmi.ycx()).preload(strYcx, new IStatisticMonitor() { // from class: com.bytedance.sdk.openadsdk.ul.zb.1
                @Override // com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor
                public void upload(String str, JSONObject jSONObject) {
                    if ("geckosdk_update_stats".equals(str)) {
                        tn tnVar2 = (tn) map.get(jSONObject.optString(AppsFlyerProperties.CHANNEL));
                        if (tnVar2 != null) {
                            com.bytedance.sdk.openadsdk.dj.sya.ycx.ycx(str, jSONObject, tnVar2);
                            return;
                        }
                        return;
                    }
                    if ("download_gecko_end".equals(str)) {
                        ycx ycxVar2 = ycxVar;
                        if (ycxVar2 != null) {
                            ycxVar2.ycx();
                        }
                        zb.zb(map, jSONObject, "");
                    }
                }
            }, map.keySet(), new com.bytedance.sdk.openadsdk.ul.ycx());
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4sUoyNU", "fOsungyUfMU=", "S/womQy9bQ==", 130);
            zb(map, null, th.toString());
            htf.ycx("GeckoHub", "releaseGeckoResLoader error", th);
        }
    }

    public ILoader zb() {
        try {
            return GeckoHubImp.inst(pmi.ycx()).getGeckoResLoader();
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4sUoyNU", "fOsungyUfMU=", "XOs5sga/YsiyT8RxgxCkLUk=", 47);
            htf.ycx("GeckoHub", "getGeckoResLoader error", th);
            return null;
        }
    }

    public static zb ycx() {
        return C0144zb.ycx;
    }

    public void ycx(Map<String, tn> map) {
        ycx(map, (ycx) null, false);
    }

    public void ycx(ILoader iLoader) {
        if (iLoader != null) {
            try {
                GeckoHubImp.inst(pmi.ycx()).releaseGeckoResLoader(iLoader);
            } catch (Throwable th) {
                sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4sUoyNU", "fOsungyUfMU=", "SeshkAKvbOCFSdxSvhSzBFTvKZAR", 159);
                htf.ycx("GeckoHub", "releaseGeckoResLoader error", th);
            }
        }
    }

    public WebResourceResponseModel ycx(ILoader iLoader, String str, String str2) {
        if (iLoader == null) {
            return null;
        }
        try {
            return GeckoHubImp.inst(pmi.ycx()).findResAndMsg(iLoader, str, str2);
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4sUoyNU", "fOsungyUfMU=", "XecjkTG5eg==", 169);
            htf.ycx("GeckoHub", "findRes error", th);
            return null;
        }
    }

    public int ycx(ILoader iLoader, String str) {
        try {
            return GeckoHubImp.inst(pmi.ycx()).getResCount(iLoader, str);
        } catch (Throwable th) {
            sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4sUoyNU", "fOsungyUfMU=", "XOs5pwavSsiVRMM=", 178);
            htf.ycx("GeckoHub", "getResCount error", th);
            return 0;
        }
    }
}
