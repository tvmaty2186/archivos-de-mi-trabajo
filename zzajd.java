package com.google.android.gms.internal.ads;

import defpackage.jl5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzajd extends zzajc {
    private final zzey zzb;
    private final zzey zzc;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private int zzg;

    public zzajd(zzaia zzaiaVar) {
        super(zzaiaVar);
        this.zzb = new zzey(zzgv.zza);
        this.zzc = new zzey(4);
    }

    @Override // com.google.android.gms.internal.ads.zzajc
    public final boolean zza(zzey zzeyVar) throws zzajb {
        int iZzs = zzeyVar.zzs();
        int i2 = iZzs >> 4;
        int i3 = iZzs & 15;
        if (i3 != 7) {
            throw new zzajb(jl5.j(new StringBuilder(String.valueOf(i3).length() + 28), "Video format not supported: ", i3));
        }
        this.zzg = i2;
        return i2 != 5;
    }

    @Override // com.google.android.gms.internal.ads.zzajc
    public final boolean zzb(zzey zzeyVar, long j) throws zzat {
        int i2;
        int iZzs = zzeyVar.zzs();
        long jZzy = zzeyVar.zzy();
        if (iZzs == 0) {
            if (!this.zze) {
                zzey zzeyVar2 = new zzey(new byte[zzeyVar.zzd()]);
                zzeyVar.zzm(zzeyVar2.zzi(), 0, zzeyVar.zzd());
                zzaft zzaftVarZza = zzaft.zza(zzeyVar2);
                this.zzd = zzaftVarZza.zzb;
                zzt zztVar = new zzt();
                zztVar.zzn("video/x-flv");
                zztVar.zzo("video/avc");
                zztVar.zzk(zzaftVarZza.zzl);
                zztVar.zzv(zzaftVarZza.zzc);
                zztVar.zzw(zzaftVarZza.zzd);
                zztVar.zzC(zzaftVarZza.zzk);
                zztVar.zzr(zzaftVarZza.zza);
                this.zza.zzD(zztVar.zzQ());
                this.zze = true;
                return false;
            }
        } else if (iZzs == 1 && this.zze) {
            int i3 = this.zzg == 1 ? 1 : 0;
            if (this.zzf) {
                i2 = i3;
            } else if (i3 != 0) {
                i2 = 1;
            }
            zzey zzeyVar3 = this.zzc;
            byte[] bArrZzi = zzeyVar3.zzi();
            bArrZzi[0] = 0;
            bArrZzi[1] = 0;
            bArrZzi[2] = 0;
            int i4 = 4 - this.zzd;
            int i5 = 0;
            while (zzeyVar.zzd() > 0) {
                zzeyVar.zzm(zzeyVar3.zzi(), i4, this.zzd);
                zzeyVar3.zzh(0);
                zzey zzeyVar4 = this.zzb;
                int iZzH = zzeyVar3.zzH();
                zzeyVar4.zzh(0);
                zzaia zzaiaVar = this.zza;
                zzaiaVar.zzc(zzeyVar4, 4);
                zzaiaVar.zzc(zzeyVar, iZzH);
                i5 = i5 + 4 + iZzH;
            }
            this.zza.zze((jZzy * 1000) + j, i2, i5, 0, null);
            this.zzf = true;
            return true;
        }
        return false;
    }
}
