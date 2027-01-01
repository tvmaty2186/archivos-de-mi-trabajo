package com.bytedance.adsdk.ycx.zb.sya.ycx;

import com.bytedance.adsdk.ycx.zb.zb.ycx.wwx;
import java.util.Deque;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya extends lt {
    private int ycx(String str, int i2, Deque<com.bytedance.adsdk.ycx.zb.zb.ycx> deque) {
        int i3;
        int i4 = 0;
        while (true) {
            i3 = i4 + i2;
            char cYcx = ycx(i3, str);
            if (!com.bytedance.adsdk.ycx.zb.lud.ycx.zb(cYcx) && !com.bytedance.adsdk.ycx.zb.lud.ycx.sya(cYcx) && '.' != cYcx && '[' != cYcx && ']' != cYcx && '_' != cYcx && '$' != cYcx) {
                break;
            }
            i4++;
        }
        String strSubstring = str.substring(i2, i3);
        if (com.bytedance.adsdk.ycx.zb.dj.ycx.ycx(strSubstring) != null) {
            deque.push(new com.bytedance.adsdk.ycx.zb.zb.ycx.ul(strSubstring));
            return i3;
        }
        deque.push(new wwx(strSubstring));
        return i3;
    }

    @Override // com.bytedance.adsdk.ycx.zb.sya.ycx.lt
    public int ycx(String str, int i2, Deque<com.bytedance.adsdk.ycx.zb.zb.ycx> deque, com.bytedance.adsdk.ycx.zb.sya.ycx ycxVar) {
        char cYcx = ycx(i2, str);
        if (!com.bytedance.adsdk.ycx.zb.lud.ycx.zb(cYcx) && cYcx != '$') {
            return ycxVar.ycx(str, i2, deque);
        }
        return ycx(str, i2, deque);
    }
}
