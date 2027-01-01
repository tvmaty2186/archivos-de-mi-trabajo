package com.android.billingclient.api;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.play_billing.zzbw;
import defpackage.zg0;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class QueryProductDetailsParams {
    public final zzbw a;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Builder {
        public zzbw a;

        @NonNull
        public QueryProductDetailsParams build() {
            if (this.a != null) {
                return new QueryProductDetailsParams(this);
            }
            zg0.p("Product list must be set to a non empty list.");
            return null;
        }

        @NonNull
        public Builder setProductList(@NonNull List<Product> list) {
            if (list == null || list.isEmpty()) {
                zg0.p("Product list cannot be empty.");
                return null;
            }
            HashSet hashSet = new HashSet();
            for (Product product : list) {
                if (!"play_pass_subs".equals(product.zzb())) {
                    hashSet.add(product.zzb());
                }
            }
            if (hashSet.size() <= 1) {
                this.a = zzbw.zzj(list);
                return this;
            }
            zg0.p("All products should be of the same product type.");
            return null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Product {
        public final String a;
        public final String b;

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        /* JADX INFO: loaded from: classes7.dex */
        public static class Builder {
            public String a;
            public String b;

            @NonNull
            public Product build() {
                String str = this.b;
                if ("first_party".equals(str)) {
                    zg0.p("Serialized doc id must be provided for first party products.");
                    return null;
                }
                if (this.a == null) {
                    zg0.p("Product id must be provided.");
                    return null;
                }
                if (str != null) {
                    return new Product(this);
                }
                zg0.p("Product type must be provided.");
                return null;
            }

            @NonNull
            public Builder setProductId(@NonNull String str) {
                this.a = str;
                return this;
            }

            @NonNull
            public Builder setProductType(@NonNull String str) {
                this.b = str;
                return this;
            }
        }

        public /* synthetic */ Product(Builder builder) {
            this.a = builder.a;
            this.b = builder.b;
        }

        @NonNull
        public static Builder newBuilder() {
            return new Builder();
        }

        @NonNull
        public final String zza() {
            return this.a;
        }

        @NonNull
        public final String zzb() {
            return this.b;
        }
    }

    public /* synthetic */ QueryProductDetailsParams(Builder builder) {
        this.a = builder.a;
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder();
    }

    public final zzbw zza() {
        return this.a;
    }

    @NonNull
    public final String zzb() {
        return ((Product) this.a.get(0)).zzb();
    }
}
