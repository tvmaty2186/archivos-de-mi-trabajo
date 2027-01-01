package com.google.android.gms.internal.ads;

import defpackage.v10;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhsv extends zzhsy {
    private final int zza;

    private zzhsv(int i2) {
        this.zza = i2;
    }

    public static zzhsv zzb(int i2) throws GeneralSecurityException {
        if (i2 == 16 || i2 == 32) {
            return new zzhsv(i2);
        }
        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit are supported", Integer.valueOf(i2 * 8)));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzhsv) && ((zzhsv) obj).zza == this.zza;
    }

    public final int hashCode() {
        return Objects.hash(zzhsv.class, Integer.valueOf(this.zza));
    }

    public final String toString() {
        int i2 = this.zza;
        return v10.i(new StringBuilder(String.valueOf(i2).length() + 34), "AesCmac PRF Parameters (", i2, "-byte key)");
    }

    @Override // com.google.android.gms.internal.ads.zzhgt
    public final boolean zza() {
        return false;
    }

    public final int zzc() {
        return this.zza;
    }
}
