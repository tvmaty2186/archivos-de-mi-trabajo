package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zziov implements Iterator {
    int zza = 0;
    final /* synthetic */ zziow zzb;

    public zziov(zziow zziowVar) {
        this.zzb = zziowVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.zza;
        zziow zziowVar = this.zzb;
        return i2 < zziowVar.zza.size() || zziowVar.zzb.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.zza;
        zziow zziowVar = this.zzb;
        List list = zziowVar.zza;
        if (i2 >= list.size()) {
            list.add(zziowVar.zzb.next());
            return next();
        }
        int i3 = this.zza;
        this.zza = i3 + 1;
        return list.get(i3);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
