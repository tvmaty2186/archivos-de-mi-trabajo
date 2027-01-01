package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgtj extends zzguk {
    private final int zza;

    @Nullable
    private final String zzb;
    private final int zzc;

    @Nullable
    private final Boolean zzd;

    public /* synthetic */ zzgtj(int i2, String str, int i3, Boolean bool, byte[] bArr) {
        this.zza = i2;
        this.zzb = str;
        this.zzc = i3;
        this.zzd = bool;
    }

    public final boolean equals(Object obj) {
        String str;
        Boolean bool;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzguk) {
            zzguk zzgukVar = (zzguk) obj;
            if (this.zza == zzgukVar.zza() && ((str = this.zzb) != null ? str.equals(zzgukVar.zzb()) : zzgukVar.zzb() == null) && this.zzc == zzgukVar.zzc() && ((bool = this.zzd) != null ? bool.equals(zzgukVar.zzd()) : zzgukVar.zzd() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.zzb;
        int iHashCode = str == null ? 0 : str.hashCode();
        int i2 = this.zza;
        int i3 = this.zzc;
        Boolean bool = this.zzd;
        return ((((iHashCode ^ ((i2 ^ 1000003) * 1000003)) * 1000003) ^ i3) * 1000003) ^ (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        int i2 = this.zza;
        int length = String.valueOf(i2).length();
        String str = this.zzb;
        int length2 = String.valueOf(str).length();
        int i3 = this.zzc;
        int length3 = String.valueOf(i3).length();
        Boolean bool = this.zzd;
        StringBuilder sb = new StringBuilder(length + 46 + length2 + 9 + length3 + 17 + String.valueOf(bool).length() + 1);
        v10.r(i2, "OverlayDisplayState{statusCode=", ", sessionToken=", str, sb);
        sb.append(", uiMode=");
        sb.append(i3);
        sb.append(", userInteracted=");
        sb.append(bool);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzguk
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzguk
    @Nullable
    public final String zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzguk
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzguk
    @Nullable
    public final Boolean zzd() {
        return this.zzd;
    }
}
