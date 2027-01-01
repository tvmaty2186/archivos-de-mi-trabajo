package com.google.android.gms.internal.pal;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zznf {
    public static final String zza;

    @Deprecated
    public static final zzwx zzb;

    @Deprecated
    public static final zzwx zzc;

    static {
        new zzne();
        zza = "type.googleapis.com/google.crypto.tink.AesSivKey";
        zzb = zzwx.zzc();
        zzc = zzwx.zzc();
        try {
            zzlf.zzo(new zznh());
            if (zznb.zzb()) {
                return;
            }
            zzlf.zzn(new zzne(), true);
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }
}
