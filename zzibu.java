package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.zg0;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.RSAPublicKeySpec;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzibu implements zzhhb {
    private static final byte[] zza = new byte[0];
    private static final byte[] zzb = {0};
    private final RSAPublicKey zzc;
    private final String zzd;
    private final PSSParameterSpec zze;
    private final byte[] zzf;
    private final byte[] zzg;
    private final Provider zzh;

    private zzibu(RSAPublicKey rSAPublicKey, zzhzq zzhzqVar, zzhzq zzhzqVar2, int i2, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!zzhnn.zza(2)) {
            j2b.m("Cannot use RSA SSA PSS in FIPS-mode, as BoringCrypto module is not available.");
            throw null;
        }
        if (!zzhzqVar.equals(zzhzqVar2)) {
            j2b.m("sigHash and mgf1Hash must be the same");
            throw null;
        }
        zzidv.zzc(rSAPublicKey.getModulus().bitLength());
        zzidv.zzd(rSAPublicKey.getPublicExponent());
        this.zzc = rSAPublicKey;
        this.zzd = zzc(zzhzqVar);
        this.zze = zzd(zzhzqVar, zzhzqVar2, i2);
        this.zzf = bArr;
        this.zzg = bArr2;
        this.zzh = provider;
    }

    public static Provider zzb() {
        if (zzhqq.zza()) {
            zzhqq.zzb().getClass();
        }
        return zzhnr.zza();
    }

    public static String zzc(zzhzq zzhzqVar) {
        if (zzhzqVar == zzhzq.zza) {
            return "SHA256withRSA/PSS";
        }
        if (zzhzqVar == zzhzq.zzb) {
            return "SHA384withRSA/PSS";
        }
        if (zzhzqVar == zzhzq.zzc) {
            return "SHA512withRSA/PSS";
        }
        zg0.p("Unsupported hash: ".concat(String.valueOf(zzhzqVar)));
        return null;
    }

    public static PSSParameterSpec zzd(zzhzq zzhzqVar, zzhzq zzhzqVar2, int i2) {
        String str;
        MGF1ParameterSpec mGF1ParameterSpec;
        zzhzq zzhzqVar3 = zzhzq.zza;
        if (zzhzqVar == zzhzqVar3) {
            str = "SHA-256";
        } else if (zzhzqVar == zzhzq.zzb) {
            str = "SHA-384";
        } else {
            if (zzhzqVar != zzhzq.zzc) {
                zg0.p("Unsupported MD hash: ".concat(String.valueOf(zzhzqVar)));
                return null;
            }
            str = "SHA-512";
        }
        if (zzhzqVar2 == zzhzqVar3) {
            mGF1ParameterSpec = MGF1ParameterSpec.SHA256;
        } else if (zzhzqVar2 == zzhzq.zzb) {
            mGF1ParameterSpec = MGF1ParameterSpec.SHA384;
        } else {
            if (zzhzqVar2 != zzhzq.zzc) {
                zg0.p("Unsupported MGF1 hash: ".concat(String.valueOf(zzhzqVar2)));
                return null;
            }
            mGF1ParameterSpec = MGF1ParameterSpec.SHA512;
        }
        return new PSSParameterSpec(str, "MGF1", mGF1ParameterSpec, i2, 1);
    }

    public static zzhhb zze(zzhzw zzhzwVar) throws GeneralSecurityException {
        Provider providerZzb = zzb();
        if (providerZzb == null) {
            throw new NoSuchProviderException("RSA SSA PSS using Conscrypt is not supported.");
        }
        RSAPublicKey rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA", providerZzb).generatePublic(new RSAPublicKeySpec(zzhzwVar.zzd(), zzhzwVar.zzf().zzd()));
        zzhzs zzhzsVarZzf = zzhzwVar.zzf();
        return new zzibu(rSAPublicKey, zzhzsVarZzf.zzf(), zzhzsVarZzf.zzg(), zzhzsVarZzf.zzh(), zzhzwVar.zze().zzc(), zzhzwVar.zzf().zze().equals(zzhzr.zzc) ? zzb : zza, providerZzb);
    }

    @Override // com.google.android.gms.internal.ads.zzhhb
    public final void zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzf;
        if (!zzhqq.zzc(bArr3, bArr)) {
            j2b.m("Invalid signature (output prefix mismatch)");
            return;
        }
        String str = this.zzd;
        Provider provider = this.zzh;
        RSAPublicKey rSAPublicKey = this.zzc;
        Signature signature = Signature.getInstance(str, provider);
        signature.initVerify(rSAPublicKey);
        signature.setParameter(this.zze);
        signature.update(bArr2);
        byte[] bArr4 = this.zzg;
        if (bArr4.length > 0) {
            signature.update(bArr4);
        }
        int length = bArr.length;
        int length2 = bArr3.length;
        if (signature.verify(bArr, length2, length - length2)) {
            return;
        }
        j2b.m("signature verification failed");
    }
}
