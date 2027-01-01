package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.k5c;
import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhzj {
    private zzhzg zza = null;
    private BigInteger zzb = null;
    private Integer zzc = null;

    private zzhzj() {
    }

    public final zzhzj zza(zzhzg zzhzgVar) {
        this.zza = zzhzgVar;
        return this;
    }

    public final zzhzj zzb(BigInteger bigInteger) {
        this.zzb = bigInteger;
        return this;
    }

    public final zzhzj zzc(Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzhzk zzd() throws GeneralSecurityException {
        zzidx zzidxVarZza;
        if (this.zza == null) {
            j2b.m("Cannot build without parameters");
            return null;
        }
        BigInteger bigInteger = this.zzb;
        if (bigInteger == null) {
            j2b.m("Cannot build without modulus");
            return null;
        }
        int iBitLength = bigInteger.bitLength();
        int iZzc = this.zza.zzc();
        if (iBitLength != iZzc) {
            throw new GeneralSecurityException(k5c.g(iBitLength, iZzc, "Got modulus size ", ", but parameters requires modulus size ", new StringBuilder(String.valueOf(iBitLength).length() + 56 + String.valueOf(iZzc).length())));
        }
        if (this.zza.zza() && this.zzc == null) {
            j2b.m("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!this.zza.zza() && this.zzc != null) {
            j2b.m("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        if (this.zza.zze() == zzhzf.zzd) {
            zzidxVarZza = zzhpo.zza;
        } else if (this.zza.zze() == zzhzf.zzc || this.zza.zze() == zzhzf.zzb) {
            zzidxVarZza = zzhpo.zza(this.zzc.intValue());
        } else {
            if (this.zza.zze() != zzhzf.zza) {
                j2b.h("Unknown RsaSsaPkcs1Parameters.Variant: ".concat(String.valueOf(this.zza.zze())));
                return null;
            }
            zzidxVarZza = zzhpo.zzb(this.zzc.intValue());
        }
        return new zzhzk(this.zza, this.zzb, zzidxVarZza, this.zzc, null);
    }

    public /* synthetic */ zzhzj(byte[] bArr) {
    }
}
