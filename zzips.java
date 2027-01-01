package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzips implements zzipo {
    private static final Object zza = new Object();
    private volatile zzipo zzb;
    private volatile Object zzc = zza;

    private zzips(zzipo zzipoVar) {
        this.zzb = zzipoVar;
    }

    public static zzipo zza(zzipo zzipoVar) {
        return ((zzipoVar instanceof zzips) || (zzipoVar instanceof zzipe)) ? zzipoVar : new zzips(zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final Object zzb() {
        Object obj = this.zzc;
        if (obj != zza) {
            return obj;
        }
        zzipo zzipoVar = this.zzb;
        if (zzipoVar == null) {
            return this.zzc;
        }
        Object objZzb = zzipoVar.zzb();
        this.zzc = objZzb;
        this.zzb = null;
        return objZzb;
    }
}
