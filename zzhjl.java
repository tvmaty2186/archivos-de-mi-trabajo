package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhjl {
    public static final /* synthetic */ int zza = 0;
    private static final zzhqb zzb = zzhqb.zzd(zzhjk.zza, zzhjq.class, zzhfw.class);
    private static final zzhgd zzc;
    private static final zzhoj zzd;

    static {
        int i2 = zzhvv.zza;
        zzc = zzhos.zzf("type.googleapis.com/google.crypto.tink.KmsAeadKey", zzhfw.class, 6, zzihc.zzbt(zzhvv.class));
        zzd = zzhjj.zza;
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        if (!zzhnn.zza(1)) {
            j2b.m("Registering KMS AEAD is not supported in FIPS mode");
            return;
        }
        zzhjx.zza(zzhpn.zza());
        zzhpj.zza().zzb(zzb);
        zzhpd.zza().zzb(zzd, zzhjs.class);
        zzhok.zza().zzb(zzc, true);
    }
}
