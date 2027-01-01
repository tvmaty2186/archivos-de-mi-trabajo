package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.RSAPrivateCrtKeySpec;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzibt implements zzhha {
    private static final byte[] zza = new byte[0];
    private static final byte[] zzb = {0};

    private zzibt(RSAPrivateCrtKey rSAPrivateCrtKey, zzhzq zzhzqVar, zzhzq zzhzqVar2, int i2, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!zzhnn.zza(2)) {
            j2b.m("Cannot use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        zzidv.zzc(rSAPrivateCrtKey.getModulus().bitLength());
        zzidv.zzd(rSAPrivateCrtKey.getPublicExponent());
        zzibu.zzc(zzhzqVar);
        zzibu.zzd(zzhzqVar, zzhzqVar2, i2);
    }

    public static zzhha zzb(zzhzu zzhzuVar) throws GeneralSecurityException {
        Provider providerZzb = zzibu.zzb();
        if (providerZzb == null) {
            throw new NoSuchProviderException("RSA SSA PSS using Conscrypt is not supported.");
        }
        KeyFactory keyFactory = KeyFactory.getInstance("RSA", providerZzb);
        zzhzs zzhzsVarZzd = zzhzuVar.zzd();
        return new zzibt((RSAPrivateCrtKey) keyFactory.generatePrivate(new RSAPrivateCrtKeySpec(zzhzuVar.zze().zzd(), zzhzsVarZzd.zzd(), zzhzuVar.zzi().zzb(zzhga.zza()), zzhzuVar.zzf().zzb(zzhga.zza()), zzhzuVar.zzh().zzb(zzhga.zza()), zzhzuVar.zzj().zzb(zzhga.zza()), zzhzuVar.zzk().zzb(zzhga.zza()), zzhzuVar.zzl().zzb(zzhga.zza()))), zzhzsVarZzd.zzf(), zzhzsVarZzd.zzg(), zzhzsVarZzd.zzh(), zzhzuVar.zze().zze().zzc(), zzhzsVarZzd.zze().equals(zzhzr.zzc) ? zzb : zza, providerZzb);
    }

    @Override // com.google.android.gms.internal.ads.zzhha
    public final byte[] zza(byte[] bArr) throws GeneralSecurityException {
        throw null;
    }
}
