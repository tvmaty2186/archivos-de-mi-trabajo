package com.tapjoy.internal;

import com.tapjoy.TJSetUserIDListener;
import defpackage.gx8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@a0
public class TJSetUserIDListenerNative implements TJSetUserIDListener {
    public final long a;

    public TJSetUserIDListenerNative(long j) {
        if (j != 0) {
            this.a = j;
        } else {
            gx8.c();
            throw null;
        }
    }

    @a0
    public static Object create(long j) {
        return new TJSetUserIDListenerNative(j);
    }

    @a0
    private static native void onSetUserIDFailureNative(long j, int i2, String str);

    @a0
    private static native void onSetUserIDSuccessNative(long j);

    @Override // com.tapjoy.TJSetUserIDListener
    public final void onSetUserIDFailure(int i2, String str) {
        onSetUserIDFailureNative(this.a, i2, str);
    }

    @Override // com.tapjoy.TJSetUserIDListener
    public final void onSetUserIDSuccess() {
        onSetUserIDSuccessNative(this.a);
    }
}
