package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzajg {
    public static boolean zza(zzagp zzagpVar, boolean z) throws IOException {
        int i2;
        zzey zzeyVar = new zzey(16);
        boolean z2 = true;
        while (true) {
            zzeyVar.zza(8);
            if (!zzagpVar.zzh(zzeyVar.zzi(), 0, 8, true)) {
                return false;
            }
            long jZzz = zzeyVar.zzz();
            int iZzB = zzeyVar.zzB();
            if (jZzz != 1) {
                i2 = 8;
            } else {
                if (!zzagpVar.zzh(zzeyVar.zzi(), 8, 8, true)) {
                    return false;
                }
                zzeyVar.zzf(16);
                jZzz = zzeyVar.zzJ();
                i2 = 16;
            }
            long j = i2;
            if (jZzz < j) {
                return false;
            }
            int i3 = (int) (jZzz - j);
            if (z2) {
                if (iZzB != 1718909296 || i3 < 8) {
                    return false;
                }
                zzeyVar.zza(4);
                zzagpVar.zzi(zzeyVar.zzi(), 0, 4);
                if (zzeyVar.zzB() != 1751476579) {
                    return false;
                }
                if (!z) {
                    return true;
                }
                zzagpVar.zzk(i3 - 4);
            } else {
                if (iZzB == 1836086884) {
                    return true;
                }
                if (i3 != 0) {
                    zzagpVar.zzk(i3);
                }
            }
            z2 = false;
        }
    }
}
