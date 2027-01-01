package com.google.ads.interactivemedia.v3.impl.data;

import androidx.annotation.NonNull;
import com.google.ads.interactivemedia.v3.internal.zzpa;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@zzpa(zza = AutoValue_NetworkResponseData.class)
public abstract class NetworkResponseData {

    @NonNull
    public static final String UNKNOWN_CONTENT_TYPE = "unknown";

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface ErrorCode {
        public static final int API_NOT_AVAILABLE = 102;
        public static final int NETWORK_TIMEOUT = 101;
        public static final int NO_ERROR = 0;
        public static final int UNKNOWN_ERROR = 100;
    }

    private static NetworkResponseData create(String str, String str2, String str3, int i2) {
        return new AutoValue_NetworkResponseData(str, str2, str3, i2);
    }

    @NonNull
    public static NetworkResponseData forError(@NonNull String str, int i2) {
        return create(str, "", "unknown", i2);
    }

    @NonNull
    public static NetworkResponseData forResponse(@NonNull String str, @NonNull String str2) {
        return forResponse(str, str2, "unknown");
    }

    @NonNull
    public abstract String content();

    @NonNull
    public abstract String contentType();

    public abstract int errorCode();

    @NonNull
    public abstract String id();

    @NonNull
    public static NetworkResponseData forResponse(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        return create(str, str2, str3, 0);
    }
}
