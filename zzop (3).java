package com.google.android.gms.internal.pal;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzop implements zzoe {
    private final zzyv zza;
    private final zzyv zzb;

    private zzop(byte[] bArr, byte[] bArr2) {
        this.zza = zzyv.zzb(bArr);
        this.zzb = zzyv.zzb(bArr2);
    }

    public static zzop zza(byte[] bArr) throws GeneralSecurityException {
        return new zzop(bArr, zzyt.zzc(bArr));
    }
}
