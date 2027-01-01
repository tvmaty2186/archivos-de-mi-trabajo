package com.bytedance.adsdk.zb.sya.zb;

import android.graphics.PointF;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb implements sya {
    private final boolean dj;
    private final boolean lud;
    private final com.bytedance.adsdk.zb.sya.ycx.lt sya;
    private final String ycx;
    private final com.bytedance.adsdk.zb.sya.ycx.ry<PointF, PointF> zb;

    public zb(String str, com.bytedance.adsdk.zb.sya.ycx.ry<PointF, PointF> ryVar, com.bytedance.adsdk.zb.sya.ycx.lt ltVar, boolean z, boolean z2) {
        this.ycx = str;
        this.zb = ryVar;
        this.sya = ltVar;
        this.dj = z;
        this.lud = z2;
    }

    public boolean dj() {
        return this.dj;
    }

    public boolean lud() {
        return this.lud;
    }

    public com.bytedance.adsdk.zb.sya.ycx.lt sya() {
        return this.sya;
    }

    @Override // com.bytedance.adsdk.zb.sya.zb.sya
    public com.bytedance.adsdk.zb.ycx.ycx.sya ycx(com.bytedance.adsdk.zb.jw jwVar, com.bytedance.adsdk.zb.ul ulVar, com.bytedance.adsdk.zb.sya.sya.ycx ycxVar) {
        return new com.bytedance.adsdk.zb.ycx.ycx.lt(jwVar, ycxVar, this);
    }

    public com.bytedance.adsdk.zb.sya.ycx.ry<PointF, PointF> zb() {
        return this.zb;
    }

    public String ycx() {
        return this.ycx;
    }
}
