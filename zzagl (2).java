package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzagl {
    private final Object zza;
    private final int zzb;

    public zzagl(Object obj) {
        this.zzb = System.identityHashCode(obj);
        this.zza = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzagl)) {
            return false;
        }
        zzagl zzaglVar = (zzagl) obj;
        return this.zzb == zzaglVar.zzb && this.zza == zzaglVar.zza;
    }

    public final int hashCode() {
        return this.zzb;
    }
}
