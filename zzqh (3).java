package com.google.ads.interactivemedia.v3.internal;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzqh extends zzqk {
    final /* synthetic */ zzql zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzqh(zzql zzqlVar) {
        super(zzqlVar);
        Objects.requireNonNull(zzqlVar);
        this.zza = zzqlVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.zza.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        zzql zzqlVar = this.zza;
        int iZzb = zzqm.zzb(obj);
        int iZzc = zzqlVar.zzc(obj, iZzb);
        if (iZzc == -1) {
            return false;
        }
        zzqlVar.zzh(iZzc, iZzb);
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqk
    public final Object zza(int i2) {
        return this.zza.zza[i2];
    }
}
