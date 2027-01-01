package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class wn7 extends rb3 {
    public static final char[] c = {'+'};
    public static final char[] d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final boolean a;
    public final boolean[] b;

    public wn7(String str, boolean z) {
        if (str.matches(".*[0-9A-Za-z].*")) {
            zg0.p("Alphanumeric ASCII characters are always 'safe' and should not be escaped.");
            throw null;
        }
        if (z && str.contains(" ")) {
            zg0.p("plusForSpace cannot be specified when space is a 'safe' character");
            throw null;
        }
        if (str.contains("%")) {
            zg0.p("The '%' character cannot be specified as 'safe'");
            throw null;
        }
        this.a = z;
        char[] charArray = str.toCharArray();
        int iMax = 122;
        for (char c2 : charArray) {
            iMax = Math.max((int) c2, iMax);
        }
        boolean[] zArr = new boolean[iMax + 1];
        for (int i2 = 48; i2 <= 57; i2++) {
            zArr[i2] = true;
        }
        for (int i3 = 65; i3 <= 90; i3++) {
            zArr[i3] = true;
        }
        for (int i4 = 97; i4 <= 122; i4++) {
            zArr[i4] = true;
        }
        for (char c3 : charArray) {
            zArr[c3] = true;
        }
        this.b = zArr;
    }

    @Override // defpackage.rb3
    public final String a(String str) {
        int codePoint;
        int i2;
        char[] cArr;
        int length = str.length();
        int i3 = 0;
        while (i3 < length) {
            char cCharAt = str.charAt(i3);
            boolean[] zArr = this.b;
            if (cCharAt >= zArr.length || !zArr[cCharAt]) {
                int length2 = str.length();
                char[] cArr2 = (char[]) zr7.a.get();
                int i4 = 0;
                int length3 = 0;
                while (i3 < length2) {
                    if (i3 >= length2) {
                        l2c.i("Index exceeds specified range");
                        return null;
                    }
                    int i5 = i3 + 1;
                    char cCharAt2 = str.charAt(i3);
                    if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                        if (cCharAt2 > 56319) {
                            codePoint = cCharAt2;
                            codePoint = cCharAt2;
                            throw new IllegalArgumentException("Unexpected low surrogate character '" + cCharAt2 + "' with value " + ((int) cCharAt2) + " at index " + i3);
                        }
                        if (i5 == length2) {
                            codePoint = -cCharAt2;
                        } else {
                            char cCharAt3 = str.charAt(i5);
                            if (!Character.isLowSurrogate(cCharAt3)) {
                                throw new IllegalArgumentException("Expected low surrogate but got char '" + cCharAt3 + "' with value " + ((int) cCharAt3) + " at index " + i5);
                            }
                            codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                        }
                    }
                    if (codePoint < 0) {
                        zg0.p("Trailing high surrogate at end of input");
                        return null;
                    }
                    if (codePoint >= zArr.length || !zArr[codePoint]) {
                        if (codePoint == 32 && this.a) {
                            cArr = c;
                        } else {
                            char[] cArr3 = d;
                            if (codePoint <= 127) {
                                cArr = new char[]{'%', cArr3[codePoint >>> 4], cArr3[codePoint & 15]};
                            } else {
                                i2 = 1;
                                if (codePoint <= 2047) {
                                    cArr = new char[]{'%', cArr3[12 | (codePoint >>> 10)], cArr3[(codePoint >>> 6) & 15], '%', cArr3[((codePoint >>> 4) & 3) | 8], cArr3[codePoint & 15]};
                                } else if (codePoint <= 65535) {
                                    cArr = new char[]{'%', 'E', cArr3[codePoint >>> 12], '%', cArr3[((codePoint >>> 10) & 3) | 8], cArr3[(codePoint >>> 6) & 15], '%', cArr3[((codePoint >>> 4) & 3) | 8], cArr3[codePoint & 15]};
                                } else {
                                    if (codePoint > 1114111) {
                                        zg0.p(dv9.h("Invalid unicode character value ", codePoint));
                                        return null;
                                    }
                                    cArr = new char[]{'%', 'F', cArr3[(codePoint >>> 18) & 7], '%', cArr3[((codePoint >>> 16) & 3) | 8], cArr3[(codePoint >>> 12) & 15], '%', cArr3[((codePoint >>> 10) & 3) | 8], cArr3[(codePoint >>> 6) & 15], '%', cArr3[((codePoint >>> 4) & 3) | 8], cArr3[codePoint & 15]};
                                }
                            }
                        }
                        i2 = 1;
                    } else {
                        i2 = 1;
                        cArr = null;
                    }
                    int i6 = (Character.isSupplementaryCodePoint(codePoint) ? 2 : i2) + i3;
                    if (cArr != null) {
                        int i7 = i3 - i4;
                        int i8 = length3 + i7;
                        int length4 = cArr.length + i8;
                        if (cArr2.length < length4) {
                            char[] cArr4 = new char[k5c.B(length4, length2, i3, 32)];
                            if (length3 > 0) {
                                System.arraycopy(cArr2, 0, cArr4, 0, length3);
                            }
                            cArr2 = cArr4;
                        }
                        if (i7 > 0) {
                            str.getChars(i4, i3, cArr2, length3);
                            length3 = i8;
                        }
                        if (cArr.length > 0) {
                            System.arraycopy(cArr, 0, cArr2, length3, cArr.length);
                            length3 += cArr.length;
                        }
                        i4 = i6;
                    }
                    i3 = i6;
                    while (i3 < length2) {
                        char cCharAt4 = str.charAt(i3);
                        if (cCharAt4 >= zArr.length || !zArr[cCharAt4]) {
                            break;
                        }
                        i3++;
                    }
                }
                int i9 = length2 - i4;
                if (i9 > 0) {
                    int i10 = i9 + length3;
                    if (cArr2.length < i10) {
                        char[] cArr5 = new char[i10];
                        if (length3 > 0) {
                            System.arraycopy(cArr2, 0, cArr5, 0, length3);
                        }
                        cArr2 = cArr5;
                    }
                    str.getChars(i4, length2, cArr2, length3);
                    length3 = i10;
                }
                return new String(cArr2, 0, length3);
            }
            i3++;
        }
        return str;
    }
}
