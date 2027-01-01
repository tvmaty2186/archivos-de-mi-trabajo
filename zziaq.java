package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECPrivateKeySpec;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zziaq implements zzhha {
    private static final byte[] zza = new byte[0];
    private static final byte[] zzb = {0};

    private zziaq(ECPrivateKey eCPrivateKey, zzidg zzidgVar, zzicq zzicqVar, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (zzhnn.zza(2)) {
            zzidu.zza(zzidgVar);
        } else {
            j2b.m("Can not use ECDSA in FIPS-mode, as BoringCrypto is not available.");
            throw null;
        }
    }

    public static zzhha zzb(zzhxm zzhxmVar) throws GeneralSecurityException {
        Provider providerZza = zzhnr.zza();
        return new zziaq((ECPrivateKey) (providerZza != null ? KeyFactory.getInstance("EC", providerZza) : (KeyFactory) zzicx.zzf.zzb("EC")).generatePrivate(new ECPrivateKeySpec(zzhxmVar.zzf().zzb(zzhga.zza()), zzicr.zzb((zzicp) zziar.zzc.zzb(zzhxmVar.zzd().zzd())))), (zzidg) zziar.zza.zzb(zzhxmVar.zzd().zze()), (zzicq) zziar.zzb.zzb(zzhxmVar.zzd().zzc()), zzhxmVar.zze().zze().zzc(), zzhxmVar.zzd().zzf().equals(zzhxj.zzc) ? zzb : zza, providerZza);
    }

    @Override // com.google.android.gms.internal.ads.zzhha
    public final byte[] zza(byte[] bArr) throws GeneralSecurityException {
        throw null;
    }
}
