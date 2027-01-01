package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgzd {
    Object[] zza;
    int zzb;
    zzgzc zzc;

    public zzgzd(int i2) {
        this.zza = new Object[i2 + i2];
        this.zzb = 0;
    }

    private final void zze(int i2) {
        Object[] objArr = this.zza;
        int length = objArr.length;
        int i3 = i2 + i2;
        if (i3 > length) {
            this.zza = Arrays.copyOf(objArr, zzgyw.zze(length, i3));
        }
    }

    private final zzgze zzf(boolean z) {
        zzgzc zzgzcVar;
        zzgzc zzgzcVar2;
        if (z && (zzgzcVar2 = this.zzc) != null) {
            throw zzgzcVar2.zza();
        }
        zzhbb zzhbbVarZzh = zzhbb.zzh(this.zzb, this.zza, this);
        if (!z || (zzgzcVar = this.zzc) == null) {
            return zzhbbVarZzh;
        }
        throw zzgzcVar.zza();
    }

    public final zzgzd zza(Object obj, Object obj2) {
        zze(this.zzb + 1);
        zzgxx.zza(obj, obj2);
        Object[] objArr = this.zza;
        int i2 = this.zzb;
        int i3 = i2 + i2;
        objArr[i3] = obj;
        objArr[i3 + 1] = obj2;
        this.zzb = i2 + 1;
        return this;
    }

    public final zzgzd zzb(Iterable iterable) {
        if (iterable instanceof Collection) {
            zze(((Collection) iterable).size() + this.zzb);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zza(entry.getKey(), entry.getValue());
        }
        return this;
    }

    public final zzgze zzc() {
        return zzf(true);
    }

    public final zzgze zzd() {
        return zzf(false);
    }

    public zzgzd() {
        this(4);
    }
}
