package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhrc {
    private zzhrm zza = null;
    private zzidz zzb = null;
    private Integer zzc = null;

    private zzhrc() {
    }

    public final zzhrc zza(zzhrm zzhrmVar) {
        this.zza = zzhrmVar;
        return this;
    }

    public final zzhrc zzb(zzidz zzidzVar) {
        this.zzb = zzidzVar;
        return this;
    }

    public final zzhrc zzc(Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzhrd zzd() throws GeneralSecurityException {
        zzidz zzidzVar;
        zzidx zzidxVarZza;
        zzhrm zzhrmVar = this.zza;
        if (zzhrmVar == null || (zzidzVar = this.zzb) == null) {
            j2b.m("Cannot build without parameters and/or key material");
            return null;
        }
        if (zzhrmVar.zzc() != zzidzVar.zzd()) {
            j2b.m("Key size mismatch");
            return null;
        }
        if (zzhrmVar.zza() && this.zzc == null) {
            j2b.m("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!this.zza.zza() && this.zzc != null) {
            j2b.m("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        if (this.zza.zzf() == zzhrl.zzd) {
            zzidxVarZza = zzhpo.zza;
        } else if (this.zza.zzf() == zzhrl.zzc || this.zza.zzf() == zzhrl.zzb) {
            zzidxVarZza = zzhpo.zza(this.zzc.intValue());
        } else {
            if (this.zza.zzf() != zzhrl.zza) {
                j2b.h("Unknown HmacParameters.Variant: ".concat(String.valueOf(this.zza.zzf())));
                return null;
            }
            zzidxVarZza = zzhpo.zzb(this.zzc.intValue());
        }
        return new zzhrd(this.zza, this.zzb, zzidxVarZza, this.zzc, null);
    }

    public /* synthetic */ zzhrc(byte[] bArr) {
    }
}
