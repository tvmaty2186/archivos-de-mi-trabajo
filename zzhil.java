package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhil {
    private zzhit zza = null;
    private zzidz zzb = null;
    private Integer zzc = null;

    private zzhil() {
    }

    public final zzhil zza(zzhit zzhitVar) {
        this.zza = zzhitVar;
        return this;
    }

    public final zzhil zzb(zzidz zzidzVar) {
        this.zzb = zzidzVar;
        return this;
    }

    public final zzhil zzc(Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzhim zzd() throws GeneralSecurityException {
        zzidz zzidzVar;
        zzidx zzidxVarZzb;
        zzhit zzhitVar = this.zza;
        if (zzhitVar == null || (zzidzVar = this.zzb) == null) {
            j2b.m("Cannot build without parameters and/or key material");
            return null;
        }
        if (zzhitVar.zzc() != zzidzVar.zzd()) {
            j2b.m("Key size mismatch");
            return null;
        }
        if (zzhitVar.zza() && this.zzc == null) {
            j2b.m("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!this.zza.zza() && this.zzc != null) {
            j2b.m("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        if (this.zza.zzd() == zzhis.zzc) {
            zzidxVarZzb = zzhpo.zza;
        } else if (this.zza.zzd() == zzhis.zzb) {
            zzidxVarZzb = zzhpo.zza(this.zzc.intValue());
        } else {
            if (this.zza.zzd() != zzhis.zza) {
                j2b.h("Unknown AesGcmParameters.Variant: ".concat(String.valueOf(this.zza.zzd())));
                return null;
            }
            zzidxVarZzb = zzhpo.zzb(this.zzc.intValue());
        }
        return new zzhim(this.zza, this.zzb, zzidxVarZzb, this.zzc, null);
    }

    public /* synthetic */ zzhil(byte[] bArr) {
    }
}
