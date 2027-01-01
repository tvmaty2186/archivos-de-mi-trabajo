package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.x7c;
import defpackage.zg0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhmc {
    private static final zzhpu zza = zzhpu.zzc(zzhmb.zza, zzhjc.class);
    private static final zzhpr zzb = zzhpr.zzc(zzhly.zza, "type.googleapis.com/google.crypto.tink.AesGcmSivKey");
    private static final zzhoq zzc = zzhoq.zzc(zzhlz.zza, zzhiv.class);
    private static final zzhon zzd = zzhon.zzc(zzhma.zza, "type.googleapis.com/google.crypto.tink.AesGcmSivKey");

    public static zzhgz zza(zzhjc zzhjcVar) throws GeneralSecurityException {
        zzhgw zzhgwVarZzf = zzf(zzhjcVar.zzd());
        zzhue zzhueVarZzd = zzhuf.zzd();
        zzhueVarZzd.zza(zzhjcVar.zzc());
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.AesGcmSivKey", zzhgwVarZzf, ((zzhuf) zzhueVarZzd.zzbu()).zzaM());
    }

    public static zzhgx zzb(zzhiv zzhivVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        zzhuc zzhucVarZzd = zzhud.zzd();
        byte[] bArrZzc = zzhivVar.zze().zzc(zzhhgVar);
        zzhucVarZzd.zza(zzifx.zzt(bArrZzc, 0, bArrZzc.length));
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.AesGcmSivKey", ((zzhud) zzhucVarZzd.zzbu()).zzaM(), zzhgv.zzb, zzf(zzhivVar.zzf().zzd()), zzhivVar.zzb());
    }

    public static zzhjc zzc(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            zg0.p("Wrong type URL in call to AesGcmSivProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
            return null;
        }
        try {
            zzhuf zzhufVarZzc = zzhuf.zzc(zzhgzVar.zzd(), zzigm.zzb());
            if (zzhufVarZzc.zzb() != 0) {
                j2b.m("Only version 0 parameters are accepted");
                return null;
            }
            zzhja zzhjaVarZzb = zzhjc.zzb();
            zzhjaVarZzb.zza(zzhufVarZzc.zza());
            zzhjaVarZzb.zzb(zzg(zzhgzVar.zzb()));
            return zzhjaVarZzb.zzc();
        } catch (zzihu e) {
            x7c.t("Parsing AesGcmSivParameters failed: ", e);
            return null;
        }
    }

    public static zzhiv zzd(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            zg0.p("Wrong type URL in call to AesGcmSivProtoSerialization.parseKey");
            return null;
        }
        try {
            zzhud zzhudVarZzc = zzhud.zzc(zzhgxVar.zzc(), zzigm.zzb());
            if (zzhudVarZzc.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzhja zzhjaVarZzb = zzhjc.zzb();
            zzhjaVarZzb.zza(zzhudVarZzc.zzb().zzb());
            zzhjaVarZzb.zzb(zzg(zzhgxVar.zze()));
            zzhjc zzhjcVarZzc = zzhjaVarZzb.zzc();
            zzhiu zzhiuVarZzd = zzhiv.zzd();
            zzhiuVarZzd.zza(zzhjcVarZzc);
            zzhiuVarZzd.zzb(zzidz.zza(zzhudVarZzc.zzb().zzA(), zzhhgVar));
            zzhiuVarZzd.zzc(zzhgxVar.zzf());
            return zzhiuVarZzd.zzd();
        } catch (zzihu unused) {
            j2b.m("Parsing AesGcmSivKey failed");
            return null;
        }
    }

    public static void zze(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zza);
        zzhpnVar.zze(zzb);
        zzhpnVar.zzb(zzc);
        zzhpnVar.zzc(zzd);
    }

    private static zzhgw zzf(zzhjb zzhjbVar) throws GeneralSecurityException {
        if (zzhjbVar.equals(zzhjb.zza)) {
            return zzhgw.zzb;
        }
        if (zzhjbVar == zzhjb.zzb) {
            return zzhgw.zze;
        }
        if (zzhjbVar == zzhjb.zzc) {
            return zzhgw.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zzhjbVar)));
    }

    private static zzhjb zzg(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzb) {
            return zzhjb.zza;
        }
        if (zzhgwVar == zzhgw.zze || zzhgwVar == zzhgw.zzc) {
            return zzhjb.zzb;
        }
        if (zzhgwVar == zzhgw.zzd) {
            return zzhjb.zzc;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
    }
}
