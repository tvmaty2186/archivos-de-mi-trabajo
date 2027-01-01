package com.bytedance.adsdk.zb.ycx.zb;

import defpackage.j2b;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb extends ul<Integer> {
    public zb(List<com.bytedance.adsdk.zb.ul.ycx<Integer>> list) {
        super(list);
    }

    public int jw() {
        return sya(sya(), lud());
    }

    public int sya(com.bytedance.adsdk.zb.ul.ycx<Integer> ycxVar, float f) {
        if (ycxVar.ycx == null || ycxVar.zb == null) {
            j2b.h("Missing values for keyframe.");
            return 0;
        }
        if (this.sya == null) {
            return com.bytedance.adsdk.zb.lt.zb.ycx(com.bytedance.adsdk.zb.lt.lud.zb(f, 0.0f, 1.0f), ycxVar.ycx.intValue(), ycxVar.zb.intValue());
        }
        ycxVar.ul.getClass();
        dj();
        fby();
        throw null;
    }

    @Override // com.bytedance.adsdk.zb.ycx.zb.ycx
    /* JADX INFO: renamed from: zb, reason: merged with bridge method [inline-methods] */
    public Integer ycx(com.bytedance.adsdk.zb.ul.ycx<Integer> ycxVar, float f) {
        return Integer.valueOf(sya(ycxVar, f));
    }
}
