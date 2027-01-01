package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhqr {
    private zzhqz zza = null;
    private zzidz zzb = null;
    private Integer zzc = null;

    private zzhqr() {
    }

    public final zzhqr zza(zzhqz zzhqzVar) {
        this.zza = zzhqzVar;
        return this;
    }

    public final zzhqr zzb(zzidz zzidzVar) throws GeneralSecurityException {
        this.zzb = zzidzVar;
        return this;
    }

    public final zzhqr zzc(Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzhqs zzd() throws GeneralSecurityException {
        zzidz zzidzVar;
        zzidx zzidxVarZza;
        zzhqz zzhqzVar = this.zza;
        if (zzhqzVar == null || (zzidzVar = this.zzb) == null) {
            j2b.m("Cannot build without parameters and/or key material");
            return null;
        }
        if (zzhqzVar.zzc() != zzidzVar.zzd()) {
            j2b.m("Key size mismatch");
            return null;
        }
        if (zzhqzVar.zza() && this.zzc == null) {
            j2b.m("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!this.zza.zza() && this.zzc != null) {
            j2b.m("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        if (this.zza.zzf() == zzhqy.zzd) {
            zzidxVarZza = zzhpo.zza;
        } else if (this.zza.zzf() == zzhqy.zzc || this.zza.zzf() == zzhqy.zzb) {
            zzidxVarZza = zzhpo.zza(this.zzc.intValue());
        } else {
            if (this.zza.zzf() != zzhqy.zza) {
                j2b.h("Unknown AesCmacParametersParameters.Variant: ".concat(String.valueOf(this.zza.zzf())));
                return null;
            }
            zzidxVarZza = zzhpo.zzb(this.zzc.intValue());
        }
        return new zzhqs(this.zza, this.zzb, zzidxVarZza, this.zzc, null);
    }

    public /* synthetic */ zzhqr(byte[] bArr) {
    }
}
