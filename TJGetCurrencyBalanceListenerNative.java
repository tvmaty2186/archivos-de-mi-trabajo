package com.tapjoy.internal;

import com.tapjoy.TJGetCurrencyBalanceListener;
import defpackage.gx8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@a0
public class TJGetCurrencyBalanceListenerNative implements TJGetCurrencyBalanceListener {
    public final long a;

    public TJGetCurrencyBalanceListenerNative(long j) {
        if (j != 0) {
            this.a = j;
        } else {
            gx8.c();
            throw null;
        }
    }

    @a0
    public static Object create(long j) {
        return new TJGetCurrencyBalanceListenerNative(j);
    }

    @a0
    private static native void onGetCurrencyBalanceResponseFailureNative(long j, String str);

    @a0
    private static native void onGetCurrencyBalanceResponseNative(long j, String str, int i2);

    @Override // com.tapjoy.TJGetCurrencyBalanceListener
    public final void onGetCurrencyBalanceResponse(String str, int i2) {
        onGetCurrencyBalanceResponseNative(this.a, str, i2);
    }

    @Override // com.tapjoy.TJGetCurrencyBalanceListener
    public final void onGetCurrencyBalanceResponseFailure(String str) {
        onGetCurrencyBalanceResponseFailureNative(this.a, str);
    }
}
