package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAKeyGenParameterSpec;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzhzx implements zzhoj {
    static final /* synthetic */ zzhzx zza = new zzhzx();

    private /* synthetic */ zzhzx() {
    }

    @Override // com.google.android.gms.internal.ads.zzhoj
    public final /* synthetic */ zzhgc zza(zzhgt zzhgtVar, Integer num) throws GeneralSecurityException {
        zzhzs zzhzsVar = (zzhzs) zzhgtVar;
        KeyPairGenerator keyPairGenerator = (KeyPairGenerator) zzicx.zze.zzb("RSA");
        keyPairGenerator.initialize(new RSAKeyGenParameterSpec(zzhzsVar.zzc(), new BigInteger(1, zzhzsVar.zzd().toByteArray())));
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        RSAPublicKey rSAPublicKey = (RSAPublicKey) keyPairGenerateKeyPair.getPublic();
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyPairGenerateKeyPair.getPrivate();
        zzhzv zzhzvVar = new zzhzv(null);
        zzhzvVar.zza(zzhzsVar);
        zzhzvVar.zzb(rSAPublicKey.getModulus());
        zzhzvVar.zzc(num);
        zzhzw zzhzwVarZzd = zzhzvVar.zzd();
        zzhzt zzhztVar = new zzhzt(null);
        zzhztVar.zza(zzhzwVarZzd);
        zzhztVar.zzb(zzidy.zza(rSAPrivateCrtKey.getPrimeP(), zzhga.zza()), zzidy.zza(rSAPrivateCrtKey.getPrimeQ(), zzhga.zza()));
        zzhztVar.zzc(zzidy.zza(rSAPrivateCrtKey.getPrivateExponent(), zzhga.zza()));
        zzhztVar.zzd(zzidy.zza(rSAPrivateCrtKey.getPrimeExponentP(), zzhga.zza()), zzidy.zza(rSAPrivateCrtKey.getPrimeExponentQ(), zzhga.zza()));
        zzhztVar.zze(zzidy.zza(rSAPrivateCrtKey.getCrtCoefficient(), zzhga.zza()));
        return zzhztVar.zzf();
    }
}
