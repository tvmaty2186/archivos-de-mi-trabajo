package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzid implements zzhv {

    @Nullable
    private zziu zzb;

    @Nullable
    private String zzc;
    private boolean zzf;
    private final zzio zza = new zzio();
    private int zzd = 8000;
    private int zze = 8000;

    public final zzid zzb(@Nullable String str) {
        this.zzc = str;
        return this;
    }

    public final zzid zzc(int i2) {
        this.zzd = i2;
        return this;
    }

    public final zzid zzd(int i2) {
        this.zze = i2;
        return this;
    }

    public final zzid zze(boolean z) {
        this.zzf = true;
        return this;
    }

    public final zzid zzf(@Nullable zziu zziuVar) {
        this.zzb = zziuVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzhv
    /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
    public final zzih zza() {
        zzih zzihVar = new zzih(this.zzc, this.zzd, this.zze, this.zzf, false, this.zza, null, false, null);
        zziu zziuVar = this.zzb;
        if (zziuVar != null) {
            zzihVar.zze(zziuVar);
        }
        return zzihVar;
    }
}
