package com.google.android.gms.internal.pal;

import java.security.GeneralSecurityException;
import java.security.interfaces.ECPrivateKey;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzxs implements zzjx {
    private final ECPrivateKey zza;
    private final zzxu zzb;
    private final String zzc;
    private final byte[] zzd;
    private final zzxr zze;

    public zzxs(ECPrivateKey eCPrivateKey, byte[] bArr, String str, int i2, zzxr zzxrVar) throws GeneralSecurityException {
        this.zza = eCPrivateKey;
        this.zzb = new zzxu(eCPrivateKey);
        this.zzd = bArr;
        this.zzc = str;
        this.zze = zzxrVar;
    }
}
