package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.v10;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhst {
    public static zzhgs zza(zzhgo zzhgoVar, zzhqg zzhqgVar) throws GeneralSecurityException {
        zzhoy zzhoyVar;
        zzhoy zzhoyVarZza;
        zzidx zzidxVarZzd;
        if (!zzhqq.zzd(zzhgoVar)) {
            j2b.m("keyset doesn't contain a valid primary key");
            return null;
        }
        zzhpw zzhpwVar = new zzhpw();
        for (int i2 = 0; i2 < zzhgoVar.zzd(); i2++) {
            zzhgl zzhglVarZze = ((zzhgn) zzhgoVar).zze(i2);
            if (zzhglVarZze.zzb().equals(zzhge.zza)) {
                zzhgs zzhgsVar = (zzhgs) zzhqgVar.zza(zzhglVarZze);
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
                zzhpwVar.zza(zzidxVarZzd, new zzhsr(zzhgsVar, zzhglVarZze.zzc()));
            }
        }
        zzhox zzhoxVar = (zzhox) zzhgoVar.zzf(zzhox.class);
        if (zzhoxVar == null || zzhoxVar.zza()) {
            zzhoyVar = zzhpb.zza;
            zzhoyVarZza = zzhoyVar;
        } else {
            zzhoz zzhozVarZzb = zzhph.zza().zzb();
            zzhoy zzhoyVarZza2 = zzhozVarZzb.zza(zzhgoVar, zzhoxVar, "mac", "compute");
            zzhoyVarZza = zzhozVarZzb.zza(zzhgoVar, zzhoxVar, "mac", "verify");
            zzhoyVar = zzhoyVarZza2;
        }
        zzhgn zzhgnVar = (zzhgn) zzhgoVar;
        return new zzhss(new zzhsr((zzhgs) zzhqgVar.zza(zzhgnVar.zzc()), zzhgnVar.zzc().zzc()), zzhpwVar.zzb(), zzhoyVar, zzhoyVarZza, null);
    }
}
