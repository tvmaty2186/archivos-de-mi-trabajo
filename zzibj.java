package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.x7c;
import defpackage.zg0;
import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzibj {
    public static final /* synthetic */ int zza = 0;
    private static final zzhpu zzb = zzhpu.zzc(zzibi.zza, zzhzg.class);
    private static final zzhpr zzc = zzhpr.zzc(zzibd.zza, "type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey");
    private static final zzhoq zzd = zzhoq.zzc(zzibe.zza, zzhzk.class);
    private static final zzhon zze = zzhon.zzc(zzibf.zza, "type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey");
    private static final zzhoq zzf = zzhoq.zzc(zzibg.zza, zzhzi.class);
    private static final zzhon zzg = zzhon.zzc(zzibh.zza, "type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey");
    private static final zzhoe zzh;

    static {
        zzhod zzhodVarZza = zzhoe.zza();
        zzhodVarZza.zza(zzhuy.SHA256, zzhze.zza);
        zzhodVarZza.zza(zzhuy.SHA384, zzhze.zzb);
        zzhodVarZza.zza(zzhuy.SHA512, zzhze.zzc);
        zzh = zzhodVarZza.zzb();
    }

    public static zzhgz zza(zzhzg zzhzgVar) throws GeneralSecurityException {
        zzhgw zzhgwVarZzh = zzh(zzhzgVar.zze());
        zzhwf zzhwfVarZze = zzhwg.zze();
        zzhwfVarZze.zza(zzj(zzhzgVar));
        zzhwfVarZze.zzb(zzhzgVar.zzc());
        byte[] bArrZza = zzhnq.zza(zzhzgVar.zzd());
        zzifx zzifxVar = zzifx.zza;
        zzhwfVarZze.zzc(zzifx.zzt(bArrZza, 0, bArrZza.length));
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey", zzhgwVarZzh, ((zzhwg) zzhwfVarZze.zzbu()).zzaM());
    }

    public static zzhgx zzb(zzhzk zzhzkVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey", zzk(zzhzkVar).zzaM(), zzhgv.zzd, zzh(zzhzkVar.zzf().zze()), zzhzkVar.zzb());
    }

    public static zzhgx zzc(zzhzi zzhziVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        zzhwj zzhwjVarZzk = zzhwk.zzk();
        zzhwjVarZzk.zza(0);
        zzhwjVarZzk.zzb(zzk(zzhziVar.zze()));
        byte[] bArrZza = zzhnq.zza(zzhziVar.zzi().zzb(zzhhgVar));
        zzifx zzifxVar = zzifx.zza;
        zzhwjVarZzk.zzc(zzifx.zzt(bArrZza, 0, bArrZza.length));
        byte[] bArrZza2 = zzhnq.zza(zzhziVar.zzf().zzb(zzhhgVar));
        zzhwjVarZzk.zzd(zzifx.zzt(bArrZza2, 0, bArrZza2.length));
        byte[] bArrZza3 = zzhnq.zza(zzhziVar.zzh().zzb(zzhhgVar));
        zzhwjVarZzk.zze(zzifx.zzt(bArrZza3, 0, bArrZza3.length));
        byte[] bArrZza4 = zzhnq.zza(zzhziVar.zzj().zzb(zzhhgVar));
        zzhwjVarZzk.zzf(zzifx.zzt(bArrZza4, 0, bArrZza4.length));
        byte[] bArrZza5 = zzhnq.zza(zzhziVar.zzk().zzb(zzhhgVar));
        zzhwjVarZzk.zzg(zzifx.zzt(bArrZza5, 0, bArrZza5.length));
        byte[] bArrZza6 = zzhnq.zza(zzhziVar.zzl().zzb(zzhhgVar));
        zzhwjVarZzk.zzh(zzifx.zzt(bArrZza6, 0, bArrZza6.length));
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey", ((zzhwk) zzhwjVarZzk.zzbu()).zzaM(), zzhgv.zzc, zzh(zzhziVar.zzd().zze()), zzhziVar.zze().zzb());
    }

    public static zzhzg zzd(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey")) {
            zg0.p("Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
            return null;
        }
        try {
            zzhwg zzhwgVarZzd = zzhwg.zzd(zzhgzVar.zzd(), zzigm.zzb());
            zzhzd zzhzdVarZzb = zzhzg.zzb();
            zzhzdVarZzb.zzd((zzhze) zzh.zzc(zzhwgVarZzd.zza().zza()));
            zzhzdVarZzb.zzb(new BigInteger(1, zzhwgVarZzd.zzc().zzA()));
            zzhzdVarZzb.zza(zzhwgVarZzd.zzb());
            zzhzdVarZzb.zzc(zzi(zzhgzVar.zzb()));
            return zzhzdVarZzb.zze();
        } catch (zzihu e) {
            x7c.t("Parsing RsaSsaPkcs1Parameters failed: ", e);
            return null;
        }
    }

    public static zzhzk zze(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey")) {
            zg0.p("Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parsePublicKey: ".concat(String.valueOf(zzhgxVar.zzb())));
            return null;
        }
        try {
            zzhwm zzhwmVarZze = zzhwm.zze(zzhgxVar.zzc(), zzigm.zzb());
            if (zzhwmVarZze.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            BigInteger bigInteger = new BigInteger(1, zzhwmVarZze.zzc().zzA());
            int iBitLength = bigInteger.bitLength();
            zzhzd zzhzdVarZzb = zzhzg.zzb();
            zzhzdVarZzb.zzd((zzhze) zzh.zzc(zzhwmVarZze.zzb().zza()));
            zzhzdVarZzb.zzb(new BigInteger(1, zzhwmVarZze.zzd().zzA()));
            zzhzdVarZzb.zza(iBitLength);
            zzhzdVarZzb.zzc(zzi(zzhgxVar.zze()));
            zzhzg zzhzgVarZze = zzhzdVarZzb.zze();
            zzhzj zzhzjVarZzc = zzhzk.zzc();
            zzhzjVarZzc.zza(zzhzgVarZze);
            zzhzjVarZzc.zzb(bigInteger);
            zzhzjVarZzc.zzc(zzhgxVar.zzf());
            return zzhzjVarZzc.zzd();
        } catch (zzihu | IllegalArgumentException unused) {
            j2b.m("Parsing RsaSsaPkcs1PublicKey failed");
            return null;
        }
    }

    public static zzhzi zzf(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey")) {
            zg0.p("Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parsePrivateKey: ".concat(String.valueOf(zzhgxVar.zzb())));
            return null;
        }
        try {
            zzhwk zzhwkVarZzj = zzhwk.zzj(zzhgxVar.zzc(), zzigm.zzb());
            if (zzhwkVarZzj.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzhwm zzhwmVarZzb = zzhwkVarZzj.zzb();
            if (zzhwmVarZzb.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            BigInteger bigInteger = new BigInteger(1, zzhwmVarZzb.zzc().zzA());
            int iBitLength = bigInteger.bitLength();
            BigInteger bigInteger2 = new BigInteger(1, zzhwmVarZzb.zzd().zzA());
            zzhzd zzhzdVarZzb = zzhzg.zzb();
            zzhzdVarZzb.zzd((zzhze) zzh.zzc(zzhwmVarZzb.zzb().zza()));
            zzhzdVarZzb.zzb(bigInteger2);
            zzhzdVarZzb.zza(iBitLength);
            zzhzdVarZzb.zzc(zzi(zzhgxVar.zze()));
            zzhzg zzhzgVarZze = zzhzdVarZzb.zze();
            zzhzj zzhzjVarZzc = zzhzk.zzc();
            zzhzjVarZzc.zza(zzhzgVarZze);
            zzhzjVarZzc.zzb(bigInteger);
            zzhzjVarZzc.zzc(zzhgxVar.zzf());
            zzhzk zzhzkVarZzd = zzhzjVarZzc.zzd();
            zzhzh zzhzhVarZzc = zzhzi.zzc();
            zzhzhVarZzc.zza(zzhzkVarZzd);
            zzhzhVarZzc.zzb(zzl(zzhwkVarZzj.zzd(), zzhhgVar), zzl(zzhwkVarZzj.zze(), zzhhgVar));
            zzhzhVarZzc.zzc(zzl(zzhwkVarZzj.zzc(), zzhhgVar));
            zzhzhVarZzc.zzd(zzl(zzhwkVarZzj.zzg(), zzhhgVar), zzl(zzhwkVarZzj.zzh(), zzhhgVar));
            zzhzhVarZzc.zze(zzl(zzhwkVarZzj.zzi(), zzhhgVar));
            return zzhzhVarZzc.zzf();
        } catch (zzihu | IllegalArgumentException unused) {
            j2b.m("Parsing RsaSsaPkcs1PrivateKey failed");
            return null;
        }
    }

    public static void zzg(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zzb);
        zzhpnVar.zze(zzc);
        zzhpnVar.zzb(zzd);
        zzhpnVar.zzc(zze);
        zzhpnVar.zzb(zzf);
        zzhpnVar.zzc(zzg);
    }

    private static zzhgw zzh(zzhzf zzhzfVar) throws GeneralSecurityException {
        if (zzhzfVar.equals(zzhzf.zzd)) {
            return zzhgw.zzd;
        }
        if (zzhzfVar == zzhzf.zza) {
            return zzhgw.zzb;
        }
        if (zzhzfVar == zzhzf.zzb) {
            return zzhgw.zze;
        }
        if (zzhzfVar == zzhzf.zzc) {
            return zzhgw.zzc;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zzhzfVar)));
    }

    private static zzhzf zzi(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzd) {
            return zzhzf.zzd;
        }
        if (zzhgwVar == zzhgw.zzb) {
            return zzhzf.zza;
        }
        if (zzhgwVar == zzhgw.zze) {
            return zzhzf.zzb;
        }
        if (zzhgwVar == zzhgw.zzc) {
            return zzhzf.zzc;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
    }

    private static zzhwi zzj(zzhzg zzhzgVar) throws GeneralSecurityException {
        zzhwh zzhwhVarZzb = zzhwi.zzb();
        zzhwhVarZzb.zza((zzhuy) zzh.zzb(zzhzgVar.zzf()));
        return (zzhwi) zzhwhVarZzb.zzbu();
    }

    private static zzhwm zzk(zzhzk zzhzkVar) throws GeneralSecurityException {
        zzhwl zzhwlVarZzg = zzhwm.zzg();
        zzhwlVarZzg.zza(zzj(zzhzkVar.zzf()));
        byte[] bArrZza = zzhnq.zza(zzhzkVar.zzd());
        zzifx zzifxVar = zzifx.zza;
        zzhwlVarZzg.zzb(zzifx.zzt(bArrZza, 0, bArrZza.length));
        byte[] bArrZza2 = zzhnq.zza(zzhzkVar.zzf().zzd());
        zzhwlVarZzg.zzc(zzifx.zzt(bArrZza2, 0, bArrZza2.length));
        return (zzhwm) zzhwlVarZzg.zzbu();
    }

    private static zzidy zzl(zzifx zzifxVar, zzhhg zzhhgVar) {
        return zzidy.zza(new BigInteger(1, zzifxVar.zzA()), zzhhgVar);
    }
}
