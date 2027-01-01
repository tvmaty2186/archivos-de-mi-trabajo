package defpackage;

import android.graphics.Rect;
import com.google.android.flexbox.FlexItem;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class rib {
    public boolean b;
    public boolean c;
    public int[] d;
    public int e;
    public int f;
    public Rect g;
    public final int[] a = new int[4];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4054h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4055i = -1;

    public static int a(int i2, int[] iArr) {
        return (i2 < 0 || i2 >= iArr.length) ? iArr[0] : iArr[i2];
    }

    public static int c(int i2, int i3) {
        return (i2 & FlexItem.MAX_SIZE) | ((i3 * 17) << 24);
    }

    public final void b(b31 b31Var, boolean z, Rect rect, int[] iArr) {
        int i2;
        int i3;
        int iWidth = rect.width();
        int iHeight = rect.height();
        int i4 = !z ? 1 : 0;
        int i5 = i4 * iWidth;
        while (true) {
            int i6 = 0;
            do {
                int i7 = 1;
                int i8 = 0;
                while (true) {
                    if (i8 >= i7 || i7 > 64) {
                        i2 = i8 & 3;
                        if (i8 >= 4) {
                            i3 = i8 >> 2;
                            break;
                        } else {
                            i3 = iWidth;
                            break;
                        }
                    }
                    if (b31Var.b() < 4) {
                        i2 = -1;
                        i3 = 0;
                        break;
                    } else {
                        i8 = (i8 << 4) | b31Var.i(4);
                        i7 <<= 2;
                    }
                }
                int iMin = Math.min(i3, iWidth - i6);
                if (iMin > 0) {
                    int i9 = i5 + iMin;
                    Arrays.fill(iArr, i5, i9, this.a[i2]);
                    i6 += iMin;
                    i5 = i9;
                }
            } while (i6 < iWidth);
            i4 += 2;
            if (i4 >= iHeight) {
                return;
            }
            i5 = i4 * iWidth;
            b31Var.c();
        }
    }
}
