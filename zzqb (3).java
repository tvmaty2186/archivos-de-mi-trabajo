package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzqb {
    final /* synthetic */ zzqc zza;
    private final String zzb;
    private int zzc;
    private long zzd;
    private zzxt zze;
    private boolean zzf;
    private boolean zzg;

    public zzqb(zzqc zzqcVar, String str, @Nullable int i2, zzxt zzxtVar) {
        Objects.requireNonNull(zzqcVar);
        this.zza = zzqcVar;
        this.zzb = str;
        this.zzc = i2;
        this.zzd = zzxtVar == null ? -1L : zzxtVar.zzd;
        if (zzxtVar == null || !zzxtVar.zzb()) {
            return;
        }
        this.zze = zzxtVar;
    }

    public final boolean zza(zzbf zzbfVar, zzbf zzbfVar2) {
        int i2 = this.zzc;
        if (i2 < zzbfVar.zza()) {
            zzqc zzqcVar = this.zza;
            zzbfVar.zzb(i2, zzqcVar.zzj(), 0L);
            int i3 = zzqcVar.zzj().zzn;
            while (true) {
                if (i3 > zzqcVar.zzj().zzo) {
                    i2 = -1;
                    break;
                }
                int iZze = zzbfVar2.zze(zzbfVar.zzf(i3));
                if (iZze != -1) {
                    i2 = zzbfVar2.zzd(iZze, zzqcVar.zzk(), false).zzc;
                    break;
                }
                i3++;
            }
        } else if (i2 >= zzbfVar2.zza()) {
            i2 = -1;
            break;
        }
        this.zzc = i2;
        if (i2 == -1) {
            return false;
        }
        zzxt zzxtVar = this.zze;
        return zzxtVar == null || zzbfVar2.zze(zzxtVar.zza) != -1;
    }

    public final boolean zzb(int i2, @Nullable zzxt zzxtVar) {
        if (zzxtVar != null) {
            long j = zzxtVar.zzd;
            if (j != -1) {
                zzxt zzxtVar2 = this.zze;
                if (zzxtVar2 == null) {
                    return !zzxtVar.zzb() && j == this.zzd;
                }
                return j == zzxtVar2.zzd && zzxtVar.zzb == zzxtVar2.zzb && zzxtVar.zzc == zzxtVar2.zzc;
            }
        }
        return i2 == this.zzc;
    }

    public final void zzc(int i2, @Nullable zzxt zzxtVar) {
        if (this.zzd == -1 && i2 == this.zzc && zzxtVar != null) {
            zzqc zzqcVar = this.zza;
            long j = zzxtVar.zzd;
            if (j >= zzqcVar.zzi()) {
                this.zzd = j;
            }
        }
    }

    public final boolean zzd(zznv zznvVar) {
        zzxt zzxtVar = zznvVar.zzd;
        if (zzxtVar == null) {
            return this.zzc != zznvVar.zzc;
        }
        long j = this.zzd;
        if (j == -1) {
            return false;
        }
        long j2 = zzxtVar.zzd;
        if (j2 > j) {
            return true;
        }
        if (this.zze == null) {
            return false;
        }
        zzbf zzbfVar = zznvVar.zzb;
        int iZze = zzbfVar.zze(zzxtVar.zza);
        int iZze2 = zzbfVar.zze(this.zze.zza);
        zzxt zzxtVar2 = this.zze;
        if (j2 < zzxtVar2.zzd || iZze < iZze2) {
            return false;
        }
        if (iZze > iZze2) {
            return true;
        }
        if (!zzxtVar.zzb()) {
            int i2 = zzxtVar.zze;
            return i2 == -1 || i2 > zzxtVar2.zzb;
        }
        int i3 = zzxtVar.zzb;
        int i4 = zzxtVar.zzc;
        int i5 = zzxtVar2.zzb;
        if (i3 <= i5) {
            return i3 == i5 && i4 > zzxtVar2.zzc;
        }
        return true;
    }

    public final /* synthetic */ String zze() {
        return this.zzb;
    }

    public final /* synthetic */ int zzf() {
        return this.zzc;
    }

    public final /* synthetic */ long zzg() {
        return this.zzd;
    }

    public final /* synthetic */ zzxt zzh() {
        return this.zze;
    }

    public final /* synthetic */ boolean zzi() {
        return this.zzf;
    }

    public final /* synthetic */ void zzj(boolean z) {
        this.zzf = true;
    }

    public final /* synthetic */ boolean zzk() {
        return this.zzg;
    }

    public final /* synthetic */ void zzl(boolean z) {
        this.zzg = true;
    }
}
