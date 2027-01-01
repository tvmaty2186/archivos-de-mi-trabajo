package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgxc extends zzhae {
    final /* synthetic */ zzgxe zza;

    public zzgxc(zzgxe zzgxeVar) {
        Objects.requireNonNull(zzgxeVar);
        this.zza = zzgxeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhae, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return zzgxz.zza(this.zza.zza.entrySet(), obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzgxd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzhae, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Objects.requireNonNull(entry);
        zzgxe zzgxeVar = this.zza;
        zzgxeVar.zzb.zzn(entry.getKey());
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzhae
    public final Map zza() {
        return this.zza;
    }
}
