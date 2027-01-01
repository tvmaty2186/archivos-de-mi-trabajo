package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzagb {
    public static void zza(long j, zzey zzeyVar, zzaia[] zzaiaVarArr) {
        int iZzB;
        while (true) {
            if (zzeyVar.zzd() <= 1) {
                return;
            }
            int iZzc = zzc(zzeyVar);
            int iZzc2 = zzc(zzeyVar);
            int iZzg = zzeyVar.zzg() + iZzc2;
            if (iZzc2 == -1 || iZzc2 > zzeyVar.zzd()) {
                zzeh.zzc("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iZzg = zzeyVar.zze();
            } else if (iZzc == 4 && iZzc2 >= 8) {
                int iZzs = zzeyVar.zzs();
                int iZzt = zzeyVar.zzt();
                if (iZzt == 49) {
                    iZzB = zzeyVar.zzB();
                    iZzt = 49;
                } else {
                    iZzB = 0;
                }
                int iZzs2 = zzeyVar.zzs();
                if (iZzt == 47) {
                    zzeyVar.zzk(1);
                    iZzt = 47;
                }
                boolean z = iZzs == 181 && (iZzt == 49 || iZzt == 47) && iZzs2 == 3;
                if (iZzt == 49) {
                    z &= iZzB == 1195456820;
                }
                if (z) {
                    zzb(j, zzeyVar, zzaiaVarArr);
                }
            }
            zzeyVar.zzh(iZzg);
        }
    }

    public static void zzb(long j, zzey zzeyVar, zzaia[] zzaiaVarArr) {
        int iZzs = zzeyVar.zzs();
        if ((iZzs & 64) != 0) {
            int i2 = iZzs & 31;
            zzeyVar.zzk(1);
            int iZzg = zzeyVar.zzg();
            for (zzaia zzaiaVar : zzaiaVarArr) {
                int i3 = i2 * 3;
                zzeyVar.zzh(iZzg);
                zzaiaVar.zzc(zzeyVar, i3);
                zzgvz.zzh(j != C.TIME_UNSET);
                zzaiaVar.zze(j, 1, i3, 0, null);
            }
        }
    }

    private static int zzc(zzey zzeyVar) {
        int i2 = 0;
        while (zzeyVar.zzd() != 0) {
            int iZzs = zzeyVar.zzs();
            i2 += iZzs;
            if (iZzs != 255) {
                return i2;
            }
        }
        return -1;
    }
}
