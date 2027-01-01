package com.google.android.gms.internal.pal;

import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaar implements zzzh {
    final /* synthetic */ Class zza;
    final /* synthetic */ Class zzb;
    final /* synthetic */ zzzg zzc;

    public zzaar(Class cls, Class cls2, zzzg zzzgVar) {
        this.zza = cls;
        this.zzb = cls2;
        this.zzc = zzzgVar;
    }

    public final String toString() {
        return "Factory[type=" + this.zza.getName() + Marker.ANY_NON_NULL_MARKER + this.zzb.getName() + ",adapter=" + this.zzc + "]";
    }
}
