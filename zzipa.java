package com.google.android.gms.internal.ads;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zzipa {
    final LinkedHashMap zza;

    public zzipa(int i2) {
        this.zza = zzipc.zzc(i2);
    }

    public final zzipa zza(Object obj, zzipo zzipoVar) {
        zzipn.zza(zzipoVar, "provider");
        this.zza.put(obj, zzipoVar);
        return this;
    }
}
