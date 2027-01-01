package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.zg0;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzagl implements zzaia {
    private final byte[] zza = new byte[4096];

    @Override // com.google.android.gms.internal.ads.zzaia
    public final int zzb(zzj zzjVar, int i2, boolean z, int i3) throws IOException {
        int iZza = zzjVar.zza(this.zza, 0, Math.min(4096, i2));
        if (iZza != -1) {
            return iZza;
        }
        if (z) {
            return -1;
        }
        zg0.g();
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public final void zzd(zzey zzeyVar, int i2, int i3) {
        zzeyVar.zzk(i2);
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public final void zzD(zzv zzvVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public final void zze(long j, int i2, int i3, int i4, @Nullable zzahz zzahzVar) {
    }
}
