package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzhoq {
    private final Class zza;

    public static zzhoq zzc(zzhop zzhopVar, Class cls) {
        return new zzhoo(cls, zzhopVar);
    }

    public abstract zzhgx zza(zzhgc zzhgcVar, zzhhg zzhhgVar) throws GeneralSecurityException;

    public final Class zzb() {
        return this.zza;
    }
}
