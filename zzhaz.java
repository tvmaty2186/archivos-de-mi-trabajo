package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhaz extends zzgzl {
    private final transient zzgze zza;
    private final transient zzgzb zzb;

    public zzhaz(zzgze zzgzeVar, zzgzb zzgzbVar) {
        this.zza = zzgzeVar;
        this.zzb = zzgzbVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgyx, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.zza.get(obj) != null;
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, com.google.android.gms.internal.ads.zzgyx, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return this.zzb.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zza.size();
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, com.google.android.gms.internal.ads.zzgyx
    /* JADX INFO: renamed from: zza */
    public final zzhbp iterator() {
        return this.zzb.listIterator(0);
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, com.google.android.gms.internal.ads.zzgyx
    public final zzgzb zze() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgyx
    public final boolean zzf() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzgyx
    public final int zzg(Object[] objArr, int i2) {
        return this.zzb.zzg(objArr, i2);
    }
}
