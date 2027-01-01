package com.google.ads.interactivemedia.v3.impl.data;

import androidx.annotation.NonNull;
import com.google.ads.interactivemedia.v3.internal.zzpa;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@zzpa(zza = AutoValue_PauseAdHideData.class)
public abstract class PauseAdHideData {
    @NonNull
    public static PauseAdHideData create(@NonNull String str, double d) {
        return new AutoValue_PauseAdHideData(str, d);
    }

    public abstract double fadeDuration();

    @NonNull
    public abstract String pauseAdId();
}
