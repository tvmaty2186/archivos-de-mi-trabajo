package com.google.ads.interactivemedia.v3.internal;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzqw {
    Object[] zza;
    int zzb;
    zzqv zzc;

    public zzqw(int i2) {
        this.zza = new Object[i2 + i2];
        this.zzb = 0;
    }

    private final void zzd(int i2) {
        Object[] objArr = this.zza;
        int length = objArr.length;
        int i3 = i2 + i2;
        if (i3 > length) {
            this.zza = Arrays.copyOf(objArr, zzqo.zza(length, i3));
        }
    }

    public final zzqw zza(Object obj, Object obj2) {
        zzd(this.zzb + 1);
        zzpz.zza(obj, obj2);
        Object[] objArr = this.zza;
        int i2 = this.zzb;
        int i3 = i2 + i2;
        objArr[i3] = obj;
        objArr[i3 + 1] = obj2;
        this.zzb = i2 + 1;
        return this;
    }

    public final zzqw zzb(Iterable iterable) {
        if (iterable instanceof Collection) {
            zzd(((Collection) iterable).size() + this.zzb);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zza(entry.getKey(), entry.getValue());
        }
        return this;
    }

    public final zzqx zzc() {
        zzqv zzqvVar = this.zzc;
        if (zzqvVar != null) {
            throw zzqvVar.zza();
        }
        zzrr zzrrVarZzl = zzrr.zzl(this.zzb, this.zza, this);
        zzqv zzqvVar2 = this.zzc;
        if (zzqvVar2 == null) {
            return zzrrVarZzl;
        }
        throw zzqvVar2.zza();
    }

    public zzqw() {
        this(4);
    }
}
