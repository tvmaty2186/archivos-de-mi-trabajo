package com.google.android.gms.internal.ads;

import defpackage.j2b;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhjq extends zzhhp {
    private final zzhjs zza;
    private final zzidx zzb;
    private final Integer zzc;

    private zzhjq(zzhjs zzhjsVar, zzidx zzidxVar, Integer num) {
        this.zza = zzhjsVar;
        this.zzb = zzidxVar;
        this.zzc = num;
    }

    public static zzhjq zzd(zzhjs zzhjsVar, Integer num) throws GeneralSecurityException {
        zzidx zzidxVarZza;
        if (zzhjsVar.zzd() == zzhjr.zza) {
            if (num == null) {
                j2b.m("For given Variant TINK the value of idRequirement must be non-null");
                return null;
            }
            zzidxVarZza = zzidx.zza(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        } else {
            if (zzhjsVar.zzd() != zzhjr.zzb) {
                throw new GeneralSecurityException("Unknown Variant: ".concat(zzhjsVar.zzd().toString()));
            }
            if (num != null) {
                j2b.m("For given Variant NO_PREFIX the value of idRequirement must be null");
                return null;
            }
            zzidxVarZza = zzidx.zza(new byte[0]);
        }
        return new zzhjq(zzhjsVar, zzidxVarZza, num);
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

    public final zzhjs zze() {
        return this.zza;
    }
}
