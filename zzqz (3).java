package com.google.android.gms.internal.ads;

import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzqz {
    private boolean zza;
    private boolean zzb;
    private boolean zzc;

    public final zzqz zza(boolean z) {
        this.zza = z;
        return this;
    }

    public final zzqz zzb(boolean z) {
        this.zzb = z;
        return this;
    }

    public final zzqz zzc(boolean z) {
        this.zzc = z;
        return this;
    }

    public final zzra zzd() {
        if (this.zza || !(this.zzb || this.zzc)) {
            return new zzra(this, null);
        }
        j2b.h("Secondary offload attribute fields are true but primary isFormatSupported is false");
        return null;
    }

    public final /* synthetic */ boolean zze() {
        return this.zza;
    }

    public final /* synthetic */ boolean zzf() {
        return this.zzb;
    }

    public final /* synthetic */ boolean zzg() {
        return this.zzc;
    }
}
