package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzakb extends zzakg {
    public final String zza;
    public final String zzb;
    public final String zzc;
    public final byte[] zzd;

    public zzakb(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = bArr;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzakb.class == obj.getClass()) {
            zzakb zzakbVar = (zzakb) obj;
            if (Objects.equals(this.zza, zzakbVar.zza) && Objects.equals(this.zzb, zzakbVar.zzb) && Objects.equals(this.zzc, zzakbVar.zzc) && Arrays.equals(this.zzd, zzakbVar.zzd)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.zza;
        int iHashCode = this.zzb.hashCode() + (((str != null ? str.hashCode() : 0) + 527) * 31);
        return Arrays.hashCode(this.zzd) + ((this.zzc.hashCode() + (iHashCode * 31)) * 31);
    }

    @Override // com.google.android.gms.internal.ads.zzakg
    public final String toString() {
        String str = this.zzf;
        int length = String.valueOf(str).length();
        String str2 = this.zza;
        int length2 = String.valueOf(str2).length();
        String str3 = this.zzb;
        int length3 = str3.length() + js1.b(length, 11, length2, 11);
        String str4 = this.zzc;
        StringBuilder sb = new StringBuilder(str4.length() + length3 + 14);
        dv9.x(sb, str, ": mimeType=", str2, ", filename=");
        return ij6.q(sb, str3, ", description=", str4);
    }
}
