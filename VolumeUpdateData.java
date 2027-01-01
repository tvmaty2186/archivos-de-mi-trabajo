package com.google.ads.interactivemedia.v3.impl.data;

import androidx.annotation.NonNull;
import com.google.ads.interactivemedia.v3.internal.zzpa;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@zzpa(zza = AutoValue_VolumeUpdateData.class)
public abstract class VolumeUpdateData {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static abstract class Builder {
        @NonNull
        public abstract VolumeUpdateData build();

        @NonNull
        public abstract Builder volume(float f);

        @NonNull
        public Builder volumePercentage(int i2) {
            return volume(Math.min(Math.max(i2, 0), 100) / 100.0f);
        }
    }

    @NonNull
    public static Builder builder() {
        return new AutoValue_VolumeUpdateData.Builder();
    }

    public abstract float volume();
}
