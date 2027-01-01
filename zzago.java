package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public interface zzago {
    boolean zza(zzagp zzagpVar) throws IOException;

    default List zzb() {
        return zzgzb.zzi();
    }

    void zzc(zzagr zzagrVar);

    int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException;

    void zze(long j, long j2);

    void zzf();

    default zzago zzg() {
        return this;
    }
}
