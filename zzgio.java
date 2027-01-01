package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgio implements zzhdo {
    final /* synthetic */ zzgit zza;

    public zzgio(zzgit zzgitVar) {
        Objects.requireNonNull(zzgitVar);
        this.zza = zzgitVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhdo
    public final /* bridge */ /* synthetic */ zu5 zza(Object obj) throws Exception {
        zzgim zzgimVar = (zzgim) obj;
        if (zzgimVar != null) {
            return zzheh.zza(zzgimVar);
        }
        zzgit zzgitVar = this.zza;
        zzgitVar.zza().zzb(51);
        return zzgitVar.zzd(zzgitVar.zze());
    }
}
