package com.bytedance.adsdk.ycx.zb.sya.ycx;

import com.bytedance.adsdk.ycx.zb.zb.ycx.syc;
import defpackage.zg0;
import java.util.Deque;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ul extends lt {
    @Override // com.bytedance.adsdk.ycx.zb.sya.ycx.lt
    public int ycx(String str, int i2, Deque<com.bytedance.adsdk.ycx.zb.zb.ycx> deque, com.bytedance.adsdk.ycx.zb.sya.ycx ycxVar) {
        char cYcx;
        if (!ycx(str, i2, deque)) {
            return ycxVar.ycx(str, i2, deque);
        }
        int i3 = ycx(i2, str) == '-' ? i2 + 1 : i2;
        boolean z = false;
        while (true) {
            cYcx = ycx(i3, str);
            if (!com.bytedance.adsdk.ycx.zb.lud.ycx.sya(cYcx) && (z || cYcx != '.')) {
                break;
            }
            i3++;
            if (cYcx == '.') {
                z = true;
            }
        }
        if (cYcx != '.') {
            deque.push(new syc(str.substring(i2, i3)));
            return i3;
        }
        zg0.p("Illegal negative number format, problem interval:".concat(str.substring(i2, i3)));
        return 0;
    }

    private boolean ycx(String str, int i2, Deque<com.bytedance.adsdk.ycx.zb.zb.ycx> deque) {
        if ('-' == ycx(i2, str)) {
            if (deque.peek() != null && !com.bytedance.adsdk.ycx.zb.dj.sya.ycx(deque.peek().ycx())) {
                return false;
            }
            if (com.bytedance.adsdk.ycx.zb.lud.ycx.sya(ycx(i2 + 1, str))) {
                return true;
            }
            zg0.p("Unrecognized - symbol, not a negative number or operator, problem range:".concat(str.substring(0, i2)));
            return false;
        }
        return com.bytedance.adsdk.ycx.zb.lud.ycx.sya(ycx(i2, str));
    }
}
