package com.google.android.gms.internal.ads;

import android.os.Build;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzuf {
    public static final zzgzl zza;

    static {
        zza = Build.VERSION.SDK_INT < 32 ? zzgzl.zzl(12, 252, 6396, 4) : zzgzl.zzn(12, 252, 6396, 4, 3145980, 82172, 737532, 9126140, 33904892, 202070268, 744444, 67108860, 743676, 3152124, 88316, 81980, 205215996, 3890172);
    }

    public static int zza(zzqp zzqpVar) {
        int iZzb = zzb(zzqpVar.zze());
        if (iZzb != 0) {
            return iZzb;
        }
        int iZzb2 = zzb(zzqpVar.zzd());
        if (iZzb2 != 0) {
            return iZzb2;
        }
        return 12;
    }

    private static int zzb(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int iIntValue = num.intValue();
            if (zza.contains(num)) {
                return iIntValue;
            }
        }
        return 0;
    }
}
