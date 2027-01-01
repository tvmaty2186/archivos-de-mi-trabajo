package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgwb implements Serializable, zzgwa {
    private final List zza;

    public final boolean equals(Object obj) {
        if (obj instanceof zzgwb) {
            return this.zza.equals(((zzgwb) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Predicates.and(");
        boolean z = true;
        for (Object obj : this.zza) {
            if (!z) {
                sb.append(',');
            }
            sb.append(obj);
            z = false;
        }
        sb.append(')');
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzgwa
    public final boolean zza(Object obj) {
        int i2 = 0;
        while (true) {
            List list = this.zza;
            if (i2 >= list.size()) {
                return true;
            }
            if (!((zzgwa) list.get(i2)).zza(obj)) {
                return false;
            }
            i2++;
        }
    }
}
