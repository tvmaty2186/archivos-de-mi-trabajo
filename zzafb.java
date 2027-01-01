package com.google.ads.interactivemedia.v3.internal;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzafb extends zzafd {
    public zzafb(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafd
    public final void zza(Object obj, long j, byte b) {
        if (zzafe.zzb) {
            zzafe.zzD(obj, j, b);
        } else {
            zzafe.zzE(obj, j, b);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafd
    public final boolean zzb(Object obj, long j) {
        return zzafe.zzb ? zzafe.zzu(obj, j) : zzafe.zzv(obj, j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafd
    public final void zzc(Object obj, long j, boolean z) {
        if (zzafe.zzb) {
            zzafe.zzD(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            zzafe.zzE(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafd
    public final float zzd(Object obj, long j) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafd
    public final void zze(Object obj, long j, float f) {
        this.zza.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafd
    public final double zzf(Object obj, long j) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzafd
    public final void zzg(Object obj, long j, double d) {
        this.zza.putLong(obj, j, Double.doubleToLongBits(d));
    }
}
