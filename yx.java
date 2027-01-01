package defpackage;

import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class yx implements wx {
    @Override // defpackage.wx
    public final void a(int i2, int[] iArr, LayoutDirection layoutDirection, xe2 xe2Var, int[] iArr2) {
        xe2Var.getClass();
        iArr.getClass();
        layoutDirection.getClass();
        iArr2.getClass();
        int i3 = 0;
        if (layoutDirection == LayoutDirection.Ltr) {
            iArr.getClass();
            iArr2.getClass();
            int length = iArr.length;
            int i4 = 0;
            int i5 = 0;
            while (i3 < length) {
                int i6 = iArr[i3];
                iArr2[i4] = i5;
                i5 += i6;
                i3++;
                i4++;
            }
            return;
        }
        iArr.getClass();
        iArr2.getClass();
        int length2 = iArr.length;
        int i7 = 0;
        while (i3 < length2) {
            i7 += iArr[i3];
            i3++;
        }
        int i8 = i2 - i7;
        int length3 = iArr.length;
        while (true) {
            length3--;
            if (-1 >= length3) {
                return;
            }
            int i9 = iArr[length3];
            iArr2[length3] = i8;
            i8 += i9;
        }
    }

    public final String toString() {
        return "Arrangement#Start";
    }
}
