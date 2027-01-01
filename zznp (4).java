package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zznp {
    public static final zznp zza = new zznp(new zzno());
    public final zzgzl zzb;

    @Nullable
    public final Double zzc = null;

    @Nullable
    public final Double zzd = null;
    public final boolean zze = true;
    public final boolean zzf = true;
    public final boolean zzi = true;
    public final boolean zzg = true;
    public final boolean zzh = true;

    private zznp(zzno zznoVar) {
        this.zzb = zznoVar.zza();
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof zznp) && this.zzb.equals(((zznp) obj).zzb);
    }

    public final int hashCode() {
        zzgzl zzgzlVar = this.zzb;
        Boolean bool = Boolean.TRUE;
        return Objects.hash(zzgzlVar, null, null, bool, bool, bool, bool, bool);
    }
}
