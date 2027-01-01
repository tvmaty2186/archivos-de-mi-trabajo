package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.x7c;
import defpackage.zg0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhng {
    private static final zzhpu zza = zzhpu.zzc(zzhnf.zza, zzhle.class);
    private static final zzhpr zzb = zzhpr.zzc(zzhnc.zza, "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
    private static final zzhoq zzc = zzhoq.zzc(zzhnd.zza, zzhky.class);
    private static final zzhon zzd = zzhon.zzc(zzhne.zza, "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");

    public static zzhgz zza(zzhle zzhleVar) throws GeneralSecurityException {
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", zzf(zzhleVar.zzc()), zzhxe.zzc().zzaM());
    }

    public static zzhgx zzb(zzhky zzhkyVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        zzhxb zzhxbVarZzd = zzhxc.zzd();
        byte[] bArrZzc = zzhkyVar.zze().zzc(zzhhgVar);
        zzhxbVarZzd.zza(zzifx.zzt(bArrZzc, 0, bArrZzc.length));
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", ((zzhxc) zzhxbVarZzd.zzbu()).zzaM(), zzhgv.zzb, zzf(zzhkyVar.zzf().zzc()), zzhkyVar.zzb());
    }

    public static zzhle zzc(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            zg0.p("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
            return null;
        }
        try {
            if (zzhxe.zzb(zzhgzVar.zzd(), zzigm.zzb()).zza() == 0) {
                return zzhle.zzb(zzg(zzhgzVar.zzb()));
            }
            j2b.m("Only version 0 parameters are accepted");
            return null;
        } catch (zzihu e) {
            x7c.t("Parsing XChaCha20Poly1305Parameters failed: ", e);
            return null;
        }
    }

    public static zzhky zzd(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            zg0.p("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseKey");
            return null;
        }
        try {
            zzhxc zzhxcVarZzc = zzhxc.zzc(zzhgxVar.zzc(), zzigm.zzb());
            if (zzhxcVarZzc.zza() == 0) {
                return zzhky.zzd(zzg(zzhgxVar.zze()), zzidz.zza(zzhxcVarZzc.zzb().zzA(), zzhhgVar), zzhgxVar.zzf());
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (zzihu unused) {
            j2b.m("Parsing XChaCha20Poly1305Key failed");
            return null;
        }
    }

    public static void zze(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zza);
        zzhpnVar.zze(zzb);
        zzhpnVar.zzb(zzc);
        zzhpnVar.zzc(zzd);
    }

    private static zzhgw zzf(zzhld zzhldVar) throws GeneralSecurityException {
        if (zzhldVar.equals(zzhld.zza)) {
            return zzhgw.zzb;
        }
        if (zzhldVar == zzhld.zzb) {
            return zzhgw.zze;
        }
        if (zzhldVar == zzhld.zzc) {
            return zzhgw.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(zzhldVar.toString()));
    }

    private static zzhld zzg(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzb) {
            return zzhld.zza;
        }
        if (zzhgwVar == zzhgw.zze || zzhgwVar == zzhgw.zzc) {
            return zzhld.zzb;
        }
        if (zzhgwVar == zzhgw.zzd) {
            return zzhld.zzc;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
    }
}
