package com.bytedance.adsdk.ugeno.jc.lud;

import android.content.Context;
import android.graphics.Color;
import com.bytedance.adsdk.ugeno.zb.sya;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb extends sya<ycx> {
    private float nc;
    private int qt;
    private float te;
    private float vbt;
    private int ycx;
    private static final int pg = Color.parseColor("#FFC642");
    private static final int ci = Color.parseColor("#e3e3e4");

    public zb(Context context) {
        super(context);
        this.ycx = pg;
        this.qt = ci;
        this.te = 4.0f;
        this.nc = 20.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    /* JADX INFO: renamed from: sya, reason: merged with bridge method [inline-methods] */
    public ycx ycx() {
        ycx ycxVar = new ycx(this.zb);
        ycxVar.ycx(this);
        return ycxVar;
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public void ycx(String str, String str2) {
        super.ycx(str, str2);
        str.getClass();
        switch (str) {
            case "highLightColor":
            case "highlightColor":
                this.ycx = com.bytedance.adsdk.ugeno.fby.ycx.ycx(str2);
                break;
            case "lowLightColor":
            case "lowlightColor":
                this.qt = com.bytedance.adsdk.ugeno.fby.ycx.ycx(str2, ci);
                break;
            case "gap":
                this.vbt = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f);
                break;
            case "size":
                this.nc = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 20.0f);
                break;
            case "score":
                this.te = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 4.0f);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public void zb() {
        super.zb();
        boolean zAeu = aeu();
        T t = this.lud;
        if (zAeu) {
            ((ycx) t).ycx(this.te, this.ycx, this.qt, this.nc, (int) this.vbt);
        } else {
            ((ycx) t).ycx(this.te, this.ycx, this.qt, this.nc, 5);
        }
    }
}
