package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class lz extends jz {
    public static List d(Object[] objArr) {
        objArr.getClass();
        List listAsList = Arrays.asList(objArr);
        listAsList.getClass();
        return listAsList;
    }

    public static void e(int i2, int i3, int i4, byte[] bArr, byte[] bArr2) {
        bArr.getClass();
        bArr2.getClass();
        System.arraycopy(bArr, i3, bArr2, i2, i4 - i3);
    }

    public static void f(int i2, int i3, int i4, int[] iArr, int[] iArr2) {
        iArr.getClass();
        iArr2.getClass();
        System.arraycopy(iArr, i3, iArr2, i2, i4 - i3);
    }

    public static void g(Object[] objArr, int i2, Object[] objArr2, int i3, int i4) {
        objArr.getClass();
        objArr2.getClass();
        System.arraycopy(objArr, i3, objArr2, i2, i4 - i3);
    }

    public static /* synthetic */ void h(int i2, int i3, int[] iArr, int[] iArr2) {
        if ((i3 & 8) != 0) {
            i2 = iArr.length;
        }
        f(0, 0, i2, iArr, iArr2);
    }

    public static /* synthetic */ void i(Object[] objArr, int i2, Object[] objArr2, int i3, int i4) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = objArr.length;
        }
        g(objArr, 0, objArr2, i2, i3);
    }

    public static byte[] j(int i2, int i3, byte[] bArr) {
        bArr.getClass();
        iz.b(i3, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i2, i3);
        bArrCopyOfRange.getClass();
        return bArrCopyOfRange;
    }

    public static float[] k(float[] fArr, int i2, int i3) {
        iz.b(i3, fArr.length);
        float[] fArrCopyOfRange = Arrays.copyOfRange(fArr, i2, i3);
        fArrCopyOfRange.getClass();
        return fArrCopyOfRange;
    }

    public static Object[] l(Object[] objArr, int i2, int i3) {
        objArr.getClass();
        iz.b(i3, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i2, i3);
        objArrCopyOfRange.getClass();
        return objArrCopyOfRange;
    }

    public static void m(int i2, int i3, Object obj, Object[] objArr) {
        objArr.getClass();
        Arrays.fill(objArr, i2, i3, obj);
    }

    public static void n(int i2, int[] iArr) {
        int length = iArr.length;
        iArr.getClass();
        Arrays.fill(iArr, 0, length, i2);
    }

    public static void o(float[] fArr) {
        int length = fArr.length;
        fArr.getClass();
        Arrays.fill(fArr, 0, length, 0.0f);
    }

    public static void p(long[] jArr) {
        int length = jArr.length;
        jArr.getClass();
        Arrays.fill(jArr, 0, length, -9187201950435737472L);
    }
}
