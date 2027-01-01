package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.ij6;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzakm extends zzakg {

    @Nullable
    public final String zza;
    public final String zzb;

    public zzakm(String str, @Nullable String str2, String str3) {
        super(str);
        this.zza = str2;
        this.zzb = str3;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzakm.class == obj.getClass()) {
            zzakm zzakmVar = (zzakm) obj;
            if (this.zzf.equals(zzakmVar.zzf) && Objects.equals(this.zza, zzakmVar.zza) && Objects.equals(this.zzb, zzakmVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zzf.hashCode() + 527;
        String str = this.zza;
        return this.zzb.hashCode() + (((iHashCode * 31) + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // com.google.android.gms.internal.ads.zzakg
    public final String toString() {
        String str = this.zzf;
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        return ij6.q(new StringBuilder(str2.length() + length + 6), str, ": url=", str2);
    }
}
