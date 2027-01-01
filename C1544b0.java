package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1544b0 {
    public static byte[] A05;
    public static String[] A06 = {"62zPkRZ7qDvAsxVWJCXfIikRvQRMbbxe", "1ZZPOPyQl", "pLRx6zCrX", "QayRPU9tLH84cK0drErDk1Ig5LL1omtA", "sBeoOmQCHygigd3c57PuQ", "oppJdrD8ZGAhJbEqRSESrz19nmtKW69m", "njsmR3KXoNdoZ1EbRFKp4", "DilasQUje3bijE85HccTZn0KYYyixyhF"};
    public int A00;
    public final ZP A01;
    public final ZQ A02;
    public final C1554bA A03;
    public final C1557bD A04;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            byte b = bArrCopyOfRange[i5];
            String[] strArr = A06;
            if (strArr[4].length() != strArr[6].length()) {
                throw new RuntimeException();
            }
            A06[5] = "IOrZE0Uk6Qvc1ZEm0XmmfqLvDORjdaFm";
            bArrCopyOfRange[i5] = (byte) ((b ^ i4) ^ Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{89, 77, 92, 81, 87, 23, 76, 74, 77, 93, 21, 80, 92};
    }

    static {
        A01();
    }

    public C1544b0(C1554bA c1554bA, C1557bD c1557bD, ZP zp) {
        ZQ zq;
        this.A03 = c1554bA;
        this.A04 = c1557bD;
        this.A01 = zp;
        if (A00(0, 13, 78).equals(c1554bA.A07.A0W)) {
            zq = new ZQ();
        } else {
            zq = null;
        }
        this.A02 = zq;
    }
}
