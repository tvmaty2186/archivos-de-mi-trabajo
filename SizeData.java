package com.google.ads.interactivemedia.v3.impl.data;

import androidx.annotation.NonNull;
import com.google.ads.interactivemedia.v3.internal.zzpa;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@zzpa(zza = AutoValue_SizeData.class)
public abstract class SizeData {
    @NonNull
    public static SizeData create(@NonNull Integer num, @NonNull Integer num2) {
        return new AutoValue_SizeData(num, num2);
    }

    @NonNull
    public abstract Integer height();

    @NonNull
    public abstract Integer width();
}
