package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhqw {
    private static final zzhoj zza = zzhqv.zza;
    private static final zzhqb zzb = zzhqb.zzd(zzhqt.zza, zzhqs.class, zzhra.class);
    private static final zzhqb zzc = zzhqb.zzd(zzhqu.zza, zzhqs.class, zzhgs.class);
    private static final zzhgd zzd;

    static {
        int i2 = zzhtd.zza;
        zzd = zzhos.zzf("type.googleapis.com/google.crypto.tink.AesCmacKey", zzhgs.class, 3, zzihc.zzbt(zzhtd.class));
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        if (!zzhnn.zza(1)) {
            j2b.m("Registering AES CMAC is not supported in FIPS mode");
            return;
        }
        zzhse.zze(zzhpn.zza());
        zzhpd.zza().zzb(zza, zzhqz.class);
        zzhpj.zza().zzb(zzb);
        zzhpj.zza().zzb(zzc);
        zzhpi zzhpiVarZza = zzhpi.zza();
        HashMap map = new HashMap();
        zzhqz zzhqzVar = zzhrz.zzc;
        map.put("AES_CMAC", zzhqzVar);
        map.put("AES256_CMAC", zzhqzVar);
        zzhqx zzhqxVar = new zzhqx(null);
        zzhqxVar.zza(32);
        zzhqxVar.zzb(16);
        zzhqxVar.zzc(zzhqy.zzd);
        map.put("AES256_CMAC_RAW", zzhqxVar.zzd());
        zzhpiVarZza.zzd(Collections.unmodifiableMap(map));
        zzhok.zza().zzb(zzd, true);
    }

    public static /* synthetic */ zzhqs zzb(zzhqz zzhqzVar, Integer num) throws GeneralSecurityException {
        zze(zzhqzVar);
        zzhqr zzhqrVar = new zzhqr(null);
        zzhqrVar.zza(zzhqzVar);
        zzhqrVar.zzb(zzidz.zzb(zzhqzVar.zzc()));
        zzhqrVar.zzc(num);
        return zzhqrVar.zzd();
    }

    public static /* synthetic */ zzhra zzc(zzhqs zzhqsVar) throws GeneralSecurityException {
        zze(zzhqsVar.zzf());
        return zzhsh.zza(zzhqsVar);
    }

    public static /* synthetic */ zzhgs zzd(zzhqs zzhqsVar) throws GeneralSecurityException {
        zze(zzhqsVar.zzf());
        return zzidn.zza(zzhqsVar);
    }

    private static void zze(zzhqz zzhqzVar) throws GeneralSecurityException {
        if (zzhqzVar.zzc() == 32) {
            return;
        }
        j2b.m("AesCmacKey size wrong, must be 32 bytes");
    }
}
