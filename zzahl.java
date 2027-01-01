package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzahl {
    public int zza;

    @Nullable
    public String zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public int zzg;

    public zzahl(zzahl zzahlVar) {
        this.zza = zzahlVar.zza;
        this.zzb = zzahlVar.zzb;
        this.zzc = zzahlVar.zzc;
        this.zzd = zzahlVar.zzd;
        this.zze = zzahlVar.zze;
        this.zzf = zzahlVar.zzf;
        this.zzg = zzahlVar.zzg;
    }

    public final boolean zza(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        if (!zzahm.zzl(i2) || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return false;
        }
        int i7 = i5 - 1;
        this.zza = i3;
        this.zzb = zzahm.zza[3 - i4];
        int i8 = zzahm.zzb[i6];
        this.zzd = i8;
        if (i3 == 2) {
            i8 /= 2;
            this.zzd = i8;
        } else if (i3 == 0) {
            i8 /= 4;
            this.zzd = i8;
        }
        int i9 = (i2 >>> 9) & 1;
        this.zzg = zzahm.zzm(i3, i4);
        if (i4 == 3) {
            int i10 = i3 == 3 ? zzahm.zzc[i7] : zzahm.zzd[i7];
            this.zzf = i10;
            this.zzc = (((i10 * 12) / i8) + i9) * 4;
        } else {
            if (i3 == 3) {
                int i11 = i4 == 2 ? zzahm.zze[i7] : zzahm.zzf[i7];
                this.zzf = i11;
                this.zzc = v10.b(i11, 144, i8, i9);
            } else {
                int i12 = zzahm.zzg[i7];
                this.zzf = i12;
                this.zzc = v10.b(i4 == 1 ? 72 : 144, i12, i8, i9);
            }
        }
        this.zze = ((i2 >> 6) & 3) == 3 ? 1 : 2;
        return true;
    }

    public zzahl() {
    }
}
