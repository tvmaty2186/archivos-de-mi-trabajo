package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzasr implements zzago {
    private final zzey zza = new zzey(4);
    private final zzaht zzb = new zzaht(-1, -1, "image/webp");

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        zzey zzeyVar = this.zza;
        zzeyVar.zza(4);
        zzagpVar.zzi(zzeyVar.zzi(), 0, 4);
        if (zzeyVar.zzz() != 1380533830) {
            return false;
        }
        zzagpVar.zzk(4);
        zzeyVar.zza(4);
        zzagpVar.zzi(zzeyVar.zzi(), 0, 4);
        return zzeyVar.zzz() == 1464156752;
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
