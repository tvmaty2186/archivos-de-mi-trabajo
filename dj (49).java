package com.bytedance.sdk.openadsdk.core.ry.sya;

import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.adexpress.zb.ea;
import com.bytedance.sdk.component.adexpress.zb.xkz;
import com.bytedance.sdk.component.jw.fby;
import com.bytedance.sdk.component.jw.ul;
import com.bytedance.sdk.component.utils.bhi;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.jc.dy;
import com.bytedance.sdk.openadsdk.core.kgy;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.model.wie;
import com.bytedance.sdk.openadsdk.core.widget.ycx.lud;
import com.bytedance.sdk.openadsdk.utils.htf;
import com.bytedance.sdk.openadsdk.utils.sz;
import com.vungle.ads.internal.protos.Sdk;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj implements ea, sya<fby> {
    private kgy dj;
    private final boolean fby;
    private ycx jc;
    private boolean jw = false;
    private com.bytedance.sdk.openadsdk.core.ry.sya.ycx lt;
    private String lud;
    private fby sya;
    private int ul;
    private Context ycx;
    private tn zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        void ul();
    }

    public dj(Context context, tn tnVar, boolean z) {
        this.ul = 1;
        this.ycx = context;
        this.zb = tnVar;
        this.ul = tnVar.pvm();
        this.fby = z;
        tn tnVar2 = this.zb;
        if (z) {
            this.lud = wie.zb(tnVar2).ycx(this.ul == 1);
        } else {
            this.lud = wie.sya(tnVar2).ycx(this.ul == 1);
        }
    }

    private void fby() {
        kgy kgyVar = new kgy(this.ycx);
        this.dj = kgyVar;
        kgyVar.zb(this.sya).ycx(this.zb).sya(this.zb.m336if()).dj(this.zb.pks()).lud(this.zb.wbt()).ycx(com.bytedance.sdk.openadsdk.core.jc.zb.sya.ycx(0.0f, 0.0f, false, this.zb, null, null)).ycx(this).ycx(this.sya);
    }

    private void ul() {
        dj djVar;
        this.sya.setBackgroundColor(0);
        this.sya.setBackgroundResource(R.color.transparent);
        this.sya.setVisibility(8);
        ycx(this.sya);
        if (this.zb != null) {
            djVar = this;
            this.sya.setWebViewClient(new lud(this.ycx, this.dj, this.zb.m336if(), null, false) { // from class: com.bytedance.sdk.openadsdk.core.ry.sya.dj.2
                @Override // com.bytedance.sdk.openadsdk.core.widget.ycx.lud, android.webkit.WebViewClient
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    if (dj.this.jc != null) {
                        dj.this.jc.ul();
                    }
                }
            });
        } else {
            djVar = this;
        }
        com.bytedance.sdk.component.adexpress.lud.lud.ycx().ycx(djVar.sya, djVar.dj);
        djVar.sya.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.ycx.dj(djVar.dj));
    }

    private void ycx(fby fbyVar) {
        if (fbyVar == null) {
            return;
        }
        try {
            fbyVar.setUserAgentString(htf.ycx(fbyVar.getWebView(), BuildConfig.VERSION_CODE));
            if (bhi.zb()) {
                return;
            }
            ul.ycx(this.ycx).ycx(false).ycx(fbyVar.getWebView());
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
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJsxpNTx1E=", "fu8+jDOwaN6BSNtYuxSiHlLrOqcGsm3Ckg==", "UuAkgTS5a/GJT8BuiQW0IVXp", 160);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ry.sya.sya
    /* JADX INFO: renamed from: lt, reason: merged with bridge method [inline-methods] */
    public fby dj() {
        return this.sya;
    }

    public kgy lud() {
        return this.dj;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ry.sya.sya
    public void sya() {
        kgy kgyVar = this.dj;
        if (kgyVar != null) {
            kgyVar.dj();
        }
        this.dj = null;
        try {
            fby fbyVar = this.sya;
            if (fbyVar != null) {
                ViewGroup viewGroup = (ViewGroup) fbyVar.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(this.sya);
                }
                this.sya.dy();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJsxpNTx1E=", "fu8+jDOwaN6BSNtYuxSiHlLrOqcGsm3Ckg==", "X+s+gRGzcA==", Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE);
        }
        if (this.jc != null) {
            this.jc = null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ry.sya.sya
    public void zb() {
        boolean zIsEmpty = TextUtils.isEmpty(this.lud);
        fby fbyVar = this.sya;
        if (zIsEmpty) {
            fbyVar.setVisibility(8);
        } else {
            fbyVar.a_(this.lud);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ry.sya.sya
    public void ycx() {
        this.sya = new fby(this.ycx, fby.sya.EASY_PLAYABLE);
        ul();
        fby();
        if (this.fby) {
            return;
        }
        sz.ycx(this.sya, false, this.zb.tz(), false, new sz.zb() { // from class: com.bytedance.sdk.openadsdk.core.ry.sya.dj.1
            @Override // com.bytedance.sdk.openadsdk.utils.sz.zb
            public void ycx() {
                dj.this.ycx(true);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.sz.zb
            public void zb() {
                dj.this.ycx(false);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.sz.zb
            public void ycx(boolean z) {
                dj.this.ycx(z);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.sz.zb
            public void ycx(View view, boolean z) {
            }
        }, null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ry.sya.sya
    public void ycx(com.bytedance.sdk.openadsdk.core.ry.sya.ycx ycxVar) {
        this.lt = ycxVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.ea
    public void ycx(xkz xkzVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.ry.sya.sya
    public void ycx(dy dyVar) {
        kgy kgyVar = this.dj;
        if (kgyVar != null) {
            kgyVar.ycx(dyVar);
        }
    }

    public void ycx(boolean z) {
        if (z == this.jw) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("visibleState", !z ? 1 : 0);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJsxpNTx1E=", "fu8+jDOwaN6BSNtYuxSiHlLrOqcGsm3Ckg==", "Tec+nAGwbPSUS8NYrxmhJlzr", 192);
            e.getMessage();
        }
        this.dj.ycx("visibleStateChange", jSONObject);
        this.jw = z;
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.ea
    public void ycx(View view, int i2, com.bytedance.sdk.component.adexpress.sya syaVar) {
        com.bytedance.sdk.openadsdk.core.ry.sya.ycx ycxVar = this.lt;
        if (ycxVar != null) {
            ycxVar.ycx(view, i2, syaVar);
        }
    }

    public void ycx(ycx ycxVar) {
        this.jc = ycxVar;
    }
}
