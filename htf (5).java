package com.bytedance.sdk.openadsdk.component.reward.ycx;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.bhi;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.oby;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.l2c;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.http.HttpHost;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class htf implements com.bytedance.sdk.openadsdk.ry.jw {
    private ImageView dj;
    private volatile boolean fby;
    private int jc;
    private final zb jw;
    private com.bytedance.sdk.openadsdk.core.sya.ul lt;
    private boolean lud;
    private com.bytedance.sdk.component.jw.fby sya;
    private final AtomicBoolean ul = new AtomicBoolean(false);
    private final Activity ycx;
    private final tn zb;

    public htf(zb zbVar) {
        this.jw = zbVar;
        this.zb = zbVar.zb;
        this.ycx = zbVar.yzp;
    }

    private void dj() {
        this.sya.lt();
        ycx(this.sya);
        this.sya.setDisplayZoomControls(false);
        this.sya.setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.htf.3
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i2) {
                super.onProgressChanged(webView, i2);
                if (i2 == 100) {
                    htf.this.sya();
                }
            }
        });
        this.sya.setWebViewClient(new com.bytedance.sdk.component.jw.fby.ycx() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.htf.4
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                htf.this.sya();
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (webResourceRequest.isForMainFrame()) {
                    htf.this.ycx(webResourceResponse.getStatusCode(), webResourceRequest.getUrl() != null ? webResourceRequest.getUrl().toString() : null);
                }
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (htf.this.ycx(str)) {
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.ry.jw
    public void sya(int i2) {
        int i3 = this.jc;
        if (i3 == 0 && i2 > 0) {
            this.zb.rg().ycx().jw(this.jw.thx.ry());
        } else if (i3 > 0 && i2 == 0) {
            this.zb.rg().ycx().fby(this.jw.thx.ry());
        }
        this.jc = i2;
    }

    public void ycx() {
        DeviceUtils.AudioInfoReceiver.ycx(this);
        this.jc = DeviceUtils.ul();
        if (this.zb.rg() != null) {
            this.lt = new com.bytedance.sdk.openadsdk.core.sya.ul("VAST_END_CARD", this.zb.rg()) { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.htf.1
            };
            com.bytedance.sdk.openadsdk.core.xkz.sya syaVarSya = this.zb.rg().sya();
            if (syaVarSya != null) {
                String strDj = syaVarSya.dj();
                if (!TextUtils.isEmpty(strDj)) {
                    this.lud = true;
                    this.dj = (ImageView) this.jw.ifb.findViewById(com.bytedance.sdk.openadsdk.utils.wie.jc);
                    ycx(syaVarSya.ycx(), syaVarSya.zb());
                    com.bytedance.sdk.openadsdk.jc.dj.ycx(strDj).ycx(syaVarSya.ycx()).zb(syaVarSya.zb()).lud(dc.lt(com.bytedance.sdk.openadsdk.core.pmi.ycx())).dj(dc.dj(com.bytedance.sdk.openadsdk.core.pmi.ycx())).sya(1).ycx(new com.bytedance.sdk.openadsdk.jc.zb(this.zb, strDj, new ycx(this.dj, strDj, this, this.ul)));
                    return;
                }
                com.bytedance.sdk.component.jw.fby fbyVar = (com.bytedance.sdk.component.jw.fby) this.jw.ifb.findViewById(com.bytedance.sdk.openadsdk.utils.wie.ea);
                this.sya = fbyVar;
                if (fbyVar == null) {
                    return;
                }
                dj();
                String strSya = syaVarSya.sya();
                if (strSya != null) {
                    this.lud = true;
                    if (strSya.startsWith(HttpHost.DEFAULT_SCHEME_NAME)) {
                        this.sya.a_(strSya);
                        return;
                    }
                    String strYcx = com.bytedance.sdk.openadsdk.core.xkz.lud.ycx(strSya);
                    String str = TextUtils.isEmpty(strYcx) ? strSya : strYcx;
                    this.sya.setDefaultTextEncodingName("UTF -8");
                    this.sya.ycx(null, str, "text/html", C.UTF8_NAME, null);
                }
            }
        }
    }

    public void zb() {
        DeviceUtils.AudioInfoReceiver.zb(this);
        com.bytedance.sdk.component.jw.fby fbyVar = this.sya;
        if (fbyVar != null) {
            oby.ycx(fbyVar.getWebView());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sya() {
        ycx(Integer.MAX_VALUE, (String) null);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx implements com.bytedance.sdk.component.lud.dy {
        private final AtomicBoolean dj;
        private final WeakReference<htf> sya;
        private final WeakReference<ImageView> ycx;
        private final String zb;

        public ycx(ImageView imageView, String str, htf htfVar, AtomicBoolean atomicBoolean) {
            this.ycx = new WeakReference<>(imageView);
            this.zb = str;
            this.sya = new WeakReference<>(htfVar);
            this.dj = atomicBoolean;
        }

        @Override // com.bytedance.sdk.component.lud.dy
        public void ycx(com.bytedance.sdk.component.lud.ea eaVar) {
            htf htfVar;
            ImageView imageView = this.ycx.get();
            if (imageView == null || (htfVar = this.sya.get()) == null || eaVar == null) {
                return;
            }
            Object objZb = eaVar.zb();
            if (objZb == null) {
                htfVar.ycx(-1, this.zb);
                return;
            }
            if (objZb instanceof Bitmap) {
                imageView.setImageBitmap((Bitmap) objZb);
            } else if (objZb instanceof Drawable) {
                if (Build.VERSION.SDK_INT >= 28 && l2c.r(objZb)) {
                    l2c.d(objZb).start();
                }
                imageView.setImageDrawable((Drawable) objZb);
            }
            this.dj.set(true);
            htfVar.sya();
        }

        @Override // com.bytedance.sdk.component.lud.dy
        public void ycx(int i2, String str, @Nullable Throwable th) {
            htf htfVar;
            ImageView imageView = this.ycx.get();
            if (imageView == null || (htfVar = this.sya.get()) == null) {
                return;
            }
            imageView.setVisibility(8);
            htfVar.ycx(-2, this.zb);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(final int i2, final String str) {
        if (this.fby) {
            return;
        }
        this.fby = true;
        if (i2 == Integer.MAX_VALUE) {
            tn tnVar = this.zb;
            com.bytedance.sdk.openadsdk.dj.sya.zb(tnVar, tnVar.lud(), "load_vast_endcard_success", (JSONObject) null);
        } else {
            com.bytedance.sdk.openadsdk.dj.sya.ycx(new com.bytedance.sdk.component.fby.zb.sya("load_vast_endcard_fail") { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.htf.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("reason_code", i2);
                        jSONObject.put("error_code", i2);
                        String str2 = str;
                        if (str2 != null) {
                            jSONObject.put("url", str2);
                        }
                        com.bytedance.sdk.openadsdk.dj.sya.zb(htf.this.zb, htf.this.zb.lud(), "load_vast_endcard_fail", jSONObject);
                    } catch (Exception e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "be8+gSaybeSBWNNwjR+hL178acc=", "Sfsj", 151);
                    }
                }
            });
        }
    }

    private void ycx(com.bytedance.sdk.component.jw.fby fbyVar) {
        if (bhi.zb()) {
            return;
        }
        fbyVar.setVerticalScrollBarEnabled(false);
        fbyVar.setHorizontalScrollBarEnabled(false);
        fbyVar.setMixedContentMode(0);
        fbyVar.setJavaScriptEnabled(true);
        fbyVar.setJavaScriptCanOpenWindowsAutomatically(true);
        fbyVar.setDomStorageEnabled(true);
        fbyVar.setDatabaseEnabled(true);
        fbyVar.setCacheMode(-1);
        fbyVar.setAllowFileAccess(false);
        fbyVar.setSupportZoom(true);
        fbyVar.setBuiltInZoomControls(true);
        fbyVar.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        fbyVar.setUseWideViewPort(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ycx(String str) {
        tn tnVar;
        if (str == null || (tnVar = this.zb) == null || tnVar.rg() == null || this.lt == null) {
            return false;
        }
        this.zb.rg().lt(str);
        this.lt.onClick(this.sya);
        return true;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void ycx(int i2, int i3) {
        if (i2 == 0 || i3 == 0 || this.dj == null) {
            return;
        }
        int iDj = dc.dj((Context) this.ycx);
        int iLt = dc.lt(this.ycx);
        float f = i2 / i3;
        float f2 = iDj;
        if (f <= f2 / iLt) {
            iDj = (int) Math.ceil(f2 * f);
        } else {
            iLt = (int) Math.ceil(f2 / f);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.dj.getLayoutParams();
        layoutParams.width = iDj;
        layoutParams.height = iLt;
        layoutParams.gravity = 17;
        this.dj.setLayoutParams(layoutParams);
        this.dj.setOnClickListener(this.lt);
        this.dj.setOnTouchListener(this.lt);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean ycx(wie wieVar) {
        com.bytedance.sdk.openadsdk.core.xkz.sya syaVarSya;
        if (!this.lud) {
            return false;
        }
        if (this.dj != null && this.ul.get()) {
            this.dj.setVisibility(0);
        } else {
            com.bytedance.sdk.component.jw.fby fbyVar = this.sya;
            if (fbyVar != null) {
                fbyVar.setVisibility(0);
                if (this.sya.getWebView() != null) {
                    this.sya.getWebView().setOnTouchListener(this.lt);
                }
            }
        }
        tn tnVar = this.zb;
        if (tnVar == null || tnVar.rg() == null || (syaVarSya = this.zb.rg().sya()) == null) {
            return true;
        }
        syaVarSya.zb(wieVar != null ? wieVar.ry() : -1L);
        return true;
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.sya.lud ludVar) {
        com.bytedance.sdk.openadsdk.core.sya.ul ulVar = this.lt;
        if (ulVar != null) {
            ulVar.ycx(ludVar);
        }
    }
}
