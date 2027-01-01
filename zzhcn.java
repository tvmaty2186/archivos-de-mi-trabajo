package com.google.android.gms.internal.ads;

import com.applovin.shadow.okhttp3.HttpUrl;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhcn implements Serializable {
    private static final zzhcn zza = new zzhcn(new int[0], 0, 0);
    private final int[] zzb;
    private final int zzc;

    private zzhcn(int[] iArr, int i2, int i3) {
        this.zzb = iArr;
        this.zzc = i3;
    }

    public static zzhcn zza() {
        return zza;
    }

    public static zzhcn zzb(int i2, int i3, int i4) {
        return new zzhcn(new int[]{0, 2, 1}, 0, 3);
    }

    public static zzhcn zzc(int i2, int i3, int i4, int i5, int i6) {
        return new zzhcn(new int[]{0, 2, 1, 3, 4}, 0, 5);
    }

    public static zzhcn zzd(int i2, int i3, int i4, int i5, int i6, int i7) {
        return new zzhcn(new int[]{0, 2, 1, 5, 3, 4}, 0, 6);
    }

    public static zzhcn zze(int i2, int... iArr) {
        int length = iArr.length;
        int i3 = length + 1;
        int[] iArr2 = new int[i3];
        iArr2[0] = 0;
        System.arraycopy(iArr, 0, iArr2, 1, length);
        return new zzhcn(iArr2, 0, i3);
    }

    public static zzhcn zzf(int[] iArr) {
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        return new zzhcn(iArrCopyOf, 0, iArrCopyOf.length);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzhcn)) {
            return false;
        }
        zzhcn zzhcnVar = (zzhcn) obj;
        int i2 = this.zzc;
        if (i2 != zzhcnVar.zzc) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (zzh(i3) != zzhcnVar.zzh(i3)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 1;
        for (int i2 = 0; i2 < this.zzc; i2++) {
            iHashCode = (iHashCode * 31) + Integer.hashCode(this.zzb[i2]);
        }
        return iHashCode;
    }

    public final String toString() {
        int i2 = this.zzc;
        if (i2 == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb = new StringBuilder(i2 * 5);
        sb.append('[');
        int[] iArr = this.zzb;
        sb.append(iArr[0]);
        for (int i3 = 1; i3 < i2; i3++) {
            sb.append(", ");
            sb.append(iArr[i3]);
        }
        sb.append(']');
        return sb.toString();
    }

    public final int zzg() {
        return this.zzc;
    }

    public final int zzh(int i2) {
        zzgvz.zzl(i2, this.zzc, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        return this.zzb[i2];
    }
}
