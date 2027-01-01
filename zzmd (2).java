package com.google.android.gms.internal.measurement;

import defpackage.gx8;
import defpackage.jl5;
import defpackage.k5c;
import defpackage.l2c;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzmd<E> extends zzis<E> implements RandomAccess {
    private static final Object[] zza;
    private static final zzmd<Object> zzb;
    private E[] zzc;
    private int zzd;

    static {
        Object[] objArr = new Object[0];
        zza = objArr;
        zzb = new zzmd<>(objArr, 0, false);
    }

    public zzmd() {
        this(zza, 0, true);
    }

    private static int zzc(int i2) {
        return k5c.c(i2, 3, 2, 1, 10);
    }

    private final String zzd(int i2) {
        return jl5.e(i2, this.zzd, "Index:", ", Size:");
    }

    private final void zze(int i2) {
        if (i2 < 0 || i2 >= this.zzd) {
            l2c.i(zzd(i2));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractList, java.util.List
    public final void add(int i2, E e) {
        int i3;
        zza();
        if (i2 < 0 || i2 > (i3 = this.zzd)) {
            l2c.i(zzd(i2));
            return;
        }
        E[] eArr = this.zzc;
        if (i3 < eArr.length) {
            System.arraycopy(eArr, i2, eArr, i2 + 1, i3 - i2);
        } else {
            E[] eArr2 = (E[]) new Object[zzc(eArr.length)];
            System.arraycopy(this.zzc, 0, eArr2, 0, i2);
            System.arraycopy(this.zzc, i2, eArr2, i2 + 1, this.zzd - i2);
            this.zzc = eArr2;
        }
        this.zzc[i2] = e;
        this.zzd++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i2) {
        zze(i2);
        return this.zzc[i2];
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractList, java.util.List
    public final E remove(int i2) {
        zza();
        zze(i2);
        E[] eArr = this.zzc;
        E e = eArr[i2];
        int i3 = this.zzd;
        if (i2 < i3 - 1) {
            System.arraycopy(eArr, i2 + 1, eArr, i2, (i3 - i2) - 1);
        }
        this.zzd--;
        ((AbstractList) this).modCount++;
        return e;
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractList, java.util.List
    public final E set(int i2, E e) {
        zza();
        zze(i2);
        E[] eArr = this.zzc;
        E e2 = eArr[i2];
        eArr[i2] = e;
        ((AbstractList) this).modCount++;
        return e2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.measurement.zzkm
    public final /* synthetic */ zzkm zza(int i2) {
        if (i2 >= this.zzd) {
            return new zzmd(i2 == 0 ? zza : Arrays.copyOf(this.zzc, i2), this.zzd, true);
        }
        gx8.c();
        return null;
    }

    public final void zzb(int i2) {
        E[] eArr = this.zzc;
        if (i2 <= eArr.length) {
            return;
        }
        if (eArr.length == 0) {
            this.zzc = (E[]) new Object[Math.max(i2, 10)];
            return;
        }
        int length = eArr.length;
        while (length < i2) {
            length = zzc(length);
        }
        this.zzc = (E[]) Arrays.copyOf(this.zzc, length);
    }

    private zzmd(E[] eArr, int i2, boolean z) {
        super(z);
        this.zzc = eArr;
        this.zzd = i2;
    }

    public static <E> zzmd<E> zzd() {
        return (zzmd<E>) zzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzis, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e) {
        zza();
        int i2 = this.zzd;
        E[] eArr = this.zzc;
        if (i2 == eArr.length) {
            this.zzc = (E[]) Arrays.copyOf(this.zzc, zzc(eArr.length));
        }
        E[] eArr2 = this.zzc;
        int i3 = this.zzd;
        this.zzd = i3 + 1;
        eArr2[i3] = e;
        ((AbstractList) this).modCount++;
        return true;
    }
}
