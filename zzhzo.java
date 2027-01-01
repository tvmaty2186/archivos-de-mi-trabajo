package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhzo {
    private static final zzhqb zza = zzhqb.zzd(zzhzm.zza, zzhzi.class, zzhha.class);
    private static final zzhqb zzb = zzhqb.zzd(zzhzn.zza, zzhzk.class, zzhhb.class);
    private static final zzhgu zzc;
    private static final zzhgd zzd;
    private static final zzhoj zze;
    private static final int zzf;

    static {
        int i2 = zzhwk.zza;
        zzc = zzhos.zze("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey", zzhha.class, zzihc.zzbt(zzhwk.class));
        int i3 = zzhwm.zza;
        zzd = zzhos.zzf("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey", zzhhb.class, 5, zzihc.zzbt(zzhwm.class));
        zze = zzhzl.zza;
        zzf = 2;
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        int i2 = zzf;
        if (!zzhnn.zza(i2)) {
            j2b.m("Can not use RSA SSA PKCS1 in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        int i3 = zzibj.zza;
        zzibj.zzg(zzhpn.zza());
        zzhpi zzhpiVarZza = zzhpi.zza();
        HashMap map = new HashMap();
        map.put("RSA_SSA_PKCS1_3072_SHA256_F4", zzhyy.zzh);
        BigInteger bigInteger = zzhzg.zza;
        zzhzd zzhzdVar = new zzhzd(null);
        zzhzdVar.zzd(zzhze.zza);
        zzhzdVar.zza(3072);
        BigInteger bigInteger2 = zzhzg.zza;
        zzhzdVar.zzb(bigInteger2);
        zzhzf zzhzfVar = zzhzf.zzd;
        zzhzdVar.zzc(zzhzfVar);
        map.put("RSA_SSA_PKCS1_3072_SHA256_F4_RAW", zzhzdVar.zze());
        map.put("RSA_SSA_PKCS1_3072_SHA256_F4_WITHOUT_PREFIX", zzhyy.zzi);
        map.put("RSA_SSA_PKCS1_4096_SHA512_F4", zzhyy.zzj);
        zzhzd zzhzdVar2 = new zzhzd(null);
        zzhzdVar2.zzd(zzhze.zzc);
        zzhzdVar2.zza(4096);
        zzhzdVar2.zzb(bigInteger2);
        zzhzdVar2.zzc(zzhzfVar);
        map.put("RSA_SSA_PKCS1_4096_SHA512_F4_RAW", zzhzdVar2.zze());
        zzhpiVarZza.zzd(map);
        zzhpj.zza().zzb(zza);
        zzhpj.zza().zzb(zzb);
        zzhpd.zza().zzb(zze, zzhzg.class);
        zzhok.zza().zzf(zzc, i2, true);
        zzhok.zza().zzf(zzd, i2, false);
    }
}
