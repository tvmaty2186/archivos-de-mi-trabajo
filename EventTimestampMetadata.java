package com.google.ads.interactivemedia.v3.impl.data;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class EventTimestampMetadata {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface Builder {
        @NonNull
        Builder androidVersion(@NonNull String str);

        @NonNull
        EventTimestampMetadata build();

        @NonNull
        Builder manufacturer(@NonNull String str);

        @NonNull
        Builder model(@NonNull String str);

        @NonNull
        Builder requestCounter(int i2);

        @NonNull
        Builder sdkVersion(@NonNull String str);
    }

    @NonNull
    public static Builder builder() {
        return new AutoValue_EventTimestampMetadata.Builder();
    }

    @NonNull
    public abstract String androidVersion();

    @NonNull
    public abstract String manufacturer();

    @NonNull
    public abstract String model();

    public abstract int requestCounter();

    @NonNull
    public abstract String sdkVersion();
}
