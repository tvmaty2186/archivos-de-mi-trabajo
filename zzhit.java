package com.google.android.gms.internal.ads;

import defpackage.do3;
import defpackage.js1;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhit extends zzhhq {
    private final int zza;
    private final int zzb = 12;
    private final int zzc = 16;
    private final zzhis zzd;

    public /* synthetic */ zzhit(int i2, int i3, int i4, zzhis zzhisVar, byte[] bArr) {
        this.zza = i2;
        this.zzd = zzhisVar;
    }

    public static zzhir zzb() {
        return new zzhir(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhit)) {
            return false;
        }
        zzhit zzhitVar = (zzhit) obj;
        return zzhitVar.zza == this.zza && zzhitVar.zzd == this.zzd;
    }

    public final int hashCode() {
        return Objects.hash(zzhit.class, Integer.valueOf(this.zza), 12, 16, this.zzd);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzd);
        int length = strValueOf.length();
        int length2 = String.valueOf(12).length();
        int length3 = String.valueOf(16).length();
        int i2 = this.zza;
        StringBuilder sb = new StringBuilder(js1.b(js1.c(length, 30, length2, 10, length3), 15, String.valueOf(i2).length(), 10));
        do3.p(i2, "AesGcm Parameters (variant: ", strValueOf, ", 12-byte IV, 16-byte tag, and ", sb);
        sb.append("-byte key)");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhgt
    public final boolean zza() {
        return this.zzd != zzhis.zzc;
    }

    public final int zzc() {
        return this.zza;
    }

    public final zzhis zzd() {
        return this.zzd;
    }
}
