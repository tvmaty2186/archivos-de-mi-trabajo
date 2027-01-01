package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.x7c;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhsg implements zzhra {
    private zzhsg(zzhqs zzhqsVar, Provider provider) throws GeneralSecurityException {
        if (!zzhnn.zza(1)) {
            j2b.m("Cannot use AES-CMAC in FIPS-mode.");
            throw null;
        }
        try {
            Mac.getInstance("AESCMAC", provider);
            zzhqsVar.zze().zzc();
            zzhqsVar.zzf();
            new SecretKeySpec(zzhqsVar.zzd().zzc(zzhga.zza()), "AES");
        } catch (NoSuchAlgorithmException e) {
            x7c.t("AES-CMAC not available.", e);
            throw null;
        }
    }

    public static zzhra zza(zzhqs zzhqsVar, Provider provider) throws GeneralSecurityException {
        return new zzhsg(zzhqsVar, provider);
    }
}
