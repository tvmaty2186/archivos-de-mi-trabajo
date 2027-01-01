package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhhz {
    private Integer zza = null;
    private Integer zzb = null;
    private Integer zzc = null;
    private Integer zzd = null;
    private zzhia zze = null;
    private zzhib zzf = zzhib.zzc;

    private zzhhz() {
    }

    public final zzhhz zza(int i2) throws GeneralSecurityException {
        if (i2 != 16 && i2 != 24 && i2 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i2)));
        }
        this.zza = Integer.valueOf(i2);
        return this;
    }

    public final zzhhz zzb(int i2) throws GeneralSecurityException {
        if (i2 < 16) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; HMAC key must be at least 16 bytes", Integer.valueOf(i2)));
        }
        this.zzb = Integer.valueOf(i2);
        return this;
    }

    public final zzhhz zzc(int i2) throws GeneralSecurityException {
        if (i2 < 12 || i2 > 16) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be between 12 and 16 bytes", Integer.valueOf(i2)));
        }
        this.zzc = Integer.valueOf(i2);
        return this;
    }

    public final zzhhz zzd(int i2) throws GeneralSecurityException {
        if (i2 < 10) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(i2)));
        }
        this.zzd = Integer.valueOf(i2);
        return this;
    }

    public final zzhhz zze(zzhib zzhibVar) {
        this.zzf = zzhibVar;
        return this;
    }

    public final zzhhz zzf(zzhia zzhiaVar) {
        this.zze = zzhiaVar;
        return this;
    }

    public final zzhic zzg() throws GeneralSecurityException {
        if (this.zza == null) {
            j2b.m("AES key size is not set");
            return null;
        }
        if (this.zzb == null) {
            j2b.m("HMAC key size is not set");
            return null;
        }
        if (this.zzc == null) {
            j2b.m("iv size is not set");
            return null;
        }
        Integer num = this.zzd;
        if (num == null) {
            j2b.m("tag size is not set");
            return null;
        }
        if (this.zze == null) {
            j2b.m("hash type is not set");
            return null;
        }
        if (this.zzf == null) {
            j2b.m("variant is not set");
            return null;
        }
        int iIntValue = num.intValue();
        zzhia zzhiaVar = this.zze;
        if (zzhiaVar == zzhia.zza) {
            if (iIntValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num));
            }
        } else if (zzhiaVar == zzhia.zzb) {
            if (iIntValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num));
            }
        } else if (zzhiaVar == zzhia.zzc) {
            if (iIntValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num));
            }
        } else if (zzhiaVar == zzhia.zzd) {
            if (iIntValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num));
            }
        } else {
            if (zzhiaVar != zzhia.zze) {
                j2b.m("unknown hash type; must be SHA1, SHA224, SHA256, SHA384 or SHA512");
                return null;
            }
            if (iIntValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num));
            }
        }
        return new zzhic(this.zza.intValue(), this.zzb.intValue(), this.zzc.intValue(), this.zzd.intValue(), this.zzf, this.zze, null);
    }

    public /* synthetic */ zzhhz(byte[] bArr) {
    }
}
