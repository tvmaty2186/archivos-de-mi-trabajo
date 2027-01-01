package com.bytedance.sdk.openadsdk.core.jc;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.yzp;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.facebook.imageutils.TiffUtil;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lt extends com.bytedance.sdk.component.jw.fby implements com.bytedance.sdk.openadsdk.core.jc.sya.InterfaceC0098sya {
    protected boolean dj;
    private long dy;
    private String ea;
    private hf fby;
    private com.bytedance.sdk.openadsdk.core.model.tn jc;
    private sya jw;
    AtomicBoolean lt;
    protected boolean lud;
    private int ok;
    private List<String> ry;
    private int syc;
    AtomicBoolean ul;
    private zb xkz;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface zb {
        View ycx();

        void ycx(int i2, int i3);

        void ycx(View view, int i2);

        void zb();
    }

    public lt(Context context) {
        super(context, com.bytedance.sdk.component.jw.fby.sya.DSP);
        this.dj = false;
        this.lud = false;
        this.lt = new AtomicBoolean(false);
        this.ul = new AtomicBoolean(false);
        this.ok = 0;
    }

    private void thx() {
        if (this.ry == null) {
            com.bytedance.sdk.openadsdk.dj.sya.zb(this.jc, this.ea, "dsp_html_success_url", (JSONObject) null);
        } else {
            com.bytedance.sdk.openadsdk.dj.sya.ycx(new com.bytedance.sdk.component.fby.zb.sya("dsp_html_error_url") { // from class: com.bytedance.sdk.openadsdk.core.jc.lt.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (lt.this.ry != null && lt.this.ul.compareAndSet(false, true)) {
                            JSONObject jSONObject = new JSONObject();
                            JSONArray jSONArray = new JSONArray();
                            Iterator it = lt.this.ry.iterator();
                            while (it.hasNext()) {
                                jSONArray.put((String) it.next());
                            }
                            jSONObject.put("url", jSONArray);
                            com.bytedance.sdk.openadsdk.dj.sya.zb(lt.this.jc, lt.this.ea, "dsp_html_error_url", jSONObject);
                            lt.this.ry = null;
                        }
                    } catch (Exception e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "f/09vRexZfCFSOFUiQbkew==", "Sfsj", 150);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.jw.fby
    public void dy() {
        this.jw.zb();
        super.dy();
    }

    public void htf() {
        this.lt.set(false);
        String strRc = this.jc.rc();
        if (TextUtils.isEmpty(strRc)) {
            return;
        }
        String strYcx = com.bytedance.sdk.openadsdk.core.xkz.lud.ycx(strRc);
        String str = TextUtils.isEmpty(strYcx) ? strRc : strYcx;
        this.ok = 0;
        ycx(null, str, "text/html", C.UTF8_NAME, null);
        this.dy = SystemClock.elapsedRealtime();
    }

    @Override // com.bytedance.sdk.component.jw.fby, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.dj) {
            this.jw.ycx(getWebView());
        }
    }

    @Override // com.bytedance.sdk.component.jw.fby, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.jw.ycx();
        super.onDetachedFromWindow();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rate", this.syc / 100.0f);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "f/09vRexZfCFSOFUiQY=", "VOAJkBe9as+FTvFPgxyXIVXqIoI=", 191);
        }
        com.bytedance.sdk.openadsdk.dj.sya.zb(this.jc, this.ea, "load_rate", jSONObject);
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i2) {
        super.onVisibilityChanged(view, i2);
        boolean z = i2 == 0;
        this.lud = z;
        this.jw.ycx(z);
    }

    public void uh() {
        zb zbVar = this.xkz;
        if (zbVar != null) {
            zbVar.zb();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("render_duration", SystemClock.elapsedRealtime() - this.dy);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "f/09vRexZfCFSOFUiQY=", "SesjkQauWtKDSdJOnw==", 259);
        }
        com.bytedance.sdk.openadsdk.dj.sya.zb(this.jc, this.ea, "render_html_success", jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.sya.InterfaceC0098sya
    public void ycx(String str) {
        boolean zYcx;
        if (TextUtils.isEmpty(str) || this.jc == null || !this.fby.zb()) {
            return;
        }
        int iYcx = oby.ycx(this.ea);
        View viewYcx = null;
        if (!com.bytedance.sdk.component.utils.pmi.ycx(str) && (this.jc.sjd() == null || TextUtils.isEmpty(this.jc.sjd().ycx()))) {
            com.bytedance.sdk.openadsdk.core.model.ry ryVar = new com.bytedance.sdk.openadsdk.core.model.ry();
            ryVar.ycx(str);
            this.jc.ycx(ryVar);
            str = null;
        }
        this.jc.dj(true);
        com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.jc;
        if (tnVar == null || tnVar.sjd() == null || TextUtils.isEmpty(this.jc.sjd().ycx())) {
            zYcx = false;
        } else {
            zYcx = yzp.ycx(getContext(), this.jc, iYcx, this.ea, true, (Map<String, Object>) null);
            if (!zYcx && !TextUtils.isEmpty(this.jc.sjd().zb())) {
                str = this.jc.sjd().zb();
                com.bytedance.sdk.openadsdk.dj.sya.ycx(this.jc, this.ea, "open_fallback_url", (Map<String, Object>) null);
            }
        }
        String str2 = str;
        if (!zYcx) {
            if (TextUtils.isEmpty(str2)) {
                return;
            } else {
                yzp.ycx(getContext(), this.jc, iYcx, (PAGNativeAd) null, (com.bytedance.sdk.openadsdk.core.dj.ycx) null, this.ea, true, str2);
            }
        }
        if (this.fby != null) {
            zb zbVar = this.xkz;
            if (zbVar != null) {
                viewYcx = zbVar.ycx();
                this.xkz.ycx(this, 2);
            }
            com.bytedance.sdk.openadsdk.core.model.ok okVarYcx = this.fby.ycx(getContext(), viewYcx);
            HashMap map = new HashMap();
            map.put("click_scence", 1);
            com.bytedance.sdk.openadsdk.dj.sya.ycx("click", this.jc, okVarYcx, this.ea, true, (Map<String, Object>) map, this.fby.zb() ? 1 : 2);
        }
        hf hfVar = this.fby;
        if (hfVar != null) {
            hfVar.ycx();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.sya.InterfaceC0098sya
    public void zb(String str) {
        if (this.ry == null) {
            this.ry = new ArrayList();
        }
        this.ry.add(str);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx extends com.bytedance.sdk.component.jw.fby.ycx {
        public static final Set<String> ycx = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.jc.lt.ycx.1
            {
                add(".jpeg");
                add(".png");
                add(".bmp");
                add(".gif");
                add(".jpg");
                add(".webp");
            }
        };
        com.bytedance.sdk.openadsdk.core.jc.sya.InterfaceC0098sya zb;

        public ycx(com.bytedance.sdk.openadsdk.core.jc.sya.InterfaceC0098sya interfaceC0098sya) {
            this.zb = interfaceC0098sya;
        }

        private void ycx(String str) {
            int iLastIndexOf;
            com.bytedance.sdk.openadsdk.core.jc.sya.InterfaceC0098sya interfaceC0098sya;
            if (!TextUtils.isEmpty(str) && (iLastIndexOf = str.lastIndexOf(".")) > 0) {
                if (!ycx.contains(str.substring(iLastIndexOf).toLowerCase()) || (interfaceC0098sya = this.zb) == null) {
                    return;
                }
                interfaceC0098sya.zb(str);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            com.bytedance.sdk.openadsdk.core.jc.sya.InterfaceC0098sya interfaceC0098sya = this.zb;
            if (interfaceC0098sya != null) {
                interfaceC0098sya.ycx();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceRequest == null || webResourceRequest.getUrl() == null) {
                return;
            }
            ycx(webResourceRequest.getUrl().toString());
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (webResourceRequest == null || webResourceResponse == null || webResourceRequest.getUrl() == null) {
                return;
            }
            if (webResourceRequest.isForMainFrame()) {
                ycx(webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode(), "");
            }
            ycx(webResourceRequest.getUrl().toString());
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            this.zb.ycx(str);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i2, String str, String str2) {
            super.onReceivedError(webView, i2, str, str2);
        }

        private void ycx(String str, int i2, String str2) {
            com.bytedance.sdk.openadsdk.core.jc.sya.InterfaceC0098sya interfaceC0098sya = this.zb;
            if (interfaceC0098sya != null) {
                interfaceC0098sya.ycx(106, i2);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class sya {
        protected int ycx = 0;
        private com.bytedance.sdk.openadsdk.core.xkz.lt zb = com.bytedance.sdk.openadsdk.core.xkz.lt.ycx();

        public void ycx(WebView webView) {
            if (webView != null && this.ycx == 0) {
                if (this.zb == null) {
                    this.zb = com.bytedance.sdk.openadsdk.core.xkz.lt.ycx();
                }
                this.zb.ycx(webView);
                this.zb.zb();
                this.ycx = 1;
            }
        }

        public void zb() {
            ycx();
        }

        public void ycx(boolean z) {
            com.bytedance.sdk.openadsdk.core.xkz.lt ltVar;
            if (this.ycx == 1 && z && (ltVar = this.zb) != null) {
                ltVar.sya();
                this.ycx = 3;
            }
        }

        public void ycx(@Nullable View view, @Nullable FriendlyObstructionPurpose friendlyObstructionPurpose) {
            com.bytedance.sdk.openadsdk.core.xkz.lt ltVar = this.zb;
            if (ltVar != null) {
                ltVar.ycx(view, friendlyObstructionPurpose);
            }
        }

        public void ycx() {
            com.bytedance.sdk.openadsdk.core.xkz.lt ltVar;
            int i2 = this.ycx;
            if (i2 != 0 && i2 != 4 && (ltVar = this.zb) != null) {
                ltVar.dj();
            }
            this.ycx = 4;
            this.zb = null;
        }
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar, zb zbVar, String str) {
        this.xkz = zbVar;
        this.jc = tnVar;
        this.ea = str;
        this.jw = new sya();
        this.fby = new hf(getContext());
        setWebViewClient(new ycx(this));
        setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.core.jc.lt.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i2) {
                lt.this.syc = i2;
                super.onProgressChanged(webView, i2);
                if (i2 >= 100) {
                    lt.this.ycx();
                }
            }
        });
        com.bytedance.sdk.component.utils.jw.zb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jc.lt.2
            @Override // java.lang.Runnable
            @SuppressLint({"ClickableViewAccessibility"})
            public void run() {
                WebView webView = lt.this.getWebView();
                if (webView != null) {
                    webView.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.jc.lt.2.1
                        @Override // android.view.View.OnTouchListener
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            lt.this.fby.onTouchEvent(motionEvent);
                            return false;
                        }
                    });
                }
            }
        });
    }

    public void ycx(@Nullable View view, @Nullable FriendlyObstructionPurpose friendlyObstructionPurpose) {
        this.jw.ycx(view, friendlyObstructionPurpose);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.sya.InterfaceC0098sya
    public void ycx(int i2, int i3) {
        zb zbVar = this.xkz;
        if (zbVar != null) {
            zbVar.ycx(i2, i3);
        }
        this.ok = i3;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error_code", i3);
            jSONObject.put("render_duration", SystemClock.elapsedRealtime() - this.dy);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "f/09vRexZfCFSOFUiQY=", "SesjkQauT8aJRg==", TiffUtil.TIFF_TAG_ORIENTATION);
        }
        com.bytedance.sdk.openadsdk.dj.sya.zb(this.jc, this.ea, "render_html_fail", jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.sya.InterfaceC0098sya
    public void ycx() {
        if (this.lt.compareAndSet(false, true)) {
            this.dj = true;
            this.jw.ycx(getWebView());
            this.jw.ycx(this.lud);
            uh();
            thx();
        }
    }
}
