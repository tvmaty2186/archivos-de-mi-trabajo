package com.bytedance.sdk.openadsdk.tn;

import com.facebook.g0;
import defpackage.zg0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class dy {
    public zb ycx(String str, int i2, int i3, Map<lt, ?> map) throws htf {
        if (str.isEmpty()) {
            zg0.p("Found empty contents");
            return null;
        }
        if (i2 < 0 || i3 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i2 + 'x' + i3);
        }
        fby fbyVarValueOf = fby.L;
        int i4 = 4;
        if (map != null) {
            lt ltVar = lt.ERROR_CORRECTION;
            if (map.containsKey(ltVar)) {
                fbyVarValueOf = fby.valueOf(map.get(ltVar).toString());
            }
            lt ltVar2 = lt.MARGIN;
            if (map.containsKey(ltVar2)) {
                i4 = Integer.parseInt(map.get(ltVar2).toString());
            }
        }
        return ycx(ul.ycx(str, fbyVarValueOf, map), i2, i3, i4);
    }

    private static zb ycx(syc sycVar, int i2, int i3, int i4) {
        sya syaVarYcx = sycVar.ycx();
        if (syaVarYcx != null) {
            int iZb = syaVarYcx.zb();
            int iYcx = syaVarYcx.ycx();
            int i5 = i4 * 2;
            int i6 = iZb + i5;
            int i7 = i5 + iYcx;
            int iMax = Math.max(i2, i6);
            int iMax2 = Math.max(i3, i7);
            int iMin = Math.min(iMax / i6, iMax2 / i7);
            int i8 = (iMax - (iZb * iMin)) / 2;
            int i9 = (iMax2 - (iYcx * iMin)) / 2;
            zb zbVar = new zb(iMax, iMax2);
            int i10 = 0;
            while (i10 < iYcx) {
                int i11 = 0;
                int i12 = i8;
                while (i11 < iZb) {
                    if (syaVarYcx.ycx(i11, i10) == 1) {
                        zbVar.ycx(i12, i9, iMin, iMin);
                    }
                    i11++;
                    i12 += iMin;
                }
                i10++;
                i9 += iMin;
            }
            return zbVar;
        }
        g0.e();
        return null;
    }
}
