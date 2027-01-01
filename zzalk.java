package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.dv9;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzalk implements zzao {
    public final float zza;

    @Nullable
    public final zzalj zzb;

    @Nullable
    public final zzalj zzc;

    private zzalk(float f, @Nullable zzalj zzaljVar, @Nullable zzalj zzaljVar2) {
        this.zza = f;
        this.zzb = zzaljVar;
        this.zzc = zzaljVar2;
    }

    @Nullable
    public static zzalk zzb(float f, int i2, int i3) {
        zzalj zzaljVarZza = zzalj.zza(i2);
        zzalj zzaljVarZza2 = zzalj.zza(i3);
        if (f <= 0.0f && zzaljVarZza == null && zzaljVarZza2 == null) {
            return null;
        }
        return new zzalk(f, zzaljVarZza, zzaljVarZza2);
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof zzalk)) {
            return false;
        }
        zzalk zzalkVar = (zzalk) obj;
        return Float.compare(this.zza, zzalkVar.zza) == 0 && Objects.equals(this.zzb, zzalkVar.zzb) && Objects.equals(this.zzc, zzalkVar.zzc);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.zza) * 31;
        zzalj zzaljVar = this.zzb;
        int iHashCode2 = (iHashCode + (zzaljVar != null ? zzaljVar.hashCode() : 0)) * 31;
        zzalj zzaljVar2 = this.zzc;
        return iHashCode2 + (zzaljVar2 != null ? zzaljVar2.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzb);
        String strValueOf2 = String.valueOf(this.zzc);
        float f = this.zza;
        int length = String.valueOf(f).length();
        StringBuilder sb = new StringBuilder(length + 37 + strValueOf.length() + 10 + strValueOf2.length());
        sb.append("ReplayGain Xing/Info: peak=");
        sb.append(f);
        sb.append(", field 1=");
        sb.append(strValueOf);
        return dv9.l(sb, ", field 2=", strValueOf2);
    }
}
