package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgym extends zzgyo {
    public zzgym() {
        super(null);
    }

    public static final zzgyo zzf(int i2) {
        if (i2 < 0) {
            return zzgyo.zzb;
        }
        return i2 > 0 ? zzgyo.zzc : zzgyo.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgyo
    public final zzgyo zza(Object obj, Object obj2, Comparator comparator) {
        return zzf(comparator.compare(obj, obj2));
    }

    @Override // com.google.android.gms.internal.ads.zzgyo
    public final zzgyo zzb(int i2, int i3) {
        return zzf(Integer.compare(i2, i3));
    }

    @Override // com.google.android.gms.internal.ads.zzgyo
    public final zzgyo zzc(boolean z, boolean z2) {
        return zzf(Boolean.compare(z2, z));
    }

    @Override // com.google.android.gms.internal.ads.zzgyo
    public final zzgyo zzd(boolean z, boolean z2) {
        return zzf(Boolean.compare(z, z2));
    }

    @Override // com.google.android.gms.internal.ads.zzgyo
    public final int zze() {
        return 0;
    }
}
