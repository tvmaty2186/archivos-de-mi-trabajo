package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhiq {
    public static final /* synthetic */ int zza = 0;
    private static final zzhqb zzb = zzhqb.zzd(zzhin.zza, zzhim.class, zzhfw.class);
    private static final zzhgd zzc;
    private static final zzhpe zzd;
    private static final zzhoj zze;
    private static final int zzf;

    static {
        int i2 = zzhtz.zza;
        zzc = zzhos.zzf("type.googleapis.com/google.crypto.tink.AesGcmKey", zzhfw.class, 3, zzihc.zzbt(zzhtz.class));
        zzd = zzhip.zza;
        zze = zzhio.zza;
        zzf = 2;
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        int i2 = zzf;
        if (!zzhnn.zza(i2)) {
            j2b.m("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
            return;
        }
        zzhlv.zze(zzhpn.zza());
        zzhpj.zza().zzb(zzb);
        zzhpi zzhpiVarZza = zzhpi.zza();
        HashMap map = new HashMap();
        map.put("AES128_GCM", zzhkr.zza);
        zzhir zzhirVar = new zzhir(null);
        zzhirVar.zzb(12);
        zzhirVar.zza(16);
        zzhirVar.zzc(16);
        zzhis zzhisVar = zzhis.zzc;
        zzhirVar.zzd(zzhisVar);
        map.put("AES128_GCM_RAW", zzhirVar.zze());
        map.put("AES256_GCM", zzhkr.zzb);
        zzhir zzhirVar2 = new zzhir(null);
        zzhirVar2.zzb(12);
        zzhirVar2.zza(32);
        zzhirVar2.zzc(16);
        zzhirVar2.zzd(zzhisVar);
        map.put("AES256_GCM_RAW", zzhirVar2.zze());
        zzhpiVarZza.zzd(Collections.unmodifiableMap(map));
        zzhpf.zza().zzb(zzd, zzhit.class);
        zzhpd.zza().zzb(zze, zzhit.class);
        zzhok.zza().zzf(zzc, i2, true);
    }
}
