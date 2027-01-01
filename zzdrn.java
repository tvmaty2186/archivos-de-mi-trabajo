package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.hl9;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdrn {
    zzboe zza;
    zzbob zzb;
    zzbor zzc;
    zzboo zzd;
    zzbto zze;
    final hl9 zzf = new hl9(0);
    final hl9 zzg = new hl9(0);

    public final zzdrn zza(zzboe zzboeVar) {
        this.zza = zzboeVar;
        return this;
    }

    public final zzdrn zzb(zzbob zzbobVar) {
        this.zzb = zzbobVar;
        return this;
    }

    public final zzdrn zzc(zzbor zzborVar) {
        this.zzc = zzborVar;
        return this;
    }

    public final zzdrn zzd(zzboo zzbooVar) {
        this.zzd = zzbooVar;
        return this;
    }

    public final zzdrn zze(zzbto zzbtoVar) {
        this.zze = zzbtoVar;
        return this;
    }

    public final zzdrn zzf(String str, zzbok zzbokVar, @Nullable zzboh zzbohVar) {
        this.zzf.put(str, zzbokVar);
        if (zzbohVar != null) {
            this.zzg.put(str, zzbohVar);
        }
        return this;
    }

    public final zzdro zzg() {
        return new zzdro(this, null);
    }
}
