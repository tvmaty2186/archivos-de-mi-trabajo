package com.bytedance.sdk.component.adexpress.dynamic.lud;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class jc {
    public static List<zb.ycx> ycx(float f, List<zb.ycx> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<zb.ycx> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((zb.ycx) it.next().clone());
        }
        int size = arrayList.size();
        boolean z = true;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            zb.ycx ycxVar = (zb.ycx) obj;
            boolean z2 = ycxVar.zb;
            float f2 = ycxVar.ycx;
            if (z2) {
                i2 = (int) (i2 + f2);
            } else {
                i3 = (int) (i3 + f2);
                z = false;
            }
        }
        if (!z || f <= i2) {
            float f3 = i2;
            float f4 = f < f3 ? f / f3 : 1.0f;
            float f5 = f > f3 ? (f - f3) / i3 : 0.0f;
            if (f5 > 1.0f) {
                ArrayList arrayList2 = new ArrayList();
                int size2 = arrayList.size();
                boolean z3 = false;
                int i5 = 0;
                while (i5 < size2) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    zb.ycx ycxVar2 = (zb.ycx) obj2;
                    if (!ycxVar2.zb) {
                        float f6 = ycxVar2.sya;
                        if (f6 != 0.0f && ycxVar2.ycx * f5 > f6) {
                            ycxVar2.ycx = f6;
                            ycxVar2.zb = true;
                            z3 = true;
                        }
                    }
                    arrayList2.add(ycxVar2);
                }
                if (z3) {
                    return ycx(f, arrayList2);
                }
            }
            int size3 = arrayList.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size3) {
                Object obj3 = arrayList.get(i7);
                i7++;
                zb.ycx ycxVar3 = (zb.ycx) obj3;
                boolean z4 = ycxVar3.zb;
                float f7 = ycxVar3.ycx;
                if (z4) {
                    ycxVar3.ycx = ycx(f7 * f4);
                } else {
                    ycxVar3.ycx = ycx(f7 * f5);
                }
                i6 = (int) (i6 + ycxVar3.ycx);
            }
            float f8 = i6;
            if (f8 < f) {
                float f9 = f - f8;
                for (int size4 = 0; size4 < arrayList.size() && f9 > 0.0f; size4 = (size4 + 1) % arrayList.size()) {
                    zb.ycx ycxVar4 = (zb.ycx) arrayList.get(size4);
                    if ((f < f3 && ycxVar4.zb) || (f > f3 && !ycxVar4.zb)) {
                        ycxVar4.ycx += 0.0625f;
                        f9 -= 0.0625f;
                    }
                }
            }
        }
        return arrayList;
    }

    public static float ycx(float f) {
        return (float) Math.ceil((f * 16.0f) / 16.0f);
    }
}
