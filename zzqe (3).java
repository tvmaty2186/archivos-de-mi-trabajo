package com.google.ads.interactivemedia.v3.internal;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzqe extends zzqk {
    final /* synthetic */ zzql zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzqe(zzql zzqlVar) {
        super(zzqlVar);
        Objects.requireNonNull(zzqlVar);
        this.zza = zzqlVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            zzql zzqlVar = this.zza;
            int iZzc = zzqlVar.zzc(key, zzqm.zzb(key));
            if (iZzc != -1 && Objects.equals(value, zzqlVar.zzb[iZzc])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        int iZzb = zzqm.zzb(key);
        zzql zzqlVar = this.zza;
        int iZzc = zzqlVar.zzc(key, iZzb);
        if (iZzc == -1 || !Objects.equals(value, zzqlVar.zzb[iZzc])) {
            return false;
        }
        zzqlVar.zzh(iZzc, iZzb);
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqk
    public final /* bridge */ /* synthetic */ Object zza(int i2) {
        return new zzqc(this.zza, i2);
    }
}
