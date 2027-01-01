package com.google.android.gms.internal.ads;

import defpackage.m53;
import java.security.InvalidKeyException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhmo extends zzhml {
    public zzhmo(byte[] bArr, int i2) throws InvalidKeyException {
        super(bArr, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzhml
    public final int[] zza(int[] iArr, int i2) {
        int length = iArr.length;
        if (length != 6) {
            m53.j("XChaCha20 uses 192-bit nonces, but got a %d-bit nonce", new Object[]{Integer.valueOf(length * 32)});
            return null;
        }
        int[] iArr2 = new int[16];
        zzhmj.zza(iArr2, zzhmj.zze(this.zza, iArr));
        iArr2[12] = i2;
        iArr2[13] = 0;
        iArr2[14] = iArr[4];
        iArr2[15] = iArr[5];
        return iArr2;
    }

    @Override // com.google.android.gms.internal.ads.zzhml
    public final int zzb() {
        return 24;
    }
}
