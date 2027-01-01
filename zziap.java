package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.jl5;
import defpackage.x7c;
import defpackage.zg0;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zziap {
    private static final zzhpu zza = zzhpu.zzc(zziao.zza, zzhxk.class);
    private static final zzhpr zzb = zzhpr.zzc(zziaj.zza, "type.googleapis.com/google.crypto.tink.EcdsaPrivateKey");
    private static final zzhoq zzc = zzhoq.zzc(zziak.zza, zzhxo.class);
    private static final zzhon zzd = zzhon.zzc(zzial.zza, "type.googleapis.com/google.crypto.tink.EcdsaPublicKey");
    private static final zzhoq zze = zzhoq.zzc(zziam.zza, zzhxm.class);
    private static final zzhon zzf = zzhon.zzc(zzian.zza, "type.googleapis.com/google.crypto.tink.EcdsaPrivateKey");

    public static zzhgz zza(zzhxk zzhxkVar) throws GeneralSecurityException {
        zzhgw zzhgwVarZzh = zzh(zzhxkVar.zzf());
        zzhuk zzhukVarZzc = zzhul.zzc();
        zzhukVarZzc.zza(zzl(zzhxkVar));
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey", zzhgwVarZzh, ((zzhul) zzhukVarZzc.zzbu()).zzaM());
    }

    public static zzhgx zzb(zzhxo zzhxoVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.EcdsaPublicKey", zzm(zzhxoVar).zzaM(), zzhgv.zzd, zzh(zzhxoVar.zzf().zzf()), zzhxoVar.zzb());
    }

    public static zzhgx zzc(zzhxm zzhxmVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        int iZzk = zzk(zzhxmVar.zzd().zzd());
        zzhuo zzhuoVarZze = zzhup.zze();
        zzhuoVarZze.zza(zzm(zzhxmVar.zze()));
        byte[] bArrZzb = zzhnq.zzb(zzhxmVar.zzf().zzb(zzhhgVar), iZzk);
        zzifx zzifxVar = zzifx.zza;
        zzhuoVarZze.zzb(zzifx.zzt(bArrZzb, 0, bArrZzb.length));
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey", ((zzhup) zzhuoVarZze.zzbu()).zzaM(), zzhgv.zzc, zzh(zzhxmVar.zzd().zzf()), zzhxmVar.zze().zzb());
    }

    public static zzhxk zzd(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey")) {
            zg0.p("Wrong type URL in call to EcdsaProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
            return null;
        }
        try {
            zzhul zzhulVarZzb = zzhul.zzb(zzhgzVar.zzd(), zzigm.zzb());
            zzhxf zzhxfVarZzb = zzhxk.zzb();
            zzhxfVarZzb.zzc(zzi(zzhulVarZzb.zza().zza()));
            zzhxfVarZzb.zza(zzo(zzhulVarZzb.zza().zzh()));
            zzhxfVarZzb.zzb(zzn(zzhulVarZzb.zza().zzg()));
            zzhxfVarZzb.zzd(zzj(zzhgzVar.zzb()));
            return zzhxfVarZzb.zze();
        } catch (zzihu e) {
            x7c.t("Parsing EcdsaParameters failed: ", e);
            return null;
        }
    }

    public static zzhxo zze(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.EcdsaPublicKey")) {
            zg0.p("Wrong type URL in call to EcdsaProtoSerialization.parsePublicKey: ".concat(String.valueOf(zzhgxVar.zzb())));
            return null;
        }
        try {
            zzhur zzhurVarZze = zzhur.zze(zzhgxVar.zzc(), zzigm.zzb());
            if (zzhurVarZze.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzhxf zzhxfVarZzb = zzhxk.zzb();
            zzhxfVarZzb.zzc(zzi(zzhurVarZze.zzb().zza()));
            zzhxfVarZzb.zza(zzo(zzhurVarZze.zzb().zzh()));
            zzhxfVarZzb.zzb(zzn(zzhurVarZze.zzb().zzg()));
            zzhxfVarZzb.zzd(zzj(zzhgxVar.zze()));
            zzhxk zzhxkVarZze = zzhxfVarZzb.zze();
            zzhxn zzhxnVarZzc = zzhxo.zzc();
            zzhxnVarZzc.zza(zzhxkVarZze);
            zzhxnVarZzc.zzb(new ECPoint(new BigInteger(1, zzhurVarZze.zzc().zzA()), new BigInteger(1, zzhurVarZze.zzd().zzA())));
            zzhxnVarZzc.zzc(zzhgxVar.zzf());
            return zzhxnVarZzc.zzd();
        } catch (zzihu | IllegalArgumentException unused) {
            j2b.m("Parsing EcdsaPublicKey failed");
            return null;
        }
    }

    public static zzhxm zzf(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey")) {
            zg0.p("Wrong type URL in call to EcdsaProtoSerialization.parsePrivateKey: ".concat(String.valueOf(zzhgxVar.zzb())));
            return null;
        }
        try {
            zzhup zzhupVarZzd = zzhup.zzd(zzhgxVar.zzc(), zzigm.zzb());
            if (zzhupVarZzd.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzhur zzhurVarZzb = zzhupVarZzd.zzb();
            if (zzhurVarZzb.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzhxf zzhxfVarZzb = zzhxk.zzb();
            zzhxfVarZzb.zzc(zzi(zzhurVarZzb.zzb().zza()));
            zzhxfVarZzb.zza(zzo(zzhurVarZzb.zzb().zzh()));
            zzhxfVarZzb.zzb(zzn(zzhurVarZzb.zzb().zzg()));
            zzhxfVarZzb.zzd(zzj(zzhgxVar.zze()));
            zzhxk zzhxkVarZze = zzhxfVarZzb.zze();
            zzhxn zzhxnVarZzc = zzhxo.zzc();
            zzhxnVarZzc.zza(zzhxkVarZze);
            zzhxnVarZzc.zzb(new ECPoint(new BigInteger(1, zzhurVarZzb.zzc().zzA()), new BigInteger(1, zzhurVarZzb.zzd().zzA())));
            zzhxnVarZzc.zzc(zzhgxVar.zzf());
            zzhxo zzhxoVarZzd = zzhxnVarZzc.zzd();
            zzhxl zzhxlVarZzc = zzhxm.zzc();
            zzhxlVarZzc.zza(zzhxoVarZzd);
            zzhxlVarZzc.zzb(zzidy.zza(new BigInteger(1, zzhupVarZzd.zzc().zzA()), zzhhgVar));
            return zzhxlVarZzc.zzc();
        } catch (zzihu | IllegalArgumentException unused) {
            j2b.m("Parsing EcdsaPrivateKey failed");
            return null;
        }
    }

    public static void zzg(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zza);
        zzhpnVar.zze(zzb);
        zzhpnVar.zzb(zzc);
        zzhpnVar.zzc(zzd);
        zzhpnVar.zzb(zze);
        zzhpnVar.zzc(zzf);
    }

    private static zzhgw zzh(zzhxj zzhxjVar) throws GeneralSecurityException {
        if (zzhxjVar.equals(zzhxj.zza)) {
            return zzhgw.zzb;
        }
        if (zzhxjVar == zzhxj.zzb) {
            return zzhgw.zze;
        }
        if (zzhxjVar == zzhxj.zzd) {
            return zzhgw.zzd;
        }
        if (zzhxjVar == zzhxj.zzc) {
            return zzhgw.zzc;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(zzhxjVar.toString()));
    }

    private static zzhxh zzi(zzhuy zzhuyVar) throws GeneralSecurityException {
        int iOrdinal = zzhuyVar.ordinal();
        if (iOrdinal == 2) {
            return zzhxh.zzb;
        }
        if (iOrdinal == 3) {
            return zzhxh.zza;
        }
        if (iOrdinal == 4) {
            return zzhxh.zzc;
        }
        int iZza = zzhuyVar.zza();
        throw new GeneralSecurityException(jl5.j(new StringBuilder(String.valueOf(iZza).length() + 26), "Unable to parse HashType: ", iZza));
    }

    private static zzhxj zzj(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar.equals(zzhgw.zzb)) {
            return zzhxj.zza;
        }
        if (zzhgwVar == zzhgw.zze) {
            return zzhxj.zzb;
        }
        if (zzhgwVar == zzhgw.zzc) {
            return zzhxj.zzc;
        }
        if (zzhgwVar == zzhgw.zzd) {
            return zzhxj.zzd;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
    }

    private static int zzk(zzhxg zzhxgVar) throws GeneralSecurityException {
        if (zzhxgVar.equals(zzhxg.zza)) {
            return 33;
        }
        if (zzhxgVar == zzhxg.zzb) {
            return 49;
        }
        if (zzhxgVar == zzhxg.zzc) {
            return 67;
        }
        throw new GeneralSecurityException("Unable to serialize CurveType ".concat(zzhxgVar.toString()));
    }

    private static zzhun zzl(zzhxk zzhxkVar) throws GeneralSecurityException {
        zzhuy zzhuyVar;
        int i2;
        zzhum zzhumVarZzb = zzhun.zzb();
        zzhxh zzhxhVarZze = zzhxkVar.zze();
        if (zzhxhVarZze.equals(zzhxh.zza)) {
            zzhuyVar = zzhuy.SHA256;
        } else if (zzhxhVarZze == zzhxh.zzb) {
            zzhuyVar = zzhuy.SHA384;
        } else {
            if (zzhxhVarZze != zzhxh.zzc) {
                throw new GeneralSecurityException("Unable to serialize HashType ".concat(zzhxhVarZze.toString()));
            }
            zzhuyVar = zzhuy.SHA512;
        }
        zzhumVarZzb.zza(zzhuyVar);
        zzhxg zzhxgVarZzd = zzhxkVar.zzd();
        int i3 = 4;
        if (zzhxgVarZzd.equals(zzhxg.zza)) {
            i2 = 4;
        } else if (zzhxgVarZzd == zzhxg.zzb) {
            i2 = 5;
        } else {
            if (zzhxgVarZzd != zzhxg.zzc) {
                throw new GeneralSecurityException("Unable to serialize CurveType ".concat(zzhxgVarZzd.toString()));
            }
            i2 = 6;
        }
        zzhumVarZzb.zzb(i2);
        zzhxi zzhxiVarZzc = zzhxkVar.zzc();
        if (zzhxiVarZzc.equals(zzhxi.zza)) {
            i3 = 3;
        } else if (zzhxiVarZzc != zzhxi.zzb) {
            throw new GeneralSecurityException("Unable to serialize SignatureEncoding ".concat(zzhxiVarZzc.toString()));
        }
        zzhumVarZzb.zzc(i3);
        return (zzhun) zzhumVarZzb.zzbu();
    }

    private static zzhur zzm(zzhxo zzhxoVar) throws GeneralSecurityException {
        int iZzk = zzk(zzhxoVar.zzf().zzd());
        ECPoint eCPointZzd = zzhxoVar.zzd();
        zzhuq zzhuqVarZzg = zzhur.zzg();
        zzhuqVarZzg.zza(zzl(zzhxoVar.zzf()));
        byte[] bArrZzb = zzhnq.zzb(eCPointZzd.getAffineX(), iZzk);
        zzifx zzifxVar = zzifx.zza;
        zzhuqVarZzg.zzb(zzifx.zzt(bArrZzb, 0, bArrZzb.length));
        byte[] bArrZzb2 = zzhnq.zzb(eCPointZzd.getAffineY(), iZzk);
        zzhuqVarZzg.zzc(zzifx.zzt(bArrZzb2, 0, bArrZzb2.length));
        return (zzhur) zzhuqVarZzg.zzbu();
    }

    private static zzhxg zzn(int i2) throws GeneralSecurityException {
        int iZza = i2 - 2;
        if (iZza == 2) {
            return zzhxg.zza;
        }
        if (iZza == 3) {
            return zzhxg.zzb;
        }
        if (iZza == 4) {
            return zzhxg.zzc;
        }
        if (i2 == 1) {
            iZza = zzihp.zza();
        }
        throw new GeneralSecurityException(jl5.j(new StringBuilder(String.valueOf(iZza).length() + 35), "Unable to parse EllipticCurveType: ", iZza));
    }

    private static zzhxi zzo(int i2) throws GeneralSecurityException {
        int iZza = i2 - 2;
        if (iZza == 1) {
            return zzhxi.zza;
        }
        if (iZza == 2) {
            return zzhxi.zzb;
        }
        if (i2 == 1) {
            iZza = zzihp.zza();
        }
        throw new GeneralSecurityException(jl5.j(new StringBuilder(String.valueOf(iZza).length() + 40), "Unable to parse EcdsaSignatureEncoding: ", iZza));
    }
}
