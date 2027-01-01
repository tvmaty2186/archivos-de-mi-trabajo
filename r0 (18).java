package com.mbridge.msdk.foundation.tools;

import com.applovin.shadow.okio.Utf8;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class r0 {
    private static final char[] a = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};
    private static final byte[] b = new byte[128];
    private static Map<Character, Character> c;
    private static char[] d;

    static {
        HashMap map = new HashMap();
        c = map;
        map.put('A', 'v');
        c.put('B', 'S');
        c.put('C', 'o');
        c.put('D', 'a');
        c.put('E', 'j');
        c.put('F', 'c');
        c.put('G', '7');
        c.put('H', 'd');
        c.put('I', 'R');
        c.put('J', 'z');
        c.put('K', 'p');
        c.put('L', 'W');
        c.put('M', 'i');
        c.put('N', 'f');
        c.put('O', 'G');
        c.put('P', 'y');
        c.put('Q', 'N');
        c.put('R', 'x');
        c.put('S', 'Z');
        c.put('T', 'n');
        c.put('U', 'V');
        c.put('V', '5');
        c.put('W', 'k');
        c.put('X', '+');
        c.put('Y', 'D');
        c.put('Z', 'H');
        c.put('a', 'L');
        c.put('b', 'Y');
        c.put('c', 'h');
        c.put('d', 'J');
        c.put('e', '4');
        c.put('f', '6');
        c.put('g', 'l');
        c.put('h', 't');
        c.put('i', '0');
        c.put('j', 'U');
        c.put('k', '3');
        c.put('l', 'Q');
        c.put('m', 'r');
        c.put('n', 'g');
        c.put('o', 'E');
        c.put('p', 'u');
        c.put('q', 'q');
        c.put('r', '8');
        c.put('s', 's');
        c.put('t', 'w');
        c.put('u', '/');
        c.put('v', 'X');
        c.put('w', 'M');
        c.put('x', 'e');
        c.put('y', 'B');
        c.put('z', 'A');
        c.put('0', 'T');
        c.put('1', '2');
        c.put('2', 'F');
        c.put('3', 'b');
        c.put('4', '9');
        c.put('5', 'P');
        c.put('6', '1');
        c.put('7', 'O');
        c.put('8', 'I');
        c.put('9', 'K');
        c.put('+', 'm');
        c.put('/', 'C');
        d = new char[64];
        int i2 = 0;
        int i3 = 0;
        while (true) {
            char[] cArr = a;
            if (i3 >= cArr.length) {
                break;
            }
            d[i3] = c.get(Character.valueOf(cArr[i3])).charValue();
            i3++;
        }
        int i4 = 0;
        while (true) {
            byte[] bArr = b;
            if (i4 >= bArr.length) {
                break;
            }
            bArr[i4] = 127;
            i4++;
        }
        while (true) {
            char[] cArr2 = d;
            if (i2 >= cArr2.length) {
                return;
            }
            b[cArr2[i2]] = (byte) i2;
            i2++;
        }
    }

    public static String a(byte[] bArr, int i2, int i3) {
        if (i3 <= 0) {
            return "";
        }
        try {
            char[] cArr = new char[((i3 / 3) << 2) + 4];
            int i4 = 0;
            while (i3 >= 3) {
                int i5 = ((bArr[i2] & 255) << 16) + ((bArr[i2 + 1] & 255) << 8) + (bArr[i2 + 2] & 255);
                char[] cArr2 = d;
                cArr[i4] = cArr2[i5 >> 18];
                cArr[i4 + 1] = cArr2[(i5 >> 12) & 63];
                int i6 = i4 + 3;
                cArr[i4 + 2] = cArr2[(i5 >> 6) & 63];
                i4 += 4;
                cArr[i6] = cArr2[i5 & 63];
                i2 += 3;
                i3 -= 3;
            }
            if (i3 == 1) {
                int i7 = bArr[i2] & 255;
                char[] cArr3 = d;
                cArr[i4] = cArr3[i7 >> 2];
                cArr[i4 + 1] = cArr3[(i7 << 4) & 63];
                int i8 = i4 + 3;
                cArr[i4 + 2] = '=';
                i4 += 4;
                cArr[i8] = '=';
            } else if (i3 == 2) {
                int i9 = ((bArr[i2] & 255) << 8) + (bArr[i2 + 1] & 255);
                char[] cArr4 = d;
                cArr[i4] = cArr4[i9 >> 10];
                cArr[i4 + 1] = cArr4[(i9 >> 4) & 63];
                int i10 = i4 + 3;
                cArr[i4 + 2] = cArr4[(i9 << 2) & 63];
                i4 += 4;
                cArr[i10] = '=';
            }
            return new String(cArr, 0, i4);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String b(String str) {
        byte[] bArrA = a(str);
        if (bArrA == null || bArrA.length <= 0) {
            return null;
        }
        return new String(bArrA);
    }

    public static String c(String str) {
        return a(str.getBytes());
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003d A[Catch: Exception -> 0x005b, TryCatch #0 {Exception -> 0x005b, blocks: (B:2:0x0000, B:5:0x0009, B:7:0x0019, B:9:0x001d, B:13:0x002c, B:15:0x0032, B:17:0x0037, B:23:0x004c, B:19:0x003d, B:21:0x0044, B:10:0x0023, B:27:0x0055), top: B:31:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0044 A[Catch: Exception -> 0x005b, TryCatch #0 {Exception -> 0x005b, blocks: (B:2:0x0000, B:5:0x0009, B:7:0x0019, B:9:0x001d, B:13:0x002c, B:15:0x0032, B:17:0x0037, B:23:0x004c, B:19:0x003d, B:21:0x0044, B:10:0x0023, B:27:0x0055), top: B:31:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    public static byte[] a(String str) {
        int i2;
        int i3;
        try {
            int length = str.length();
            char[] cArr = new char[length < 259 ? length : 259];
            int i4 = ((length >> 2) * 3) + 3;
            byte[] bArr = new byte[i4];
            int i5 = 0;
            int iA = 0;
            int i6 = 0;
            while (i5 < length) {
                int i7 = i5 + 256;
                if (i7 <= length) {
                    str.getChars(i5, i7, cArr, i6);
                    i2 = i6 + 256;
                } else {
                    str.getChars(i5, length, cArr, i6);
                    i2 = (length - i5) + i6;
                }
                int i8 = i6;
                while (i6 < i2) {
                    char c2 = cArr[i6];
                    if (c2 != '=') {
                        byte[] bArr2 = b;
                        if (c2 < bArr2.length && bArr2[c2] != 127) {
                            i3 = i8 + 1;
                            cArr[i8] = c2;
                            if (i3 == 4) {
                                iA += a(cArr, bArr, iA);
                                i8 = 0;
                            } else {
                                i8 = i3;
                            }
                        }
                    } else {
                        i3 = i8 + 1;
                        cArr[i8] = c2;
                        if (i3 == 4) {
                            iA += a(cArr, bArr, iA);
                            i8 = 0;
                        } else {
                            i8 = i3;
                        }
                    }
                    i6++;
                }
                i5 = i7;
                i6 = i8;
            }
            if (iA == i4) {
                return bArr;
            }
            byte[] bArr3 = new byte[iA];
            System.arraycopy(bArr, 0, bArr3, 0, iA);
            return bArr3;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String a(byte[] bArr) {
        return a(bArr, 0, bArr.length);
    }

    private static int a(char[] cArr, byte[] bArr, int i2) {
        try {
            char c2 = cArr[3];
            char c3 = c2 == '=' ? (char) 2 : (char) 3;
            char c4 = cArr[2];
            if (c4 == '=') {
                c3 = 1;
            }
            byte[] bArr2 = b;
            byte b2 = bArr2[cArr[0]];
            byte b3 = bArr2[cArr[1]];
            byte b4 = bArr2[c4];
            byte b5 = bArr2[c2];
            if (c3 == 1) {
                bArr[i2] = (byte) (((b3 >> 4) & 3) | ((b2 << 2) & 252));
                return 1;
            }
            if (c3 == 2) {
                bArr[i2] = (byte) ((3 & (b3 >> 4)) | ((b2 << 2) & 252));
                bArr[i2 + 1] = (byte) (((b3 << 4) & PsExtractor.VIDEO_STREAM_MASK) | ((b4 >> 2) & 15));
                return 2;
            }
            if (c3 == 3) {
                bArr[i2] = (byte) (((b2 << 2) & 252) | ((b3 >> 4) & 3));
                bArr[i2 + 1] = (byte) (((b3 << 4) & PsExtractor.VIDEO_STREAM_MASK) | ((b4 >> 2) & 15));
                bArr[i2 + 2] = (byte) (((b4 << 6) & 192) | (b5 & Utf8.REPLACEMENT_BYTE));
                return 3;
            }
            throw new RuntimeException("Internal Error");
        } catch (Exception unused) {
            return 0;
        }
    }
}
