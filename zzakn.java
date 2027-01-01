package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.ij6;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzakn {
    public final long zza;
    public final long zzb;
    public final int zzc;

    public zzakn(long j, long j2, int i2) {
        zzgvz.zza(j < j2);
        this.zza = j;
        this.zzb = j2;
        this.zzc = i2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzakn.class == obj.getClass()) {
            zzakn zzaknVar = (zzakn) obj;
            if (this.zza == zzaknVar.zza && this.zzb == zzaknVar.zzb && this.zzc == zzaknVar.zzc) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.zza), Long.valueOf(this.zzb), Integer.valueOf(this.zzc));
    }

    public final String toString() {
        long j = this.zza;
        long j2 = this.zzb;
        int i2 = this.zzc;
        String str = zzfq.zza;
        Locale locale = Locale.US;
        StringBuilder sbR = ij6.r(j, "Segment: startTimeMs=", ", endTimeMs=");
        sbR.append(j2);
        sbR.append(", speedDivisor=");
        sbR.append(i2);
        return sbR.toString();
    }
}
