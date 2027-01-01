package com.bytedance.adsdk.zb.sya.zb;

import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class wie implements sya {
    private final boolean dj;
    private final com.bytedance.adsdk.zb.sya.ycx.fby sya;
    private final String ycx;
    private final int zb;

    public wie(String str, int i2, com.bytedance.adsdk.zb.sya.ycx.fby fbyVar, boolean z) {
        this.ycx = str;
        this.zb = i2;
        this.sya = fbyVar;
        this.dj = z;
    }

    public boolean sya() {
        return this.dj;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ShapePath{name=");
        sb.append(this.ycx);
        sb.append(", index=");
        return v10.g(sb, this.zb, '}');
    }

    @Override // com.bytedance.adsdk.zb.sya.zb.sya
    public com.bytedance.adsdk.zb.ycx.ycx.sya ycx(com.bytedance.adsdk.zb.jw jwVar, com.bytedance.adsdk.zb.ul ulVar, com.bytedance.adsdk.zb.sya.sya.ycx ycxVar) {
        return new com.bytedance.adsdk.zb.ycx.ycx.pmi(jwVar, ycxVar, this);
    }

    public com.bytedance.adsdk.zb.sya.ycx.fby zb() {
        return this.sya;
    }

    public String ycx() {
        return this.ycx;
    }
}
