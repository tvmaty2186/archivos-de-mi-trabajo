package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b4 extends x3 {
    public static b4 c;

    public final boolean A(int i2) {
        if (i2 <= 0 || q().charAt(i2 - 1) == '\n') {
            return false;
        }
        return i2 == q().length() || q().charAt(i2) == '\n';
    }

    @Override // defpackage.x3
    public final int[] f(int i2) {
        int length = q().length();
        if (length <= 0 || i2 >= length) {
            return null;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        while (i2 < length && q().charAt(i2) == '\n' && (q().charAt(i2) == '\n' || (i2 != 0 && q().charAt(i2 - 1) != '\n'))) {
            i2++;
        }
        if (i2 >= length) {
            return null;
        }
        int i3 = i2 + 1;
        while (i3 < length && !A(i3)) {
            i3++;
        }
        return l(i2, i3);
    }

    @Override // defpackage.x3
    public final int[] u(int i2) {
        int length = q().length();
        if (length <= 0 || i2 <= 0) {
            return null;
        }
        if (i2 > length) {
            i2 = length;
        }
        while (i2 > 0 && q().charAt(i2 - 1) == '\n' && !A(i2)) {
            i2--;
        }
        if (i2 <= 0) {
            return null;
        }
        int i3 = i2 - 1;
        while (i3 > 0 && (q().charAt(i3) == '\n' || (i3 != 0 && q().charAt(i3 - 1) != '\n'))) {
            i3--;
        }
        return l(i3, i2);
    }
}
