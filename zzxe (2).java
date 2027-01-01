package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzxe {
    private final Map zza = new HashMap();
    private final Map zzb = new HashMap();
    private zzhv zzc;

    public zzxe(zzagu zzaguVar, zzaof zzaofVar) {
    }

    public final void zza(zzhv zzhvVar) {
        if (zzhvVar != this.zzc) {
            this.zzc = zzhvVar;
            this.zza.clear();
            this.zzb.clear();
        }
    }
}
