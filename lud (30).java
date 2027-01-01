package com.bytedance.sdk.openadsdk.dj.ycx.ycx;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class lud {
    private static final byte[] ycx = {105, -42, 73, -118, 67, -35, 89, -76, 122, -9, 45, 88, 34, 76, 10, 55};
    private static byte[] zb = null;

    public static byte[] ycx() {
        if (zb == null) {
            byte[] bArr = new byte[ycx.length];
            int i2 = 0;
            while (true) {
                byte[] bArr2 = ycx;
                if (i2 >= bArr2.length) {
                    break;
                }
                bArr[i2] = (byte) (bArr2[i2] ^ 20);
                i2++;
            }
            zb = bArr;
        }
        return zb;
    }
}
