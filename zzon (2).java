package com.google.android.gms.internal.pal;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzon implements zzoe {
    private final zzyv zza;
    private final zzyv zzb;

    private zzon(byte[] bArr, byte[] bArr2) {
        this.zza = zzyv.zzb(bArr);
        this.zzb = zzyv.zzb(bArr2);
    }

    public static zzon zza(byte[] bArr, byte[] bArr2, int i2) throws GeneralSecurityException {
        zzxx.zze(zzxx.zzj(zzxx.zzk(i2), 1, bArr2), zzxx.zzh(i2, bArr));
        return new zzon(bArr, bArr2);
    }
}
