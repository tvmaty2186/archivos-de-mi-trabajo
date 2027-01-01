package com.google.android.gms.internal.ads;

import defpackage.x7c;
import defpackage.zg0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhjx {
    private static final zzhpu zza = zzhpu.zzc(zzhjw.zza, zzhjs.class);
    private static final zzhpr zzb = zzhpr.zzc(zzhjt.zza, "type.googleapis.com/google.crypto.tink.KmsAeadKey");
    private static final zzhoq zzc = zzhoq.zzc(zzhju.zza, zzhjq.class);
    private static final zzhon zzd = zzhon.zzc(zzhjv.zza, "type.googleapis.com/google.crypto.tink.KmsAeadKey");

    public static void zza(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zza);
        zzhpnVar.zze(zzb);
        zzhpnVar.zzb(zzc);
        zzhpnVar.zzc(zzd);
    }

    public static /* synthetic */ zzhgz zzb(zzhjs zzhjsVar) throws GeneralSecurityException {
        zzhgw zzhgwVarZzf = zzf(zzhjsVar.zzd());
        zzhvw zzhvwVarZzc = zzhvx.zzc();
        zzhvwVarZzc.zza(zzhjsVar.zzc());
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.KmsAeadKey", zzhgwVarZzf, ((zzhvx) zzhvwVarZzc.zzbu()).zzaM());
    }

    public static /* synthetic */ zzhjs zzc(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
            zg0.p("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
            return null;
        }
        try {
            return zzhjs.zzb(zzhvx.zzb(zzhgzVar.zzd(), zzigm.zzb()).zza(), zzg(zzhgzVar.zzb()));
        } catch (zzihu e) {
            x7c.t("Parsing KmsAeadKeyFormat failed: ", e);
            return null;
        }
    }

    public static /* synthetic */ zzhgx zzd(zzhjq zzhjqVar, zzhhg zzhhgVar) {
        zzhvu zzhvuVarZzd = zzhvv.zzd();
        zzhvw zzhvwVarZzc = zzhvx.zzc();
        zzhvwVarZzc.zza(zzhjqVar.zze().zzc());
        zzhvuVarZzd.zza((zzhvx) zzhvwVarZzc.zzbu());
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.KmsAeadKey", ((zzhvv) zzhvuVarZzd.zzbu()).zzaM(), zzhgv.zze, zzf(zzhjqVar.zze().zzd()), zzhjqVar.zzb());
    }

    public static /* synthetic */ zzhjq zze(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
            zg0.p("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseKey");
            return null;
        }
        try {
            zzhvv zzhvvVarZzc = zzhvv.zzc(zzhgxVar.zzc(), zzigm.zzb());
            if (zzhvvVarZzc.zza() == 0) {
                return zzhjq.zzd(zzhjs.zzb(zzhvvVarZzc.zzb().zza(), zzg(zzhgxVar.zze())), zzhgxVar.zzf());
            }
            String strValueOf = String.valueOf(zzhvvVarZzc);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 49);
            sb.append("KmsAeadKey are only accepted with version 0, got ");
            sb.append(strValueOf);
            throw new GeneralSecurityException(sb.toString());
        } catch (zzihu e) {
            x7c.t("Parsing KmsAeadKey failed: ", e);
            return null;
        }
    }

    private static zzhgw zzf(zzhjr zzhjrVar) throws GeneralSecurityException {
        if (zzhjrVar.equals(zzhjr.zza)) {
            return zzhgw.zzb;
        }
        if (zzhjrVar == zzhjr.zzb) {
            return zzhgw.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(zzhjrVar.toString()));
    }

    private static zzhjr zzg(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzb) {
            return zzhjr.zza;
        }
        if (zzhgwVar == zzhgw.zzd) {
            return zzhjr.zzb;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
    }
}
