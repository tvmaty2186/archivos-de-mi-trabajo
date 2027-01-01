package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgxd implements Iterator {
    final Iterator zza;
    Collection zzb;
    final /* synthetic */ zzgxe zzc;

    public zzgxd(zzgxe zzgxeVar) {
        Objects.requireNonNull(zzgxeVar);
        this.zzc = zzgxeVar;
        this.zza = zzgxeVar.zza.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.zza.next();
        this.zzb = (Collection) entry.getValue();
        return this.zzc.zzb(entry);
    }

    @Override // java.util.Iterator
    public final void remove() {
        zzgvz.zzi(this.zzb != null, "no calls to next() since the last call to remove()");
        this.zza.remove();
        int size = this.zzb.size();
        zzgxr zzgxrVar = this.zzc.zzb;
        zzgxrVar.zzq(zzgxrVar.zzp() - size);
        this.zzb.clear();
        this.zzb = null;
    }
}
