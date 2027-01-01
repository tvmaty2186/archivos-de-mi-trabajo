package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhht {
    private zzhic zza = null;
    private zzidz zzb = null;
    private zzidz zzc = null;
    private Integer zzd = null;

    private zzhht() {
    }

    public final zzhht zza(zzhic zzhicVar) {
        this.zza = zzhicVar;
        return this;
    }

    public final zzhht zzb(zzidz zzidzVar) {
        this.zzb = zzidzVar;
        return this;
    }

    public final zzhht zzc(zzidz zzidzVar) {
        this.zzc = zzidzVar;
        return this;
    }

    public final zzhht zzd(Integer num) {
        this.zzd = num;
        return this;
    }

    public final zzhhu zze() throws GeneralSecurityException {
        zzidx zzidxVarZzb;
        zzhic zzhicVar = this.zza;
        if (zzhicVar == null) {
            j2b.m("Cannot build without parameters");
            return null;
        }
        zzidz zzidzVar = this.zzb;
        if (zzidzVar == null || this.zzc == null) {
            j2b.m("Cannot build without key material");
            return null;
        }
        if (zzhicVar.zzc() != zzidzVar.zzd()) {
            j2b.m("AES key size mismatch");
            return null;
        }
        if (zzhicVar.zzd() != this.zzc.zzd()) {
            j2b.m("HMAC key size mismatch");
            return null;
        }
        if (this.zza.zza() && this.zzd == null) {
            j2b.m("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!this.zza.zza() && this.zzd != null) {
            j2b.m("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        if (this.zza.zzg() == zzhib.zzc) {
            zzidxVarZzb = zzhpo.zza;
        } else if (this.zza.zzg() == zzhib.zzb) {
            zzidxVarZzb = zzhpo.zza(this.zzd.intValue());
        } else {
            if (this.zza.zzg() != zzhib.zza) {
                j2b.h("Unknown AesCtrHmacAeadParameters.Variant: ".concat(String.valueOf(this.zza.zzg())));
                return null;
            }
            zzidxVarZzb = zzhpo.zzb(this.zzd.intValue());
        }
        return new zzhhu(this.zza, this.zzb, this.zzc, zzidxVarZzb, this.zzd, null);
    }

    public /* synthetic */ zzhht(byte[] bArr) {
    }
}
