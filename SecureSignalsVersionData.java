package com.google.ads.interactivemedia.v3.impl.data;

import androidx.annotation.NonNull;
import com.google.ads.interactivemedia.v3.api.VersionInfo;
import com.google.ads.interactivemedia.v3.internal.zzpa;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@zzpa(zza = AutoValue_SecureSignalsVersionData.class)
public abstract class SecureSignalsVersionData {
    @NonNull
    public static SecureSignalsVersionData create(@NonNull VersionInfo versionInfo) {
        return create(versionInfo.getMajorVersion(), versionInfo.getMinorVersion(), versionInfo.getMicroVersion());
    }

    public abstract int major();

    public abstract int micro();

    public abstract int minor();

    @NonNull
    public static SecureSignalsVersionData create(int i2, int i3, int i4) {
        return new AutoValue_SecureSignalsVersionData(i2, i3, i4);
    }
}
