package com.android.billingclient.api;

import androidx.annotation.NonNull;
import defpackage.do3;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class BillingResult {
    public int a;
    public int b;
    public String c;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Builder {
        public int a;
        public int b;
        public String c;

        @NonNull
        public BillingResult build() {
            BillingResult billingResult = new BillingResult();
            billingResult.a = this.a;
            billingResult.b = this.b;
            billingResult.c = this.c;
            return billingResult;
        }

        @NonNull
        public Builder setDebugMessage(@NonNull String str) {
            this.c = str;
            return this;
        }

        @NonNull
        @zzq
        public Builder setOnPurchasesUpdatedSubResponseCode(int i2) {
            this.b = i2;
            return this;
        }

        @NonNull
        public Builder setResponseCode(int i2) {
            this.a = i2;
            return this;
        }
    }

    @NonNull
    public static Builder newBuilder() {
        Builder builder = new Builder();
        builder.b = 0;
        builder.c = "";
        return builder;
    }

    @NonNull
    public String getDebugMessage() {
        return this.c;
    }

    @zzq
    public int getOnPurchasesUpdatedSubResponseCode() {
        return this.b;
    }

    public int getResponseCode() {
        return this.a;
    }

    @NonNull
    public String toString() {
        return do3.j("Response Code: ", com.google.android.gms.internal.play_billing.zzc.zzl(this.a), ", Debug Message: ", this.c);
    }
}
