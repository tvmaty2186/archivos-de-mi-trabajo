package com.bytedance.adsdk.ycx.zb.sya.ycx;

import com.bytedance.adsdk.ycx.zb.zb.ycx.htf;
import java.util.Deque;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb extends lt {
    @Override // com.bytedance.adsdk.ycx.zb.sya.ycx.lt
    public int ycx(String str, int i2, Deque<com.bytedance.adsdk.ycx.zb.zb.ycx> deque, com.bytedance.adsdk.ycx.zb.sya.ycx ycxVar) {
        if ('\'' != ycx(i2, str)) {
            return ycxVar.ycx(str, i2, deque);
        }
        int i3 = i2 + 1;
        int length = str.length();
        int i4 = i3;
        while (i4 < length && ycx(i4, str) != '\'') {
            i4++;
        }
        if (ycx(i4, str) != '\'') {
            throw new com.bytedance.adsdk.ycx.ycx.ycx("String expression not surrounded by '", str.substring(i2));
        }
        deque.push(new htf(str.substring(i3, i4)));
        return i4 + 1;
    }
}
