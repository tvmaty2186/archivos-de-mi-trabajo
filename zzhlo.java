package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.x7c;
import defpackage.zg0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhlo {
    private static final zzhpu zza = zzhpu.zzc(zzhln.zza, zzhik.class);
    private static final zzhpr zzb = zzhpr.zzc(zzhlk.zza, "type.googleapis.com/google.crypto.tink.AesEaxKey");
    private static final zzhoq zzc = zzhoq.zzc(zzhll.zza, zzhie.class);
    private static final zzhon zzd = zzhon.zzc(zzhlm.zza, "type.googleapis.com/google.crypto.tink.AesEaxKey");

    public static zzhgz zza(zzhik zzhikVar) throws GeneralSecurityException {
        zzhgw zzhgwVarZzf = zzf(zzhikVar.zze());
        zzhtu zzhtuVarZzd = zzhtv.zzd();
        zzhtuVarZzd.zza(zzh(zzhikVar));
        zzhtuVarZzd.zzb(zzhikVar.zzc());
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.AesEaxKey", zzhgwVarZzf, ((zzhtv) zzhtuVarZzd.zzbu()).zzaM());
    }

    public static zzhgx zzb(zzhie zzhieVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        zzhts zzhtsVarZze = zzhtt.zze();
        zzhtsVarZze.zza(zzh(zzhieVar.zzf()));
        byte[] bArrZzc = zzhieVar.zze().zzc(zzhhgVar);
        zzhtsVarZze.zzb(zzifx.zzt(bArrZzc, 0, bArrZzc.length));
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.AesEaxKey", ((zzhtt) zzhtsVarZze.zzbu()).zzaM(), zzhgv.zzb, zzf(zzhieVar.zzf().zze()), zzhieVar.zzb());
    }

    public static zzhik zzc(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            zg0.p("Wrong type URL in call to AesEaxProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
            return null;
        }
        try {
            zzhtv zzhtvVarZzc = zzhtv.zzc(zzhgzVar.zzd(), zzigm.zzb());
            zzhii zzhiiVarZzb = zzhik.zzb();
            zzhiiVarZzb.zza(zzhtvVarZzc.zzb());
            zzhiiVarZzb.zzb(zzhtvVarZzc.zza().zza());
            zzhiiVarZzb.zzc(16);
            zzhiiVarZzb.zzd(zzg(zzhgzVar.zzb()));
            return zzhiiVarZzb.zze();
        } catch (zzihu e) {
            x7c.t("Parsing AesEaxParameters failed: ", e);
            return null;
        }
    }

    public static zzhie zzd(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            zg0.p("Wrong type URL in call to AesEaxProtoSerialization.parseKey");
            return null;
        }
        try {
            zzhtt zzhttVarZzd = zzhtt.zzd(zzhgxVar.zzc(), zzigm.zzb());
            if (zzhttVarZzd.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzhii zzhiiVarZzb = zzhik.zzb();
            zzhiiVarZzb.zza(zzhttVarZzd.zzc().zzb());
            zzhiiVarZzb.zzb(zzhttVarZzd.zzb().zza());
            zzhiiVarZzb.zzc(16);
            zzhiiVarZzb.zzd(zzg(zzhgxVar.zze()));
            zzhik zzhikVarZze = zzhiiVarZzb.zze();
            zzhid zzhidVarZzd = zzhie.zzd();
            zzhidVarZzd.zza(zzhikVarZze);
            zzhidVarZzd.zzb(zzidz.zza(zzhttVarZzd.zzc().zzA(), zzhhgVar));
            zzhidVarZzd.zzc(zzhgxVar.zzf());
            return zzhidVarZzd.zzd();
        } catch (zzihu unused) {
            j2b.m("Parsing AesEaxKey failed");
            return null;
        }
    }

    public static void zze(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zza);
        zzhpnVar.zze(zzb);
        zzhpnVar.zzb(zzc);
        zzhpnVar.zzc(zzd);
    }

    private static zzhgw zzf(zzhij zzhijVar) throws GeneralSecurityException {
        if (zzhijVar.equals(zzhij.zza)) {
            return zzhgw.zzb;
        }
        if (zzhijVar == zzhij.zzb) {
            return zzhgw.zze;
        }
        if (zzhijVar == zzhij.zzc) {
            return zzhgw.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zzhijVar)));
    }

    private static zzhij zzg(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzb) {
            return zzhij.zza;
        }
        if (zzhgwVar == zzhgw.zze || zzhgwVar == zzhgw.zzc) {
            return zzhij.zzb;
        }
        if (zzhgwVar == zzhgw.zzd) {
            return zzhij.zzc;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
    }

    private static zzhtx zzh(zzhik zzhikVar) throws GeneralSecurityException {
        zzhtw zzhtwVarZzb = zzhtx.zzb();
        zzhtwVarZzb.zza(zzhikVar.zzd());
        return (zzhtx) zzhtwVarZzb.zzbu();
    }
}
