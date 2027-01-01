package com.bytedance.sdk.openadsdk.component.reward.ycx;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.utils.bhi;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.kgy;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.dv9;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class pmi implements com.bytedance.sdk.openadsdk.ry.jw {
    private com.bytedance.sdk.openadsdk.core.widget.ycx.lud aeu;
    private final com.bytedance.sdk.openadsdk.component.reward.ycx.zb av;
    private int dc;
    com.bytedance.sdk.openadsdk.dj.ry dj;
    private com.bytedance.sdk.openadsdk.common.lud duz;
    private long dv;
    private int ea;
    private View htf;
    private boolean ifb;
    private final String jc;
    private boolean kgy;
    private boolean lv;
    private boolean mp;
    private long oby;
    private final boolean ok;
    private boolean pmi;
    private boolean rmy;
    private int ry;
    protected String sya;
    private com.bytedance.sdk.component.jw.fby syc;
    private View thx;
    private float tn;
    private com.bytedance.sdk.openadsdk.core.widget.ycx.lt.ycx uf;
    private boolean uh;
    private boolean ui;
    protected com.bytedance.sdk.openadsdk.dj.dj.lud ul;
    private com.bytedance.sdk.openadsdk.xkz.dj uz;
    private float wwx;
    private int xkz;
    private ILoader xym;
    kgy ycx;
    private String yi;
    private boolean yzp;
    protected boolean zb = true;
    private boolean dy = false;
    private final AtomicBoolean wie = new AtomicBoolean(true);
    int lud = 0;
    String lt = "";
    boolean fby = false;
    private SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> oty = new SparseArray<>();
    private boolean hf = true;
    private float tru = -1.0f;
    private float bhi = -1.0f;
    private boolean rmf = false;
    private long xz = 0;
    private long dwi = -1;
    private volatile int nji = 0;
    private int sz = -1;
    private volatile int rl = 0;
    private volatile int zr = 0;
    private long bba = 0;
    public boolean jw = false;
    private int hpv = -1;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface zb {
        void ycx(WebView webView, String str);
    }

    public pmi(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        this.av = zbVar;
        this.jc = zbVar.lud;
        this.ok = zbVar.dj;
    }

    private com.bytedance.sdk.openadsdk.dj.dj.lud kgy() {
        return new com.bytedance.sdk.openadsdk.dj.uh(2, this.ok ? "rewarded_video" : "fullscreen_interstitial_ad", this.av.zb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rmy() {
        this.rmy = true;
        this.ui = false;
        this.av.nji.removeMessages(600);
        this.av.nji.removeMessages(Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE);
        this.av.nji.removeMessages(DescriptorProtos$Edition.EDITION_LEGACY_VALUE);
        this.av.xz.dj(false);
        this.av.dy.set(true);
        this.av.ur.ry();
        tn tnVar = this.av.zb;
        tnVar.mqm();
        if (tnVar.mqm() || !oby.fby(av.ycx(tnVar))) {
            return;
        }
        View viewJc = this.av.kgy.jc();
        View.OnClickListener onClickListener = (View.OnClickListener) viewJc.getTag(viewJc.getId());
        if (onClickListener != null) {
            ycx ycxVar = new ycx(this.av, viewJc, onClickListener);
            viewJc.setOnClickListener(ycxVar);
            viewJc.setOnTouchListener(ycxVar);
        }
    }

    public static /* synthetic */ int ry(pmi pmiVar) {
        int i2 = pmiVar.zr;
        pmiVar.zr = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int xkz(pmi pmiVar) {
        int i2 = pmiVar.nji;
        pmiVar.nji = i2 + 1;
        return i2;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void ycx(String str, final zb zbVar) {
        com.bytedance.sdk.component.jw.fby fbyVar;
        final tn tnVar = this.av.zb;
        com.bytedance.sdk.component.jw.fby fbyVar2 = this.syc;
        if (fbyVar2 != null && fbyVar2.getWebView() != null) {
            com.bytedance.sdk.openadsdk.dj.ry ryVarZb = new com.bytedance.sdk.openadsdk.dj.ry(tnVar, this.syc.getWebView(), new com.bytedance.sdk.openadsdk.dj.ok() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.pmi.11
                @Override // com.bytedance.sdk.openadsdk.dj.ok
                public void ycx(int i2) {
                    if (TextUtils.isEmpty(pmi.this.yi)) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.dj.sya.ycx.ycx(pmi.this.dc, pmi.this.nji, pmi.this.zr, pmi.this.rl - pmi.this.zr, tnVar, "landingpage_endcard", i2);
                }
            }, this.sz).zb(true);
            this.dj = ryVarZb;
            this.uf = ryVarZb.ycx;
            ryVarZb.ycx(ok() ? "landingpage_endcard" : str);
            this.dj.zb(this.jc);
            this.dj.sya(true);
            this.syc.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.pmi.12
                @Override // android.view.View.OnScrollChangeListener
                public void onScrollChange(View view, int i2, int i3, int i4, int i5) {
                    com.bytedance.sdk.openadsdk.dj.ry ryVar = pmi.this.dj;
                    if (ryVar != null) {
                        ryVar.zb(i3);
                    }
                }
            });
            jw jwVar = this.av.tn;
            if (jwVar != null) {
                this.dj.ycx(jwVar.ycx());
            }
            com.bytedance.sdk.openadsdk.common.lud ludVarYcx = oby.ycx(tnVar, this.syc, this.av.yzp, this.jc);
            this.duz = ludVarYcx;
            if (ludVarYcx != null) {
                ludVarYcx.ycx(ok() ? "landingpage_endcard" : str);
            }
            if (ok()) {
                oby.ycx(tnVar, this.syc);
            }
            this.uz = new com.bytedance.sdk.openadsdk.xkz.dj(this.dj);
            com.bytedance.sdk.openadsdk.core.widget.ycx.lud ludVar = new com.bytedance.sdk.openadsdk.core.widget.ycx.lud(com.bytedance.sdk.openadsdk.core.pmi.ycx(), this.ycx, tnVar.m336if(), this.duz, this.dj, tnVar.kt()) { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.pmi.2
                @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str2) {
                    super.onPageFinished(webView, str2);
                    pmi.this.lv = false;
                    pmi.this.pmi = true;
                    pmi pmiVar = pmi.this;
                    pmiVar.ycx(100, pmiVar.av.dwi);
                    if (pmi.this.av.rmf.htf()) {
                        View viewJc = pmi.this.av.kgy.jc();
                        if (viewJc instanceof com.bytedance.sdk.openadsdk.core.lt.dj) {
                            ((com.bytedance.sdk.openadsdk.core.lt.dj) viewJc).setImageResource(wwx.dj(pmi.this.av.oby, "tt_skip_btn"));
                        }
                    }
                    DeviceUtils.AudioInfoReceiver.ycx(pmi.this);
                    pmi.this.hpv = DeviceUtils.ul();
                    com.bytedance.sdk.openadsdk.dj.dj.lud ludVar2 = pmi.this.ul;
                    if (ludVar2 != null) {
                        ludVar2.lud();
                    }
                    com.bytedance.sdk.openadsdk.component.reward.ycx.zb unused = pmi.this.av;
                    zb zbVar2 = zbVar;
                    if (zbVar2 != null) {
                        zbVar2.ycx(webView, str2);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
                public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                    super.onPageStarted(webView, str2, bitmap);
                    com.bytedance.sdk.openadsdk.dj.dj.lud ludVar2 = pmi.this.ul;
                    if (ludVar2 != null) {
                        ludVar2.dj();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
                @TargetApi(23)
                public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                    super.onReceivedError(webView, webResourceRequest, webResourceError);
                    if (webResourceError != null && webResourceRequest != null && webResourceRequest.getUrl() != null) {
                        Log.i("TTAD.RFWVM", "onReceivedError WebResourceError : description=" + ((Object) webResourceError.getDescription()) + "  url =" + webResourceRequest.getUrl().toString());
                    }
                    if (webResourceRequest == null || webResourceRequest.getUrl() == null || !pmi.this.ycx(webResourceRequest.getUrl().toString())) {
                        if (webResourceError != null && webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                            com.bytedance.sdk.openadsdk.component.reward.ycx.zb unused = pmi.this.av;
                            webResourceError.getErrorCode();
                            String.valueOf(webResourceError.getDescription());
                            String.valueOf(webResourceRequest.getUrl());
                        }
                        if (webResourceRequest == null || webResourceRequest.isForMainFrame()) {
                            pmi.this.wie.set(false);
                            pmi.this.lv = false;
                            pmi.this.ycx(webResourceError != null ? webResourceError.getErrorCode() : -1, pmi.this.av.dwi);
                        }
                        if (pmi.this.ul != null) {
                            try {
                                JSONObject jSONObject = new JSONObject();
                                if (webResourceError != null) {
                                    jSONObject.put("code", webResourceError.getErrorCode());
                                    jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, webResourceError.getDescription());
                                }
                                pmi.this.ul.ycx(jSONObject);
                            } catch (JSONException e) {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuBYjiepLUzDLJsCu2zVxBuH", "VOAfkAC5YNGFTvJPnh6y", 809);
                            }
                        }
                        if (webResourceError != null) {
                            pmi.this.lud = webResourceError.getErrorCode();
                            pmi.this.lt = String.valueOf(webResourceError.getDescription());
                        }
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
                @TargetApi(21)
                public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                    com.bytedance.sdk.openadsdk.component.reward.ycx.zb unused = pmi.this.av;
                    webResourceRequest.isForMainFrame();
                    webResourceRequest.getUrl();
                    webResourceResponse.getStatusCode();
                    if (webResourceRequest.getUrl() != null) {
                        Log.i("TTAD.RFWVM", "onReceivedHttpError:url =" + webResourceRequest.getUrl().toString());
                    }
                    if (webResourceRequest.isForMainFrame()) {
                        pmi.this.wie.set(false);
                        pmi.this.lv = false;
                        pmi.this.lud = webResourceResponse.getStatusCode();
                        pmi pmiVar = pmi.this;
                        pmiVar.lt = "onReceivedHttpError";
                        pmiVar.ycx(pmiVar.lud, pmiVar.av.dwi);
                    }
                    if (pmi.this.ul != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("code", webResourceResponse.getStatusCode());
                            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, webResourceResponse.getReasonPhrase());
                            pmi.this.ul.ycx(jSONObject);
                        } catch (JSONException e) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuBYjiepLUzDLJsCu2zVxBuH", "VOAfkAC5YNGFTv9JmAGFOknhPw==", 859);
                        }
                    }
                    super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
                public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    super.onReceivedSslError(webView, sslErrorHandler, sslError);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView webView, String str2) {
                    try {
                        if (TextUtils.isEmpty(pmi.this.yi)) {
                            return super.shouldInterceptRequest(webView, str2);
                        }
                        pmi.ea(pmi.this);
                        WebResourceResponseModel webResourceResponseModelYcx = com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx(pmi.this.xym, pmi.this.yi, str2);
                        if (webResourceResponseModelYcx != null && webResourceResponseModelYcx.getWebResourceResponse() != null) {
                            pmi.ry(pmi.this);
                            return webResourceResponseModelYcx.getWebResourceResponse();
                        }
                        if (webResourceResponseModelYcx != null && webResourceResponseModelYcx.getMsg() == 2) {
                            pmi.xkz(pmi.this);
                        }
                        return super.shouldInterceptRequest(webView, str2);
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuBYjiepLUzDLJsCu2zVxBuH", "SOYigA+4QMmUT8VeiQG0Gl7/OJAQqA==", 725);
                        com.bytedance.sdk.component.utils.htf.ycx("TTAD.RFWVM", "shouldInterceptRequest url error", th);
                        return super.shouldInterceptRequest(webView, str2);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
                @TargetApi(21)
                public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                    try {
                        return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuBYjiepLUzDLJsCu2zVxBuH", "SOYigA+4QMmUT8VeiQG0Gl7/OJAQqA==", 736);
                        com.bytedance.sdk.component.utils.htf.ycx("TTAD.RFWVM", "shouldInterceptRequest error1", th);
                        return super.shouldInterceptRequest(webView, webResourceRequest);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
                public void onReceivedError(WebView webView, int i2, String str2, String str3) {
                    super.onReceivedError(webView, i2, str2, str3);
                }
            };
            this.aeu = ludVar;
            this.syc.setWebViewClient(ludVar);
            this.aeu.ycx(tnVar);
            this.aeu.ycx(this.ok ? "rewarded_video" : "fullscreen_interstitial_ad");
            if (tnVar.kt() && (fbyVar = this.syc) != null && fbyVar.getWebView() != null) {
                this.syc.getWebView().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.pmi.3
                    private final int sya = com.bytedance.sdk.openadsdk.core.pmi.zb();

                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        int i2;
                        com.bytedance.sdk.openadsdk.dj.ry ryVar = pmi.this.dj;
                        if (ryVar != null) {
                            ryVar.ycx(motionEvent);
                        }
                        if (pmi.this.duz != null) {
                            pmi.this.duz.ycx(motionEvent);
                        }
                        if (pmi.this.uz != null) {
                            pmi.this.uz.ycx();
                        }
                        try {
                            int actionMasked = motionEvent.getActionMasked();
                            if (actionMasked != 0) {
                                int i3 = 3;
                                if (actionMasked == 1) {
                                    i2 = i3;
                                } else if (actionMasked != 2) {
                                    i3 = actionMasked != 3 ? -1 : 4;
                                    i2 = i3;
                                } else {
                                    float rawX = motionEvent.getRawX();
                                    float rawY = motionEvent.getRawY();
                                    if (Math.abs(rawX - pmi.this.wwx) >= this.sya || Math.abs(rawY - pmi.this.tn) >= this.sya) {
                                        pmi.this.hf = false;
                                    }
                                    pmi.this.tru += Math.abs(motionEvent.getX() - pmi.this.wwx);
                                    pmi.this.bhi += Math.abs(motionEvent.getY() - pmi.this.tn);
                                    i2 = (System.currentTimeMillis() - pmi.this.dv <= 200 || (pmi.this.tru <= 8.0f && pmi.this.bhi <= 8.0f)) ? 2 : 1;
                                }
                            } else {
                                pmi.this.hf = true;
                                pmi.this.oty = new SparseArray();
                                pmi.this.wwx = motionEvent.getRawX();
                                pmi.this.tn = motionEvent.getRawY();
                                pmi.this.dv = System.currentTimeMillis();
                                try {
                                    long landingPageClickBegin = pmi.this.syc.getLandingPageClickBegin();
                                    if (landingPageClickBegin > 0 && landingPageClickBegin < pmi.this.dv) {
                                        pmi.this.dv = landingPageClickBegin;
                                        pmi.this.syc.setLandingPageClickBegin(-1L);
                                    }
                                } catch (Exception e) {
                                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuBYjiepLUzDLJsCu2zVxBuG", "VOAZmha/YQ==", 948);
                                }
                                pmi.this.tru = -1.0f;
                                pmi.this.bhi = -1.0f;
                                i2 = 0;
                            }
                            pmi.this.oty.put(motionEvent.getActionMasked(), new com.bytedance.sdk.openadsdk.core.sya.sya.ycx(i2, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
                            if (motionEvent.getAction() == 1 && com.bytedance.sdk.openadsdk.core.model.htf.ul(pmi.this.av.zb) && pmi.this.av.dwi != null) {
                                pmi.this.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.pmi.3.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        pmi.this.av.dwi.lv();
                                    }
                                });
                            }
                            if (motionEvent.getAction() != 1 || view.getVisibility() != 0 || Float.valueOf(view.getAlpha()).intValue() != 1) {
                                return false;
                            }
                            if ((pmi.this.dy && !com.bytedance.sdk.openadsdk.core.model.htf.ea(tnVar)) || !pmi.this.hf) {
                                return false;
                            }
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("down_x", pmi.this.wwx);
                            jSONObject.put("down_y", pmi.this.tn);
                            jSONObject.put("down_time", pmi.this.dv);
                            jSONObject.put("up_x", motionEvent.getRawX());
                            jSONObject.put("up_y", motionEvent.getRawY());
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            try {
                                long landingPageClickEnd = pmi.this.syc.getLandingPageClickEnd();
                                if (landingPageClickEnd > 0 && landingPageClickEnd < jCurrentTimeMillis) {
                                    try {
                                        pmi.this.syc.setLandingPageClickEnd(-1L);
                                        jCurrentTimeMillis = landingPageClickEnd;
                                    } catch (Exception e2) {
                                        e = e2;
                                        jCurrentTimeMillis = landingPageClickEnd;
                                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuBYjiepLUzDLJsCu2zVxBuG", "VOAZmha/YQ==", 1008);
                                    }
                                }
                            } catch (Exception e3) {
                                e = e3;
                            }
                            jSONObject.put("up_time", jCurrentTimeMillis);
                            int[] iArr = new int[2];
                            pmi pmiVar = pmi.this;
                            pmiVar.thx = pmiVar.av.ifb.findViewById(520093713);
                            if (pmi.this.thx != null) {
                                pmi.this.thx.getLocationOnScreen(iArr);
                                jSONObject.put("button_x", iArr[0]);
                                jSONObject.put("button_y", iArr[1]);
                                jSONObject.put("button_width", pmi.this.thx.getWidth());
                                jSONObject.put("button_height", pmi.this.thx.getHeight());
                            }
                            if (pmi.this.htf != null) {
                                int[] iArr2 = new int[2];
                                pmi.this.htf.getLocationOnScreen(iArr2);
                                jSONObject.put("ad_x", iArr2[0]);
                                jSONObject.put("ad_y", iArr2[1]);
                                jSONObject.put(TJAdUnitConstants.String.WIDTH, pmi.this.htf.getWidth());
                                jSONObject.put(TJAdUnitConstants.String.HEIGHT, pmi.this.htf.getHeight());
                            }
                            jSONObject.put("toolType", motionEvent.getToolType(0));
                            jSONObject.put("deviceId", motionEvent.getDeviceId());
                            jSONObject.put("source", motionEvent.getSource());
                            jSONObject.put("ft", com.bytedance.sdk.openadsdk.core.model.ok.ycx(pmi.this.oty, com.bytedance.sdk.openadsdk.core.jc.zb().ycx() ? 1 : 2));
                            jSONObject.put("user_behavior_type", pmi.this.hf ? 1 : 2);
                            jSONObject.put("click_scence", 2);
                            if (pmi.this.aeu != null) {
                                pmi.this.aeu.zb(jSONObject);
                            }
                            if (pmi.this.dy || com.bytedance.sdk.openadsdk.core.model.htf.jc(tnVar)) {
                                return false;
                            }
                            boolean z = pmi.this.ok;
                            tn tnVar2 = tnVar;
                            if (z) {
                                com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar2, "rewarded_video", "click", jSONObject);
                            } else {
                                com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar2, "fullscreen_interstitial_ad", "click", jSONObject);
                            }
                            pmi.this.dy = true;
                            return false;
                        } catch (Throwable th) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuBYjiepLUzDLJsCu2zVxBuG", "VOAZmha/YQ==", 1058);
                            Log.e("TTAD.RFWVM", "TouchRecordTool onTouch error", th);
                            return false;
                        }
                    }
                });
            }
            com.bytedance.sdk.component.jw.fby fbyVar3 = this.syc;
            if (fbyVar3 != null) {
                fbyVar3.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.ycx.dj(this.ycx, this.dj, this.duz) { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.pmi.4
                    @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.dj, android.webkit.WebChromeClient
                    public void onProgressChanged(WebView webView, int i2) {
                        super.onProgressChanged(webView, i2);
                    }
                });
            }
            ycx(this.syc);
            this.syc.setBackgroundColor(-1);
        }
        com.bytedance.sdk.openadsdk.xkz.dj djVar = this.uz;
        if (djVar != null) {
            this.aeu.ycx(djVar);
        }
    }

    public boolean aeu() {
        return this.rmy;
    }

    public boolean av() {
        com.bytedance.sdk.component.jw.fby fbyVar = this.syc;
        return fbyVar == null || fbyVar.getWebView() == null;
    }

    public void dj(boolean z) {
        if (av.zb(this.av.zb)) {
            return;
        }
        lud(z);
    }

    public void dy() {
        com.bytedance.sdk.component.jw.fby fbyVar = this.syc;
        if (fbyVar != null) {
            fbyVar.syc();
        }
        if (this.dwi > 0) {
            this.oby = (SystemClock.elapsedRealtime() - this.dwi) + this.oby;
            this.dwi = 0L;
        }
        kgy kgyVar = this.ycx;
        if (kgyVar != null) {
            kgyVar.zb(false);
            zb(this.ycx, false);
            ycx(this.ycx, true, false);
        }
    }

    public void ea() {
        com.bytedance.sdk.component.jw.fby fbyVar = this.syc;
        if (fbyVar != null) {
            bhi.ycx(fbyVar);
        }
        tn tnVar = this.av.zb;
        long j = this.oby;
        if (j > 0) {
            if (this.dwi > 0) {
                this.oby = (SystemClock.elapsedRealtime() - this.dwi) + j;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("endcard_overlay_render_type", tn.sya(tnVar) ? 7 : 0);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuBYjiepLUzDLJsCu2zV", "VOAJkBCoe8iZ", EventTypeExtended.EVENT_TYPE_EXTENDED_THIRD_QUARTILE_VALUE);
            }
            com.bytedance.sdk.openadsdk.dj.sya.ycx(this.av.zb, this.jc, "second_endcard_duration", jSONObject, this.oby);
        }
        this.syc = null;
        if (this.ul != null && !com.bytedance.sdk.openadsdk.core.model.htf.dj(tnVar) && !com.bytedance.sdk.openadsdk.core.model.htf.fby(tnVar) && !tn.sya(tnVar)) {
            this.ul.ycx(true);
            this.ul.ea();
        }
        kgy kgyVar = this.ycx;
        if (kgyVar != null) {
            kgyVar.xkz();
        }
        com.bytedance.sdk.openadsdk.dj.ry ryVar = this.dj;
        if (ryVar != null) {
            ryVar.dj(tnVar.kt());
            this.dj = null;
        }
        com.bytedance.sdk.openadsdk.xkz.dj djVar = this.uz;
        if (djVar != null) {
            djVar.sya();
        }
        DeviceUtils.AudioInfoReceiver.zb(this);
    }

    public boolean hf() {
        kgy kgyVar = this.ycx;
        if (kgyVar == null) {
            return false;
        }
        return kgyVar.ea();
    }

    public boolean htf() {
        boolean zSya = tn.sya(this.av.zb);
        boolean z = this.kgy;
        if (zSya) {
            return z && !this.ifb && this.av.aeu.ok();
        }
        return z && !this.ifb && this.wie.get() && this.pmi;
    }

    public void jc() {
        com.bytedance.sdk.openadsdk.activity.single.fby fbyVar;
        tn tnVar = this.av.zb;
        String strFby = tnVar.fby();
        if (!TextUtils.isEmpty(strFby) && (fbyVar = this.av.uu) != null && (fbyVar.yzp() || this.av.uu.nji().oty())) {
            this.sya = strFby;
        } else if (av.lud(tnVar)) {
            com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb zbVarCi = tnVar.ci();
            if (zbVarCi != null) {
                this.sya = zbVarCi.ok();
            }
        } else {
            this.sya = av.ok(tnVar);
        }
        tnVar.ok(this.sya);
        String strYcx = ycx(this.sya, tnVar, this.ea, this.xkz, this.ry);
        this.sya = strYcx;
        if (TextUtils.isEmpty(strYcx)) {
            return;
        }
        this.kgy = this.sya.contains("use_second_endcard=1");
    }

    public void lt() {
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.av;
        tn tnVar = zbVar.zb;
        if (TextUtils.isEmpty(tn.ycx(zbVar.oby, tnVar))) {
            if (tnVar != null && !tnVar.ifb() && this.xym == null && ok()) {
                this.yi = tnVar.dw();
                this.xym = com.bytedance.sdk.openadsdk.ul.zb.ycx().zb();
                int iYcx = com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx(this.xym, this.yi);
                this.dc = iYcx;
                this.sz = iYcx > 0 ? 2 : 0;
                if (!TextUtils.isEmpty(this.yi)) {
                    com.bytedance.sdk.openadsdk.dj.ry ryVar = this.dj;
                    if (ryVar != null) {
                        ryVar.ycx(this.sz);
                    }
                    com.bytedance.sdk.openadsdk.dj.sya.ycx.ycx(this.bba, tnVar, "landingpage_endcard", this.xym, this.yi);
                }
            }
            if ((!TextUtils.isEmpty(this.sya) && this.sya.contains("play.google.com/store")) || ((tnVar != null && !tnVar.xym() && com.bytedance.sdk.openadsdk.core.model.htf.jw(tnVar)) || com.bytedance.sdk.openadsdk.core.model.htf.fby(tnVar))) {
                this.fby = true;
                return;
            }
            if (this.zb) {
                boolean z = this.av.aq;
                if (this.syc == null || ((!z && TextUtils.isEmpty(this.sya)) || !tn.zb(tnVar))) {
                    if (tn.sya(tnVar)) {
                        this.av.aeu.sya();
                    }
                } else {
                    if (this.lv) {
                        return;
                    }
                    String strL = dv9.l(new StringBuilder(), this.sya, "&is_pre_render=1");
                    com.bytedance.sdk.openadsdk.dj.ry ryVar2 = this.dj;
                    if (ryVar2 != null) {
                        ryVar2.dj();
                    }
                    com.bytedance.sdk.openadsdk.utils.tn.ycx(this.syc, strL);
                    this.lv = true;
                }
            }
        }
    }

    public void lud() {
        if (av.lud(this.av.zb) && this.av.tx) {
            return;
        }
        lt();
    }

    public boolean ok() {
        String str = this.sya;
        if (str == null) {
            return false;
        }
        try {
            return Uri.parse(str).getQueryParameterNames().contains("show_landingpage");
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuBYjiepLUzDLJsCu2zV", "Uv0ImwefaNWEf8RYoBCuLFLgKqUCu2zykkY=", 1102);
            return false;
        }
    }

    public void oty() {
        com.bytedance.sdk.openadsdk.dj.dj.lud ludVar = this.ul;
        if (ludVar != null) {
            ludVar.jw();
        }
    }

    public void rmf() {
        com.bytedance.sdk.openadsdk.dj.ry ryVar = this.dj;
        if (ryVar != null) {
            ryVar.lud();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ry.jw
    public void sya(int i2) {
        int i3 = this.hpv;
        if (i3 <= 0 && i2 > 0) {
            dj(false);
        } else if (i3 > 0 && i2 == 0) {
            dj(true);
        }
        this.hpv = i2;
    }

    public void syc() {
        com.bytedance.sdk.openadsdk.dj.dj.lud ludVar = this.ul;
        if (ludVar != null) {
            ludVar.fby();
        }
        com.bytedance.sdk.openadsdk.dj.ry ryVar = this.dj;
        if (ryVar != null) {
            ryVar.fby();
        }
    }

    public void thx() {
        com.bytedance.sdk.openadsdk.dj.dj.lud ludVar = this.ul;
        if (ludVar != null) {
            ludVar.ul();
        }
    }

    public void tn() {
        com.bytedance.sdk.openadsdk.dj.ry ryVar = this.dj;
        if (ryVar != null) {
            ryVar.ycx(System.currentTimeMillis());
        }
    }

    public boolean tru() {
        this.wie.get();
        return this.pmi && this.wie.get();
    }

    public void ul() {
        this.ycx.ycx("showPlayableEndCardOverlay", (JSONObject) null);
        this.av.nji.sendEmptyMessageDelayed(600, 1000L);
        this.av.nji.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.pmi.10
            @Override // java.lang.Runnable
            public void run() {
                pmi.this.rmy();
            }
        }, 1000L);
    }

    public void wie() {
        com.bytedance.sdk.component.jw.fby fbyVar = this.syc;
        if (fbyVar != null) {
            fbyVar.ry();
        }
        if (this.dwi == 0) {
            this.dwi = SystemClock.elapsedRealtime();
        }
        tn tnVar = this.av.zb;
        kgy kgyVar = this.ycx;
        if (kgyVar != null) {
            kgyVar.ry();
            com.bytedance.sdk.component.jw.fby fbyVar2 = this.syc;
            if (fbyVar2 != null) {
                int visibility = fbyVar2.getVisibility();
                kgy kgyVar2 = this.ycx;
                if (visibility == 0) {
                    kgyVar2.zb(true);
                    zb(this.ycx, true);
                    ycx(this.ycx, false, true);
                    if (av.fby(tnVar) && !this.rmy && this.av.zb.mqm()) {
                        ul();
                    }
                } else {
                    kgyVar2.zb(false);
                    zb(this.ycx, false);
                    ycx(this.ycx, true, false);
                }
            }
        }
        com.bytedance.sdk.openadsdk.dj.ry ryVar = this.dj;
        if (ryVar != null) {
            ryVar.ul();
        }
    }

    public void wwx() {
        com.bytedance.sdk.openadsdk.dj.dj.lud ludVar = this.ul;
        if (ludVar != null) {
            ludVar.lt();
        }
    }

    public boolean xz() {
        return this.jw;
    }

    public void zb() {
        this.htf = this.av.yzp.findViewById(R.id.content);
        com.bytedance.sdk.component.jw.fby fbyVar = (com.bytedance.sdk.component.jw.fby) this.av.ifb.findViewById(com.bytedance.sdk.openadsdk.utils.wie.dy);
        this.syc = fbyVar;
        if (fbyVar == null || !tn.zb(this.av.zb)) {
            dc.ycx((View) this.syc, 8);
        } else {
            this.syc.lt();
        }
        com.bytedance.sdk.component.jw.fby fbyVar2 = this.syc;
        if (fbyVar2 != null) {
            fbyVar2.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.pmi.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if (pmi.this.syc == null || pmi.this.syc.getViewTreeObserver() == null) {
                        return;
                    }
                    pmi.this.syc.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    int measuredWidth = pmi.this.syc.getMeasuredWidth();
                    int measuredHeight = pmi.this.syc.getMeasuredHeight();
                    if (pmi.this.syc.getVisibility() == 0) {
                        pmi.this.ycx(measuredWidth, measuredHeight);
                    }
                }
            });
        }
    }

    public boolean bhi() {
        return this.ui;
    }

    public boolean dv() {
        return this.fby;
    }

    public com.bytedance.sdk.component.jw.fby fby() {
        return this.syc;
    }

    public kgy jw() {
        return this.ycx;
    }

    public int pmi() {
        return this.lud;
    }

    public String uh() {
        return this.lt;
    }

    public boolean ry() {
        return this.wie.get();
    }

    public boolean xkz() {
        return this.pmi;
    }

    public boolean dj() {
        return this.ifb;
    }

    public void lud(boolean z) {
        if (this.ycx == null || this.av.yzp.isFinishing()) {
            return;
        }
        this.ycx.jc(z);
    }

    public boolean sya() {
        return this.yzp;
    }

    public void sya(boolean z) {
        zb(this.ycx, z);
    }

    public void ul(boolean z) {
        this.ui = z;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx extends com.bytedance.sdk.openadsdk.core.sya.ycx implements com.bytedance.sdk.openadsdk.core.sya.zb.ycx {
        private final View.OnClickListener sya;
        private final com.bytedance.sdk.openadsdk.component.reward.ycx.zb ycx;
        private final View zb;

        public ycx(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar, View view, View.OnClickListener onClickListener) {
            super(zbVar.yzp, zbVar.zb, zbVar.lud, zbVar.dj ? 7 : 5);
            this.ycx = zbVar;
            this.zb = view;
            this.sya = onClickListener;
            HashMap map = new HashMap();
            map.put("close_auto_click", Boolean.TRUE);
            map.put("click_scence", 2);
            ycx(map);
            ycx(zbVar.wwx.sya());
            ycx(this);
        }

        @Override // com.bytedance.sdk.openadsdk.core.sya.ycx, com.bytedance.sdk.openadsdk.core.sya.zb, com.bytedance.sdk.openadsdk.core.sya.sya
        public void ycx(View view, float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> sparseArray, boolean z) {
            if (!this.ycx.zb.mqm()) {
                super.ycx(view, f, f2, f3, f4, sparseArray, z);
                this.ycx.dwi.rmy();
            } else {
                this.sya.onClick(view);
                this.zb.setOnTouchListener(null);
                this.zb.setOnClickListener(this.sya);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.sya.zb.ycx
        public void ycx(View view, int i2) {
            this.zb.setOnTouchListener(null);
            this.zb.setOnClickListener(this.sya);
        }
    }

    public void zb(boolean z) {
        ycx(this.ycx, z);
    }

    public void zb(kgy kgyVar, boolean z) {
        try {
            kgyVar.ea(z);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuBYjiepLUzDLJsCu2zV", "SOsjkSmPTMmESdZPiCepLUzdOZQXqXo=", 1176);
        }
    }

    public void zb(int i2) {
        com.bytedance.sdk.openadsdk.dj.dj.lud ludVar = this.ul;
        if (ludVar != null) {
            ludVar.ycx(i2);
            this.ul.sya();
        }
    }

    public static /* synthetic */ int ea(pmi pmiVar) {
        int i2 = pmiVar.rl;
        pmiVar.rl = i2 + 1;
        return i2;
    }

    public void lt(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.av;
        com.bytedance.sdk.openadsdk.utils.xkz xkzVar = zbVar.giw;
        if (xkzVar != null) {
            xkzVar.ycx(zbVar, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
        this.ifb = true;
        JSONObject jSONObject = new JSONObject();
        tn tnVar = this.av.zb;
        try {
            jSONObject.put("endcard_overlay_render_type", tn.sya(tnVar) ? 7 : 0);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuBYjiepLUzDLJsCu2zV", "VeE5nAWlSsuJSdx4ghWDKUnqDpkMr2w=", 1398);
        }
        com.bytedance.sdk.openadsdk.dj.sya.zb(tnVar, this.jc, "use_second_endcard", jSONObject);
        this.dwi = SystemClock.elapsedRealtime();
        try {
            if (!tn.sya(tnVar)) {
                this.ycx.ycx("click_endcard_close", (JSONObject) null);
            } else if (z) {
                this.av.aeu.fby();
                com.bytedance.sdk.openadsdk.dj.sya.zb(tnVar, this.jc, "endcard_close_skip", jSONObject);
            }
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuBYjiepLUzDLJsCu2zV", "VeE5nAWlSsuJSdx4ghWDKUnqDpkMr2w=", 1416);
        }
    }

    public void ycx() {
        if (this.uh) {
            return;
        }
        this.uh = true;
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.av;
        this.ea = zbVar.bba;
        this.ry = zbVar.uf;
        this.xkz = zbVar.duz;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        zb();
        this.bba = SystemClock.elapsedRealtime() - jElapsedRealtime;
    }

    public void ycx(String str, final com.bytedance.sdk.openadsdk.core.syc.dj.zb zbVar) {
        ycx(str, new zb() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.pmi.5
            @Override // com.bytedance.sdk.openadsdk.component.reward.ycx.pmi.zb
            public void ycx(WebView webView, String str2) {
                if (pmi.this.av.yzp.isFinishing()) {
                    return;
                }
                com.bytedance.sdk.openadsdk.component.reward.ycx.zb unused = pmi.this.av;
                pmi.this.ry();
            }
        });
        ycx(new DownloadListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.pmi.6
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str2, String str3, String str4, String str5, long j) {
                pmi.this.av.wwx.zb();
                com.bytedance.sdk.openadsdk.core.syc.dj.zb zbVar2 = zbVar;
                if (zbVar2 != null) {
                    zbVar2.ui();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(int i2, com.bytedance.sdk.openadsdk.core.syc.dj.zb zbVar) {
        this.av.htf.get();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.av;
        com.bytedance.sdk.openadsdk.activity.single.fby fbyVar = zbVar2.uu;
        if (fbyVar == null || !fbyVar.ok || zbVar2.htf.get()) {
            return;
        }
        this.av.htf.set(true);
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar3 = this.av;
        if (zbVar3.sg && com.bytedance.sdk.openadsdk.core.model.htf.xkz(zbVar3.zb) && zbVar != null) {
            zbVar.lud();
        }
    }

    public void ycx(com.bytedance.sdk.openadsdk.ry.ul ulVar, String str, final com.bytedance.sdk.openadsdk.core.syc.dj.zb zbVar) {
        if (this.syc == null) {
            return;
        }
        HashMap map = new HashMap();
        final tn tnVar = this.av.zb;
        map.put("click_scence", 2);
        this.ul = kgy();
        kgy kgyVar = new kgy(this.av.yzp);
        this.ycx = kgyVar;
        kgyVar.ycx(this.av.dwi);
        kgy kgyVarYcx = this.ycx.zb(this.syc).ycx(tnVar).ycx(com.bytedance.sdk.openadsdk.core.jc.zb.sya.ycx(tnVar)).sya(tnVar.m336if()).dj(tnVar.pks()).zb(tnVar.um() ? 7 : 5).ycx(new com.bytedance.sdk.openadsdk.core.jc.ycx.sya(this.syc)).lud(tnVar.wbt()).ycx(this.syc);
        if (ok()) {
            str = "landingpage_endcard";
        }
        kgyVarYcx.zb(str).ycx(map).ycx(this.ul).ycx(new com.bytedance.sdk.openadsdk.core.widget.lt() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.pmi.8
            @Override // com.bytedance.sdk.openadsdk.core.widget.lt
            public void ycx() {
                if (pmi.this.aeu != null) {
                    pmi.this.aeu.sya();
                }
                com.bytedance.sdk.openadsdk.core.syc.dj.zb zbVar2 = zbVar;
                if (zbVar2 != null) {
                    zbVar2.ui();
                }
            }
        }).ycx(new kgy.ycx() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.pmi.7
            @Override // com.bytedance.sdk.openadsdk.core.kgy.ycx
            public void ycx() {
                pmi.this.rmy();
            }
        });
        this.ycx.ycx(new com.bytedance.sdk.openadsdk.core.jc.ycx.dj(this.syc));
        this.ycx.ycx(this.av.kgy.jc()).ycx(this.av.tn.sya()).ycx(new com.bytedance.sdk.openadsdk.ry.sya() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.pmi.9
            @Override // com.bytedance.sdk.openadsdk.ry.sya
            public void ycx(boolean z, int i2, String str2) {
                if (z) {
                    pmi pmiVar = pmi.this;
                    pmiVar.jw = true;
                    if (pmiVar.mp) {
                        pmi.this.mp = false;
                        pmi pmiVar2 = pmi.this;
                        pmiVar2.ycx(pmiVar2.av.yi, true);
                    }
                }
                if (tn.dj(tnVar)) {
                    pmi.this.ycx(z, i2, str2);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ry.sya
            public void ycx() {
                pmi.this.yzp = true;
                pmi.this.av.kgy.jc().performClick();
            }
        });
        this.ycx.fby(this.kgy);
    }

    public void ycx(int i2, int i3) {
        if (this.ycx == null || this.av.yzp.isFinishing()) {
            return;
        }
        this.ycx.ycx(i2, i3);
    }

    public void ycx(boolean z) {
        this.zb = z;
    }

    private static String ycx(String str, tn tnVar, int i2, int i3, int i4) {
        String strConcat;
        String strConcat2;
        float fOq = tnVar.oq();
        if (!TextUtils.isEmpty(str)) {
            if (i2 == 1) {
                if (str.contains("?")) {
                    strConcat2 = str.concat("&");
                } else {
                    strConcat2 = str.concat("?");
                }
                str = strConcat2.concat("orientation=portrait");
            }
            if (str.contains("?")) {
                strConcat = str.concat("&");
            } else {
                strConcat = str.concat("?");
            }
            str = strConcat + "height=" + i3 + "&width=" + i4 + "&aspect_ratio=" + fOq;
        }
        return !av.zb(tnVar) ? com.bytedance.sdk.openadsdk.utils.lt.ycx(str) : str;
    }

    public void ycx(int i2) {
        if (this.pmi || !this.wie.get()) {
            ycx(0, this.av.dwi);
        }
        dc.ycx((View) this.syc, i2);
        com.bytedance.sdk.component.jw.fby fbyVar = this.syc;
        if (fbyVar != null) {
            dc.ycx((View) fbyVar.getWebView(), i2);
        }
        tn tnVar = this.av.zb;
        if (this.syc == null || !tnVar.kt()) {
            return;
        }
        this.syc.setLandingPage(true);
        this.syc.setTag("landingpage_endcard");
        this.syc.setMaterialMeta(tnVar.gmd());
    }

    public void ycx(float f) {
        dc.ycx(this.syc, f);
    }

    public void ycx(kgy kgyVar, boolean z) {
        if (this.ycx == null || this.av.yzp.isFinishing()) {
            return;
        }
        kgyVar.zb(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ycx(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        return this.av.zb.kt() && str.endsWith(".mp4");
    }

    public void ycx(DownloadListener downloadListener) {
        com.bytedance.sdk.component.jw.fby fbyVar = this.syc;
        if (fbyVar == null || downloadListener == null) {
            return;
        }
        fbyVar.setDownloadListener(downloadListener);
    }

    public void ycx(com.bytedance.sdk.component.jw.fby fbyVar) {
        if (fbyVar == null) {
            return;
        }
        fbyVar.setUserAgentString(com.bytedance.sdk.openadsdk.utils.htf.ycx(fbyVar.getWebView(), BuildConfig.VERSION_CODE));
        if (bhi.zb()) {
            return;
        }
        com.bytedance.sdk.component.jw.ul.ycx(this.av.yzp).ycx(false).zb(false).ycx(fbyVar.getWebView());
        fbyVar.setMixedContentMode(0);
        this.syc.setLayerType(1, null);
        this.syc.setDisplayZoomControls(false);
    }

    public void ycx(boolean z, boolean z2) {
        ycx(this.ycx, z, z2);
    }

    public void ycx(kgy kgyVar, boolean z, boolean z2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", z);
            jSONObject.put(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD_SHOW, z2);
            com.bytedance.sdk.openadsdk.activity.single.fby fbyVar = this.av.uu;
            String str = TtmlNode.END;
            if (fbyVar != null) {
                jSONObject.put("multi_ads_show", fbyVar.nji().jw());
                if (!fbyVar.wie) {
                    str = "mid";
                }
                jSONObject.put("endcard_type", str);
            } else {
                jSONObject.put("endcard_type", TtmlNode.END);
            }
            kgyVar.ycx("endcard_control_event", jSONObject);
            if (z2) {
                if (this.pmi) {
                    return;
                }
                this.mp = true;
                return;
            }
            this.mp = false;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuBYjiepLUzDLJsCu2zV", "SOsjkSmPTNGFRMN7gwOFJl/tLIcHn2bJlFjYUQ==", 1217);
        }
    }

    public void ycx(boolean z, int i2, String str) {
        com.bytedance.sdk.openadsdk.dj.dj.lud ludVar = this.ul;
        if (ludVar == null) {
            return;
        }
        if (z) {
            ludVar.zb();
        } else {
            ludVar.ycx(i2, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ycx(Runnable runnable) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.xz < 100) {
            return false;
        }
        this.xz = jCurrentTimeMillis;
        if (runnable == null) {
            return true;
        }
        runnable.run();
        return true;
    }
}
