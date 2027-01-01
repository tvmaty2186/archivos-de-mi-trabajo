package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.zu5;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzheh extends zzhej {
    public static zu5 zza(Object obj) {
        return obj == null ? zzhel.zza : new zzhel(obj);
    }

    public static zu5 zzb() {
        return zzhel.zza;
    }

    public static zu5 zzc(Throwable th) {
        th.getClass();
        return new zzhek(th);
    }

    public static zu5 zzd(Callable callable, Executor executor) {
        zzhfj zzhfjVar = new zzhfj(callable);
        executor.execute(zzhfjVar);
        return zzhfjVar;
    }

    public static zu5 zze(Runnable runnable, Executor executor) {
        zzhfj zzhfjVarZze = zzhfj.zze(runnable, null);
        executor.execute(zzhfjVarZze);
        return zzhfjVarZze;
    }

    public static zu5 zzf(zzhdn zzhdnVar, Executor executor) {
        zzhfj zzhfjVar = new zzhfj(zzhdnVar);
        executor.execute(zzhfjVar);
        return zzhfjVar;
    }

    public static zu5 zzg(zu5 zu5Var, Class cls, zzgvq zzgvqVar, Executor executor) {
        int i2 = zzhcy.zzd;
        zzhcx zzhcxVar = new zzhcx(zu5Var, cls, zzgvqVar);
        zu5Var.addListener(zzhcxVar, zzhey.zze(executor, zzhcxVar));
        return zzhcxVar;
    }

    public static zu5 zzh(zu5 zu5Var, Class cls, zzhdo zzhdoVar, Executor executor) {
        int i2 = zzhcy.zzd;
        zzhcw zzhcwVar = new zzhcw(zu5Var, cls, zzhdoVar);
        zu5Var.addListener(zzhcwVar, zzhey.zze(executor, zzhcwVar));
        return zzhcwVar;
    }

    public static zu5 zzi(zu5 zu5Var, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        return zu5Var.isDone() ? zu5Var : zzhfg.zze(zu5Var, j, timeUnit, scheduledExecutorService);
    }

    public static zu5 zzj(zu5 zu5Var, zzhdo zzhdoVar, Executor executor) {
        int i2 = zzhdf.zzc;
        zzhdd zzhddVar = new zzhdd(zu5Var, zzhdoVar);
        zu5Var.addListener(zzhddVar, zzhey.zze(executor, zzhddVar));
        return zzhddVar;
    }

    public static zu5 zzk(zu5 zu5Var, zzgvq zzgvqVar, Executor executor) {
        int i2 = zzhdf.zzc;
        zzhde zzhdeVar = new zzhde(zu5Var, zzgvqVar);
        zu5Var.addListener(zzhdeVar, zzhey.zze(executor, zzhdeVar));
        return zzhdeVar;
    }

    @SafeVarargs
    public static zu5 zzl(zu5... zu5VarArr) {
        return new zzhdp(zzgzb.zzq(zu5VarArr), true);
    }

    public static zu5 zzm(Iterable iterable) {
        int i2 = zzgzb.zzd;
        return new zzhdp(zzgzb.zzp((Collection) iterable), true);
    }

    public static zzhef zzn(Iterable iterable) {
        int i2 = zzgzb.zzd;
        return new zzhef(false, zzgzb.zzp((Collection) iterable), null);
    }

    @SafeVarargs
    public static zzhef zzo(zu5... zu5VarArr) {
        return new zzhef(true, zzgzb.zzq(zu5VarArr), null);
    }

    public static zzhef zzp(Iterable iterable) {
        int i2 = zzgzb.zzd;
        iterable.getClass();
        return new zzhef(true, zzgzb.zzp((Collection) iterable), null);
    }

    public static zu5 zzq(zu5 zu5Var) {
        if (zu5Var.isDone()) {
            return zu5Var;
        }
        zzheg zzhegVar = new zzheg(zu5Var);
        zu5Var.addListener(zzhegVar, zzhdv.INSTANCE);
        return zzhegVar;
    }

    @SafeVarargs
    public static zu5 zzr(zu5... zu5VarArr) {
        return new zzhdp(zzgzb.zzq(zu5VarArr), false);
    }

    public static void zzs(zu5 zu5Var, zzhed zzhedVar, Executor executor) {
        zzhedVar.getClass();
        zu5Var.addListener(new zzhee(zu5Var, zzhedVar), executor);
    }

    public static Object zzt(Future future) throws ExecutionException {
        if (future.isDone()) {
            return zzhfl.zza(future);
        }
        j2b.h(zzgwq.zzd("Future was expected to be done: %s", future));
        return null;
    }

    public static Object zzu(Future future) {
        try {
            return zzhfl.zza(future);
        } catch (ExecutionException e) {
            if (e.getCause() instanceof Error) {
                throw new zzhdw((Error) e.getCause());
            }
            throw new zzhfk(e.getCause());
        }
    }
}
