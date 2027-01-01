package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhjp {
    public static final /* synthetic */ int zza = 0;
    private static final zzhgd zzb;
    private static final zzhoj zzc;
    private static final zzhqb zzd;

    static {
        int i2 = zzhvz.zza;
        zzb = zzhos.zzf("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", zzhfw.class, 3, zzihc.zzbt(zzhvz.class));
        zzc = zzhjo.zza;
        zzd = zzhqb.zzd(zzhjn.zza, zzhjy.class, zzhfw.class);
    }

    public static void zza(boolean z) throws GeneralSecurityException {
        if (!zzhnn.zza(1)) {
            j2b.m("Registering KMS Envelope AEAD is not supported in FIPS mode");
            return;
        }
        zzhkh.zza(zzhpn.zza());
        zzhpd.zza().zzb(zzc, zzhkc.class);
        zzhpj.zza().zzb(zzd);
        zzhok.zza().zzb(zzb, true);
    }
}
