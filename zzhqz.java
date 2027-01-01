package com.google.android.gms.internal.ads;

import defpackage.do3;
import defpackage.j2b;
import defpackage.js1;
import defpackage.v10;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhqz extends zzhrp {
    private final int zza;
    private final int zzb;
    private final zzhqy zzc;

    public /* synthetic */ zzhqz(int i2, int i3, zzhqy zzhqyVar, byte[] bArr) {
        this.zza = i2;
        this.zzb = i3;
        this.zzc = zzhqyVar;
    }

    public static zzhqx zzb() {
        return new zzhqx(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhqz)) {
            return false;
        }
        zzhqz zzhqzVar = (zzhqz) obj;
        return zzhqzVar.zza == this.zza && zzhqzVar.zze() == zze() && zzhqzVar.zzc == this.zzc;
    }

    public final int hashCode() {
        return Objects.hash(zzhqz.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), this.zzc);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzc);
        int length = strValueOf.length();
        int i2 = this.zzb;
        int length2 = String.valueOf(i2).length();
        int i3 = this.zza;
        StringBuilder sb = new StringBuilder(js1.c(length, 32, length2, 16, String.valueOf(i3).length()) + 10);
        do3.p(i2, "AES-CMAC Parameters (variant: ", strValueOf, ", ", sb);
        return v10.i(sb, "-byte tags, and ", i3, "-byte key)");
    }

    @Override // com.google.android.gms.internal.ads.zzhgt
    public final boolean zza() {
        return this.zzc != zzhqy.zzd;
    }

    public final int zzc() {
        return this.zza;
    }

    public final int zzd() {
        return this.zzb;
    }

    public final int zze() {
        zzhqy zzhqyVar = this.zzc;
        if (zzhqyVar == zzhqy.zzd) {
            return this.zzb;
        }
        if (zzhqyVar == zzhqy.zza || zzhqyVar == zzhqy.zzb || zzhqyVar == zzhqy.zzc) {
            return this.zzb + 5;
        }
        j2b.h("Unknown variant");
        return 0;
    }

    public final zzhqy zzf() {
        return this.zzc;
    }
}
