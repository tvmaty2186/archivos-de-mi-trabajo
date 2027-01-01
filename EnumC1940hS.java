package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class EnumC1940hS {
    public static byte[] A00;
    public static String[] A01 = {"5OO1eWJNP7Y3s5cQVhBQzuf4m1TAFPYu", "jypq8Huvx", "jrpdYYVceDk6A6K9eES7EYlVVXbr1rnB", "0AH7qFhs7PL8sRdpBGyIu3", "QWErYf377ArBGiXitK75JQXJw", "6gjozywHn1tStRqNZ4amJv", "kQUf5kbyDrtyo", "1dtSAN9pZ"};
    public static final /* synthetic */ EnumC1940hS[] A02;
    public static final EnumC1940hS A03;
    public static final EnumC1940hS A04;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            byte b = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 3);
            if (A01[7].length() != 9) {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[6] = "4K3nSgRyXAG8o";
            strArr[4] = "A3wHnoq4BiJ6LQy7c3XTOTZiL";
            bArrCopyOfRange[i5] = b;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{117, 114, 122, 115, 106, 122, 107, 124, 124, 119, 106, 113, 118, 109, 106};
    }

    static {
        A01();
        A04 = new EnumC1940hS(A00(4, 11, 58), 0);
        A03 = new EnumC1940hS(A00(0, 4, 63), 1);
        A02 = A02();
    }

    public EnumC1940hS(String str, int i2) {
        super(str, i2);
    }

    public static /* synthetic */ EnumC1940hS[] A02() {
        EnumC1940hS[] enumC1940hSArr = new EnumC1940hS[2];
        enumC1940hSArr[0] = A04;
        if (A01[3].length() != 22) {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[5] = "JlDjy95TN7ugX9lllrmiZN";
        strArr[1] = "bmzAisU8h";
        enumC1940hSArr[1] = A03;
        return enumC1940hSArr;
    }

    public static EnumC1940hS valueOf(String str) {
        return (EnumC1940hS) Enum.valueOf(EnumC1940hS.class, str);
    }

    public static EnumC1940hS[] values() {
        return (EnumC1940hS[]) A02.clone();
    }
}
