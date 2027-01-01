package com.bytedance.sdk.openadsdk.core.ry.zb.zb;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.zb.sya;
import com.bytedance.sdk.openadsdk.utils.dc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb extends sya<ycx> {
    private com.bytedance.sdk.openadsdk.core.ry.sya ci;
    private int nc;
    private float pg;
    private int qt;
    private int te;
    private int vbt;
    private int ycx;

    public zb(Context context) {
        super(context);
        this.qt = -1;
        this.te = -1;
        ycx(context);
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
            case "barWidth":
                this.nc = dc.zb(this.zb, com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f));
                break;
            case "bottomBackgroundColor":
                if (!TextUtils.isEmpty(str2)) {
                    this.te = com.bytedance.adsdk.ugeno.fby.ycx.ycx(str2);
                    break;
                }
                break;
            case "shadowColor":
            case "shadowOffsetX":
            case "shadowOffsetY":
            case "textAlign":
            case "textColor":
            case "textStyle":
            case "shadowBlur":
            case "textSize":
            case "textDecoration":
            case "fontWeight":
            case "lineHeight":
            case "text":
            case "lines":
            case "ellipsis":
            case "maxLines":
            case "letterSpacing":
                this.ci.ycx(str, str2);
                break;
            case "topBackgroundColor":
                if (!TextUtils.isEmpty(str2)) {
                    this.qt = com.bytedance.adsdk.ugeno.fby.ycx.ycx(str2);
                    break;
                }
                break;
            case "barHeight":
                this.vbt = dc.zb(this.zb, com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f));
                break;
            case "barRadius":
                this.pg = dc.zb(this.zb, com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f));
                break;
            case "downtime":
                this.ycx = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public void zb() {
        super.zb();
        com.bytedance.adsdk.ugeno.jc.lt.ycx ycxVarYcx = ((ycx) this.lud).ycx();
        if (ycxVarYcx != null) {
            this.ci.ycx(ycxVarYcx);
            ((ycx) this.lud).ycx(ycxVarYcx);
        }
        ((ycx) this.lud).ycx(this.ycx, this.qt, this.te, this.nc, this.vbt, this.pg);
    }

    private void ycx(Context context) {
        this.ci = new com.bytedance.sdk.openadsdk.core.ry.sya(context, true);
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya, com.bytedance.adsdk.ugeno.lud
    public void ycx(Canvas canvas) {
        super.ycx(canvas);
    }
}
