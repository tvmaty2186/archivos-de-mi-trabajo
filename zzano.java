package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzano implements zzago {
    private zzagr zza;
    private zzanv zzb;
    private boolean zzc;

    private final boolean zzh(zzagp zzagpVar) throws IOException {
        zzanq zzanqVar = new zzanq();
        if (zzanqVar.zzc(zzagpVar, true) && (zzanqVar.zza & 2) == 2) {
            int iMin = Math.min(zzanqVar.zze, 8);
            zzey zzeyVar = new zzey(iMin);
            zzagpVar.zzi(zzeyVar.zzi(), 0, iMin);
            zzeyVar.zzh(0);
            if (zzeyVar.zzd() >= 5 && zzeyVar.zzs() == 127 && zzeyVar.zzz() == 1179402563) {
                this.zzb = new zzanm();
            } else {
                zzeyVar.zzh(0);
                try {
                    if (zzhl.zzc(1, zzeyVar, true)) {
                        this.zzb = new zzanx();
                    } else {
                        zzeyVar.zzh(0);
                        if (zzans.zzd(zzeyVar)) {
                            this.zzb = new zzans();
                        }
                    }
                } catch (zzat unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        try {
            return zzh(zzagpVar);
        } catch (zzat unused) {
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        this.zza = zzagrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        this.zza.getClass();
        if (this.zzb == null) {
            if (!zzh(zzagpVar)) {
                throw zzat.zzb("Failed to determine bitstream type", null);
            }
            zzagpVar.zzl();
        }
        if (!this.zzc) {
            zzaia zzaiaVarZzt = this.zza.zzt(0, 1);
            this.zza.zzw();
            this.zzb.zze(this.zza, zzaiaVarZzt);
            this.zzc = true;
        }
        return this.zzb.zzg(zzagpVar, zzahoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        zzanv zzanvVar = this.zzb;
        if (zzanvVar != null) {
            zzanvVar.zzf(j, j2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }
}
