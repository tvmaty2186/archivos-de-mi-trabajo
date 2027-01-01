package com.google.android.gms.internal.ads;

import defpackage.do3;
import defpackage.js1;
import defpackage.v10;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhik extends zzhhq {
    private final int zza;
    private final int zzb;
    private final int zzc = 16;
    private final zzhij zzd;

    public /* synthetic */ zzhik(int i2, int i3, int i4, zzhij zzhijVar, byte[] bArr) {
        this.zza = i2;
        this.zzb = i3;
        this.zzd = zzhijVar;
    }

    public static zzhii zzb() {
        return new zzhii(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhik)) {
            return false;
        }
        zzhik zzhikVar = (zzhik) obj;
        return zzhikVar.zza == this.zza && zzhikVar.zzb == this.zzb && zzhikVar.zzd == this.zzd;
    }

    public final int hashCode() {
        return Objects.hash(zzhik.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), 16, this.zzd);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzd);
        int length = strValueOf.length();
        int i2 = this.zzb;
        int length2 = String.valueOf(i2).length();
        int length3 = String.valueOf(16).length();
        int i3 = this.zza;
        StringBuilder sb = new StringBuilder(js1.b(js1.c(length, 30, length2, 10, length3), 15, String.valueOf(i3).length(), 10));
        do3.p(i2, "AesEax Parameters (variant: ", strValueOf, ", ", sb);
        return v10.i(sb, "-byte IV, 16-byte tag, and ", i3, "-byte key)");
    }

    @Override // com.google.android.gms.internal.ads.zzhgt
    public final boolean zza() {
        return this.zzd != zzhij.zzc;
    }

    public final int zzc() {
        return this.zza;
    }

    public final int zzd() {
        return this.zzb;
    }

    public final zzhij zze() {
        return this.zzd;
    }
}
