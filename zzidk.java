package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzidk implements zzhsw {
    public static zzhsw zzb(zzhsu zzhsuVar) throws GeneralSecurityException {
        zzhsw zzhswVarZzb = zzhta.zzb(zzhsuVar);
        try {
            return new zzidj(zzhswVarZzb, zzhtb.zzb(zzhsuVar), null);
        } catch (GeneralSecurityException unused) {
            return zzhswVarZzb;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhsw
    public final byte[] zza(byte[] bArr, int i2) throws GeneralSecurityException {
        throw null;
    }
}
