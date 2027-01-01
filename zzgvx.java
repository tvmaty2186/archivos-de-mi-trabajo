package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzgvx implements Serializable {
    public static zzgvx zzc() {
        return zzgvf.zza;
    }

    public static zzgvx zzd(Object obj) {
        return obj == null ? zzgvf.zza : new zzgwe(obj);
    }

    public abstract Object zza(Object obj);

    public abstract zzgvx zzb(zzgvq zzgvqVar);
}
