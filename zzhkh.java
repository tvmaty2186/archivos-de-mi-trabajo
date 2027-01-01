package com.google.android.gms.internal.ads;

import defpackage.x7c;
import defpackage.zg0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhkh {
    private static final zzhpu zza = zzhpu.zzc(zzhkg.zza, zzhkc.class);
    private static final zzhpr zzb = zzhpr.zzc(zzhkd.zza, "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
    private static final zzhoq zzc = zzhoq.zzc(zzhke.zza, zzhjy.class);
    private static final zzhon zzd = zzhon.zzc(zzhkf.zza, "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");

    public static void zza(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zza);
        zzhpnVar.zze(zzb);
        zzhpnVar.zzb(zzc);
        zzhpnVar.zzc(zzd);
    }

    public static /* synthetic */ zzhkc zzc(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
            zg0.p("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
            return null;
        }
        try {
            return zzh(zzhwb.zzc(zzhgzVar.zzd(), zzigm.zzb()), zzhgzVar.zzb());
        } catch (zzihu e) {
            x7c.t("Parsing KmsEnvelopeAeadKeyFormat failed: ", e);
            return null;
        }
    }

    public static /* synthetic */ zzhgx zzd(zzhjy zzhjyVar, zzhhg zzhhgVar) {
        zzhvy zzhvyVarZzd = zzhvz.zzd();
        zzhvyVarZzd.zza(zzg(zzhjyVar.zze()));
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", ((zzhvz) zzhvyVarZzd.zzbu()).zzaM(), zzhgv.zze, zzf(zzhjyVar.zze().zzc()), zzhjyVar.zzb());
    }

    public static /* synthetic */ zzhjy zze(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
            zg0.p("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseKey");
            return null;
        }
        try {
            zzhvz zzhvzVarZzc = zzhvz.zzc(zzhgxVar.zzc(), zzigm.zzb());
            if (zzhvzVarZzc.zza() != 0) {
                String strValueOf = String.valueOf(zzhvzVarZzc);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 58);
                sb.append("KmsEnvelopeAeadKeys are only accepted with version 0, got ");
                sb.append(strValueOf);
                throw new GeneralSecurityException(sb.toString());
            }
            zzhwb zzhwbVarZzb = zzhvzVarZzc.zzb();
            zzhgw zzhgwVarZze = zzhgxVar.zze();
            zzhgw zzhgwVar = zzhgw.zzb;
            if (zzhgwVarZze != zzhgwVar && zzhgwVarZze != (zzhgwVar = zzhgw.zzd)) {
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVarZze.toString()));
            }
            return zzhjy.zzd(zzh(zzhwbVarZzb, zzhgwVar), zzhgxVar.zzf());
        } catch (zzihu e) {
            x7c.t("Parsing KmsEnvelopeAeadKey failed: ", e);
            return null;
        }
    }

    private static zzhgw zzf(zzhkb zzhkbVar) throws GeneralSecurityException {
        if (zzhkb.zza.equals(zzhkbVar)) {
            return zzhgw.zzb;
        }
        if (zzhkb.zzb.equals(zzhkbVar)) {
            return zzhgw.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(zzhkbVar)));
    }

    private static zzhwb zzg(zzhkc zzhkcVar) throws GeneralSecurityException {
        try {
            zzhvj zzhvjVarZzc = zzhvj.zzc(zzhhj.zza(zzhkcVar.zzd(), zzhhf.zza()), zzigm.zzb());
            zzhwa zzhwaVarZzd = zzhwb.zzd();
            zzhwaVarZzd.zza(zzhkcVar.zzb());
            zzhwaVarZzd.zzb(zzhvjVarZzc);
            return (zzhwb) zzhwaVarZzd.zzbu();
        } catch (zzihu e) {
            x7c.t("Parsing KmsEnvelopeAeadKeyFormat failed: ", e);
            return null;
        }
    }

    private static zzhkc zzh(zzhwb zzhwbVar, zzhgw zzhgwVar) throws GeneralSecurityException {
        zzhka zzhkaVar;
        zzhkb zzhkbVar;
        zzhvi zzhviVarZzd = zzhvj.zzd();
        zzhviVarZzd.zza(zzhwbVar.zzb().zza());
        zzhviVarZzd.zzb(zzhwbVar.zzb().zzb());
        zzhviVarZzd.zzc(5);
        zzhgt zzhgtVarZzb = zzhhj.zzb(((zzhvj) zzhviVarZzd.zzbu()).zzaN(), zzhhf.zza());
        if (zzhgtVarZzb instanceof zzhit) {
            zzhkaVar = zzhka.zza;
        } else if (zzhgtVarZzb instanceof zzhji) {
            zzhkaVar = zzhka.zzc;
        } else if (zzhgtVarZzb instanceof zzhle) {
            zzhkaVar = zzhka.zzb;
        } else if (zzhgtVarZzb instanceof zzhic) {
            zzhkaVar = zzhka.zzd;
        } else if (zzhgtVarZzb instanceof zzhik) {
            zzhkaVar = zzhka.zze;
        } else {
            if (!(zzhgtVarZzb instanceof zzhjc)) {
                throw new GeneralSecurityException("Unsupported DEK parameters when parsing ".concat(zzhgtVarZzb.toString()));
            }
            zzhkaVar = zzhka.zzf;
        }
        zzhjz zzhjzVar = new zzhjz(null);
        if (zzhgwVar.equals(zzhgw.zzb)) {
            zzhkbVar = zzhkb.zza;
        } else {
            if (zzhgwVar != zzhgw.zzd) {
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
            }
            zzhkbVar = zzhkb.zzb;
        }
        zzhjzVar.zza(zzhkbVar);
        zzhjzVar.zzb(zzhwbVar.zza());
        zzhjzVar.zzd((zzhhq) zzhgtVarZzb);
        zzhjzVar.zzc(zzhkaVar);
        return zzhjzVar.zze();
    }
}
