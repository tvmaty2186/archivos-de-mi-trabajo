package com.bytedance.adsdk.zb.sya.zb;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ry implements sya {
    private final String ycx;
    private final com.bytedance.adsdk.zb.sya.ycx.ry<Float, Float> zb;

    public ry(String str, com.bytedance.adsdk.zb.sya.ycx.ry<Float, Float> ryVar) {
        this.ycx = str;
        this.zb = ryVar;
    }

    @Override // com.bytedance.adsdk.zb.sya.zb.sya
    public com.bytedance.adsdk.zb.ycx.ycx.sya ycx(com.bytedance.adsdk.zb.jw jwVar, com.bytedance.adsdk.zb.ul ulVar, com.bytedance.adsdk.zb.sya.sya.ycx ycxVar) {
        return new com.bytedance.adsdk.zb.ycx.ycx.wie(jwVar, ycxVar, this);
    }

    public com.bytedance.adsdk.zb.sya.ycx.ry<Float, Float> zb() {
        return this.zb;
    }

    public String ycx() {
        return this.ycx;
    }
}
