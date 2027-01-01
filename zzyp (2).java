package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzyp extends zzahe {
    private final zzzl zza;
    private final zzagl zzb;
    private final AtomicBoolean zzc;

    public zzyp(zzzl zzzlVar) {
        super(zzzlVar);
        this.zza = zzzlVar;
        this.zzb = new zzagl();
        this.zzc = new AtomicBoolean(false);
    }

    private final zzaia zzi() {
        return this.zzc.get() ? this.zzb : this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzahe, com.google.android.gms.internal.ads.zzaia
    public final int zza(zzj zzjVar, int i2, boolean z) throws IOException {
        return zzi().zza(zzjVar, i2, z);
    }

    @Override // com.google.android.gms.internal.ads.zzahe, com.google.android.gms.internal.ads.zzaia
    public final int zzb(zzj zzjVar, int i2, boolean z, int i3) throws IOException {
        return zzi().zzb(zzjVar, i2, z, 0);
    }

    @Override // com.google.android.gms.internal.ads.zzahe, com.google.android.gms.internal.ads.zzaia
    public final void zzc(zzey zzeyVar, int i2) {
        zzi().zzc(zzeyVar, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzahe, com.google.android.gms.internal.ads.zzaia
    public final void zzd(zzey zzeyVar, int i2, int i3) {
        zzi().zzd(zzeyVar, i2, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzahe, com.google.android.gms.internal.ads.zzaia
    public final void zze(long j, int i2, int i3, int i4, @Nullable zzahz zzahzVar) {
        zzi().zze(j, i2, i3, i4, zzahzVar);
    }

    public final void zzf(boolean z) {
        this.zzc.set(!z);
        if (z) {
            return;
        }
        this.zza.zzB();
    }

    public final boolean zzg() {
        return !this.zzc.get();
    }
}
