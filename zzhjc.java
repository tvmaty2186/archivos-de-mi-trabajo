package com.google.android.gms.internal.ads;

import defpackage.do3;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhjc extends zzhhq {
    private final int zza;
    private final zzhjb zzb;

    public /* synthetic */ zzhjc(int i2, zzhjb zzhjbVar, byte[] bArr) {
        this.zza = i2;
        this.zzb = zzhjbVar;
    }

    public static zzhja zzb() {
        return new zzhja(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhjc)) {
            return false;
        }
        zzhjc zzhjcVar = (zzhjc) obj;
        return zzhjcVar.zza == this.zza && zzhjcVar.zzb == this.zzb;
    }

    public final int hashCode() {
        return Objects.hash(zzhjc.class, Integer.valueOf(this.zza), this.zzb);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzb);
        int length = strValueOf.length();
        int i2 = this.zza;
        StringBuilder sb = new StringBuilder(length + 33 + String.valueOf(i2).length() + 10);
        do3.p(i2, "AesGcmSiv Parameters (variant: ", strValueOf, ", ", sb);
        sb.append("-byte key)");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhgt
    public final boolean zza() {
        return this.zzb != zzhjb.zzc;
    }

    public final int zzc() {
        return this.zza;
    }

    public final zzhjb zzd() {
        return this.zzb;
    }
}
