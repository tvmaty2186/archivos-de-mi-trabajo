package com.google.android.gms.internal.pal;

import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzjb {
    Object[] zza = new Object[8];
    int zzb = 0;
    zzja zzc;

    private final void zzd(int i2) {
        int i3 = i2 + i2;
        Object[] objArr = this.zza;
        int length = objArr.length;
        if (i3 > length) {
            int i4 = length + (length >> 1) + 1;
            if (i4 < i3) {
                int iHighestOneBit = Integer.highestOneBit(i3 - 1);
                i4 = iHighestOneBit + iHighestOneBit;
            }
            if (i4 < 0) {
                i4 = Integer.MAX_VALUE;
            }
            this.zza = Arrays.copyOf(objArr, i4);
        }
    }

    public final zzjb zza(Object obj, Object obj2) {
        zzd(this.zzb + 1);
        zziu.zza(obj, obj2);
        Object[] objArr = this.zza;
        int i2 = this.zzb;
        int i3 = i2 + i2;
        objArr[i3] = obj;
        objArr[i3 + 1] = obj2;
        this.zzb = i2 + 1;
        return this;
    }

    public final zzjb zzb(Map map) {
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet instanceof Collection) {
            zzd(setEntrySet.size() + this.zzb);
        }
        for (Map.Entry entry : setEntrySet) {
            zza(entry.getKey(), entry.getValue());
        }
        return this;
    }

    public final zzjc zzc() {
        zzja zzjaVar = this.zzc;
        if (zzjaVar != null) {
            throw zzjaVar.zza();
        }
        zzjj zzjjVarZzk = zzjj.zzk(this.zzb, this.zza, this);
        zzja zzjaVar2 = this.zzc;
        if (zzjaVar2 == null) {
            return zzjjVarZzk;
        }
        throw zzjaVar2.zza();
    }
}
