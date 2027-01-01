package com.tapjoy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public interface TJConnectInterface {
    void onConnectFailure(int i2, String str);

    void onConnectSuccess();

    void onConnectWarning(int i2, String str);
}
