package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.jl5;
import defpackage.x7c;
import defpackage.zg0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhsn {
    public static final /* synthetic */ int zza = 0;
    private static final zzhoe zzb;
    private static final zzhpu zzc;
    private static final zzhpr zzd;
    private static final zzhoq zze;
    private static final zzhon zzf;

    static {
        zzhod zzhodVarZza = zzhoe.zza();
        zzhodVarZza.zza(zzhuy.SHA1, zzhrk.zza);
        zzhodVarZza.zza(zzhuy.SHA224, zzhrk.zzb);
        zzhodVarZza.zza(zzhuy.SHA256, zzhrk.zzc);
        zzhodVarZza.zza(zzhuy.SHA384, zzhrk.zzd);
        zzhodVarZza.zza(zzhuy.SHA512, zzhrk.zze);
        zzb = zzhodVarZza.zzb();
        zzc = zzhpu.zzc(zzhsm.zza, zzhrm.class);
        zzd = zzhpr.zzc(zzhsj.zza, "type.googleapis.com/google.crypto.tink.HmacKey");
        zze = zzhoq.zzc(zzhsk.zza, zzhrd.class);
        zzf = zzhon.zzc(zzhsl.zza, "type.googleapis.com/google.crypto.tink.HmacKey");
    }

    public static zzhgz zza(zzhrm zzhrmVar) throws GeneralSecurityException {
        zzhgw zzhgwVarZzf = zzf(zzhrmVar.zzf());
        zzhvb zzhvbVarZze = zzhvc.zze();
        zzhvbVarZze.zza(zzh(zzhrmVar));
        zzhvbVarZze.zzb(zzhrmVar.zzc());
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.HmacKey", zzhgwVarZzf, ((zzhvc) zzhvbVarZze.zzbu()).zzaM());
    }

    public static zzhgx zzb(zzhrd zzhrdVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        zzhuz zzhuzVarZze = zzhva.zze();
        zzhuzVarZze.zza(zzh(zzhrdVar.zzf()));
        byte[] bArrZzc = zzhrdVar.zzd().zzc(zzhhgVar);
        zzhuzVarZze.zzb(zzifx.zzt(bArrZzc, 0, bArrZzc.length));
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.HmacKey", ((zzhva) zzhuzVarZze.zzbu()).zzaM(), zzhgv.zzb, zzf(zzhrdVar.zzf().zzf()), zzhrdVar.zzb());
    }

    public static zzhrm zzc(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            zg0.p("Wrong type URL in call to HmacProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
            return null;
        }
        try {
            zzhvc zzhvcVarZzd = zzhvc.zzd(zzhgzVar.zzd(), zzigm.zzb());
            if (zzhvcVarZzd.zzc() != 0) {
                int iZzc = zzhvcVarZzd.zzc();
                throw new GeneralSecurityException(jl5.j(new StringBuilder(String.valueOf(iZzc).length() + 47), "Parsing HmacParameters failed: unknown Version ", iZzc));
            }
            zzhrj zzhrjVarZzb = zzhrm.zzb();
            zzhrjVarZzb.zza(zzhvcVarZzd.zzb());
            zzhrjVarZzb.zzb(zzhvcVarZzd.zza().zzb());
            zzhrjVarZzb.zzd((zzhrk) zzb.zzc(zzhvcVarZzd.zza().zza()));
            zzhrjVarZzb.zzc(zzg(zzhgzVar.zzb()));
            return zzhrjVarZzb.zze();
        } catch (zzihu e) {
            x7c.t("Parsing HmacParameters failed: ", e);
            return null;
        }
    }

    public static zzhrd zzd(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            zg0.p("Wrong type URL in call to HmacProtoSerialization.parseKey");
            return null;
        }
        try {
            zzhva zzhvaVarZzd = zzhva.zzd(zzhgxVar.zzc(), zzigm.zzb());
            if (zzhvaVarZzd.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzhrj zzhrjVarZzb = zzhrm.zzb();
            zzhrjVarZzb.zza(zzhvaVarZzd.zzc().zzb());
            zzhrjVarZzb.zzb(zzhvaVarZzd.zzb().zzb());
            zzhrjVarZzb.zzd((zzhrk) zzb.zzc(zzhvaVarZzd.zzb().zza()));
            zzhrjVarZzb.zzc(zzg(zzhgxVar.zze()));
            zzhrm zzhrmVarZze = zzhrjVarZzb.zze();
            zzhrc zzhrcVarZzc = zzhrd.zzc();
            zzhrcVarZzc.zza(zzhrmVarZze);
            zzhrcVarZzc.zzb(zzidz.zza(zzhvaVarZzd.zzc().zzA(), zzhhgVar));
            zzhrcVarZzc.zzc(zzhgxVar.zzf());
            return zzhrcVarZzc.zzd();
        } catch (zzihu | IllegalArgumentException unused) {
            j2b.m("Parsing HmacKey failed");
            return null;
        }
    }

    public static void zze(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zzc);
        zzhpnVar.zze(zzd);
        zzhpnVar.zzb(zze);
        zzhpnVar.zzc(zzf);
    }

    private static zzhgw zzf(zzhrl zzhrlVar) throws GeneralSecurityException {
        if (zzhrlVar == zzhrl.zzd) {
            return zzhgw.zzd;
        }
        if (zzhrlVar == zzhrl.zza) {
            return zzhgw.zzb;
        }
        if (zzhrlVar == zzhrl.zzc) {
            return zzhgw.zzc;
        }
        if (zzhrlVar == zzhrl.zzb) {
            return zzhgw.zze;
        }
        throw new GeneralSecurityException("unknown variant: ".concat(String.valueOf(zzhrlVar)));
    }

    private static zzhrl zzg(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzd) {
            return zzhrl.zzd;
        }
        if (zzhgwVar == zzhgw.zzb) {
            return zzhrl.zza;
        }
        if (zzhgwVar == zzhgw.zzc) {
            return zzhrl.zzc;
        }
        if (zzhgwVar == zzhgw.zze) {
            return zzhrl.zzb;
        }
        throw new GeneralSecurityException("unknown OutputPrefixType: ".concat(zzhgwVar.toString()));
    }

    private static zzhve zzh(zzhrm zzhrmVar) throws GeneralSecurityException {
        zzhvd zzhvdVarZzc = zzhve.zzc();
        zzhvdVarZzc.zzb(zzhrmVar.zzd());
        zzhvdVarZzc.zza((zzhuy) zzb.zzb(zzhrmVar.zzg()));
        return (zzhve) zzhvdVarZzc.zzbu();
    }
}
