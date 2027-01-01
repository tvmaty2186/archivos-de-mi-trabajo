package com.bytedance.sdk.openadsdk.core.ry.zb.lud;

import android.content.Context;
import com.bytedance.adsdk.ugeno.fby.fby;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya extends com.bytedance.adsdk.ugeno.zb.sya<ycx> {
    private float nc;
    private int qt;
    private int te;
    private float vbt;
    private String ycx;

    public sya(Context context) {
        super(context);
        this.ycx = "line";
        this.qt = com.bytedance.adsdk.ugeno.fby.ycx.ycx("#FFD813");
        this.te = com.bytedance.adsdk.ugeno.fby.ycx.ycx("rgba(0, 0, 0, 0.5)");
        this.nc = fby.ycx(this.zb, 1.0f);
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    /* JADX INFO: renamed from: sya, reason: merged with bridge method [inline-methods] */
    public ycx ycx() {
        ycx ycxVar = new ycx(this.zb);
        ycxVar.ycx(this);
        return ycxVar;
    }

    public void ul(int i2) {
        ((ycx) this.lud).setAnimationDuration(i2);
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public void ycx(String str, String str2) {
        super.ycx(str, str2);
        str.getClass();
        switch (str) {
            case "progressBackgroundColor":
                this.te = com.bytedance.adsdk.ugeno.fby.ycx.ycx(str2);
                break;
            case "progressSize":
                this.nc = fby.ycx(this.zb, com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 1.0f));
                break;
            case "progressType":
                this.ycx = str2;
                break;
            case "progressColor":
                this.qt = com.bytedance.adsdk.ugeno.fby.ycx.ycx(str2);
                break;
            case "barRadius":
                if (com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f) > 0.0f) {
                    this.vbt = fby.ycx(this.zb, com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f));
                    break;
                } else {
                    this.vbt = 0.0f;
                    break;
                }
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public void zb() {
        super.zb();
        ((ycx) this.lud).ycx(this.ycx).ycx(this.qt).zb(this.te).zb(this.vbt).ycx(this.nc);
    }

    public void ycx(int i2) {
        ((ycx) this.lud).setProgress(i2);
    }
}
