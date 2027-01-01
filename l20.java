package defpackage;

import android.util.Pair;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.m0;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class l20 {
    public static final l20 c = new l20(new int[]{2}, 8);
    public static final l20 d = new l20(new int[]{2, 5, 6}, 8);
    public static final ImmutableMap e;
    public final int[] a;
    public final int b;

    static {
        m0 m0Var = new m0(4);
        m0Var.f(5, 6);
        m0Var.f(17, 6);
        m0Var.f(7, 6);
        m0Var.f(18, 6);
        m0Var.f(6, 8);
        m0Var.f(8, 8);
        m0Var.f(14, 8);
        e = m0Var.a(true);
    }

    public l20(int[] iArr, int i2) {
        if (iArr != null) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.a = iArrCopyOf;
            Arrays.sort(iArrCopyOf);
        } else {
            this.a = new int[0];
        }
        this.b = i2;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0089  */
    public final Pair a(ox3 ox3Var) {
        int iIntValue;
        String str = ox3Var.l;
        str.getClass();
        int iA = qk6.a(str, ox3Var.f3848i);
        Integer numValueOf = Integer.valueOf(iA);
        ImmutableMap immutableMap = e;
        if (immutableMap.containsKey(numValueOf)) {
            int[] iArr = this.a;
            int i2 = 6;
            if (iA == 18 && Arrays.binarySearch(iArr, 18) < 0) {
                iA = 6;
            } else if (iA == 8 && Arrays.binarySearch(iArr, 8) < 0) {
                iA = 7;
            }
            if (Arrays.binarySearch(iArr, iA) < 0) {
                return null;
            }
            int i3 = ox3Var.y;
            if (i3 == -1 || iA == 18) {
                int i4 = ox3Var.z;
                if (i4 == -1) {
                    i4 = 48000;
                }
                if (iya.a >= 29) {
                    iIntValue = i20.b(iA, i4);
                } else {
                    Integer num = (Integer) immutableMap.getOrDefault(Integer.valueOf(iA), 0);
                    num.getClass();
                    iIntValue = num.intValue();
                }
                i3 = iIntValue;
            } else if (i3 <= this.b) {
            }
            int i5 = iya.a;
            if (i5 > 28) {
                i2 = i3;
            } else if (i3 == 7) {
                i2 = 8;
            } else if (i3 != 3 && i3 != 4 && i3 != 5) {
                i2 = i3;
            }
            if (i5 <= 26 && "fugu".equals(iya.b) && i2 == 1) {
                i2 = 2;
            }
            int iK = iya.k(i2);
            if (iK != 0) {
                return Pair.create(Integer.valueOf(iA), Integer.valueOf(iK));
            }
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l20)) {
            return false;
        }
        l20 l20Var = (l20) obj;
        return Arrays.equals(this.a, l20Var.a) && this.b == l20Var.b;
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.a) * 31) + this.b;
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", supportedEncodings=" + Arrays.toString(this.a) + "]";
    }
}
