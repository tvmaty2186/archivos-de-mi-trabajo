package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.x7c;
import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhhj {
    public static byte[] zza(zzhgt zzhgtVar, zzhfz zzhfzVar) throws GeneralSecurityException {
        zzhgy zzhgyVar = (zzhgy) zzhfzVar.zzb(zzhgy.class);
        if (zzhgyVar == null) {
            j2b.m("Provided configuration cannot be used to serialize in ProtoParametersFormat.");
            return null;
        }
        zzhgz zzhgzVarZzc = zzhgyVar.zzc(zzhgtVar);
        zzhvi zzhviVarZzd = zzhvj.zzd();
        zzhviVarZzd.zza(zzhgzVarZzc.zzc());
        zzhviVarZzd.zzb(zzhgzVarZzc.zzd());
        zzhviVarZzd.zzc(zzhqi.zze(zzhgzVarZzc.zzb()));
        return ((zzhvj) zzhviVarZzd.zzbu()).zzaN();
    }

    public static zzhgt zzb(byte[] bArr, zzhfz zzhfzVar) throws GeneralSecurityException {
        zzhgy zzhgyVar = (zzhgy) zzhfzVar.zzb(zzhgy.class);
        if (zzhgyVar == null) {
            j2b.m("Provided configuration cannot be used to parse ProtoParametersFormat.");
            return null;
        }
        try {
            zzhvj zzhvjVarZzc = zzhvj.zzc(bArr, zzigm.zzb());
            return zzhgyVar.zzd(zzhgz.zza(zzhvjVarZzc.zza(), zzhqi.zzd(zzhvjVarZzc.zzk()), zzhvjVarZzc.zzb()));
        } catch (IOException e) {
            x7c.t("Failed to parse proto", e);
            return null;
        }
    }
}
