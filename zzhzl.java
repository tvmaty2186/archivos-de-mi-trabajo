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
final /* synthetic */ class zzhzl implements zzhoj {
    static final /* synthetic */ zzhzl zza = new zzhzl();

    private /* synthetic */ zzhzl() {
    }

    @Override // com.google.android.gms.internal.ads.zzhoj
    public final /* synthetic */ zzhgc zza(zzhgt zzhgtVar, Integer num) throws GeneralSecurityException {
        zzhzg zzhzgVar = (zzhzg) zzhgtVar;
        KeyPairGenerator keyPairGenerator = (KeyPairGenerator) zzicx.zze.zzb("RSA");
        keyPairGenerator.initialize(new RSAKeyGenParameterSpec(zzhzgVar.zzc(), new BigInteger(1, zzhzgVar.zzd().toByteArray())));
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        RSAPublicKey rSAPublicKey = (RSAPublicKey) keyPairGenerateKeyPair.getPublic();
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyPairGenerateKeyPair.getPrivate();
        zzhzj zzhzjVar = new zzhzj(null);
        zzhzjVar.zza(zzhzgVar);
        zzhzjVar.zzb(rSAPublicKey.getModulus());
        zzhzjVar.zzc(num);
        zzhzk zzhzkVarZzd = zzhzjVar.zzd();
        zzhzh zzhzhVar = new zzhzh(null);
        zzhzhVar.zza(zzhzkVarZzd);
        zzhzhVar.zzb(zzidy.zza(rSAPrivateCrtKey.getPrimeP(), zzhga.zza()), zzidy.zza(rSAPrivateCrtKey.getPrimeQ(), zzhga.zza()));
        zzhzhVar.zzc(zzidy.zza(rSAPrivateCrtKey.getPrivateExponent(), zzhga.zza()));
        zzhzhVar.zzd(zzidy.zza(rSAPrivateCrtKey.getPrimeExponentP(), zzhga.zza()), zzidy.zza(rSAPrivateCrtKey.getPrimeExponentQ(), zzhga.zza()));
        zzhzhVar.zze(zzidy.zza(rSAPrivateCrtKey.getCrtCoefficient(), zzhga.zza()));
        return zzhzhVar.zzf();
    }
}
