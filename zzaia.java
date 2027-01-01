package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public interface zzaia {
    void zzD(zzv zzvVar);

    default int zza(zzj zzjVar, int i2, boolean z) throws IOException {
        return zzb(zzjVar, i2, z, 0);
    }

    int zzb(zzj zzjVar, int i2, boolean z, int i3) throws IOException;

    default void zzc(zzey zzeyVar, int i2) {
        zzd(zzeyVar, i2, 0);
    }

    void zzd(zzey zzeyVar, int i2, int i3);

    void zze(long j, int i2, int i3, int i4, @Nullable zzahz zzahzVar);

    default void zzU(long j) {
    }
}
