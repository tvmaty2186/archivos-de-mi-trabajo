package com.google.ads.interactivemedia.v3.impl.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.internal.zzpa;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@zzpa(zza = AutoValue_IdentifierInfo.class)
public abstract class IdentifierInfo {
    @NonNull
    public static IdentifierInfo create(@Nullable String str, @NonNull String str2, boolean z, @NonNull String str3, int i2, @NonNull String str4) {
        return new AutoValue_IdentifierInfo(str, str2, z, str3, i2, str4);
    }

    @NonNull
    public abstract String adsIdentityToken();

    @NonNull
    public abstract String appSetId();

    public abstract int appSetIdScope();

    @Nullable
    public abstract String deviceId();

    @NonNull
    public abstract String idType();

    public abstract boolean isLimitedAdTracking();
}
