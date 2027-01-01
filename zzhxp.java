package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzhxp implements zzhoj {
    static final /* synthetic */ zzhxp zza = new zzhxp();

    private /* synthetic */ zzhxp() {
    }

    @Override // com.google.android.gms.internal.ads.zzhoj
    public final /* synthetic */ zzhgc zza(zzhgt zzhgtVar, Integer num) throws GeneralSecurityException {
        zzhxk zzhxkVar = (zzhxk) zzhgtVar;
        if (zzhno.zza() && !zzhno.zzb()) {
            j2b.m("Cannot create EcdsaPrivateKey in FIPS mode without FIPS module");
            return null;
        }
        ECParameterSpec eCParameterSpecZza = zzhxkVar.zzd().zza();
        KeyPairGenerator keyPairGenerator = (KeyPairGenerator) zzicx.zze.zzb("EC");
        keyPairGenerator.initialize(eCParameterSpecZza);
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        ECPublicKey eCPublicKey = (ECPublicKey) keyPairGenerateKeyPair.getPublic();
        ECPrivateKey eCPrivateKey = (ECPrivateKey) keyPairGenerateKeyPair.getPrivate();
        zzhxn zzhxnVar = new zzhxn(null);
        zzhxnVar.zza(zzhxkVar);
        zzhxnVar.zzc(num);
        zzhxnVar.zzb(eCPublicKey.getW());
        zzhxo zzhxoVarZzd = zzhxnVar.zzd();
        zzhxl zzhxlVar = new zzhxl(null);
        zzhxlVar.zza(zzhxoVarZzd);
        zzhxlVar.zzb(zzidy.zza(eCPrivateKey.getS(), zzhga.zza()));
        return zzhxlVar.zzc();
    }
}
