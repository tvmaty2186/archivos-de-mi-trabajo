package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzjj {
    public final String zza;
    public final zzv zzb;
    public final zzv zzc;
    public final int zzd;
    public final int zze;

    public zzjj(String str, zzv zzvVar, zzv zzvVar2, int i2, int i3) {
        boolean z;
        if (i2 != 0) {
            z = false;
            if (i3 == 0) {
                i3 = 0;
                z = true;
            }
        } else {
            z = true;
        }
        zzgvz.zza(z);
        zzgvz.zza(true ^ TextUtils.isEmpty(str));
        this.zza = str;
        this.zzb = zzvVar;
        zzvVar2.getClass();
        this.zzc = zzvVar2;
        this.zzd = i2;
        this.zze = i3;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzjj.class == obj.getClass()) {
            zzjj zzjjVar = (zzjj) obj;
            if (this.zzd == zzjjVar.zzd && this.zze == zzjjVar.zze && this.zza.equals(zzjjVar.zza) && this.zzb.equals(zzjjVar.zzb) && this.zzc.equals(zzjjVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.zzd + 527;
        String str = this.zza;
        int iHashCode = str.hashCode() + (((i2 * 31) + this.zze) * 31);
        int iHashCode2 = this.zzb.hashCode();
        return this.zzc.hashCode() + ((iHashCode2 + (iHashCode * 31)) * 31);
    }
}
