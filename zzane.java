package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzane {
    public final int zza;
    public final int zzb;
    public final long zzc;
    public final long zzd;
    public final long zze;
    public final long zzf;
    public final zzv zzg;
    public final int zzh;

    @Nullable
    public final zzhcp zzi;

    @Nullable
    public final zzhcp zzj;
    public final int zzk;
    public final int zzl;
    public final boolean zzm;

    @Nullable
    private final zzanf[] zzn;

    public /* synthetic */ zzane(zzand zzandVar, byte[] bArr) {
        this.zza = zzandVar.zzp();
        this.zzb = zzandVar.zzq();
        this.zzc = zzandVar.zzr();
        this.zzd = zzandVar.zzs();
        this.zze = zzandVar.zzt();
        this.zzf = zzandVar.zzu();
        zzv zzvVarZzv = zzandVar.zzv();
        zzvVarZzv.getClass();
        this.zzg = zzvVarZzv;
        this.zzh = zzandVar.zzw();
        this.zzn = zzandVar.zzx();
        this.zzk = zzandVar.zzy();
        this.zzi = zzandVar.zzz();
        this.zzj = zzandVar.zzA();
        this.zzm = zzandVar.zzB();
        this.zzl = zzandVar.zzC();
    }

    @Nullable
    public final zzanf zza(int i2) {
        zzanf[] zzanfVarArr = this.zzn;
        if (zzanfVarArr == null) {
            return null;
        }
        return zzanfVarArr[i2];
    }

    public final /* synthetic */ zzanf[] zzb() {
        return this.zzn;
    }
}
