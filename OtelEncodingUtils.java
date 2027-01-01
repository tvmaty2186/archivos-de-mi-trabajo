package com.aliyun.sls.android.ot.utils;

import defpackage.ij6;
import defpackage.zg0;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
final class OtelEncodingUtils {
    private static final String ALPHABET = "0123456789abcdef";
    static final int BYTE_BASE16 = 2;
    static final int LONG_BASE16 = 16;
    static final int LONG_BYTES = 8;
    private static final int NUM_ASCII_CHARACTERS = 128;
    private static final char[] ENCODING = buildEncodingArray();
    private static final byte[] DECODING = buildDecodingArray();
    private static final boolean[] VALID_HEX = buildValidHexArray();

    private OtelEncodingUtils() {
    }

    private static byte[] buildDecodingArray() {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i2 = 0; i2 < 16; i2++) {
            bArr[ALPHABET.charAt(i2)] = (byte) i2;
        }
        return bArr;
    }

    private static char[] buildEncodingArray() {
        char[] cArr = new char[512];
        for (int i2 = 0; i2 < 256; i2++) {
            cArr[i2] = ALPHABET.charAt(i2 >>> 4);
            cArr[i2 | 256] = ALPHABET.charAt(i2 & 15);
        }
        return cArr;
    }

    private static boolean[] buildValidHexArray() {
        boolean[] zArr = new boolean[65535];
        int i2 = 0;
        while (i2 < 65535) {
            zArr[i2] = (48 <= i2 && i2 <= 57) || (97 <= i2 && i2 <= 102);
            i2++;
        }
        return zArr;
    }

    public static byte byteFromBase16(char c, char c2) {
        byte[] bArr;
        byte b;
        byte b2;
        if (c >= 128 || (b = (bArr = DECODING)[c]) == -1) {
            zg0.p(ij6.n("invalid character ", c));
            return (byte) 0;
        }
        if (c2 < 128 && (b2 = bArr[c2]) != -1) {
            return (byte) (b2 | (b << 4));
        }
        zg0.p(ij6.n("invalid character ", c2));
        return (byte) 0;
    }

    public static void byteToBase16(byte b, char[] cArr, int i2) {
        int i3 = b & 255;
        char[] cArr2 = ENCODING;
        cArr[i2] = cArr2[i3];
        cArr[i2 + 1] = cArr2[i3 | 256];
    }

    public static byte[] bytesFromBase16(CharSequence charSequence, int i2) {
        byte[] bArr = new byte[i2 / 2];
        for (int i3 = 0; i3 < i2; i3 += 2) {
            bArr[i3 / 2] = byteFromBase16(charSequence.charAt(i3), charSequence.charAt(i3 + 1));
        }
        return bArr;
    }

    public static void bytesToBase16(byte[] bArr, char[] cArr, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            byteToBase16(bArr[i3], cArr, i3 * 2);
        }
    }

    public static boolean isValidBase16Character(char c) {
        return VALID_HEX[c];
    }

    public static boolean isValidBase16String(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (!isValidBase16Character(charSequence.charAt(i2))) {
                return false;
            }
        }
        return true;
    }

    public static long longFromBase16String(CharSequence charSequence, int i2) {
        return (((long) byteFromBase16(charSequence.charAt(i2 + 14), charSequence.charAt(i2 + 15))) & 255) | ((((long) byteFromBase16(charSequence.charAt(i2), charSequence.charAt(i2 + 1))) & 255) << 56) | ((((long) byteFromBase16(charSequence.charAt(i2 + 2), charSequence.charAt(i2 + 3))) & 255) << 48) | ((((long) byteFromBase16(charSequence.charAt(i2 + 4), charSequence.charAt(i2 + 5))) & 255) << 40) | ((((long) byteFromBase16(charSequence.charAt(i2 + 6), charSequence.charAt(i2 + 7))) & 255) << 32) | ((((long) byteFromBase16(charSequence.charAt(i2 + 8), charSequence.charAt(i2 + 9))) & 255) << 24) | ((((long) byteFromBase16(charSequence.charAt(i2 + 10), charSequence.charAt(i2 + 11))) & 255) << 16) | ((((long) byteFromBase16(charSequence.charAt(i2 + 12), charSequence.charAt(i2 + 13))) & 255) << 8);
    }

    public static void longToBase16String(long j, char[] cArr, int i2) {
        byteToBase16((byte) ((j >> 56) & 255), cArr, i2);
        byteToBase16((byte) ((j >> 48) & 255), cArr, i2 + 2);
        byteToBase16((byte) ((j >> 40) & 255), cArr, i2 + 4);
        byteToBase16((byte) ((j >> 32) & 255), cArr, i2 + 6);
        byteToBase16((byte) ((j >> 24) & 255), cArr, i2 + 8);
        byteToBase16((byte) ((j >> 16) & 255), cArr, i2 + 10);
        byteToBase16((byte) ((j >> 8) & 255), cArr, i2 + 12);
        byteToBase16((byte) (j & 255), cArr, i2 + 14);
    }
}
