package com.android.billingclient.api;

import androidx.annotation.NonNull;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class QueryPurchasesParams {
    public final String a;
    public final boolean b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Builder {
        public String a;
        public boolean b;

        @NonNull
        public QueryPurchasesParams build() {
            String str = this.a;
            if (str == null) {
                zg0.p("Product type must be set");
                return null;
            }
            if (!this.b || str.equals("subs")) {
                return new QueryPurchasesParams(this);
            }
            zg0.p("includeSuspendedSubscriptions is only supported for subscription purchases");
            return null;
        }

        @NonNull
        public Builder includeSuspendedSubscriptions(boolean z) {
            this.b = z;
            return this;
        }

        @NonNull
        public Builder setProductType(@NonNull String str) {
            this.a = str;
            return this;
        }
    }

    public /* synthetic */ QueryPurchasesParams(Builder builder) {
        this.a = builder.a;
        this.b = builder.b;
    }

    @NonNull
    public static Builder newBuilder() {
        Builder builder = new Builder();
        builder.b = false;
        return builder;
    }

    public boolean getIncludeSuspendedSubscriptions() {
        return this.b;
    }

    @NonNull
    public final String zza() {
        return this.a;
    }
}
