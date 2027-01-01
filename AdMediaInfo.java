package com.google.ads.interactivemedia.v3.api.player;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class AdMediaInfo {
    private final String zza;

    @KeepForSdk
    public AdMediaInfo(@NonNull String str) {
        this.zza = str;
    }

    @NonNull
    public String getUrl() {
        return this.zza;
    }
}
