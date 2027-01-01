package com.bytedance.sdk.openadsdk.tn;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
final class ok {
    private static final int[][] ycx = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};
    private static final int[][] zb = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};
    private static final int[][] sya = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, -1, -1}, new int[]{6, 26, 50, 74, 98, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, 154}, new int[]{6, 28, 54, 80, 106, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, 158}, new int[]{6, 32, 58, 84, 110, 136, 162}, new int[]{6, 26, 54, 82, 110, 138, 166}, new int[]{6, 30, 58, 86, 114, 142, 170}};
    private static final int[][] dj = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    private static void dj(sya syaVar) throws htf {
        int length = ycx[0].length;
        dj(0, 0, syaVar);
        dj(syaVar.zb() - length, 0, syaVar);
        dj(0, syaVar.zb() - length, syaVar);
        ycx(0, 7, syaVar);
        ycx(syaVar.zb() - 8, 7, syaVar);
        ycx(0, syaVar.zb() - 8, syaVar);
        zb(7, 0, syaVar);
        zb(syaVar.ycx() - 8, 0, syaVar);
        zb(7, syaVar.ycx() - 7, syaVar);
    }

    private static void sya(uh uhVar, sya syaVar) {
        if (uhVar.ycx() < 2) {
            return;
        }
        int[] iArr = sya[uhVar.ycx() - 1];
        for (int i2 : iArr) {
            if (i2 >= 0) {
                for (int i3 : iArr) {
                    if (i3 >= 0 && zb(syaVar.ycx(i3, i2))) {
                        sya(i3 - 2, i2 - 2, syaVar);
                    }
                }
            }
        }
    }

    public static void ycx(ycx ycxVar, int i2, sya syaVar) throws htf {
        boolean zYcx;
        int iZb = syaVar.zb() - 1;
        int iYcx = syaVar.ycx() - 1;
        int i3 = 0;
        int i4 = -1;
        while (iZb > 0) {
            if (iZb == 6) {
                iZb--;
            }
            while (iYcx >= 0 && iYcx < syaVar.ycx()) {
                for (int i5 = 0; i5 < 2; i5++) {
                    int i6 = iZb - i5;
                    if (zb(syaVar.ycx(i6, iYcx))) {
                        if (i3 < ycxVar.ycx()) {
                            zYcx = ycxVar.ycx(i3);
                            i3++;
                        } else {
                            zYcx = false;
                        }
                        if (i2 != -1 && ea.ycx(i2, i6, iYcx)) {
                            zYcx = !zYcx;
                        }
                        syaVar.ycx(i6, iYcx, zYcx);
                    }
                }
                iYcx += i4;
            }
            i4 = -i4;
            iYcx += i4;
            iZb -= 2;
        }
        if (i3 == ycxVar.ycx()) {
            return;
        }
        throw new htf("Not all bits consumed: " + i3 + '/' + ycxVar.ycx());
    }

    public static void zb(uh uhVar, sya syaVar) throws htf {
        if (uhVar.ycx() < 7) {
            return;
        }
        ycx ycxVar = new ycx();
        ycx(uhVar, ycxVar);
        int i2 = 17;
        for (int i3 = 0; i3 < 6; i3++) {
            for (int i4 = 0; i4 < 3; i4++) {
                boolean zYcx = ycxVar.ycx(i2);
                i2--;
                syaVar.ycx(i3, (syaVar.ycx() - 11) + i4, zYcx);
                syaVar.ycx((syaVar.ycx() - 11) + i4, i3, zYcx);
            }
        }
    }

    private static void sya(int i2, int i3, sya syaVar) {
        for (int i4 = 0; i4 < 5; i4++) {
            int[] iArr = zb[i4];
            for (int i5 = 0; i5 < 5; i5++) {
                syaVar.ycx(i2 + i5, i3 + i4, iArr[i5]);
            }
        }
    }

    private static boolean zb(int i2) {
        return i2 == -1;
    }

    private static void sya(sya syaVar) throws htf {
        if (syaVar.ycx(8, syaVar.ycx() - 8) != 0) {
            syaVar.ycx(8, syaVar.ycx() - 8, 1);
            return;
        }
        throw new htf();
    }

    private static void zb(sya syaVar) {
        int i2 = 8;
        while (i2 < syaVar.zb() - 8) {
            int i3 = i2 + 1;
            int i4 = i3 % 2;
            if (zb(syaVar.ycx(i2, 6))) {
                syaVar.ycx(i2, 6, i4);
            }
            if (zb(syaVar.ycx(6, i2))) {
                syaVar.ycx(6, i2, i4);
            }
            i2 = i3;
        }
    }

    private static void zb(int i2, int i3, sya syaVar) throws htf {
        for (int i4 = 0; i4 < 7; i4++) {
            int i5 = i3 + i4;
            if (zb(syaVar.ycx(i2, i5))) {
                syaVar.ycx(i2, i5, 0);
            } else {
                throw new htf();
            }
        }
    }

    private static void dj(int i2, int i3, sya syaVar) {
        for (int i4 = 0; i4 < 7; i4++) {
            int[] iArr = ycx[i4];
            for (int i5 = 0; i5 < 7; i5++) {
                syaVar.ycx(i2 + i5, i3 + i4, iArr[i5]);
            }
        }
    }

    public static void ycx(ycx ycxVar, fby fbyVar, uh uhVar, int i2, sya syaVar) throws htf {
        ycx(syaVar);
        ycx(uhVar, syaVar);
        ycx(fbyVar, i2, syaVar);
        zb(uhVar, syaVar);
        ycx(ycxVar, i2, syaVar);
    }

    public static void ycx(uh uhVar, sya syaVar) throws htf {
        dj(syaVar);
        sya(syaVar);
        sya(uhVar, syaVar);
        zb(syaVar);
    }

    public static void ycx(fby fbyVar, int i2, sya syaVar) throws htf {
        int iYcx;
        ycx ycxVar = new ycx();
        ycx(fbyVar, i2, ycxVar);
        for (int i3 = 0; i3 < ycxVar.ycx(); i3++) {
            boolean zYcx = ycxVar.ycx((ycxVar.ycx() - 1) - i3);
            int[] iArr = dj[i3];
            syaVar.ycx(iArr[0], iArr[1], zYcx);
            int iZb = 8;
            if (i3 < 8) {
                iYcx = 8;
                iZb = (syaVar.zb() - i3) - 1;
            } else {
                iYcx = (i3 - 8) + (syaVar.ycx() - 7);
            }
            syaVar.ycx(iZb, iYcx, zYcx);
        }
    }

    public static void ycx(sya syaVar) {
        syaVar.ycx((byte) -1);
    }

    public static int ycx(int i2) {
        return 32 - Integer.numberOfLeadingZeros(i2);
    }

    public static int ycx(int i2, int i3) {
        if (i3 != 0) {
            int iYcx = ycx(i3);
            int iYcx2 = i2 << (iYcx - 1);
            while (ycx(iYcx2) >= iYcx) {
                iYcx2 ^= i3 << (ycx(iYcx2) - iYcx);
            }
            return iYcx2;
        }
        zg0.p("0 polynomial");
        return 0;
    }

    public static void ycx(fby fbyVar, int i2, ycx ycxVar) throws htf {
        if (syc.ycx(i2)) {
            int iYcx = (fbyVar.ycx() << 3) | i2;
            ycxVar.ycx(iYcx, 5);
            ycxVar.ycx(ycx(iYcx, 1335), 10);
            ycx ycxVar2 = new ycx();
            ycxVar2.ycx(21522, 15);
            ycxVar.zb(ycxVar2);
            if (ycxVar.ycx() == 15) {
                return;
            }
            throw new htf("should not happen but we got: " + ycxVar.ycx());
        }
        throw new htf("Invalid mask pattern");
    }

    public static void ycx(uh uhVar, ycx ycxVar) throws htf {
        ycxVar.ycx(uhVar.ycx(), 6);
        ycxVar.ycx(ycx(uhVar.ycx(), 7973), 12);
        if (ycxVar.ycx() == 18) {
            return;
        }
        throw new htf("should not happen but we got: " + ycxVar.ycx());
    }

    private static void ycx(int i2, int i3, sya syaVar) throws htf {
        for (int i4 = 0; i4 < 8; i4++) {
            int i5 = i2 + i4;
            if (zb(syaVar.ycx(i5, i3))) {
                syaVar.ycx(i5, i3, 0);
            } else {
                throw new htf();
            }
        }
    }
}
