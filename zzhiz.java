package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhiz {
    public static final /* synthetic */ int zza = 0;
    private static final zzhqb zzb = zzhqb.zzd(zzhiw.zza, zzhiv.class, zzhfw.class);
    private static final zzhoj zzc = zzhiy.zza;
    private static final zzhpe zzd = zzhix.zza;
    private static final zzhgd zze;

    static {
        int i2 = zzhud.zza;
        zze = zzhos.zzf("type.googleapis.com/google.crypto.tink.AesGcmSivKey", zzhfw.class, 3, zzihc.zzbt(zzhud.class));
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        if (!zzhnn.zza(1)) {
            j2b.m("Registering AES GCM SIV is not supported in FIPS mode");
            return;
        }
        zzhmc.zze(zzhpn.zza());
        zzhpi zzhpiVarZza = zzhpi.zza();
        HashMap map = new HashMap();
        zzhja zzhjaVar = new zzhja(null);
        zzhjaVar.zza(16);
        zzhjb zzhjbVar = zzhjb.zza;
        zzhjaVar.zzb(zzhjbVar);
        map.put("AES128_GCM_SIV", zzhjaVar.zzc());
        zzhja zzhjaVar2 = new zzhja(null);
        zzhjaVar2.zza(16);
        zzhjb zzhjbVar2 = zzhjb.zzc;
        zzhjaVar2.zzb(zzhjbVar2);
        map.put("AES128_GCM_SIV_RAW", zzhjaVar2.zzc());
        zzhja zzhjaVar3 = new zzhja(null);
        zzhjaVar3.zza(32);
        zzhjaVar3.zzb(zzhjbVar);
        map.put("AES256_GCM_SIV", zzhjaVar3.zzc());
        zzhja zzhjaVar4 = new zzhja(null);
        zzhjaVar4.zza(32);
        zzhjaVar4.zzb(zzhjbVar2);
        map.put("AES256_GCM_SIV_RAW", zzhjaVar4.zzc());
        zzhpiVarZza.zzd(Collections.unmodifiableMap(map));
        zzhpf.zza().zzb(zzd, zzhjc.class);
        zzhpd.zza().zzb(zzc, zzhjc.class);
        zzhpj.zza().zzb(zzb);
        zzhok.zza().zzb(zze, true);
    }
}
