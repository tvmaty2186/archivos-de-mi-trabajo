package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.x7c;
import defpackage.zg0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zziay {
    private static final zzhpu zza = zzhpu.zzc(zziax.zza, zzhxu.class);
    private static final zzhpr zzb = zzhpr.zzc(zzias.zza, "type.googleapis.com/google.crypto.tink.Ed25519PrivateKey");
    private static final zzhoq zzc = zzhoq.zzc(zziat.zza, zzhyb.class);
    private static final zzhon zzd = zzhon.zzc(zziau.zza, "type.googleapis.com/google.crypto.tink.Ed25519PublicKey");
    private static final zzhoq zze = zzhoq.zzc(zziav.zza, zzhxv.class);
    private static final zzhon zzf = zzhon.zzc(zziaw.zza, "type.googleapis.com/google.crypto.tink.Ed25519PrivateKey");

    public static void zza(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zza);
        zzhpnVar.zze(zzb);
        zzhpnVar.zzb(zzc);
        zzhpnVar.zzc(zzd);
        zzhpnVar.zzb(zze);
        zzhpnVar.zzc(zzf);
    }

    public static zzhgz zzb(zzhxu zzhxuVar) throws GeneralSecurityException {
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey", zzh(zzhxuVar.zzc()), zzhut.zzc().zzaM());
    }

    public static zzhgx zzc(zzhyb zzhybVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.Ed25519PublicKey", zzj(zzhybVar).zzaM(), zzhgv.zzd, zzh(zzhybVar.zzf().zzc()), zzhybVar.zzb());
    }

    public static zzhgx zzd(zzhxv zzhxvVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        zzhuu zzhuuVarZze = zzhuv.zze();
        zzhuuVarZze.zzb(zzj(zzhxvVar.zze()));
        byte[] bArrZzc = zzhxvVar.zzf().zzc(zzhhgVar);
        zzhuuVarZze.zza(zzifx.zzt(bArrZzc, 0, bArrZzc.length));
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey", ((zzhuv) zzhuuVarZze.zzbu()).zzaM(), zzhgv.zzc, zzh(zzhxvVar.zzd().zzc()), zzhxvVar.zze().zzb());
    }

    public static zzhxu zze(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey")) {
            zg0.p("Wrong type URL in call to Ed25519ProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
            return null;
        }
        try {
            if (zzhut.zzb(zzhgzVar.zzd(), zzigm.zzb()).zza() == 0) {
                return zzhxu.zzb(zzi(zzhgzVar.zzb()));
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (zzihu e) {
            x7c.t("Parsing Ed25519Parameters failed: ", e);
            return null;
        }
    }

    public static zzhyb zzf(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.Ed25519PublicKey")) {
            zg0.p("Wrong type URL in call to Ed25519ProtoSerialization.parsePublicKey: ".concat(String.valueOf(zzhgxVar.zzb())));
            return null;
        }
        try {
            zzhux zzhuxVarZzc = zzhux.zzc(zzhgxVar.zzc(), zzigm.zzb());
            if (zzhuxVarZzc.zza() == 0) {
                return zzhyb.zzc(zzi(zzhgxVar.zze()), zzidx.zza(zzhuxVarZzc.zzb().zzA()), zzhgxVar.zzf());
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (zzihu unused) {
            j2b.m("Parsing Ed25519PublicKey failed");
            return null;
        }
    }

    public static zzhxv zzg(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey")) {
            zg0.p("Wrong type URL in call to Ed25519ProtoSerialization.parsePrivateKey: ".concat(String.valueOf(zzhgxVar.zzb())));
            return null;
        }
        try {
            zzhuv zzhuvVarZzd = zzhuv.zzd(zzhgxVar.zzc(), zzigm.zzb());
            if (zzhuvVarZzd.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzhux zzhuxVarZzc = zzhuvVarZzd.zzc();
            if (zzhuxVarZzc.zza() == 0) {
                return zzhxv.zzc(zzhyb.zzc(zzi(zzhgxVar.zze()), zzidx.zza(zzhuxVarZzc.zzb().zzA()), zzhgxVar.zzf()), zzidz.zza(zzhuvVarZzd.zzb().zzA(), zzhhgVar));
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (zzihu unused) {
            j2b.m("Parsing Ed25519PrivateKey failed");
            return null;
        }
    }

    private static zzhgw zzh(zzhxt zzhxtVar) throws GeneralSecurityException {
        if (zzhxtVar.equals(zzhxt.zzd)) {
            return zzhgw.zzd;
        }
        if (zzhxtVar == zzhxt.zza) {
            return zzhgw.zzb;
        }
        if (zzhxtVar == zzhxt.zzb) {
            return zzhgw.zze;
        }
        if (zzhxtVar == zzhxt.zzc) {
            return zzhgw.zzc;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(zzhxtVar.toString()));
    }

    private static zzhxt zzi(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzd) {
            return zzhxt.zzd;
        }
        if (zzhgwVar == zzhgw.zzb) {
            return zzhxt.zza;
        }
        if (zzhgwVar == zzhgw.zze) {
            return zzhxt.zzb;
        }
        if (zzhgwVar == zzhgw.zzc) {
            return zzhxt.zzc;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
    }

    private static zzhux zzj(zzhyb zzhybVar) {
        zzhuw zzhuwVarZzd = zzhux.zzd();
        byte[] bArrZzc = zzhybVar.zzd().zzc();
        zzhuwVarZzd.zza(zzifx.zzt(bArrZzc, 0, bArrZzc.length));
        return (zzhux) zzhuwVarZzd.zzbu();
    }
}
