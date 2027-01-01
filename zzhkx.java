package com.google.android.gms.internal.ads;

import defpackage.do3;
import defpackage.j2b;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhkx extends zzhhq {
    private final zzhkw zza;
    private final int zzb;

    private zzhkx(zzhkw zzhkwVar, int i2) {
        this.zza = zzhkwVar;
        this.zzb = i2;
    }

    public static zzhkx zzb(zzhkw zzhkwVar, int i2) throws GeneralSecurityException {
        if (i2 >= 8 && i2 <= 12) {
            return new zzhkx(zzhkwVar, i2);
        }
        j2b.m("Salt size must be between 8 and 12 bytes");
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhkx)) {
            return false;
        }
        zzhkx zzhkxVar = (zzhkx) obj;
        return zzhkxVar.zza == this.zza && zzhkxVar.zzb == this.zzb;
    }

    public final int hashCode() {
        return Objects.hash(zzhkx.class, this.zza, Integer.valueOf(this.zzb));
    }

    public final String toString() {
        String string = this.zza.toString();
        int length = string.length();
        int i2 = this.zzb;
        StringBuilder sb = new StringBuilder(length + 48 + String.valueOf(i2).length() + 1);
        do3.p(i2, "X-AES-GCM Parameters (variant: ", string, "salt_size_bytes: ", sb);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhgt
    public final boolean zza() {
        return this.zza != zzhkw.zzb;
    }

    public final zzhkw zzc() {
        return this.zza;
    }

    public final int zzd() {
        return this.zzb;
    }
}
