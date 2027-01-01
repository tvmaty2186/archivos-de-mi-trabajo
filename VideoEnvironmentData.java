package com.google.ads.interactivemedia.v3.impl.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.internal.zzpa;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@zzpa(zza = AutoValue_VideoEnvironmentData.class)
public abstract class VideoEnvironmentData {
    @NonNull
    public static VideoEnvironmentData create(@Nullable Integer num, boolean z) {
        return new AutoValue_VideoEnvironmentData(num, z);
    }

    @Nullable
    public abstract Integer downloadBandwidthKbps();

    public abstract boolean rendersUiNatively();
}
