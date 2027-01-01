package com.bytedance.sdk.openadsdk.wwx;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ij6;
import defpackage.js1;
import io.bidmachine.protobuf.EventTypeExtended;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.apache.http.HttpHost;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class fby {
    private long aeu;
    private String ag;
    private ycx aq;
    private long av;
    private String bah;
    private int bba;
    private int bh;
    private int bhi;
    private Context bjp;
    private int ci;
    private String cu;
    private String dc;
    private String dfk;
    public final String dj;
    private int dqs;
    private int duz;
    private boolean dv;
    private int dw;
    private long dwi;
    private boolean dy;
    private Runnable ea;
    private final Handler fby;
    private int ff;
    private boolean gi;
    private JSONObject giw;
    private long hf;
    private boolean hfd;
    private int hpv;
    private String htf;
    private ViewTreeObserver.OnGlobalLayoutListener hti;

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private String f5if;
    private long ifb;
    private int iq;
    private Runnable jc;

    /* JADX INFO: renamed from: jp, reason: collision with root package name */
    private String f736jp;
    private Runnable jw;
    private long kgy;
    private int kh;
    private String ko;
    private JSONObject kt;
    private int liq;
    private final String lt;
    public final String lud;
    private boolean lv;
    private int mp;
    private int mue;
    private float nc;
    private String nji;
    private boolean nq;
    private sya nzi;
    private String oby;
    private final Handler ok;
    private String oty;
    private float pg;
    private volatile boolean pk;
    private volatile boolean pks;
    private boolean pmi;
    private String py;
    private boolean pyn;
    private String qn;
    private String qt;
    private boolean rl;
    private long rmf;
    private long rmy;
    private String row;
    private boolean rt;
    private Runnable ry;
    private String rzo;
    private int sg;
    private boolean sjd;
    private boolean skm;
    private int sp;
    private boolean spv;
    public final String sya;
    private zb syc;
    private String sz;
    private JSONObject te;
    private String thx;
    private boolean tn;
    private int tpg;
    private long tru;
    private lt tx;
    private int uf;
    private com.bytedance.sdk.openadsdk.wwx.ycx ufy;
    private Set<String> uh;
    private int ui;
    private JSONObject ujb;
    private final String ul;
    private long ur;

    @Nullable
    private WebView uu;
    private String uz;
    private float vbt;
    private int vy;
    private Map<String, String> vyl;
    private boolean wie;
    private int wk;
    private long wr;
    private boolean wwx;
    private WeakReference<View> xf;
    private boolean xh;
    private Runnable xkz;
    private int xym;
    private long xz;
    public final String ycx;
    private int yi;
    private boolean yl;
    private int yw;
    private int yyc;
    private long yzp;
    public final String zb;
    private int zk;
    private List<JSONObject> znc;
    private int zr;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum ycx {
        LAND_PAGE,
        FEED,
        OTHER,
        FEED_AWEME
    }

    private fby(Context context, WebView webView, sya syaVar, com.bytedance.sdk.openadsdk.wwx.ycx ycxVar, ycx ycxVar2) {
        this.lt = "playable_stuck_check_ping";
        this.ul = "playable_apply_media_permission_callback";
        this.fby = new Handler(Looper.getMainLooper());
        this.ok = new Handler(Looper.getMainLooper());
        this.dy = true;
        this.wie = true;
        this.pmi = true;
        this.ycx = "PL_sdk_playable_global_viewable";
        this.zb = "PL_sdk_page_screen_blank";
        this.sya = "PL_sdk_playable_destroy_analyze_summary";
        this.dj = "PL_sdk_playable_hardware_dialog_cancel";
        this.lud = "PL_sdk_playable_hardware_dialog_setting";
        this.uh = new HashSet(Arrays.asList("adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"));
        this.htf = null;
        this.thx = "embeded_ad";
        this.wwx = true;
        this.tn = true;
        this.dv = false;
        this.oty = "";
        this.hf = 10L;
        this.tru = 10L;
        this.bhi = Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE;
        this.av = 0L;
        this.rmf = 0L;
        this.aeu = -1L;
        this.xz = -1L;
        this.rmy = -1L;
        this.kgy = -1L;
        this.ifb = -1L;
        this.yzp = -1L;
        this.dwi = -1L;
        this.oby = "";
        this.nji = "";
        this.dc = "";
        this.sz = "";
        this.yi = 0;
        this.xym = 0;
        this.rl = false;
        this.zr = 0;
        this.bba = -1;
        this.mp = 0;
        this.uf = 0;
        this.duz = 0;
        this.uz = null;
        this.lv = false;
        this.ui = 0;
        this.hpv = 0;
        this.iq = 0;
        this.dqs = 0;
        this.ur = 0L;
        this.wr = 0L;
        this.sg = -2;
        this.bh = 0;
        this.wk = 0;
        this.zk = 0;
        this.ujb = new JSONObject();
        this.vyl = new HashMap();
        this.kt = new JSONObject();
        this.qt = "";
        this.nc = 0.0f;
        this.vbt = 0.0f;
        this.hfd = false;
        this.xh = false;
        this.yl = false;
        this.znc = new ArrayList();
        this.sjd = true;
        this.pks = true;
        this.pk = true;
        this.hti = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.wwx.fby.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                try {
                    View view = (View) fby.this.xf.get();
                    if (view == null) {
                        return;
                    }
                    fby.this.zb(view);
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR/keQ==", "VOAKmQy+aMusS85SmQU=", 280);
                    ul.ycx("PlayablePlugin", "onSizeChanged error", th);
                }
            }
        };
        this.dw = -1;
        this.sg = 0;
        this.aq = ycxVar2;
        this.uu = webView;
        jw.ycx(webView);
        ycx(webView);
        ycx(context, syaVar, ycxVar);
    }

    private void dc() {
        String str;
        if (this.kt == null || (str = this.row) == null || str.contains("/cid_")) {
            return;
        }
        String strOptString = this.kt.optString(BidResponsedEx.KEY_CID);
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        String host = Uri.parse(this.row).getHost();
        if (TextUtils.isEmpty(host)) {
            this.row = ij6.q(new StringBuilder(), this.row, "/cid_", strOptString);
        } else {
            this.row = this.row.replace(host, js1.i(host, "/cid_", strOptString));
        }
    }

    private void lud(String str, JSONObject jSONObject) {
        try {
            int i2 = this.sg;
            if (i2 == 0) {
                if (this.aq != ycx.LAND_PAGE && !ok(this.row)) {
                    dc();
                }
                jSONObject.put("playable_url", this.row);
            } else if (i2 == 3 || i2 == 4) {
                jSONObject.put("playable_url", dj(this.f5if, this.ko));
            } else if (i2 == 1 || i2 == 2) {
                jSONObject.put("playable_url", sya(this.bah, this.rzo));
            }
            jSONObject.put("playable_render_type", this.sg);
            if (this.ufy != null) {
                if (this.sg == 0 && (this.aq != ycx.LAND_PAGE || ok(this.row))) {
                    this.ufy.ycx(jSONObject);
                } else if (this.sg != 0) {
                    this.ufy.ycx(jSONObject);
                }
            }
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "Ses9mhGoQ/Szbvx4mhSuPA==", 2328);
        }
    }

    private void nji() {
        this.syc = new zb(this, this.bhi);
        this.jw = new Runnable() { // from class: com.bytedance.sdk.openadsdk.wwx.fby.5
            @Override // java.lang.Runnable
            public void run() {
                if (fby.this.wwx) {
                    fby.this.wwx = false;
                    fby.this.fby.removeCallbacks(fby.this.jc);
                    fby.this.ycx(2, "ContainerLoadTimeOut");
                }
            }
        };
        this.jc = new Runnable() { // from class: com.bytedance.sdk.openadsdk.wwx.fby.6
            @Override // java.lang.Runnable
            public void run() {
                if (fby.this.wwx) {
                    fby.this.wwx = false;
                    fby.this.pks = false;
                    fby.this.fby.removeCallbacks(fby.this.jw);
                    fby.this.ycx(3, "JSSDKLoadTimeOut");
                }
            }
        };
        this.ry = new Runnable() { // from class: com.bytedance.sdk.openadsdk.wwx.fby.7
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                if (fby.this.uu != null) {
                    fby.this.uu.evaluateJavascript("javascript:typeof playable_callJS === 'function' && playable_callJS()", new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.wwx.fby.7.1
                        @Override // android.webkit.ValueCallback
                        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
                        public void onReceiveValue(String str) {
                            if (fby.this.syc != null) {
                                fby.this.syc.ycx(System.currentTimeMillis());
                            }
                        }
                    });
                }
                if (fby.this.ok != null) {
                    fby.this.ok.postDelayed(this, 500L);
                }
            }
        };
        this.xkz = new Runnable() { // from class: com.bytedance.sdk.openadsdk.wwx.fby.8
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                fby.this.ycx("playable_stuck_check_ping", new JSONObject());
                if (fby.this.ok != null) {
                    fby.this.ok.postDelayed(this, 500L);
                }
            }
        };
        this.ea = new Runnable() { // from class: com.bytedance.sdk.openadsdk.wwx.fby.9
            @Override // java.lang.Runnable
            public void run() {
                long j = fby.this.wr;
                fby fbyVar = fby.this;
                if (j <= 0) {
                    fbyVar.zb(1, "Clicking on the hot zone causes the program to freeze.");
                    return;
                }
                long j2 = fbyVar.wr - fby.this.ur;
                long j3 = fby.this.bhi;
                fby fbyVar2 = fby.this;
                if (j2 > j3) {
                    fbyVar2.zb(1, "Clicking on the hot zone causes the program to freeze.");
                    return;
                }
                fbyVar2.xz();
                fby.this.ur = 0L;
                fby.this.wr = 0L;
            }
        };
    }

    private void sz() {
        Runnable runnable;
        Runnable runnable2;
        this.syc.ycx(System.currentTimeMillis());
        Handler handler = this.ok;
        if (handler != null) {
            int i2 = this.sg;
            if (i2 == 0 && (runnable2 = this.ry) != null) {
                handler.post(runnable2);
            } else if ((i2 == 1 || i2 == 2) && (runnable = this.xkz) != null) {
                handler.post(runnable);
            }
            this.syc.ycx(500);
        }
    }

    public void aeu() {
        this.pk = false;
        this.fby.removeCallbacks(this.jc);
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.rmy > 0) {
                jSONObject.put("playable_jssdk_load_success_duration", System.currentTimeMillis() - this.rmy);
            } else {
                jSONObject.put("playable_jssdk_load_success_duration", 0L);
            }
            sya("PL_sdk_jssdk_load_success", jSONObject);
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "Uf0BmgK4T86OQ8RV", 2163);
        }
    }

    public void av() {
        zb zbVar;
        this.wr = System.currentTimeMillis();
        int i2 = this.sg;
        if ((i2 == 1 || i2 == 2) && (zbVar = this.syc) != null) {
            zbVar.ycx(System.currentTimeMillis());
        }
    }

    public void bhi() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.ifb > 0) {
                jSONObject.put("playable_material_first_frame_show_duration", System.currentTimeMillis() - this.ifb);
            } else {
                jSONObject.put("playable_material_first_frame_show_duration", 0L);
            }
            if (this.rmy > 0) {
                jSONObject.put("playable_material_first_frame_load_duration", System.currentTimeMillis() - this.rmy);
            } else {
                jSONObject.put("playable_material_first_frame_load_duration", 0L);
            }
            sya("PL_sdk_material_first_frame_show", jSONObject);
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "Xec/hheae8aNT+RVgwY=", 1755);
        }
    }

    public fby dj(boolean z) {
        this.nq = z;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("send_click", this.nq);
            ycx("change_playable_click", jSONObject);
            return this;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "SOs5pQ+9cMaCRtJ+gBijIw==", 892);
            ul.ycx("PlayablePlugin", "setPlayableClick error", th);
            return this;
        }
    }

    public void dv() {
        this.bba = 2;
    }

    public String dwi() {
        return "function playable_callJS(){return \"Android call the JS method is callJS\";}";
    }

    public String dy() {
        com.bytedance.sdk.openadsdk.wwx.ycx ycxVar;
        if (TextUtils.isEmpty(this.dc) && (ycxVar = this.ufy) != null) {
            this.dc = ycxVar.ycx().toString();
        }
        return this.dc;
    }

    public void ea(String str) {
        this.fby.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.wwx.fby.3
            @Override // java.lang.Runnable
            public void run() {
                fby.ry(fby.this);
            }
        });
    }

    public void fby(String str) {
        this.bh = 1;
        JSONObject jSONObject = new JSONObject();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.rmy = jCurrentTimeMillis;
            long j = this.xz;
            jSONObject.put("playable_page_show_duration", j != -1 ? jCurrentTimeMillis - j : 0L);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "Ses9mhGoXNWMZthciCK0KUn6", 1948);
            ul.ycx("PlayablePlugin", "reportUrlLoadStart error", th);
        }
        sya("PL_sdk_html_load_start", jSONObject);
        this.pks = true;
        this.pk = true;
        if (this.sjd) {
            rmf();
            this.pks = false;
            this.pk = false;
        }
        if (this.wie) {
            try {
                StringBuffer stringBuffer = new StringBuffer();
                StringBuffer stringBuffer2 = new StringBuffer();
                StringBuffer stringBuffer3 = new StringBuffer();
                if (lud.ycx(this.bjp, lud.ok)) {
                    stringBuffer.append("Microphone_");
                    stringBuffer2.append("1");
                    if (lud.zb(this.bjp, "android.permission.RECORD_AUDIO")) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                    }
                } else {
                    stringBuffer2.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                    stringBuffer3.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                }
                if (lud.ycx(this.bjp, lud.ea)) {
                    stringBuffer.append("Magetometer_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                    stringBuffer3.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                }
                if (lud.ycx(this.bjp, lud.jc)) {
                    stringBuffer.append("Accelerometer_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                    stringBuffer3.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                }
                if (lud.ycx(this.bjp, lud.jw)) {
                    stringBuffer.append("Gyro_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                    stringBuffer3.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                }
                if (lud.ycx(this.bjp, lud.fby)) {
                    stringBuffer.append("Camera_");
                    stringBuffer2.append("1");
                    if (lud.zb(this.bjp, "android.permission.CAMERA")) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                    }
                } else {
                    stringBuffer2.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                    stringBuffer3.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                }
                if (lud.ycx(this.bjp, lud.ul)) {
                    stringBuffer.append("Photo");
                    stringBuffer2.append("1");
                    if (lud.ycx(this.bjp)) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                    }
                } else {
                    stringBuffer2.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                    stringBuffer3.append(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("playable_available_hardware_name", stringBuffer.toString());
                jSONObject2.put("playable_available_hardware_code", stringBuffer2.toString());
                jSONObject2.put("playable_available_hardware_auth_code", stringBuffer3.toString());
                sya("PL_sdk_hardware_detect", jSONObject2);
                this.wie = false;
            } catch (Throwable th2) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "Ses9mhGoXNWMZthciCK0KUn6", 2033);
                ul.ycx("PlayablePlugin", "Hardware detect error", th2);
            }
        }
    }

    public void hf() {
        if (this.ufy != null) {
            ycx ycxVar = ycx.LAND_PAGE;
        }
    }

    public JSONObject htf() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("devicePixelRatio", this.pg);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(TJAdUnitConstants.String.WIDTH, this.ci);
            jSONObject2.put(TJAdUnitConstants.String.HEIGHT, this.sp);
            jSONObject.put("screen", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("x", this.liq);
            jSONObject3.put("y", this.tpg);
            jSONObject3.put(TJAdUnitConstants.String.WIDTH, this.vy);
            jSONObject3.put(TJAdUnitConstants.String.HEIGHT, this.yw);
            jSONObject.put("webview", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("x", this.yyc);
            jSONObject4.put("y", this.ff);
            jSONObject4.put(TJAdUnitConstants.String.WIDTH, this.mue);
            jSONObject4.put(TJAdUnitConstants.String.HEIGHT, this.kh);
            jSONObject.put(TJAdUnitConstants.String.VISIBLE, jSONObject4);
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "XOs5owq5ftePWMM=", 1571);
            ul.ycx("PlayablePlugin", "getViewport error", th);
            return jSONObject;
        }
    }

    public void ifb() {
        if (this.yl) {
            return;
        }
        this.yl = true;
        this.rmf = 0L;
        this.wie = true;
        kgy();
        try {
            View view = this.xf.get();
            if (view != null) {
                view.getViewTreeObserver().removeOnGlobalLayoutListener(this.hti);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "WOIolBE=", 2637);
        }
        try {
            this.tx.zb();
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "WOIolBE=", 2642);
        }
        try {
            zb zbVar = this.syc;
            if (zbVar != null) {
                zbVar.ycx();
                this.syc = null;
            }
            Handler handler = this.ok;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Throwable th3) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "WOIolBE=", 2652);
            th3.toString();
        }
        try {
            if (!TextUtils.isEmpty(this.row)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("playable_all_times", this.yi);
                jSONObject.put("playable_hit_times", this.xym);
                int i2 = this.yi;
                if (i2 > 0) {
                    jSONObject.put("playable_hit_ratio", ((double) this.xym) / (((double) i2) * 1.0d));
                } else {
                    jSONObject.put("playable_hit_ratio", 0);
                }
                sya("PL_sdk_preload_times", jSONObject);
            }
        } catch (Throwable th4) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th4, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "WOIolBE=", 2669);
        }
        try {
            if (!TextUtils.isEmpty(this.row)) {
                if (this.aeu != -1) {
                    this.av += System.currentTimeMillis() - this.aeu;
                    this.aeu = -1L;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("playable_user_play_duration", this.av);
                sya("PL_sdk_user_play_duration", jSONObject2);
            }
        } catch (Throwable th5) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th5, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "WOIolBE=", 2686);
        }
        this.pks = false;
        this.pk = false;
        this.fby.removeCallbacks(this.jw);
        this.fby.removeCallbacks(this.jc);
        this.fby.removeCallbacksAndMessages(null);
    }

    public JSONObject jc() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("send_click", this.nq);
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "XOs5pQ+9cMaCRtJ+gBijI2j6LIEWrw==", EventTypeExtended.EVENT_TYPE_EXTENDED_AD_UNIT_FINISHED_VALUE);
            ul.ycx("PlayablePlugin", "getPlayableClickStatus error", th);
            return new JSONObject();
        }
    }

    public void jw(String str) {
        WebView webView;
        boolean z = this.bh == -1;
        this.bh = 2;
        if (!z) {
            this.f736jp = str;
            JSONObject jSONObject = new JSONObject();
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.kgy = jCurrentTimeMillis;
                long j = this.rmy;
                jSONObject.put("playable_html_load_start_duration", j != -1 ? jCurrentTimeMillis - j : 0L);
                jSONObject.put("playable_has_show", yzp());
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "Ses9mhGoXNWMZthciDepJlL9JQ==", 2070);
                ul.ycx("PlayablePlugin", "reportUrlLoadFinish error", th);
            }
            sya("PL_sdk_html_load_finish", jSONObject);
        }
        this.pks = false;
        this.fby.removeCallbacks(this.jw);
        try {
            if (this.sg == 0) {
                if (this.dy && (webView = this.uu) != null) {
                    this.dy = false;
                    webView.evaluateJavascript(dwi(), new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.wwx.fby.11
                        @Override // android.webkit.ValueCallback
                        public /* bridge */ /* synthetic */ void onReceiveValue(String str2) {
                        }
                    });
                }
                xz();
            }
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "Ses9mhGoXNWMZthciDepJlL9JQ==", 2091);
            ul.ycx("PlayablePlugin", "crashMonitor error", th2);
        }
    }

    public void kgy() {
        this.wk = 0;
        this.zk = 0;
        this.pg = 0.0f;
        this.ci = 0;
        this.sp = 0;
        this.tpg = 0;
        this.liq = 0;
        this.vy = 0;
        this.yw = 0;
        this.ff = 0;
        this.yyc = 0;
        this.mue = 0;
        this.kh = 0;
    }

    public void lt(JSONObject jSONObject) {
        zb(2, jSONObject != null ? jSONObject.optString("error_msg", "The material directly invokes the exception pocket mask on the client") : "The material directly invokes the exception pocket mask on the client");
    }

    public int oby() {
        return this.dw;
    }

    public JSONObject ok() {
        try {
            boolean zYcx = lud.ycx(this.bjp, "android.permission.RECORD_AUDIO");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", zYcx);
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "XOs5pwa/ZtWEa8JZhR6QLUnjJIYQtWbJ", 936);
            ul.ycx("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    public void oty() {
        this.lv = true;
    }

    public JSONObject pmi() {
        if (this.ujb.isNull(TJAdUnitConstants.String.WIDTH)) {
            View view = this.xf.get();
            if (view == null) {
                return this.ujb;
            }
            zb(view);
        }
        return this.ujb;
    }

    public void rmf() {
        int i2;
        int i3 = this.sg;
        if (i3 == 0 || i3 == 1 || i3 == 2) {
            if (this.pks) {
                this.fby.postDelayed(this.jw, this.hf * 1000);
            }
            if ((this.pk && ok(this.row)) || (i2 = this.sg) == 1 || i2 == 2) {
                this.fby.postDelayed(this.jc, this.tru * 1000);
            }
        }
    }

    public void rmy() {
        try {
            zb zbVar = this.syc;
            if (zbVar != null) {
                zbVar.ycx();
            }
            Handler handler = this.ok;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "SPoihSCuaNSIad9Yjxo=", 2525);
            th.toString();
        }
    }

    public JSONObject ry() {
        try {
            boolean zYcx = lud.ycx(this.bjp, "android.permission.CAMERA");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", zYcx);
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "XOs5tgKxbNWBetJPgRizO1LhIw==", 949);
            ul.ycx("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void sya(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (!this.rl && this.xym > 0) {
                this.rl = true;
            }
            if ("PL_sdk_html_load_start".equals(str) || "PL_sdk_html_load_finish".equals(str) || "PL_sdk_html_load_error".equals(str)) {
                jSONObject.put("usecache", this.gi ? 1 : 0);
            }
            jSONObject.put("playable_event", str);
            jSONObject.put("playable_ts", System.currentTimeMillis());
            jSONObject.put("playable_viewable", this.skm);
            jSONObject.put("playable_session_id", this.htf);
            int i2 = this.sg;
            if (i2 == 0) {
                if (this.aq != ycx.LAND_PAGE && !ok(this.row)) {
                    dc();
                }
                jSONObject.put("playable_url", this.row);
            } else if (i2 == 3 || i2 == 4) {
                jSONObject.put("playable_url", dj(this.f5if, this.ko));
            } else if (i2 == 1 || i2 == 2) {
                jSONObject.put("playable_url", sya(this.bah, this.rzo));
            }
            jSONObject.put("playable_full_url", this.qt);
            jSONObject.put("playable_replay_count", this.zr);
            jSONObject.put("playable_is_prerender", this.spv);
            jSONObject.put("playable_is_preload", this.rl);
            jSONObject.put("playable_render_type", this.sg);
            jSONObject.put("playable_scenes_type", this.aq.ordinal());
            String str2 = "";
            jSONObject.put("playable_gecko_key", TextUtils.isEmpty(this.bah) ? "" : this.bah);
            if (!TextUtils.isEmpty(this.rzo)) {
                str2 = this.rzo;
            }
            jSONObject.put("playable_gecko_channel", str2);
            jSONObject.put("playable_sdk_version", "6.6.0");
            jSONObject.put("playable_minigamelite_id", this.f5if);
            jSONObject.put("playable_minigamelite_schema", this.ko);
            jSONObject.put("playable_is_debug", this.xh);
            jSONObject.put("playable_retry_count", this.mp);
            jSONObject.put("playable_enter_from", this.uf);
            jSONObject.put("playable_sequence", this.duz);
            jSONObject.put("playable_current_section", this.uz);
            jSONObject.put("is_playable_finish", this.lv);
            jSONObject.put("playable_card_session", this.oby);
            jSONObject.put("playable_video_session", this.nji);
            jSONObject.put("playable_network_type", dy());
            jSONObject.put("playable_lynx_version", this.oty);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("adExtraData", jSONObject);
            jSONObject2.put("tag", this.thx);
            jSONObject2.put("nt", 4);
            jSONObject2.put("category", "umeng");
            jSONObject2.put("is_ad_event", "1");
            jSONObject2.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_REFER, "playable");
            jSONObject2.put("value", this.kt.opt(BidResponsedEx.KEY_CID));
            jSONObject2.put("log_extra", this.kt.opt("log_extra"));
            int i3 = this.sg;
            if (i3 != -1 && i3 != -2) {
                if (this.ufy != null) {
                    List<JSONObject> list = this.znc;
                    if (list != null && !list.isEmpty()) {
                        Iterator<JSONObject> it = this.znc.iterator();
                        while (it.hasNext()) {
                            JSONObject jSONObjectOptJSONObject = it.next().optJSONObject("adExtraData");
                            if (jSONObjectOptJSONObject != null) {
                                jSONObjectOptJSONObject.put("playable_render_type", this.sg);
                                jSONObjectOptJSONObject.put("playable_url", this.row);
                            }
                            this.ufy.ycx(jSONObjectOptJSONObject);
                        }
                        this.znc.clear();
                    }
                    if (this.sg == 0 && (this.aq != ycx.LAND_PAGE || ok(this.row))) {
                        this.ufy.ycx(jSONObject);
                        return;
                    } else {
                        if (this.sg != 0) {
                            this.ufy.ycx(jSONObject);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (this.znc == null) {
                this.znc = new ArrayList();
            }
            this.znc.add(jSONObject2);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "Ses9mhGoTNGFRMM=", 2441);
            ul.ycx("PlayablePlugin", "reportEvent error", th);
        }
    }

    public JSONObject syc() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scene_type", this.aq.ordinal());
            jSONObject.put("safe_area_top_height", this.nc);
            jSONObject.put("safe_area_bottom_height", this.vbt);
            jSONObject.put("playable_enter_from", this.uf);
            jSONObject.put("playable_retry_count", this.mp);
            jSONObject.put("playable_card_session", this.oby);
            jSONObject.put("playable_video_session", this.nji);
            jSONObject.put("playable_network_type", dy());
            jSONObject.put("aweme_id", this.sz);
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "S+IsjAK+ZcKpRNFS", 1027);
            ul.ycx("PlayablePlugin", "playableInfo error", th);
            return new JSONObject();
        }
    }

    public void thx() {
        com.bytedance.sdk.openadsdk.wwx.ycx ycxVar = this.ufy;
        if (ycxVar != null) {
            ycxVar.zb();
        }
    }

    public void tn() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.ifb > 0) {
                jSONObject.put("playable_material_interactable_duration", System.currentTimeMillis() - this.ifb);
            } else {
                jSONObject.put("playable_material_interactable_duration", 0L);
            }
            if (this.rmy > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.rmy;
                this.dwi = jCurrentTimeMillis;
                jSONObject.put("playable_material_interactable_load_duration", jCurrentTimeMillis);
            } else {
                jSONObject.put("playable_material_interactable_load_duration", 0L);
            }
            sya("PL_sdk_material_interactable", jSONObject);
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "V+EskS69YMmzSdJTiQ==", 1623);
        }
    }

    public void tru() {
        if (this.ufy != null) {
            ycx ycxVar = ycx.LAND_PAGE;
        }
    }

    public JSONObject uh() {
        return this.kt;
    }

    public fby ul(String str) {
        int iIndexOf;
        String strDecode;
        this.qt = str;
        try {
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            if (HttpHost.DEFAULT_SCHEME_NAME.equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                zb(0);
                if (str != null && (iIndexOf = str.indexOf("?")) != -1) {
                    str = str.substring(0, iIndexOf);
                }
            } else {
                String host = uri.getHost();
                if ("webview".equalsIgnoreCase(host) || (host != null && host.contains("webview"))) {
                    zb(0);
                    String queryParameter = uri.getQueryParameter("url");
                    if (!TextUtils.isEmpty(queryParameter) && (strDecode = Uri.decode(queryParameter)) != null) {
                        int iIndexOf2 = strDecode.indexOf("?");
                        str = iIndexOf2 != -1 ? strDecode.substring(0, iIndexOf2) : strDecode;
                    }
                } else if ("lynxview".equalsIgnoreCase(host) || (host != null && host.contains("lynxview"))) {
                    if (this.sg == -1) {
                        zb(2);
                    } else {
                        zb(1);
                    }
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "SOs5oBGw", 1320);
        }
        this.row = str;
        return this;
    }

    public com.bytedance.sdk.openadsdk.wwx.ycx wie() {
        return this.ufy;
    }

    public void wwx() {
        com.bytedance.sdk.openadsdk.wwx.ycx ycxVar = this.ufy;
        if (ycxVar != null) {
            ycxVar.sya();
        }
    }

    public JSONObject xkz() {
        boolean zYcx;
        boolean zYcx2;
        try {
            int i2 = Build.VERSION.SDK_INT;
            Context context = this.bjp;
            boolean z = true;
            if (i2 >= 33) {
                zYcx2 = lud.ycx(context, "android.permission.READ_MEDIA_IMAGES");
                zYcx = true;
            } else {
                boolean zYcx3 = lud.ycx(context, "android.permission.READ_EXTERNAL_STORAGE");
                zYcx = lud.ycx(this.bjp, "android.permission.WRITE_EXTERNAL_STORAGE");
                zYcx2 = zYcx3;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isHasRead", zYcx2);
            jSONObject.put("isHasWrite", zYcx);
            if (!zYcx2 || !zYcx) {
                z = false;
            }
            jSONObject.put("result", z);
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "XOs5sBuobNWOS9tumB6yKVzr", 971);
            ul.ycx("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    public void xz() {
        if (this.tn) {
            this.yzp = System.currentTimeMillis();
            ycx ycxVar = this.aq;
            ycx ycxVar2 = ycx.FEED_AWEME;
            boolean z = this.skm;
            if (ycxVar == ycxVar2) {
                if (z && this.bh == 3) {
                    zb zbVar = this.syc;
                    if (zbVar != null && zbVar.zb()) {
                        sz();
                        return;
                    } else {
                        if (this.syc == null) {
                            this.syc = new zb(this, this.bhi);
                            sz();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (z && this.bh == 2) {
                zb zbVar2 = this.syc;
                if (zbVar2 != null && zbVar2.zb()) {
                    sz();
                } else if (this.syc == null) {
                    this.syc = new zb(this, this.bhi);
                    sz();
                }
            }
        }
    }

    public void ycx(boolean z, String str, int i2) {
        if (z) {
            this.bh = -1;
            this.f736jp = str;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("playable_code", i2);
                jSONObject.put("playable_msg", "url load error");
                jSONObject.put("playable_fail_url", str);
                jSONObject.put("playable_has_show", yzp());
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "VOAakAGObMSFQ8FYiDm0PEvLP4cMrg==", 2781);
                ul.ycx("PlayablePlugin", "onWebReceivedHttpError error", th);
            }
            sya("PL_sdk_html_load_error", jSONObject);
            if (this.wwx) {
                this.wwx = false;
                this.pks = false;
                this.pk = false;
                this.fby.removeCallbacks(this.jw);
                this.fby.removeCallbacks(this.jc);
                ycx(1, "ContainerLoadFail");
            }
        }
    }

    public int yzp() {
        return (this.xz == -1 || !this.skm) ? 1 : 2;
    }

    public void zb(int i2, String str) {
        this.bba = i2;
        if (this.giw == null) {
            this.giw = new JSONObject();
        }
        try {
            this.giw.put("playable_stuck_type", i2);
            this.giw.put("playable_stuck_reason", str);
            if (this.yzp > 0) {
                this.giw.put("playable_stuck_duration", System.currentTimeMillis() - this.yzp);
            } else {
                this.giw.put("playable_stuck_duration", 0L);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "Ses9mhGoWcaHT+RJmRKr", 2233);
        }
        sya("PL_sdk_page_stuck", this.giw);
        rmy();
        if (this.ufy == null || i2 != 2) {
            return;
        }
        this.giw = new JSONObject();
    }

    public Set<String> ea() {
        return this.tx.ycx();
    }

    public String lt() {
        return this.dfk;
    }

    public fby lt(String str) {
        this.thx = str;
        return this;
    }

    public void lt(boolean z) {
        this.gi = z;
    }

    public void jc(String str) {
        this.fby.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.wwx.fby.2
            @Override // java.lang.Runnable
            public void run() {
                fby.ok(fby.this);
            }
        });
    }

    public String dj() {
        return this.py;
    }

    public fby dj(String str) {
        this.dfk = str;
        return this;
    }

    public void dj(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.uz = jSONObject.optString("section");
        }
    }

    private String dj(String str, String str2) {
        String str3 = String.format("rubeex://playable-minigamelite?id=%1s&schema=%2s", str, Uri.encode(str2));
        this.row = str3;
        return str3;
    }

    private boolean ok(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("/union-fe/playable/") || str.contains("/union-fe-sg/playable/") || str.contains("/union-fe-i18n/playable/");
    }

    public static /* synthetic */ int ry(fby fbyVar) {
        int i2 = fbyVar.xym;
        fbyVar.xym = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int ok(fby fbyVar) {
        int i2 = fbyVar.yi;
        fbyVar.yi = i2 + 1;
        return i2;
    }

    public JSONObject dj(String str, JSONObject jSONObject) {
        System.currentTimeMillis();
        if (ul.ycx() && jSONObject != null) {
            jSONObject.toString();
        }
        JSONObject jSONObjectYcx = this.tx.ycx(str, jSONObject);
        if (ul.ycx()) {
            System.currentTimeMillis();
            if (jSONObjectYcx != null) {
                jSONObjectYcx.toString();
            }
        }
        return jSONObjectYcx;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb(View view) {
        if (view == null) {
            return;
        }
        try {
            if (this.wk == view.getWidth() && this.zk == view.getHeight()) {
                return;
            }
            this.wk = view.getWidth();
            this.zk = view.getHeight();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TJAdUnitConstants.String.WIDTH, this.wk);
            jSONObject.put(TJAdUnitConstants.String.HEIGHT, this.zk);
            ycx("resize", jSONObject);
            this.ujb = jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "Ses+kBeKYMKXbtZJjTuzJ1XMNKMKuX4=", 596);
            ul.ycx("PlayablePlugin", "resetViewDataJsonByView error", th);
        }
    }

    private void ycx(Context context, sya syaVar, com.bytedance.sdk.openadsdk.wwx.ycx ycxVar) {
        this.htf = UUID.randomUUID().toString();
        this.bjp = context;
        this.ufy = ycxVar;
        this.nzi = syaVar;
        jc.ycx(ycxVar);
        this.tx = new lt(this);
        nji();
        if (this.uu == null) {
            this.dw = 4;
            this.fby.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.wwx.fby.4
                @Override // java.lang.Runnable
                public void run() {
                    fby.this.ycx(5, "webview is null");
                }
            });
        }
    }

    public Map<String, String> zb() {
        return this.vyl;
    }

    public fby zb(String str) {
        this.py = str;
        return this;
    }

    public void ycx(View view) {
        if (view == null) {
            return;
        }
        try {
            this.xf = new WeakReference<>(view);
            zb(view);
            view.getViewTreeObserver().addOnGlobalLayoutListener(this.hti);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "SOs5owq5fuGPWORenhSlJmjnN5A=", 576);
            ul.ycx("PlayablePlugin", "setViewForScreenSize error", th);
        }
    }

    public fby zb(boolean z) {
        this.spv = z;
        return this;
    }

    public fby zb(long j) {
        if (j <= 0) {
            this.tru = 10L;
            return this;
        }
        this.tru = j;
        return this;
    }

    public void zb(JSONObject jSONObject) {
        if (this.ufy != null) {
            try {
                jSONObject.optBoolean("isPrevent", false);
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "S/wogwayffOPX9RVqQelJk8=", 1007);
            }
        }
    }

    public Context ycx() {
        return this.bjp;
    }

    public fby ycx(String str, String str2) {
        this.vyl.put(str, str2);
        return this;
    }

    public void zb(String str, String str2) {
        Bitmap bitmapYcx;
        if (TextUtils.isEmpty(str2) || (bitmapYcx = lud.ycx(str2)) == null) {
            return;
        }
        MediaStore.Images.Media.insertImage(this.bjp.getContentResolver(), bitmapYcx, str, "");
    }

    public fby ycx(String str) {
        this.qn = str;
        return this;
    }

    public fby ycx(boolean z) {
        this.pyn = z;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", this.pyn);
            ycx("volumeChange", jSONObject);
            return this;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "SOs5vBCRfNOF", 672);
            ul.ycx("PlayablePlugin", "setIsMute error", th);
            return this;
        }
    }

    public fby zb(int i2) {
        this.sg = i2;
        return this;
    }

    public void zb(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        lud(str, jSONObject);
    }

    public fby ycx(long j) {
        if (j <= 0) {
            this.hf = 10L;
            return this;
        }
        this.hf = j;
        return this;
    }

    public String lud() {
        return this.qn;
    }

    public fby lud(String str) {
        this.cu = str;
        return this;
    }

    public void ycx(int i2) {
        this.dw = i2;
    }

    public void lud(JSONObject jSONObject) {
        this.giw = jSONObject;
        this.duz++;
        rmy();
        this.fby.removeCallbacks(this.ea);
        if (this.tn) {
            this.yzp = System.currentTimeMillis();
            this.ur = System.currentTimeMillis();
            this.wr = 0L;
            int i2 = this.sg;
            if (i2 == 0) {
                WebView webView = this.uu;
                if (webView != null) {
                    webView.evaluateJavascript("javascript:typeof playable_callJS === 'function' && playable_callJS()", new ValueCallback<String>() { // from class: com.bytedance.sdk.openadsdk.wwx.fby.10
                        @Override // android.webkit.ValueCallback
                        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
                        public void onReceiveValue(String str) {
                            fby.this.wr = System.currentTimeMillis();
                        }
                    });
                }
            } else if (i2 == 1 || i2 == 2) {
                ycx("playable_stuck_check_ping", new JSONObject());
            }
            this.fby.postDelayed(this.ea, this.bhi);
        }
    }

    public void ycx(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.wwx.ycx ycxVar = this.ufy;
        if (ycxVar == null || ycxVar.zb(jSONObject) || jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("resource_base64");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        int iOptInt = jSONObject.optInt("resource_type", -1);
        String strOptString2 = jSONObject.optString("resource_name", "playable_media");
        if (iOptInt == 1) {
            zb(strOptString2, strOptString);
        }
    }

    public boolean jw() {
        return this.skm;
    }

    public void ycx(String str, JSONObject jSONObject) {
        if (this.rt) {
            if (!ul.ycx() || jSONObject == null) {
                return;
            }
            jSONObject.toString();
            return;
        }
        if (ul.ycx() && jSONObject != null) {
            jSONObject.toString();
        }
        sya syaVar = this.nzi;
        if (syaVar != null) {
            syaVar.ycx(str, jSONObject);
        }
    }

    public void jw(JSONObject jSONObject) {
        if (jSONObject != null) {
            boolean zOptBoolean = jSONObject.optBoolean("success", true);
            if (zOptBoolean) {
                this.bh = 3;
                xz();
            } else {
                this.bh = -2;
            }
            if (zOptBoolean || !this.wwx) {
                return;
            }
            this.wwx = false;
            this.pks = false;
            this.pk = false;
            this.fby.removeCallbacks(this.jw);
            this.fby.removeCallbacks(this.jc);
            ycx(4, "CaseRenderFail");
        }
    }

    public fby lud(boolean z) {
        this.sjd = z;
        return this;
    }

    public fby ycx(float f) {
        this.pg = f;
        return this;
    }

    public void ycx(int i2, String str) {
        rmy();
        sya(i2, str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i2);
            jSONObject.put("playable_msg", str);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "Ses9mhGoTsuPSNZRqhCpJF8=", 2211);
            ul.ycx("PlayablePlugin", "reportRenderFatal error", th);
        }
        sya("PL_sdk_global_faild", jSONObject);
    }

    public String ul() {
        return this.cu;
    }

    public void ycx(int i2, String str, String str2) {
        this.bh = -1;
        this.f736jp = str2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i2);
            jSONObject.put("playable_msg", str);
            jSONObject.put("playable_fail_url", str2);
            jSONObject.put("playable_has_show", yzp());
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "VOAakAGObMSFQ8FYiDSyOlT8", 2706);
            ul.ycx("PlayablePlugin", "onWebReceivedError error", th);
        }
        sya("PL_sdk_html_load_error", jSONObject);
        if (this.wwx) {
            this.wwx = false;
            this.pks = false;
            this.pk = false;
            this.fby.removeCallbacks(this.jw);
            this.fby.removeCallbacks(this.jc);
            ycx(1, "ContainerLoadFail");
        }
    }

    public JSONObject ul(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        int iOptInt = jSONObject.optInt("type", 0);
        JSONObject jSONObject2 = new JSONObject();
        if (iOptInt == 1) {
            return ok();
        }
        if (iOptInt != 2) {
            return iOptInt != 3 ? jSONObject2 : xkz();
        }
        return ry();
    }

    public void ul(boolean z) {
        this.rt = z;
    }

    public static fby ycx(Context context, @Nullable WebView webView, sya syaVar, com.bytedance.sdk.openadsdk.wwx.ycx ycxVar) {
        if (syaVar == null || ycxVar == null) {
            return null;
        }
        if (webView == null) {
            return new fby(context, 0, syaVar, ycxVar);
        }
        return new fby(context, webView, syaVar, ycxVar, ycx.LAND_PAGE);
    }

    private fby(Context context, int i2, sya syaVar, com.bytedance.sdk.openadsdk.wwx.ycx ycxVar) {
        this.lt = "playable_stuck_check_ping";
        this.ul = "playable_apply_media_permission_callback";
        this.fby = new Handler(Looper.getMainLooper());
        this.ok = new Handler(Looper.getMainLooper());
        this.dy = true;
        this.wie = true;
        this.pmi = true;
        this.ycx = "PL_sdk_playable_global_viewable";
        this.zb = "PL_sdk_page_screen_blank";
        this.sya = "PL_sdk_playable_destroy_analyze_summary";
        this.dj = "PL_sdk_playable_hardware_dialog_cancel";
        this.lud = "PL_sdk_playable_hardware_dialog_setting";
        this.uh = new HashSet(Arrays.asList("adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"));
        this.htf = null;
        this.thx = "embeded_ad";
        this.wwx = true;
        this.tn = true;
        this.dv = false;
        this.oty = "";
        this.hf = 10L;
        this.tru = 10L;
        this.bhi = Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE;
        this.av = 0L;
        this.rmf = 0L;
        this.aeu = -1L;
        this.xz = -1L;
        this.rmy = -1L;
        this.kgy = -1L;
        this.ifb = -1L;
        this.yzp = -1L;
        this.dwi = -1L;
        this.oby = "";
        this.nji = "";
        this.dc = "";
        this.sz = "";
        this.yi = 0;
        this.xym = 0;
        this.rl = false;
        this.zr = 0;
        this.bba = -1;
        this.mp = 0;
        this.uf = 0;
        this.duz = 0;
        this.uz = null;
        this.lv = false;
        this.ui = 0;
        this.hpv = 0;
        this.iq = 0;
        this.dqs = 0;
        this.ur = 0L;
        this.wr = 0L;
        this.sg = -2;
        this.bh = 0;
        this.wk = 0;
        this.zk = 0;
        this.ujb = new JSONObject();
        this.vyl = new HashMap();
        this.kt = new JSONObject();
        this.qt = "";
        this.nc = 0.0f;
        this.vbt = 0.0f;
        this.hfd = false;
        this.xh = false;
        this.yl = false;
        this.znc = new ArrayList();
        this.sjd = true;
        this.pks = true;
        this.pk = true;
        this.hti = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.wwx.fby.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                try {
                    View view = (View) fby.this.xf.get();
                    if (view == null) {
                        return;
                    }
                    fby.this.zb(view);
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR/keQ==", "VOAKmQy+aMusS85SmQU=", 280);
                    ul.ycx("PlayablePlugin", "onSizeChanged error", th);
                }
            }
        };
        this.dw = -1;
        this.sg = i2;
        this.aq = ycx.LAND_PAGE;
        ycx(context, syaVar, ycxVar);
    }

    public boolean fby() {
        return this.pyn;
    }

    public JSONObject fby(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        int iOptInt = jSONObject.optInt("type", 0);
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (iOptInt == 1) {
                jSONObject2.put("result", lud.zb(this.bjp, "android.permission.RECORD_AUDIO"));
                return jSONObject2;
            }
            if (iOptInt == 2) {
                jSONObject2.put("result", lud.zb(this.bjp, "android.permission.CAMERA"));
                return jSONObject2;
            }
            if (iOptInt != 3) {
                return jSONObject2;
            }
            jSONObject2.put("result", lud.ycx(this.bjp));
            return jSONObject2;
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "S+IsjAK+ZcKwT8VQhQKzIVTgCJsCvmXC", 1859);
            return jSONObject2;
        }
    }

    public JSONObject sya() {
        return this.te;
    }

    public fby sya(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("playable_style", str);
            this.te = jSONObject;
            return this;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "SOs5pQ+9cMaCRtJumAisLQ==", 634);
            ul.ycx("PlayablePlugin", "setPlayableStyle error", th);
            return this;
        }
    }

    public fby sya(boolean z) {
        if (this.dw != -1 && this.skm != z) {
            this.skm = z;
            JSONObject jSONObject = new JSONObject();
            try {
                if (!this.skm) {
                    jSONObject.put("playable_background_show_type", this.hpv);
                }
            } catch (JSONException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "SOs5owq5fsaCRtI=", 818);
            }
            sya(this.skm ? "PL_sdk_viewable_true" : "PL_sdk_viewable_false", jSONObject);
            if (this.xz == -1 && this.skm) {
                this.xz = System.currentTimeMillis();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("render_type", this.dw == 1 ? 1 : 2);
                    int i2 = this.dw;
                    if (i2 != -1) {
                        jSONObject2.put("webview_state", i2);
                    }
                } catch (JSONException e2) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "SOs5owq5fsaCRtI=", 835);
                }
                sya("PL_sdk_page_show", jSONObject2);
            }
            if (this.xz != -1 && !this.skm && !this.hfd) {
                this.hfd = true;
            }
            if (this.skm) {
                this.aeu = System.currentTimeMillis();
            } else if (this.aeu != -1) {
                this.av += System.currentTimeMillis() - this.aeu;
                this.aeu = -1L;
            }
            try {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("viewStatus", this.skm);
                ycx("viewableChange", jSONObject3);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "a+IsjAK+ZcKwRsJahR8=", "SOs5owq5fsaCRtI=", 871);
                ul.ycx("PlayablePlugin", "setViewable error", th);
            }
            if (this.skm) {
                xz();
            } else {
                rmy();
            }
        }
        return this;
    }

    public fby sya(JSONObject jSONObject) {
        this.kt = jSONObject;
        return this;
    }

    private void sya(int i2, String str) {
        com.bytedance.sdk.openadsdk.wwx.ycx ycxVar = this.ufy;
        if (ycxVar != null) {
            ycxVar.ycx(i2, str);
        }
    }

    private String sya(String str, String str2) {
        String queryParameter;
        String queryParameter2;
        if (TextUtils.isEmpty(this.ag) && !TextUtils.isEmpty(this.qt)) {
            Uri uri = Uri.parse(this.qt);
            String host = uri.getHost();
            if (!"lynxview".equalsIgnoreCase(host) && (host == null || !host.contains("lynxview"))) {
                queryParameter = "";
                queryParameter2 = "";
            } else {
                queryParameter = uri.getQueryParameter("surl");
                queryParameter2 = uri.getQueryParameter("playable_hash");
            }
            Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme(uri.getScheme()).authority(host).appendQueryParameter("surl", queryParameter);
            if (!TextUtils.isEmpty(queryParameter2)) {
                builderAppendQueryParameter.appendQueryParameter("playable_hash", queryParameter2);
            }
            this.ag = builderAppendQueryParameter.toString();
        }
        return this.ag;
    }
}
