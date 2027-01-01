package com.google.ads.interactivemedia.v3.impl.data;

import androidx.annotation.NonNull;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.google.ads.interactivemedia.v3.internal.zzpa;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@zzpa(zza = AutoValue_TimeUpdateData.class)
public abstract class TimeUpdateData {
    private static final String DEFAULT_TIME_UNIT = "ms";

    @NonNull
    public static TimeUpdateData create(@NonNull VideoProgressUpdate videoProgressUpdate) {
        return new AutoValue_TimeUpdateData(videoProgressUpdate.getCurrentTimeMs(), videoProgressUpdate.getDurationMs(), DEFAULT_TIME_UNIT);
    }

    public abstract long currentTime();

    public abstract long duration();

    @NonNull
    public abstract String timeUnit();
}
