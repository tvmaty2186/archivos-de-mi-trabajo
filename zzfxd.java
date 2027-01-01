package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfxd {
    public static void zza(Context context, String str, zzfwz zzfwzVar) {
        try {
            if (context == null) {
                zzfwc.zza.getClass();
                return;
            }
            if (str != null && !str.trim().isEmpty()) {
                if (!zzfxb.zza(context).zzc(str)) {
                    zzfwc.zza.getClass();
                    return;
                }
                zzfxa zzfxaVarZza = zzfxc.zza(str, context);
                if (zzfxaVarZza != null) {
                    zzfxaVarZza.zzc(zzfwzVar);
                    return;
                } else {
                    zzfwc.zza.getClass();
                    return;
                }
            }
            zzfwc.zza.getClass();
        } catch (Exception e) {
            zzfyu.zza("Error during attestation with mechanism: ".concat(String.valueOf(str)), e);
        }
    }
}
