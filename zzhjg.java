package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhjg {
    public static final /* synthetic */ int zza = 0;
    private static final zzhqb zzb = zzhqb.zzd(zzhjf.zza, zzhjd.class, zzhfw.class);
    private static final zzhoj zzc = zzhje.zza;
    private static final zzhgd zzd;

    static {
        int i2 = zzhuh.zza;
        zzd = zzhos.zzf("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", zzhfw.class, 3, zzihc.zzbt(zzhuh.class));
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        if (!zzhnn.zza(1)) {
            j2b.m("Registering ChaCha20Poly1305 is not supported in FIPS mode");
            return;
        }
        zzhmi.zze(zzhpn.zza());
        zzhpj.zza().zzb(zzb);
        zzhpd.zza().zzb(zzc, zzhji.class);
        zzhpi zzhpiVarZza = zzhpi.zza();
        HashMap map = new HashMap();
        map.put("CHACHA20_POLY1305", zzhji.zzb(zzhjh.zza));
        map.put("CHACHA20_POLY1305_RAW", zzhji.zzb(zzhjh.zzc));
        zzhpiVarZza.zzd(Collections.unmodifiableMap(map));
        zzhok.zza().zzb(zzd, true);
    }
}
