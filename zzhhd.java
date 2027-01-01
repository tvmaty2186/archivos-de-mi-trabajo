package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhhd implements zzhfz {
    @Override // com.google.android.gms.internal.ads.zzhfz
    public final Object zza(zzhgo zzhgoVar, Class cls) throws GeneralSecurityException {
        return zzhpj.zza().zze(zzhgoVar, cls);
    }

    @Override // com.google.android.gms.internal.ads.zzhfz
    public final Object zzb(Class cls) {
        if (cls.equals(zzhgy.class)) {
            return cls.cast(zzhhf.zza);
        }
        if (!cls.equals(zzhqn.class) || zzhnl.zza.zza()) {
            return null;
        }
        return cls.cast(new zzhhc(this));
    }
}
