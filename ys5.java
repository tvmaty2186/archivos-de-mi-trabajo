package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.os.Build;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ys5 extends rg9 {
    public final List c;
    public final long d;
    public final long e;

    public ys5(List list, long j, long j2) {
        this.c = list;
        this.d = j;
        this.e = j2;
    }

    @Override // defpackage.rg9
    public final Shader b(long j) {
        int i2;
        char c;
        int[] iArr;
        int i3;
        long j2 = this.d;
        float fD = vc7.b(j2) == Float.POSITIVE_INFINITY ? mm9.d(j) : vc7.b(j2);
        float fB = vc7.c(j2) == Float.POSITIVE_INFINITY ? mm9.b(j) : vc7.c(j2);
        long j3 = this.e;
        float fD2 = vc7.b(j3) == Float.POSITIVE_INFINITY ? mm9.d(j) : vc7.b(j3);
        float fB2 = vc7.c(j3) == Float.POSITIVE_INFINITY ? mm9.b(j) : vc7.c(j3);
        long jC = lu0.c(fD, fB);
        long jC2 = lu0.c(fD2, fB2);
        List list = this.c;
        list.getClass();
        float[] fArr = null;
        if (list.size() < 2) {
            zg0.p("colors must have length of at least 2 if colorStops is omitted.");
            return null;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            i2 = 0;
        } else {
            int size = list.size() - 1;
            i2 = 0;
            for (int i4 = 1; i4 < size; i4++) {
                if (kd1.c(((kd1) list.get(i4)).a) == 0.0f) {
                    i2++;
                }
            }
        }
        float fB3 = vc7.b(jC);
        float fC = vc7.c(jC);
        float fB4 = vc7.b(jC2);
        float fC2 = vc7.c(jC2);
        if (Build.VERSION.SDK_INT >= 26) {
            int size2 = list.size();
            int[] iArr2 = new int[size2];
            for (int i5 = 0; i5 < size2; i5++) {
                iArr2[i5] = in7.I0(((kd1) list.get(i5)).a);
            }
            iArr = iArr2;
            c = 0;
        } else {
            int[] iArr3 = new int[list.size() + i2];
            int size3 = list.size() - 1;
            int size4 = list.size();
            int i6 = 0;
            for (int i7 = 0; i7 < size4; i7++) {
                long j4 = ((kd1) list.get(i7)).a;
                if (kd1.c(j4) != 0.0f) {
                    i3 = i6 + 1;
                    iArr3[i6] = in7.I0(j4);
                } else if (i7 == 0) {
                    i3 = i6 + 1;
                    iArr3[i6] = in7.I0(kd1.a(((kd1) list.get(1)).a, 0.0f));
                } else {
                    if (i7 == size3) {
                        i3 = i6 + 1;
                        iArr3[i6] = in7.I0(kd1.a(((kd1) list.get(i7 - 1)).a, 0.0f));
                    } else {
                        int i8 = i6 + 1;
                        iArr3[i6] = in7.I0(kd1.a(((kd1) list.get(i7 - 1)).a, 0.0f));
                        i6 += 2;
                        iArr3[i8] = in7.I0(kd1.a(((kd1) list.get(i7 + 1)).a, 0.0f));
                    }
                }
                i6 = i3;
            }
            c = 0;
            iArr = iArr3;
        }
        if (i2 != 0) {
            fArr = new float[list.size() + i2];
            fArr[c] = 0.0f;
            int size5 = list.size() - 1;
            int i9 = 1;
            for (int i10 = 1; i10 < size5; i10++) {
                long j5 = ((kd1) list.get(i10)).a;
                float size6 = i10 / (list.size() - 1);
                int i11 = i9 + 1;
                fArr[i9] = size6;
                if (kd1.c(j5) == 0.0f) {
                    i9 += 2;
                    fArr[i11] = size6;
                } else {
                    i9 = i11;
                }
            }
            fArr[i9] = 1.0f;
        }
        return new LinearGradient(fB3, fC, fB4, fC2, iArr, fArr, Shader.TileMode.CLAMP);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ys5)) {
            return false;
        }
        ys5 ys5Var = (ys5) obj;
        return Intrinsics.b(this.c, ys5Var.c) && vc7.a(this.d, ys5Var.d) && vc7.a(this.e, ys5Var.e);
    }

    public final int hashCode() {
        int iHashCode = this.c.hashCode() * 961;
        int i2 = vc7.e;
        return Integer.hashCode(0) + y02.c(y02.c(iHashCode, 31, this.d), 31, this.e);
    }

    public final String toString() {
        String str;
        long j = this.d;
        String str2 = "";
        if (lu0.W(j)) {
            str = "start=" + ((Object) vc7.f(j)) + ", ";
        } else {
            str = "";
        }
        long j2 = this.e;
        if (lu0.W(j2)) {
            str2 = "end=" + ((Object) vc7.f(j2)) + ", ";
        }
        return "LinearGradient(colors=" + this.c + ", stops=null, " + str + str2 + "tileMode=" + ((Object) "Clamp") + ')';
    }
}
