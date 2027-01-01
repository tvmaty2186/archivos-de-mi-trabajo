package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzabs {
    public final int zza;
    public final zznl[] zzb;
    public final zzabk[] zzc;
    public final zzbn zzd;

    @Nullable
    public final Object zze;

    public zzabs(zznl[] zznlVarArr, zzabk[] zzabkVarArr, zzbn zzbnVar, @Nullable Object obj) {
        int length = zznlVarArr.length;
        zzgvz.zza(length == zzabkVarArr.length);
        this.zzb = zznlVarArr;
        this.zzc = (zzabk[]) zzabkVarArr.clone();
        this.zzd = zzbnVar;
        this.zze = obj;
        this.zza = length;
    }

    public final boolean zza(int i2) {
        return this.zzb[i2] != null;
    }

    public final boolean zzb(@Nullable zzabs zzabsVar, int i2) {
        return zzabsVar != null && Objects.equals(this.zzb[i2], zzabsVar.zzb[i2]) && Objects.equals(this.zzc[i2], zzabsVar.zzc[i2]);
    }
}
