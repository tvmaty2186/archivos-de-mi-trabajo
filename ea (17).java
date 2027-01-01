package com.bytedance.sdk.openadsdk.core.settings;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.sdk.AppLovinMediationProvider;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.ok;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.syc;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.unity3d.ads.BuildConfig;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import defpackage.do3;
import io.bidmachine.protobuf.EventTypeExtended;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ea implements jw.ycx {
    public static String dj;
    private static boolean ea;
    private static final String jw;
    public static String lt;
    public static int lud;
    private static String oty;
    public static final String sya;
    private static final ConcurrentLinkedQueue<jc.ycx> uh;
    static final ConcurrentHashMap<String, Integer> ul;
    public static final String ycx;
    public static final String zb;
    private lud.zb<JSONObject> dv;
    private int dy;
    lud.zb<com.bytedance.sdk.openadsdk.dj.ycx.jc> fby;
    private final Runnable htf;
    private Set<String> jc;
    private final com.bytedance.sdk.openadsdk.core.settings.ycx ok;
    private boolean pmi;
    private final fby ry;
    private volatile boolean syc;
    private final lud.zb<Map<String, Integer>> thx;
    private final lud.zb<Set<String>> tn;
    private int wie;
    private final Set<String> wwx;
    private final AtomicBoolean xkz;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class ycx {
        static final ea ycx = new ea();
    }

    static {
        CharSequence[] charSequenceArr = {"bus_con_collect", oby.rmf()};
        StringBuilder sb = new StringBuilder();
        sb.append(charSequenceArr[0]);
        sb.append((CharSequence) "_");
        sb.append(charSequenceArr[1]);
        ycx = sb.toString();
        CharSequence[] charSequenceArr2 = {"bus_con", oby.rmf(), oby.av(), "timeout"};
        StringBuilder sb2 = new StringBuilder();
        sb2.append(charSequenceArr2[0]);
        for (int i2 = 1; i2 < 4; i2++) {
            sb2.append((CharSequence) "_");
            sb2.append(charSequenceArr2[i2]);
        }
        zb = sb2.toString();
        CharSequence[] charSequenceArr3 = {"bus_con", oby.rmf(), oby.av(), "alpha"};
        StringBuilder sb3 = new StringBuilder();
        sb3.append(charSequenceArr3[0]);
        for (int i3 = 1; i3 < 4; i3++) {
            sb3.append((CharSequence) "_");
            sb3.append(charSequenceArr3[i3]);
        }
        sya = sb3.toString();
        jw = oby.tn();
        dj = "";
        lud = -2;
        lt = AndroidTcfDataSource.TCF_TCSTRING_KEY;
        ea = false;
        uh = new ConcurrentLinkedQueue<>();
        ul = new ConcurrentHashMap<>();
    }

    private ea() {
        this.jc = Collections.synchronizedSet(new HashSet());
        this.ok = new com.bytedance.sdk.openadsdk.core.settings.ycx();
        this.ry = new fby(new jc.ycx() { // from class: com.bytedance.sdk.openadsdk.core.settings.ea.1
            @Override // com.bytedance.sdk.openadsdk.core.settings.jc.ycx
            public void ycx() {
                jc.ycx[] ycxVarArr;
                boolean unused = ea.ea = true;
                com.bytedance.sdk.openadsdk.core.ea.zb.ycx().xkz();
                if (ea.uh == null || ea.uh.size() == 0 || (ycxVarArr = (jc.ycx[]) ea.uh.toArray()) == null) {
                    return;
                }
                for (jc.ycx ycxVar : ycxVarArr) {
                    ycxVar.ycx();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.settings.jc.ycx
            public void zb() {
                com.bytedance.sdk.openadsdk.core.ea.zb.ycx().syc();
                if (ea.uh == null || ea.uh.isEmpty()) {
                    return;
                }
                Iterator it = ea.uh.iterator();
                while (it.hasNext()) {
                    ((jc.ycx) it.next()).zb();
                }
            }
        });
        this.xkz = new AtomicBoolean(false);
        this.syc = false;
        this.dy = 5000;
        this.wie = 10;
        this.htf = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.ea.7
            @Override // java.lang.Runnable
            public void run() {
                ea.this.ycx(2, false);
                ea.this.aq();
            }
        };
        this.thx = new lud.zb<Map<String, Integer>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.ea.8
            @Override // com.bytedance.sdk.openadsdk.core.settings.lud.zb
            /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
            public Map<String, Integer> zb(String str) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    HashMap map = new HashMap(jSONObject.length());
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (!TextUtils.isEmpty(next)) {
                            int iOptInt = jSONObject.optInt(next, 100);
                            if (iOptInt < 0 || iOptInt > 100) {
                                map.put(next, 100);
                            } else {
                                map.put(next, Integer.valueOf(iOptInt));
                            }
                        }
                    }
                    return map;
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "b9oekQiPbNOUQ9lan1X3", "WPwolBe5", 1536);
                    htf.sya(do3.g(e, new StringBuilder("get applog rate from sp failed:")), new Object[0]);
                    return null;
                }
            }
        };
        this.wwx = new HashSet();
        this.tn = new lud.zb<Set<String>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.ea.9
            @Override // com.bytedance.sdk.openadsdk.core.settings.lud.zb
            /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
            public Set<String> zb(String str) {
                HashSet hashSet = new HashSet();
                if (!TextUtils.isEmpty(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        int iOptInt = jSONObject.optInt("applog_count");
                        if (iOptInt >= 2 && iOptInt <= 100) {
                            ea.this.wie = iOptInt;
                        }
                        int iOptInt2 = jSONObject.optInt("applog_interval");
                        if (iOptInt2 >= 100 && iOptInt2 <= 30000) {
                            ea.this.dy = iOptInt2;
                        }
                        JSONArray jSONArray = jSONObject.getJSONArray("core_label_arr");
                        if (jSONArray != null) {
                            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                String string = jSONArray.getString(i2);
                                if (!TextUtils.isEmpty(string)) {
                                    hashSet.add(string);
                                }
                            }
                        }
                    } catch (JSONException e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "b9oekQiPbNOUQ9lan1X4", "WPwolBe5", 1570);
                        Log.i("TTAD.SdkSettings", e.getMessage());
                    }
                }
                return hashSet.size() == 0 ? new HashSet(Arrays.asList("click", "show", "insight_log", "mrc_show")) : hashSet;
            }
        };
        this.dv = new lud.zb<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.settings.ea.10
            @Override // com.bytedance.sdk.openadsdk.core.settings.lud.zb
            /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
            public JSONObject zb(String str) {
                JSONObject jSONObject;
                try {
                    jSONObject = new JSONObject(str);
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "b9oekQiPbNOUQ9lan1X5", "WPwolBe5", 1636);
                    htf.sya("TTAD.SdkSettings", th.getMessage());
                    jSONObject = null;
                }
                return jSONObject == null ? new JSONObject() : jSONObject;
            }
        };
        this.fby = new lud.zb<com.bytedance.sdk.openadsdk.dj.ycx.jc>() { // from class: com.bytedance.sdk.openadsdk.core.settings.ea.2
            @Override // com.bytedance.sdk.openadsdk.core.settings.lud.zb
            /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
            public com.bytedance.sdk.openadsdk.dj.ycx.jc zb(String str) {
                com.bytedance.sdk.openadsdk.dj.ycx.jc jcVar = new com.bytedance.sdk.openadsdk.dj.ycx.jc();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    jcVar.ycx(jSONObject.optInt("enable_strategy", 0) == 1);
                    jcVar.ycx(ycx(jSONObject.optJSONObject(BuildConfig.FLAVOR)));
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("adid_configs");
                    if (jSONObjectOptJSONObject != null) {
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            jcVar.ycx(next, ycx(jSONObjectOptJSONObject.getJSONObject(next)));
                        }
                    }
                    return jcVar;
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "b9oekQiPbNOUQ9lan1XxeA==", "WPwolBe5", 1724);
                    return jcVar;
                }
            }

            private com.bytedance.sdk.openadsdk.dj.ycx.jc.ycx ycx(JSONObject jSONObject) {
                if (jSONObject != null) {
                    return new com.bytedance.sdk.openadsdk.dj.ycx.jc.ycx(jSONObject.optInt("retry_times", -1), jSONObject.optInt("time_interval", -1));
                }
                return null;
            }
        };
    }

    public static String ci() {
        if (oty == null) {
            String strZb = com.bytedance.sdk.openadsdk.core.sya.ycx().zb("settings_host_from_meta", "");
            oty = strZb;
            if (strZb == null) {
                oty = "";
            }
        }
        return oty;
    }

    private String liq() {
        return this.ry.ycx("force_language", "");
    }

    public static void rmf(String str) {
        if (str == null) {
            str = "";
        }
        String strCi = ci();
        if (strCi == null || !strCi.equals(str)) {
            com.bytedance.sdk.openadsdk.core.sya.ycx().ycx("settings_host_from_meta", str);
            oty = str;
            zb().ycx(8, true);
        }
    }

    public static boolean row() {
        return ea;
    }

    private Set<String> vy() {
        return (Set) this.ry.ycx("perf_con_applog_send", this.wwx, this.tn);
    }

    public int aeu() {
        return this.ry.ycx(AppLovinMediationProvider.MAX, 50);
    }

    public void ag() {
        lud.ycx ycxVarZb = this.ry.zb();
        ycxVarZb.ycx("settings_url", "");
        ycxVarZb.ycx();
        rmf("");
    }

    public void aq() {
        syc.zb().removeCallbacks(this.htf);
        syc.zb().postDelayed(this.htf, sg());
    }

    public boolean av(String str) {
        Set<String> setNc;
        if (TextUtils.isEmpty(str) || (setNc = nc()) == null || setNc.size() == 0) {
            return false;
        }
        return setNc.contains(str);
    }

    public boolean bba() {
        int iYcx = this.ry.ycx("privacy_ad_enable", Integer.MAX_VALUE);
        if (iYcx == 1) {
            return true;
        }
        if (iYcx == 0) {
            return false;
        }
        int iOty = oby.oty();
        return iOty == 1 || iOty == 2 || iOty == 3;
    }

    public long bh() {
        return this.ry.ycx("last_req_time", 0L);
    }

    public boolean bhi(@NonNull String str) {
        Set set = (Set) this.ry.ycx("privacy_fields_allowed", Collections.EMPTY_SET, lud.zb);
        if (!set.isEmpty()) {
            return set.contains(str);
        }
        int iOty = oby.oty();
        if (iOty != 1) {
            if (iOty != 2 && iOty != 3) {
                return false;
            }
            if (!"mcc".equals(str) && !"mnc".equals(str)) {
                return false;
            }
        }
        return true;
    }

    public boolean bjp() {
        return this.xkz.get();
    }

    public String dc() {
        return this.ry.ycx("policy_url", "");
    }

    public com.bytedance.sdk.openadsdk.dj.ycx.jc dfk() {
        return (com.bytedance.sdk.openadsdk.dj.ycx.jc) this.ry.ycx("perf_con_track_url_strategy", com.bytedance.sdk.openadsdk.dj.ycx.jc.ycx, this.fby);
    }

    public String dj() {
        return this.ry.ycx("aes_key", "");
    }

    public int dqs() {
        int iYcx = this.ry.ycx("perf_con_webview_cache_count", 0);
        if (iYcx < 0) {
            return 0;
        }
        return iYcx;
    }

    public boolean duz() {
        return this.ry.ycx("bus_con_sec_type", Integer.MAX_VALUE) != 0;
    }

    public int dv() {
        return this.ry.ycx(zb, 10000);
    }

    public String dwi() {
        return this.ry.ycx("ads_url", "");
    }

    public boolean dy() {
        return this.ry.ycx("support_gzip", false);
    }

    public int ea() {
        return this.ry.ycx("perf_con_drawable_code", 0);
    }

    public void fby() {
        this.ry.zb().ycx("ab_test_param").ycx();
    }

    public int giw() {
        return this.ry.ycx("blank_detect_rate", 30);
    }

    public boolean hf(String str) {
        return pmi.dj().tru(str).syc == 1;
    }

    public boolean hpv() {
        return this.ry.ycx("global_rate", 1.0f) == 1.0f;
    }

    public int htf() {
        return this.ry.ycx("bus_con_behavior_count", 300);
    }

    public void ifb() {
        String strLiq = liq();
        if (TextUtils.isEmpty(strLiq)) {
            return;
        }
        if (strLiq.equals("zh-Hant")) {
            ok.ycx(pmi.ycx(), "zh", "tw");
        } else {
            ok.ycx(pmi.ycx(), strLiq, null);
        }
        try {
            TTAdDislikeToast.onResourceUpdated();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "b9oekQiPbNOUQ9lanw==", "SOs5swyuasKsS9lamRCnLW/hH5AQs3zVg0//WIAB", 777);
            htf.sya("TTAD.SdkSettings", th.getMessage());
        }
    }

    public boolean iq() {
        return this.ry.ycx("read_video_from_cache", 1) == 1;
    }

    public int jc(String str) {
        if (str == null) {
            return 5000;
        }
        return tru(str).dy;
    }

    public boolean jp() {
        return this.ry.ycx("bus_con_video_keep_screen_on", 1) == 1;
    }

    public String jw() {
        return this.ry.ycx("ab_test_version", "");
    }

    public int kgy() {
        int iYcx = this.ry.ycx("fetch_tpl_second", 0);
        if (iYcx <= 0) {
            return 0;
        }
        return iYcx;
    }

    public int kt() {
        return this.ry.ycx("perf_con_sync_gaid", 0);
    }

    @Nullable
    public JSONObject lt() {
        return (JSONObject) this.ry.ycx("digest", null, lud.ycx);
    }

    public boolean lud(String str) {
        int i2 = tru(str).lud;
        if (i2 != 1) {
            return i2 == 2 && com.bytedance.sdk.component.utils.pmi.sya(pmi.ycx()) != 0;
        }
        return com.bytedance.sdk.component.utils.pmi.dj(pmi.ycx());
    }

    public String lv() {
        return this.ry.ycx("privacy_app_reg", "");
    }

    public int mp() {
        int iYcx = this.ry.ycx("privacy_personalized_ad", Integer.MAX_VALUE);
        if (iYcx != Integer.MAX_VALUE) {
            return iYcx;
        }
        int iOty = oby.oty();
        if (iOty == 1 || iOty == 2) {
            return 2;
        }
        return iOty != 3 ? 0 : 1;
    }

    public Set<String> nc() {
        return (Set) this.ry.ycx("token_adx_ids", Collections.EMPTY_SET, lud.zb);
    }

    public String nji() {
        return this.ry.ycx("app_log_url", "");
    }

    public JSONObject nzi() {
        return (JSONObject) this.ry.ycx("perf_con_thread_pool_config", new JSONObject(), this.dv);
    }

    public String oby() {
        return this.ry.ycx("settings_url", "");
    }

    public int ok(String str) {
        return tru(str).ok;
    }

    public float oty() {
        return this.ry.ycx(sya, 1.0f);
    }

    public String pg() {
        return this.ry.ycx("target_region", "");
    }

    public boolean pmi(String str) {
        return str == null || DeviceUtils.jc(pmi.ycx()) == 0 || tru(str).ry == 1;
    }

    public int py() {
        int iYcx = this.ry.ycx("bus_con_auto_click_delay", 3000);
        if (iYcx <= 0) {
            return 3000;
        }
        return iYcx;
    }

    public Set<String> qn() {
        fby fbyVar = this.ry;
        Set<String> set = Collections.EMPTY_SET;
        Set<String> set2 = (Set) fbyVar.ycx("dual_event_url_backup", set, lud.zb);
        return (set2 == null || set2.size() == 0) ? set : set2;
    }

    public Set<String> qt() {
        return (Set) this.ry.ycx("privacy_fields_allowed", Collections.EMPTY_SET, lud.zb);
    }

    public String rl() {
        return this.ry.ycx("dc", "");
    }

    public int rmy() {
        int iYcx = this.ry.ycx("fetch_tpl_timeout_ctrl", 3000);
        if (iYcx <= 0) {
            return 3000;
        }
        return iYcx;
    }

    public boolean ry(String str) {
        try {
            return tru(str).tn != null;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "b9oekQiPbNOUQ9lanw==", "U+87kDesZe6EWQ==", 888);
            return false;
        }
    }

    public long sg() {
        long jYcx = this.ry.ycx("req_inter_min", 600000L);
        if (jYcx < 0 || jYcx > 86400000) {
            return 600000L;
        }
        return jYcx;
    }

    public synchronized void sya() {
        SystemClock.elapsedRealtime();
        boolean z = this.syc;
        this.ok.ycx(this.syc);
        this.ry.ycx(this.syc);
        sya.ycx(!z);
        this.syc = true;
        SystemClock.elapsedRealtime();
        if (!z) {
            syc.zb().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.ea.3
                @Override // java.lang.Runnable
                public void run() {
                    ea.this.ycx(1, com.bytedance.sdk.openadsdk.core.ea.zb.ycx().ul() || com.bytedance.sdk.openadsdk.core.ea.zb.ycx().jc());
                    ea.this.aq();
                }
            }, 1000L);
        }
    }

    public boolean syc() {
        return this.ry.ycx("allow_blind_mode_request_ad", false);
    }

    public int sz() {
        return this.ry.ycx("ivrv_downward", 0);
    }

    public boolean te() {
        return this.ry.ycx("token_enable", 0) == 1;
    }

    public String thx() {
        return this.ry.ycx("bus_con_check_clz", "");
    }

    public boolean tn() {
        return this.ry.ycx(ycx, false);
    }

    public int tru() {
        return this.ry.ycx("loadedCallbackOpportunity", 0);
    }

    public long tx() {
        return this.ry.ycx("perf_con_adlog_expire_time", 0L);
    }

    public boolean uf() {
        return this.ry.ycx("perf_con_apm_native", Integer.MAX_VALUE) == 1;
    }

    public boolean ufy() {
        return this.ry.ycx("perf_con_is_new_net_thread", 0) == 1;
    }

    public JSONObject uh(String str) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject(this.ry.ycx("core_settings", ""));
            try {
                jSONObject2.put("ad_slot_setting", tru(str).xz);
                return jSONObject2;
            } catch (JSONException e) {
                e = e;
                jSONObject = jSONObject2;
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "b9oekQiPbNOUQ9lanw==", "XOs5tgyubPSFXsNUghaKO1TgApcJ", 1041);
                htf.sya("TTAD.SdkSettings", "getCoreSettingJsonObj", e.getMessage());
                return jSONObject;
            }
        } catch (JSONException e2) {
            e = e2;
        }
    }

    public boolean ui() {
        return this.syc;
    }

    public String ujb() {
        return this.ry.ycx("dual_event_url", (String) null);
    }

    public long ul() {
        return this.ry.ycx("data_time", 0L);
    }

    public int ur() {
        int iYcx = this.ry.ycx("perf_con_webview_cache_count_v3", 0);
        if (iYcx < 0) {
            return 0;
        }
        return iYcx;
    }

    public boolean uu() {
        if (com.bytedance.sdk.component.adexpress.dj.zb.ycx(pmi.ycx())) {
            return this.ry.ycx("support_rtl", false);
        }
        return false;
    }

    public boolean uz() {
        return this.ry.ycx("privacy_debug_unlock", 1) != 0;
    }

    public Set<String> vbt() {
        fby fbyVar = this.ry;
        Set<String> set = Collections.EMPTY_SET;
        Set<String> set2 = (Set) fbyVar.ycx("ads_url_backup", set, lud.zb);
        return (set2 == null || set2.size() == 0) ? set : set2;
    }

    public Set<String> vyl() {
        return (Set) this.ry.ycx("perf_con_drop2rt_skip_label_list", Collections.EMPTY_SET, lud.zb);
    }

    public boolean wie(String str) {
        return tru(str).wwx == 0;
    }

    public boolean wk() {
        return this.ry.ycx("perf_con_adlog_turn_off_retry_ad", 0) == 1;
    }

    public String[] wr() {
        try {
            Set<String> set = this.jc;
            if (set == null || set.size() == 0) {
                JSONArray jSONArray = new JSONArray(this.ry.ycx("gecko_hosts", (String) null));
                if (jSONArray.length() != 0) {
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        this.jc.add(jSONArray.getString(i2));
                    }
                }
                Set<String> setYcx = fby.ycx(this.jc);
                this.jc = setYcx;
                if (setYcx != null) {
                    if (setYcx.size() == 0) {
                    }
                }
                return null;
            }
            return (String[]) this.jc.toArray(new String[0]);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "b9oekQiPbNOUQ9lanw==", "XOs5sga/YsioRcRJnw==", EventTypeExtended.EVENT_TYPE_SDK_ANR_VALUE);
            return null;
        }
    }

    public boolean wwx() {
        return this.ry.ycx("bus_con_url_check", 1) != 0;
    }

    public boolean xf() {
        int iYcx = this.ok.ycx("perf_con_apm", 100);
        if (iYcx == 0) {
            return false;
        }
        return iYcx < 0 || iYcx >= 100 || iYcx > ((int) (Math.random() * 100.0d));
    }

    public int xkz(String str) {
        return tru(String.valueOf(str)).fby;
    }

    public String xym() {
        return this.ry.ycx("dc", "TX");
    }

    public lt xz() {
        return (lt) this.ry.ycx("insert_js_config", lt.ycx, new lud.zb<lt>() { // from class: com.bytedance.sdk.openadsdk.core.settings.ea.5
            @Override // com.bytedance.sdk.openadsdk.core.settings.lud.zb
            /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
            public lt zb(String str) {
                return new lt(str);
            }
        });
    }

    public void ycx(@TTSdkSettings.FETCH_REQUEST_SOURCE final int i2, boolean z) {
        if (com.bytedance.sdk.openadsdk.core.ea.zb.ycx().dj()) {
            return;
        }
        if (!syc.lud() && i2 != 1 && i2 != 2) {
            if (z) {
                this.pmi = true;
                return;
            }
            return;
        }
        try {
            if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.jc.zb().dj())) {
                return;
            }
            if (this.pmi) {
                this.pmi = false;
                if (!z) {
                    z = true;
                }
            }
            long jBh = bh();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jSg = sg();
            long j = jCurrentTimeMillis - jBh;
            if ((z || j >= jSg) && this.xkz.compareAndSet(false, true)) {
                yzp.sya((Runnable) new com.bytedance.sdk.component.fby.zb.sya("setting_req") { // from class: com.bytedance.sdk.openadsdk.core.settings.ea.6
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.openadsdk.core.ea.zb.ycx().ycx(new com.bytedance.sdk.openadsdk.core.ea.dj() { // from class: com.bytedance.sdk.openadsdk.core.settings.ea.6.1
                            @Override // com.bytedance.sdk.openadsdk.core.ea.dj
                            public void ycx(boolean z2) {
                                AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                                if (!z2) {
                                    ea.this.xkz.set(false);
                                } else {
                                    ea eaVar = ea.this;
                                    new jw(eaVar, eaVar.ry, ea.this.ok).run();
                                }
                            }
                        }, i2 == 6);
                    }
                });
                syc.zb().removeCallbacks(this.htf);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "b9oekQiPbNOUQ9lanw==", "Xes5lguObMqPXtJuiBqTLU/6JJsErw==", 1418);
            ApmHelper.reportCustomError("settings request error", "settings", th);
        }
    }

    public String yi() {
        return this.ry.ycx("dyn_draw_engine_url", jw);
    }

    public boolean yzp() {
        return this.ry.sya();
    }

    public int zb(String str) {
        Integer num;
        Map map = (Map) this.ry.ycx("perf_con_applog_rate", null, this.thx);
        if (map == null || (num = (Integer) map.get(str)) == null || num.intValue() < 0 || num.intValue() > 100) {
            return 100;
        }
        return num.intValue();
    }

    public boolean zk() {
        return this.ry.ycx("perf_con_adlog_turn_off_retry_stats", 0) == 1;
    }

    public int zr() {
        return this.ry.ycx("vbtt", 5);
    }

    public Set<String> ok() {
        return vy();
    }

    public int dy(String str) {
        return tru(str).jc;
    }

    public int ea(String str) {
        return tru(str).ea;
    }

    public boolean syc(String str) {
        return xkz(str) != 1;
    }

    public int tn(String str) {
        return tru(str).hf;
    }

    @NonNull
    public zb tru(String str) {
        return sya.ycx(str);
    }

    public boolean dj(String str) {
        return tru(str).bhi;
    }

    public int dv(String str) {
        return tru(str).tru;
    }

    public int htf(String str) {
        return tru(str).htf;
    }

    public int jw(String str) {
        if (str == null) {
            return 1;
        }
        return tru(str).xkz;
    }

    public boolean oty(String str) {
        return tru(str).rmf;
    }

    public boolean thx(String str) {
        return tru(str).thx;
    }

    public int ul(String str) {
        return tru(str).pmi;
    }

    public int xkz() {
        vy();
        return this.dy;
    }

    public int jc() {
        return this.ry.ycx("splash_video_load_strategy", 0);
    }

    public boolean wie() {
        return this.ry.ycx("ad_revenue_enable", true);
    }

    public boolean lt(String str) {
        return tru(str).ul == 1;
    }

    public int wwx(String str) {
        return tru(str).oty;
    }

    public boolean fby(String str) {
        return str == null || tru(str).xkz == 1;
    }

    public int hf() {
        return this.ry.ycx("bus_con_slide_num", 2);
    }

    public int ry() {
        vy();
        return this.wie;
    }

    public boolean pmi() {
        return this.ry.ycx("bus_con_adshow_check_enable", true);
    }

    public boolean av() {
        return this.ry.ycx("landingpage_new_style", -1) == 1;
    }

    public int lud() {
        return this.ry.ycx("max_tpl_cnts", 100);
    }

    public long rmf() {
        return this.ry.ycx("duration", 10000L);
    }

    public static String zb(Context context) {
        SharedPreferences sharedPreferencesSya;
        return (context == null || (sharedPreferencesSya = sya(context)) == null) ? "" : sharedPreferencesSya.getString(lt, "");
    }

    public static ea zb() {
        return ycx.ycx;
    }

    public int zb(int i2) {
        return tru(String.valueOf(i2)).zb;
    }

    @Nullable
    private static SharedPreferences sya(Context context) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(context);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "b9oekQiPbNOUQ9lanw==", "XOs5sQa6aNKMXuRVjQOlLGv8KJMGrmzJg0/Ebo0XpQ==", 504);
            return null;
        }
    }

    public boolean sya(String str) {
        return tru(str).sya == 1;
    }

    public String bhi() {
        return this.ry.ycx("ab_test_param", "");
    }

    public int sya(int i2) {
        return tru(String.valueOf(i2)).jw;
    }

    public String uh() {
        return this.ry.ycx("bus_con_express_host", "https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/");
    }

    public void ycx() {
        try {
            sya.zb();
            this.ry.dj();
            this.ok.dj();
            Context contextYcx = pmi.ycx();
            File file = new File(new File(contextYcx.getDataDir(), "shared_prefs"), "tt_sdk_settings.xml");
            if (file.exists() && file.isFile()) {
                contextYcx.deleteSharedPreferences(file.getName().replace(".xml", ""));
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "b9oekQiPbNOUQ9lanw==", "WOIolBGdZcujS9RViQ==", 453);
        }
    }

    public static int ycx(Context context) {
        if (context != null) {
            try {
                SharedPreferences sharedPreferencesSya = sya(context);
                if (sharedPreferencesSya != null) {
                    int i2 = sharedPreferencesSya.getInt("IABTCF_gdprApplies", Integer.MIN_VALUE);
                    if (i2 != Integer.MIN_VALUE) {
                        return i2;
                    }
                    return (sharedPreferencesSya.getInt("IABTCF_CmpSdkID", Integer.MIN_VALUE) == Integer.MIN_VALUE && sharedPreferencesSya.getInt("IABTCF_CmpSdkVersion", Integer.MIN_VALUE) == Integer.MIN_VALUE) ? -2 : -1;
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V/SiBF7VnwJM=", "b9oekQiPbNOUQ9lanw==", "XOs5sieMW+aQWttUiQI=", 483);
            }
        }
        return -2;
    }

    public void ycx(JSONObject jSONObject, lud.ycx ycxVar) {
        if (jSONObject == null || !jSONObject.has("dyn_draw_engine_url")) {
            return;
        }
        fby fbyVar = this.ry;
        String str = jw;
        String strYcx = fbyVar.ycx("dyn_draw_engine_url", str);
        final String strOptString = jSONObject.optString("dyn_draw_engine_url", str);
        if (!TextUtils.isEmpty(strYcx) && !TextUtils.isEmpty(strOptString) && !strOptString.equals(strYcx)) {
            syc.zb().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.settings.ea.4
                @Override // java.lang.Runnable
                public void run() {
                    if (TextUtils.equals(ea.this.ry.ycx("dyn_draw_engine_url", ea.jw), strOptString)) {
                        com.bytedance.sdk.component.adexpress.ycx.zb.lud.zb().sya();
                    }
                }
            }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
        ycxVar.ycx("dyn_draw_engine_url", strOptString);
    }

    public int ycx(String str) {
        if (str == null) {
            return 0;
        }
        return pmi.dj().tru(str).uh;
    }

    public int ycx(int i2) {
        return tru(String.valueOf(i2)).aeu;
    }

    public void ycx(long j) {
        this.ry.zb().ycx("last_req_time", j).ycx();
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.jw.ycx
    public void ycx(boolean z) {
        Set<String> setVbt;
        this.xkz.set(false);
        aq();
        if (z) {
            HashMap map = new HashMap();
            Set<String> setQt = qt();
            if (setQt != null && !setQt.isEmpty()) {
                map.put(PglSSConfig.CUSTOMINFO_KEY_ALLOWED_FIELDS, setQt);
            }
            String strPmi = oby.pmi();
            if (!TextUtils.isEmpty(strPmi)) {
                map.put(PglSSConfig.CUSTOMINFO_KEY_TRANSFER_HOST, strPmi);
            }
            if (com.bytedance.sdk.openadsdk.utils.zb.zb() && (setVbt = zb().vbt()) != null && !setVbt.isEmpty()) {
                map.put(PglSSConfig.CUSTOMINFO_KEY_ADS_URL_BACKUP, setVbt);
            } else {
                map.put(PglSSConfig.CUSTOMINFO_KEY_ADS_URL_BACKUP, new HashSet());
            }
            map.put(PglSSConfig.CUSTOMINFO_KEY_TARGET_IDC, pg());
            com.bytedance.sdk.openadsdk.core.ok.sya.ycx(map);
        }
    }

    public static void ycx(jc.ycx ycxVar) {
        ConcurrentLinkedQueue<jc.ycx> concurrentLinkedQueue = uh;
        if (concurrentLinkedQueue.contains(ycxVar)) {
            return;
        }
        concurrentLinkedQueue.add(ycxVar);
    }
}
