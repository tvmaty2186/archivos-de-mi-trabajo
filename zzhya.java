package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhya {
    private static final zzhqb zza = zzhqb.zzd(zzhxy.zza, zzhxv.class, zzhha.class);
    private static final zzhqb zzb = zzhqb.zzd(zzhxz.zza, zzhyb.class, zzhhb.class);
    private static final zzhgu zzc;
    private static final zzhgd zzd;
    private static final zzhpe zze;
    private static final zzhoj zzf;

    static {
        int i2 = zzhuv.zza;
        zzc = zzhos.zze("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey", zzhha.class, zzihc.zzbt(zzhuv.class));
        int i3 = zzhux.zza;
        zzd = zzhos.zzf("type.googleapis.com/google.crypto.tink.Ed25519PublicKey", zzhhb.class, 5, zzihc.zzbt(zzhux.class));
        zze = zzhxx.zza;
        zzf = zzhxw.zza;
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        if (!zzhnn.zza(1)) {
            j2b.m("Registering AES GCM SIV is not supported in FIPS mode");
            return;
        }
        zziay.zza(zzhpn.zza());
        zzhpi zzhpiVarZza = zzhpi.zza();
        HashMap map = new HashMap();
        map.put("ED25519", zzhxu.zzb(zzhxt.zza));
        zzhxt zzhxtVar = zzhxt.zzd;
        map.put("ED25519_RAW", zzhxu.zzb(zzhxtVar));
        map.put("ED25519WithRawOutput", zzhxu.zzb(zzhxtVar));
        zzhpiVarZza.zzd(Collections.unmodifiableMap(map));
        zzhpd.zza().zzb(zzf, zzhxu.class);
        zzhpf.zza().zzb(zze, zzhxu.class);
        zzhpj.zza().zzb(zza);
        zzhpj.zza().zzb(zzb);
        zzhok.zza().zzb(zzc, true);
        zzhok.zza().zzb(zzd, false);
    }
}
