package com.bytedance.sdk.openadsdk.tn;

import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
final class ea {
    public static int dj(sya syaVar) {
        byte[][] bArrSya = syaVar.sya();
        int iZb = syaVar.zb();
        int iYcx = syaVar.ycx();
        int i2 = 0;
        for (int i3 = 0; i3 < iYcx; i3++) {
            byte[] bArr = bArrSya[i3];
            for (int i4 = 0; i4 < iZb; i4++) {
                if (bArr[i4] == 1) {
                    i2++;
                }
            }
        }
        int iZb2 = syaVar.zb() * syaVar.ycx();
        return ((Math.abs((i2 * 2) - iZb2) * 10) / iZb2) * 10;
    }

    public static int sya(sya syaVar) {
        byte[][] bArrSya = syaVar.sya();
        int iZb = syaVar.zb();
        int iYcx = syaVar.ycx();
        int i2 = 0;
        for (int i3 = 0; i3 < iYcx; i3++) {
            for (int i4 = 0; i4 < iZb; i4++) {
                byte[] bArr = bArrSya[i3];
                int i5 = i4 + 6;
                if (i5 < iZb && bArr[i4] == 1 && bArr[i4 + 1] == 0 && bArr[i4 + 2] == 1 && bArr[i4 + 3] == 1 && bArr[i4 + 4] == 1 && bArr[i4 + 5] == 0 && bArr[i5] == 1 && (ycx(bArr, i4 - 4, i4) || ycx(bArr, i4 + 7, i4 + 11))) {
                    i2++;
                }
                int i6 = i3 + 6;
                if (i6 < iYcx && bArrSya[i3][i4] == 1 && bArrSya[i3 + 1][i4] == 0 && bArrSya[i3 + 2][i4] == 1 && bArrSya[i3 + 3][i4] == 1 && bArrSya[i3 + 4][i4] == 1 && bArrSya[i3 + 5][i4] == 0 && bArrSya[i6][i4] == 1 && (ycx(bArrSya, i4, i3 - 4, i3) || ycx(bArrSya, i4, i3 + 7, i3 + 11))) {
                    i2++;
                }
            }
        }
        return i2 * 40;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:15:0x0040 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0041 A[RETURN] */
    public static boolean ycx(int i2, int i3, int i4) {
        int i5;
        switch (i2) {
            case 0:
                i4 += i3;
                i5 = i4 & 1;
                if (i5 == 0) {
                    return true;
                }
                return false;
            case 1:
                i5 = i4 & 1;
                if (i5 == 0) {
                    return true;
                }
                return false;
            case 2:
                i5 = i3 % 3;
                if (i5 == 0) {
                    return true;
                }
                return false;
            case 3:
                i5 = (i4 + i3) % 3;
                if (i5 == 0) {
                    return true;
                }
                return false;
            case 4:
                i5 = ((i3 / 3) + (i4 / 2)) & 1;
                if (i5 == 0) {
                    return true;
                }
                return false;
            case 5:
                int i6 = i4 * i3;
                i5 = (i6 & 1) + (i6 % 3);
                if (i5 == 0) {
                    return true;
                }
                return false;
            case 6:
                int i7 = i4 * i3;
                i4 = (i7 % 3) + (i7 & 1);
                i5 = i4 & 1;
                if (i5 == 0) {
                    return true;
                }
                return false;
            case 7:
                i5 = (((i4 * i3) % 3) + ((i4 + i3) & 1)) & 1;
                if (i5 == 0) {
                    return true;
                }
                return false;
            default:
                zg0.p("Invalid mask pattern: ".concat(String.valueOf(i2)));
                return false;
        }
    }

    public static int zb(sya syaVar) {
        byte[][] bArrSya = syaVar.sya();
        int iZb = syaVar.zb();
        int iYcx = syaVar.ycx();
        int i2 = 0;
        for (int i3 = 0; i3 < iYcx - 1; i3++) {
            byte[] bArr = bArrSya[i3];
            int i4 = 0;
            while (i4 < iZb - 1) {
                byte b = bArr[i4];
                int i5 = i4 + 1;
                if (b == bArr[i5]) {
                    byte[] bArr2 = bArrSya[i3 + 1];
                    if (b == bArr2[i4] && b == bArr2[i5]) {
                        i2++;
                    }
                }
                i4 = i5;
            }
        }
        return i2 * 3;
    }

    private static boolean ycx(byte[] bArr, int i2, int i3) {
        if (i2 < 0 || bArr.length < i3) {
            return false;
        }
        while (i2 < i3) {
            if (bArr[i2] == 1) {
                return false;
            }
            i2++;
        }
        return true;
    }

    private static boolean ycx(byte[][] bArr, int i2, int i3, int i4) {
        if (i3 < 0 || bArr.length < i4) {
            return false;
        }
        while (i3 < i4) {
            if (bArr[i3][i2] == 1) {
                return false;
            }
            i3++;
        }
        return true;
    }

    public static int ycx(sya syaVar) {
        return ycx(syaVar, true) + ycx(syaVar, false);
    }

    private static int ycx(sya syaVar, boolean z) {
        int iYcx = z ? syaVar.ycx() : syaVar.zb();
        int iZb = z ? syaVar.zb() : syaVar.ycx();
        byte[][] bArrSya = syaVar.sya();
        int i2 = 0;
        for (int i3 = 0; i3 < iYcx; i3++) {
            byte b = -1;
            int i4 = 0;
            for (int i5 = 0; i5 < iZb; i5++) {
                byte b2 = z ? bArrSya[i3][i5] : bArrSya[i5][i3];
                if (b2 == b) {
                    i4++;
                } else {
                    if (i4 >= 5) {
                        i2 += i4 - 2;
                    }
                    i4 = 1;
                    b = b2;
                }
            }
            if (i4 >= 5) {
                i2 = (i4 - 2) + i2;
            }
        }
        return i2;
    }
}
