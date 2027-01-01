package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfom {
    private final HashMap zza = new HashMap();

    public final zzfol zza(zzfoc zzfocVar, Context context, zzfnu zzfnuVar, zzfor zzforVar) {
        HashMap map = this.zza;
        zzfol zzfolVar = (zzfol) map.get(zzfocVar);
        if (zzfolVar != null) {
            return zzfolVar;
        }
        zzfnz zzfnzVar = new zzfnz(zzfof.zza(zzfocVar, context));
        zzfol zzfolVar2 = new zzfol(zzfnzVar, new zzfou(zzfnzVar, zzfnuVar, zzforVar));
        map.put(zzfocVar, zzfolVar2);
        return zzfolVar2;
    }
}
