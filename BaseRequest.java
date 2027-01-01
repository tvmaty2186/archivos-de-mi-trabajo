package com.google.ads.interactivemedia.v3.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.api.player.PlaybackMeasurementCollector;
import com.google.ads.interactivemedia.v3.api.signals.SecureSignals;
import com.google.ads.interactivemedia.v3.internal.zzen;
import com.google.ads.interactivemedia.v3.internal.zzpl;
import defpackage.vd6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public interface BaseRequest {
    @NonNull
    String getContentUrl();

    @Nullable
    SecureSignals getSecureSignals();

    @NonNull
    Object getUserRequestContext();

    void setContentUrl(@NonNull String str);

    void setPlaybackMeasurementCollector(@NonNull vd6 vd6Var, @NonNull PlaybackMeasurementCollector playbackMeasurementCollector);

    void setSecureSignals(@Nullable SecureSignals secureSignals);

    void setUserRequestContext(@NonNull Object obj);

    zzen zza();

    void zzb(long j);

    zzpl zzc();
}
