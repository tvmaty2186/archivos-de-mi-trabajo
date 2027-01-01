package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhii {
    private Integer zza = null;
    private Integer zzb = null;
    private Integer zzc = null;
    private zzhij zzd = zzhij.zzc;

    private zzhii() {
    }

    public final zzhii zza(int i2) throws GeneralSecurityException {
        if (i2 != 16 && i2 != 24 && i2 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i2)));
        }
        this.zza = Integer.valueOf(i2);
        return this;
    }

    public final zzhii zzb(int i2) throws GeneralSecurityException {
        if (i2 != 12 && i2 != 16) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", Integer.valueOf(i2)));
        }
        this.zzb = Integer.valueOf(i2);
        return this;
    }

    public final zzhii zzc(int i2) throws GeneralSecurityException {
        this.zzc = 16;
        return this;
    }

    public final zzhii zzd(zzhij zzhijVar) {
        this.zzd = zzhijVar;
        return this;
    }

    public final zzhik zze() throws GeneralSecurityException {
        Integer num = this.zza;
        if (num == null) {
            j2b.m("Key size is not set");
            return null;
        }
        if (this.zzb == null) {
            j2b.m("IV size is not set");
            return null;
        }
        if (this.zzd == null) {
            j2b.m("Variant is not set");
            return null;
        }
        if (this.zzc == null) {
            j2b.m("Tag size is not set");
            return null;
        }
        int iIntValue = num.intValue();
        int iIntValue2 = this.zzb.intValue();
        this.zzc.getClass();
        return new zzhik(iIntValue, iIntValue2, 16, this.zzd, null);
    }

    public /* synthetic */ zzhii(byte[] bArr) {
    }
}
