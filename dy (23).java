package com.bytedance.adsdk.zb.sya.zb;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class dy implements sya {
    private final boolean sya;
    private final String ycx;
    private final List<sya> zb;

    public dy(String str, List<sya> list, boolean z) {
        this.ycx = str;
        this.zb = list;
        this.sya = z;
    }

    public boolean sya() {
        return this.sya;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.ycx + "' Shapes: " + Arrays.toString(this.zb.toArray()) + '}';
    }

    @Override // com.bytedance.adsdk.zb.sya.zb.sya
    public com.bytedance.adsdk.zb.ycx.ycx.sya ycx(com.bytedance.adsdk.zb.jw jwVar, com.bytedance.adsdk.zb.ul ulVar, com.bytedance.adsdk.zb.sya.sya.ycx ycxVar) {
        return new com.bytedance.adsdk.zb.ycx.ycx.dj(jwVar, ycxVar, this, ulVar);
    }

    public List<sya> zb() {
        return this.zb;
    }

    public String ycx() {
        return this.ycx;
    }
}
