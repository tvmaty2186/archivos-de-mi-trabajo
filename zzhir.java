package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhir {
    private Integer zza = null;
    private Integer zzb = null;
    private Integer zzc = null;
    private zzhis zzd = zzhis.zzc;

    private zzhir() {
    }

    public final zzhir zza(int i2) throws GeneralSecurityException {
        if (i2 != 16 && i2 != 24 && i2 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i2)));
        }
        this.zza = Integer.valueOf(i2);
        return this;
    }

    public final zzhir zzb(int i2) throws GeneralSecurityException {
        this.zzb = 12;
        return this;
    }

    public final zzhir zzc(int i2) throws GeneralSecurityException {
        this.zzc = 16;
        return this;
    }

    public final zzhir zzd(zzhis zzhisVar) {
        this.zzd = zzhisVar;
        return this;
    }

    public final zzhit zze() throws GeneralSecurityException {
        Integer num = this.zza;
        if (num == null) {
            j2b.m("Key size is not set");
            return null;
        }
        if (this.zzd == null) {
            j2b.m("Variant is not set");
            return null;
        }
        if (this.zzb == null) {
            j2b.m("IV size is not set");
            return null;
        }
        if (this.zzc == null) {
            j2b.m("Tag size is not set");
            return null;
        }
        int iIntValue = num.intValue();
        this.zzb.getClass();
        this.zzc.getClass();
        return new zzhit(iIntValue, 12, 16, this.zzd, null);
    }

    public /* synthetic */ zzhir(byte[] bArr) {
    }
}
