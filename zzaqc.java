package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaqc implements zzaoc {
    private final List zza;
    private final long[] zzb;
    private final long[] zzc;

    public zzaqc(List list) {
        this.zza = Collections.unmodifiableList(new ArrayList(list));
        int size = list.size();
        this.zzb = new long[size + size];
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzaps zzapsVar = (zzaps) list.get(i2);
            long[] jArr = this.zzb;
            int i3 = i2 + i2;
            jArr[i3] = zzapsVar.zzb;
            jArr[i3 + 1] = zzapsVar.zzc;
        }
        long[] jArr2 = this.zzb;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.zzc = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final int zza() {
        return this.zzc.length;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final long zzb(int i2) {
        zzgvz.zza(i2 >= 0);
        long[] jArr = this.zzc;
        zzgvz.zza(i2 < jArr.length);
        return jArr[i2];
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final List zzc(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (true) {
            List list = this.zza;
            if (i2 >= list.size()) {
                break;
            }
            long[] jArr = this.zzb;
            int i3 = i2 + i2;
            if (jArr[i3] <= j && j < jArr[i3 + 1]) {
                zzaps zzapsVar = (zzaps) list.get(i2);
                zzcy zzcyVar = zzapsVar.zza;
                if (zzcyVar.zze == -3.4028235E38f) {
                    arrayList2.add(zzapsVar);
                } else {
                    arrayList.add(zzcyVar);
                }
            }
            i2++;
        }
        Collections.sort(arrayList2, zzaqb.zza);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            zzcx zzcxVarZza = ((zzaps) arrayList2.get(i4)).zza.zza();
            zzcxVarZza.zzf((-1) - i4, 1);
            arrayList.add(zzcxVarZza.zzr());
        }
        return arrayList;
    }
}
