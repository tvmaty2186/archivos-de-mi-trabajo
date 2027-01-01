package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import defpackage.d94;
import defpackage.sb1;
import defpackage.um0;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.EnumMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends d94 {
    public static Code128Writer$CType d0(int i2, String str) {
        int length = str.length();
        if (i2 >= length) {
            return Code128Writer$CType.UNCODABLE;
        }
        char cCharAt = str.charAt(i2);
        if (cCharAt == 241) {
            return Code128Writer$CType.FNC_1;
        }
        if (cCharAt < '0' || cCharAt > '9') {
            return Code128Writer$CType.UNCODABLE;
        }
        int i3 = i2 + 1;
        if (i3 >= length) {
            return Code128Writer$CType.ONE_DIGIT;
        }
        char cCharAt2 = str.charAt(i3);
        return (cCharAt2 < '0' || cCharAt2 > '9') ? Code128Writer$CType.ONE_DIGIT : Code128Writer$CType.TWO_DIGITS;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:45:0x008d  */
    @Override // defpackage.d94
    public final boolean[] p(String str) {
        int i2;
        int i3;
        Code128Writer$CType code128Writer$CTypeD0;
        Code128Writer$CType code128Writer$CTypeD1;
        char cCharAt;
        int i4;
        int iCharAt;
        int[][] iArr = sb1.t;
        int length = str.length();
        if (length <= 0 || length > 80) {
            zg0.p("Contents length should be between 1 and 80 characters, but got ".concat(String.valueOf(length)));
            return null;
        }
        for (int i5 = 0; i5 < length; i5++) {
            char cCharAt2 = str.charAt(i5);
            switch (cCharAt2) {
                case 241:
                case 242:
                case 243:
                case 244:
                    break;
                default:
                    if (cCharAt2 > 127) {
                        zg0.p("Bad character in input: ".concat(String.valueOf(cCharAt2)));
                        return null;
                    }
                    break;
                    break;
            }
        }
        ArrayList arrayList = new ArrayList();
        int i6 = 1;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i7 < length) {
            Code128Writer$CType code128Writer$CTypeD2 = d0(i7, str);
            Code128Writer$CType code128Writer$CType = Code128Writer$CType.ONE_DIGIT;
            if (code128Writer$CTypeD2 == code128Writer$CType) {
                i3 = 100;
                i2 = 103;
            } else {
                i2 = 103;
                Code128Writer$CType code128Writer$CType2 = Code128Writer$CType.UNCODABLE;
                if (code128Writer$CTypeD2 != code128Writer$CType2) {
                    i3 = 99;
                    if (i9 != 99) {
                        if (i9 == 100) {
                            Code128Writer$CType code128Writer$CType3 = Code128Writer$CType.FNC_1;
                            if (code128Writer$CTypeD2 != code128Writer$CType3 && (code128Writer$CTypeD0 = d0(i7 + 2, str)) != code128Writer$CType2 && code128Writer$CTypeD0 != code128Writer$CType) {
                                if (code128Writer$CTypeD0 != code128Writer$CType3) {
                                    int i10 = i7 + 4;
                                    while (true) {
                                        code128Writer$CTypeD1 = d0(i10, str);
                                        if (code128Writer$CTypeD1 != Code128Writer$CType.TWO_DIGITS) {
                                            break;
                                        }
                                        i10 += 2;
                                    }
                                    if (code128Writer$CTypeD1 != Code128Writer$CType.ONE_DIGIT) {
                                        i3 = 99;
                                    }
                                } else if (d0(i7 + 3, str) == Code128Writer$CType.TWO_DIGITS) {
                                    i3 = 99;
                                }
                            }
                            i3 = 100;
                        } else {
                            if (code128Writer$CTypeD2 == Code128Writer$CType.FNC_1) {
                                code128Writer$CTypeD2 = d0(i7 + 1, str);
                            }
                            if (code128Writer$CTypeD2 == Code128Writer$CType.TWO_DIGITS) {
                                i3 = 99;
                            } else {
                                i3 = 100;
                            }
                        }
                    }
                } else if (i7 >= str.length() || ((cCharAt = str.charAt(i7)) >= ' ' && (i9 != 101 || cCharAt >= '`'))) {
                    i3 = 100;
                } else {
                    i3 = 101;
                }
            }
            if (i3 == i9) {
                switch (str.charAt(i7)) {
                    case 241:
                        iCharAt = 102;
                        break;
                    case 242:
                        iCharAt = 97;
                        break;
                    case 243:
                        iCharAt = 96;
                        break;
                    case 244:
                        iCharAt = i9 == 101 ? 101 : 100;
                        break;
                    default:
                        if (i9 == 100) {
                            iCharAt = str.charAt(i7) - ' ';
                        } else if (i9 != 101) {
                            iCharAt = Integer.parseInt(str.substring(i7, i7 + 2));
                            i7++;
                        } else {
                            char cCharAt3 = str.charAt(i7);
                            iCharAt = cCharAt3 - ' ';
                            if (iCharAt < 0) {
                                iCharAt = cCharAt3 + '@';
                            }
                        }
                        break;
                }
                i7++;
            } else {
                if (i9 != 0) {
                    i4 = i3;
                } else if (i3 != 100) {
                    i4 = i3 != 101 ? 105 : i2;
                } else {
                    i4 = 104;
                }
                i9 = i3;
                iCharAt = i4;
            }
            arrayList.add(iArr[iCharAt]);
            i8 += iCharAt * i6;
            if (i7 != 0) {
                i6++;
            }
        }
        arrayList.add(iArr[i8 % 103]);
        arrayList.add(iArr[106]);
        int size = arrayList.size();
        int i11 = 0;
        int i12 = 0;
        while (i12 < size) {
            Object obj = arrayList.get(i12);
            i12++;
            for (int i13 : (int[]) obj) {
                i11 += i13;
            }
        }
        boolean[] zArr = new boolean[i11];
        int size2 = arrayList.size();
        int i14 = 0;
        int iD = 0;
        while (i14 < size2) {
            Object obj2 = arrayList.get(i14);
            i14++;
            iD += d94.d(zArr, iD, (int[]) obj2, true);
        }
        return zArr;
    }

    @Override // defpackage.d94, defpackage.hwb
    public final um0 z(String str, BarcodeFormat barcodeFormat, EnumMap enumMap) {
        if (barcodeFormat == BarcodeFormat.CODE_128) {
            return super.z(str, barcodeFormat, enumMap);
        }
        zg0.p("Can only encode CODE_128, but got ".concat(String.valueOf(barcodeFormat)));
        return null;
    }
}
