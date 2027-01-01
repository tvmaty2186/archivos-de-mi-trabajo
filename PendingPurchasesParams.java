package com.android.billingclient.api;

import androidx.annotation.NonNull;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@zzu
public final class PendingPurchasesParams {
    public final boolean a;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @zzu
    public static final class Builder {
        public boolean a;
        public boolean b;

        @NonNull
        public PendingPurchasesParams build() {
            if (this.a) {
                return new PendingPurchasesParams(this.b);
            }
            zg0.p("Pending purchases for one-time products must be supported.");
            return null;
        }

        @NonNull
        public Builder enableOneTimeProducts() {
            this.a = true;
            return this;
        }

        @NonNull
        public Builder enablePrepaidPlans() {
            this.b = true;
            return this;
        }
    }

    public PendingPurchasesParams(boolean z) {
        this.a = z;
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder();
    }
}
