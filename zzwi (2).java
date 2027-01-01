package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import defpackage.k5c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzwi {
    public final String zza;
    public final boolean zzb;
    public final boolean zzc;

    public zzwi(String str, boolean z, boolean z2) {
        this.zza = str;
        this.zzb = z;
        this.zzc = z2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == zzwi.class) {
            zzwi zzwiVar = (zzwi) obj;
            if (TextUtils.equals(this.zza, zzwiVar.zza) && this.zzb == zzwiVar.zzb && this.zzc == zzwiVar.zzc) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return k5c.b(this.zza.hashCode() + 31, 31, true != this.zzb ? 1237 : 1231, 31) + (true != this.zzc ? 1237 : 1231);
    }
}
