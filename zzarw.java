package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzarw implements zzarp {
    final /* synthetic */ zzarz zza;
    private final zzet zzb;

    public zzarw(zzarz zzarzVar) {
        Objects.requireNonNull(zzarzVar);
        this.zza = zzarzVar;
        this.zzb = new zzet(new byte[4], 4);
    }

    @Override // com.google.android.gms.internal.ads.zzarp
    public final void zzb(zzey zzeyVar) {
        if (zzeyVar.zzs() == 0 && (zzeyVar.zzs() & 128) != 0) {
            zzeyVar.zzk(6);
            int iZzd = zzeyVar.zzd() / 4;
            for (int i2 = 0; i2 < iZzd; i2++) {
                zzet zzetVar = this.zzb;
                zzeyVar.zzl(zzetVar, 4);
                int iZzj = zzetVar.zzj(16);
                zzetVar.zzh(3);
                if (iZzj == 0) {
                    zzetVar.zzh(13);
                } else {
                    int iZzj2 = zzetVar.zzj(13);
                    zzarz zzarzVar = this.zza;
                    if (zzarzVar.zzj().get(iZzj2) == null) {
                        zzarzVar.zzj().put(iZzj2, new zzarq(new zzarx(zzarzVar, iZzj2)));
                        zzarzVar.zzo(zzarzVar.zzn() + 1);
                    }
                }
            }
            this.zza.zzj().remove(0);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzarp
    public final void zza(zzfn zzfnVar, zzagr zzagrVar, zzasd zzasdVar) {
    }
}
