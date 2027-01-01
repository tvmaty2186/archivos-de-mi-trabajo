package com.android.billingclient.api;

import androidx.annotation.NonNull;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@zzh
public final class BillingProgramReportingDetailsParams {
    public final int a;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @zzh
    public static final class Builder {
        public int a;

        @NonNull
        @zzh
        public BillingProgramReportingDetailsParams build() {
            if (this.a != 0) {
                return new BillingProgramReportingDetailsParams(this);
            }
            zg0.p("Billing program is not specified.");
            return null;
        }

        @NonNull
        @zzh
        public Builder setBillingProgram(int i2) {
            this.a = i2;
            return this;
        }
    }

    public BillingProgramReportingDetailsParams(Builder builder) {
        this.a = builder.a;
    }

    @NonNull
    @zzh
    public static Builder newBuilder() {
        Builder builder = new Builder();
        builder.a = 0;
        return builder;
    }

    @zzh
    public int getBillingProgram() {
        return this.a;
    }
}
