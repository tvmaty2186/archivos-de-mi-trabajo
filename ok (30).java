package com.bytedance.adsdk.zb.ycx.zb;

import defpackage.j2b;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ok extends ul<com.bytedance.adsdk.zb.ul.sya> {
    private final com.bytedance.adsdk.zb.ul.sya dj;

    public ok(List<com.bytedance.adsdk.zb.ul.ycx<com.bytedance.adsdk.zb.ul.sya>> list) {
        super(list);
        this.dj = new com.bytedance.adsdk.zb.ul.sya();
    }

    @Override // com.bytedance.adsdk.zb.ycx.zb.ycx
    /* JADX INFO: renamed from: zb, reason: merged with bridge method [inline-methods] */
    public com.bytedance.adsdk.zb.ul.sya ycx(com.bytedance.adsdk.zb.ul.ycx<com.bytedance.adsdk.zb.ul.sya> ycxVar, float f) {
        com.bytedance.adsdk.zb.ul.sya syaVar;
        com.bytedance.adsdk.zb.ul.sya syaVar2 = ycxVar.ycx;
        if (syaVar2 == null || (syaVar = ycxVar.zb) == null) {
            j2b.h("Missing values for keyframe.");
            return null;
        }
        com.bytedance.adsdk.zb.ul.sya syaVar3 = syaVar2;
        com.bytedance.adsdk.zb.ul.sya syaVar4 = syaVar;
        if (this.sya == null) {
            this.dj.ycx(com.bytedance.adsdk.zb.lt.lud.ycx(syaVar3.ycx(), syaVar4.ycx(), f), com.bytedance.adsdk.zb.lt.lud.ycx(syaVar3.zb(), syaVar4.zb(), f));
            return this.dj;
        }
        ycxVar.ul.getClass();
        dj();
        fby();
        throw null;
    }
}
