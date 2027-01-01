package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbdr extends zzbee {
    private static volatile String zzh;
    private static final Object zzi = new Object();

    public zzbdr(zzbcr zzbcrVar, String str, String str2, zzayj zzayjVar, int i2, int i3) {
        super(zzbcrVar, "2b0e/8kjL/JJaZQF+qskNLXwBtDvq9td5KivSMoLh+S5/XNjSHz7CAAxVtNPdCQT", "bgWvsXamVnI491RFt5WDaLbzxI4oxEjQdP0Cd+Kk7dY=", zzayjVar, i2, 1);
    }

    @Override // com.google.android.gms.internal.ads.zzbee
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        this.zzd.zza("E");
        if (zzh == null) {
            synchronized (zzi) {
                try {
                    if (zzh == null) {
                        zzh = (String) this.zze.invoke(null, null);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        zzayj zzayjVar = this.zzd;
        synchronized (zzayjVar) {
            zzayjVar.zza(zzh);
        }
    }
}
