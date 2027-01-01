package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbds extends zzbee {
    public zzbds(zzbcr zzbcrVar, String str, String str2, zzayj zzayjVar, int i2, int i3) {
        super(zzbcrVar, "oV5C//Ksoskol477gFUb2RWueLgQXI+NjeJFuX7QNxfQYH3xMswhWcYG8FvnmINo", "Gm5Esq6QJvfaQzK+JcnYzv9G4I8+p+Ggtol6TUc2QQc=", zzayjVar, i2, 3);
    }

    @Override // com.google.android.gms.internal.ads.zzbee
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        Boolean bool = (Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdZ);
        bool.booleanValue();
        zzbbx zzbbxVar = new zzbbx((String) this.zze.invoke(null, this.zza.zzb(), bool));
        zzayj zzayjVar = this.zzd;
        synchronized (zzayjVar) {
            zzayjVar.zzc(zzbbxVar.zza);
            zzayjVar.zzS(zzbbxVar.zzb);
        }
    }
}
