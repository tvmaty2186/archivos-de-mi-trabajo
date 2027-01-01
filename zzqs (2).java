package com.google.android.gms.internal.pal;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzqs {

    @Deprecated
    public static final zzwx zza;

    @Deprecated
    public static final zzwx zzb;

    @Deprecated
    public static final zzwx zzc;

    static {
        new zzqr();
        zzwx zzwxVarZzc = zzwx.zzc();
        zza = zzwxVarZzc;
        zzb = zzwxVarZzc;
        zzc = zzwxVarZzc;
        try {
            zza();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static void zza() throws GeneralSecurityException {
        zzlf.zzo(new zzqx());
        zzlf.zzn(new zzqr(), true);
        if (zznb.zzb()) {
            return;
        }
        zzlf.zzn(new zzqh(), true);
        zzqo.zza();
    }
}
