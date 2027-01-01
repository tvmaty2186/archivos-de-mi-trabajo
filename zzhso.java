package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhso implements zzhgs {
    private zzhso(zzhgs zzhgsVar, int i2, byte[] bArr) {
    }

    public static zzhgs zza(zzhou zzhouVar) throws GeneralSecurityException {
        zzhgx zzhgxVarZzc = zzhouVar.zzc(zzhga.zza());
        zzhgs zzhgsVar = (zzhgs) zzhok.zza().zzc(zzhgxVarZzc.zzb(), zzhgs.class).zza(zzhgxVarZzc.zzc());
        zzhgw zzhgwVarZze = zzhgxVarZzc.zze();
        return new zzhso(zzhgsVar, zzhqi.zze(zzhgwVarZze), zzhqi.zza(zzhgwVarZze, zzhouVar.zzb()).zzc());
    }
}
