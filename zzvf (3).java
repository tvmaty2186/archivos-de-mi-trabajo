package com.google.ads.interactivemedia.v3.internal;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzvf extends zzvc {
    private final zzxe zza = new zzxe(false);

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof zzvf) && ((zzvf) obj).zza.equals(this.zza);
        }
        return true;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final void zza(String str, zzvc zzvcVar) {
        this.zza.put(str, zzvcVar);
    }

    public final Set zzb() {
        return this.zza.entrySet();
    }
}
