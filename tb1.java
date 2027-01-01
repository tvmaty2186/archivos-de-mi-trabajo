package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class tb1 extends d94 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final char[] f4188i;
    public static final char[] j = {'T', 'N', '*', 'E'};
    public static final char[] k = {'/', ':', '+', '.'};
    public static final char l;

    static {
        char[] cArr = {'A', 'B', 'C', 'D'};
        f4188i = cArr;
        l = cArr[0];
    }

    @Override // defpackage.d94
    public final boolean[] p(String str) {
        int i2;
        int length = str.length();
        char c = l;
        if (length < 2) {
            str = c + str + c;
        } else {
            char upperCase = Character.toUpperCase(str.charAt(0));
            char upperCase2 = Character.toUpperCase(str.charAt(str.length() - 1));
            char[] cArr = f4188i;
            boolean zM = sb1.M(cArr, upperCase);
            boolean zM2 = sb1.M(cArr, upperCase2);
            char[] cArr2 = j;
            boolean zM3 = sb1.M(cArr2, upperCase);
            boolean zM4 = sb1.M(cArr2, upperCase2);
            if (zM) {
                if (!zM2) {
                    zg0.p("Invalid start/end guards: ".concat(str));
                    return null;
                }
            } else if (!zM3) {
                if (zM2 || zM4) {
                    zg0.p("Invalid start/end guards: ".concat(str));
                    return null;
                }
                str = c + str + c;
            } else if (!zM4) {
                zg0.p("Invalid start/end guards: ".concat(str));
                return null;
            }
        }
        int i3 = 20;
        for (int i4 = 1; i4 < str.length() - 1; i4++) {
            if (Character.isDigit(str.charAt(i4)) || str.charAt(i4) == '-' || str.charAt(i4) == '$') {
                i3 += 9;
            } else {
                if (!sb1.M(k, str.charAt(i4))) {
                    throw new IllegalArgumentException("Cannot encode : '" + str.charAt(i4) + '\'');
                }
                i3 += 10;
            }
        }
        boolean[] zArr = new boolean[(str.length() - 1) + i3];
        int i5 = 0;
        for (int i6 = 0; i6 < str.length(); i6++) {
            char upperCase3 = Character.toUpperCase(str.charAt(i6));
            if (i6 == 0 || i6 == str.length() - 1) {
                if (upperCase3 == '*') {
                    upperCase3 = 'C';
                } else if (upperCase3 == 'E') {
                    upperCase3 = 'D';
                } else if (upperCase3 == 'N') {
                    upperCase3 = 'B';
                } else if (upperCase3 == 'T') {
                    upperCase3 = 'A';
                }
            }
            int i7 = 0;
            while (true) {
                char[] cArr3 = sb1.r;
                if (i7 >= 20) {
                    i2 = 0;
                    break;
                }
                if (upperCase3 == cArr3[i7]) {
                    i2 = sb1.s[i7];
                    break;
                }
                i7++;
            }
            int i8 = 0;
            int i9 = 0;
            boolean z = true;
            while (i8 < 7) {
                zArr[i5] = z;
                i5++;
                if (((i2 >> (6 - i8)) & 1) == 0 || i9 == 1) {
                    z = !z;
                    i8++;
                    i9 = 0;
                } else {
                    i9++;
                }
            }
            if (i6 < str.length() - 1) {
                zArr[i5] = false;
                i5++;
            }
        }
        return zArr;
    }
}
