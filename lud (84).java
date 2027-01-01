package com.bytedance.adsdk.zb.sya.ycx;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lud implements ry<PointF, PointF> {
    private final List<com.bytedance.adsdk.zb.ul.ycx<PointF>> ycx;

    public lud(List<com.bytedance.adsdk.zb.ul.ycx<PointF>> list) {
        this.ycx = list;
    }

    @Override // com.bytedance.adsdk.zb.sya.ycx.ry
    public List<com.bytedance.adsdk.zb.ul.ycx<PointF>> sya() {
        return this.ycx;
    }

    @Override // com.bytedance.adsdk.zb.sya.ycx.ry
    public com.bytedance.adsdk.zb.ycx.zb.ycx<PointF, PointF> ycx() {
        boolean zLud = this.ycx.get(0).lud();
        List<com.bytedance.adsdk.zb.ul.ycx<PointF>> list = this.ycx;
        return zLud ? new com.bytedance.adsdk.zb.ycx.zb.ea(list) : new com.bytedance.adsdk.zb.ycx.zb.jc(list);
    }

    @Override // com.bytedance.adsdk.zb.sya.ycx.ry
    public boolean zb() {
        return this.ycx.size() == 1 && this.ycx.get(0).lud();
    }
}
