package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzalt {
    public final int zza;
    public int zzb;
    public int zzc;
    public long zzd;
    private final boolean zze;
    private final zzey zzf;
    private final zzey zzg;
    private int zzh;
    private int zzi;

    public zzalt(zzey zzeyVar, zzey zzeyVar2, boolean z) throws zzat {
        this.zzg = zzeyVar;
        this.zzf = zzeyVar2;
        this.zze = z;
        zzeyVar2.zzh(12);
        this.zza = zzeyVar2.zzH();
        zzeyVar.zzh(12);
        this.zzi = zzeyVar.zzH();
        zzags.zza(zzeyVar.zzB() == 1, "first_chunk must be 1");
        this.zzb = -1;
    }

    public final boolean zza() {
        int i2 = this.zzb + 1;
        this.zzb = i2;
        if (i2 == this.zza) {
            return false;
        }
        boolean z = this.zze;
        zzey zzeyVar = this.zzf;
        this.zzd = z ? zzeyVar.zzJ() : zzeyVar.zzz();
        if (this.zzb == this.zzh) {
            zzey zzeyVar2 = this.zzg;
            this.zzc = zzeyVar2.zzH();
            zzeyVar2.zzk(4);
            int i3 = this.zzi - 1;
            this.zzi = i3;
            this.zzh = i3 > 0 ? (-1) + zzeyVar2.zzH() : -1;
        }
        return true;
    }
}
