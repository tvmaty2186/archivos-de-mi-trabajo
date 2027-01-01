package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zzaag implements zzabk {
    public static final Comparator zza = zzaaf.zza;
    protected final zzbg zzb;
    protected final int zzc;
    protected final int[] zzd;
    private final zzv[] zze;
    private int zzf;

    public zzaag(zzbg zzbgVar, int[] iArr, int i2, Comparator comparator) {
        zzv[] zzvVarArr;
        int length = iArr.length;
        zzgvz.zzh(length > 0);
        zzbgVar.getClass();
        this.zzb = zzbgVar;
        this.zzc = length;
        this.zze = new zzv[length];
        int i3 = 0;
        while (true) {
            int length2 = iArr.length;
            zzvVarArr = this.zze;
            if (i3 >= length2) {
                break;
            }
            zzvVarArr[i3] = zzbgVar.zza(iArr[i3]);
            i3++;
        }
        comparator.getClass();
        Arrays.sort(zzvVarArr, comparator);
        this.zzd = new int[this.zzc];
        for (int i4 = 0; i4 < this.zzc; i4++) {
            this.zzd[i4] = zzbgVar.zzb(this.zze[i4]);
        }
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            zzaag zzaagVar = (zzaag) obj;
            if (this.zzb.equals(zzaagVar.zzb) && Arrays.equals(this.zzd, zzaagVar.zzd)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.zzf;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Arrays.hashCode(this.zzd) + (System.identityHashCode(this.zzb) * 31);
        this.zzf = iHashCode;
        return iHashCode;
    }

    @Override // com.google.android.gms.internal.ads.zzabp
    public final zzbg zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzabp
    public final zzv zzb(int i2) {
        return this.zze[i2];
    }

    @Override // com.google.android.gms.internal.ads.zzabk
    public final zzv zzc() {
        return this.zze[0];
    }

    @Override // com.google.android.gms.internal.ads.zzabp
    public final int zze() {
        return this.zzd.length;
    }

    @Override // com.google.android.gms.internal.ads.zzabp
    public final int zzf(int i2) {
        return this.zzd[i2];
    }

    @Override // com.google.android.gms.internal.ads.zzabp
    public final int zzg(int i2) {
        for (int i3 = 0; i3 < this.zzc; i3++) {
            if (this.zzd[i3] == i2) {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzabk
    public final int zzh() {
        return this.zzd[0];
    }
}
