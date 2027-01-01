package com.google.android.gms.internal.ads;

import com.applovin.shadow.okhttp3.HttpUrl;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhcp implements Serializable {
    private static final zzhcp zza = new zzhcp(new long[0], 0, 0);
    private final long[] zzb;
    private final int zzc;

    private zzhcp(long[] jArr, int i2, int i3) {
        this.zzb = jArr;
        this.zzc = i3;
    }

    public static zzhco zza(int i2) {
        return new zzhco(i2);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzhcp)) {
            return false;
        }
        zzhcp zzhcpVar = (zzhcp) obj;
        int i2 = this.zzc;
        if (i2 != zzhcpVar.zzc) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (zzc(i3) != zzhcpVar.zzc(i3)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = 1;
        for (int i2 = 0; i2 < this.zzc; i2++) {
            iHashCode = (iHashCode * 31) + Long.hashCode(this.zzb[i2]);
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
        long[] jArr = this.zzb;
        sb.append(jArr[0]);
        for (int i3 = 1; i3 < i2; i3++) {
            sb.append(", ");
            sb.append(jArr[i3]);
        }
        sb.append(']');
        return sb.toString();
    }

    public final int zzb() {
        return this.zzc;
    }

    public final long zzc(int i2) {
        zzgvz.zzl(i2, this.zzc, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        return this.zzb[i2];
    }

    public /* synthetic */ zzhcp(long[] jArr, int i2, int i3, byte[] bArr) {
        this(jArr, 0, i3);
    }
}
