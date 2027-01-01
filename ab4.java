package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ab4 {
    public final float[] a;
    public final int[] b;

    public ab4(float[] fArr, int[] iArr) {
        this.a = fArr;
        this.b = iArr;
    }

    public final void a(ab4 ab4Var) {
        int i2 = 0;
        while (true) {
            int[] iArr = ab4Var.b;
            if (i2 >= iArr.length) {
                return;
            }
            this.a[i2] = ab4Var.a[i2];
            this.b[i2] = iArr[i2];
            i2++;
        }
    }

    public final ab4 b(float[] fArr) {
        int iB0;
        int[] iArr = new int[fArr.length];
        for (int i2 = 0; i2 < fArr.length; i2++) {
            float f = fArr[i2];
            float[] fArr2 = this.a;
            int iBinarySearch = Arrays.binarySearch(fArr2, f);
            int[] iArr2 = this.b;
            if (iBinarySearch >= 0) {
                iB0 = iArr2[iBinarySearch];
            } else {
                int i3 = -(iBinarySearch + 1);
                if (i3 == 0) {
                    iB0 = iArr2[0];
                } else if (i3 == iArr2.length - 1) {
                    iB0 = iArr2[iArr2.length - 1];
                } else {
                    int i4 = i3 - 1;
                    float f2 = fArr2[i4];
                    iB0 = hw6.b0((f - f2) / (fArr2[i3] - f2), iArr2[i4], iArr2[i3]);
                }
            }
            iArr[i2] = iB0;
        }
        return new ab4(fArr, iArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ab4.class != obj.getClass()) {
            return false;
        }
        ab4 ab4Var = (ab4) obj;
        return Arrays.equals(this.a, ab4Var.a) && Arrays.equals(this.b, ab4Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Arrays.hashCode(this.a) * 31);
    }
}
