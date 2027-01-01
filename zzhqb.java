package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzhqb {
    private final Class zza;
    private final Class zzb;

    public /* synthetic */ zzhqb(Class cls, Class cls2, byte[] bArr) {
        this.zza = cls;
        this.zzb = cls2;
    }

    public static zzhqb zzd(zzhqa zzhqaVar, Class cls, Class cls2) {
        return new zzhpz(cls, cls2, zzhqaVar);
    }

    public abstract Object zza(zzhgc zzhgcVar) throws GeneralSecurityException;

    public final Class zzb() {
        return this.zza;
    }

    public final Class zzc() {
        return this.zzb;
    }
}
