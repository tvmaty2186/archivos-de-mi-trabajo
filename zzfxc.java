package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfxc {
    public static final zzfxa zza(String str, Context context) {
        try {
            if (str == null) {
                zzfwc.zza.getClass();
                return null;
            }
            if (context == null) {
                zzfwc.zza.getClass();
                return null;
            }
            if ("FireTVFOSDAT".equals(str)) {
                return new zzfxh(context);
            }
            return null;
        } catch (Exception e) {
            zzfyu.zza("Error creating attestation mechanism: ".concat(String.valueOf(str)), e);
            return null;
        }
    }
}
