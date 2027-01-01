package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.jl5;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhqx {
    private Integer zza = null;
    private Integer zzb = null;
    private zzhqy zzc = zzhqy.zzd;

    private zzhqx() {
    }

    public final zzhqx zza(int i2) throws GeneralSecurityException {
        if (i2 != 16 && i2 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i2 * 8)));
        }
        this.zza = Integer.valueOf(i2);
        return this;
    }

    public final zzhqx zzb(int i2) throws GeneralSecurityException {
        if (i2 < 10 || i2 > 16) {
            throw new GeneralSecurityException(jl5.j(new StringBuilder(String.valueOf(i2).length() + 40), "Invalid tag size for AesCmacParameters: ", i2));
        }
        this.zzb = Integer.valueOf(i2);
        return this;
    }

    public final zzhqx zzc(zzhqy zzhqyVar) {
        this.zzc = zzhqyVar;
        return this;
    }

    public final zzhqz zzd() throws GeneralSecurityException {
        Integer num = this.zza;
        byte[] bArr = null;
        if (num == null) {
            j2b.m("key size not set");
            return null;
        }
        if (this.zzb == null) {
            j2b.m("tag size not set");
            return null;
        }
        if (this.zzc != null) {
            return new zzhqz(num.intValue(), this.zzb.intValue(), this.zzc, bArr);
        }
        j2b.m("variant not set");
        return null;
    }

    public /* synthetic */ zzhqx(byte[] bArr) {
    }
}
