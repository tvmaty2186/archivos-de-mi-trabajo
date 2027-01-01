package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzho implements zzhw {
    private final boolean zza;
    private final ArrayList zzb = new ArrayList(1);
    private int zzc;

    @Nullable
    private zzia zzd;

    public zzho(boolean z) {
        this.zza = z;
    }

    @Override // com.google.android.gms.internal.ads.zzhw
    public final void zze(zziu zziuVar) {
        zziuVar.getClass();
        ArrayList arrayList = this.zzb;
        if (arrayList.contains(zziuVar)) {
            return;
        }
        arrayList.add(zziuVar);
        this.zzc++;
    }

    public final void zzf(zzia zziaVar) {
        for (int i2 = 0; i2 < this.zzc; i2++) {
            ((zziu) this.zzb.get(i2)).zza(this, zziaVar, this.zza);
        }
    }

    public final void zzg(zzia zziaVar) {
        this.zzd = zziaVar;
        for (int i2 = 0; i2 < this.zzc; i2++) {
            ((zziu) this.zzb.get(i2)).zzb(this, zziaVar, this.zza);
        }
    }

    public final void zzh(int i2) {
        zzia zziaVar = this.zzd;
        String str = zzfq.zza;
        for (int i3 = 0; i3 < this.zzc; i3++) {
            ((zziu) this.zzb.get(i3)).zzc(this, zziaVar, this.zza, i2);
        }
    }

    public final void zzi() {
        zzia zziaVar = this.zzd;
        String str = zzfq.zza;
        for (int i2 = 0; i2 < this.zzc; i2++) {
            ((zziu) this.zzb.get(i2)).zzd(this, zziaVar, this.zza);
        }
        this.zzd = null;
    }
}
