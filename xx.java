package defpackage;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class xx implements wx, zx {
    public final Function2 a;

    public xx(Function2 function2) {
        this.a = function2;
    }

    @Override // defpackage.wx
    public final void a(int i2, int[] iArr, LayoutDirection layoutDirection, xe2 xe2Var, int[] iArr2) {
        int i3;
        int i4;
        xe2Var.getClass();
        iArr.getClass();
        layoutDirection.getClass();
        iArr2.getClass();
        if (iArr.length == 0) {
            return;
        }
        int iB = xe2Var.B(8.0f);
        if (layoutDirection == LayoutDirection.Rtl) {
            int length = iArr.length - 1;
            i3 = 0;
            i4 = 0;
            while (-1 < length) {
                int i5 = iArr[length];
                int iMin = Math.min(i3, i2 - i5);
                iArr2[length] = iMin;
                int iMin2 = Math.min(iB, (i2 - iMin) - i5);
                int i6 = iArr2[length] + i5 + iMin2;
                length--;
                i4 = iMin2;
                i3 = i6;
            }
        } else {
            int length2 = iArr.length;
            i3 = 0;
            i4 = 0;
            int i7 = 0;
            int i8 = 0;
            while (i7 < length2) {
                int i9 = iArr[i7];
                int iMin3 = Math.min(i3, i2 - i9);
                iArr2[i8] = iMin3;
                int iMin4 = Math.min(iB, (i2 - iMin3) - i9);
                int i10 = iArr2[i8] + i9 + iMin4;
                i7++;
                i4 = iMin4;
                i3 = i10;
                i8++;
            }
        }
        int i11 = i3 - i4;
        Function2 function2 = this.a;
        if (function2 == null || i11 >= i2) {
            return;
        }
        int iIntValue = ((Number) function2.invoke(Integer.valueOf(i2 - i11), layoutDirection)).intValue();
        int length3 = iArr2.length;
        for (int i12 = 0; i12 < length3; i12++) {
            iArr2[i12] = iArr2[i12] + iIntValue;
        }
    }

    @Override // defpackage.zx
    public final void b(xe2 xe2Var, int i2, int[] iArr, int[] iArr2) {
        xe2Var.getClass();
        iArr.getClass();
        iArr2.getClass();
        a(i2, iArr, LayoutDirection.Ltr, xe2Var, iArr2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof xx) {
            return yz2.a(8.0f, 8.0f) && Intrinsics.b(this.a, ((xx) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((Float.hashCode(8.0f) * 31) + 1) * 31;
        Function2 function2 = this.a;
        return iHashCode + (function2 == null ? 0 : function2.hashCode());
    }

    @Override // defpackage.wx
    public final float i() {
        return 8.0f;
    }

    public final String toString() {
        return "Arrangement#spacedAligned(" + ((Object) yz2.b(8.0f)) + ", " + this.a + ')';
    }
}
