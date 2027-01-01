package com.google.ads.interactivemedia.v3.api;

import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@KeepForSdk
public enum VideoOrientation {
    UNSET(1),
    LANDSCAPE(2),
    PORTRAIT(3),
    SQUARE(4);

    private final int zzf;

    VideoOrientation(int i2) {
        this.zzf = i2;
    }

    public final int zza() {
        return this.zzf - 1;
    }
}
