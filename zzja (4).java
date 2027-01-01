package com.google.android.gms.internal.measurement;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzja implements Comparator<zziy> {
    @Override // java.util.Comparator
    public final /* synthetic */ int compare(zziy zziyVar, zziy zziyVar2) {
        zziy zziyVar3 = zziyVar;
        zziy zziyVar4 = zziyVar2;
        zzje zzjeVar = (zzje) zziyVar3.iterator();
        zzje zzjeVar2 = (zzje) zziyVar4.iterator();
        while (zzjeVar.hasNext() && zzjeVar2.hasNext()) {
            int iCompare = Integer.compare(zziy.zza(zzjeVar.zza()), zziy.zza(zzjeVar2.zza()));
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return Integer.compare(zziyVar3.zzb(), zziyVar4.zzb());
    }
}
