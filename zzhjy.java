package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhjy extends zzhhp {
    private final zzhkc zza;
    private final zzidx zzb;
    private final Integer zzc;

    private zzhjy(zzhkc zzhkcVar, zzidx zzidxVar, Integer num) {
        this.zza = zzhkcVar;
        this.zzb = zzidxVar;
        this.zzc = num;
    }

    public static zzhjy zzd(zzhkc zzhkcVar, Integer num) throws GeneralSecurityException {
        zzidx zzidxVarZzb;
        if (zzhkcVar.zzc() == zzhkb.zzb) {
            if (num != null) {
                j2b.m("For given Variant NO_PREFIX the value of idRequirement must be null");
                return null;
            }
            zzidxVarZzb = zzhpo.zza;
        } else {
            if (zzhkcVar.zzc() != zzhkb.zza) {
                throw new GeneralSecurityException("Unknown Variant: ".concat(String.valueOf(zzhkcVar.zzc())));
            }
            if (num == null) {
                j2b.m("For given Variant TINK the value of idRequirement must be non-null");
                return null;
            }
            zzidxVarZzb = zzhpo.zzb(num.intValue());
        }
        return new zzhjy(zzhkcVar, zzidxVarZzb, num);
    }

    @Override // com.google.android.gms.internal.ads.zzhhp, com.google.android.gms.internal.ads.zzhgc
    public final /* synthetic */ zzhgt zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzhgc
    public final Integer zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzhhp
    public final zzidx zzc() {
        return this.zzb;
    }

    public final zzhkc zze() {
        return this.zza;
    }
}
