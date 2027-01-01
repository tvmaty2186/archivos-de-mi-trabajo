package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhgf {
    private final zzhgt zza;

    private zzhgf(zzhgt zzhgtVar) {
        this.zza = zzhgtVar;
    }

    public static zzhgf zza(zzhgt zzhgtVar) throws GeneralSecurityException {
        return new zzhgf(zzhgtVar);
    }

    public final zzhvj zzb() {
        try {
            zzhgt zzhgtVar = this.zza;
            zzhgz zzhgzVarZzb = zzhgtVar instanceof zzhov ? ((zzhov) zzhgtVar).zzb() : zzhpn.zza().zzk(zzhgtVar);
            zzhvi zzhviVarZzd = zzhvj.zzd();
            zzhviVarZzd.zza(zzhgzVarZzb.zzc());
            zzhviVarZzd.zzb(zzhgzVarZzb.zzd());
            zzhviVarZzd.zzc(zzhqi.zze(zzhgzVarZzb.zzb()));
            return (zzhvj) zzhviVarZzd.zzbu();
        } catch (GeneralSecurityException e) {
            throw new zzhqp("Parsing parameters failed in getProto(). You probably want to call some Tink register function for ".concat(String.valueOf(this.zza)), e);
        }
    }

    public final zzhgt zzc() throws GeneralSecurityException {
        zzhgt zzhgtVar = this.zza;
        return zzhgtVar != null ? zzhgtVar : zzhhj.zzb(zzb().zzaN(), zzhhf.zza());
    }
}
