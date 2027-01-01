package com.tapjoy.internal;

import com.tapjoy.TJAwardCurrencyListener;
import defpackage.gx8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@a0
public class TJAwardCurrencyListenerNative implements TJAwardCurrencyListener {
    public final long a;

    public TJAwardCurrencyListenerNative(long j) {
        if (j != 0) {
            this.a = j;
        } else {
            gx8.c();
            throw null;
        }
    }

    @a0
    public static Object create(long j) {
        return new TJAwardCurrencyListenerNative(j);
    }

    @a0
    private static native void onAwardCurrencyResponseFailureNative(long j, String str);

    @a0
    private static native void onAwardCurrencyResponseNative(long j, String str, int i2);

    @Override // com.tapjoy.TJAwardCurrencyListener
    public final void onAwardCurrencyResponse(String str, int i2) {
        onAwardCurrencyResponseNative(this.a, str, i2);
    }

    @Override // com.tapjoy.TJAwardCurrencyListener
    public final void onAwardCurrencyResponseFailure(String str) {
        onAwardCurrencyResponseFailureNative(this.a, str);
    }
}
