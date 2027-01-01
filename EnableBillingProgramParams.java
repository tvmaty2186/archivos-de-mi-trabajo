package com.android.billingclient.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@zzl
public final class EnableBillingProgramParams {
    public final int a;
    public final DeveloperProvidedBillingListener b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Builder {
        public int a;
        public DeveloperProvidedBillingListener b;

        @NonNull
        public EnableBillingProgramParams build() {
            return new EnableBillingProgramParams(this);
        }

        @NonNull
        public Builder setBillingProgram(int i2) {
            this.a = i2;
            return this;
        }

        @NonNull
        public Builder setDeveloperProvidedBillingListener(@Nullable DeveloperProvidedBillingListener developerProvidedBillingListener) {
            this.b = developerProvidedBillingListener;
            return this;
        }
    }

    public /* synthetic */ EnableBillingProgramParams(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder();
    }

    public int getBillingProgram() {
        return this.a;
    }

    @Nullable
    public DeveloperProvidedBillingListener getDeveloperProvidedBillingListener() {
        return this.b;
    }
}
