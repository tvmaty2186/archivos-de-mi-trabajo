package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhih {
    public static final /* synthetic */ int zza = 0;
    private static final zzhqb zzb = zzhqb.zzd(zzhif.zza, zzhie.class, zzhfw.class);
    private static final zzhgd zzc;
    private static final zzhoj zzd;

    static {
        int i2 = zzhtt.zza;
        zzc = zzhos.zzf("type.googleapis.com/google.crypto.tink.AesEaxKey", zzhfw.class, 3, zzihc.zzbt(zzhtt.class));
        zzd = zzhig.zza;
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        if (!zzhnn.zza(1)) {
            j2b.m("Registering AES EAX is not supported in FIPS mode");
            return;
        }
        zzhlo.zze(zzhpn.zza());
        zzhpj.zza().zzb(zzb);
        zzhpi zzhpiVarZza = zzhpi.zza();
        HashMap map = new HashMap();
        map.put("AES128_EAX", zzhkr.zzc);
        zzhii zzhiiVar = new zzhii(null);
        zzhiiVar.zzb(16);
        zzhiiVar.zza(16);
        zzhiiVar.zzc(16);
        zzhij zzhijVar = zzhij.zzc;
        zzhiiVar.zzd(zzhijVar);
        map.put("AES128_EAX_RAW", zzhiiVar.zze());
        map.put("AES256_EAX", zzhkr.zzd);
        zzhii zzhiiVar2 = new zzhii(null);
        zzhiiVar2.zzb(16);
        zzhiiVar2.zza(32);
        zzhiiVar2.zzc(16);
        zzhiiVar2.zzd(zzhijVar);
        map.put("AES256_EAX_RAW", zzhiiVar2.zze());
        zzhpiVarZza.zzd(Collections.unmodifiableMap(map));
        zzhpd.zza().zzb(zzd, zzhik.class);
        zzhok.zza().zzb(zzc, true);
    }
}
