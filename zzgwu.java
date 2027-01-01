package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgwu {
    public static zzgwr zza(zzgwr zzgwrVar) {
        if ((zzgwrVar instanceof zzgwt) || (zzgwrVar instanceof zzgws)) {
            return zzgwrVar;
        }
        return zzgwrVar instanceof Serializable ? new zzgws(zzgwrVar) : new zzgwt(zzgwrVar);
    }
}
