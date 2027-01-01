package com.google.ads.interactivemedia.v3.internal;

import defpackage.zg0;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzrc extends zzqx implements NavigableMap {
    private static final zzrc zza;
    private final transient zzrt zzb;
    private final transient zzqu zzc;
    private final transient zzrc zzd;

    static {
        zzrt zzrtVarZzh = zzrd.zzh(zzrj.zza);
        int i2 = zzqu.zzd;
        zza = new zzrc(zzrtVarZzh, zzrm.zza, null);
    }

    public zzrc(zzrt zzrtVar, zzqu zzquVar, zzrc zzrcVar) {
        this.zzb = zzrtVar;
        this.zzc = zzquVar;
        this.zzd = zzrcVar;
    }

    public static zzrc zzl(Comparator comparator) {
        if (zzrj.zza.equals(comparator)) {
            return zza;
        }
        zzrt zzrtVarZzh = zzrd.zzh(comparator);
        int i2 = zzqu.zzd;
        return new zzrc(zzrtVarZzh, zzrm.zza, null);
    }

    public static zzrc zzm() {
        return zza;
    }

    private final zzrc zzs(int i2, int i3) {
        if (i2 == 0) {
            if (i3 == this.zzc.size()) {
                return this;
            }
            i2 = 0;
        }
        zzrt zzrtVar = this.zzb;
        if (i2 == i3) {
            return zzl(((zzrd) zzrtVar).zza);
        }
        return new zzrc(zzrtVar.zzw(i2, i3), this.zzc.subList(i2, i3), null);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry ceilingEntry(Object obj) {
        return tailMap(obj, true).firstEntry();
    }

    @Override // java.util.NavigableMap
    public final Object ceilingKey(Object obj) {
        return zzrh.zzc(ceilingEntry(obj));
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return ((zzrd) this.zzb).zza;
    }

    @Override // java.util.NavigableMap
    public final /* synthetic */ NavigableSet descendingKeySet() {
        return this.zzb.descendingSet();
    }

    @Override // java.util.NavigableMap
    public final /* bridge */ /* synthetic */ NavigableMap descendingMap() {
        zzrc zzrcVar = this.zzd;
        if (zzrcVar != null) {
            return zzrcVar;
        }
        boolean zIsEmpty = isEmpty();
        zzrt zzrtVar = this.zzb;
        if (!zIsEmpty) {
            return new zzrc((zzrt) zzrtVar.descendingSet(), this.zzc.zzh(), this);
        }
        Comparator comparator = ((zzrd) zzrtVar).zza;
        return zzl((comparator instanceof zzrl ? (zzrl) comparator : new zzqa(comparator)).zza());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqx, java.util.Map
    public final /* bridge */ /* synthetic */ Set entrySet() {
        return entrySet();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) entrySet().zze().get(0);
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return this.zzb.first();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry floorEntry(Object obj) {
        return headMap(obj, true).lastEntry();
    }

    @Override // java.util.NavigableMap
    public final Object floorKey(Object obj) {
        return zzrh.zzc(floorEntry(obj));
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0005  */
    @Override // com.google.ads.interactivemedia.v3.internal.zzqx, java.util.Map
    public final Object get(Object obj) {
        int iBinarySearch;
        zzrt zzrtVar = this.zzb;
        if (obj == null) {
            iBinarySearch = -1;
        } else {
            try {
                iBinarySearch = Collections.binarySearch(zzrtVar.zzd, obj, ((zzrd) zzrtVar).zza);
                if (iBinarySearch < 0) {
                    iBinarySearch = -1;
                }
            } catch (ClassCastException unused) {
            }
        }
        if (iBinarySearch == -1) {
            return null;
        }
        return this.zzc.get(iBinarySearch);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* synthetic */ SortedMap headMap(Object obj) {
        return headMap(obj, false);
    }

    @Override // java.util.NavigableMap
    public final Map.Entry higherEntry(Object obj) {
        return tailMap(obj, false).firstEntry();
    }

    @Override // java.util.NavigableMap
    public final Object higherKey(Object obj) {
        return zzrh.zzc(higherEntry(obj));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqx, java.util.Map
    public final /* synthetic */ Set keySet() {
        return this.zzb;
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return (Map.Entry) entrySet().zze().get(this.zzc.size() - 1);
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return this.zzb.last();
    }

    @Override // java.util.NavigableMap
    public final Map.Entry lowerEntry(Object obj) {
        return headMap(obj, false).lastEntry();
    }

    @Override // java.util.NavigableMap
    public final Object lowerKey(Object obj) {
        return zzrh.zzc(lowerEntry(obj));
    }

    @Override // java.util.NavigableMap
    public final /* synthetic */ NavigableSet navigableKeySet() {
        return this.zzb;
    }

    @Override // java.util.NavigableMap
    @Deprecated
    public final Map.Entry pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableMap
    @Deprecated
    public final Map.Entry pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.zzc.size();
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* bridge */ /* synthetic */ SortedMap subMap(Object obj, Object obj2) {
        return subMap(obj, true, obj2, false);
    }

    @Override // java.util.NavigableMap, java.util.SortedMap
    public final /* synthetic */ SortedMap tailMap(Object obj) {
        return tailMap(obj, true);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqx, java.util.Map
    public final /* synthetic */ Collection values() {
        return this.zzc;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqx
    public final zzqz zzf() {
        return isEmpty() ? zzrs.zza : new zzrb(this);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqx
    /* JADX INFO: renamed from: zzg */
    public final /* synthetic */ zzqz keySet() {
        return this.zzb;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqx
    public final zzqz zzh() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqx
    /* JADX INFO: renamed from: zzi */
    public final zzqp values() {
        return this.zzc;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqx
    public final zzqp zzj() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqx
    public final boolean zzk() {
        return this.zzb.zzd.zzf() || this.zzc.zzf();
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: zzn, reason: merged with bridge method [inline-methods] */
    public final zzrc headMap(Object obj, boolean z) {
        obj.getClass();
        return zzs(0, this.zzb.zzu(obj, z));
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: zzo, reason: merged with bridge method [inline-methods] */
    public final zzrc subMap(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (((zzrd) this.zzb).zza.compare(obj, obj2) <= 0) {
            return headMap(obj2, z2).tailMap(obj, z);
        }
        zg0.p(zzps.zzc("expected fromKey <= toKey but %s > %s", obj, obj2));
        return null;
    }

    @Override // java.util.NavigableMap
    /* JADX INFO: renamed from: zzp, reason: merged with bridge method [inline-methods] */
    public final zzrc tailMap(Object obj, boolean z) {
        obj.getClass();
        return zzs(this.zzb.zzv(obj, z), this.zzc.size());
    }

    public final /* synthetic */ zzrt zzq() {
        return this.zzb;
    }

    public final /* synthetic */ zzqu zzr() {
        return this.zzc;
    }
}
