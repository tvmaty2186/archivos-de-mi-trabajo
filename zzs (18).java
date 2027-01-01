package com.google.android.gms.internal.ads;

import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;
import com.tiktok.appevents.edp.TTEDPEventConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzs {
    private final SparseBooleanArray zza;

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzs) {
            return this.zza.equals(((zzs) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final boolean zza(int i2) {
        return this.zza.get(i2);
    }

    public final int zzb() {
        return this.zza.size();
    }

    public final int zzc(int i2) {
        SparseBooleanArray sparseBooleanArray = this.zza;
        zzgvz.zzl(i2, sparseBooleanArray.size(), TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        return sparseBooleanArray.keyAt(i2);
    }
}
