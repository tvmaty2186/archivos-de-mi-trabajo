package com.google.android.gms.internal.play_billing;

import defpackage.k5c;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgu {
    private final zzgt zza;

    private zzgu(zzir zzirVar, Object obj, zzir zzirVar2, Object obj2) {
        this.zza = new zzgt(zzirVar, "", zzirVar2, obj2);
    }

    public static int zzb(zzgt zzgtVar, Object obj, Object obj2) {
        return zzfm.zza(zzgtVar.zza, 1, obj) + zzfm.zza(zzgtVar.zzc, 2, obj2);
    }

    public static zzgu zzd(zzir zzirVar, Object obj, zzir zzirVar2, Object obj2) {
        return new zzgu(zzirVar, "", zzirVar2, obj2);
    }

    public static void zze(zzfc zzfcVar, zzgt zzgtVar, Object obj, Object obj2) throws IOException {
        zzfm.zzi(zzfcVar, zzgtVar.zza, 1, obj);
        zzfm.zzi(zzfcVar, zzgtVar.zzc, 2, obj2);
    }

    public final int zza(int i2, Object obj, Object obj2) {
        zzgt zzgtVar = this.zza;
        int iZzy = zzfc.zzy(i2 << 3);
        int iZzb = zzb(zzgtVar, obj, obj2);
        return k5c.C(iZzb, iZzb, iZzy);
    }

    public final zzgt zzc() {
        return this.zza;
    }
}
