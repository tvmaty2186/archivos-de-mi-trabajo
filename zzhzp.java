package com.google.android.gms.internal.ads;

import com.cicada.player.utils.webVtt.VttCssStyle;
import defpackage.j2b;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhzp {
    private static final BigInteger zzg;
    private static final BigInteger zzh;
    private Integer zza = null;
    private BigInteger zzb = zzhzs.zza;
    private zzhzq zzc = null;
    private zzhzq zzd = null;
    private Integer zze = null;
    private zzhzr zzf = zzhzr.zzd;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
        zzg = bigIntegerValueOf;
        zzh = bigIntegerValueOf.pow(256);
    }

    private zzhzp() {
    }

    public final zzhzp zza(int i2) {
        this.zza = Integer.valueOf(i2);
        return this;
    }

    public final zzhzp zzb(BigInteger bigInteger) {
        this.zzb = bigInteger;
        return this;
    }

    public final zzhzp zzc(zzhzr zzhzrVar) {
        this.zzf = zzhzrVar;
        return this;
    }

    public final zzhzp zzd(zzhzq zzhzqVar) {
        this.zzc = zzhzqVar;
        return this;
    }

    public final zzhzp zze(zzhzq zzhzqVar) {
        this.zzd = zzhzqVar;
        return this;
    }

    public final zzhzp zzf(int i2) throws GeneralSecurityException {
        if (i2 < 0) {
            throw new GeneralSecurityException(String.format("Invalid salt length in bytes %d; salt length must be positive", Integer.valueOf(i2)));
        }
        this.zze = Integer.valueOf(i2);
        return this;
    }

    public final zzhzs zzg() throws GeneralSecurityException {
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
            j2b.m("signature hash type is not set");
            return null;
        }
        if (this.zzd == null) {
            j2b.m("mgf1 hash type is not set");
            return null;
        }
        if (this.zzf == null) {
            j2b.m("variant is not set");
            return null;
        }
        if (this.zze == null) {
            j2b.m("salt length is not set");
            return null;
        }
        if (num.intValue() < 2048) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least %d bits", this.zza, Integer.valueOf(VttCssStyle.STYLE_HAS_SHADOW_WIDTH)));
        }
        if (this.zzc != this.zzd) {
            j2b.m("MGF1 hash is different from signature hash");
            return null;
        }
        BigInteger bigInteger = this.zzb;
        int iCompareTo = bigInteger.compareTo(zzhzs.zza);
        if (iCompareTo != 0) {
            if (iCompareTo < 0) {
                throw new InvalidAlgorithmParameterException("Public exponent must be at least 65537.");
            }
            if (bigInteger.mod(zzg).equals(BigInteger.ZERO)) {
                throw new InvalidAlgorithmParameterException("Invalid public exponent");
            }
            if (bigInteger.compareTo(zzh) > 0) {
                throw new InvalidAlgorithmParameterException("Public exponent cannot be larger than 2^256.");
            }
        }
        return new zzhzs(this.zza.intValue(), this.zzb, this.zzf, this.zzc, this.zzd, this.zze.intValue(), null);
    }

    public /* synthetic */ zzhzp(byte[] bArr) {
    }
}
