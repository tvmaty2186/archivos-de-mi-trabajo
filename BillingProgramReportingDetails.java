package com.android.billingclient.api;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@zzh
public final class BillingProgramReportingDetails {
    public final String a;
    public final int b;

    public BillingProgramReportingDetails(String str, int i2) {
        this.a = str;
        this.b = i2;
    }

    public int getBillingProgram() {
        return this.b;
    }

    @NonNull
    public String getExternalTransactionToken() {
        return this.a;
    }
}
