package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class EnumC2359oM {
    public static byte[] A00;
    public static String[] A01 = {"VuOovEj", "3eqzG4MpGQsFKmJ1FhAh1Rs0IcmzaMq", "8cPXHFZMAhqCVbZy4MjUAoM8KWnfaV1Q", "pvg87rAUJ4VavSXCfB3", "cAuwKKs5SgmlS2VyUZD8JcNhiRW4eE8b", "84VVqR3", "FSvMC9", "g2tS5KUkBwjmj9FX6fx8zjNZH"};
    public static final /* synthetic */ EnumC2359oM[] A02;
    public static final EnumC2359oM A03;
    public static final EnumC2359oM A04;
    public static final EnumC2359oM A05;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 78);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{-6, -3, 12, -95, -82, -82, -85, -82, -77, -84, -87, -84, -83, -75, -84};
    }

    static {
        A01();
        A05 = new EnumC2359oM(A00(8, 7, 16), 0);
        A04 = new EnumC2359oM(A00(3, 5, 14), 1);
        A03 = new EnumC2359oM(A00(0, 3, 107), 2);
        A02 = A02();
    }

    public EnumC2359oM(String str, int i2) {
        super(str, i2);
    }

    public static /* synthetic */ EnumC2359oM[] A02() {
        EnumC2359oM[] enumC2359oMArr = new EnumC2359oM[3];
        if (A01[7].length() == 23) {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[3] = "nCVJTFbqHQDUH6AeYka";
        strArr[1] = "KzTBah8wNBFEYgBLEYyogGWDRrVA0Hr";
        enumC2359oMArr[0] = A05;
        enumC2359oMArr[1] = A04;
        enumC2359oMArr[2] = A03;
        return enumC2359oMArr;
    }

    public static EnumC2359oM valueOf(String str) {
        return (EnumC2359oM) Enum.valueOf(EnumC2359oM.class, str);
    }

    public static EnumC2359oM[] values() {
        return (EnumC2359oM[]) A02.clone();
    }
}
