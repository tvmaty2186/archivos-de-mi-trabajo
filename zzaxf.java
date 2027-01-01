package com.google.android.gms.internal.ads;

import defpackage.gx8;
import defpackage.k5c;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaxf implements Comparator {
    private final boolean zza;

    public zzaxf(boolean z) {
        this.zza = z;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Comparator comparatorZza;
        Object objZzn;
        Object objZzn2;
        int[] iArr = {446703183, 1862618146, 1081639777, -1087935358, -803036955, 1104011716, 5522510, 2017461929, 496612959};
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        int i6 = iArr[4];
        int i7 = iArr[5];
        int i8 = iArr[6];
        int i9 = iArr[7];
        int iB = k5c.B((i3 & (~i2)) | i4, (i2 & i5) | i6, i7, i8);
        int i10 = i9 % 496612959;
        zzaxj zzaxjVar = (zzaxj) obj;
        zzaxj zzaxjVar2 = (zzaxj) obj2;
        int i11 = zzaxjVar.zza;
        if (i11 != zzaxjVar2.zza) {
            gx8.c();
            return 0;
        }
        int i12 = i10 ^ iB;
        try {
            if (i11 == 0) {
                throw null;
            }
            switch (i11 + i12) {
                case 0:
                    return 0;
                case 1:
                    if (this.zza) {
                        return zzaxjVar.zzl() != zzaxjVar2.zzl() ? 1 : 0;
                    }
                    throw new IllegalArgumentException();
                case 2:
                    return Long.compare(zzaxjVar.zzm(), zzaxjVar2.zzm());
                case 3:
                    comparatorZza = zzawn.zzc;
                    objZzn = zzaxjVar.zzn();
                    objZzn2 = zzaxjVar2.zzn();
                    break;
                case 4:
                    objZzn = zzaxjVar.zzo();
                    objZzn2 = zzaxjVar2.zzo();
                    comparatorZza = zzgyl.zza(this);
                    break;
                case 5:
                    if (this.zza) {
                        return zzaxjVar.zzp() != zzaxjVar2.zzp() ? 1 : 0;
                    }
                    throw new IllegalArgumentException();
                case 6:
                    return Double.compare(zzaxjVar.zzq(), zzaxjVar2.zzq());
                default:
                    return 0;
            }
            return comparatorZza.compare(objZzn, objZzn2);
        } catch (zzaxg e) {
            throw new AssertionError(zzawl.zza("CEiv6BFfPnitUE+D"), e);
        }
    }
}
