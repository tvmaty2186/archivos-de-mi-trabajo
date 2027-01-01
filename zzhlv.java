package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.x7c;
import defpackage.zg0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhlv {
    private static final zzhpu zza = zzhpu.zzc(zzhlu.zza, zzhit.class);
    private static final zzhpr zzb = zzhpr.zzc(zzhlr.zza, "type.googleapis.com/google.crypto.tink.AesGcmKey");
    private static final zzhoq zzc = zzhoq.zzc(zzhls.zza, zzhim.class);
    private static final zzhon zzd = zzhon.zzc(zzhlt.zza, "type.googleapis.com/google.crypto.tink.AesGcmKey");

    public static zzhgz zza(zzhit zzhitVar) throws GeneralSecurityException {
        zzhgw zzhgwVarZzf = zzf(zzhitVar.zzd());
        zzhua zzhuaVarZzd = zzhub.zzd();
        zzhuaVarZzd.zza(zzhitVar.zzc());
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.AesGcmKey", zzhgwVarZzf, ((zzhub) zzhuaVarZzd.zzbu()).zzaM());
    }

    public static zzhgx zzb(zzhim zzhimVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        zzhty zzhtyVarZzd = zzhtz.zzd();
        byte[] bArrZzc = zzhimVar.zze().zzc(zzhhgVar);
        zzhtyVarZzd.zza(zzifx.zzt(bArrZzc, 0, bArrZzc.length));
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.AesGcmKey", ((zzhtz) zzhtyVarZzd.zzbu()).zzaM(), zzhgv.zzb, zzf(zzhimVar.zzf().zzd()), zzhimVar.zzb());
    }

    public static zzhit zzc(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            zg0.p("Wrong type URL in call to AesGcmProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
            return null;
        }
        try {
            zzhub zzhubVarZzc = zzhub.zzc(zzhgzVar.zzd(), zzigm.zzb());
            if (zzhubVarZzc.zzb() != 0) {
                j2b.m("Only version 0 parameters are accepted");
                return null;
            }
            zzhir zzhirVarZzb = zzhit.zzb();
            zzhirVarZzb.zza(zzhubVarZzc.zza());
            zzhirVarZzb.zzb(12);
            zzhirVarZzb.zzc(16);
            zzhirVarZzb.zzd(zzg(zzhgzVar.zzb()));
            return zzhirVarZzb.zze();
        } catch (zzihu e) {
            x7c.t("Parsing AesGcmParameters failed: ", e);
            return null;
        }
    }

    public static zzhim zzd(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            zg0.p("Wrong type URL in call to AesGcmProtoSerialization.parseKey");
            return null;
        }
        try {
            zzhtz zzhtzVarZzc = zzhtz.zzc(zzhgxVar.zzc(), zzigm.zzb());
            if (zzhtzVarZzc.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzhir zzhirVarZzb = zzhit.zzb();
            zzhirVarZzb.zza(zzhtzVarZzc.zzb().zzb());
            zzhirVarZzb.zzb(12);
            zzhirVarZzb.zzc(16);
            zzhirVarZzb.zzd(zzg(zzhgxVar.zze()));
            zzhit zzhitVarZze = zzhirVarZzb.zze();
            zzhil zzhilVarZzd = zzhim.zzd();
            zzhilVarZzd.zza(zzhitVarZze);
            zzhilVarZzd.zzb(zzidz.zza(zzhtzVarZzc.zzb().zzA(), zzhhgVar));
            zzhilVarZzd.zzc(zzhgxVar.zzf());
            return zzhilVarZzd.zzd();
        } catch (zzihu unused) {
            j2b.m("Parsing AesGcmKey failed");
            return null;
        }
    }

    public static void zze(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zza);
        zzhpnVar.zze(zzb);
        zzhpnVar.zzb(zzc);
        zzhpnVar.zzc(zzd);
    }

    private static zzhgw zzf(zzhis zzhisVar) throws GeneralSecurityException {
        if (zzhisVar.equals(zzhis.zza)) {
            return zzhgw.zzb;
        }
        if (zzhisVar == zzhis.zzb) {
            return zzhgw.zze;
        }
        if (zzhisVar == zzhis.zzc) {
            return zzhgw.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zzhisVar)));
    }

    private static zzhis zzg(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzb) {
            return zzhis.zza;
        }
        if (zzhgwVar == zzhgw.zze || zzhgwVar == zzhgw.zzc) {
            return zzhis.zzb;
        }
        if (zzhgwVar == zzhgw.zzd) {
            return zzhis.zzc;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
    }
}
