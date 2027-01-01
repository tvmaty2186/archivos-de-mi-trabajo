package com.appsflyer.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFk1eSDK {
    public int AFAdRevenueData;
    public int getMonetizationNetwork;

    public static char[] getMediationNetwork(long j, char[] cArr, int i2) {
        int length = cArr.length;
        char[] cArr2 = new char[length];
        int i3 = 0;
        int i4 = 0;
        int i5 = 4;
        while (i3 < cArr.length) {
            if ((((j >>> i3) & 1) != i2 || i4 >= 4) && i5 < length) {
                cArr2[i5] = cArr[i3];
                i5++;
            } else {
                cArr2[i4] = cArr[i3];
                i4++;
            }
            i3++;
        }
        return cArr2;
    }
}
