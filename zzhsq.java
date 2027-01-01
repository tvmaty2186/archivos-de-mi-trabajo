package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.v10;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhsq {
    public static zzhra zza(zzhgo zzhgoVar, zzhqg zzhqgVar) throws GeneralSecurityException {
        zzidx zzidxVarZzd;
        if (!zzhqq.zzd(zzhgoVar)) {
            j2b.m("keyset doesn't contain a valid primary key");
            return null;
        }
        zzhgl zzhglVarZzc = ((zzhgn) zzhgoVar).zzc();
        zzhpw zzhpwVar = new zzhpw();
        for (int i2 = 0; i2 < zzhgoVar.zzd(); i2++) {
            zzhgl zzhglVarZze = ((zzhgn) zzhgoVar).zze(i2);
            if (zzhglVarZze.zzb().equals(zzhge.zza)) {
                zzhra zzhraVar = (zzhra) zzhqgVar.zza(zzhglVarZze);
                zzhgc zzhgcVarZza = zzhglVarZze.zza();
                if (zzhgcVarZza instanceof zzhro) {
                    zzidxVarZzd = ((zzhro) zzhgcVarZza).zze();
                } else {
                    if (!(zzhgcVarZza instanceof zzhou)) {
                        String name = zzhgcVarZza.getClass().getName();
                        String strValueOf = String.valueOf(zzhgcVarZza.zza());
                        throw new GeneralSecurityException(v10.j(new StringBuilder(name.length() + 59 + strValueOf.length()), "Cannot get output prefix for key of class ", name, " with parameters ", strValueOf));
                    }
                    zzidxVarZzd = ((zzhou) zzhgcVarZza).zzd();
                }
                zzhpwVar.zza(zzidxVarZzd, zzhraVar);
            }
        }
        return new zzhsp(zzhpwVar.zzb(), (zzhra) zzhqgVar.zza(zzhglVarZzc), null);
    }
}
