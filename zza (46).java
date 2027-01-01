package com.google.ads.interactivemedia.v3.api.player;

import defpackage.do3;
import defpackage.ij6;
import defpackage.js1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zza extends zzb {
    private final long zza;
    private final long zzb;
    private final long zzc;

    public zza(long j, long j2, long j3) {
        this.zza = j;
        this.zzb = j2;
        this.zzc = j3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzb) {
            zzb zzbVar = (zzb) obj;
            if (this.zza == zzbVar.zza() && this.zzb == zzbVar.zzb() && this.zzc == zzbVar.zzc()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.zzc;
        long j2 = this.zza;
        int i2 = (int) (j2 ^ (j2 >>> 32));
        long j3 = this.zzb;
        return ((int) (j ^ (j >>> 32))) ^ ((((i2 ^ 1000003) * 1000003) ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003);
    }

    public final String toString() {
        long j = this.zza;
        int length = String.valueOf(j).length();
        long j2 = this.zzb;
        int length2 = String.valueOf(j2).length();
        long j3 = this.zzc;
        StringBuilder sb = new StringBuilder(js1.c(length, 77, length2, 20, String.valueOf(j3).length()) + 1);
        ij6.y(sb, j, "PlaybackMeasurements{collectorInitializationTimeMs=", ", playbackRequestedTimeMs=");
        sb.append(j2);
        return do3.l(sb, j3, ", readyToPlayTimeMs=", "}");
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.zzb
    public final long zza() {
        return this.zza;
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.zzb
    public final long zzb() {
        return this.zzb;
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.zzb
    public final long zzc() {
        return this.zzc;
    }
}
