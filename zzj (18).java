package com.google.android.gms.internal.playcore_hsdp;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzj {
    public static zzg zza(zzg zzgVar) {
        if ((zzgVar instanceof zzi) || (zzgVar instanceof zzh)) {
            return zzgVar;
        }
        return zzgVar instanceof Serializable ? new zzh(zzgVar) : new zzi(zzgVar);
    }
}
