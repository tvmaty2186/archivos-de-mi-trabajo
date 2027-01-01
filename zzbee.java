package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzbee implements Callable {
    protected final zzbcr zza;
    protected final String zzb;
    protected final String zzc;
    protected final zzayj zzd;
    protected Method zze;
    protected final int zzf;
    protected final int zzg;

    public zzbee(zzbcr zzbcrVar, String str, String str2, zzayj zzayjVar, int i2, int i3) {
        this.zza = zzbcrVar;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = zzayjVar;
        this.zzf = i2;
        this.zzg = i3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        int i2;
        try {
            long jNanoTime = System.nanoTime();
            zzbcr zzbcrVar = this.zza;
            Method methodZzo = zzbcrVar.zzo(this.zzb, this.zzc);
            this.zze = methodZzo;
            if (methodZzo == null) {
                return null;
            }
            zza();
            zzbbi zzbbiVarZzh = zzbcrVar.zzh();
            if (zzbbiVarZzh == null || (i2 = this.zzf) == Integer.MIN_VALUE) {
                return null;
            }
            zzbbiVarZzh.zza(this.zzg, i2, (System.nanoTime() - jNanoTime) / 1000, null, null);
            return null;
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public abstract void zza() throws IllegalAccessException, InvocationTargetException;
}
