package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhxn {
    private zzhxk zza = null;
    private ECPoint zzb = null;
    private Integer zzc = null;

    private zzhxn() {
    }

    public final zzhxn zza(zzhxk zzhxkVar) {
        this.zza = zzhxkVar;
        return this;
    }

    public final zzhxn zzb(ECPoint eCPoint) {
        this.zzb = eCPoint;
        return this;
    }

    public final zzhxn zzc(Integer num) {
        this.zzc = num;
        return this;
    }

    public final zzhxo zzd() throws GeneralSecurityException {
        zzidx zzidxVarZza;
        zzhxk zzhxkVar = this.zza;
        if (zzhxkVar == null) {
            j2b.m("Cannot build without parameters");
            return null;
        }
        ECPoint eCPoint = this.zzb;
        if (eCPoint == null) {
            j2b.m("Cannot build without public point");
            return null;
        }
        zzhoc.zza(eCPoint, zzhxkVar.zzd().zza().getCurve());
        if (this.zza.zza() && this.zzc == null) {
            j2b.m("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!this.zza.zza() && this.zzc != null) {
            j2b.m("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        if (this.zza.zzf() == zzhxj.zzd) {
            zzidxVarZza = zzhpo.zza;
        } else if (this.zza.zzf() == zzhxj.zzc || this.zza.zzf() == zzhxj.zzb) {
            zzidxVarZza = zzhpo.zza(this.zzc.intValue());
        } else {
            if (this.zza.zzf() != zzhxj.zza) {
                j2b.h("Unknown EcdsaParameters.Variant: ".concat(this.zza.zzf().toString()));
                return null;
            }
            zzidxVarZza = zzhpo.zzb(this.zzc.intValue());
        }
        return new zzhxo(this.zza, this.zzb, zzidxVarZza, this.zzc, null);
    }

    public /* synthetic */ zzhxn(byte[] bArr) {
    }
}
