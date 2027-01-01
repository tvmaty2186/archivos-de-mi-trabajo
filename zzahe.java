package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zzahe implements zzaia {
    private final zzaia zza;

    public zzahe(zzaia zzaiaVar) {
        this.zza = zzaiaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public final void zzD(zzv zzvVar) {
        this.zza.zzD(zzvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public int zza(zzj zzjVar, int i2, boolean z) throws IOException {
        return this.zza.zzb(zzjVar, i2, z, 0);
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public int zzb(zzj zzjVar, int i2, boolean z, int i3) throws IOException {
        return this.zza.zzb(zzjVar, i2, z, 0);
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public void zzc(zzey zzeyVar, int i2) {
        this.zza.zzd(zzeyVar, i2, 0);
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public void zzd(zzey zzeyVar, int i2, int i3) {
        this.zza.zzd(zzeyVar, i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public void zze(long j, int i2, int i3, int i4, @Nullable zzahz zzahzVar) {
        this.zza.zze(j, i2, i3, i4, zzahzVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public final void zzU(long j) {
    }
}
