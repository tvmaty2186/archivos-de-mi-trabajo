package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzarq implements zzase {
    private final zzarp zza;
    private final zzey zzb = new zzey(32);
    private int zzc;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    public zzarq(zzarp zzarpVar) {
        this.zza = zzarpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzase
    public final void zza(zzfn zzfnVar, zzagr zzagrVar, zzasd zzasdVar) {
        this.zza.zza(zzfnVar, zzagrVar, zzasdVar);
        this.zzf = true;
    }

    @Override // com.google.android.gms.internal.ads.zzase
    public final void zzb() {
        this.zzf = true;
    }

    @Override // com.google.android.gms.internal.ads.zzase
    public final void zzc(zzey zzeyVar, int i2) {
        int iZzg;
        int i3 = i2 & 1;
        if (i3 != 0) {
            iZzg = zzeyVar.zzg() + zzeyVar.zzs();
        } else {
            iZzg = -1;
        }
        if (this.zzf) {
            if (i3 == 0) {
                return;
            }
            this.zzf = false;
            zzeyVar.zzh(iZzg);
            this.zzd = 0;
        }
        while (zzeyVar.zzd() > 0) {
            int i4 = this.zzd;
            if (i4 < 3) {
                if (i4 == 0) {
                    int iZzs = zzeyVar.zzs();
                    zzeyVar.zzh(zzeyVar.zzg() - 1);
                    if (iZzs == 255) {
                        this.zzf = true;
                        return;
                    }
                }
                int iMin = Math.min(zzeyVar.zzd(), 3 - this.zzd);
                zzey zzeyVar2 = this.zzb;
                zzeyVar.zzm(zzeyVar2.zzi(), this.zzd, iMin);
                int i5 = this.zzd + iMin;
                this.zzd = i5;
                if (i5 == 3) {
                    zzeyVar2.zzh(0);
                    zzeyVar2.zzf(3);
                    zzeyVar2.zzk(1);
                    int iZzs2 = zzeyVar2.zzs();
                    boolean z = (iZzs2 & 128) != 0;
                    int iZzs3 = zzeyVar2.zzs();
                    this.zze = z;
                    this.zzc = (((iZzs2 & 15) << 8) | iZzs3) + 3;
                    int iZzj = zzeyVar2.zzj();
                    int i6 = this.zzc;
                    if (iZzj < i6) {
                        int iZzj2 = zzeyVar2.zzj();
                        zzeyVar2.zzc(Math.min(4098, Math.max(i6, iZzj2 + iZzj2)));
                    }
                }
            } else {
                int iMin2 = Math.min(zzeyVar.zzd(), this.zzc - this.zzd);
                zzey zzeyVar3 = this.zzb;
                zzeyVar.zzm(zzeyVar3.zzi(), this.zzd, iMin2);
                int i7 = this.zzd + iMin2;
                this.zzd = i7;
                int i8 = this.zzc;
                if (i7 != i8) {
                    continue;
                } else {
                    if (!this.zze) {
                        zzeyVar3.zzf(i8);
                    } else {
                        if (zzfq.zzL(zzeyVar3.zzi(), 0, i8, -1) != 0) {
                            this.zzf = true;
                            return;
                        }
                        zzeyVar3.zzf(this.zzc - 4);
                    }
                    zzeyVar3.zzh(0);
                    this.zza.zzb(zzeyVar3);
                    this.zzd = 0;
                }
            }
        }
    }
}
