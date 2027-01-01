package com.bytedance.adsdk.ycx.zb.sya.ycx;

import java.util.Deque;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class lud extends lt {
    @Override // com.bytedance.adsdk.ycx.zb.sya.ycx.lt
    public int ycx(String str, int i2, Deque<com.bytedance.adsdk.ycx.zb.zb.ycx> deque, com.bytedance.adsdk.ycx.zb.sya.ycx ycxVar) {
        char cYcx;
        int i3 = i2;
        while (true) {
            cYcx = ycx(i3, str);
            if (!com.bytedance.adsdk.ycx.zb.lud.ycx.zb(cYcx) && !com.bytedance.adsdk.ycx.zb.lud.ycx.sya(cYcx)) {
                break;
            }
            i3++;
        }
        if (cYcx != '(') {
            return ycxVar.ycx(str, i2, deque);
        }
        deque.push(new com.bytedance.adsdk.ycx.zb.zb.ycx.jc(str.substring(i2, i3)));
        return i3 + 1;
    }
}
