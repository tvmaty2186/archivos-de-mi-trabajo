package com.bytedance.sdk.openadsdk.tn;

import defpackage.v10;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class wie {
    private final jw ycx;
    private final List<jc> zb;

    public wie(jw jwVar) {
        this.ycx = jwVar;
        ArrayList arrayList = new ArrayList();
        this.zb = arrayList;
        arrayList.add(new jc(jwVar, new int[]{1}));
    }

    private jc ycx(int i2) {
        if (i2 >= this.zb.size()) {
            jc jcVarZb = (jc) v10.c(1, this.zb);
            for (int size = this.zb.size(); size <= i2; size++) {
                jw jwVar = this.ycx;
                jcVarZb = jcVarZb.zb(new jc(jwVar, new int[]{1, jwVar.ycx(jwVar.zb() + (size - 1))}));
                this.zb.add(jcVarZb);
            }
        }
        return this.zb.get(i2);
    }

    public void ycx(int[] iArr, int i2) {
        if (i2 != 0) {
            int length = iArr.length - i2;
            if (length > 0) {
                jc jcVarYcx = ycx(i2);
                int[] iArr2 = new int[length];
                System.arraycopy(iArr, 0, iArr2, 0, length);
                int[] iArrYcx = new jc(this.ycx, iArr2).ycx(i2, 1).sya(jcVarYcx)[1].ycx();
                int length2 = i2 - iArrYcx.length;
                for (int i3 = 0; i3 < length2; i3++) {
                    iArr[length + i3] = 0;
                }
                System.arraycopy(iArrYcx, 0, iArr, length + length2, iArrYcx.length);
                return;
            }
            zg0.p("No data bytes provided");
            return;
        }
        zg0.p("No error correction bytes");
    }
}
