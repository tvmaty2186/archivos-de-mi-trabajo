package com.google.ads.interactivemedia.v3.impl.data;

import androidx.annotation.NonNull;
import com.google.ads.interactivemedia.v3.internal.zzpa;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@zzpa(zza = AutoValue_GestureSignalData.class)
public abstract class GestureSignalData {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface Builder {
        @NonNull
        GestureSignalData build();

        @NonNull
        Builder gestureSignal(@NonNull String str);
    }

    @NonNull
    public static Builder builder() {
        return new AutoValue_GestureSignalData.Builder();
    }

    @NonNull
    public abstract String gestureSignal();
}
