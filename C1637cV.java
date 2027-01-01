package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1637cV {
    public static byte[] A04;
    public static String[] A05 = {"D0dXtGgXin3", "7nQrgzdjO7jRLraTW4nAKvh5tDBgYzp9", "wMq9ienP3lQK3ib7GY055MRfhMIp", "AMKJcKF431ywkvfCV25hNPgsdrXf", "osfNEYan4urd04zvWqfTTwvnDCxQsQKo", "8V8cp6PNtgCcEzTXHdpyymBlz2EEko", "0E7XsTVK4j29vCXDlAMOm9lQTPIH9hF2", "wy4yvRjj1Bly7wJuTgmemASOqG7Hv9n2"};
    public final int A00;
    public final String A01;
    public final String A02;
    public final Set<String> A03;

    public static String A02(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 75);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A04 = new byte[]{24, 32, 82};
    }

    static {
        A03();
    }

    public C1637cV(String str, int i2, String str2, Set<String> classes) {
        this.A00 = i2;
        this.A01 = str;
        this.A02 = str2;
        this.A03 = classes;
    }

    public static C1637cV A00() {
        Set setEmptySet = Collections.emptySet();
        String strA02 = A02(0, 0, 65);
        return new C1637cV(strA02, 0, strA02, setEmptySet);
    }

    public static C1637cV A01(String str, int i2) {
        String strTrim;
        String strTrim2 = str.trim();
        AbstractC1131Ln.A07(!strTrim2.isEmpty());
        int iIndexOf = strTrim2.indexOf(A02(0, 1, 115));
        if (iIndexOf != -1) {
            strTrim = strTrim2.substring(iIndexOf).trim();
            strTrim2 = strTrim2.substring(0, iIndexOf);
        } else {
            if (A05[7].charAt(18) != 'm') {
                throw new RuntimeException();
            }
            A05[1] = "OR07a21iGQGLSx93lkkPVi2GouDNNGDQ";
            strTrim = A02(0, 0, 65);
        }
        String[] strArrA1O = N1.A1O(strTrim2, A02(1, 2, 55));
        String str2 = strArrA1O[0];
        HashSet hashSet = new HashSet();
        int i3 = 1;
        while (true) {
            int length = strArrA1O.length;
            String voice = A05[7];
            if (voice.charAt(18) == 'm') {
                A05[7] = "tu5TMGrF0b3bhXScxCmUyOgKmgN3la4S";
                if (i3 >= length) {
                    break;
                }
                hashSet.add(strArrA1O[i3]);
                i3++;
            } else {
                if (i3 >= length) {
                    break;
                }
                hashSet.add(strArrA1O[i3]);
                i3++;
            }
        }
        return new C1637cV(str2, i2, strTrim, hashSet);
    }
}
