package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.jl5;
import defpackage.x7c;
import defpackage.zg0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhlj {
    private static final zzhpu zza = zzhpu.zzc(zzhli.zza, zzhic.class);
    private static final zzhpr zzb = zzhpr.zzc(zzhlf.zza, "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
    private static final zzhoq zzc = zzhoq.zzc(zzhlg.zza, zzhhu.class);
    private static final zzhon zzd = zzhon.zzc(zzhlh.zza, "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");

    public static zzhgz zza(zzhic zzhicVar) throws GeneralSecurityException {
        zzhgw zzhgwVarZzf = zzf(zzhicVar.zzg());
        zzhtk zzhtkVarZzd = zzhtl.zzd();
        zzhto zzhtoVarZzc = zzhtp.zzc();
        zzhtq zzhtqVarZzb = zzhtr.zzb();
        zzhtqVarZzb.zza(zzhicVar.zzf());
        zzhtoVarZzc.zza((zzhtr) zzhtqVarZzb.zzbu());
        zzhtoVarZzc.zzb(zzhicVar.zzc());
        zzhtkVarZzd.zza((zzhtp) zzhtoVarZzc.zzbu());
        zzhvb zzhvbVarZze = zzhvc.zze();
        zzhvbVarZze.zza(zzi(zzhicVar));
        zzhvbVarZze.zzb(zzhicVar.zzd());
        zzhtkVarZzd.zzb((zzhvc) zzhvbVarZze.zzbu());
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", zzhgwVarZzf, ((zzhtl) zzhtkVarZzd.zzbu()).zzaM());
    }

    public static zzhgx zzb(zzhhu zzhhuVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        zzhti zzhtiVarZze = zzhtj.zze();
        zzhtm zzhtmVarZzd = zzhtn.zzd();
        zzhtq zzhtqVarZzb = zzhtr.zzb();
        zzhtqVarZzb.zza(zzhhuVar.zzg().zzf());
        zzhtmVarZzd.zza((zzhtr) zzhtqVarZzb.zzbu());
        byte[] bArrZzc = zzhhuVar.zze().zzc(zzhhgVar);
        zzhtmVarZzd.zzb(zzifx.zzt(bArrZzc, 0, bArrZzc.length));
        zzhtiVarZze.zza((zzhtn) zzhtmVarZzd.zzbu());
        zzhuz zzhuzVarZze = zzhva.zze();
        zzhuzVarZze.zza(zzi(zzhhuVar.zzg()));
        byte[] bArrZzc2 = zzhhuVar.zzf().zzc(zzhhgVar);
        zzhuzVarZze.zzb(zzifx.zzt(bArrZzc2, 0, bArrZzc2.length));
        zzhtiVarZze.zzb((zzhva) zzhuzVarZze.zzbu());
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", ((zzhtj) zzhtiVarZze.zzbu()).zzaM(), zzhgv.zzb, zzf(zzhhuVar.zzg().zzg()), zzhhuVar.zzb());
    }

    public static zzhic zzc(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            zg0.p("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
            return null;
        }
        try {
            zzhtl zzhtlVarZzc = zzhtl.zzc(zzhgzVar.zzd(), zzigm.zzb());
            if (zzhtlVarZzc.zzb().zzc() != 0) {
                j2b.m("Only version 0 keys are accepted");
                return null;
            }
            zzhhz zzhhzVarZzb = zzhic.zzb();
            zzhhzVarZzb.zza(zzhtlVarZzc.zza().zzb());
            zzhhzVarZzb.zzb(zzhtlVarZzc.zzb().zzb());
            zzhhzVarZzb.zzc(zzhtlVarZzc.zza().zza().zza());
            zzhhzVarZzb.zzd(zzhtlVarZzc.zzb().zza().zzb());
            zzhhzVarZzb.zzf(zzh(zzhtlVarZzc.zzb().zza().zza()));
            zzhhzVarZzb.zze(zzg(zzhgzVar.zzb()));
            return zzhhzVarZzb.zzg();
        } catch (zzihu e) {
            x7c.t("Parsing AesCtrHmacAeadParameters failed: ", e);
            return null;
        }
    }

    public static zzhhu zzd(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            zg0.p("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
            return null;
        }
        try {
            zzhtj zzhtjVarZzd = zzhtj.zzd(zzhgxVar.zzc(), zzigm.zzb());
            if (zzhtjVarZzd.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (zzhtjVarZzd.zzb().zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys inner AES CTR keys are accepted");
            }
            if (zzhtjVarZzd.zzc().zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys inner HMAC keys are accepted");
            }
            zzhhz zzhhzVarZzb = zzhic.zzb();
            zzhhzVarZzb.zza(zzhtjVarZzd.zzb().zzc().zzb());
            zzhhzVarZzb.zzb(zzhtjVarZzd.zzc().zzc().zzb());
            zzhhzVarZzb.zzc(zzhtjVarZzd.zzb().zzb().zza());
            zzhhzVarZzb.zzd(zzhtjVarZzd.zzc().zzb().zzb());
            zzhhzVarZzb.zzf(zzh(zzhtjVarZzd.zzc().zzb().zza()));
            zzhhzVarZzb.zze(zzg(zzhgxVar.zze()));
            zzhic zzhicVarZzg = zzhhzVarZzb.zzg();
            zzhht zzhhtVarZzd = zzhhu.zzd();
            zzhhtVarZzd.zza(zzhicVarZzg);
            zzhhtVarZzd.zzb(zzidz.zza(zzhtjVarZzd.zzb().zzc().zzA(), zzhhgVar));
            zzhhtVarZzd.zzc(zzidz.zza(zzhtjVarZzd.zzc().zzc().zzA(), zzhhgVar));
            zzhhtVarZzd.zzd(zzhgxVar.zzf());
            return zzhhtVarZzd.zze();
        } catch (zzihu unused) {
            j2b.m("Parsing AesCtrHmacAeadKey failed");
            return null;
        }
    }

    public static void zze(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zza);
        zzhpnVar.zze(zzb);
        zzhpnVar.zzb(zzc);
        zzhpnVar.zzc(zzd);
    }

    private static zzhgw zzf(zzhib zzhibVar) throws GeneralSecurityException {
        if (zzhibVar.equals(zzhib.zza)) {
            return zzhgw.zzb;
        }
        if (zzhibVar == zzhib.zzb) {
            return zzhgw.zze;
        }
        if (zzhibVar == zzhib.zzc) {
            return zzhgw.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zzhibVar)));
    }

    private static zzhib zzg(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzb) {
            return zzhib.zza;
        }
        if (zzhgwVar == zzhgw.zze || zzhgwVar == zzhgw.zzc) {
            return zzhib.zzb;
        }
        if (zzhgwVar == zzhgw.zzd) {
            return zzhib.zzc;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
    }

    private static zzhia zzh(zzhuy zzhuyVar) throws GeneralSecurityException {
        int iOrdinal = zzhuyVar.ordinal();
        if (iOrdinal == 1) {
            return zzhia.zza;
        }
        if (iOrdinal == 2) {
            return zzhia.zzd;
        }
        if (iOrdinal == 3) {
            return zzhia.zzc;
        }
        if (iOrdinal == 4) {
            return zzhia.zze;
        }
        if (iOrdinal == 5) {
            return zzhia.zzb;
        }
        int iZza = zzhuyVar.zza();
        throw new GeneralSecurityException(jl5.j(new StringBuilder(String.valueOf(iZza).length() + 26), "Unable to parse HashType: ", iZza));
    }

    private static zzhve zzi(zzhic zzhicVar) throws GeneralSecurityException {
        zzhuy zzhuyVar;
        zzhvd zzhvdVarZzc = zzhve.zzc();
        zzhvdVarZzc.zzb(zzhicVar.zze());
        zzhia zzhiaVarZzh = zzhicVar.zzh();
        if (zzhiaVarZzh.equals(zzhia.zza)) {
            zzhuyVar = zzhuy.SHA1;
        } else if (zzhiaVarZzh == zzhia.zzb) {
            zzhuyVar = zzhuy.SHA224;
        } else if (zzhiaVarZzh == zzhia.zzc) {
            zzhuyVar = zzhuy.SHA256;
        } else if (zzhiaVarZzh == zzhia.zzd) {
            zzhuyVar = zzhuy.SHA384;
        } else {
            if (zzhiaVarZzh != zzhia.zze) {
                throw new GeneralSecurityException("Unable to serialize HashType ".concat(String.valueOf(zzhiaVarZzh)));
            }
            zzhuyVar = zzhuy.SHA512;
        }
        zzhvdVarZzc.zza(zzhuyVar);
        return (zzhve) zzhvdVarZzc.zzbu();
    }
}
