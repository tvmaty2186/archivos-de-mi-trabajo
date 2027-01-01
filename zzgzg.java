package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgzg extends zzhbp {
    final Iterator zza;
    Iterator zzb;
    final /* synthetic */ zzgzj zzc;

    public zzgzg(zzgzj zzgzjVar) {
        Objects.requireNonNull(zzgzjVar);
        this.zzc = zzgzjVar;
        this.zza = ((zzgzb) zzgzjVar.map.values()).listIterator(0);
        this.zzb = zzgzr.zza;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb.hasNext() || this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.zzb.hasNext()) {
            this.zzb = ((zzgyx) this.zza.next()).iterator();
        }
        return this.zzb.next();
    }
}
