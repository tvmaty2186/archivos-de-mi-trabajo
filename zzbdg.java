package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbdg extends zzbee {
    public zzbdg(zzbcr zzbcrVar, String str, String str2, zzayj zzayjVar, int i2, int i3) {
        super(zzbcrVar, "fUOZxUYRWSrmCYljRXALaL4mtJY2kforh1a9OtEVbPk4fsIvQVwzLFav+rB7f2tx", "fWNSdz1TkY6OkzXsM9q0GiRgZuxFRMq5z60cr8yn5EA=", zzayjVar, i2, 5);
    }

    @Override // com.google.android.gms.internal.ads.zzbee
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        zzayj zzayjVar = this.zzd;
        zzayjVar.zzd(-1L);
        zzayjVar.zze(-1L);
        int[] iArr = (int[]) this.zze.invoke(null, this.zza.zzb());
        synchronized (zzayjVar) {
            try {
                zzayjVar.zzd(iArr[0]);
                zzayjVar.zze(iArr[1]);
                int i2 = iArr[2];
                if (i2 != Integer.MIN_VALUE) {
                    zzayjVar.zzR(i2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
