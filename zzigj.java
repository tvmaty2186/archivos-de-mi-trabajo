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
final class zzigj extends zzifj implements RandomAccess, zzihf, zziir {
    private static final double[] zza;
    private static final zzigj zzb;
    private double[] zzc;
    private int zzd;

    static {
        double[] dArr = new double[0];
        zza = dArr;
        zzb = new zzigj(dArr, 0, false);
    }

    public zzigj() {
        this(zza, 0, true);
    }

    public static zzigj zzd() {
        return zzb;
    }

    private final void zzj(int i2) {
        if (i2 < 0 || i2 >= this.zzd) {
            l2c.i(zzk(i2));
        }
    }

    private final String zzk(int i2) {
        int i3 = this.zzd;
        return k5c.g(i2, i3, "Index:", ", Size:", new StringBuilder(String.valueOf(i2).length() + 13 + String.valueOf(i3).length()));
    }

    @Override // com.google.android.gms.internal.ads.zzifj, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i2, Object obj) {
        int i3;
        double dDoubleValue = ((Double) obj).doubleValue();
        zzdZ();
        if (i2 < 0 || i2 > (i3 = this.zzd)) {
            l2c.i(zzk(i2));
            return;
        }
        int i4 = i2 + 1;
        double[] dArr = this.zzc;
        int length = dArr.length;
        if (i3 < length) {
            System.arraycopy(dArr, i2, dArr, i4, i3 - i2);
        } else {
            double[] dArr2 = new double[k5c.c(length, 3, 2, 1, 10)];
            System.arraycopy(this.zzc, 0, dArr2, 0, i2);
            System.arraycopy(this.zzc, i2, dArr2, i4, this.zzd - i2);
            this.zzc = dArr2;
        }
        this.zzc[i2] = dDoubleValue;
        this.zzd++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzifj, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        zzdZ();
        collection.getClass();
        if (!(collection instanceof zzigj)) {
            return super.addAll(collection);
        }
        zzigj zzigjVar = (zzigj) collection;
        int i2 = zzigjVar.zzd;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.zzd;
        if (Integer.MAX_VALUE - i3 < i2) {
            kd4.p();
            return false;
        }
        int i4 = i3 + i2;
        double[] dArr = this.zzc;
        if (i4 > dArr.length) {
            this.zzc = Arrays.copyOf(dArr, i4);
        }
        System.arraycopy(zzigjVar.zzc, 0, this.zzc, this.zzd, zzigjVar.zzd);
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
        if (!(obj instanceof zzigj)) {
            return super.equals(obj);
        }
        zzigj zzigjVar = (zzigj) obj;
        if (this.zzd != zzigjVar.zzd) {
            return false;
        }
        double[] dArr = zzigjVar.zzc;
        for (int i2 = 0; i2 < this.zzd; i2++) {
            if (Double.doubleToLongBits(this.zzc[i2]) != Double.doubleToLongBits(dArr[i2])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i2) {
        zzj(i2);
        return Double.valueOf(this.zzc[i2]);
    }

    @Override // com.google.android.gms.internal.ads.zzifj, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i2 = 1;
        for (int i3 = 0; i3 < this.zzd; i3++) {
            long jDoubleToLongBits = Double.doubleToLongBits(this.zzc[i3]);
            byte[] bArr = zzihp.zza;
            i2 = (i2 * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
        }
        return i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i2 = this.zzd;
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.zzc[i3] == dDoubleValue) {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzifj, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i2) {
        zzdZ();
        zzj(i2);
        double[] dArr = this.zzc;
        double d = dArr[i2];
        int i3 = this.zzd;
        if (i2 < i3 - 1) {
            System.arraycopy(dArr, i2 + 1, dArr, i2, (i3 - i2) - 1);
        }
        this.zzd--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        zzdZ();
        if (i3 < i2) {
            l2c.i("toIndex < fromIndex");
            return;
        }
        double[] dArr = this.zzc;
        System.arraycopy(dArr, i3, dArr, i2, this.zzd - i3);
        this.zzd -= i3 - i2;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzifj, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i2, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        zzdZ();
        zzj(i2);
        double[] dArr = this.zzc;
        double d = dArr[i2];
        dArr[i2] = dDoubleValue;
        return Double.valueOf(d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zziho, com.google.android.gms.internal.ads.zzihe
    /* JADX INFO: renamed from: zze */
    public final zzihf zzh(int i2) {
        if (i2 >= this.zzd) {
            return new zzigj(i2 == 0 ? zza : Arrays.copyOf(this.zzc, i2), this.zzd, true);
        }
        gx8.c();
        return null;
    }

    public final double zzf(int i2) {
        zzj(i2);
        return this.zzc[i2];
    }

    public final void zzg(double d) {
        zzdZ();
        int i2 = this.zzd;
        int length = this.zzc.length;
        if (i2 == length) {
            double[] dArr = new double[k5c.c(length, 3, 2, 1, 10)];
            System.arraycopy(this.zzc, 0, dArr, 0, this.zzd);
            this.zzc = dArr;
        }
        double[] dArr2 = this.zzc;
        int i3 = this.zzd;
        this.zzd = i3 + 1;
        dArr2[i3] = d;
    }

    public final void zzi(int i2) {
        int length = this.zzc.length;
        if (i2 <= length) {
            return;
        }
        if (length == 0) {
            this.zzc = new double[Math.max(i2, 10)];
            return;
        }
        while (length < i2) {
            length = k5c.c(length, 3, 2, 1, 10);
        }
        this.zzc = Arrays.copyOf(this.zzc, length);
    }

    private zzigj(double[] dArr, int i2, boolean z) {
        super(z);
        this.zzc = dArr;
        this.zzd = i2;
    }

    @Override // com.google.android.gms.internal.ads.zzifj, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zzg(((Double) obj).doubleValue());
        return true;
    }
}
