package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.x7c;
import defpackage.zg0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhmi {
    private static final zzhpu zza = zzhpu.zzc(zzhmh.zza, zzhji.class);
    private static final zzhpr zzb = zzhpr.zzc(zzhme.zza, "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
    private static final zzhoq zzc = zzhoq.zzc(zzhmf.zza, zzhjd.class);
    private static final zzhon zzd = zzhon.zzc(zzhmg.zza, "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");

    public static zzhgz zza(zzhji zzhjiVar) throws GeneralSecurityException {
        return zzhgz.zza("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", zzf(zzhjiVar.zzc()), zzhuj.zzb().zzaM());
    }

    public static zzhgx zzb(zzhjd zzhjdVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        zzhug zzhugVarZzd = zzhuh.zzd();
        byte[] bArrZzc = zzhjdVar.zze().zzc(zzhhgVar);
        zzhugVarZzd.zza(zzifx.zzt(bArrZzc, 0, bArrZzc.length));
        return zzhgx.zza("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", ((zzhuh) zzhugVarZzd.zzbu()).zzaM(), zzhgv.zzb, zzf(zzhjdVar.zzf().zzc()), zzhjdVar.zzb());
    }

    public static zzhji zzc(zzhgz zzhgzVar) throws GeneralSecurityException {
        if (!zzhgzVar.zzc().equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
            zg0.p("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseParameters: ".concat(String.valueOf(zzhgzVar.zzc())));
            return null;
        }
        try {
            zzhuj.zza(zzhgzVar.zzd(), zzigm.zzb());
            return zzhji.zzb(zzg(zzhgzVar.zzb()));
        } catch (zzihu e) {
            x7c.t("Parsing ChaCha20Poly1305Parameters failed: ", e);
            return null;
        }
    }

    public static zzhjd zzd(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        if (!zzhgxVar.zzb().equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
            zg0.p("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseKey");
            return null;
        }
        try {
            zzhuh zzhuhVarZzc = zzhuh.zzc(zzhgxVar.zzc(), zzigm.zzb());
            if (zzhuhVarZzc.zza() == 0) {
                return zzhjd.zzd(zzg(zzhgxVar.zze()), zzidz.zza(zzhuhVarZzc.zzb().zzA(), zzhhgVar), zzhgxVar.zzf());
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (zzihu unused) {
            j2b.m("Parsing ChaCha20Poly1305Key failed");
            return null;
        }
    }

    public static void zze(zzhpn zzhpnVar) throws GeneralSecurityException {
        zzhpnVar.zzd(zza);
        zzhpnVar.zze(zzb);
        zzhpnVar.zzb(zzc);
        zzhpnVar.zzc(zzd);
    }

    private static zzhgw zzf(zzhjh zzhjhVar) throws GeneralSecurityException {
        if (zzhjhVar.equals(zzhjh.zza)) {
            return zzhgw.zzb;
        }
        if (zzhjhVar == zzhjh.zzb) {
            return zzhgw.zze;
        }
        if (zzhjhVar == zzhjh.zzc) {
            return zzhgw.zzd;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(zzhjhVar.toString()));
    }

    private static zzhjh zzg(zzhgw zzhgwVar) throws GeneralSecurityException {
        if (zzhgwVar == zzhgw.zzb) {
            return zzhjh.zza;
        }
        if (zzhgwVar == zzhgw.zze || zzhgwVar == zzhgw.zzc) {
            return zzhjh.zzb;
        }
        if (zzhgwVar == zzhgw.zzd) {
            return zzhjh.zzc;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(zzhgwVar.toString()));
    }
}
