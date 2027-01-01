package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbdo extends zzbee {
    private final zzbcj zzh;

    public zzbdo(zzbcr zzbcrVar, String str, String str2, zzayj zzayjVar, int i2, int i3, zzbcj zzbcjVar) {
        super(zzbcrVar, "GPSX0oVi73Ib8ecKWrSO3VUHY/Mu2TTTkcz/0tATF/nBEKf0stmuRgI/3NEubSXp", "0ZzYmiv0qxgWNUCiGggnRm3zxanwNQmqihAv5i6tqkg=", zzayjVar, i2, 94);
        this.zzh = zzbcjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbee
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        int iIntValue = ((Integer) this.zze.invoke(null, this.zzh.zzb())).intValue();
        zzayj zzayjVar = this.zzd;
        synchronized (zzayjVar) {
            zzayjVar.zzai(zzayy.zzb(iIntValue));
        }
    }
}
