package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.v10;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaju implements zzao {
    public final int zza;
    public final String zzb;
    public final String zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final byte[] zzh;

    public zzaju(int i2, String str, String str2, int i3, int i4, int i5, int i6, byte[] bArr) {
        this.zza = i2;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = i3;
        this.zze = i4;
        this.zzf = i5;
        this.zzg = i6;
        this.zzh = bArr;
    }

    public static zzaju zzb(zzey zzeyVar) {
        int iZzB = zzeyVar.zzB();
        String strZzh = zzas.zzh(zzeyVar.zzK(zzeyVar.zzB(), StandardCharsets.US_ASCII));
        String strZzK = zzeyVar.zzK(zzeyVar.zzB(), StandardCharsets.UTF_8);
        int iZzB2 = zzeyVar.zzB();
        int iZzB3 = zzeyVar.zzB();
        int iZzB4 = zzeyVar.zzB();
        int iZzB5 = zzeyVar.zzB();
        int iZzB6 = zzeyVar.zzB();
        byte[] bArr = new byte[iZzB6];
        zzeyVar.zzm(bArr, 0, iZzB6);
        return new zzaju(iZzB, strZzh, strZzK, iZzB2, iZzB3, iZzB4, iZzB5, bArr);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzaju.class == obj.getClass()) {
            zzaju zzajuVar = (zzaju) obj;
            if (this.zza == zzajuVar.zza && this.zzb.equals(zzajuVar.zzb) && this.zzc.equals(zzajuVar.zzc) && this.zzd == zzajuVar.zzd && this.zze == zzajuVar.zze && this.zzf == zzajuVar.zzf && this.zzg == zzajuVar.zzg && Arrays.equals(this.zzh, zzajuVar.zzh)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.zza + 527;
        int iHashCode = this.zzb.hashCode() + (i2 * 31);
        int iHashCode2 = this.zzc.hashCode() + (iHashCode * 31);
        byte[] bArr = this.zzh;
        return Arrays.hashCode(bArr) + (((((((((iHashCode2 * 31) + this.zzd) * 31) + this.zze) * 31) + this.zzf) * 31) + this.zzg) * 31);
    }

    public final String toString() {
        String str = this.zzb;
        int length = String.valueOf(str).length();
        String str2 = this.zzc;
        return v10.j(new StringBuilder(str2.length() + length + 32), "Picture: mimeType=", str, ", description=", str2);
    }

    @Override // com.google.android.gms.internal.ads.zzao
    public final void zza(zzam zzamVar) {
        zzamVar.zzf(this.zzh, this.zza);
    }
}
