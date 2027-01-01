package com.bytedance.adsdk.zb.ycx.zb;

import android.graphics.PointF;
import defpackage.j2b;
import defpackage.y02;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ea extends ul<PointF> {
    private final PointF dj;

    public ea(List<com.bytedance.adsdk.zb.ul.ycx<PointF>> list) {
        super(list);
        this.dj = new PointF();
    }

    @Override // com.bytedance.adsdk.zb.ycx.zb.ycx
    /* JADX INFO: renamed from: zb, reason: merged with bridge method [inline-methods] */
    public PointF ycx(com.bytedance.adsdk.zb.ul.ycx<PointF> ycxVar, float f, float f2, float f3) {
        PointF pointF;
        PointF pointF2 = ycxVar.ycx;
        if (pointF2 == null || (pointF = ycxVar.zb) == null) {
            j2b.h("Missing values for keyframe.");
            return null;
        }
        PointF pointF3 = pointF2;
        PointF pointF4 = pointF;
        if (this.sya != null) {
            ycxVar.ul.getClass();
            dj();
            fby();
            throw null;
        }
        PointF pointF5 = this.dj;
        float f4 = pointF3.x;
        float fA = y02.a(pointF4.x, f4, f2, f4);
        float f5 = pointF3.y;
        pointF5.set(fA, y02.a(pointF4.y, f5, f3, f5));
        return this.dj;
    }

    @Override // com.bytedance.adsdk.zb.ycx.zb.ycx
    /* JADX INFO: renamed from: zb, reason: merged with bridge method [inline-methods] */
    public PointF ycx(com.bytedance.adsdk.zb.ul.ycx<PointF> ycxVar, float f) {
        return ycx(ycxVar, f, f, f);
    }
}
