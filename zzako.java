package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzako implements zzao {
    public final List zza;

    public zzako(List list) {
        this.zza = list;
        boolean z = false;
        if (!list.isEmpty()) {
            long j = ((zzakn) list.get(0)).zzb;
            for (int i2 = 1; i2 < list.size(); i2++) {
                if (((zzakn) list.get(i2)).zza < j) {
                    z = true;
                    break;
                }
                j = ((zzakn) list.get(i2)).zzb;
            }
        }
        zzgvz.zza(!z);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzako.class != obj.getClass()) {
            return false;
        }
        return this.zza.equals(((zzako) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=".concat(this.zza.toString());
    }
}
