package defpackage;

import com.applovin.shadow.okio.Utf8;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class si7 {
    public static final byte[] c;
    public static final byte[] a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 38, 13, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, 61, 94, 0, 32, 0, 0, 0};
    public static final byte[] b = {59, 60, 62, 64, 91, 92, 93, 95, 96, 126, 33, 13, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, 40, 41, Utf8.REPLACEMENT_BYTE, 123, 125, 39, 0};
    public static final byte[] d = new byte[128];
    public static final Charset e = StandardCharsets.ISO_8859_1;

    static {
        byte[] bArr = new byte[128];
        c = bArr;
        Arrays.fill(bArr, (byte) -1);
        int i2 = 0;
        int i3 = 0;
        while (true) {
            byte[] bArr2 = a;
            if (i3 >= bArr2.length) {
                break;
            }
            byte b2 = bArr2[i3];
            if (b2 > 0) {
                c[b2] = (byte) i3;
            }
            i3++;
        }
        Arrays.fill(d, (byte) -1);
        while (true) {
            byte[] bArr3 = b;
            if (i2 >= bArr3.length) {
                return;
            }
            byte b3 = bArr3[i2];
            if (b3 > 0) {
                d[b3] = (byte) i2;
            }
            i2++;
        }
    }

    public static void a(byte[] bArr, int i2, int i3, StringBuilder sb) {
        if (i2 == 1 && i3 == 0) {
            sb.append((char) 913);
        } else if (i2 % 6 == 0) {
            sb.append((char) 924);
        } else {
            sb.append((char) 901);
        }
        int i4 = 0;
        if (i2 >= 6) {
            char[] cArr = new char[5];
            int i5 = 0;
            while (i2 - i5 >= 6) {
                long j = 0;
                for (int i6 = 0; i6 < 6; i6++) {
                    j = (j << 8) + ((long) (bArr[i5 + i6] & 255));
                }
                for (int i7 = 0; i7 < 5; i7++) {
                    cArr[i7] = (char) (j % 900);
                    j /= 900;
                }
                for (int i8 = 4; i8 >= 0; i8--) {
                    sb.append(cArr[i8]);
                }
                i5 += 6;
            }
            i4 = i5;
        }
        while (i4 < i2) {
            sb.append((char) (bArr[i4] & 255));
            i4++;
        }
    }

    public static void b(int i2, int i3, String str, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder((i3 / 3) + 1);
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(0L);
        int i4 = 0;
        while (i4 < i3) {
            sb2.setLength(0);
            int iMin = Math.min(44, i3 - i4);
            int i5 = i2 + i4;
            BigInteger bigInteger = new BigInteger("1".concat(str.substring(i5, i5 + iMin)));
            do {
                sb2.append((char) bigInteger.mod(bigIntegerValueOf).intValue());
                bigInteger = bigInteger.divide(bigIntegerValueOf);
            } while (!bigInteger.equals(bigIntegerValueOf2));
            for (int length = sb2.length() - 1; length >= 0; length--) {
                sb.append(sb2.charAt(length));
            }
            i4 += iMin;
        }
    }

    /* JADX WARN: Code duplicated, block: B:76:0x00e6 A[EDGE_INSN: B:76:0x00e6->B:57:0x00e6 BREAK  A[LOOP:0: B:3:0x000e->B:93:0x000e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x000e A[SYNTHETIC] */
    public static int c(String str, int i2, int i3, StringBuilder sb, int i4) {
        char cCharAt;
        StringBuilder sb2 = new StringBuilder(i3);
        int i5 = i4;
        int i6 = 0;
        while (true) {
            int i7 = i2 + i6;
            char cCharAt2 = str.charAt(i7);
            byte[] bArr = c;
            byte[] bArr2 = d;
            if (i5 == 0) {
                if (e(cCharAt2)) {
                    if (cCharAt2 == ' ') {
                        sb2.append((char) 26);
                    } else {
                        sb2.append((char) (cCharAt2 - 'A'));
                    }
                } else if (d(cCharAt2)) {
                    sb2.append((char) 27);
                    i5 = 1;
                } else if (bArr[cCharAt2] != -1) {
                    sb2.append((char) 28);
                    i5 = 2;
                } else {
                    sb2.append((char) 29);
                    sb2.append((char) bArr2[cCharAt2]);
                }
                i6++;
                if (i6 >= i3) {
                    break;
                    break;
                }
            } else {
                if (i5 != 1) {
                    if (i5 == 2) {
                        byte b2 = bArr[cCharAt2];
                        if (b2 != -1) {
                            sb2.append((char) b2);
                        } else if (e(cCharAt2)) {
                            sb2.append((char) 28);
                            i5 = 0;
                        } else if (d(cCharAt2)) {
                            sb2.append((char) 27);
                            i5 = 1;
                        } else {
                            int i8 = i7 + 1;
                            if (i8 >= i3 || bArr2[str.charAt(i8)] == -1) {
                                sb2.append((char) 29);
                                sb2.append((char) bArr2[cCharAt2]);
                            } else {
                                sb2.append((char) 25);
                                i5 = 3;
                            }
                        }
                    } else if (bArr2[cCharAt2] != -1) {
                        sb2.append((char) bArr2[cCharAt2]);
                    } else {
                        sb2.append((char) 29);
                        i5 = 0;
                    }
                } else if (d(cCharAt2)) {
                    if (cCharAt2 == ' ') {
                        sb2.append((char) 26);
                    } else {
                        sb2.append((char) (cCharAt2 - 'a'));
                    }
                } else if (e(cCharAt2)) {
                    sb2.append((char) 27);
                    sb2.append((char) (cCharAt2 - 'A'));
                } else if (bArr[cCharAt2] != -1) {
                    sb2.append((char) 28);
                    i5 = 2;
                } else {
                    sb2.append((char) 29);
                    sb2.append((char) bArr2[cCharAt2]);
                }
                i6++;
                if (i6 >= i3) {
                    break;
                }
            }
        }
        int length = sb2.length();
        char c2 = 0;
        for (int i9 = 0; i9 < length; i9++) {
            if (i9 % 2 != 0) {
                cCharAt = (char) (sb2.charAt(i9) + (c2 * 30));
                sb.append(cCharAt);
            } else {
                cCharAt = sb2.charAt(i9);
            }
            c2 = cCharAt;
        }
        if (length % 2 != 0) {
            sb.append((char) ((c2 * 30) + 29));
        }
        return i5;
    }

    public static boolean d(char c2) {
        if (c2 != ' ') {
            return c2 >= 'a' && c2 <= 'z';
        }
        return true;
    }

    public static boolean e(char c2) {
        if (c2 != ' ') {
            return c2 >= 'A' && c2 <= 'Z';
        }
        return true;
    }
}
