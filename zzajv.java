package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.dv9;
import defpackage.js1;
import defpackage.k5c;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzajv implements zzao {
    public final int zza;

    @Nullable
    public final String zzb;

    @Nullable
    public final String zzc;

    @Nullable
    public final String zzd;
    public final boolean zze;
    public final int zzf;

    public zzajv(int i2, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z, int i3) {
        boolean z2 = true;
        if (i3 != -1 && i3 <= 0) {
            z2 = false;
        }
        zzgvz.zza(z2);
        this.zza = i2;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = str3;
        this.zze = z;
        this.zzf = i3;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzajv.class == obj.getClass()) {
            zzajv zzajvVar = (zzajv) obj;
            if (this.zza == zzajvVar.zza && Objects.equals(this.zzb, zzajvVar.zzb) && Objects.equals(this.zzc, zzajvVar.zzc) && Objects.equals(this.zzd, zzajvVar.zzd) && this.zze == zzajvVar.zze && this.zzf == zzajvVar.zzf) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.zzb;
        int iHashCode = str != null ? str.hashCode() : 0;
        int i2 = this.zza;
        String str2 = this.zzc;
        int iHashCode2 = str2 != null ? str2.hashCode() : 0;
        int i3 = ((i2 + 527) * 31) + iHashCode;
        String str3 = this.zzd;
        return (((((((i3 * 31) + iHashCode2) * 31) + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.zze ? 1 : 0)) * 31) + this.zzf;
    }

    public final String toString() {
        String str = this.zzc;
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        int length2 = String.valueOf(str2).length();
        int i2 = this.zza;
        int length3 = String.valueOf(i2).length();
        int i3 = this.zzf;
        StringBuilder sb = new StringBuilder(js1.c(length, 28, length2, 11, length3) + 19 + String.valueOf(i3).length());
        dv9.x(sb, "IcyHeaders: name=\"", str, "\", genre=\"", str2);
        return k5c.g(i2, i3, "\", bitrate=", ", metadataInterval=", sb);
    }

    @Override // com.google.android.gms.internal.ads.zzao
    public final void zza(zzam zzamVar) {
        String str = this.zzc;
        if (str != null) {
            zzamVar.zzv(str);
        }
        String str2 = this.zzb;
        if (str2 != null) {
            zzamVar.zzu(str2);
        }
    }
}
