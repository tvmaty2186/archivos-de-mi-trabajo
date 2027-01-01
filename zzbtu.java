package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbtu implements zzbqs {
    final /* synthetic */ zzbub zza;
    private final zzbqs zzb;

    public zzbtu(zzbub zzbubVar, zzbqs zzbqsVar) {
        Objects.requireNonNull(zzbubVar);
        this.zza = zzbubVar;
        this.zzb = zzbqsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbqs
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        this.zzb.zza(this.zza, map);
    }

    public final /* synthetic */ zzbqs zzb() {
        return this.zzb;
    }
}
