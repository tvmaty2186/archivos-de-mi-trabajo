package com.google.ads.interactivemedia.v3.internal;

import defpackage.zg0;
import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzaej {
    public static final /* synthetic */ zzabt zza(zzabt zzabtVar, zzabt zzabtVar2, ArrayDeque arrayDeque) {
        zzb(zzabtVar, arrayDeque);
        zzb(zzabtVar2, arrayDeque);
        zzabt zzaelVar = (zzabt) arrayDeque.pop();
        while (!arrayDeque.isEmpty()) {
            zzaelVar = new zzael((zzabt) arrayDeque.pop(), zzaelVar, null);
        }
        return zzaelVar;
    }

    private static final void zzb(zzabt zzabtVar, ArrayDeque arrayDeque) {
        byte[] bArr;
        if (!zzabtVar.zzg()) {
            if (!(zzabtVar instanceof zzael)) {
                zg0.p("Has a new type of ByteString been created? Found ".concat(String.valueOf(zzabtVar.getClass())));
                return;
            }
            zzael zzaelVar = (zzael) zzabtVar;
            zzb(zzaelVar.zzu(), arrayDeque);
            zzb(zzaelVar.zzv(), arrayDeque);
            return;
        }
        int iZzc = zzc(zzabtVar.zzc(), arrayDeque);
        int iZzh = zzael.zzh(iZzc + 1);
        if (arrayDeque.isEmpty() || ((zzabt) arrayDeque.peek()).zzc() >= iZzh) {
            arrayDeque.push(zzabtVar);
            return;
        }
        int iZzh2 = zzael.zzh(iZzc);
        zzabt zzaelVar2 = (zzabt) arrayDeque.pop();
        while (true) {
            bArr = null;
            if (arrayDeque.isEmpty() || ((zzabt) arrayDeque.peek()).zzc() >= iZzh2) {
                break;
            } else {
                zzaelVar2 = new zzael((zzabt) arrayDeque.pop(), zzaelVar2, bArr);
            }
        }
        zzael zzaelVar3 = new zzael(zzaelVar2, zzabtVar, bArr);
        while (!arrayDeque.isEmpty()) {
            if (((zzabt) arrayDeque.peek()).zzc() >= zzael.zzh(zzc(zzaelVar3.zzc(), arrayDeque) + 1)) {
                break;
            } else {
                zzaelVar3 = new zzael((zzabt) arrayDeque.pop(), zzaelVar3, bArr);
            }
        }
        arrayDeque.push(zzaelVar3);
    }

    private static final int zzc(int i2, ArrayDeque arrayDeque) {
        int iBinarySearch = Arrays.binarySearch(zzael.zza, i2);
        return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
    }
}
