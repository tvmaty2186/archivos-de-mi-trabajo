package com.google.ads.interactivemedia.v3.internal;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zzqz<E> extends zzqp<E> implements Set<E> {
    private transient zzqu zza;

    private static zzqz zzh(int i2, Object... objArr) {
        if (i2 == 0) {
            return zzrs.zza;
        }
        if (i2 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new zzrx(obj);
        }
        int iZzk = zzk(i2);
        Object[] objArr2 = new Object[iZzk];
        int i3 = iZzk - 1;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            Object obj2 = objArr[i6];
            zzrk.zzb(obj2, i6);
            int iHashCode = obj2.hashCode();
            int iZza = zzqm.zza(iHashCode);
            while (true) {
                int i7 = iZza & i3;
                Object obj3 = objArr2[i7];
                if (obj3 == null) {
                    objArr[i5] = obj2;
                    objArr2[i7] = obj2;
                    i4 += iHashCode;
                    i5++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iZza++;
            }
        }
        Arrays.fill(objArr, i5, i2, (Object) null);
        if (i5 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new zzrx(obj4);
        }
        if (zzk(i5) < iZzk / 2) {
            return zzh(i5, objArr);
        }
        int length = objArr.length;
        if (i5 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i5);
        }
        return new zzrs(objArr, i4, objArr2, i3, i5);
    }

    public static zzqz zzj(Object obj) {
        return new zzrx(obj);
    }

    public static int zzk(int i2) {
        int iMax = Math.max(i2, 2);
        if (iMax >= 751619276) {
            zzpn.zzb(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1);
        do {
            iHighestOneBit += iHighestOneBit;
        } while (((double) iHighestOneBit) * 0.7d < iMax);
        return iHighestOneBit;
    }

    public static zzqz zzl(Collection collection) {
        if ((collection instanceof zzqz) && !(collection instanceof SortedSet)) {
            zzqz zzqzVar = (zzqz) collection;
            if (!zzqzVar.zzf()) {
                return zzqzVar;
            }
        }
        Object[] array = collection.toArray();
        return zzh(array.length, array);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof zzqz) && zzi() && ((zzqz) obj).zzi() && hashCode() != obj.hashCode()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                return size() == set.size() && containsAll(set);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return zzrw.zzb(this);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzqp, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: zza */
    public abstract zzsa iterator();

    @Override // com.google.ads.interactivemedia.v3.internal.zzqp
    public zzqu zze() {
        zzqu zzquVar = this.zza;
        if (zzquVar != null) {
            return zzquVar;
        }
        zzqu zzquVarZzm = zzm();
        this.zza = zzquVarZzm;
        return zzquVarZzm;
    }

    public boolean zzi() {
        return false;
    }

    public zzqu zzm() {
        Object[] array = toArray();
        int i2 = zzqu.zzd;
        return zzqu.zzm(array, array.length);
    }
}
