package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.l2c;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.RSAPrivateCrtKeySpec;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzibk implements zzhha {
    private static final byte[] zzb = new byte[0];
    private static final byte[] zzc = {0};
    private static final byte[] zzd = {1, 2, 3};
    Provider zza;
    private final RSAPrivateCrtKey zze;
    private final String zzf;
    private final byte[] zzg;
    private final byte[] zzh;
    private final zzhhb zzi;

    private zzibk(RSAPrivateCrtKey rSAPrivateCrtKey, zzhze zzhzeVar, byte[] bArr, byte[] bArr2, zzhhb zzhhbVar, Provider provider) throws GeneralSecurityException {
        if (!zzhnn.zza(2)) {
            j2b.m("Can not use RSA PKCS1.5 in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        if (zzhzeVar != zzhze.zza && zzhzeVar != zzhze.zzb && zzhzeVar != zzhze.zzc) {
            throw new GeneralSecurityException("Unsupported hash: ".concat(String.valueOf(zzhzeVar)));
        }
        zzidv.zzc(rSAPrivateCrtKey.getModulus().bitLength());
        zzidv.zzd(rSAPrivateCrtKey.getPublicExponent());
        this.zze = rSAPrivateCrtKey;
        this.zzf = zzibl.zzc(zzhzeVar);
        this.zzg = bArr;
        this.zzh = bArr2;
        this.zzi = zzhhbVar;
        this.zza = provider;
    }

    public static zzhha zzb(zzhzi zzhziVar) throws GeneralSecurityException {
        Provider providerZzb = zzibl.zzb();
        zzibk zzibkVar = new zzibk((RSAPrivateCrtKey) (providerZzb != null ? KeyFactory.getInstance("RSA", providerZzb) : (KeyFactory) zzicx.zzf.zzb("RSA")).generatePrivate(new RSAPrivateCrtKeySpec(zzhziVar.zze().zzd(), zzhziVar.zzd().zzd(), zzhziVar.zzi().zzb(zzhga.zza()), zzhziVar.zzf().zzb(zzhga.zza()), zzhziVar.zzh().zzb(zzhga.zza()), zzhziVar.zzj().zzb(zzhga.zza()), zzhziVar.zzk().zzb(zzhga.zza()), zzhziVar.zzl().zzb(zzhga.zza()))), zzhziVar.zzd().zzf(), zzhziVar.zze().zze().zzc(), zzhziVar.zzd().zze().equals(zzhzf.zzc) ? zzc : zzb, providerZzb != null ? zzibl.zze(zzhziVar.zze(), providerZzb) : zzidp.zzb(zzhziVar.zze()), providerZzb);
        zzibkVar.zza(zzd);
        return zzibkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhha
    public final byte[] zza(byte[] bArr) throws GeneralSecurityException {
        Provider provider = this.zza;
        String str = this.zzf;
        Signature signature = provider != null ? Signature.getInstance(str, provider) : (Signature) zzicx.zzc.zzb(str);
        signature.initSign(this.zze);
        signature.update(bArr);
        byte[] bArr2 = this.zzh;
        if (bArr2.length > 0) {
            signature.update(bArr2);
        }
        byte[] bArrSign = signature.sign();
        byte[] bArr3 = this.zzg;
        if (bArr3.length > 0) {
            bArrSign = zzicj.zza(bArr3, bArrSign);
        }
        try {
            this.zzi.zza(bArrSign, bArr);
            return bArrSign;
        } catch (GeneralSecurityException e) {
            l2c.q("RSA signature computation error", e);
            return null;
        }
    }
}
