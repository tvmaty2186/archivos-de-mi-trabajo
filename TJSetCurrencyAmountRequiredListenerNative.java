package com.tapjoy.internal;

import com.tapjoy.TJSetCurrencyAmountRequiredListener;
import defpackage.gx8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@a0
public class TJSetCurrencyAmountRequiredListenerNative implements TJSetCurrencyAmountRequiredListener {
    public final long a;

    public TJSetCurrencyAmountRequiredListenerNative(long j) {
        if (j != 0) {
            this.a = j;
        } else {
            gx8.c();
            throw null;
        }
    }

    @a0
    public static Object create(long j) {
        return new TJSetCurrencyAmountRequiredListenerNative(j);
    }

    @a0
    private static native void onSetCurrencyAmountRequiredFailureNative(long j, int i2, String str);

    @a0
    private static native void onSetCurrencyAmountRequiredSuccessNative(long j);

    @Override // com.tapjoy.TJSetCurrencyAmountRequiredListener
    public final void onSetCurrencyAmountRequiredFailure(int i2, String str) {
        onSetCurrencyAmountRequiredFailureNative(this.a, i2, str);
    }

    @Override // com.tapjoy.TJSetCurrencyAmountRequiredListener
    public final void onSetCurrencyAmountRequiredSuccess() {
        onSetCurrencyAmountRequiredSuccessNative(this.a);
    }
}
