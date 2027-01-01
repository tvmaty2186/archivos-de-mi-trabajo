package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.common.util.Clock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeqx {

    @Nullable
    private zzeqo zza;

    private zzeqx(zzeqo zzeqoVar) {
        this.zza = zzeqoVar;
    }

    public static zzeqx zza(zzeqo zzeqoVar) {
        return new zzeqx(zzeqoVar);
    }

    public final zzeqo zzb(Clock clock, zzeqq zzeqqVar, zzeni zzeniVar, zzftx zzftxVar) {
        zzeqo zzeqoVar = this.zza;
        return zzeqoVar != null ? zzeqoVar : new zzeqo(clock, zzeqqVar, zzeniVar, zzftxVar);
    }

    public zzeqx() {
    }
}
