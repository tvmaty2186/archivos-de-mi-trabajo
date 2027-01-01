package com.android.billingclient.api;

import androidx.annotation.NonNull;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class SkuDetailsParams {
    public String a;
    public ArrayList b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Builder {
        public String a;
        public ArrayList b;

        @NonNull
        public SkuDetailsParams build() {
            String str = this.a;
            if (str == null) {
                zg0.p("SKU type must be set");
                return null;
            }
            if (this.b == null) {
                zg0.p("SKU list must be set");
                return null;
            }
            SkuDetailsParams skuDetailsParams = new SkuDetailsParams();
            skuDetailsParams.a = str;
            skuDetailsParams.b = this.b;
            return skuDetailsParams;
        }

        @NonNull
        public Builder setSkusList(@NonNull List<String> list) {
            this.b = new ArrayList(list);
            return this;
        }

        @NonNull
        public Builder setType(@NonNull String str) {
            this.a = str;
            return this;
        }
    }

    @NonNull
    public static Builder newBuilder() {
        return new Builder();
    }

    @NonNull
    public String getSkuType() {
        return this.a;
    }

    @NonNull
    public List<String> getSkusList() {
        return this.b;
    }
}
