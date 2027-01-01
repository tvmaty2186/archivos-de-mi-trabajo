package com.android.billingclient.api;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.zg0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@zzl
public final class DeveloperBillingOptionParams {
    public final Uri a;
    public final int b;
    public final int c;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @zzl
    public static final class Builder {
        public Uri a;
        public int b;
        public int c;

        @NonNull
        @zzl
        public DeveloperBillingOptionParams build() {
            if (this.c == 0) {
                zg0.p("Billing program is required.");
                return null;
            }
            Uri uri = this.a;
            if (uri == null || uri.getScheme() != null) {
                return new DeveloperBillingOptionParams(this.a, this.b, this.c);
            }
            zg0.p("URI must have a scheme.");
            return null;
        }

        @NonNull
        public Builder setBillingProgram(int i2) {
            this.c = i2;
            return this;
        }

        @NonNull
        public Builder setLaunchMode(int i2) {
            this.b = i2;
            return this;
        }

        @NonNull
        public Builder setLinkUri(@NonNull Uri uri) {
            this.a = uri;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Retention(RetentionPolicy.SOURCE)
    @zzl
    public @interface LaunchMode {
        public static final int CALLER_WILL_LAUNCH_LINK = 2;
        public static final int LAUNCH_IN_EXTERNAL_BROWSER_OR_APP = 1;
        public static final int LAUNCH_MODE_UNSPECIFIED = 0;
    }

    public /* synthetic */ DeveloperBillingOptionParams(Uri uri, int i2, int i3) {
        this.a = uri;
        this.b = i2;
        this.c = i3;
    }

    @NonNull
    public static Builder newBuilder() {
        Builder builder = new Builder();
        builder.b = 0;
        builder.c = 0;
        return builder;
    }

    public int getBillingProgram() {
        return this.c;
    }

    public int getLaunchMode() {
        return this.b;
    }

    @Nullable
    public Uri getLinkUri() {
        return this.a;
    }
}
