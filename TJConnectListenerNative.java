package com.tapjoy.internal;

import com.tapjoy.TJConnectListener;
import defpackage.gx8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@a0
public class TJConnectListenerNative extends TJConnectListener {
    public final long a;

    public TJConnectListenerNative(long j) {
        if (j != 0) {
            this.a = j;
        } else {
            gx8.c();
            throw null;
        }
    }

    @a0
    public static Object create(long j) {
        return new TJConnectListenerNative(j);
    }

    @a0
    private static native void onConnectFailureNative(long j, int i2, String str);

    @a0
    private static native void onConnectSuccessNative(long j);

    @a0
    private static native void onConnectWarningNative(long j, int i2, String str);

    @Override // com.tapjoy.TJConnectListener, com.tapjoy.TJConnectInterface
    public final void onConnectFailure(int i2, String str) {
        onConnectFailureNative(this.a, i2, str);
    }

    @Override // com.tapjoy.TJConnectListener, com.tapjoy.TJConnectInterface
    public final void onConnectSuccess() {
        onConnectSuccessNative(this.a);
    }

    @Override // com.tapjoy.TJConnectListener, com.tapjoy.TJConnectInterface
    public final void onConnectWarning(int i2, String str) {
        onConnectWarningNative(this.a, i2, str);
    }
}
