package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhrn {
    static {
        int i2 = zzhwe.zza;
        try {
            zza();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static void zza() throws GeneralSecurityException {
        zzhrr.zzc();
        zzhrb.zzc();
        zzhri.zza(true);
        if (zzhno.zza()) {
            return;
        }
        zzhqw.zza(true);
    }
}
