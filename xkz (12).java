package com.bytedance.sdk.openadsdk.core.jc;

import com.bytedance.sdk.openadsdk.utils.yzp;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class xkz implements com.bytedance.adsdk.ugeno.core.pmi, com.bytedance.sdk.component.adexpress.zb.jw {
    private final String dj;
    private boolean lt;
    private long lud;
    private final com.bytedance.sdk.openadsdk.core.model.tn sya;
    private final com.bytedance.sdk.openadsdk.dj.dj.lud ycx;
    private final String zb;

    public xkz(com.bytedance.sdk.openadsdk.dj.dj.lud ludVar, String str, com.bytedance.sdk.openadsdk.core.model.tn tnVar, String str2, boolean z) {
        this.ycx = ludVar;
        this.zb = str;
        this.dj = str2;
        this.sya = tnVar;
        this.lt = z;
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jw
    public void dj(int i2) {
        com.bytedance.sdk.openadsdk.dj.dj.lud ludVar = this.ycx;
        if (i2 == 3) {
            ludVar.dj("dynamic_sub_render2_start");
        } else {
            ludVar.dj("dynamic_sub_render_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jw
    public void fby() {
        this.ycx.xkz();
    }

    public void jc() {
        this.ycx.jc();
        this.ycx.ea();
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jw
    public void jw() {
        this.ycx.zb();
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jw
    public void lt(int i2) {
        final String str;
        System.currentTimeMillis();
        com.bytedance.sdk.openadsdk.dj.dj.lud ludVar = this.ycx;
        if (i2 == 3) {
            ludVar.ul("dynamic_render2_success");
            str = "dynamic2_render";
        } else {
            ludVar.ul("dynamic_render_success");
            str = "dynamic_backup_native_render";
        }
        this.ycx.ycx(true);
        yzp.zb(new com.bytedance.sdk.component.fby.zb.sya("dynamic_success") { // from class: com.bytedance.sdk.openadsdk.core.jc.xkz.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.dj.sya.zb(xkz.this.sya, xkz.this.zb, str, (JSONObject) null);
            }
        }, 10);
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jw
    public void lud(int i2) {
        com.bytedance.sdk.openadsdk.dj.dj.lud ludVar = this.ycx;
        if (i2 == 3) {
            ludVar.dj("dynamic_sub_render2_end");
        } else {
            ludVar.dj("dynamic_sub_render_end");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jw
    public void sya(int i2) {
        com.bytedance.sdk.openadsdk.dj.dj.lud ludVar = this.ycx;
        if (i2 == 3) {
            ludVar.dj("dynamic_sub_analysis2_end");
        } else {
            ludVar.dj("dynamic_sub_analysis_end");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jw
    public void ul(int i2) {
        this.ycx.ycx(i2);
    }

    @Override // com.bytedance.adsdk.ugeno.core.pmi
    public void ycx(com.bytedance.adsdk.ugeno.core.wie wieVar) {
        int iYcx = wieVar.ycx();
        com.bytedance.sdk.openadsdk.dj.dj.lud ludVar = this.ycx;
        if (iYcx == 0) {
            ludVar.lud("ugen_sub_render_end");
            this.ycx.lt("ugen_render_success");
        } else {
            ludVar.sya(wieVar.ycx(), "ugen_render_error");
            ok.ycx("UGen", wieVar.ycx(), wieVar.zb(), this.zb, this.dj, this.sya);
        }
        this.ycx.ycx(true);
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jw
    public void zb(int i2) {
        com.bytedance.sdk.openadsdk.dj.dj.lud ludVar = this.ycx;
        if (i2 == 3) {
            ludVar.dj("dynamic_sub_analysis2_start");
        } else {
            ludVar.dj("dynamic_sub_analysis_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jw
    public void ul() {
        this.ycx.ry();
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jw
    public void dj() {
        this.ycx.ycx();
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jw
    public void lud() {
        this.ycx.zb();
    }

    @Override // com.bytedance.adsdk.ugeno.core.pmi
    public void sya() {
        this.ycx.lud("ugen_sub_render_start");
    }

    @Override // com.bytedance.adsdk.ugeno.core.pmi
    public void zb() {
        this.ycx.lud("ugen_sub_analysis_end");
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jw
    public void lt() {
        this.ycx.ycx(true);
        this.ycx.ok();
        yzp.zb(new com.bytedance.sdk.component.fby.zb.sya("native_success") { // from class: com.bytedance.sdk.openadsdk.core.jc.xkz.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.dj.sya.zb(xkz.this.sya, xkz.this.zb, "dynamic_backup_render", (JSONObject) null);
            }
        }, 10);
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jw
    public void ycx(boolean z, int i2) {
        this.ycx.ycx(z ? 1 : 0, i2);
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jw
    public void ycx(int i2, String str) {
        this.ycx.ycx(i2, str);
        ok.ycx("Web", i2, str, this.zb, this.dj, this.sya);
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jw
    public void ycx(int i2) {
        this.lud = System.currentTimeMillis();
        com.bytedance.sdk.openadsdk.dj.dj.lud ludVar = this.ycx;
        if (i2 == 3) {
            ludVar.sya("dynamic_render2_start");
        } else {
            ludVar.sya("dynamic_render_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.jw
    public void ycx(int i2, int i3, String str, boolean z) {
        if (!z) {
            this.ycx.ycx(true);
        }
        com.bytedance.sdk.openadsdk.dj.dj.lud ludVar = this.ycx;
        if (i2 == 3) {
            ludVar.zb(i3, "dynamic_render2_error");
        } else {
            ludVar.zb(i3, "dynamic_render_error");
        }
        ok.ycx("NDR", i3, str, this.zb, this.dj, this.sya);
    }

    @Override // com.bytedance.adsdk.ugeno.core.pmi
    public void ycx() {
        this.ycx.ycx("ugen_render_start", this.lt);
        this.ycx.lud("ugen_sub_analysis_start");
    }
}
