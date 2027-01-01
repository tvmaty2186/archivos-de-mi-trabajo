package com.bytedance.sdk.openadsdk.core.widget.ycx;

import android.content.MutableContextWrapper;
import android.net.Uri;
import android.os.MessageQueue;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.sdk.component.jw.fby;
import com.bytedance.sdk.component.jw.ul;
import com.bytedance.sdk.component.utils.bhi;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.kgy;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.utils.htf;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya implements zb {
    private final MessageQueue dj;
    private final boolean lud;
    private final AtomicInteger sya;
    kgy ycx;
    private fby zb;

    public sya(int i2, boolean z, MessageQueue messageQueue) {
        this.sya = new AtomicInteger(i2);
        this.lud = z;
        this.dj = messageQueue;
    }

    private void ycx(fby fbyVar) {
        if (fbyVar == null || fbyVar.getWebView() == null) {
            return;
        }
        try {
            fbyVar.setUserAgentString(htf.ycx(fbyVar.getWebView(), BuildConfig.VERSION_CODE));
            if (bhi.zb()) {
                return;
            }
            ul.ycx(pmi.ycx()).ycx(false).ycx(fbyVar.getWebView());
            fbyVar.setVerticalScrollBarEnabled(false);
            fbyVar.setHorizontalScrollBarEnabled(false);
            fbyVar.xkz();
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
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+SSRBLl9iZdP1UuFFLc=", "a/wouQy9bfCFSOFUiQY=", "UuAkgTS5a/GJT8BuiQW0IVXp", Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE);
            com.bytedance.sdk.component.utils.htf.sya("WebViewPool", th.toString());
        }
    }

    public void zb() {
        if (this.sya.get() <= 0) {
            return;
        }
        Objects.toString(this.sya);
        String strDj = com.bytedance.sdk.component.adexpress.ycx.zb.zb.dj(null);
        if (this.lud) {
            String strDj2 = com.bytedance.sdk.component.adexpress.ycx.zb.zb.dj("v3");
            if (strDj != null && strDj.equals(strDj2)) {
                return;
            } else {
                strDj = strDj2;
            }
        }
        if (TextUtils.isEmpty(strDj)) {
            return;
        }
        try {
            fby fbyVar = new fby(new MutableContextWrapper(pmi.ycx()), this.lud ? fby.sya.ADS_V3 : fby.sya.ADS);
            this.zb = fbyVar;
            if (fbyVar.getWebView() == null) {
                return;
            }
            boolean zYcx = bhi.ycx();
            fby fbyVar2 = this.zb;
            if (zYcx) {
                fbyVar2.setWebViewClient(new fby.ycx());
            } else {
                fbyVar2.setWebViewClient(new WebViewClient() { // from class: com.bytedance.sdk.openadsdk.core.widget.ycx.sya.1
                    @Override // android.webkit.WebViewClient
                    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                        return true;
                    }
                });
            }
            ycx(this.zb);
            Uri uriBuild = Uri.parse(strDj).buildUpon().appendQueryParameter("isPreLoad", "1").build();
            kgy kgyVar = new kgy(this.zb.getContext());
            this.ycx = kgyVar;
            kgyVar.zb(this.zb).ycx(this).ycx(this.zb);
            com.bytedance.sdk.component.adexpress.lud.lud.ycx().ycx(this.zb, this.ycx);
            this.zb.a_(uriBuild.toString());
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+SSRBLl9iZdP1UuFFLc=", "a/wouQy9bfCFSOFUiQY=", "S/wouQy9bfCFSOFUiQY=", 70);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.zb
    public void ycx() {
        MessageQueue messageQueue;
        if (this.lud) {
            com.bytedance.sdk.component.adexpress.lud.lud.ycx().dj(this.zb);
        } else {
            com.bytedance.sdk.component.adexpress.lud.lud.ycx().lud(this.zb);
        }
        try {
            this.sya.get();
            this.sya.decrementAndGet();
            if (this.sya.get() <= 0 || (messageQueue = this.dj) == null) {
                return;
            }
            messageQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.sdk.openadsdk.core.widget.ycx.sya.2
                @Override // android.os.MessageQueue.IdleHandler
                public boolean queueIdle() {
                    new sya(sya.this.sya.get(), sya.this.lud, sya.this.dj).zb();
                    return false;
                }
            });
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+SSRBLl9iZdP1UuFFLc=", "a/wouQy9bfCFSOFUiQY=", "UuAkgTG5Z8OFWPFUghizIA==", 164);
            e.getMessage();
        }
    }
}
