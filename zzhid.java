package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhid {
    private zzhik zza = null;
    private zzidz zzb = null;
    private Integer zzc = null;

    private zzhid() {
    }

    public final zzhid zza(zzhik zzhikVar) {
        this.zza = zzhikVar;
        return this;
    }

    public final zzhid zzb(zzidz zzidzVar) {
        this.zzb = zzidzVar;
        return this;
    }

    public final zzhid zzc(Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzhie zzd() throws GeneralSecurityException {
        zzidz zzidzVar;
        zzidx zzidxVarZzb;
        zzhik zzhikVar = this.zza;
        if (zzhikVar == null || (zzidzVar = this.zzb) == null) {
            j2b.m("Cannot build without parameters and/or key material");
            return null;
        }
        if (zzhikVar.zzc() != zzidzVar.zzd()) {
            j2b.m("Key size mismatch");
            return null;
        }
        if (zzhikVar.zza() && this.zzc == null) {
            j2b.m("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!this.zza.zza() && this.zzc != null) {
            j2b.m("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        if (this.zza.zze() == zzhij.zzc) {
            zzidxVarZzb = zzhpo.zza;
        } else if (this.zza.zze() == zzhij.zzb) {
            zzidxVarZzb = zzhpo.zza(this.zzc.intValue());
        } else {
            if (this.zza.zze() != zzhij.zza) {
                j2b.h("Unknown AesEaxParameters.Variant: ".concat(String.valueOf(this.zza.zze())));
                return null;
            }
            zzidxVarZzb = zzhpo.zzb(this.zzc.intValue());
        }
        return new zzhie(this.zza, this.zzb, zzidxVarZzb, this.zzc, null);
    }

    public /* synthetic */ zzhid(byte[] bArr) {
    }
}
