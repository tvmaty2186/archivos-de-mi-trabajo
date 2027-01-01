package com.tapjoy.internal;

import com.tapjoy.TJSetCurrencyBalanceListener;
import defpackage.gx8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@a0
public class TJSetCurrencyBalanceListenerNative implements TJSetCurrencyBalanceListener {
    public final long a;

    public TJSetCurrencyBalanceListenerNative(long j) {
        if (j != 0) {
            this.a = j;
        } else {
            gx8.c();
            throw null;
        }
    }

    @a0
    public static Object create(long j) {
        return new TJSetCurrencyBalanceListenerNative(j);
    }

    @a0
    private static native void onSetCurrencyBalanceFailureNative(long j, int i2, String str);

    @a0
    private static native void onSetCurrencyBalanceSuccessNative(long j);

    @Override // com.tapjoy.TJSetCurrencyBalanceListener
    public final void onSetCurrencyBalanceFailure(int i2, String str) {
        onSetCurrencyBalanceFailureNative(this.a, i2, str);
    }

    @Override // com.tapjoy.TJSetCurrencyBalanceListener
    public final void onSetCurrencyBalanceSuccess() {
        onSetCurrencyBalanceSuccessNative(this.a);
    }
}
