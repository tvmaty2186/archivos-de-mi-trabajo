package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaiq implements zzago {
    private final zzey zza = new zzey(4);
    private final zzaht zzb = new zzaht(-1, -1, "image/avif");

    private final boolean zzh(zzagp zzagpVar, int i2) throws IOException {
        zzey zzeyVar = this.zza;
        zzeyVar.zza(4);
        zzagpVar.zzi(zzeyVar.zzi(), 0, 4);
        return zzeyVar.zzz() == ((long) i2);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        zzagpVar.zzk(4);
        return zzh(zzagpVar, 1718909296) && zzh(zzagpVar, 1635150182);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        this.zzb.zzc(zzagrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        return this.zzb.zzd(zzagpVar, zzahoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        this.zzb.zze(j, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }
}
