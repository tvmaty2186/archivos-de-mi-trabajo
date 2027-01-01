package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.jl5;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzied extends zziee implements Iterable {
    private final ArrayList zza = new ArrayList();

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof zzied) && ((zzied) obj).zza.equals(this.zza);
        }
        return true;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.zza.iterator();
    }

    public final void zza(zziee zzieeVar) {
        this.zza.add(zzieeVar);
    }

    public final int zzb() {
        return this.zza.size();
    }

    public final zziee zzc(int i2) {
        return (zziee) this.zza.get(i2);
    }

    @Override // com.google.android.gms.internal.ads.zziee
    public final String zzd() {
        ArrayList arrayList = this.zza;
        int size = arrayList.size();
        if (size == 1) {
            return ((zziee) arrayList.get(0)).zzd();
        }
        j2b.h(jl5.j(new StringBuilder(String.valueOf(size).length() + 37), "Array must have size 1, but has size ", size));
        return null;
    }
}
