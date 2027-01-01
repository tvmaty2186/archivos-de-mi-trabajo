package com.bytedance.sdk.openadsdk.wwx.ycx;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.ycx.syc;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.kgy;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.widget.ea;
import com.bytedance.sdk.openadsdk.core.widget.jc;
import com.bytedance.sdk.openadsdk.core.widget.ycx.lud;
import com.bytedance.sdk.openadsdk.dj.uh;
import com.bytedance.sdk.openadsdk.ry.ul;
import com.bytedance.sdk.openadsdk.utils.htf;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.wwx.fby;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    private final int dj;
    private long dv;
    private AtomicBoolean dy;

    @Nullable
    private ul ea;
    private String fby;
    private InterfaceC0146ycx hf;
    private zb htf;
    private fby jc;
    private final String jw;

    @Nullable
    private ea lt;
    private final FrameLayout lud;
    private boolean ok;
    private StringBuilder oty;
    private jc pmi;
    private volatile boolean ry;
    private final tn sya;
    private int syc;
    private boolean thx;
    private int tn;
    private com.bytedance.sdk.openadsdk.core.sya.ycx uh;
    private kgy ul;
    private AtomicBoolean wie;
    private int wwx;
    private volatile boolean xkz;
    protected com.bytedance.sdk.component.jw.fby ycx;
    private final Context zb;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.wwx.ycx.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface InterfaceC0146ycx {
        void ycx(int i2);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface zb {
        void ycx();
    }

    public ycx(Context context, tn tnVar, int i2, boolean z, FrameLayout frameLayout, boolean z2, int i3) {
        this.ok = true;
        this.dy = new AtomicBoolean(false);
        this.wie = new AtomicBoolean(false);
        this.tn = 0;
        this.dv = 0L;
        this.zb = context;
        this.sya = tnVar;
        this.wwx = i3;
        if (tnVar != null && tnVar.dj() != null && tnVar.dj().lud() != null) {
            this.tn = tnVar.dj().lud().size();
        }
        this.dj = i2;
        String strSya = oby.sya(tnVar.qn().getDurationSlotType());
        this.fby = strSya;
        int iYcx = oby.ycx(strSya);
        this.thx = z2;
        if (z2) {
            this.fby = oby.zb(iYcx);
        }
        this.jw = av.ok(tnVar);
        this.lud = frameLayout;
        ycx(frameLayout);
        ycx(iYcx);
        sya(z);
        fby();
    }

    private void fby() {
        lud ludVar = new lud(pmi.ycx(), this.ul, this.sya.m336if(), null, true) { // from class: com.bytedance.sdk.openadsdk.wwx.ycx.ycx.5
            @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                if (ycx.this.jc != null) {
                    ycx.this.jc.jw(str);
                }
                if (ycx.this.ok) {
                    ycx.this.ycx(0, 0);
                    com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), ycx.this.sya, ycx.this.fby, "py_loading_success");
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (webResourceRequest.isForMainFrame()) {
                    ycx.this.ok = false;
                    if (ycx.this.jc == null || webResourceError == null) {
                        return;
                    }
                    ycx.this.jc.lt(com.bytedance.sdk.openadsdk.core.syc.sya.ycx.ycx().ycx(ycx.this.sya));
                    ycx.this.jc.ycx(webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), String.valueOf(webResourceRequest.getUrl()));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (webResourceRequest.isForMainFrame()) {
                    ycx.this.ok = false;
                    if (ycx.this.jc != null) {
                        ycx.this.jc.lt(com.bytedance.sdk.openadsdk.core.syc.sya.ycx.ycx().ycx(ycx.this.sya));
                        ycx.this.jc.ycx(webResourceRequest.isForMainFrame(), webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                try {
                    if (ycx.this.sya.ci() != null && !TextUtils.isEmpty(ycx.this.sya.ci().ry())) {
                        if (ycx.this.jc != null) {
                            ycx.this.jc.jc(str);
                        }
                        String strOk = av.ok(ycx.this.sya);
                        WebResourceResponse webResourceResponseYcx = com.bytedance.sdk.openadsdk.core.syc.sya.ycx.ycx().ycx(ycx.this.sya.ci().ry(), strOk, str);
                        if (webResourceResponseYcx == null) {
                            return super.shouldInterceptRequest(webView, str);
                        }
                        if (ycx.this.jc != null) {
                            ycx.this.jc.ea(str);
                        }
                        return webResourceResponseYcx;
                    }
                    return super.shouldInterceptRequest(webView, str);
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQTbFoyYFN0k8=", "a+IsjAK+ZcKtS9lcixSybA4=", "SOYigA+4QMmUT8VeiQG0Gl7/OJAQqA==", 423);
                    return super.shouldInterceptRequest(webView, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i2, String str, String str2) {
                super.onReceivedError(webView, i2, str, str2);
                ycx.this.ok = false;
                if (ycx.this.jc != null) {
                    ycx.this.jc.lt(com.bytedance.sdk.openadsdk.core.syc.sya.ycx.ycx().ycx(ycx.this.sya));
                    ycx.this.jc.ycx(i2, str, str2);
                }
            }
        };
        ludVar.ycx(this.sya);
        this.ycx.setWebViewClient(ludVar);
        this.ycx.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.ycx.dj(this.ul) { // from class: com.bytedance.sdk.openadsdk.wwx.ycx.ycx.6
            @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.dj, android.webkit.WebChromeClient
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                return super.onConsoleMessage(consoleMessage);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.dj, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i2) {
                super.onProgressChanged(webView, i2);
                if (ycx.this.lt == null || ycx.this.lt.getVisibility() != 0) {
                    return;
                }
                ycx.this.lt.setProgress(i2);
            }
        });
        com.bytedance.sdk.component.jw.ul.ycx(this.zb).ycx(false).zb(false).ycx(this.ycx.getWebView());
        com.bytedance.sdk.component.jw.fby fbyVar = this.ycx;
        fbyVar.setUserAgentString(htf.ycx(fbyVar.getWebView(), BuildConfig.VERSION_CODE));
        this.ycx.setMixedContentMode(0);
    }

    private void sya(boolean z) {
        syc sycVarSya;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(BidResponsedEx.KEY_CID, this.sya.m336if());
            jSONObject.put("log_extra", this.sya.pks());
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQTbFoyYFN0k8=", "a+IsjAK+ZcKtS9lcixSy", "UuAkgTOwaN6BSNtYvB21L1Lg", Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE);
        }
        if (com.bytedance.sdk.openadsdk.core.jc.zb().wie()) {
            com.bytedance.sdk.openadsdk.wwx.ul.ycx(new com.bytedance.sdk.openadsdk.wwx.ul.ycx() { // from class: com.bytedance.sdk.openadsdk.wwx.ycx.ycx.1
            });
        }
        fby fbyVarYcx = fby.ycx(pmi.ycx(), this.ycx.getWebView(), new com.bytedance.sdk.openadsdk.wwx.sya() { // from class: com.bytedance.sdk.openadsdk.wwx.ycx.ycx.2
            @Override // com.bytedance.sdk.openadsdk.wwx.sya
            public void ycx(String str, JSONObject jSONObject2) {
                if (ycx.this.ul != null) {
                    ycx.this.ul.ycx(str, jSONObject2);
                }
            }
        }, new com.bytedance.sdk.openadsdk.wwx.ycx() { // from class: com.bytedance.sdk.openadsdk.wwx.ycx.ycx.3
            @Override // com.bytedance.sdk.openadsdk.wwx.ycx
            public void sya() {
                if (ycx.this.ul.dy() != null) {
                    ycx.this.ul.dy().ycx(true);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.wwx.ycx
            public com.bytedance.sdk.openadsdk.wwx.dj ycx() {
                String strFby = com.bytedance.sdk.openadsdk.common.sya.fby();
                strFby.getClass();
                switch (strFby) {
                    case "2g":
                        return com.bytedance.sdk.openadsdk.wwx.dj.TYPE_2G;
                    case "3g":
                        return com.bytedance.sdk.openadsdk.wwx.dj.TYPE_3G;
                    case "4g":
                        return com.bytedance.sdk.openadsdk.wwx.dj.TYPE_4G;
                    case "5g":
                        return com.bytedance.sdk.openadsdk.wwx.dj.TYPE_5G;
                    case "wifi":
                        return com.bytedance.sdk.openadsdk.wwx.dj.TYPE_WIFI;
                    default:
                        return com.bytedance.sdk.openadsdk.wwx.dj.TYPE_UNKNOWN;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.wwx.ycx
            public void zb() {
                ycx.this.ul.lt(true);
                if (ycx.this.ea != null) {
                    ycx.this.ea.ycx();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.wwx.ycx
            public void ycx(final JSONObject jSONObject2) {
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), ycx.this.sya, ycx.this.fby, "playable_track", new com.bytedance.sdk.openadsdk.dy.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.wwx.ycx.ycx.3.1
                    @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
                    public JSONObject sya() {
                        return jSONObject2;
                    }

                    @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
                    public JSONObject ycx() {
                        try {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("is_new_playable", 1);
                            if (ycx.this.sya.fh()) {
                                jSONObject3.put("is_pre_render", 1);
                            }
                            return jSONObject3;
                        } catch (JSONException e) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQTbFoyYFN0k8=", "a+IsjAK+ZcKtS9lcixSybAiqfA==", "XOs5pQK7Q9SPRPNcmBA=", Sdk.SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE);
                            com.bytedance.sdk.component.utils.htf.sya("PlayableManager", e.getMessage());
                            return null;
                        }
                    }
                });
            }

            @Override // com.bytedance.sdk.openadsdk.wwx.ycx
            public void ycx(int i2, String str) {
                ycx.this.ok = false;
                if (i2 != 2 && i2 != 3 && i2 != 4) {
                    ycx ycxVar = ycx.this;
                    if (i2 == 5) {
                        ycxVar.ycx(3, i2);
                        return;
                    } else {
                        ycxVar.ycx(1, 0);
                        return;
                    }
                }
                ycx.this.ycx(2, i2);
            }
        });
        this.jc = fbyVarYcx;
        fbyVarYcx.ul(this.jw).lud(com.bytedance.sdk.openadsdk.common.sya.ycx(pmi.ycx())).zb(com.bytedance.sdk.openadsdk.common.sya.ul()).ycx(com.bytedance.sdk.openadsdk.common.sya.ycx()).dj(com.bytedance.sdk.openadsdk.common.sya.lt()).sya(jSONObject).sya(av.jc(this.sya)).dj(true).ycx(z).sya(false).ycx(av.wie(this.sya)).zb(av.wie(this.sya)).ycx("sdkEdition", com.bytedance.sdk.openadsdk.common.sya.sya()).lud(av.lt(this.sya)).lt(this.fby);
        this.jc.ycx(com.bytedance.sdk.openadsdk.wwx.lud.zb(this.zb));
        Set<String> setEa = this.jc.ea();
        final WeakReference weakReference = new WeakReference(this.jc);
        for (String str : setEa) {
            if (!"subscribe_app_ad".equals(str) && !"adInfo".equals(str) && !"webview_time_track".equals(str) && !"download_app_ad".equals(str) && (sycVarSya = this.ul.sya()) != null) {
                sycVarSya.ycx(str, new com.bytedance.sdk.component.ycx.dj<JSONObject, JSONObject>() { // from class: com.bytedance.sdk.openadsdk.wwx.ycx.ycx.4
                    @Override // com.bytedance.sdk.component.ycx.dj
                    public JSONObject ycx(String str2, @NonNull JSONObject jSONObject2, @NonNull com.bytedance.sdk.component.ycx.lud ludVar) {
                        try {
                            fby fbyVar = (fby) weakReference.get();
                            if (fbyVar == null) {
                                return null;
                            }
                            return fbyVar.dj(ycx(), jSONObject2);
                        } catch (Throwable th2) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQTbFoyYFN0k8=", "a+IsjAK+ZcKtS9lcixSybA8=", "UuA7mgi5", 377);
                            return null;
                        }
                    }
                });
            }
        }
    }

    private void ycx(int i2) {
        HashMap map = new HashMap();
        map.put("click_scence", 3);
        this.ul = new kgy(this.zb);
        String strWbt = this.sya.wbt();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isMultiAd", this.sya.xym());
            jSONObject.put("currentIndex", this.wwx);
            jSONObject.put("totalAdCount", this.tn);
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQTbFoyYFN0k8=", "a+IsjAK+ZcKtS9lcixSy", "UuAkgTeISMmEWNhUiD6iIl7tOQ==", 196);
        }
        this.ul.zb(this.ycx).ycx(this.sya).ycx(com.bytedance.sdk.openadsdk.core.jc.zb.sya.ycx(this.sya, true, jSONObject)).sya(this.sya.m336if()).dj(this.sya.pks()).zb(i2).lud(strWbt).ycx(this.ycx).zb(this.fby).ycx(map).ycx(new uh(3, this.fby, this.sya));
    }

    public void dj() {
        fby fbyVar = this.jc;
        if (fbyVar != null) {
            fbyVar.ifb();
        }
        com.bytedance.sdk.component.jw.fby fbyVar2 = this.ycx;
        if (fbyVar2 != null) {
            fbyVar2.dy();
        }
        kgy kgyVar = this.ul;
        if (kgyVar != null) {
            kgyVar.xkz();
        }
        this.dv = System.currentTimeMillis();
        this.oty = new StringBuilder();
        try {
            for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                StringBuilder sb = this.oty;
                sb.append(stackTraceElement);
                sb.append("\n");
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQTbFoyYFN0k8=", "a+IsjAK+ZcKtS9lcixSy", "VOAJkBCoe8iZ", 756);
            com.bytedance.sdk.component.utils.htf.ycx("PlayableManager", "onDestroy() error", th);
        }
        this.ycx = null;
    }

    public boolean lt() {
        kgy kgyVar = this.ul;
        if (kgyVar != null) {
            return kgyVar.ul();
        }
        return false;
    }

    public void zb() {
        fby fbyVar;
        if (!this.dy.get() || (fbyVar = this.jc) == null) {
            return;
        }
        fbyVar.sya(true);
    }

    public boolean lud() {
        return this.ry;
    }

    public kgy ul() {
        return this.ul;
    }

    public void zb(boolean z) {
        fby fbyVar = this.jc;
        if (fbyVar != null) {
            fbyVar.lud(z);
        }
    }

    public ycx(Context context, tn tnVar, int i2, boolean z, FrameLayout frameLayout, boolean z2) {
        this(context, tnVar, i2, z, frameLayout, z2, 0);
    }

    public ycx(Context context, tn tnVar, int i2, boolean z, FrameLayout frameLayout) {
        this(context, tnVar, i2, z, frameLayout, false);
    }

    public void ycx(InterfaceC0146ycx interfaceC0146ycx) {
        this.hf = interfaceC0146ycx;
    }

    private void ycx(FrameLayout frameLayout) {
        com.bytedance.sdk.component.jw.fby fbyVar = new com.bytedance.sdk.component.jw.fby(this.zb, true, com.bytedance.sdk.component.jw.fby.sya.PLAYABLE);
        this.ycx = fbyVar;
        fbyVar.lt();
        this.ycx.setLayerType(2, null);
        this.ycx.setVisibility(4);
        this.ycx.setBackgroundColor(-16777216);
        this.ycx.setEnabled(true);
        this.ycx.setTag(this.fby);
        this.ycx.setMaterialMeta(this.sya.gmd());
        this.ycx.setLandingPage(true);
        frameLayout.addView(this.ycx, new FrameLayout.LayoutParams(-1, -1));
        jc jcVar = new jc(this.zb);
        this.pmi = jcVar;
        jcVar.ycx(this.sya, this.fby, this.uh, this.thx);
        frameLayout.addView(this.pmi, new FrameLayout.LayoutParams(-1, -1));
        if (this.sya.px()) {
            ea eaVar = new ea(this.zb);
            this.lt = eaVar;
            eaVar.zb();
            frameLayout.addView(this.lt, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    public void ycx(boolean z, ul ulVar) {
        this.ea = ulVar;
        this.jc.zb(z);
        com.bytedance.sdk.openadsdk.core.syc.sya.ycx.ycx().zb(this.sya);
        this.ycx.a_(this.jw);
        fby fbyVar = this.jc;
        if (fbyVar != null) {
            fbyVar.lt(com.bytedance.sdk.openadsdk.core.syc.sya.ycx.ycx().ycx(this.sya));
            this.jc.fby(this.jw);
        }
    }

    public void ycx() {
        ea eaVar;
        final boolean z = true;
        if (this.dy.getAndSet(true)) {
            return;
        }
        FrameLayout frameLayout = this.lud;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        if (!this.xkz && (eaVar = this.lt) != null) {
            eaVar.zb(this.sya, this.dj);
            fby fbyVar = this.jc;
            if (fbyVar != null) {
                fbyVar.rmf();
            }
        } else {
            this.jc.sya(true);
            kgy kgyVar = this.ul;
            if (kgyVar != null && kgyVar.dy() != null) {
                this.ul.dy().lud();
            }
            InterfaceC0146ycx interfaceC0146ycx = this.hf;
            if (interfaceC0146ycx != null) {
                interfaceC0146ycx.ycx(this.syc);
            }
            z = false;
        }
        if (this.jc != null) {
            com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), this.sya, this.fby, "playable_track", new com.bytedance.sdk.openadsdk.dy.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.wwx.ycx.ycx.7
                @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
                public JSONObject sya() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("playable_event", "start_show_plb");
                        return jSONObject;
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQTbFoyYFN0k8=", "a+IsjAK+ZcKtS9lcixSybAw=", "XOs5tAeZcdOSS/NcmBA=", 571);
                        return jSONObject;
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
                public JSONObject ycx() {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("webview_state", ycx.this.jc.oby());
                        jSONObject.put("has_loading", z);
                        jSONObject.put("is_new_playable", 1);
                        return jSONObject;
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQTbFoyYFN0k8=", "a+IsjAK+ZcKtS9lcixSybAw=", "XOs5pQK7Q9SPRPNcmBA=", 584);
                        return null;
                    }
                }
            });
            this.jc.lt(com.bytedance.sdk.openadsdk.core.syc.sya.ycx.ycx().ycx(this.sya));
        }
        com.bytedance.sdk.component.jw.fby fbyVar2 = this.ycx;
        if (fbyVar2 != null) {
            fbyVar2.setVisibility(0);
        } else {
            com.bytedance.sdk.openadsdk.dy.dj.ycx("plb_npe_crash", false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.wwx.ycx.ycx.8
                @Override // com.bytedance.sdk.openadsdk.dy.zb
                public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("crash_ts", System.currentTimeMillis());
                    if (ycx.this.oty != null) {
                        jSONObject.put("destroy_stack_trace", ycx.this.oty.toString());
                    }
                    jSONObject.put("destroy_ts", ycx.this.dv);
                    return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("plb_npe_crash").zb(jSONObject.toString());
                }
            });
        }
    }

    public void ycx(final int i2, final int i3) {
        InterfaceC0146ycx interfaceC0146ycx;
        fby fbyVar;
        zb zbVar;
        if (this.xkz) {
            return;
        }
        this.xkz = true;
        this.syc = i2;
        if (i2 == 2) {
            this.ry = true;
            this.jc.ycx(3);
        } else if (i2 == 1) {
            this.ry = true;
            this.jc.ycx(2);
        } else if (i2 == 3) {
            this.ry = true;
            this.jc.ycx(4);
        } else if (i2 == 0) {
            this.jc.ycx(1);
        }
        if (this.ry && (zbVar = this.htf) != null) {
            zbVar.ycx();
        }
        if (this.dy.get() && (fbyVar = this.jc) != null) {
            fbyVar.sya(true);
        }
        kgy kgyVar = this.ul;
        if (kgyVar != null && kgyVar.dy() != null) {
            this.ul.dy().lud();
        }
        if (!this.ry && (interfaceC0146ycx = this.hf) != null) {
            interfaceC0146ycx.ycx(i2);
        }
        ea eaVar = this.lt;
        if (eaVar != null) {
            eaVar.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.wwx.ycx.ycx.9
                @Override // java.lang.Runnable
                public void run() {
                    if (ycx.this.ry) {
                        ycx.this.pmi.setVisibility(0);
                        if (ycx.this.hf != null) {
                            ycx.this.hf.ycx(i2);
                        }
                        ycx.this.ycx(true);
                    }
                    ycx.this.jc.ul(ycx.this.ry);
                    ycx.this.lt.sya();
                    if (ycx.this.dy.get()) {
                        com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), ycx.this.sya, ycx.this.fby, "playable_track", new com.bytedance.sdk.openadsdk.dy.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.wwx.ycx.ycx.9.1
                            @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
                            public JSONObject sya() {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("playable_event", "remove_loading_page");
                                    return jSONObject;
                                } catch (Throwable th) {
                                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQTbFoyYFN0k8=", "a+IsjAK+ZcKtS9lcixSybAKqfA==", "XOs5tAeZcdOSS/NcmBA=", 680);
                                    return jSONObject;
                                }
                            }

                            @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
                            public JSONObject ycx() {
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("remove_loading_page_type", i2);
                                    jSONObject.put("remove_loading_page_reason", i3);
                                    jSONObject.put("playable_url", ycx.this.jw);
                                    jSONObject.put("duration", ycx.this.lt.getDisplayDuration());
                                    jSONObject.put("is_new_playable", 1);
                                    return jSONObject;
                                } catch (Throwable th) {
                                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQTbFoyYFN0k8=", "a+IsjAK+ZcKtS9lcixSybAKqfA==", "XOs5pQK7Q9SPRPNcmBA=", 698);
                                    return null;
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    public void ycx(boolean z) {
        fby fbyVar = this.jc;
        if (fbyVar != null) {
            fbyVar.ycx(z);
        }
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.sya.ycx ycxVar) {
        this.uh = ycxVar;
        ea eaVar = this.lt;
        if (eaVar != null && eaVar.getDownloadButton() != null) {
            com.bytedance.sdk.openadsdk.core.lt.fby downloadButton = this.lt.getDownloadButton();
            downloadButton.setOnClickListener(ycxVar);
            downloadButton.setOnTouchListener(ycxVar);
        }
        jc jcVar = this.pmi;
        if (jcVar != null) {
            jcVar.setClickListener(ycxVar);
        }
    }

    public void ycx(zb zbVar) {
        this.htf = zbVar;
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.syc.dj.zb zbVar) {
        kgy kgyVar = this.ul;
        if (kgyVar != null) {
            kgyVar.ycx(zbVar);
        }
    }

    public void sya() {
        fby fbyVar;
        if (!this.dy.get() || (fbyVar = this.jc) == null) {
            return;
        }
        fbyVar.sya(false);
    }
}
