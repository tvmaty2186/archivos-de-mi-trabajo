package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.x7c;
import defpackage.zg0;
import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzibs {
    public static final /* synthetic */ int zza = 0;
    private static final zzhpu zzb = zzhpu.zzc(zzibr.zza, zzhzs.class);
    private static final zzhpr zzc = zzhpr.zzc(zzibm.zza, "type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey");
    private static final zzhoq zzd = zzhoq.zzc(zzibn.zza, zzhzw.class);
    private static final zzhon zze = zzhon.zzc(zzibo.zza, "type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey");
    private static final zzhoq zzf = zzhoq.zzc(zzibp.zza, zzhzu.class);
    private static final zzhon zzg = zzhon.zzc(zzibq.zza, "type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey");
    private static final zzhoe zzh;

    static {
        zzhod zzhodVarZza = zzhoe.zza();
        zzhodVarZza.zza(zzhuy.SHA256, zzhzq.zza);
        zzhodVarZza.zza(zzhuy.SHA384, zzhzq.zzb);
        zzhodVarZza.zza(zzhuy.SHA512, zzhzq.zzc);
        zzh = zzhodVarZza.zzb();
    }

    public static zzhgz zza(zzhzs zzhzsVar) throws GeneralSecurityException {
        zzhgw zzhgwVarZzh = zzh(zzhzsVar.zze());
        zzhwn zzhwnVarZze = zzhwo.zze();
        zzhwnVarZze.zza(zzj(zzhzsVar));
        zzhwnVarZze.zzb(zzhzsVar.zzc());
        byte[] bArrZza = zzhnq.zza(zzhzsVar.zzd());
        zzifx zzifxVar = zzifx.zza;
        zzhwnVarZze.zzc(zzifx.zzt(bArrZza, 0, bArrZza.length));
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey", zzhgwVarZzh, ((zzhwo) zzhwnVarZze.zzbu()).zzaM());
    }

    public static zzhgx zzb(zzhzw zzhzwVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey", zzk(zzhzwVar).zzaM(), zzhgv.zzd, zzh(zzhzwVar.zzf().zze()), zzhzwVar.zzb());
    }

    public static zzhgx zzc(zzhzu zzhzuVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        zzhwr zzhwrVarZzk = zzhws.zzk();
        zzhwrVarZzk.zza(0);
        zzhwrVarZzk.zzb(zzk(zzhzuVar.zze()));
        byte[] bArrZza = zzhnq.zza(zzhzuVar.zzi().zzb(zzhhgVar));
        zzifx zzifxVar = zzifx.zza;
        zzhwrVarZzk.zzc(zzifx.zzt(bArrZza, 0, bArrZza.length));
        byte[] bArrZza2 = zzhnq.zza(zzhzuVar.zzf().zzb(zzhhgVar));
        zzhwrVarZzk.zzd(zzifx.zzt(bArrZza2, 0, bArrZza2.length));
        byte[] bArrZza3 = zzhnq.zza(zzhzuVar.zzh().zzb(zzhhgVar));
        zzhwrVarZzk.zze(zzifx.zzt(bArrZza3, 0, bArrZza3.length));
        byte[] bArrZza4 = zzhnq.zza(zzhzuVar.zzj().zzb(zzhhgVar));
        zzhwrVarZzk.zzf(zzifx.zzt(bArrZza4, 0, bArrZza4.length));
        byte[] bArrZza5 = zzhnq.zza(zzhzuVar.zzk().zzb(zzhhgVar));
        zzhwrVarZzk.zzg(zzifx.zzt(bArrZza5, 0, bArrZza5.length));
        byte[] bArrZza6 = zzhnq.zza(zzhzuVar.zzl().zzb(zzhhgVar));
        zzhwrVarZzk.zzh(zzifx.zzt(bArrZza6, 0, bArrZza6.length));
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey", ((zzhws) zzhwrVarZzk.zzbu()).zzaM(), zzhgv.zzc, zzh(zzhzuVar.zzd().zze()), zzhzuVar.zze().zzb());
    }

    public static zzhzs zzd(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey")) {
            zg0.p("Wrong type URL in call to RsaSsaPssProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
            return null;
        }
        try {
            zzhwo zzhwoVarZzd = zzhwo.zzd(zzhgzVar.zzd(), zzigm.zzb());
            zzhzp zzhzpVarZzb = zzhzs.zzb();
            zzhoe zzhoeVar = zzh;
            zzhzpVarZzb.zzd((zzhzq) zzhoeVar.zzc(zzhwoVarZzd.zza().zza()));
            zzhzpVarZzb.zze((zzhzq) zzhoeVar.zzc(zzhwoVarZzd.zza().zzb()));
            zzhzpVarZzb.zzb(new BigInteger(1, zzhwoVarZzd.zzc().zzA()));
            zzhzpVarZzb.zza(zzhwoVarZzd.zzb());
            zzhzpVarZzb.zzf(zzhwoVarZzd.zza().zzc());
            zzhzpVarZzb.zzc(zzi(zzhgzVar.zzb()));
            return zzhzpVarZzb.zzg();
        } catch (zzihu e) {
            x7c.t("Parsing RsaSsaPssParameters failed: ", e);
            return null;
        }
    }

    public static zzhzw zze(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey")) {
            zg0.p("Wrong type URL in call to RsaSsaPssProtoSerialization.parsePublicKey: ".concat(String.valueOf(zzhgxVar.zzb())));
            return null;
        }
        try {
            zzhwu zzhwuVarZze = zzhwu.zze(zzhgxVar.zzc(), zzigm.zzb());
            if (zzhwuVarZze.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            BigInteger bigInteger = new BigInteger(1, zzhwuVarZze.zzc().zzA());
            int iBitLength = bigInteger.bitLength();
            zzhzp zzhzpVarZzb = zzhzs.zzb();
            zzhoe zzhoeVar = zzh;
            zzhzpVarZzb.zzd((zzhzq) zzhoeVar.zzc(zzhwuVarZze.zzb().zza()));
            zzhzpVarZzb.zze((zzhzq) zzhoeVar.zzc(zzhwuVarZze.zzb().zzb()));
            zzhzpVarZzb.zzb(new BigInteger(1, zzhwuVarZze.zzd().zzA()));
            zzhzpVarZzb.zza(iBitLength);
            zzhzpVarZzb.zzf(zzhwuVarZze.zzb().zzc());
            zzhzpVarZzb.zzc(zzi(zzhgxVar.zze()));
            zzhzs zzhzsVarZzg = zzhzpVarZzb.zzg();
            zzhzv zzhzvVarZzc = zzhzw.zzc();
            zzhzvVarZzc.zza(zzhzsVarZzg);
            zzhzvVarZzc.zzb(bigInteger);
            zzhzvVarZzc.zzc(zzhgxVar.zzf());
            return zzhzvVarZzc.zzd();
        } catch (zzihu | IllegalArgumentException unused) {
            j2b.m("Parsing RsaSsaPssPublicKey failed");
            return null;
        }
    }

    public static zzhzu zzf(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey")) {
            zg0.p("Wrong type URL in call to RsaSsaPssProtoSerialization.parsePrivateKey: ".concat(String.valueOf(zzhgxVar.zzb())));
            return null;
        }
        try {
            zzhws zzhwsVarZzj = zzhws.zzj(zzhgxVar.zzc(), zzigm.zzb());
            if (zzhwsVarZzj.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzhwu zzhwuVarZzb = zzhwsVarZzj.zzb();
            if (zzhwuVarZzb.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            BigInteger bigInteger = new BigInteger(1, zzhwuVarZzb.zzc().zzA());
            int iBitLength = bigInteger.bitLength();
            BigInteger bigInteger2 = new BigInteger(1, zzhwuVarZzb.zzd().zzA());
            zzhzp zzhzpVarZzb = zzhzs.zzb();
            zzhoe zzhoeVar = zzh;
            zzhzpVarZzb.zzd((zzhzq) zzhoeVar.zzc(zzhwuVarZzb.zzb().zza()));
            zzhzpVarZzb.zze((zzhzq) zzhoeVar.zzc(zzhwuVarZzb.zzb().zzb()));
            zzhzpVarZzb.zzb(bigInteger2);
            zzhzpVarZzb.zza(iBitLength);
            zzhzpVarZzb.zzf(zzhwuVarZzb.zzb().zzc());
            zzhzpVarZzb.zzc(zzi(zzhgxVar.zze()));
            zzhzs zzhzsVarZzg = zzhzpVarZzb.zzg();
            zzhzv zzhzvVarZzc = zzhzw.zzc();
            zzhzvVarZzc.zza(zzhzsVarZzg);
            zzhzvVarZzc.zzb(bigInteger);
            zzhzvVarZzc.zzc(zzhgxVar.zzf());
            zzhzw zzhzwVarZzd = zzhzvVarZzc.zzd();
            zzhzt zzhztVarZzc = zzhzu.zzc();
            zzhztVarZzc.zza(zzhzwVarZzd);
            zzhztVarZzc.zzb(zzl(zzhwsVarZzj.zzd(), zzhhgVar), zzl(zzhwsVarZzj.zze(), zzhhgVar));
            zzhztVarZzc.zzc(zzl(zzhwsVarZzj.zzc(), zzhhgVar));
            zzhztVarZzc.zzd(zzl(zzhwsVarZzj.zzg(), zzhhgVar), zzl(zzhwsVarZzj.zzh(), zzhhgVar));
            zzhztVarZzc.zze(zzl(zzhwsVarZzj.zzi(), zzhhgVar));
            return zzhztVarZzc.zzf();
        } catch (zzihu | IllegalArgumentException unused) {
            j2b.m("Parsing RsaSsaPssPrivateKey failed");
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

    private static zzhgw zzh(zzhzr zzhzrVar) throws GeneralSecurityException {
        if (zzhzrVar.equals(zzhzr.zzd)) {
            return zzhgw.zzd;
        }
        if (zzhzrVar == zzhzr.zza) {
            return zzhgw.zzb;
        }
        if (zzhzrVar == zzhzr.zzb) {
            return zzhgw.zze;
        }
        if (zzhzrVar == zzhzr.zzc) {
            return zzhgw.zzc;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zzhzrVar)));
    }

    private static zzhzr zzi(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzd) {
            return zzhzr.zzd;
        }
        if (zzhgwVar == zzhgw.zzb) {
            return zzhzr.zza;
        }
        if (zzhgwVar == zzhgw.zze) {
            return zzhzr.zzb;
        }
        if (zzhgwVar == zzhgw.zzc) {
            return zzhzr.zzc;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
    }

    private static zzhwq zzj(zzhzs zzhzsVar) throws GeneralSecurityException {
        zzhwp zzhwpVarZzd = zzhwq.zzd();
        zzhoe zzhoeVar = zzh;
        zzhwpVarZzd.zza((zzhuy) zzhoeVar.zzb(zzhzsVar.zzf()));
        zzhwpVarZzd.zzb((zzhuy) zzhoeVar.zzb(zzhzsVar.zzg()));
        zzhwpVarZzd.zzc(zzhzsVar.zzh());
        return (zzhwq) zzhwpVarZzd.zzbu();
    }

    private static zzhwu zzk(zzhzw zzhzwVar) throws GeneralSecurityException {
        zzhwt zzhwtVarZzg = zzhwu.zzg();
        zzhwtVarZzg.zzb(zzj(zzhzwVar.zzf()));
        byte[] bArrZza = zzhnq.zza(zzhzwVar.zzd());
        zzifx zzifxVar = zzifx.zza;
        zzhwtVarZzg.zzc(zzifx.zzt(bArrZza, 0, bArrZza.length));
        byte[] bArrZza2 = zzhnq.zza(zzhzwVar.zzf().zzd());
        zzhwtVarZzg.zzd(zzifx.zzt(bArrZza2, 0, bArrZza2.length));
        zzhwtVarZzg.zza(0);
        return (zzhwu) zzhwtVarZzg.zzbu();
    }

    private static zzidy zzl(zzifx zzifxVar, zzhhg zzhhgVar) {
        return zzidy.zza(new BigInteger(1, zzifxVar.zzA()), zzhhgVar);
    }
}
