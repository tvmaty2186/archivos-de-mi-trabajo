package com.bytedance.sdk.openadsdk.tn;

import defpackage.gx8;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
final class jc {
    private final jw ycx;
    private final int[] zb;

    public jc(jw jwVar, int[] iArr) {
        if (iArr.length == 0) {
            gx8.c();
            throw null;
        }
        this.ycx = jwVar;
        int length = iArr.length;
        int i2 = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.zb = iArr;
            return;
        }
        while (i2 < length && iArr[i2] == 0) {
            i2++;
        }
        if (i2 == length) {
            this.zb = new int[]{0};
            return;
        }
        int[] iArr2 = new int[length - i2];
        this.zb = iArr2;
        System.arraycopy(iArr, i2, iArr2, 0, iArr2.length);
    }

    public jc[] sya(jc jcVar) {
        if (!this.ycx.equals(jcVar.ycx)) {
            zg0.p("GenericGFPolys do not have same GenericGF field");
            return null;
        }
        if (jcVar.sya()) {
            zg0.p("Divide by 0");
            return null;
        }
        jc jcVarYcx = this.ycx.ycx();
        int iZb = this.ycx.zb(jcVar.ycx(jcVar.zb()));
        jc jcVarYcx2 = this;
        while (jcVarYcx2.zb() >= jcVar.zb() && !jcVarYcx2.sya()) {
            int iZb2 = jcVarYcx2.zb() - jcVar.zb();
            int iSya = this.ycx.sya(jcVarYcx2.ycx(jcVarYcx2.zb()), iZb);
            jc jcVarYcx3 = jcVar.ycx(iZb2, iSya);
            jcVarYcx = jcVarYcx.ycx(this.ycx.ycx(iZb2, iSya));
            jcVarYcx2 = jcVarYcx2.ycx(jcVarYcx3);
        }
        return new jc[]{jcVarYcx, jcVarYcx2};
    }

    public jc ycx(jc jcVar) {
        if (!this.ycx.equals(jcVar.ycx)) {
            zg0.p("GenericGFPolys do not have same GenericGF field");
            return null;
        }
        if (sya()) {
            return jcVar;
        }
        if (jcVar.sya()) {
            return this;
        }
        int[] iArr = this.zb;
        int[] iArr2 = jcVar.zb;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i2 = length; i2 < iArr.length; i2++) {
            iArr3[i2] = jw.zb(iArr2[i2 - length], iArr[i2]);
        }
        return new jc(this.ycx, iArr3);
    }

    public jc zb(jc jcVar) {
        if (!this.ycx.equals(jcVar.ycx)) {
            zg0.p("GenericGFPolys do not have same GenericGF field");
            return null;
        }
        if (sya() || jcVar.sya()) {
            return this.ycx.ycx();
        }
        int[] iArr = this.zb;
        int length = iArr.length;
        int[] iArr2 = jcVar.zb;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = iArr[i2];
            for (int i4 = 0; i4 < length2; i4++) {
                int i5 = i2 + i4;
                iArr3[i5] = jw.zb(iArr3[i5], this.ycx.sya(i3, iArr2[i4]));
            }
        }
        return new jc(this.ycx, iArr3);
    }

    public int ycx(int i2) {
        int[] iArr = this.zb;
        return iArr[(iArr.length - 1) - i2];
    }

    public int[] ycx() {
        return this.zb;
    }

    public jc ycx(int i2, int i3) {
        if (i2 < 0) {
            gx8.c();
            return null;
        }
        if (i3 == 0) {
            return this.ycx.ycx();
        }
        int length = this.zb.length;
        int[] iArr = new int[i2 + length];
        int i4 = 0;
        while (true) {
            jw jwVar = this.ycx;
            if (i4 < length) {
                iArr[i4] = jwVar.sya(this.zb[i4], i3);
                i4++;
            } else {
                return new jc(jwVar, iArr);
            }
        }
    }

    public int zb() {
        return this.zb.length - 1;
    }

    public boolean sya() {
        return this.zb[0] == 0;
    }
}
