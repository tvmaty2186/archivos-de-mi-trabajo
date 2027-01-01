package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhxs {
    private static final zzhqb zza = zzhqb.zzd(zzhxq.zza, zzhxm.class, zzhha.class);
    private static final zzhqb zzb = zzhqb.zzd(zzhxr.zza, zzhxo.class, zzhhb.class);
    private static final zzhgu zzc;
    private static final zzhgd zzd;
    private static final zzhoj zze;
    private static final int zzf;

    static {
        int i2 = zzhup.zza;
        zzc = zzhos.zze("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey", zzhha.class, zzihc.zzbt(zzhup.class));
        int i3 = zzhur.zza;
        zzd = zzhos.zzf("type.googleapis.com/google.crypto.tink.EcdsaPublicKey", zzhhb.class, 5, zzihc.zzbt(zzhur.class));
        zze = zzhxp.zza;
        zzf = 2;
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        int i2 = zzf;
        if (!zzhnn.zza(i2)) {
            j2b.m("Can not use ECDSA in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        zziap.zzg(zzhpn.zza());
        zzhpi zzhpiVarZza = zzhpi.zza();
        HashMap map = new HashMap();
        map.put("ECDSA_P256", zzhyy.zza);
        map.put("ECDSA_P256_IEEE_P1363", zzhyy.zzd);
        zzhxf zzhxfVar = new zzhxf(null);
        zzhxfVar.zzc(zzhxh.zza);
        zzhxfVar.zzb(zzhxg.zza);
        zzhxfVar.zza(zzhxi.zza);
        zzhxfVar.zzd(zzhxj.zzd);
        map.put("ECDSA_P256_RAW", zzhxfVar.zze());
        map.put("ECDSA_P256_IEEE_P1363_WITHOUT_PREFIX", zzhyy.zzf);
        map.put("ECDSA_P384", zzhyy.zzb);
        map.put("ECDSA_P384_IEEE_P1363", zzhyy.zze);
        zzhxf zzhxfVar2 = new zzhxf(null);
        zzhxfVar2.zzc(zzhxh.zzc);
        zzhxg zzhxgVar = zzhxg.zzb;
        zzhxfVar2.zzb(zzhxgVar);
        zzhxi zzhxiVar = zzhxi.zzb;
        zzhxfVar2.zza(zzhxiVar);
        zzhxj zzhxjVar = zzhxj.zza;
        zzhxfVar2.zzd(zzhxjVar);
        map.put("ECDSA_P384_SHA512", zzhxfVar2.zze());
        zzhxf zzhxfVar3 = new zzhxf(null);
        zzhxfVar3.zzc(zzhxh.zzb);
        zzhxfVar3.zzb(zzhxgVar);
        zzhxfVar3.zza(zzhxiVar);
        zzhxfVar3.zzd(zzhxjVar);
        map.put("ECDSA_P384_SHA384", zzhxfVar3.zze());
        map.put("ECDSA_P521", zzhyy.zzc);
        map.put("ECDSA_P521_IEEE_P1363", zzhyy.zzg);
        zzhpiVarZza.zzd(Collections.unmodifiableMap(map));
        zzhpj.zza().zzb(zza);
        zzhpj.zza().zzb(zzb);
        zzhpd.zza().zzb(zze, zzhxk.class);
        zzhok.zza().zzf(zzc, i2, true);
        zzhok.zza().zzf(zzd, i2, false);
    }
}
