package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.k5c;
import defpackage.qub;
import defpackage.v10;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzba {

    @Nullable
    public final Object zza;
    public final int zzb;

    @Nullable
    public final zzak zzc;

    @Nullable
    public final Object zzd;
    public final int zze;
    public final long zzf;
    public final long zzg;
    public final int zzh;
    public final int zzi;

    static {
        String str = zzfq.zza;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
    }

    public zzba(@Nullable Object obj, int i2, @Nullable zzak zzakVar, @Nullable Object obj2, int i3, long j, long j2, int i4, int i5) {
        zzgvz.zza(i2 >= 0);
        zzgvz.zza(i3 >= 0);
        this.zza = obj;
        this.zzb = i2;
        this.zzc = zzakVar;
        this.zzd = obj2;
        this.zze = i3;
        this.zzf = j;
        this.zzg = j2;
        this.zzh = i4;
        this.zzi = i5;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzba.class == obj.getClass()) {
            zzba zzbaVar = (zzba) obj;
            if (this.zzb == zzbaVar.zzb && this.zze == zzbaVar.zze && this.zzf == zzbaVar.zzf && this.zzg == zzbaVar.zzg && this.zzh == zzbaVar.zzh && this.zzi == zzbaVar.zzi && Objects.equals(this.zzc, zzbaVar.zzc) && Objects.equals(this.zza, zzbaVar.zza) && Objects.equals(this.zzd, zzbaVar.zzd)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, Integer.valueOf(this.zzb), this.zzc, this.zzd, Integer.valueOf(this.zze), Long.valueOf(this.zzf), Long.valueOf(this.zzg), Integer.valueOf(this.zzh), Integer.valueOf(this.zzi));
    }

    public final String toString() {
        int i2 = this.zzb;
        int length = String.valueOf(i2).length();
        int i3 = this.zze;
        int length2 = String.valueOf(i3).length();
        long j = this.zzf;
        StringBuilder sb = new StringBuilder(length + 19 + length2 + 6 + String.valueOf(j).length());
        v10.p(i2, i3, "mediaItem=", ", period=", sb);
        String strI = k5c.i(j, ", pos=", sb);
        int i4 = this.zzh;
        if (i4 == -1) {
            return strI;
        }
        long j2 = this.zzg;
        int i5 = this.zzi;
        int length3 = strI.length();
        StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + length3 + 13 + String.valueOf(j2).length() + 10 + 5 + String.valueOf(i5).length());
        qub.y(sb2, strI, ", contentPos=", j2);
        return k5c.g(i4, i5, ", adGroup=", ", ad=", sb2);
    }
}
