package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcjx implements Iterable {
    private final List zza = new ArrayList();

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.zza.iterator();
    }

    public final boolean zza(zzcir zzcirVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterator();
        while (it.hasNext()) {
            zzcjw zzcjwVar = (zzcjw) it.next();
            if (zzcjwVar.zza == zzcirVar) {
                arrayList.add(zzcjwVar);
            }
        }
        int i2 = 0;
        if (arrayList.isEmpty()) {
            return false;
        }
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((zzcjw) obj).zzb.zzl();
        }
        return true;
    }

    @Nullable
    public final zzcjw zzb(zzcir zzcirVar) {
        Iterator it = iterator();
        while (it.hasNext()) {
            zzcjw zzcjwVar = (zzcjw) it.next();
            if (zzcjwVar.zza == zzcirVar) {
                return zzcjwVar;
            }
        }
        return null;
    }

    public final void zzc(zzcjw zzcjwVar) {
        this.zza.add(zzcjwVar);
    }

    public final void zzd(zzcjw zzcjwVar) {
        this.zza.remove(zzcjwVar);
    }
}
