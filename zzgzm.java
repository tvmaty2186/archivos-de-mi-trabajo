package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgzm extends zzgzh {
    public final zzgzm zzb(Object obj, Object... objArr) {
        List listAsList = Arrays.asList(objArr);
        if (obj == null) {
            Iterator it = listAsList.iterator();
            StringBuilder sb = new StringBuilder("[");
            boolean z = true;
            while (it.hasNext()) {
                if (!z) {
                    sb.append(", ");
                }
                sb.append(it.next());
                z = false;
            }
            sb.append(']');
            throw new NullPointerException("null key in entry: null=".concat(sb.toString()));
        }
        Iterator it2 = listAsList.iterator();
        if (it2.hasNext()) {
            zzgyw zzgywVarZzt = (zzgyw) zza().get(obj);
            if (zzgywVarZzt == null) {
                zzgywVarZzt = zzgzl.zzt(listAsList instanceof Set ? Math.max(4, ((Set) listAsList).size()) : 4);
                zza().put(obj, zzgywVarZzt);
            }
            while (it2.hasNext()) {
                Object next = it2.next();
                zzgxx.zza(obj, next);
                zzgywVarZzt.zzd(next);
            }
        }
        return this;
    }

    public final zzgzo zzc() {
        Map map = this.zza;
        if (map == null) {
            return zzgyp.zza;
        }
        zzgyd<Map.Entry> zzgydVar = new zzgyd((zzgyi) map, null);
        if (zzgydVar.isEmpty()) {
            return zzgyp.zza;
        }
        zzgzd zzgzdVar = new zzgzd(zzgydVar.zza.size());
        int size = 0;
        for (Map.Entry entry : zzgydVar) {
            Object key = entry.getKey();
            zzgzl zzgzlVarZzp = zzgzl.zzp(((zzgzk) entry.getValue()).zzh());
            if (!zzgzlVarZzp.isEmpty()) {
                zzgzdVar.zza(key, zzgzlVarZzp);
                size += zzgzlVarZzp.size();
            }
        }
        return new zzgzo(zzgzdVar.zzc(), size, null);
    }
}
