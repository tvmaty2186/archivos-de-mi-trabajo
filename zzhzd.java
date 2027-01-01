package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhzd {
    private static final BigInteger zze;
    private static final BigInteger zzf;
    private Integer zza = null;
    private BigInteger zzb = zzhzg.zza;
    private zzhze zzc = null;
    private zzhzf zzd = zzhzf.zzd;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
        zze = bigIntegerValueOf;
        zzf = bigIntegerValueOf.pow(256);
    }

    private zzhzd() {
    }

    public final zzhzd zza(int i2) {
        this.zza = Integer.valueOf(i2);
        return this;
    }

    public final zzhzd zzb(BigInteger bigInteger) {
        this.zzb = bigInteger;
        return this;
    }

    public final zzhzd zzc(zzhzf zzhzfVar) {
        this.zzd = zzhzfVar;
        return this;
    }

    public final zzhzd zzd(zzhze zzhzeVar) {
        this.zzc = zzhzeVar;
        return this;
    }

    public final zzhzg zze() throws GeneralSecurityException {
        Integer num = this.zza;
        if (num == null) {
            j2b.m("key size is not set");
            return null;
        }
        if (this.zzb == null) {
            j2b.m("publicExponent is not set");
            return null;
        }
        if (this.zzc == null) {
            j2b.m("hash type is not set");
            return null;
        }
        if (this.zzd == null) {
            j2b.m("variant is not set");
            return null;
        }
        if (num.intValue() < 2048) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 2048 bits", this.zza));
        }
        BigInteger bigInteger = this.zzb;
        int iCompareTo = bigInteger.compareTo(zzhzg.zza);
        if (iCompareTo != 0) {
            if (iCompareTo < 0) {
                throw new InvalidAlgorithmParameterException("Public exponent must be at least 65537.");
            }
            if (bigInteger.mod(zze).equals(BigInteger.ZERO)) {
                throw new InvalidAlgorithmParameterException("Invalid public exponent");
            }
            if (bigInteger.compareTo(zzf) > 0) {
                throw new InvalidAlgorithmParameterException("Public exponent cannot be larger than 2^256.");
            }
        }
        return new zzhzg(this.zza.intValue(), this.zzb, this.zzd, this.zzc, null);
    }

    public /* synthetic */ zzhzd(byte[] bArr) {
    }
}
