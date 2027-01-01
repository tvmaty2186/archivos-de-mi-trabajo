package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzhav implements Comparator {
    public static zzhav zzb() {
        return zzhat.zza;
    }

    public static zzhav zzc(Comparator comparator) {
        return new zzgyk(comparator);
    }

    @Override // java.util.Comparator
    public abstract int compare(Object obj, Object obj2);

    public zzhav zza() {
        return new zzhbe(this);
    }

    public final zzhav zzd(zzgvq zzgvqVar) {
        return new zzgxw(zzgvqVar, this);
    }
}
