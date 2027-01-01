package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbdy extends zzbee {
    private final zzbcy zzh;
    private long zzi;

    public zzbdy(zzbcr zzbcrVar, String str, String str2, zzayj zzayjVar, int i2, int i3, zzbcy zzbcyVar) {
        super(zzbcrVar, "uSD+CiV7I7tsadG9ogkeFViGtrSRVJxupLuHakWX5hwAfRBTyhysGKuyr4wnj+1s", "ixbxgJnXLn8A0/JkQkN6ZoXaTnLM2gufE7Jz4GvMA7k=", zzayjVar, i2, 53);
        this.zzh = zzbcyVar;
        if (zzbcyVar != null) {
            this.zzi = zzbcyVar.zzc();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbee
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        if (this.zzh != null) {
            this.zzd.zzJ(((Long) this.zze.invoke(null, Long.valueOf(this.zzi))).longValue());
        }
    }
}
