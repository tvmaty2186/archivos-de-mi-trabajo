package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfi extends IllegalStateException {
    public final int zza;
    public final int zzb;

    public zzfi(int i2, int i3) {
        super(i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? v10.i(new StringBuilder(String.valueOf(i3).length() + 31), "Player stuck suppressed for ", i3, " ms") : v10.i(new StringBuilder(String.valueOf(i3).length() + 43), "Player stuck playing without ending for ", i3, " ms") : v10.i(new StringBuilder(String.valueOf(i3).length() + 45), "Player stuck playing with no progress for ", i3, " ms") : v10.i(new StringBuilder(String.valueOf(i3).length() + 47), "Player stuck buffering with no progress for ", i3, " ms") : v10.i(new StringBuilder(String.valueOf(i3).length() + 46), "Player stuck buffering and not loading for ", i3, " ms"));
        this.zza = i2;
        this.zzb = i3;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzfi.class == obj.getClass()) {
            zzfi zzfiVar = (zzfi) obj;
            if (this.zza == zzfiVar.zza && this.zzb == zzfiVar.zzb) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.zza + 527) * 31) + this.zzb;
    }
}
