package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzawm implements Comparator {
    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        int length;
        zzawn zzawnVar = (zzawn) obj;
        zzawn zzawnVar2 = (zzawn) obj2;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            length = zzawnVar.zza.length;
            if (i2 >= length || i3 >= zzawnVar2.zza.length) {
                break;
            }
            int iCompare = Integer.compare(zzawn.zzg(zzawnVar.zzb(i2)), zzawn.zzg(zzawnVar2.zzb(i3)));
            if (iCompare != 0) {
                return iCompare;
            }
            i2++;
            i3++;
        }
        return Integer.compare(length, zzawnVar2.zza.length);
    }
}
