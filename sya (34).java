package com.bytedance.sdk.openadsdk.xkz;

import android.R;
import android.app.Activity;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.jw.fby;
import com.bytedance.sdk.component.jw.ul;
import com.bytedance.sdk.component.utils.bhi;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.dy;
import com.bytedance.sdk.openadsdk.core.kgy;
import com.bytedance.sdk.openadsdk.core.model.htf;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.model.uh;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.dj.ry;
import com.bytedance.sdk.openadsdk.dv.lud;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.yzp;
import io.bidmachine.protobuf.EventTypeExtended;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya {
    private static long dj = 3600000;
    private static int sya = 2;
    private static volatile sya ycx;
    private LinkedHashMap<Integer, Pair<tn, SoftReference<fby>>> lud;
    private final Handler zb;

    public sya() {
        sya = lud.ycx("pre_render_count", 2);
        long jYcx = lud.ycx("pre_render_duration", 3600000);
        dj = jYcx;
        if (sya <= 0) {
            sya = 2;
        }
        if (jYcx <= 0) {
            dj = 3600000L;
        }
        this.lud = new LinkedHashMap<>();
        this.zb = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.bytedance.sdk.openadsdk.xkz.sya.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(@NonNull Message message) {
                Pair pair;
                int i2 = message.what;
                synchronized (sya.class) {
                    pair = (Pair) sya.this.lud.get(Integer.valueOf(i2));
                }
                if (pair == null) {
                    return false;
                }
                SoftReference softReference = (SoftReference) pair.second;
                fby fbyVar = softReference == null ? null : (fby) softReference.get();
                sya.this.ycx(i2, 2, (tn) pair.first, fbyVar == null ? "" : fbyVar.getTag());
                return false;
            }
        });
    }

    public void ycx(final tn tnVar) {
        final String str;
        if (tnVar == null) {
            return;
        }
        uh uhVarTru = tnVar.tru();
        if (uhVarTru == null) {
            uhVarTru = new uh();
        }
        tnVar.pj();
        if (tnVar.pj()) {
            String strKh = tnVar.kh();
            if (TextUtils.isEmpty(strKh)) {
                return;
            }
            final int iHashCode = strKh.hashCode();
            if (htf.zb(tnVar)) {
                str = "landingpage_split_screen";
            } else if (htf.dj(tnVar)) {
                str = "landingpage_direct";
            } else if (htf.sya(tnVar)) {
                str = "landingpage_split_ceiling";
            } else {
                str = htf.fby(tnVar) ? "aggregate_page" : "landingpage";
            }
            synchronized (sya.class) {
                if (this.lud.containsKey(Integer.valueOf(iHashCode))) {
                    return;
                }
                HashMap map = new HashMap();
                map.put(tnVar.dw(), tnVar);
                if (uhVarTru.zb() == 2) {
                    com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx((Map<String, tn>) map, new com.bytedance.sdk.openadsdk.ul.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.xkz.sya.2
                        @Override // com.bytedance.sdk.openadsdk.ul.zb.ycx
                        public void ycx() {
                            sya.this.ycx(iHashCode, tnVar, str, true);
                        }
                    }, true);
                    return;
                }
                if (uhVarTru.zb() == 1) {
                    com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx((Map<String, tn>) map, (com.bytedance.sdk.openadsdk.ul.zb.ycx) null, true);
                    ycx(iHashCode, tnVar, str, true);
                } else if (uhVarTru.zb() == 0) {
                    ycx(iHashCode, tnVar, str, false);
                }
            }
        }
    }

    public fby zb(tn tnVar) {
        Pair<tn, SoftReference<fby>> pairRemove;
        Object obj;
        fby fbyVar;
        if (tnVar == null || TextUtils.isEmpty(tnVar.kh())) {
            return null;
        }
        String strKh = tnVar.kh();
        if (TextUtils.isEmpty(strKh)) {
            return null;
        }
        int iHashCode = strKh.hashCode();
        synchronized (sya.class) {
            pairRemove = this.lud.remove(Integer.valueOf(iHashCode));
        }
        if (pairRemove == null || (obj = pairRemove.second) == null || (fbyVar = (fby) ((SoftReference) obj).get()) == null) {
            return null;
        }
        Handler handler = this.zb;
        if (handler != null) {
            handler.removeMessages(iHashCode);
        }
        float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - tnVar.fdq()).floatValue();
        String tag = fbyVar.getTag();
        if (TextUtils.isEmpty(tag)) {
            tag = "landingpage";
        }
        ycx(tnVar, tag, fFloatValue, "web_use_pre_render");
        ycx(tnVar, tag, 3);
        return fbyVar;
    }

    public static int zb() {
        return sya;
    }

    public static sya ycx() {
        if (ycx == null) {
            synchronized (sya.class) {
                try {
                    if (ycx == null) {
                        ycx = new sya();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ycx;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(final int i2, final tn tnVar, final String str, final boolean z) {
        yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.xkz.sya.3
            private com.bytedance.sdk.openadsdk.core.widget.ycx.lud ycx(@NonNull final fby fbyVar, ry ryVar) {
                com.bytedance.sdk.openadsdk.core.widget.ycx.lud ludVar = new com.bytedance.sdk.openadsdk.core.widget.ycx.lud(pmi.ycx(), null, tnVar.m336if(), ryVar, true) { // from class: com.bytedance.sdk.openadsdk.xkz.sya.3.3
                    @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
                    public void onPageFinished(WebView webView, String str2) {
                        fby fbyVar2 = fbyVar;
                        if (fbyVar2 != null) {
                            fbyVar2.setPreFinish(true);
                        }
                        super.onPageFinished(webView, str2);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
                    public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                        fby fbyVar2 = fbyVar;
                        if (fbyVar2 != null) {
                            fbyVar2.setPreStart(true);
                        }
                        super.onPageStarted(webView, str2, bitmap);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
                    public void onReceivedError(WebView webView, int i3, String str2, String str3) {
                        String strDj = com.bytedance.sdk.openadsdk.core.widget.ycx.lud.dj(str3);
                        boolean z2 = false;
                        boolean z3 = strDj != null && strDj.startsWith("image");
                        if (strDj != null && strDj.startsWith("mp4")) {
                            z2 = true;
                        }
                        if (!z3 && !z2 && !fbyVar.sya()) {
                            fbyVar.setPreError(true);
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            sya.this.ycx(i2, 4, tnVar, str);
                        }
                        super.onReceivedError(webView, i3, str2, str3);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
                    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                        if (sslErrorHandler != null) {
                            fbyVar.setPreError(true);
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            sya.this.ycx(i2, 4, tnVar, str);
                        }
                        super.onReceivedSslError(webView, sslErrorHandler, sslError);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
                    public WebResourceResponse shouldInterceptRequest(WebView webView, String str2) {
                        try {
                            if (!z) {
                                return super.shouldInterceptRequest(webView, str2);
                            }
                            fby fbyVar2 = fbyVar;
                            if (fbyVar2 != null) {
                                fbyVar2.ycx++;
                            }
                            WebResourceResponseModel webResourceResponseModelYcx = com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx(com.bytedance.sdk.openadsdk.ul.zb.ycx().zb(), tnVar.dw(), str2);
                            if (webResourceResponseModelYcx != null && webResourceResponseModelYcx.getWebResourceResponse() != null) {
                                fby fbyVar3 = fbyVar;
                                if (fbyVar3 != null) {
                                    fbyVar3.zb++;
                                }
                                return webResourceResponseModelYcx.getWebResourceResponse();
                            }
                            if (fbyVar != null && webResourceResponseModelYcx != null && webResourceResponseModelYcx.getMsg() == 2) {
                                fbyVar.sya++;
                            }
                            return super.shouldInterceptRequest(webView, str2);
                        } catch (Throwable th) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArts", "d94dhwaObMmET8VwjR+hL178acZH7w==", "SOYigA+4QMmUT8VeiQG0Gl7/OJAQqA==", TTAdConstant.DOWNLOAD_APP_INFO_CODE);
                            return super.shouldInterceptRequest(webView, str2);
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView webView, String str2) {
                        return super.shouldOverrideUrlLoading(webView, str2);
                    }
                };
                ludVar.ycx(tnVar);
                ludVar.ycx(str);
                return ludVar;
            }

            /* JADX WARN: Code duplicated, block: B:56:0x010a  */
            @Override // java.lang.Runnable
            public void run() {
                kgy kgyVar;
                Integer num;
                tn tnVar2;
                final com.bytedance.sdk.openadsdk.utils.ycx ycxVarLud;
                Activity activityZb;
                synchronized (sya.class) {
                    if (sya.this.lud.containsKey(Integer.valueOf(i2))) {
                        return;
                    }
                    String tag = "";
                    synchronized (sya.class) {
                        try {
                            kgyVar = null;
                            if (sya.this.lud.size() >= sya.sya) {
                                Map.Entry entry = (Map.Entry) sya.this.lud.entrySet().iterator().next();
                                num = (Integer) entry.getKey();
                                Pair pair = (Pair) entry.getValue();
                                tnVar2 = pair == null ? null : (tn) pair.first;
                                SoftReference softReference = pair == null ? null : (SoftReference) pair.second;
                                fby fbyVar = softReference == null ? null : (fby) softReference.get();
                                tag = fbyVar == null ? "" : fbyVar.getTag();
                            } else {
                                num = null;
                                tnVar2 = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (num != null) {
                        sya.this.ycx(num.intValue(), 1, tnVar2, tag);
                    }
                    if (sya.this.zb != null) {
                        Message messageObtain = Message.obtain();
                        messageObtain.what = i2;
                        sya.this.zb.sendMessageDelayed(messageObtain, sya.dj);
                    }
                    SoftReference softReference2 = new SoftReference(new fby(pmi.ycx(), false, fby.sya.LANDING_PAGE_PRE_RENDER));
                    final fby fbyVar2 = (fby) softReference2.get();
                    if (fbyVar2 == null) {
                        return;
                    }
                    if (!bhi.zb()) {
                        fbyVar2.setLayerType(2, null);
                    }
                    dc.ycx((View) fbyVar2, 4);
                    fbyVar2.setTag(str);
                    fbyVar2.setLandingPage(true);
                    uh uhVarTru = tnVar.tru();
                    int iYcx = uhVarTru != null ? uhVarTru.ycx() : 3;
                    if (iYcx == 2) {
                        int iDj = dc.dj(pmi.ycx());
                        int iLt = dc.lt(pmi.ycx());
                        int iPvm = tnVar.pvm();
                        if (iPvm == 1) {
                            if (iDj >= iLt) {
                                fbyVar2.layout(0, 0, iLt, iDj);
                            } else {
                                fbyVar2.layout(0, 0, iDj, iLt);
                            }
                        } else if (iPvm == 2) {
                            if (iDj < iLt) {
                                fbyVar2.layout(0, 0, iLt, iDj);
                            } else {
                                fbyVar2.layout(0, 0, iDj, iLt);
                            }
                        }
                    } else if (iYcx == 1 && (ycxVarLud = dy.ycx().lud()) != null && (activityZb = ycxVarLud.zb()) != null) {
                        final int iHashCode = activityZb.hashCode();
                        ycxVarLud.ycx(new com.bytedance.sdk.component.adexpress.ycx() { // from class: com.bytedance.sdk.openadsdk.xkz.sya.3.1
                            @Override // com.bytedance.sdk.component.adexpress.ycx
                            public void ycx(Activity activity) {
                                int i3 = iHashCode;
                                if (i3 == 0 || activity == null || i3 != activity.hashCode()) {
                                    return;
                                }
                                ycxVarLud.sya(this);
                                if (fbyVar2.sya()) {
                                    return;
                                }
                                AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                sya.this.ycx(i2, 5, tnVar, str);
                            }
                        });
                        FrameLayout frameLayout = (FrameLayout) activityZb.findViewById(R.id.content);
                        if (frameLayout != null) {
                            frameLayout.addView(fbyVar2);
                        }
                    }
                    int iYcx2 = com.bytedance.sdk.openadsdk.ul.zb.ycx().ycx(com.bytedance.sdk.openadsdk.ul.zb.ycx().zb(), tnVar.dw());
                    ry ryVar = new ry(tnVar, fbyVar2.getWebView());
                    ryVar.ycx(iYcx2 > 0 ? 2 : 0);
                    ryVar.ycx(true);
                    ryVar.zb(true);
                    ryVar.ul(true);
                    fbyVar2.setWebViewClient(ycx(fbyVar2, ryVar));
                    fbyVar2.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.ycx.dj(kgyVar, ryVar) { // from class: com.bytedance.sdk.openadsdk.xkz.sya.3.2
                        @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.dj, android.webkit.WebChromeClient
                        public void onProgressChanged(WebView webView, int i3) {
                            super.onProgressChanged(webView, i3);
                            if (i3 == 100) {
                                fbyVar2.setPreProgressHundred(true);
                            }
                        }
                    });
                    String strKh = tnVar.kh();
                    if (!TextUtils.isEmpty(strKh)) {
                        strKh = strKh.contains("?") ? strKh.concat("&pag_pre_render=1") : strKh.concat("?pag_pre_render=1");
                    }
                    sya.this.ycx(fbyVar2, strKh);
                    sya.ycx(tnVar, str, Double.valueOf((System.currentTimeMillis() / 1000) - tnVar.fdq()).floatValue(), "web_start_pre_render");
                    synchronized (sya.class) {
                        sya.this.lud.put(Integer.valueOf(i2), new Pair(tnVar, softReference2));
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(int i2, int i3, tn tnVar, String str) {
        Pair<tn, SoftReference<fby>> pairRemove;
        synchronized (sya.class) {
            pairRemove = this.lud.remove(Integer.valueOf(i2));
        }
        if (pairRemove == null) {
            return;
        }
        Handler handler = this.zb;
        if (handler != null) {
            handler.removeMessages(i2);
        }
        if (tnVar == null) {
            tnVar = (tn) pairRemove.first;
        }
        if (tnVar != null) {
            ycx(tnVar, str, i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(fby fbyVar, String str) {
        if (fbyVar == null) {
            return;
        }
        if (!bhi.zb()) {
            ul.ycx(pmi.ycx()).ycx(false).zb(false).ycx(fbyVar.getWebView());
            fbyVar.setMixedContentMode(0);
        }
        com.bytedance.sdk.openadsdk.utils.tn.ycx(fbyVar, str);
    }

    public static void ycx(tn tnVar, String str, final float f, String str2) {
        com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), tnVar, str, str2, new com.bytedance.sdk.openadsdk.dy.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.xkz.sya.4
            @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
            public JSONObject ycx() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("is_pre_render", 1);
                    return jSONObject;
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArts", "d94dhwaObMmET8VwjR+hL178acE=", "XOs5pQK7Q9SPRPNcmBA=", EventTypeExtended.EVENT_TYPE_EXTENDED_REQUEST_EXPIRED_VALUE);
                    return jSONObject;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
            public JSONObject zb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", f);
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArts", "d94dhwaObMmET8VwjR+hL178acE=", "XOs5sBuoQ9SPRA==", 499);
                }
                return jSONObject;
            }
        });
    }

    public static void ycx(tn tnVar, String str, final int i2) {
        if (TextUtils.isEmpty(str)) {
            str = "landingpage";
        }
        final String str2 = str;
        com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), tnVar, str2, "web_delete_pre_render", new com.bytedance.sdk.openadsdk.dy.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.xkz.sya.5
            @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
            public JSONObject ycx() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("reason", i2);
                    jSONObject.put("is_pre_render", 1);
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4AQrixS4CqFArts", "d94dhwaObMmET8VwjR+hL178acA=", "XOs5pQK7Q9SPRPNcmBA=", 531);
                }
                return jSONObject;
            }
        });
    }
}
