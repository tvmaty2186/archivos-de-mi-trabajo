package com.tapjoy.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class j0 {
    public final String[] a = new String[512];

    public final String a(char[] cArr, int i2, int i3) {
        int i4 = 0;
        for (int i5 = i2; i5 < i2 + i3; i5++) {
            i4 = (i4 * 31) + cArr[i5];
        }
        int i6 = ((i4 >>> 20) ^ (i4 >>> 12)) ^ i4;
        String[] strArr = this.a;
        int length = (i6 ^ ((i6 >>> 7) ^ (i6 >>> 4))) & (strArr.length - 1);
        String str = strArr[length];
        if (str != null && str.length() == i3) {
            for (int i7 = 0; i7 < i3; i7++) {
                if (cArr[i2 + i7] == str.charAt(i7)) {
                }
            }
            return str;
        }
        String str2 = new String(cArr, i2, i3);
        this.a[length] = str2;
        return str2;
    }
}
