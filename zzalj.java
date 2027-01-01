package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.js1;
import defpackage.v10;
import io.bidmachine.protobuf.EventTypeExtended;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzalj {
    public final int zza;
    public final int zzb;
    public final float zzc;

    private zzalj(int i2, int i3, float f) {
        this.zza = i2;
        this.zzb = i3;
        this.zzc = f;
    }

    public static /* synthetic */ zzalj zza(int i2) {
        int i3 = i2 >> 13;
        if (i3 == 0) {
            return null;
        }
        return new zzalj(i3, (i2 >> 10) & 7, ((i2 & EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE) * ((i2 & 512) != 0 ? -1 : 1)) / 10.0f);
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof zzalj)) {
            return false;
        }
        zzalj zzaljVar = (zzalj) obj;
        return this.zza == zzaljVar.zza && this.zzb == zzaljVar.zzb && Float.compare(this.zzc, zzaljVar.zzc) == 0;
    }

    public final int hashCode() {
        int i2 = this.zza;
        float f = this.zzc;
        return Float.hashCode(f) + (((i2 * 31) + this.zzb) * 31);
    }

    public final String toString() {
        int i2 = this.zza;
        int length = String.valueOf(i2).length();
        int i3 = this.zzb;
        int length2 = String.valueOf(i3).length();
        float f = this.zzc;
        StringBuilder sb = new StringBuilder(js1.c(length, 28, length2, 7, String.valueOf(f).length()) + 1);
        v10.p(i2, i3, "GainField{name=", ", originator=", sb);
        sb.append(", gain=");
        sb.append(f);
        sb.append("}");
        return sb.toString();
    }
}
