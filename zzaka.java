package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.dv9;
import defpackage.ij6;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaka extends zzakg {
    public final String zza;
    public final String zzb;
    public final String zzc;

    public zzaka(String str, String str2, String str3) {
        super("COMM");
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzaka.class == obj.getClass()) {
            zzaka zzakaVar = (zzaka) obj;
            if (Objects.equals(this.zzb, zzakaVar.zzb) && Objects.equals(this.zza, zzakaVar.zza) && Objects.equals(this.zzc, zzakaVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zzb.hashCode() + ((this.zza.hashCode() + 527) * 31);
        String str = this.zzc;
        return (iHashCode * 31) + (str != null ? str.hashCode() : 0);
    }

    @Override // com.google.android.gms.internal.ads.zzakg
    public final String toString() {
        String str = this.zzf;
        int length = String.valueOf(str).length();
        String str2 = this.zzc;
        int length2 = String.valueOf(str2).length();
        String str3 = this.zza;
        int length3 = str3.length();
        String str4 = this.zzb;
        StringBuilder sb = new StringBuilder(str4.length() + length3 + length + 11 + 14 + 7 + length2);
        dv9.x(sb, str, ": language=", str3, ", description=");
        return ij6.q(sb, str4, ", text=", str2);
    }
}
