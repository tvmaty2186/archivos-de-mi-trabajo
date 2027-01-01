package com.google.ads.interactivemedia.v3.internal;

import defpackage.gha;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzrt extends zzrd {
    static final zzrt zzc;
    final transient zzqu zzd;

    static {
        int i2 = zzqu.zzd;
        zzc = new zzrt(zzrm.zza, zzrj.zza);
    }

    public zzrt(zzqu zzquVar, Comparator comparator) {
        super(comparator);
        this.zzd = zzquVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzrd, java.util.NavigableSet
    public final Object ceiling(Object obj) {
        zzqu zzquVar = this.zzd;
        int iZzv = zzv(obj, true);
        if (iZzv == zzquVar.size()) {
            return null;
        }
        return zzquVar.get(iZzv);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqp, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (Collections.binarySearch(this.zzd, obj, ((zzrd) this).zza) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        if (collection instanceof zzri) {
            collection = ((zzri) collection).zza();
        }
        Comparator comparator = ((zzrd) this).zza;
        if (!zzrz.zza(comparator, collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        zzsb zzsbVarListIterator = this.zzd.listIterator(0);
        Iterator it = collection.iterator();
        if (!zzsbVarListIterator.hasNext()) {
            return false;
        }
        Object next = it.next();
        E next2 = zzsbVarListIterator.next();
        while (true) {
            try {
                int iCompare = comparator.compare(next2, next);
                if (iCompare < 0) {
                    if (!zzsbVarListIterator.hasNext()) {
                        return false;
                    }
                    next2 = zzsbVarListIterator.next();
                } else {
                    if (iCompare != 0) {
                        return false;
                    }
                    if (!it.hasNext()) {
                        return true;
                    }
                    next = it.next();
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqz, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        zzqu zzquVar = this.zzd;
        if (zzquVar.size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        if (!zzrz.zza(((zzrd) this).zza, set)) {
            return containsAll(set);
        }
        Iterator it = set.iterator();
        try {
            zzsb zzsbVarListIterator = zzquVar.listIterator(0);
            while (zzsbVarListIterator.hasNext()) {
                E next = zzsbVarListIterator.next();
                Object next2 = it.next();
                if (next2 == null || ((zzrd) this).zza.compare(next, next2) != 0) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzrd, java.util.SortedSet
    public final Object first() {
        if (!isEmpty()) {
            return this.zzd.get(0);
        }
        gha.e();
        return null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzrd, java.util.NavigableSet
    public final Object floor(Object obj) {
        int iZzu = zzu(obj, true) - 1;
        if (iZzu == -1) {
            return null;
        }
        return this.zzd.get(iZzu);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzrd, java.util.NavigableSet
    public final Object higher(Object obj) {
        zzqu zzquVar = this.zzd;
        int iZzv = zzv(obj, false);
        if (iZzv == zzquVar.size()) {
            return null;
        }
        return zzquVar.get(iZzv);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzrd, com.google.ads.interactivemedia.v3.internal.zzqz, com.google.ads.interactivemedia.v3.internal.zzqp, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return this.zzd.listIterator(0);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzrd, java.util.SortedSet
    public final Object last() {
        if (isEmpty()) {
            gha.e();
            return null;
        }
        zzqu zzquVar = this.zzd;
        return zzquVar.get(zzquVar.size() - 1);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzrd, java.util.NavigableSet
    public final Object lower(Object obj) {
        int iZzu = zzu(obj, false) - 1;
        if (iZzu == -1) {
            return null;
        }
        return this.zzd.get(iZzu);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzd.size();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzrd, com.google.ads.interactivemedia.v3.internal.zzqz, com.google.ads.interactivemedia.v3.internal.zzqp
    /* JADX INFO: renamed from: zza */
    public final zzsa iterator() {
        return this.zzd.listIterator(0);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqp
    public final Object[] zzb() {
        return this.zzd.zzb();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqp
    public final int zzc() {
        return this.zzd.zzc();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqp
    public final int zzd() {
        return this.zzd.zzd();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqz, com.google.ads.interactivemedia.v3.internal.zzqp
    public final zzqu zze() {
        return this.zzd;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqp
    public final boolean zzf() {
        return this.zzd.zzf();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqp
    public final int zzg(Object[] objArr, int i2) {
        return this.zzd.zzg(objArr, 0);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzrd
    public final zzrd zzo(Object obj, boolean z) {
        return zzw(0, zzu(obj, z));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzrd
    public final zzrd zzp(Object obj, boolean z, Object obj2, boolean z2) {
        return zzq(obj, z).zzo(obj2, z2);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzrd
    public final zzrd zzq(Object obj, boolean z) {
        return zzw(zzv(obj, z), this.zzd.size());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzrd
    public final zzrd zzs() {
        Comparator comparatorReverseOrder = Collections.reverseOrder(((zzrd) this).zza);
        return isEmpty() ? zzrd.zzh(comparatorReverseOrder) : new zzrt(this.zzd.zzh(), comparatorReverseOrder);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzrd, java.util.NavigableSet
    /* JADX INFO: renamed from: zzt */
    public final zzsa descendingIterator() {
        return this.zzd.zzh().listIterator(0);
    }

    public final int zzu(Object obj, boolean z) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.zzd, obj, ((zzrd) this).zza);
        if (iBinarySearch >= 0) {
            return z ? iBinarySearch + 1 : iBinarySearch;
        }
        return ~iBinarySearch;
    }

    public final int zzv(Object obj, boolean z) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.zzd, obj, ((zzrd) this).zza);
        if (iBinarySearch >= 0) {
            return z ? iBinarySearch : iBinarySearch + 1;
        }
        return ~iBinarySearch;
    }

    public final zzrt zzw(int i2, int i3) {
        if (i2 == 0) {
            if (i3 == this.zzd.size()) {
                return this;
            }
            i2 = 0;
        }
        if (i2 >= i3) {
            return zzrd.zzh(((zzrd) this).zza);
        }
        zzqu zzquVar = this.zzd;
        return new zzrt(zzquVar.subList(i2, i3), ((zzrd) this).zza);
    }
}
