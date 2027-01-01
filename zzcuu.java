package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcuu implements zzhed {
    final /* synthetic */ String zza;
    final /* synthetic */ zzcva zzb;

    public zzcuu(zzcva zzcvaVar, String str) {
        this.zza = str;
        Objects.requireNonNull(zzcvaVar);
        this.zzb = zzcvaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        zzcva zzcvaVar = this.zzb;
        zzcvaVar.zzu().zza(zzcvaVar.zzt().zza(zzcvaVar.zzr(), zzcvaVar.zzs(), false, this.zza, null, zzcvaVar.zzp(), zzcvaVar.zzw(), zzcvaVar.zzx()), null);
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcva zzcvaVar = this.zzb;
        List listZzp = zzcvaVar.zzp();
        zzdcx zzdcxVarZzw = zzcvaVar.zzw();
        zzcgi zzcgiVarZzx = zzcvaVar.zzx();
        zzcvaVar.zzu().zza(zzcvaVar.zzt().zza(zzcvaVar.zzr(), zzcvaVar.zzs(), false, this.zza, (String) obj, listZzp, zzdcxVarZzw, zzcgiVarZzx), zzcvaVar.zzv());
    }
}
