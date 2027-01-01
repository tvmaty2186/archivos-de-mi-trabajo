package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.x7c;
import defpackage.zg0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhna {
    private static final zzhpu zza = zzhpu.zzc(zzhmz.zza, zzhkx.class);
    private static final zzhpr zzb = zzhpr.zzc(zzhmw.zza, "type.googleapis.com/google.crypto.tink.XAesGcmKey");
    private static final zzhoq zzc = zzhoq.zzc(zzhmx.zza, zzhks.class);
    private static final zzhon zzd = zzhon.zzc(zzhmy.zza, "type.googleapis.com/google.crypto.tink.XAesGcmKey");

    public static zzhgz zza(zzhkx zzhkxVar) throws GeneralSecurityException {
        zzhgw zzhgwVarZzf = zzf(zzhkxVar.zzc());
        zzhwx zzhwxVarZzd = zzhwy.zzd();
        zzhwz zzhwzVarZzb = zzhxa.zzb();
        zzhwzVarZzb.zza(zzhkxVar.zzd());
        zzhwxVarZzd.zza((zzhxa) zzhwzVarZzb.zzbu());
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.XAesGcmKey", zzhgwVarZzf, ((zzhwy) zzhwxVarZzd.zzbu()).zzaM());
    }

    public static zzhgx zzb(zzhks zzhksVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        zzhwv zzhwvVarZze = zzhww.zze();
        byte[] bArrZzc = zzhksVar.zze().zzc(zzhhgVar);
        zzhwvVarZze.zzb(zzifx.zzt(bArrZzc, 0, bArrZzc.length));
        zzhwz zzhwzVarZzb = zzhxa.zzb();
        zzhwzVarZzb.zza(zzhksVar.zzf().zzd());
        zzhwvVarZze.zza((zzhxa) zzhwzVarZzb.zzbu());
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.XAesGcmKey", ((zzhww) zzhwvVarZze.zzbu()).zzaM(), zzhgv.zzb, zzf(zzhksVar.zzf().zzc()), zzhksVar.zzb());
    }

    public static zzhkx zzc(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
            zg0.p("Wrong type URL in call to XAesGcmProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
            return null;
        }
        try {
            zzhwy zzhwyVarZzc = zzhwy.zzc(zzhgzVar.zzd(), zzigm.zzb());
            if (zzhwyVarZzc.zza() == 0) {
                return zzhkx.zzb(zzg(zzhgzVar.zzb()), zzhwyVarZzc.zzb().zza());
            }
            j2b.m("Only version 0 parameters are accepted");
            return null;
        } catch (zzihu e) {
            x7c.t("Parsing XAesGcmParameters failed: ", e);
            return null;
        }
    }

    public static zzhks zzd(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
            zg0.p("Wrong type URL in call to XAesGcmProtoSerialization.parseKey");
            return null;
        }
        try {
            zzhww zzhwwVarZzd = zzhww.zzd(zzhgxVar.zzc(), zzigm.zzb());
            if (zzhwwVarZzd.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (zzhwwVarZzd.zzc().zzb() == 32) {
                return zzhks.zzd(zzhkx.zzb(zzg(zzhgxVar.zze()), zzhwwVarZzd.zzb().zza()), zzidz.zza(zzhwwVarZzd.zzc().zzA(), zzhhgVar), zzhgxVar.zzf());
            }
            throw new GeneralSecurityException("Only 32 byte key size is accepted");
        } catch (zzihu unused) {
            j2b.m("Parsing XAesGcmKey failed");
            return null;
        }
    }

    public static void zze(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zza);
        zzhpnVar.zze(zzb);
        zzhpnVar.zzb(zzc);
        zzhpnVar.zzc(zzd);
    }

    private static zzhgw zzf(zzhkw zzhkwVar) throws GeneralSecurityException {
        if (zzhkwVar == zzhkw.zza) {
            return zzhgw.zzb;
        }
        if (zzhkwVar == zzhkw.zzb) {
            return zzhgw.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(zzhkwVar.toString()));
    }

    private static zzhkw zzg(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzb) {
            return zzhkw.zza;
        }
        if (zzhgwVar == zzhgw.zzd) {
            return zzhkw.zzb;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
    }
}
