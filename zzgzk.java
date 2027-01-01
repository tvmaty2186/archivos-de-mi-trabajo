package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgzk extends zzgyv {
    Object[] zzd;
    private int zze;

    public zzgzk(int i2, boolean z) {
        super(i2);
        this.zzd = new Object[zzgzl.zzo(i2)];
    }

    @Override // com.google.android.gms.internal.ads.zzgyv, com.google.android.gms.internal.ads.zzgyw
    public final /* bridge */ /* synthetic */ zzgyw zzd(Object obj) {
        zzf(obj);
        return this;
    }

    public final zzgzk zzf(Object obj) {
        obj.getClass();
        if (this.zzd != null) {
            int iZzo = zzgzl.zzo(this.zzb);
            Object[] objArr = this.zzd;
            if (iZzo <= objArr.length) {
                int length = objArr.length - 1;
                int iHashCode = obj.hashCode();
                int iZza = zzgyu.zza(iHashCode);
                while (true) {
                    int i2 = iZza & length;
                    Object[] objArr2 = this.zzd;
                    Object obj2 = objArr2[i2];
                    if (obj2 == null) {
                        objArr2[i2] = obj;
                        this.zze += iHashCode;
                        zza(obj);
                        return this;
                    }
                    if (obj2.equals(obj)) {
                        return this;
                    }
                    iZza = i2 + 1;
                }
            }
        }
        this.zzd = null;
        zza(obj);
        return this;
    }

    public final zzgzk zzg(Iterable iterable) {
        iterable.getClass();
        if (this.zzd == null) {
            zzc(iterable);
            return this;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            zzf(it.next());
        }
        return this;
    }

    public final zzgzl zzh() {
        zzgzl zzgzlVarZzw;
        int i2 = this.zzb;
        if (i2 == 0) {
            return zzhbc.zza;
        }
        if (i2 == 1) {
            Object obj = this.zza[0];
            Objects.requireNonNull(obj);
            return new zzhbm(obj);
        }
        if (this.zzd == null || zzgzl.zzo(i2) != this.zzd.length) {
            zzgzlVarZzw = zzgzl.zzw(this.zzb, this.zza);
            this.zzb = zzgzlVarZzw.size();
        } else {
            int i3 = this.zzb;
            Object[] objArrCopyOf = this.zza;
            if (zzgzl.zzx(i3, objArrCopyOf.length)) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
            }
            int i4 = this.zze;
            Object[] objArr = this.zzd;
            zzgzlVarZzw = new zzhbc(objArrCopyOf, i4, objArr, objArr.length - 1, this.zzb);
        }
        this.zzc = true;
        this.zzd = null;
        return zzgzlVarZzw;
    }

    public zzgzk() {
        super(4);
    }
}
