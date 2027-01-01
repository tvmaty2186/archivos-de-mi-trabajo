package com.google.android.gms.internal.ads;

import defpackage.gha;
import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzhbi extends zzhbh implements SortedSet {
    public zzhbi(SortedSet sortedSet, zzgwa zzgwaVar) {
        super(sortedSet, zzgwaVar);
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedSet) this.zza).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        Iterator it = this.zza.iterator();
        it.getClass();
        zzgwa zzgwaVar = this.zzb;
        zzgwaVar.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            if (zzgwaVar.zza(next)) {
                return next;
            }
        }
        gha.e();
        return null;
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new zzhbi(((SortedSet) this.zza).headSet(obj), this.zzb);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        SortedSet sortedSetHeadSet = (SortedSet) this.zza;
        while (true) {
            zzgwa zzgwaVar = this.zzb;
            Object objLast = sortedSetHeadSet.last();
            if (zzgwaVar.zza(objLast)) {
                return objLast;
            }
            sortedSetHeadSet = sortedSetHeadSet.headSet(objLast);
        }
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new zzhbi(((SortedSet) this.zza).subSet(obj, obj2), this.zzb);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new zzhbi(((SortedSet) this.zza).tailSet(obj), this.zzb);
    }
}
