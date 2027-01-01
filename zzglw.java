package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzglw implements zzglv {
    private final String zza;
    private final String zzb;
    private final zzgko zzc;
    private final zzayj zzd;
    private final zzgsu zze;

    public zzglw(String str, String str2, zzayj zzayjVar, zzgko zzgkoVar, zzgsu zzgsuVar) {
        this.zza = str;
        this.zzb = str2;
        this.zzd = zzayjVar;
        this.zzc = zzgkoVar;
        this.zze = zzgsuVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        try {
            this.zze.zza();
            Method methodZzc = this.zzc.zzc(this.zza, this.zzb);
            if (methodZzc != null) {
                zza(methodZzc, this.zzd);
            }
            this.zze.zzc();
            return null;
        } catch (Throwable th) {
            try {
                this.zze.zzb(th);
                throw th;
            } catch (Throwable th2) {
                this.zze.zzc();
                throw th2;
            }
        }
    }

    public abstract void zza(Method method, zzayj zzayjVar) throws IllegalAccessException, InvocationTargetException;
}
