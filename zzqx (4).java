package com.google.ads.interactivemedia.v3.internal;

import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zzqx<K, V> implements Map<K, V>, Serializable {
    private transient zzqz zza;
    private transient zzqz zzb;
    private transient zzqp zzc;

    public static zzqx zza() {
        return zzrr.zza;
    }

    public static zzqx zzb(Object obj, Object obj2) {
        zzpz.zza(obj, obj2);
        return zzrr.zzl(1, new Object[]{obj, obj2}, null);
    }

    public static zzqx zzc(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12) {
        zzpz.zza("IABTCF_AddtlConsent", "String");
        zzpz.zza("IABTCF_gdprApplies", "Number");
        zzpz.zza(AndroidTcfDataSource.TCF_TCSTRING_KEY, "String");
        zzpz.zza("IABUSPrivacy_String", "String");
        zzpz.zza("IABGPP_HDR_GppString", "String");
        zzpz.zza("IABGPP_GppSID", "String");
        return zzrr.zzl(6, new Object[]{"IABTCF_AddtlConsent", "String", "IABTCF_gdprApplies", "Number", AndroidTcfDataSource.TCF_TCSTRING_KEY, "String", "IABUSPrivacy_String", "String", "IABGPP_HDR_GppString", "String", "IABGPP_GppSID", "String"}, null);
    }

    public static zzqx zzd(Map map) {
        if ((map instanceof zzqx) && !(map instanceof SortedMap)) {
            zzqx zzqxVar = (zzqx) map;
            if (!zzqxVar.zzk()) {
                return zzqxVar;
            }
        }
        Set<Map.Entry<K, V>> setEntrySet = map.entrySet();
        zzqw zzqwVar = new zzqw(setEntrySet instanceof Collection ? setEntrySet.size() : 4);
        zzqwVar.zzb(setEntrySet);
        return zzqwVar.zzc();
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return zzrw.zzb(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        zzpz.zzb(size, TJAdUnitConstants.String.SIZE);
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb.append('{');
        boolean z = true;
        for (Map.Entry<K, V> entry : entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: zze, reason: merged with bridge method [inline-methods] */
    public final zzqz entrySet() {
        zzqz zzqzVar = this.zza;
        if (zzqzVar != null) {
            return zzqzVar;
        }
        zzqz zzqzVarZzf = zzf();
        this.zza = zzqzVarZzf;
        return zzqzVarZzf;
    }

    public abstract zzqz zzf();

    @Override // java.util.Map
    /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
    public zzqz keySet() {
        zzqz zzqzVar = this.zzb;
        if (zzqzVar != null) {
            return zzqzVar;
        }
        zzqz zzqzVarZzh = zzh();
        this.zzb = zzqzVarZzh;
        return zzqzVarZzh;
    }

    public abstract zzqz zzh();

    @Override // java.util.Map
    /* JADX INFO: renamed from: zzi, reason: merged with bridge method [inline-methods] */
    public zzqp values() {
        zzqp zzqpVar = this.zzc;
        if (zzqpVar != null) {
            return zzqpVar;
        }
        zzqp zzqpVarZzj = zzj();
        this.zzc = zzqpVarZzj;
        return zzqpVarZzj;
    }

    public abstract zzqp zzj();

    public abstract boolean zzk();
}
