package com.google.ads.interactivemedia.v3.internal;

import defpackage.j2b;
import defpackage.zu5;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzts extends zztu {
    public static zu5 zza(Object obj) {
        return obj == null ? zztw.zza : new zztw(obj);
    }

    public static zu5 zzb() {
        return zztw.zza;
    }

    public static zu5 zzc(Throwable th) {
        return new zztv(th);
    }

    public static zu5 zzd(Callable callable, Executor executor) {
        zzun zzunVar = new zzun(callable);
        executor.execute(zzunVar);
        return zzunVar;
    }

    public static zu5 zze(zu5 zu5Var, Class cls, zzpg zzpgVar, Executor executor) {
        int i2 = zzsq.zzd;
        zzsp zzspVar = new zzsp(zu5Var, cls, zzpgVar);
        zu5Var.addListener(zzspVar, zzuh.zzc(executor, zzspVar));
        return zzspVar;
    }

    public static zu5 zzf(zu5 zu5Var, zzte zzteVar, Executor executor) {
        int i2 = zzsx.zzc;
        zzsv zzsvVar = new zzsv(zu5Var, zzteVar);
        zu5Var.addListener(zzsvVar, zzuh.zzc(executor, zzsvVar));
        return zzsvVar;
    }

    public static zu5 zzg(zu5 zu5Var, zzpg zzpgVar, Executor executor) {
        int i2 = zzsx.zzc;
        zzsw zzswVar = new zzsw(zu5Var, zzpgVar);
        zu5Var.addListener(zzswVar, zzuh.zzc(executor, zzswVar));
        return zzswVar;
    }

    @SafeVarargs
    public static zztr zzh(zu5... zu5VarArr) {
        return new zztr(false, zzqu.zzl(zu5VarArr), null);
    }

    public static void zzi(zu5 zu5Var, zztp zztpVar, Executor executor) {
        zu5Var.addListener(new zztq(zu5Var, zztpVar), executor);
    }

    public static Object zzj(Future future) throws ExecutionException {
        Object obj;
        if (!future.isDone()) {
            j2b.h(zzps.zzc("Future was expected to be done: %s", future));
            return null;
        }
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }
}
