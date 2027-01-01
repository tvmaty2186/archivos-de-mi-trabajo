package com.android.billingclient.api;

import android.net.Uri;
import androidx.annotation.NonNull;
import defpackage.zg0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@zzo
public final class LaunchExternalLinkParams {
    public final Uri a;
    public final int b;
    public final int c;
    public final int d;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @zzo
    public static final class Builder {
        public Uri a;
        public int b;
        public int c;
        public int d;

        @NonNull
        @zzo
        public LaunchExternalLinkParams build() {
            int i2 = this.c;
            if (i2 == 0) {
                zg0.p("Link type is required.");
                return null;
            }
            int i3 = this.b;
            if (i3 == 0) {
                zg0.p("Launch mode is required.");
                return null;
            }
            if (i3 != 1 && i2 == 2) {
                zg0.p("App downloads must launch in an external browser or app.");
                return null;
            }
            if (this.d == 0) {
                zg0.p("Billing program is required.");
                return null;
            }
            Uri uri = this.a;
            if (uri == null) {
                zg0.p("URI must be set.");
                return null;
            }
            if (uri.getScheme() != null) {
                return new LaunchExternalLinkParams(this.b, this.a, this.c, this.d);
            }
            zg0.p("URI must have a scheme.");
            return null;
        }

        @NonNull
        @zzo
        public Builder setBillingProgram(int i2) {
            this.d = i2;
            return this;
        }

        @NonNull
        @zzo
        public Builder setLaunchMode(int i2) {
            this.b = i2;
            return this;
        }

        @NonNull
        @zzo
        public Builder setLinkType(int i2) {
            this.c = i2;
            return this;
        }

        @NonNull
        @zzo
        public Builder setLinkUri(@NonNull Uri uri) {
            this.a = uri;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @zzo
    @Retention(RetentionPolicy.SOURCE)
    public @interface LaunchMode {

        @zzo
        public static final int CALLER_WILL_LAUNCH_LINK = 2;

        @zzo
        public static final int LAUNCH_IN_EXTERNAL_BROWSER_OR_APP = 1;

        @zzo
        public static final int LAUNCH_MODE_UNSPECIFIED = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @zzo
    @Retention(RetentionPolicy.SOURCE)
    public @interface LinkType {

        @zzp
        public static final int LINK_TO_APP_DOWNLOAD = 2;

        @zzo
        public static final int LINK_TO_DIGITAL_CONTENT_OFFER = 1;

        @zzo
        public static final int LINK_TYPE_UNSPECIFIED = 0;
    }

    public /* synthetic */ LaunchExternalLinkParams(int i2, Uri uri, int i3, int i4) {
        this.a = uri;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @NonNull
    @zzo
    public static Builder newBuilder() {
        Builder builder = new Builder();
        builder.b = 0;
        builder.c = 0;
        builder.d = 0;
        return builder;
    }

    @zzo
    public int getBillingProgram() {
        return this.d;
    }

    @zzo
    public int getLaunchMode() {
        return this.b;
    }

    @zzo
    public int getLinkType() {
        return this.c;
    }

    @NonNull
    @zzo
    public Uri getLinkUri() {
        return this.a;
    }
}
