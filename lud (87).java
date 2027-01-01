package com.bytedance.adsdk.zb.ycx.zb;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lud extends ul<com.bytedance.adsdk.zb.sya.zb.dj> {
    private final com.bytedance.adsdk.zb.sya.zb.dj dj;

    public lud(List<com.bytedance.adsdk.zb.ul.ycx<com.bytedance.adsdk.zb.sya.zb.dj>> list) {
        super(list);
        com.bytedance.adsdk.zb.sya.zb.dj djVar = list.get(0).ycx;
        int iSya = djVar != null ? djVar.sya() : 0;
        this.dj = new com.bytedance.adsdk.zb.sya.zb.dj(new float[iSya], new int[iSya]);
    }

    @Override // com.bytedance.adsdk.zb.ycx.zb.ycx
    /* JADX INFO: renamed from: zb, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.zb.sya.zb.dj ycx(com.bytedance.adsdk.zb.ul.ycx<com.bytedance.adsdk.zb.sya.zb.dj> ycxVar, float f) {
        this.dj.ycx(ycxVar.ycx, ycxVar.zb, f);
        return this.dj;
    }
}
