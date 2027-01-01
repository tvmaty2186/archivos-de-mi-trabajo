package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zzkj implements Callable {
    protected final zziv zza;
    protected final String zzb;
    protected final String zzc;
    protected final zzad zzd;
    protected Method zze;
    protected final int zzf;
    protected final int zzg;

    public zzkj(zziv zzivVar, String str, String str2, zzad zzadVar, int i2, int i3) {
        this.zza = zzivVar;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = zzadVar;
        this.zzf = i2;
        this.zzg = i3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        int i2;
        try {
            long jNanoTime = System.nanoTime();
            zziv zzivVar = this.zza;
            Method methodZzo = zzivVar.zzo(this.zzb, this.zzc);
            this.zze = methodZzo;
            if (methodZzo == null) {
                return null;
            }
            zza();
            zzhi zzhiVarZzh = zzivVar.zzh();
            if (zzhiVarZzh == null || (i2 = this.zzf) == Integer.MIN_VALUE) {
                return null;
            }
            zzhiVarZzh.zza(this.zzg, i2, (System.nanoTime() - jNanoTime) / 1000, null, null);
            return null;
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public abstract void zza() throws IllegalAccessException, InvocationTargetException;
}
