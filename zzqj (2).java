package com.google.android.gms.internal.pal;

import defpackage.dv9;
import defpackage.j2b;
import defpackage.k5c;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzqj extends zzqu {
    private final int zza;
    private final zzqi zzb;

    private zzqj(int i2, zzqi zzqiVar) {
        this.zza = i2;
        this.zzb = zzqiVar;
    }

    public static zzqj zzb(int i2, zzqi zzqiVar) throws GeneralSecurityException {
        if (i2 < 10 || i2 > 16) {
            throw new GeneralSecurityException(dv9.h("Invalid tag size for AesCmacParameters: ", i2));
        }
        return new zzqj(i2, zzqiVar);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzqj)) {
            return false;
        }
        zzqj zzqjVar = (zzqj) obj;
        return zzqjVar.zza() == zza() && zzqjVar.zzb == this.zzb;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.zza), this.zzb});
    }

    public final String toString() {
        return k5c.h(this.zza, "AES-CMAC Parameters (variant: ", this.zzb.toString(), ", ", "-byte tags)");
    }

    public final int zza() {
        zzqi zzqiVar = this.zzb;
        if (zzqiVar == zzqi.zzd) {
            return this.zza;
        }
        if (zzqiVar == zzqi.zza) {
            return this.zza + 5;
        }
        if (zzqiVar == zzqi.zzb) {
            return this.zza + 5;
        }
        if (zzqiVar == zzqi.zzc) {
            return this.zza + 5;
        }
        j2b.h("Unknown variant");
        return 0;
    }

    public final boolean zzc() {
        return this.zzb != zzqi.zzd;
    }
}
