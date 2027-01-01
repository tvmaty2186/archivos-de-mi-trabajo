package com.google.ads.interactivemedia.v3.impl.data;

import androidx.annotation.NonNull;
import com.google.ads.interactivemedia.v3.api.CustomUiOptions;
import com.google.ads.interactivemedia.v3.internal.zzpa;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@zzpa(zza = AutoValue_CustomUiOptionsData.class)
public abstract class CustomUiOptionsData {
    @NonNull
    public static CustomUiOptionsData createFromCustomUiOptions(@NonNull CustomUiOptions customUiOptions) {
        return new AutoValue_CustomUiOptionsData(customUiOptions.getSkippableSupport(), customUiOptions.getAboutThisAdSupport());
    }

    public abstract boolean aboutThisAdSupport();

    public abstract boolean skippableSupport();
}
