package com.bytedance.sdk.openadsdk.tn;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum xkz {
    NUMERIC(new int[]{10, 12, 14}, 1),
    ALPHANUMERIC(new int[]{9, 11, 13}, 2),
    BYTE(new int[]{8, 16, 16}, 4),
    ECI(new int[]{0, 0, 0}, 7),
    KANJI(new int[]{8, 10, 12}, 8),
    FNC1_FIRST_POSITION(new int[]{0, 0, 0}, 5);

    private final int fby;
    private final int[] ul;

    xkz(int[] iArr, int i2) {
        this.ul = iArr;
        this.fby = i2;
    }

    public int ycx(uh uhVar) {
        char c;
        int iYcx = uhVar.ycx();
        if (iYcx <= 9) {
            c = 0;
        } else {
            c = iYcx <= 26 ? (char) 1 : (char) 2;
        }
        return this.ul[c];
    }

    public int ycx() {
        return this.fby;
    }
}
