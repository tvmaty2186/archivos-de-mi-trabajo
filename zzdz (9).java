package com.android.billingclient.api;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdz {
    public final List a;
    public final BillingResult b;

    public zzdz(BillingResult billingResult, @Nullable List list) {
        this.a = list;
        this.b = billingResult;
    }

    public final BillingResult zza() {
        return this.b;
    }

    @Nullable
    public final List zzb() {
        return this.a;
    }
}
