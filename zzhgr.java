package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhgr {
    private static final CopyOnWriteArrayList zza = new CopyOnWriteArrayList();

    public static zzhgq zza(String str) throws GeneralSecurityException {
        for (zzhgq zzhgqVar : zza) {
            if (zzhgqVar.zza()) {
                return zzhgqVar;
            }
        }
        throw new GeneralSecurityException("No KMS client does support: ".concat(String.valueOf(str)));
    }
}
