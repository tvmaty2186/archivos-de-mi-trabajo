package com.google.ads.interactivemedia.v3.internal;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzqg extends zzqk {
    public zzqg(zzql zzqlVar) {
        super(zzqlVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            zzql zzqlVar = this.zzb;
            int iZzd = zzqlVar.zzd(key, zzqm.zzb(key));
            if (iZzd != -1 && Objects.equals(zzqlVar.zza[iZzd], value)) {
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
        zzql zzqlVar = this.zzb;
        int iZzd = zzqlVar.zzd(key, iZzb);
        if (iZzd == -1 || !Objects.equals(zzqlVar.zza[iZzd], value)) {
            return false;
        }
        zzqlVar.zzi(iZzd, iZzb);
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqk
    public final /* bridge */ /* synthetic */ Object zza(int i2) {
        return new zzqd(this.zzb, i2);
    }
}
