package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhay extends zzgzl {
    private final transient zzgze zza;
    private final transient Object[] zzb;
    private final transient int zzc;

    public zzhay(zzgze zzgzeVar, Object[] objArr, int i2, int i3) {
        this.zza = zzgzeVar;
        this.zzb = objArr;
        this.zzc = i3;
    }

    @Override // com.google.android.gms.internal.ads.zzgyx, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.zza.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, com.google.android.gms.internal.ads.zzgyx, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return zze().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, com.google.android.gms.internal.ads.zzgyx
    /* JADX INFO: renamed from: zza */
    public final zzhbp iterator() {
        return zze().listIterator(0);
    }

    @Override // com.google.android.gms.internal.ads.zzgyx
    public final boolean zzf() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzgyx
    public final int zzg(Object[] objArr, int i2) {
        return zze().zzg(objArr, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzgzl
    public final zzgzb zzs() {
        return new zzhax(this);
    }

    public final /* synthetic */ Object[] zzw() {
        return this.zzb;
    }

    public final /* synthetic */ int zzx() {
        return this.zzc;
    }
}
