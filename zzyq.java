package com.google.android.gms.internal.pal;

import java.security.SecureRandom;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzyq {
    private static final ThreadLocal zza = new zzyp();

    public static byte[] zza(int i2) {
        byte[] bArr = new byte[i2];
        ((SecureRandom) zza.get()).nextBytes(bArr);
        return bArr;
    }
}
