package com.appsflyer.internal;

import android.annotation.SuppressLint;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class AFg1wSDK extends AFh1rSDK {
    @SuppressLint({"VisibleForTests"})
    public AFg1wSDK() {
        super("Register", null, Boolean.FALSE);
    }

    @Override // com.appsflyer.internal.AFh1rSDK
    public final boolean getCurrencyIso4217Code() {
        return false;
    }

    @Override // com.appsflyer.internal.AFh1rSDK
    public final AFe1mSDK getMonetizationNetwork() {
        return AFe1mSDK.REGISTER;
    }
}
