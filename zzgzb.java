package com.google.android.gms.internal.ads;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzgzb extends zzgyx implements List, RandomAccess {
    private static final zzhbq zza = new zzgyz(zzhaw.zza, 0);
    public static final /* synthetic */ int zzd = 0;

    public static zzgzb zzi() {
        return zzhaw.zza;
    }

    public static zzgzb zzj(Object obj) {
        Object[] objArr = {obj};
        zzhau.zza(objArr, 1);
        return zzs(objArr, 1);
    }

    public static zzgzb zzk(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        zzhau.zza(objArr, 2);
        return zzs(objArr, 2);
    }

    public static zzgzb zzl(Object obj, Object obj2, Object obj3) {
        Object[] objArr = {obj, obj2, obj3};
        zzhau.zza(objArr, 3);
        return zzs(objArr, 3);
    }

    public static zzgzb zzm(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        Object[] objArr = {obj, obj2, obj3, obj4, obj5};
        zzhau.zza(objArr, 5);
        return zzs(objArr, 5);
    }

    public static zzgzb zzn(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        Object[] objArr = {obj, obj2, obj3, obj4, obj5, obj6};
        zzhau.zza(objArr, 6);
        return zzs(objArr, 6);
    }

    @SafeVarargs
    public static zzgzb zzo(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object... objArr) {
        int length = objArr.length;
        int i2 = length + 12;
        Object[] objArr2 = new Object[i2];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        objArr2[6] = obj7;
        objArr2[7] = obj8;
        objArr2[8] = obj9;
        objArr2[9] = obj10;
        objArr2[10] = obj11;
        objArr2[11] = obj12;
        System.arraycopy(objArr, 0, objArr2, 12, length);
        zzhau.zza(objArr2, i2);
        return zzs(objArr2, i2);
    }

    public static zzgzb zzp(Collection collection) {
        if (!(collection instanceof zzgyx)) {
            Object[] array = collection.toArray();
            int length = array.length;
            zzhau.zza(array, length);
            return zzs(array, length);
        }
        zzgzb zzgzbVarZze = ((zzgyx) collection).zze();
        if (!zzgzbVarZze.zzf()) {
            return zzgzbVarZze;
        }
        Object[] array2 = zzgzbVarZze.toArray();
        return zzs(array2, array2.length);
    }

    public static zzgzb zzq(Object[] objArr) {
        if (objArr.length == 0) {
            return zzhaw.zza;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        int length = objArr2.length;
        zzhau.zza(objArr2, length);
        return zzs(objArr2, length);
    }

    public static zzgzb zzr(Comparator comparator, Iterable iterable) {
        Object[] array = (iterable instanceof Collection ? (Collection) iterable : zzhab.zza(((zzgzb) iterable).listIterator(0))).toArray();
        int length = array.length;
        zzhau.zza(array, length);
        Arrays.sort(array, comparator);
        return zzs(array, length);
    }

    public static zzgzb zzs(Object[] objArr, int i2) {
        return i2 == 0 ? zzhaw.zza : new zzhaw(objArr, i2);
    }

    public static zzgyy zzu(int i2) {
        zzgxx.zzb(i2, "expectedSize");
        return new zzgyy(i2);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i2, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i2, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.zzgyx, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list = (List) obj;
        int size = size();
        if (size != list.size()) {
            return false;
        }
        if (list instanceof RandomAccess) {
            for (int i2 = 0; i2 < size; i2++) {
                if (!Objects.equals(get(i2), list.get(i2))) {
                    return false;
                }
            }
            return true;
        }
        Iterator it = iterator();
        Iterator it2 = list.iterator();
        while (it.hasNext()) {
            if (!it2.hasNext() || !Objects.equals(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int iHashCode = 1;
        for (int i2 = 0; i2 < size; i2++) {
            iHashCode = (iHashCode * 31) + get(i2).hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (obj.equals(get(i2))) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzgyx, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final /* synthetic */ ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    @Deprecated
    public final Object remove(int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final Object set(int i2, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.zzgyx
    /* JADX INFO: renamed from: zza */
    public final zzhbp iterator() {
        return listIterator(0);
    }

    @Override // com.google.android.gms.internal.ads.zzgyx
    public int zzg(Object[] objArr, int i2) {
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            objArr[i2 + i3] = get(i3);
        }
        return i2 + size;
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: zzh, reason: merged with bridge method [inline-methods] */
    public zzgzb subList(int i2, int i3) {
        zzgvz.zzn(i2, i3, size());
        int i4 = i3 - i2;
        if (i4 == size()) {
            return this;
        }
        return i4 == 0 ? zzhaw.zza : new zzgza(this, i2, i4);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: zzt, reason: merged with bridge method [inline-methods] */
    public final zzhbq listIterator(int i2) {
        zzgvz.zzm(i2, size(), TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        return isEmpty() ? zza : new zzgyz(this, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzgyx
    @Deprecated
    public final zzgzb zze() {
        return this;
    }
}
