package com.google.android.gms.internal.ads;

import defpackage.ij6;
import defpackage.j2b;
import defpackage.jl5;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhjd extends zzhhp {
    private final zzhji zza;
    private final zzidz zzb;
    private final zzidx zzc;
    private final Integer zzd;

    private zzhjd(zzhji zzhjiVar, zzidz zzidzVar, zzidx zzidxVar, Integer num) {
        this.zza = zzhjiVar;
        this.zzb = zzidzVar;
        this.zzc = zzidxVar;
        this.zzd = num;
    }

    public static zzhjd zzd(zzhjh zzhjhVar, zzidz zzidzVar, Integer num) throws GeneralSecurityException {
        zzidx zzidxVarZzb;
        zzhjh zzhjhVar2 = zzhjh.zzc;
        if (zzhjhVar != zzhjhVar2 && num == null) {
            String string = zzhjhVar.toString();
            throw new GeneralSecurityException(ij6.q(new StringBuilder(string.length() + 62), "For given Variant ", string, " the value of idRequirement must be non-null"));
        }
        if (zzhjhVar == zzhjhVar2 && num != null) {
            j2b.m("For given Variant NO_PREFIX the value of idRequirement must be null");
            return null;
        }
        if (zzidzVar.zzd() != 32) {
            int iZzd = zzidzVar.zzd();
            throw new GeneralSecurityException(jl5.j(new StringBuilder(String.valueOf(iZzd).length() + 74), "ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not ", iZzd));
        }
        zzhji zzhjiVarZzb = zzhji.zzb(zzhjhVar);
        if (zzhjiVarZzb.zzc() == zzhjhVar2) {
            zzidxVarZzb = zzhpo.zza;
        } else if (zzhjiVarZzb.zzc() == zzhjh.zzb) {
            zzidxVarZzb = zzhpo.zza(num.intValue());
        } else {
            if (zzhjiVarZzb.zzc() != zzhjh.zza) {
                j2b.h("Unknown Variant: ".concat(zzhjiVarZzb.zzc().toString()));
                return null;
            }
            zzidxVarZzb = zzhpo.zzb(num.intValue());
        }
        return new zzhjd(zzhjiVarZzb, zzidzVar, zzidxVarZzb, num);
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

    public final zzhji zzf() {
        return this.zza;
    }
}
