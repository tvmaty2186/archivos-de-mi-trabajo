package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.x7c;
import defpackage.zg0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhse {
    private static final zzhpu zza = zzhpu.zzc(zzhsd.zza, zzhqz.class);
    private static final zzhpr zzb = zzhpr.zzc(zzhsa.zza, "type.googleapis.com/google.crypto.tink.AesCmacKey");
    private static final zzhoq zzc = zzhoq.zzc(zzhsb.zza, zzhqs.class);
    private static final zzhon zzd = zzhon.zzc(zzhsc.zza, "type.googleapis.com/google.crypto.tink.AesCmacKey");

    public static zzhgz zza(zzhqz zzhqzVar) throws GeneralSecurityException {
        zzhgw zzhgwVarZzf = zzf(zzhqzVar.zzf());
        zzhte zzhteVarZzd = zzhtf.zzd();
        zzhteVarZzd.zzb(zzh(zzhqzVar));
        zzhteVarZzd.zza(zzhqzVar.zzc());
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.AesCmacKey", zzhgwVarZzf, ((zzhtf) zzhteVarZzd.zzbu()).zzaM());
    }

    public static zzhgx zzb(zzhqs zzhqsVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        zzhtc zzhtcVarZze = zzhtd.zze();
        zzhtcVarZze.zzb(zzh(zzhqsVar.zzf()));
        byte[] bArrZzc = zzhqsVar.zzd().zzc(zzhhgVar);
        zzhtcVarZze.zza(zzifx.zzt(bArrZzc, 0, bArrZzc.length));
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.AesCmacKey", ((zzhtd) zzhtcVarZze.zzbu()).zzaM(), zzhgv.zzb, zzf(zzhqsVar.zzf().zzf()), zzhqsVar.zzb());
    }

    public static zzhqz zzc(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            zg0.p("Wrong type URL in call to AesCmacProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
            return null;
        }
        try {
            zzhtf zzhtfVarZzc = zzhtf.zzc(zzhgzVar.zzd(), zzigm.zzb());
            zzhqx zzhqxVarZzb = zzhqz.zzb();
            zzhqxVarZzb.zza(zzhtfVarZzc.zza());
            zzhqxVarZzb.zzb(zzhtfVarZzc.zzb().zza());
            zzhqxVarZzb.zzc(zzg(zzhgzVar.zzb()));
            return zzhqxVarZzb.zzd();
        } catch (zzihu e) {
            x7c.t("Parsing AesCmacParameters failed: ", e);
            return null;
        }
    }

    public static zzhqs zzd(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            zg0.p("Wrong type URL in call to AesCmacProtoSerialization.parseKey");
            return null;
        }
        try {
            zzhtd zzhtdVarZzd = zzhtd.zzd(zzhgxVar.zzc(), zzigm.zzb());
            if (zzhtdVarZzd.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzhqx zzhqxVarZzb = zzhqz.zzb();
            zzhqxVarZzb.zza(zzhtdVarZzd.zzb().zzb());
            zzhqxVarZzb.zzb(zzhtdVarZzd.zzc().zza());
            zzhqxVarZzb.zzc(zzg(zzhgxVar.zze()));
            zzhqz zzhqzVarZzd = zzhqxVarZzb.zzd();
            zzhqr zzhqrVarZzc = zzhqs.zzc();
            zzhqrVarZzc.zza(zzhqzVarZzd);
            zzhqrVarZzc.zzb(zzidz.zza(zzhtdVarZzd.zzb().zzA(), zzhhgVar));
            zzhqrVarZzc.zzc(zzhgxVar.zzf());
            return zzhqrVarZzc.zzd();
        } catch (zzihu | IllegalArgumentException unused) {
            j2b.m("Parsing AesCmacKey failed");
            return null;
        }
    }

    public static void zze(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zza);
        zzhpnVar.zze(zzb);
        zzhpnVar.zzb(zzc);
        zzhpnVar.zzc(zzd);
    }

    private static zzhgw zzf(zzhqy zzhqyVar) throws GeneralSecurityException {
        if (zzhqyVar.equals(zzhqy.zza)) {
            return zzhgw.zzb;
        }
        if (zzhqyVar == zzhqy.zzb) {
            return zzhgw.zze;
        }
        if (zzhqyVar == zzhqy.zzd) {
            return zzhgw.zzd;
        }
        if (zzhqyVar == zzhqy.zzc) {
            return zzhgw.zzc;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zzhqyVar)));
    }

    private static zzhqy zzg(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzb) {
            return zzhqy.zza;
        }
        if (zzhgwVar == zzhgw.zze) {
            return zzhqy.zzb;
        }
        if (zzhgwVar == zzhgw.zzc) {
            return zzhqy.zzc;
        }
        if (zzhgwVar == zzhgw.zzd) {
            return zzhqy.zzd;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
    }

    private static zzhth zzh(zzhqz zzhqzVar) {
        zzhtg zzhtgVarZzb = zzhth.zzb();
        zzhtgVarZzb.zza(zzhqzVar.zzd());
        return (zzhth) zzhtgVarZzb.zzbu();
    }
}
