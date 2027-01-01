package com.google.ads.interactivemedia.v3.internal;

import defpackage.gx8;
import defpackage.k5c;
import defpackage.l2c;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzaef extends zzabh implements RandomAccess {
    private static final Object[] zza;
    private static final zzaef zzb;
    private Object[] zzc;
    private int zzd;

    static {
        Object[] objArr = new Object[0];
        zza = objArr;
        zzb = new zzaef(objArr, 0, false);
    }

    public zzaef() {
        this(zza, 0, true);
    }

    public static zzaef zzd() {
        return zzb;
    }

    private static int zze(int i2) {
        return k5c.c(i2, 3, 2, 1, 10);
    }

    private final void zzf(int i2) {
        if (i2 < 0 || i2 >= this.zzd) {
            l2c.i(zzh(i2));
        }
    }

    private final String zzh(int i2) {
        return zzabj.zza(this.zzd, i2, (byte) 13, "Index:", ", Size:");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabh, java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int i3;
        zzaQ();
        if (i2 < 0 || i2 > (i3 = this.zzd)) {
            l2c.i(zzh(i2));
            return;
        }
        int i4 = i2 + 1;
        Object[] objArr = this.zzc;
        int length = objArr.length;
        if (i3 < length) {
            System.arraycopy(objArr, i2, objArr, i4, i3 - i2);
        } else {
            Object[] objArr2 = new Object[zze(length)];
            System.arraycopy(this.zzc, 0, objArr2, 0, i2);
            System.arraycopy(this.zzc, i2, objArr2, i4, this.zzd - i2);
            this.zzc = objArr2;
        }
        this.zzc[i2] = obj;
        this.zzd++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        zzf(i2);
        return this.zzc[i2];
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabh, java.util.AbstractList, java.util.List
    public final Object remove(int i2) {
        zzaQ();
        zzf(i2);
        Object[] objArr = this.zzc;
        Object obj = objArr[i2];
        int i3 = this.zzd;
        if (i2 < i3 - 1) {
            System.arraycopy(objArr, i2 + 1, objArr, i2, (i3 - i2) - 1);
        }
        this.zzd--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabh, java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        zzaQ();
        zzf(i2);
        Object[] objArr = this.zzc;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzada, com.google.ads.interactivemedia.v3.internal.zzacu
    public final /* bridge */ /* synthetic */ zzada zzg(int i2) {
        if (i2 >= this.zzd) {
            return new zzaef(i2 == 0 ? zza : Arrays.copyOf(this.zzc, i2), this.zzd, true);
        }
        gx8.c();
        return null;
    }

    private zzaef(Object[] objArr, int i2, boolean z) {
        super(z);
        this.zzc = objArr;
        this.zzd = i2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabh, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        zzaQ();
        int i2 = this.zzd;
        int length = this.zzc.length;
        if (i2 == length) {
            this.zzc = Arrays.copyOf(this.zzc, zze(length));
        }
        Object[] objArr = this.zzc;
        int i3 = this.zzd;
        this.zzd = i3 + 1;
        objArr[i3] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
