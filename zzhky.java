package com.google.android.gms.internal.ads;

import defpackage.ij6;
import defpackage.j2b;
import defpackage.jl5;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhky extends zzhhp {
    private final zzhle zza;
    private final zzidz zzb;
    private final zzidx zzc;
    private final Integer zzd;

    private zzhky(zzhle zzhleVar, zzidz zzidzVar, zzidx zzidxVar, Integer num) {
        this.zza = zzhleVar;
        this.zzb = zzidzVar;
        this.zzc = zzidxVar;
        this.zzd = num;
    }

    public static zzhky zzd(zzhld zzhldVar, zzidz zzidzVar, Integer num) throws GeneralSecurityException {
        zzidx zzidxVarZzb;
        zzhld zzhldVar2 = zzhld.zzc;
        if (zzhldVar != zzhldVar2 && num == null) {
            String string = zzhldVar.toString();
            throw new GeneralSecurityException(ij6.q(new StringBuilder(string.length() + 62), "For given Variant ", string, " the value of idRequirement must be non-null"));
        }
        if (zzhldVar == zzhldVar2 && num != null) {
            j2b.m("For given Variant NO_PREFIX the value of idRequirement must be null");
            return null;
        }
        if (zzidzVar.zzd() != 32) {
            int iZzd = zzidzVar.zzd();
            throw new GeneralSecurityException(jl5.j(new StringBuilder(String.valueOf(iZzd).length() + 75), "XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not ", iZzd));
        }
        zzhle zzhleVarZzb = zzhle.zzb(zzhldVar);
        if (zzhleVarZzb.zzc() == zzhldVar2) {
            zzidxVarZzb = zzhpo.zza;
        } else if (zzhleVarZzb.zzc() == zzhld.zzb) {
            zzidxVarZzb = zzhpo.zza(num.intValue());
        } else {
            if (zzhleVarZzb.zzc() != zzhld.zza) {
                j2b.h("Unknown Variant: ".concat(zzhleVarZzb.zzc().toString()));
                return null;
            }
            zzidxVarZzb = zzhpo.zzb(num.intValue());
        }
        return new zzhky(zzhleVarZzb, zzidzVar, zzidxVarZzb, num);
    }

    @Override // com.google.android.gms.internal.ads.zzhhp, com.google.android.gms.internal.ads.zzhgc
    public final /* synthetic */ zzhgt zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzhgc
    public final Integer zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzhhp
    public final zzidx zzc() {
        return this.zzc;
    }

    public final zzidz zze() {
        return this.zzb;
    }

    public final zzhle zzf() {
        return this.zza;
    }
}
