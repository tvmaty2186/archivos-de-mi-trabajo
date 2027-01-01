package com.google.android.gms.internal.ads;

import com.facebook.g0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaob {
    public static void zza(zzaoc zzaocVar, zzaog zzaogVar, zzdu zzduVar) {
        for (int i2 = 0; i2 < zzaocVar.zza(); i2++) {
            long jZzb = zzaocVar.zzb(i2);
            List listZzc = zzaocVar.zzc(jZzb);
            if (!listZzc.isEmpty()) {
                if (i2 == zzaocVar.zza() - 1) {
                    g0.e();
                    return;
                } else {
                    long jZzb2 = zzaocVar.zzb(i2 + 1) - zzaocVar.zzb(i2);
                    if (jZzb2 > 0) {
                        zzduVar.zza(new zzanz(listZzc, jZzb, jZzb2));
                    }
                }
            }
        }
    }
}
