package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzhon {
    private final String zza;

    public static zzhon zzc(zzhom zzhomVar, String str) {
        return new zzhol(str, zzhomVar);
    }

    public abstract zzhgc zza(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException;

    public final String zzb() {
        return this.zza;
    }
}
