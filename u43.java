package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.FormatException;
import java.util.EnumMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class u43 extends d94 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4258i;

    public /* synthetic */ u43(int i2) {
        this.f4258i = i2;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0064  */
    /* JADX WARN: Code duplicated, block: B:23:0x007f  */
    /* JADX WARN: Code duplicated, block: B:25:0x008e  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ed A[LOOP:1: B:44:0x00ea->B:46:0x00ed, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x010b A[LOOP:2: B:48:0x0109->B:49:0x010b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x0182  */
    /* JADX WARN: Code duplicated, block: B:71:0x0191  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a8 A[LOOP:4: B:74:0x01a6->B:75:0x01a8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:94:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0193 A[SYNTHETIC] */
    @Override // defpackage.d94
    public final boolean[] p(String str) {
        int i2;
        int iD;
        int i3;
        int iD2;
        int iDigit;
        int iD3;
        int i4;
        int iD4;
        int i5;
        int iDigit2;
        int i6;
        int iD5;
        int i7;
        int iDigit3;
        boolean[] zArr = null;
        switch (this.f4258i) {
            case 0:
                int length = str.length();
                if (length == 12) {
                    try {
                        str = str + ppa.N(str);
                        i2 = t43.w[Character.digit(str.charAt(0), 10)];
                        zArr = new boolean[95];
                        iD = d94.d(zArr, 0, ppa.r, true);
                        for (i3 = 1; i3 <= 6; i3++) {
                            iDigit = Character.digit(str.charAt(i3), 10);
                            if (((i2 >> (6 - i3)) & 1) == 1) {
                                iDigit += 10;
                            }
                            iD += d94.d(zArr, iD, ppa.v[iDigit], false);
                        }
                        iD2 = d94.d(zArr, iD, ppa.s, false) + iD;
                        for (int i8 = 7; i8 <= 12; i8++) {
                            iD2 += d94.d(zArr, iD2, ppa.u[Character.digit(str.charAt(i8), 10)], true);
                        }
                        d94.d(zArr, iD2, ppa.r, true);
                    } catch (FormatException e) {
                        zg0.t(e);
                    }
                } else if (length == 13) {
                    try {
                        if (!ppa.M(str)) {
                            throw new IllegalArgumentException("Contents do not pass checksum");
                        }
                        i2 = t43.w[Character.digit(str.charAt(0), 10)];
                        zArr = new boolean[95];
                        iD = d94.d(zArr, 0, ppa.r, true);
                        while (i3 <= 6) {
                            iDigit = Character.digit(str.charAt(i3), 10);
                            if (((i2 >> (6 - i3)) & 1) == 1) {
                                iDigit += 10;
                            }
                            iD += d94.d(zArr, iD, ppa.v[iDigit], false);
                        }
                        iD2 = d94.d(zArr, iD, ppa.s, false) + iD;
                        while (i8 <= 12) {
                            iD2 += d94.d(zArr, iD2, ppa.u[Character.digit(str.charAt(i8), 10)], true);
                        }
                        d94.d(zArr, iD2, ppa.r, true);
                    } catch (FormatException unused) {
                        zg0.p("Illegal contents");
                    }
                } else {
                    zg0.p("Requested contents should be 12 or 13 digits long, but got ".concat(String.valueOf(length)));
                }
                return zArr;
            case 1:
                int length2 = str.length();
                if (length2 == 7) {
                    try {
                        str = str + ppa.N(str);
                        zArr = new boolean[67];
                        iD3 = d94.d(zArr, 0, ppa.r, true);
                        for (i4 = 0; i4 <= 3; i4++) {
                            iD3 += d94.d(zArr, iD3, ppa.u[Character.digit(str.charAt(i4), 10)], false);
                        }
                        iD4 = d94.d(zArr, iD3, ppa.s, false) + iD3;
                        for (i5 = 4; i5 <= 7; i5++) {
                            iD4 += d94.d(zArr, iD4, ppa.u[Character.digit(str.charAt(i5), 10)], true);
                        }
                        d94.d(zArr, iD4, ppa.r, true);
                    } catch (FormatException e2) {
                        zg0.t(e2);
                    }
                } else if (length2 == 8) {
                    try {
                        if (!ppa.M(str)) {
                            throw new IllegalArgumentException("Contents do not pass checksum");
                        }
                        zArr = new boolean[67];
                        iD3 = d94.d(zArr, 0, ppa.r, true);
                        while (i4 <= 3) {
                            iD3 += d94.d(zArr, iD3, ppa.u[Character.digit(str.charAt(i4), 10)], false);
                        }
                        iD4 = d94.d(zArr, iD3, ppa.s, false) + iD3;
                        while (i5 <= 7) {
                            iD4 += d94.d(zArr, iD4, ppa.u[Character.digit(str.charAt(i5), 10)], true);
                        }
                        d94.d(zArr, iD4, ppa.r, true);
                    } catch (FormatException unused2) {
                        zg0.p("Illegal contents");
                    }
                } else {
                    zg0.p("Requested contents should be 8 digits long, but got ".concat(String.valueOf(length2)));
                }
                return zArr;
            default:
                int length3 = str.length();
                if (length3 == 7) {
                    try {
                        str = str + ppa.N(t43.O(str));
                        iDigit2 = Character.digit(str.charAt(0), 10);
                        if (iDigit2 != 0) {
                            i6 = t43.x[iDigit2][Character.digit(str.charAt(7), 10)];
                            zArr = new boolean[51];
                            iD5 = d94.d(zArr, 0, ppa.r, true);
                            for (i7 = 1; i7 <= 6; i7++) {
                                iDigit3 = Character.digit(str.charAt(i7), 10);
                                if (((i6 >> (6 - i7)) & 1) == 1) {
                                    iDigit3 += 10;
                                }
                                iD5 += d94.d(zArr, iD5, ppa.v[iDigit3], false);
                            }
                            d94.d(zArr, iD5, ppa.t, false);
                        } else {
                            i6 = t43.x[iDigit2][Character.digit(str.charAt(7), 10)];
                            zArr = new boolean[51];
                            iD5 = d94.d(zArr, 0, ppa.r, true);
                            while (i7 <= 6) {
                                iDigit3 = Character.digit(str.charAt(i7), 10);
                                if (((i6 >> (6 - i7)) & 1) == 1) {
                                    iDigit3 += 10;
                                }
                                iD5 += d94.d(zArr, iD5, ppa.v[iDigit3], false);
                            }
                            d94.d(zArr, iD5, ppa.t, false);
                        }
                    } catch (FormatException e3) {
                        zg0.t(e3);
                    }
                } else if (length3 == 8) {
                    try {
                        if (!ppa.M(str)) {
                            throw new IllegalArgumentException("Contents do not pass checksum");
                        }
                        iDigit2 = Character.digit(str.charAt(0), 10);
                        if (iDigit2 != 0 || iDigit2 == 1) {
                            i6 = t43.x[iDigit2][Character.digit(str.charAt(7), 10)];
                            zArr = new boolean[51];
                            iD5 = d94.d(zArr, 0, ppa.r, true);
                            while (i7 <= 6) {
                                iDigit3 = Character.digit(str.charAt(i7), 10);
                                if (((i6 >> (6 - i7)) & 1) == 1) {
                                    iDigit3 += 10;
                                }
                                iD5 += d94.d(zArr, iD5, ppa.v[iDigit3], false);
                            }
                            d94.d(zArr, iD5, ppa.t, false);
                        } else {
                            zg0.p("Number system must be 0 or 1");
                        }
                    } catch (FormatException unused3) {
                        zg0.p("Illegal contents");
                    }
                } else {
                    zg0.p("Requested contents should be 8 digits long, but got ".concat(String.valueOf(length3)));
                }
                return zArr;
        }
    }

    @Override // defpackage.d94
    public final int q() {
        return 9;
    }

    @Override // defpackage.d94, defpackage.hwb
    public final um0 z(String str, BarcodeFormat barcodeFormat, EnumMap enumMap) {
        switch (this.f4258i) {
            case 0:
                if (barcodeFormat == BarcodeFormat.EAN_13) {
                    return super.z(str, barcodeFormat, enumMap);
                }
                zg0.p("Can only encode EAN_13, but got ".concat(String.valueOf(barcodeFormat)));
                return null;
            case 1:
                if (barcodeFormat == BarcodeFormat.EAN_8) {
                    return super.z(str, barcodeFormat, enumMap);
                }
                zg0.p("Can only encode EAN_8, but got ".concat(String.valueOf(barcodeFormat)));
                return null;
            default:
                if (barcodeFormat == BarcodeFormat.UPC_E) {
                    return super.z(str, barcodeFormat, enumMap);
                }
                zg0.p("Can only encode UPC_E, but got ".concat(String.valueOf(barcodeFormat)));
                return null;
        }
    }
}
