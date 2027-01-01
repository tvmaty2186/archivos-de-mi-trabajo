package com.bytedance.adsdk.ycx.zb.sya.ycx;

import com.bytedance.adsdk.ycx.zb.zb.ycx.dy;
import defpackage.js1;
import defpackage.zg0;
import java.util.Deque;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class fby extends lt {
    @Override // com.bytedance.adsdk.ycx.zb.sya.ycx.lt
    public int ycx(String str, int i2, Deque<com.bytedance.adsdk.ycx.zb.zb.ycx> deque, com.bytedance.adsdk.ycx.zb.sya.ycx ycxVar) {
        if (!com.bytedance.adsdk.ycx.zb.lud.ycx.dj(ycx(i2, str))) {
            return ycxVar.ycx(str, i2, deque);
        }
        int i3 = i2 + 1;
        String str2 = new String(new char[]{ycx(i2, str), ycx(i3, str)});
        if (com.bytedance.adsdk.ycx.zb.dj.sya.ycx(str2) != null) {
            deque.push(new dy(com.bytedance.adsdk.ycx.zb.dj.sya.ycx(str2)));
            return i2 + 2;
        }
        String strValueOf = String.valueOf(ycx(i2, str));
        if (com.bytedance.adsdk.ycx.zb.dj.sya.ycx(strValueOf) != null) {
            deque.push(new dy(com.bytedance.adsdk.ycx.zb.dj.sya.ycx(strValueOf)));
            return i3;
        }
        zg0.s(js1.o("Unrecognized:", strValueOf, "examine:"), str.substring(0, i2));
        return 0;
    }
}
