package com.google.android.gms.internal.pal;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaea {
    public static final int zza(int i2, Object obj, Object obj2) {
        zzadz zzadzVar = (zzadz) obj;
        if (zzadzVar.isEmpty()) {
            return 0;
        }
        Iterator it = zzadzVar.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }

    public static final boolean zzb(Object obj) {
        return !((zzadz) obj).zze();
    }

    public static final Object zzc(Object obj, Object obj2) {
        zzadz zzadzVarZzb = (zzadz) obj;
        zzadz zzadzVar = (zzadz) obj2;
        if (!zzadzVar.isEmpty()) {
            if (!zzadzVarZzb.zze()) {
                zzadzVarZzb = zzadzVarZzb.zzb();
            }
            zzadzVarZzb.zzd(zzadzVar);
        }
        return zzadzVarZzb;
    }
}
