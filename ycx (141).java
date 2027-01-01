package com.bytedance.sdk.component.adexpress.lud;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.zb.ea;
import com.bytedance.sdk.component.adexpress.zb.ry;
import com.bytedance.sdk.component.adexpress.zb.ul;
import com.bytedance.sdk.component.jw.fby;
import com.bytedance.sdk.component.jw.lt;
import com.bytedance.sdk.component.utils.xkz;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ycx implements com.bytedance.sdk.component.adexpress.ycx, com.bytedance.sdk.component.adexpress.zb.dj<fby>, ea {
    protected boolean dj;
    private com.bytedance.sdk.component.adexpress.zb.fby ea;
    private Context fby;
    private String jc;
    private String jw;
    protected fby lud;
    private ry ok;
    private boolean ry;
    private int xkz;
    protected JSONObject ycx;
    protected volatile ul zb;
    protected boolean sya = false;
    protected int lt = 8;
    protected AtomicBoolean ul = new AtomicBoolean(false);
    private AtomicBoolean syc = new AtomicBoolean(false);

    public ycx(Context context, ry ryVar) {
        this.fby = context;
        this.ok = ryVar;
        this.jw = ryVar.dj();
        syc();
    }

    private void syc() {
        if (this.fby == null && com.bytedance.sdk.component.adexpress.dj.ycx() != null) {
            this.fby = com.bytedance.sdk.component.adexpress.dj.ycx();
        }
        Context context = this.fby;
        if (context != null) {
            fby fbyVarYcx = ycx(context, this.jw);
            this.lud = fbyVarYcx;
            if (fbyVarYcx == null) {
                this.lud = new fby(new MutableContextWrapper(this.fby.getApplicationContext()), ycx());
            } else {
                this.sya = true;
            }
        }
    }

    public fby dj() {
        return this.lud;
    }

    public void ea() {
        ok();
        Activity activityYcx = com.bytedance.sdk.component.utils.zb.ycx(this.lud);
        if (activityYcx != null) {
            this.xkz = zb(activityYcx);
        }
    }

    public void fby() {
        if (this.ul.get()) {
            return;
        }
        this.ul.set(true);
        jc();
        if (this.lud.getParent() != null) {
            ((ViewGroup) this.lud.getParent()).removeView(this.lud);
        }
        this.syc.get();
        if (!this.dj || this.syc.get()) {
            lud.ycx().lt(this.lud);
        } else {
            zb();
        }
    }

    public abstract void jc();

    public void jw() {
        if (dj() == null) {
            return;
        }
        try {
            dj().getWebView().resumeTimers();
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJ+woJc3lib", "ee8+kDS5a/GJT8BviR+kLUk=", "VOAfkBCpZMI=", 249);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.dj
    public int sya() {
        return 0;
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.dj
    /* JADX INFO: renamed from: ul, reason: merged with bridge method [inline-methods] */
    public fby lud() {
        return dj();
    }

    public ry xkz() {
        return this.ok;
    }

    public abstract void ycx(int i2);

    @Override // com.bytedance.sdk.component.adexpress.zb.dj
    public void ycx(ul ulVar) {
        String str;
        this.zb = ulVar;
        if (dj() == null || dj().getWebView() == null) {
            ul ulVar2 = this.zb;
            StringBuilder sb = new StringBuilder("SSWebview null is ");
            sb.append(dj() == null);
            sb.append(" or Webview is null");
            ulVar2.ycx(102, sb.toString());
            return;
        }
        if (TextUtils.isEmpty(this.jc)) {
            this.zb.ycx(102, "url is empty");
            return;
        }
        if (!this.ok.av()) {
            if (this.ok.tn()) {
                if (sya() == 9 && !com.bytedance.sdk.component.adexpress.ycx.zb.zb.zb(this.ycx)) {
                    ul ulVar3 = this.zb;
                    StringBuilder sb2 = new StringBuilder("data null is ");
                    sb2.append(this.ycx == null);
                    ulVar3.ycx(103, sb2.toString());
                    return;
                }
            } else if (!com.bytedance.sdk.component.adexpress.ycx.zb.zb.ycx(this.ycx)) {
                ul ulVar4 = this.zb;
                StringBuilder sb3 = new StringBuilder("data null is ");
                sb3.append(this.ycx == null);
                ulVar4.ycx(103, sb3.toString());
                return;
            }
        }
        WebView webView = this.lud.getWebView();
        this.ok.lud().ycx(this.sya, webView instanceof lt ? ((lt) webView).getReuseCount() : 0);
        if (!this.sya) {
            this.lud.wie();
            this.ok.lud();
            this.lud.a_(this.jc);
            return;
        }
        try {
            int iOty = this.ok.oty();
            if (this.ok.tn() && iOty == 1) {
                this.ok.sya();
                str = "javascript:window.SDK_RESET_RENDER();" + ("window.SDK_INJECT_DATA=" + this.ok.sya() + ";") + "window.SDK_TRIGGER_RENDER();";
            } else {
                str = "javascript:window.SDK_RESET_RENDER();window.SDK_TRIGGER_RENDER();";
            }
            lt();
            this.lud.wie();
            this.ok.lud();
            xkz.ycx(this.lud.getWebView(), str);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJ+woJc3lib", "ee8+kDS5a/GJT8BviR+kLUk=", "SesjkQau", 193);
            lud.ycx().lt(this.lud);
            this.zb.ycx(102, "load exception is " + e.getMessage());
        }
    }

    public void zb() {
        if (this.ok.tn()) {
            lud.ycx().dj(this.lud);
        } else {
            lud.ycx().lud(this.lud);
        }
    }

    public void lt() {
    }

    public void ok() {
    }

    public void ry() {
    }

    public boolean zb(com.bytedance.sdk.component.adexpress.zb.xkz xkzVar) {
        return xkzVar.sya();
    }

    private int zb(Activity activity) {
        return activity.hashCode();
    }

    public void zb(boolean z) {
        this.syc.set(z);
    }

    public fby.sya ycx() {
        return this.ok.tn() ? fby.sya.ADS_V3 : fby.sya.ADS;
    }

    public fby ycx(Context context, String str) {
        if (this.ok.tn()) {
            return lud.ycx().zb(context, str);
        }
        return lud.ycx().sya(context, str);
    }

    public void ycx(String str) {
        this.jc = str;
    }

    public void ycx(com.bytedance.sdk.component.adexpress.zb.fby fbyVar) {
        this.ea = fbyVar;
    }

    public void ycx(boolean z) {
        this.ry = z;
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.ea
    public void ycx(final com.bytedance.sdk.component.adexpress.zb.xkz xkzVar) {
        if (xkzVar == null) {
            if (this.zb != null) {
                this.zb.ycx(105, "renderResult is null");
                return;
            }
            return;
        }
        boolean zZb = zb(xkzVar);
        final float fDj = (float) xkzVar.dj();
        final float fLud = (float) xkzVar.lud();
        if (sya() == 0 && (fDj <= 0.0f || fLud <= 0.0f)) {
            if (this.zb != null) {
                this.zb.ycx(105, "width is " + fDj + "height is " + fLud);
                return;
            }
            return;
        }
        this.dj = zZb;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            ycx(xkzVar, fDj, fLud);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.lud.ycx.1
                @Override // java.lang.Runnable
                public void run() {
                    ycx.this.ycx(xkzVar, fDj, fLud);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(com.bytedance.sdk.component.adexpress.zb.xkz xkzVar, float f, float f2) {
        xkzVar.ea();
        boolean z = this.dj;
        if (z && !this.ry) {
            ycx(f, f2);
            ycx(this.lt);
            if (this.zb != null) {
                this.zb.ycx(dj(), xkzVar);
                return;
            }
            return;
        }
        if (!z) {
            lud.ycx().lt(this.lud);
        }
        ycx(xkzVar.ea(), xkzVar.jc());
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.ea
    public void ycx(View view, int i2, com.bytedance.sdk.component.adexpress.sya syaVar) {
        com.bytedance.sdk.component.adexpress.zb.fby fbyVar = this.ea;
        if (fbyVar != null) {
            fbyVar.ycx(view, i2, syaVar);
        }
    }

    private void ycx(float f, float f2) {
        this.ok.lud().lud();
        if (sya() != 9 && sya() != 11) {
            int iYcx = (int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(this.fby, f);
            int iYcx2 = (int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(this.fby, f2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) dj().getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(iYcx, iYcx2);
            }
            layoutParams.width = iYcx;
            layoutParams.height = iYcx2;
            dj().setLayoutParams(layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) dj().getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        }
        layoutParams2.width = -1;
        layoutParams2.height = -1;
        dj().setLayoutParams(layoutParams2);
    }

    private void ycx(int i2, String str) {
        if (this.zb != null) {
            this.zb.ycx(i2, str);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.ycx
    public void ycx(Activity activity) {
        if (this.xkz == 0 || activity == null || activity.hashCode() != this.xkz) {
            return;
        }
        fby();
        ry();
    }

    public void ycx(JSONObject jSONObject) {
        this.ycx = jSONObject;
    }
}
