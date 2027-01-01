package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhkv {
    private static final zzhoj zza = zzhku.zza;
    private static final zzhqb zzb = zzhqb.zzd(zzhkt.zza, zzhks.class, zzhfw.class);

    public static void zza(boolean z) throws GeneralSecurityException {
        zzhna.zze(zzhpn.zza());
        zzhpi zzhpiVarZza = zzhpi.zza();
        HashMap map = new HashMap();
        map.put("XAES_256_GCM_192_BIT_NONCE", zzhkr.zzg);
        map.put("XAES_256_GCM_192_BIT_NONCE_NO_PREFIX", zzhkr.zzh);
        map.put("XAES_256_GCM_160_BIT_NONCE_NO_PREFIX", zzhkr.zzi);
        map.put("X_AES_GCM_8_BYTE_SALT_NO_PREFIX", zzhkr.zzj);
        zzhpiVarZza.zzd(Collections.unmodifiableMap(map));
        zzhpj.zza().zzb(zzb);
        zzhpd.zza().zzb(zza, zzhkx.class);
    }
}
