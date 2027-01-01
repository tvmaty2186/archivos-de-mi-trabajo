package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbbn extends zzbbm {
    private zzbbn(Context context, zzbbl zzbblVar) {
        super(context, zzbblVar);
    }

    public static zzbbn zzt(Context context, zzaxl zzaxlVar) {
        zzbbl zzbblVar = new zzbbl(zzaxlVar);
        zzbbm.zzo(context, zzbblVar);
        return new zzbbn(context, zzbblVar);
    }
}
