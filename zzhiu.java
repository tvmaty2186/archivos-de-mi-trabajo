package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhiu {
    private zzhjc zza = null;
    private zzidz zzb = null;
    private Integer zzc = null;

    private zzhiu() {
    }

    public final zzhiu zza(zzhjc zzhjcVar) {
        this.zza = zzhjcVar;
        return this;
    }

    public final zzhiu zzb(zzidz zzidzVar) {
        this.zzb = zzidzVar;
        return this;
    }

    public final zzhiu zzc(Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzhiv zzd() throws GeneralSecurityException {
        zzidz zzidzVar;
        zzidx zzidxVarZzb;
        zzhjc zzhjcVar = this.zza;
        if (zzhjcVar == null || (zzidzVar = this.zzb) == null) {
            j2b.m("Cannot build without parameters and/or key material");
            return null;
        }
        if (zzhjcVar.zzc() != zzidzVar.zzd()) {
            j2b.m("Key size mismatch");
            return null;
        }
        if (zzhjcVar.zza() && this.zzc == null) {
            j2b.m("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!this.zza.zza() && this.zzc != null) {
            j2b.m("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        if (this.zza.zzd() == zzhjb.zzc) {
            zzidxVarZzb = zzhpo.zza;
        } else if (this.zza.zzd() == zzhjb.zzb) {
            zzidxVarZzb = zzhpo.zza(this.zzc.intValue());
        } else {
            if (this.zza.zzd() != zzhjb.zza) {
                j2b.h("Unknown AesGcmSivParameters.Variant: ".concat(String.valueOf(this.zza.zzd())));
                return null;
            }
            zzidxVarZzb = zzhpo.zzb(this.zzc.intValue());
        }
        return new zzhiv(this.zza, this.zzb, zzidxVarZzb, this.zzc, null);
    }

    public /* synthetic */ zzhiu(byte[] bArr) {
    }
}
