package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhsi implements zzhra {
    public zzhsi(zzhrd zzhrdVar) throws GeneralSecurityException {
        if (zzhnn.zza(2)) {
            return;
        }
        j2b.m("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        throw null;
    }
}
