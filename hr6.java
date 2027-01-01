package defpackage;

import java.util.Arrays;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class hr6 {
    public int[] a = new int[16];
    public int b;

    public final void a(int i2) {
        int i3 = this.b + 1;
        int[] iArr = this.a;
        if (iArr.length < i3) {
            this.a = Arrays.copyOf(iArr, Math.max(i3, (iArr.length * 3) / 2));
        }
        int[] iArr2 = this.a;
        int i4 = this.b;
        iArr2[i4] = i2;
        this.b = i4 + 1;
    }

    public final int b(int i2) {
        if (i2 >= 0 && i2 < this.b) {
            return this.a[i2];
        }
        l2c.i("Index must be between 0 and size");
        return 0;
    }

    public final int c(int i2) {
        int i3;
        if (i2 < 0 || i2 >= (i3 = this.b)) {
            l2c.i("Index must be between 0 and size");
            return 0;
        }
        int[] iArr = this.a;
        int i4 = iArr[i2];
        if (i2 != i3 - 1) {
            lz.f(i2, i2 + 1, i3, iArr, iArr);
        }
        this.b--;
        return i4;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hr6) {
            hr6 hr6Var = (hr6) obj;
            int i2 = hr6Var.b;
            int i3 = this.b;
            if (i2 == i3) {
                int[] iArr = this.a;
                int[] iArr2 = hr6Var.a;
                IntRange intRangeJ = jg8.j(0, i3);
                int i4 = intRangeJ.a;
                int i5 = intRangeJ.b;
                if (i4 > i5) {
                    return true;
                }
                while (iArr[i4] == iArr2[i4]) {
                    if (i4 == i5) {
                        return true;
                    }
                    i4++;
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.a;
        int i2 = this.b;
        int iHashCode = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            iHashCode += Integer.hashCode(iArr[i3]) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        int[] iArr = this.a;
        int i2 = this.b;
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = iArr[i3];
            if (i3 == -1) {
                sb.append((CharSequence) "...");
                return sb.toString();
            }
            if (i3 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append(i4);
        }
        sb.append((CharSequence) "]");
        return sb.toString();
    }
}
