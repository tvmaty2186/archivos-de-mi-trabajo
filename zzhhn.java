package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhhn implements zzhfz {
    @Override // com.google.android.gms.internal.ads.zzhfz
    public final Object zza(zzhgo zzhgoVar, Class cls) throws GeneralSecurityException {
        if (cls == zzhfw.class) {
            return cls.cast(zzhmu.zza(zzhgoVar, zzhhm.zza));
        }
        j2b.m("AeadConfigurationV1 can only create AEADs");
        return null;
    }
}
