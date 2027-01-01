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
final class zzifn extends zzifj implements RandomAccess, zzihe, zziir {
    private static final boolean[] zza;
    private static final zzifn zzb;
    private boolean[] zzc;
    private int zzd;

    static {
        boolean[] zArr = new boolean[0];
        zza = zArr;
        zzb = new zzifn(zArr, 0, false);
    }

    public zzifn() {
        this(zza, 0, true);
    }

    public static zzifn zzd() {
        return zzb;
    }

    private final void zzi(int i2) {
        if (i2 < 0 || i2 >= this.zzd) {
            l2c.i(zzj(i2));
        }
    }

    private final String zzj(int i2) {
        int i3 = this.zzd;
        return k5c.g(i2, i3, "Index:", ", Size:", new StringBuilder(String.valueOf(i2).length() + 13 + String.valueOf(i3).length()));
    }

    @Override // com.google.android.gms.internal.ads.zzifj, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i2, Object obj) {
        int i3;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        zzdZ();
        if (i2 < 0 || i2 > (i3 = this.zzd)) {
            l2c.i(zzj(i2));
            return;
        }
        int i4 = i2 + 1;
        boolean[] zArr = this.zzc;
        int length = zArr.length;
        if (i3 < length) {
            System.arraycopy(zArr, i2, zArr, i4, i3 - i2);
        } else {
            boolean[] zArr2 = new boolean[k5c.c(length, 3, 2, 1, 10)];
            System.arraycopy(this.zzc, 0, zArr2, 0, i2);
            System.arraycopy(this.zzc, i2, zArr2, i4, this.zzd - i2);
            this.zzc = zArr2;
        }
        this.zzc[i2] = zBooleanValue;
        this.zzd++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzifj, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        zzdZ();
        collection.getClass();
        if (!(collection instanceof zzifn)) {
            return super.addAll(collection);
        }
        zzifn zzifnVar = (zzifn) collection;
        int i2 = zzifnVar.zzd;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.zzd;
        if (Integer.MAX_VALUE - i3 < i2) {
            kd4.p();
            return false;
        }
        int i4 = i3 + i2;
        boolean[] zArr = this.zzc;
        if (i4 > zArr.length) {
            this.zzc = Arrays.copyOf(zArr, i4);
        }
        System.arraycopy(zzifnVar.zzc, 0, this.zzc, this.zzd, zzifnVar.zzd);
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
        if (!(obj instanceof zzifn)) {
            return super.equals(obj);
        }
        zzifn zzifnVar = (zzifn) obj;
        if (this.zzd != zzifnVar.zzd) {
            return false;
        }
        boolean[] zArr = zzifnVar.zzc;
        for (int i2 = 0; i2 < this.zzd; i2++) {
            if (this.zzc[i2] != zArr[i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i2) {
        zzi(i2);
        return Boolean.valueOf(this.zzc[i2]);
    }

    @Override // com.google.android.gms.internal.ads.zzifj, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iZzb = 1;
        for (int i2 = 0; i2 < this.zzd; i2++) {
            iZzb = (iZzb * 31) + zzihp.zzb(this.zzc[i2]);
        }
        return iZzb;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i2 = this.zzd;
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.zzc[i3] == zBooleanValue) {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzifj, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i2) {
        zzdZ();
        zzi(i2);
        boolean[] zArr = this.zzc;
        boolean z = zArr[i2];
        int i3 = this.zzd;
        if (i2 < i3 - 1) {
            System.arraycopy(zArr, i2 + 1, zArr, i2, (i3 - i2) - 1);
        }
        this.zzd--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        zzdZ();
        if (i3 < i2) {
            l2c.i("toIndex < fromIndex");
            return;
        }
        boolean[] zArr = this.zzc;
        System.arraycopy(zArr, i3, zArr, i2, this.zzd - i3);
        this.zzd -= i3 - i2;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzifj, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i2, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        zzdZ();
        zzi(i2);
        boolean[] zArr = this.zzc;
        boolean z = zArr[i2];
        zArr[i2] = zBooleanValue;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zziho, com.google.android.gms.internal.ads.zzihe
    /* JADX INFO: renamed from: zze */
    public final zzihe zzh(int i2) {
        if (i2 >= this.zzd) {
            return new zzifn(i2 == 0 ? zza : Arrays.copyOf(this.zzc, i2), this.zzd, true);
        }
        gx8.c();
        return null;
    }

    public final boolean zzf(int i2) {
        zzi(i2);
        return this.zzc[i2];
    }

    public final void zzg(boolean z) {
        zzdZ();
        int i2 = this.zzd;
        int length = this.zzc.length;
        if (i2 == length) {
            boolean[] zArr = new boolean[k5c.c(length, 3, 2, 1, 10)];
            System.arraycopy(this.zzc, 0, zArr, 0, this.zzd);
            this.zzc = zArr;
        }
        boolean[] zArr2 = this.zzc;
        int i3 = this.zzd;
        this.zzd = i3 + 1;
        zArr2[i3] = z;
    }

    private zzifn(boolean[] zArr, int i2, boolean z) {
        super(z);
        this.zzc = zArr;
        this.zzd = i2;
    }

    @Override // com.google.android.gms.internal.ads.zzifj, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zzg(((Boolean) obj).booleanValue());
        return true;
    }
}
