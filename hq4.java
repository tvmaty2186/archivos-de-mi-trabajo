package defpackage;

import com.google.zxing.BarcodeFormat;
import java.util.EnumMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class hq4 extends d94 {
    public static final int[] j = {1, 1, 1, 1};
    public static final int[] k = {3, 1, 1};
    public static final int[][] l = {new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2949i;

    public /* synthetic */ hq4(int i2) {
        this.f2949i = i2;
    }

    public static void d0(boolean[] zArr, int i2, int[] iArr) {
        int length = iArr.length;
        int i3 = 0;
        while (i3 < length) {
            int i4 = i2 + 1;
            zArr[i2] = iArr[i3] != 0;
            i3++;
            i2 = i4;
        }
    }

    public static int e0(int i2, String str) {
        int iIndexOf = 0;
        int i3 = 1;
        for (int length = str.length() - 1; length >= 0; length--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(length)) * i3;
            i3++;
            if (i3 > i2) {
                i3 = 1;
            }
        }
        return iIndexOf % 47;
    }

    public static void f0(int i2, int[] iArr) {
        for (int i3 = 0; i3 < 9; i3++) {
            int i4 = 1;
            if (((1 << (8 - i3)) & i2) != 0) {
                i4 = 2;
            }
            iArr[i3] = i4;
        }
    }

    public static void g0(int i2, int[] iArr) {
        for (int i3 = 0; i3 < 9; i3++) {
            int i4 = 1;
            if (((1 << (8 - i3)) & i2) == 0) {
                i4 = 0;
            }
            iArr[i3] = i4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0176  */
    @Override // defpackage.d94
    public final boolean[] p(String str) {
        int i2 = 9;
        boolean[] zArr = null;
        switch (this.f2949i) {
            case 0:
                int length = str.length();
                if (length % 2 != 0) {
                    zg0.p("The length of the input should be even");
                } else if (length <= 80) {
                    zArr = new boolean[(length * 9) + 9];
                    int iD = d94.d(zArr, 0, j, true);
                    for (int i3 = 0; i3 < length; i3 += 2) {
                        int iDigit = Character.digit(str.charAt(i3), 10);
                        int iDigit2 = Character.digit(str.charAt(i3 + 1), 10);
                        int[] iArr = new int[10];
                        for (int i4 = 0; i4 < 5; i4++) {
                            int i5 = i4 * 2;
                            int[][] iArr2 = l;
                            iArr[i5] = iArr2[iDigit][i4];
                            iArr[i5 + 1] = iArr2[iDigit2][i4];
                        }
                        iD += d94.d(zArr, iD, iArr, true);
                    }
                    d94.d(zArr, iD, k, true);
                } else {
                    zg0.p("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
                }
                return zArr;
            case 1:
                int[] iArr3 = sb1.u;
                int length2 = str.length();
                if (length2 <= 80) {
                    for (int i6 = 0; i6 < length2; i6++) {
                        if ("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i6)) < 0) {
                            int length3 = str.length();
                            StringBuilder sb = new StringBuilder();
                            int i7 = 0;
                            while (true) {
                                if (i7 >= length3) {
                                    str = sb.toString();
                                    length2 = str.length();
                                    if (length2 <= 80) {
                                        break;
                                    }
                                    zg0.p(ij6.k(length2, "Requested contents should be less than 80 digits long, but got ", " (extended full ASCII mode)"));
                                } else {
                                    char cCharAt = str.charAt(i7);
                                    if (cCharAt == 0) {
                                        sb.append("%U");
                                    } else if (cCharAt == ' ') {
                                        sb.append(cCharAt);
                                    } else if (cCharAt == '@') {
                                        sb.append("%V");
                                    } else if (cCharAt == '`') {
                                        sb.append("%W");
                                    } else if (cCharAt == '-' || cCharAt == '.') {
                                        sb.append(cCharAt);
                                    } else if (cCharAt <= 26) {
                                        sb.append('$');
                                        sb.append((char) (cCharAt + '@'));
                                    } else if (cCharAt < ' ') {
                                        sb.append('%');
                                        sb.append((char) (cCharAt + '&'));
                                    } else if (cCharAt <= ',' || cCharAt == '/' || cCharAt == ':') {
                                        sb.append('/');
                                        sb.append((char) (cCharAt + ' '));
                                    } else if (cCharAt <= '9') {
                                        sb.append(cCharAt);
                                    } else if (cCharAt <= '?') {
                                        sb.append('%');
                                        sb.append((char) (cCharAt + 11));
                                    } else if (cCharAt <= 'Z') {
                                        sb.append(cCharAt);
                                    } else if (cCharAt <= '_') {
                                        sb.append('%');
                                        sb.append((char) (cCharAt - 16));
                                    } else if (cCharAt <= 'z') {
                                        sb.append('+');
                                        sb.append((char) (cCharAt - ' '));
                                    } else {
                                        if (cCharAt > 127) {
                                            throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + str.charAt(i7) + "'");
                                        }
                                        sb.append('%');
                                        sb.append((char) (cCharAt - '+'));
                                    }
                                    i7++;
                                }
                            }
                        }
                    }
                    int[] iArr4 = new int[9];
                    int i8 = length2 + 25;
                    for (int i9 = 0; i9 < length2; i9++) {
                        f0(iArr3["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i9))], iArr4);
                        for (int i10 = 0; i10 < 9; i10++) {
                            i8 += iArr4[i10];
                        }
                    }
                    zArr = new boolean[i8];
                    f0(148, iArr4);
                    int iD2 = d94.d(zArr, 0, iArr4, true);
                    int[] iArr5 = {1};
                    int iD3 = d94.d(zArr, iD2, iArr5, false) + iD2;
                    for (int i11 = 0; i11 < length2; i11++) {
                        f0(iArr3["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i11))], iArr4);
                        int iD4 = d94.d(zArr, iD3, iArr4, true) + iD3;
                        iD3 = d94.d(zArr, iD4, iArr5, false) + iD4;
                    }
                    f0(148, iArr4);
                    d94.d(zArr, iD3, iArr4, true);
                } else {
                    zg0.p("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length2)));
                }
                return zArr;
            default:
                int[] iArr6 = sb1.v;
                int length4 = str.length();
                if (length4 <= 80) {
                    int[] iArr7 = new int[9];
                    int length5 = ((str.length() + 4) * 9) + 1;
                    g0(iArr6[47], iArr7);
                    zArr = new boolean[length5];
                    d0(zArr, 0, iArr7);
                    for (int i12 = 0; i12 < length4; i12++) {
                        g0(iArr6["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(i12))], iArr7);
                        d0(zArr, i2, iArr7);
                        i2 += 9;
                    }
                    int iE0 = e0(20, str);
                    g0(iArr6[iE0], iArr7);
                    d0(zArr, i2, iArr7);
                    StringBuilder sbN = js1.n(str);
                    sbN.append("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".charAt(iE0));
                    g0(iArr6[e0(15, sbN.toString())], iArr7);
                    d0(zArr, i2 + 9, iArr7);
                    g0(iArr6[47], iArr7);
                    d0(zArr, i2 + 18, iArr7);
                    zArr[i2 + 27] = true;
                } else {
                    zg0.p("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length4)));
                }
                return zArr;
        }
    }

    @Override // defpackage.d94, defpackage.hwb
    public final um0 z(String str, BarcodeFormat barcodeFormat, EnumMap enumMap) {
        switch (this.f2949i) {
            case 0:
                if (barcodeFormat == BarcodeFormat.ITF) {
                    return super.z(str, barcodeFormat, enumMap);
                }
                zg0.p("Can only encode ITF, but got ".concat(String.valueOf(barcodeFormat)));
                return null;
            case 1:
                if (barcodeFormat == BarcodeFormat.CODE_39) {
                    return super.z(str, barcodeFormat, enumMap);
                }
                zg0.p("Can only encode CODE_39, but got ".concat(String.valueOf(barcodeFormat)));
                return null;
            default:
                if (barcodeFormat == BarcodeFormat.CODE_93) {
                    return super.z(str, barcodeFormat, enumMap);
                }
                zg0.p("Can only encode CODE_93, but got ".concat(String.valueOf(barcodeFormat)));
                return null;
        }
    }
}
