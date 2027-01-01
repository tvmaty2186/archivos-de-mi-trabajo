package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzsf {
    public final zzv zza;

    @Deprecated
    public final int zzb = 0;

    @Nullable
    public final zzhcn zzc;
    public final zzbf zzd;

    @Nullable
    public final zzxt zze;

    public /* synthetic */ zzsf(zzse zzseVar, byte[] bArr) {
        this.zza = zzseVar.zze();
        this.zzc = zzseVar.zzf();
        this.zzd = zzseVar.zzg();
        this.zze = zzseVar.zzh();
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzsf)) {
            return false;
        }
        zzsf zzsfVar = (zzsf) obj;
        return this.zza.equals(zzsfVar.zza) && Objects.equals(this.zzc, zzsfVar.zzc) && this.zzd.equals(zzsfVar.zzd) && Objects.equals(this.zze, zzsfVar.zze);
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() * 961;
        zzhcn zzhcnVar = this.zzc;
        int iHashCode2 = this.zzd.hashCode() + ((iHashCode + (zzhcnVar == null ? 0 : zzhcnVar.hashCode())) * 31);
        zzxt zzxtVar = this.zze;
        return (iHashCode2 * 31) + (zzxtVar != null ? zzxtVar.hashCode() : 0);
    }
}
