package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzzx {
    public static final zzzx zza = new zzzx(new zzbg[0]);
    public final int zzb;
    private final zzgzb zzc;
    private int zzd;

    static {
        String str = zzfq.zza;
        Integer.toString(0, 36);
    }

    public zzzx(zzbg... zzbgVarArr) {
        this.zzc = zzgzb.zzq(zzbgVarArr);
        this.zzb = zzbgVarArr.length;
        int i2 = 0;
        while (i2 < this.zzc.size()) {
            int i3 = i2 + 1;
            for (int i4 = i3; i4 < this.zzc.size(); i4++) {
                if (((zzbg) this.zzc.get(i2)).equals(this.zzc.get(i4))) {
                    zzeh.zzf("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i2 = i3;
        }
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzzx.class == obj.getClass()) {
            zzzx zzzxVar = (zzzx) obj;
            if (this.zzb == zzzxVar.zzb && this.zzc.equals(zzzxVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.zzd;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.zzc.hashCode();
        this.zzd = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        return this.zzc.toString();
    }

    public final zzbg zza(int i2) {
        return (zzbg) this.zzc.get(i2);
    }

    public final int zzb(zzbg zzbgVar) {
        int iIndexOf = this.zzc.indexOf(zzbgVar);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public final zzgzb zzc() {
        return zzgzb.zzp(zzhab.zzc(this.zzc, zzzw.zza));
    }
}
