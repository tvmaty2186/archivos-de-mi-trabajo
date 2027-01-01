package com.bytedance.sdk.openadsdk.core.jc;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.kgy;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class oty extends tru {
    protected com.bytedance.sdk.openadsdk.core.jc.ycx.zb fby;
    private AtomicBoolean htf;
    protected final AtomicBoolean jw;
    private final com.bytedance.sdk.component.utils.hf.ycx thx;
    private Activity uh;

    public oty(Context context, com.bytedance.sdk.component.adexpress.zb.ry ryVar, com.bytedance.sdk.openadsdk.dj.dj.lud ludVar, com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        super(context, ryVar, ludVar, tnVar);
        this.jw = new AtomicBoolean(false);
        this.htf = new AtomicBoolean(false);
        this.thx = new com.bytedance.sdk.component.utils.hf.ycx() { // from class: com.bytedance.sdk.openadsdk.core.jc.oty.1
            @Override // com.bytedance.sdk.component.utils.hf.ycx
            public void ycx(Context context2, Intent intent, boolean z, int i2) {
                kgy kgyVar = ((tru) oty.this).syc;
                if (kgyVar != null) {
                    kgyVar.dj(i2);
                }
            }
        };
        htf();
    }

    public boolean dy() {
        return this.htf.get();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.tru, com.bytedance.sdk.component.adexpress.lud.ycx
    public void fby() {
        super.fby();
        this.fby.sya();
        thx();
    }

    public void htf() {
        if (this.jw.get()) {
            return;
        }
        this.jw.set(true);
        com.bytedance.sdk.component.utils.hf.ycx(this.thx, ((tru) this).jc);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.tru, com.bytedance.sdk.component.adexpress.lud.ycx
    public void jw() {
        super.jw();
        com.bytedance.sdk.openadsdk.core.jc.ycx.zb zbVar = this.fby;
        if (zbVar != null) {
            zbVar.lt();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.tru, com.bytedance.sdk.component.adexpress.lud.ycx
    public void lt() {
        if (!com.bytedance.sdk.openadsdk.component.reward.sya.fby.zb() || this.lud == null) {
            return;
        }
        com.bytedance.sdk.component.utils.htf.ycx("TTAD.WebViewRender", "refreshWebView: refresh webview by console log ");
        this.lud.a_("javascript:console.log('init engine');");
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.tru
    public void pmi() {
        kgy kgyVar;
        com.bytedance.sdk.component.jw.fby fbyVar = this.lud;
        if (fbyVar == null || fbyVar.getWebView() == null || (kgyVar = ((tru) this).syc) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.jc.ycx.zb zbVar = new com.bytedance.sdk.openadsdk.core.jc.ycx.zb(kgyVar, this.lud, ((tru) this).ok);
        this.fby = zbVar;
        zbVar.dj();
        this.fby.zb();
        this.fby.ycx(this).ycx(this.uh).ycx(((tru) this).xkz).ycx(this.wie).ycx(((tru) this).ea).ycx(((tru) this).ry).ycx(this.dy).ycx();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.tru
    public void syc() {
        super.syc();
    }

    public void thx() {
        if (this.jw.get()) {
            this.jw.set(false);
            try {
                com.bytedance.sdk.component.utils.hf.ycx(this.thx);
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "buAkkxqLbMW2Q9JKvhSuLF78", "TuA/kAS1etOFWPlYmCOlK17nO5AR", 160);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.tru
    public void uh() {
        super.uh();
        com.bytedance.sdk.openadsdk.core.jc.ycx.zb zbVar = this.fby;
        if (zbVar != null) {
            zbVar.lud();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.tru
    public void wie() {
        if (com.bytedance.sdk.openadsdk.core.model.htf.lud(((tru) this).ok) || com.bytedance.sdk.component.adexpress.ycx.zb.zb.zb(((tru) this).ry) || this.zb == null) {
            super.wie();
            return;
        }
        com.bytedance.sdk.component.adexpress.zb.ul ulVar = this.zb;
        StringBuilder sb = new StringBuilder("data null is ");
        sb.append(((tru) this).ry == null);
        ulVar.ycx(103, sb.toString());
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.tru
    public void wwx() {
        if (com.bytedance.sdk.openadsdk.component.reward.sya.fby.sya()) {
            com.bytedance.sdk.component.adexpress.lud.lud.ycx().zb(this.lud, ((tru) this).syc);
        } else {
            super.wwx();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.tru, com.bytedance.sdk.component.adexpress.lud.ycx, com.bytedance.sdk.component.adexpress.zb.ea
    public void ycx(com.bytedance.sdk.component.adexpress.zb.xkz xkzVar) {
        super.ycx(xkzVar);
        if (xkzVar != null) {
            this.htf.set(xkzVar.ycx());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.lud.ycx
    public void zb() {
        if (com.bytedance.sdk.openadsdk.component.reward.sya.fby.sya()) {
            com.bytedance.sdk.component.adexpress.lud.lud.ycx().zb(this.lud);
        } else {
            com.bytedance.sdk.component.adexpress.lud.lud.ycx().ycx(this.lud);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.lud.ycx
    public com.bytedance.sdk.component.jw.fby ycx(Context context, String str) {
        return com.bytedance.sdk.component.adexpress.lud.lud.ycx().ycx(context, str);
    }

    @Override // com.bytedance.sdk.component.adexpress.lud.ycx
    public com.bytedance.sdk.component.jw.fby.sya ycx() {
        return com.bytedance.sdk.component.jw.fby.sya.ADS_V4;
    }

    public void zb(Activity activity) {
        this.uh = activity;
    }

    @Override // com.bytedance.sdk.component.adexpress.lud.ycx
    public boolean zb(com.bytedance.sdk.component.adexpress.zb.xkz xkzVar) {
        return xkzVar.sya() && TextUtils.equals(xkzVar.dy(), "v4");
    }
}
