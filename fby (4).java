package com.bytedance.sdk.openadsdk.tn;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public enum fby {
    L(1),
    M(0),
    Q(3),
    H(2);

    private static final fby[] lud;
    private final int lt;

    static {
        fby fbyVar = L;
        fby fbyVar2 = M;
        fby fbyVar3 = Q;
        lud = new fby[]{fbyVar2, fbyVar, H, fbyVar3};
    }

    fby(int i2) {
        this.lt = i2;
    }

    public int ycx() {
        return this.lt;
    }
}
