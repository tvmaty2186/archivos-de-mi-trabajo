package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhlc {
    public static final /* synthetic */ int zza = 0;
    private static final zzhqb zzb = zzhqb.zzd(zzhlb.zza, zzhky.class, zzhfw.class);
    private static final zzhgd zzc;
    private static final zzhpe zzd;
    private static final zzhoj zze;

    static {
        int i2 = zzhxc.zza;
        zzc = zzhos.zzf("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", zzhfw.class, 3, zzihc.zzbt(zzhxc.class));
        zzd = zzhkz.zza;
        zze = zzhla.zza;
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        if (!zzhnn.zza(1)) {
            j2b.m("Registering XChaCha20Poly1305 is not supported in FIPS mode");
            return;
        }
        zzhng.zze(zzhpn.zza());
        zzhpj.zza().zzb(zzb);
        zzhpi zzhpiVarZza = zzhpi.zza();
        HashMap map = new HashMap();
        map.put("XCHACHA20_POLY1305", zzhle.zzb(zzhld.zza));
        map.put("XCHACHA20_POLY1305_RAW", zzhle.zzb(zzhld.zzc));
        zzhpiVarZza.zzd(Collections.unmodifiableMap(map));
        zzhpd.zza().zzb(zze, zzhle.class);
        zzhpf.zza().zzb(zzd, zzhle.class);
        zzhok.zza().zzb(zzc, true);
    }
}
