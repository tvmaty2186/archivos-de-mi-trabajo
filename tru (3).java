package com.bytedance.sdk.openadsdk.core.jc;

import android.R;
import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.bhi;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.kgy;
import com.bytedance.sdk.openadsdk.utils.ifb;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.do3;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class tru extends com.bytedance.sdk.component.adexpress.lud.ycx {
    private static Integer hf;
    private final com.bytedance.sdk.component.fby.zb.sya dv;
    protected ea dy;
    protected String ea;
    private String fby;
    private final Map<String, com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya> htf;
    protected Context jc;
    private final AtomicBoolean jw;
    protected com.bytedance.sdk.openadsdk.core.model.tn ok;
    private final Runnable oty;
    com.bytedance.sdk.openadsdk.utils.ycx pmi;
    protected JSONObject ry;
    protected kgy syc;
    private com.bytedance.sdk.component.adexpress.zb.ul thx;
    private volatile int tn;
    private com.bytedance.sdk.openadsdk.dj.ry uh;
    protected com.bytedance.sdk.openadsdk.core.syc.dj.zb wie;
    private com.bytedance.sdk.openadsdk.core.model.tn.ycx wwx;
    protected com.bytedance.sdk.openadsdk.dj.dj.lud xkz;

    public tru(Context context, com.bytedance.sdk.component.adexpress.zb.ry ryVar, com.bytedance.sdk.openadsdk.dj.dj.lud ludVar, com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        super(context, ryVar);
        this.jw = new AtomicBoolean(false);
        this.htf = do3.o();
        this.tn = 0;
        this.dv = new com.bytedance.sdk.component.fby.zb.sya("webviewrender_template") { // from class: com.bytedance.sdk.openadsdk.core.jc.tru.1
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.component.adexpress.lud.ycx) tru.this).ul.get()) {
                    return;
                }
                tru truVar = tru.this;
                truVar.ry = truVar.xkz().sya();
                tru truVar2 = tru.this;
                truVar2.ycx(truVar2.ry);
                tru truVar3 = tru.this;
                ea eaVar = truVar3.dy;
                if (eaVar != null) {
                    eaVar.ycx(truVar3.ry);
                }
                tru.this.htf();
                if (tru.this.tn == 0) {
                    tru.this.dy();
                }
                com.bytedance.sdk.openadsdk.core.syc.sya().post(tru.this.oty);
            }
        };
        this.oty = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jc.tru.2
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.component.adexpress.lud.ycx) tru.this).ul.get() || tru.this.thx == null) {
                    return;
                }
                tru.this.pmi();
                tru.this.wie();
            }
        };
        if (this.lud == null) {
            return;
        }
        this.jc = context;
        this.ea = ryVar.dj();
        this.ok = tnVar;
        this.xkz = ludVar;
        dy();
    }

    public static boolean bhi() {
        return hf() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dy() {
        if (this.lud.getWebView() != null && yzp.lt()) {
            thx();
        } else {
            this.tn = 1;
            yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jc.tru.3
                @Override // java.lang.Runnable
                public void run() {
                    tru.this.thx();
                }
            });
        }
    }

    public static int hf() {
        if (hf == null) {
            int i2 = 2;
            int iYcx = com.bytedance.sdk.openadsdk.dv.lud.ycx("webview_ads_refresh", 2);
            if (iYcx >= 0 && iYcx <= 2) {
                i2 = iYcx;
            }
            hf = Integer.valueOf(i2);
        }
        return hf.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void htf() {
        if (this.jw.get() || this.ry == null || !syc.ycx(this.ok) || this.sya || !this.jw.compareAndSet(false, true)) {
            return;
        }
        syc.ycx(this.ok, this.ry);
    }

    private void sya(boolean z) {
        if (this.syc == null || this.lud == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("adVisible", z);
            this.syc.ycx("expressAdShow", jSONObject);
            this.syc.zb(z);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "bOsvowq5fvWFRNNYng==", "SOsjkSakedWFWcR8iCKoJ0w=", 451);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void thx() {
        com.bytedance.sdk.component.jw.fby fbyVar = this.lud;
        if (fbyVar == null || fbyVar.getWebView() == null || this.tn == 2) {
            return;
        }
        String strYcx = ycx(this.ok);
        this.fby = strYcx;
        ycx(ifb.ycx(strYcx));
        tn();
        kgy kgyVar = new kgy(this.jc);
        this.syc = kgyVar;
        kgyVar.ul(true);
        syc();
        this.tn = 2;
    }

    public static boolean tru() {
        return hf() == 2;
    }

    private void ycx(com.bytedance.sdk.component.jw.fby fbyVar) {
        if (fbyVar == null) {
            return;
        }
        try {
            if (!bhi.zb()) {
                fbyVar.setDisplayZoomControls(false);
                com.bytedance.sdk.component.jw.ul.ycx(this.jc).ycx(false).ycx(fbyVar.getWebView());
                fbyVar.setVerticalScrollBarEnabled(false);
                fbyVar.setHorizontalScrollBarEnabled(false);
                fbyVar.xkz();
                fbyVar.setMixedContentMode(0);
                fbyVar.setJavaScriptEnabled(true);
                fbyVar.setJavaScriptCanOpenWindowsAutomatically(true);
                fbyVar.setDomStorageEnabled(true);
                fbyVar.setDatabaseEnabled(true);
                fbyVar.setAllowFileAccess(false);
                fbyVar.setSupportZoom(true);
                fbyVar.setBuiltInZoomControls(true);
                fbyVar.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
                fbyVar.setUseWideViewPort(true);
                fbyVar.setCacheMode(-1);
            }
            fbyVar.setUserAgentString(com.bytedance.sdk.openadsdk.utils.htf.ycx(fbyVar.getWebView(), BuildConfig.VERSION_CODE));
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "bOsvowq5fvWFRNNYng==", "UuAkgTS5a/GJT8BuiQW0IVXp", Sdk.SDKError.Reason.SILENT_MODE_MONITOR_ERROR_VALUE);
            com.bytedance.sdk.component.utils.htf.sya("TTAD.WebViewRender", e.toString());
        }
    }

    public ea dv() {
        return this.dy;
    }

    @Override // com.bytedance.sdk.component.adexpress.lud.ycx
    public void ea() {
        super.ea();
        if (this.syc == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("expressShow", true);
            this.syc.ycx("expressShow", jSONObject);
            this.syc.sya(true);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "bOsvowq5fvWFRNNYng==", "VeE5nAWlSMOzQthK", 388);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.lud.ycx
    public void fby() {
        if (this.ul.get()) {
            return;
        }
        super.fby();
        kgy kgyVar = this.syc;
        if (kgyVar != null) {
            kgyVar.dj();
            this.syc.xkz();
            this.syc = null;
        }
        com.bytedance.sdk.openadsdk.dj.ry ryVar = this.uh;
        if (ryVar != null) {
            ryVar.dj(false);
        }
        com.bytedance.sdk.openadsdk.core.syc.sya().removeCallbacks(this.oty);
        this.htf.clear();
    }

    @Override // com.bytedance.sdk.component.adexpress.lud.ycx
    public void jc() {
        kgy kgyVar = this.syc;
        if (kgyVar == null) {
            return;
        }
        kgyVar.ycx("expressWebviewRecycle", (JSONObject) null);
    }

    @Override // com.bytedance.sdk.component.adexpress.lud.ycx
    public void jw() {
        if (dj() == null) {
            return;
        }
        try {
            dj().getWebView().resumeTimers();
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "bOsvowq5fvWFRNNYng==", "VOAfkBCpZMI=", 371);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.lud.ycx
    public void lt() {
        com.bytedance.sdk.component.jw.fby fbyVar = this.lud;
        if (fbyVar != null && fbyVar.getScene() == com.bytedance.sdk.component.jw.fby.sya.ADS_V3 && bhi()) {
            com.bytedance.sdk.component.utils.htf.ycx("TTAD.WebViewRender", "refreshWebView: refresh webview by console log ");
            this.lud.a_("javascript:console.log('init engine');");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.lud.ycx
    public void ok() {
        super.ok();
        com.bytedance.sdk.openadsdk.utils.ycx ycxVarLud = com.bytedance.sdk.openadsdk.core.dy.ycx().lud();
        this.pmi = ycxVarLud;
        ycxVarLud.ycx(this);
    }

    public kgy oty() {
        return this.syc;
    }

    public void pmi() {
        kgy kgyVar;
        com.bytedance.sdk.component.jw.fby fbyVar = this.lud;
        if (fbyVar == null || fbyVar.getWebView() == null || (kgyVar = this.syc) == null) {
            return;
        }
        kgyVar.zb(this.lud).jw(this.lud.getScene() == com.bytedance.sdk.component.jw.fby.sya.ADS_V3).ycx(this.ok).sya(this.ok.m336if()).dj(this.ok.pks()).zb(oby.ycx(this.ea)).lud(this.ok.wbt()).ycx(this).ycx(this.ry).ycx(this.lud).ycx(this.xkz);
    }

    @Override // com.bytedance.sdk.component.adexpress.lud.ycx
    public void ry() {
        super.ry();
        com.bytedance.sdk.openadsdk.utils.ycx ycxVar = this.pmi;
        if (ycxVar != null) {
            ycxVar.zb(this);
        }
    }

    public void syc() {
        com.bytedance.sdk.component.jw.fby fbyVar = this.lud;
        if (fbyVar == null || fbyVar.getWebView() == null) {
            return;
        }
        this.lud.setBackgroundColor(0);
        this.lud.setBackgroundResource(R.color.transparent);
        ycx(this.lud);
        if (dj() != null) {
            this.uh = new com.bytedance.sdk.openadsdk.dj.ry(this.ok, dj().getWebView()).zb(false);
        }
        this.uh.ycx(this.xkz);
        ea eaVar = new ea(this.jc, this.syc, this.ok, this.uh, xkz());
        this.dy = eaVar;
        JSONObject jSONObject = this.ry;
        if (jSONObject != null) {
            eaVar.ycx(jSONObject);
        }
        this.lud.setWebViewClient(this.dy);
        this.lud.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.ycx.dj(this.syc, this.uh));
        wwx();
    }

    public void tn() {
        com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.ok;
        if (tnVar == null || tnVar.jp() == null) {
            return;
        }
        this.wwx = this.ok.jp();
    }

    public void wie() {
        com.bytedance.sdk.component.adexpress.zb.ul ulVar = this.thx;
        if (ulVar != null) {
            super.ycx(ulVar);
        }
    }

    public void wwx() {
        com.bytedance.sdk.component.adexpress.lud.lud.ycx().ycx(this.lud, this.syc);
    }

    public void zb(int i2) {
        if (this.syc == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("zoom_type", i2);
            this.syc.ycx("expressAdViewWillZoom", jSONObject);
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "bOsvowq5fvWFRNNYng==", "VeE5nAWlXs6MRu1Sgxw=", TTAdConstant.DOWNLOAD_URL_CODE);
            com.bytedance.sdk.component.utils.htf.sya("TTAD.WebViewRender", e.getMessage());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.lud.ycx
    public com.bytedance.sdk.component.jw.fby dj() {
        return this.lud;
    }

    public void uh() {
    }

    @Override // com.bytedance.sdk.component.adexpress.lud.ycx, com.bytedance.sdk.component.adexpress.zb.dj
    public int sya() {
        return this.ok.tx();
    }

    public static boolean zb(String str) {
        return "banner_call".equals(str) || "banner_ad".equals(str) || "slide_banner_ad".equals(str) || "banner_ad_landingpage".equals(str);
    }

    public static String ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        return com.bytedance.sdk.component.adexpress.ycx.zb.zb.dj((tnVar == null || !tnVar.ag()) ? null : "v3");
    }

    @Override // com.bytedance.sdk.component.adexpress.lud.ycx, com.bytedance.sdk.component.adexpress.zb.dj
    public void ycx(com.bytedance.sdk.component.adexpress.zb.ul ulVar) {
        this.thx = ulVar;
        yzp.sya((Runnable) this.dv);
    }

    @Override // com.bytedance.sdk.component.adexpress.lud.ycx
    public void ycx(int i2) {
        if (i2 == this.lt) {
            return;
        }
        this.lt = i2;
        sya(i2 == 0);
    }

    @Override // com.bytedance.sdk.component.adexpress.lud.ycx, com.bytedance.sdk.component.adexpress.zb.ea
    public void ycx(com.bytedance.sdk.component.adexpress.zb.xkz xkzVar) {
        super.ycx(xkzVar);
        if (this.dj) {
            com.bytedance.sdk.component.utils.jw.zb().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jc.tru.4
                @Override // java.lang.Runnable
                public void run() {
                    WebView webView = ((com.bytedance.sdk.component.adexpress.lud.ycx) tru.this).lud.getWebView();
                    if (webView != null) {
                        webView.resumeTimers();
                    }
                }
            }, 2000L);
        }
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.syc.dj.zb zbVar) {
        this.wie = zbVar;
        kgy kgyVar = this.syc;
        if (kgyVar != null) {
            kgyVar.ycx(zbVar);
        }
    }
}
