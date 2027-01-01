package com.google.android.gms.internal.pal;

import defpackage.dv9;
import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zznv implements zzny {
    private final int zza;

    public zznv(int i2) throws InvalidAlgorithmParameterException {
        if (i2 != 16 && i2 != 32) {
            throw new InvalidAlgorithmParameterException(dv9.h("Unsupported key length: ", i2));
        }
        this.zza = i2;
    }

    @Override // com.google.android.gms.internal.pal.zzny
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.pal.zzny
    public final byte[] zzb() throws GeneralSecurityException {
        int i2 = this.zza;
        if (i2 == 16) {
            return zzol.zzi;
        }
        if (i2 == 32) {
            return zzol.zzj;
        }
        j2b.m("Could not determine HPKE AEAD ID");
        return null;
    }

    @Override // com.google.android.gms.internal.pal.zzny
    public final byte[] zzc(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws GeneralSecurityException {
        int length = bArr.length;
        if (length == this.zza) {
            return new zzmq(bArr, false).zza(bArr2, bArr3, bArr4);
        }
        throw new InvalidAlgorithmParameterException(dv9.h("Unexpected key length: ", length));
    }
}
