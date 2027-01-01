package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhja {
    private Integer zza = null;
    private zzhjb zzb = zzhjb.zzc;

    private zzhja() {
    }

    public final zzhja zza(int i2) throws GeneralSecurityException {
        if (i2 != 16 && i2 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(i2)));
        }
        this.zza = Integer.valueOf(i2);
        return this;
    }

    public final zzhja zzb(zzhjb zzhjbVar) {
        this.zzb = zzhjbVar;
        return this;
    }

    public final zzhjc zzc() throws GeneralSecurityException {
        Integer num = this.zza;
        byte[] bArr = null;
        if (num == null) {
            j2b.m("Key size is not set");
            return null;
        }
        if (this.zzb != null) {
            return new zzhjc(num.intValue(), this.zzb, bArr);
        }
        j2b.m("Variant is not set");
        return null;
    }

    public /* synthetic */ zzhja(byte[] bArr) {
    }
}
