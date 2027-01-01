package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzidj implements zzhsw {
    final zzhsw zza;
    final zzhsw zzb;

    public /* synthetic */ zzidj(zzhsw zzhswVar, zzhsw zzhswVar2, byte[] bArr) {
        this.zza = zzhswVar;
        this.zzb = zzhswVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzhsw
    public final byte[] zza(byte[] bArr, int i2) throws GeneralSecurityException {
        return bArr.length <= 64 ? this.zza.zza(bArr, i2) : this.zzb.zza(bArr, i2);
    }
}
