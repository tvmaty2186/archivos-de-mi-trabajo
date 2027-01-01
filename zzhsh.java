package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.security.Provider;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhsh implements zzhra {
    public zzhsh(zzhqs zzhqsVar) {
    }

    public static zzhra zza(zzhqs zzhqsVar) throws GeneralSecurityException {
        if (!zzhnn.zza(1)) {
            j2b.m("Cannot use AES-CMAC in FIPS-mode.");
            return null;
        }
        Provider providerZza = zzhnr.zza();
        if (providerZza != null) {
            try {
                return zzhsg.zza(zzhqsVar, providerZza);
            } catch (GeneralSecurityException unused) {
            }
        }
        return new zzhsh(zzhqsVar);
    }
}
