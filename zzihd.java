package com.google.android.gms.internal.ads;

import defpackage.gx8;
import defpackage.k5c;
import defpackage.kd4;
import defpackage.l2c;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzihd extends zzifj implements RandomAccess, zzihk, zziir {
    private static final int[] zza;
    private static final zzihd zzb;
    private int[] zzc;
    private int zzd;

    static {
        int[] iArr = new int[0];
        zza = iArr;
        zzb = new zzihd(iArr, 0, false);
    }

    public zzihd() {
        this(zza, 0, true);
    }

    public static zzihd zzd() {
        return zzb;
    }

    private final void zzk(int i2) {
        if (i2 < 0 || i2 >= this.zzd) {
            l2c.i(zzl(i2));
        }
    }

    private final String zzl(int i2) {
        int i3 = this.zzd;
        return k5c.g(i2, i3, "Index:", ", Size:", new StringBuilder(String.valueOf(i2).length() + 13 + String.valueOf(i3).length()));
    }

    @Override // com.google.android.gms.internal.ads.zzifj, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i2, Object obj) {
        int i3;
        int iIntValue = ((Integer) obj).intValue();
        zzdZ();
        if (i2 < 0 || i2 > (i3 = this.zzd)) {
            l2c.i(zzl(i2));
            return;
        }
        int i4 = i2 + 1;
        int[] iArr = this.zzc;
        int length = iArr.length;
        if (i3 < length) {
            System.arraycopy(iArr, i2, iArr, i4, i3 - i2);
        } else {
            int[] iArr2 = new int[k5c.c(length, 3, 2, 1, 10)];
            System.arraycopy(this.zzc, 0, iArr2, 0, i2);
            System.arraycopy(this.zzc, i2, iArr2, i4, this.zzd - i2);
            this.zzc = iArr2;
        }
        this.zzc[i2] = iIntValue;
        this.zzd++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzifj, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        zzdZ();
        collection.getClass();
        if (!(collection instanceof zzihd)) {
            return super.addAll(collection);
        }
        zzihd zzihdVar = (zzihd) collection;
        int i2 = zzihdVar.zzd;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.zzd;
        if (Integer.MAX_VALUE - i3 < i2) {
            kd4.p();
            return false;
        }
        int i4 = i3 + i2;
        int[] iArr = this.zzc;
        if (i4 > iArr.length) {
            this.zzc = Arrays.copyOf(iArr, i4);
        }
        System.arraycopy(zzihdVar.zzc, 0, this.zzc, this.zzd, zzihdVar.zzd);
        this.zzd = i4;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.ads.zzifj, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzihd)) {
            return super.equals(obj);
        }
        zzihd zzihdVar = (zzihd) obj;
        if (this.zzd != zzihdVar.zzd) {
            return false;
        }
        int[] iArr = zzihdVar.zzc;
        for (int i2 = 0; i2 < this.zzd; i2++) {
            if (this.zzc[i2] != iArr[i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i2) {
        zzk(i2);
        return Integer.valueOf(this.zzc[i2]);
    }

    @Override // com.google.android.gms.internal.ads.zzifj, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i2 = 1;
        for (int i3 = 0; i3 < this.zzd; i3++) {
            i2 = (i2 * 31) + this.zzc[i3];
        }
        return i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i2 = this.zzd;
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.zzc[i3] == iIntValue) {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzifj, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i2) {
        zzdZ();
        zzk(i2);
        int[] iArr = this.zzc;
        int i3 = iArr[i2];
        int i4 = this.zzd;
        if (i2 < i4 - 1) {
            System.arraycopy(iArr, i2 + 1, iArr, i2, (i4 - i2) - 1);
        }
        this.zzd--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i3);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        zzdZ();
        if (i3 < i2) {
            l2c.i("toIndex < fromIndex");
            return;
        }
        int[] iArr = this.zzc;
        System.arraycopy(iArr, i3, iArr, i2, this.zzd - i3);
        this.zzd -= i3 - i2;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzifj, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i2, Object obj) {
        return Integer.valueOf(zzg(i2, ((Integer) obj).intValue()));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zziho, com.google.android.gms.internal.ads.zzihe
    /* JADX INFO: renamed from: zze */
    public final zzihk zzh(int i2) {
        if (i2 >= this.zzd) {
            return new zzihd(i2 == 0 ? zza : Arrays.copyOf(this.zzc, i2), this.zzd, true);
        }
        gx8.c();
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzihk
    public final int zzf(int i2) {
        zzk(i2);
        return this.zzc[i2];
    }

    @Override // com.google.android.gms.internal.ads.zzihk
    public final int zzg(int i2, int i3) {
        zzdZ();
        zzk(i2);
        int[] iArr = this.zzc;
        int i4 = iArr[i2];
        iArr[i2] = i3;
        return i4;
    }

    @Override // com.google.android.gms.internal.ads.zzihk
    public final void zzi(int i2) {
        zzdZ();
        int i3 = this.zzd;
        int length = this.zzc.length;
        if (i3 == length) {
            int[] iArr = new int[k5c.c(length, 3, 2, 1, 10)];
            System.arraycopy(this.zzc, 0, iArr, 0, this.zzd);
            this.zzc = iArr;
        }
        int[] iArr2 = this.zzc;
        int i4 = this.zzd;
        this.zzd = i4 + 1;
        iArr2[i4] = i2;
    }

    public final void zzj(int i2) {
        int length = this.zzc.length;
        if (i2 <= length) {
            return;
        }
        if (length == 0) {
            this.zzc = new int[Math.max(i2, 10)];
            return;
        }
        while (length < i2) {
            length = k5c.c(length, 3, 2, 1, 10);
        }
        this.zzc = Arrays.copyOf(this.zzc, length);
    }

    private zzihd(int[] iArr, int i2, boolean z) {
        super(z);
        this.zzc = iArr;
        this.zzd = i2;
    }

    @Override // com.google.android.gms.internal.ads.zzifj, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zzi(((Integer) obj).intValue());
        return true;
    }
}
