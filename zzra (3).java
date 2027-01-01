package com.google.ads.interactivemedia.v3.internal;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzra extends zzqu {
    final /* synthetic */ zzrb zza;

    public zzra(zzrb zzrbVar) {
        Objects.requireNonNull(zzrbVar);
        this.zza = zzrbVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i2) {
        zzrc zzrcVar = this.zza.zza;
        return new AbstractMap.SimpleImmutableEntry(zzrcVar.zzq().zzd.get(i2), zzrcVar.zzr().get(i2));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.zza.size();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqp
    public final boolean zzf() {
        return true;
    }
}
