package com.bytedance.adsdk.zb.ycx.zb;

import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class jw extends com.bytedance.adsdk.zb.ul.ycx<PointF> {
    private final com.bytedance.adsdk.zb.ul.ycx<PointF> ea;
    private Path jc;

    public jw(com.bytedance.adsdk.zb.ul ulVar, com.bytedance.adsdk.zb.ul.ycx<PointF> ycxVar) {
        super(ulVar, ycxVar.ycx, ycxVar.zb, ycxVar.sya, ycxVar.dj, ycxVar.lud, ycxVar.lt, ycxVar.ul);
        this.ea = ycxVar;
        ycx();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void ycx() {
        T t;
        T t2;
        T t3 = this.zb;
        boolean z = (t3 == 0 || (t2 = this.ycx) == 0 || !((PointF) t2).equals(((PointF) t3).x, ((PointF) t3).y)) ? false : true;
        T t4 = this.ycx;
        if (t4 == 0 || (t = this.zb) == 0 || z) {
            return;
        }
        com.bytedance.adsdk.zb.ul.ycx<PointF> ycxVar = this.ea;
        this.jc = com.bytedance.adsdk.zb.lt.lt.ycx((PointF) t4, (PointF) t, ycxVar.fby, ycxVar.jw);
    }

    public Path zb() {
        return this.jc;
    }
}
