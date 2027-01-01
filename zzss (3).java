package com.google.ads.interactivemedia.v3.internal;

import com.tapjoy.TJAdUnitConstants;
import defpackage.do3;
import defpackage.ij6;
import defpackage.kd4;
import defpackage.m53;
import defpackage.shc;
import defpackage.x7c;
import defpackage.zu5;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
abstract class zzss<V> extends zzuo implements zu5 {
    private static final zza zza;
    static final Object zze = new Object();
    static final zzua zzf = new zzua(zzsr.class);
    static final boolean zzg;
    volatile zzsr.zzd listenersField;
    volatile Object valueField;
    volatile zze waitersField;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    abstract class zza {
        public /* synthetic */ zza(byte[] bArr) {
        }

        public abstract void zza(zze zzeVar, Thread thread);

        public abstract void zzb(zze zzeVar, zze zzeVar2);

        public abstract boolean zzc(zzss zzssVar, zze zzeVar, zze zzeVar2);

        public abstract boolean zzd(zzss zzssVar, zzsr.zzd zzdVar, zzsr.zzd zzdVar2);

        public abstract zze zze(zzss zzssVar, zze zzeVar);

        public abstract zzsr.zzd zzf(zzss zzssVar, zzsr.zzd zzdVar);

        public abstract boolean zzg(zzss zzssVar, Object obj, Object obj2);
    }

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        zza zzcVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", TJAdUnitConstants.String.FALSE));
        } catch (SecurityException unused) {
            z = false;
        }
        zzg = z;
        String property = System.getProperty("java.runtime.name", "");
        byte[] bArr = null;
        if (property == null || property.contains("Android")) {
            try {
                zzcVar = new zzd(bArr);
            } catch (Error | Exception e) {
                try {
                    zzcVar = new zzb(bArr);
                    th = null;
                    th2 = e;
                } catch (Error | Exception e2) {
                    th = e2;
                    th2 = e;
                    zzcVar = new zzc(bArr);
                }
            }
        } else {
            try {
                zzcVar = new zzb(bArr);
            } catch (NoClassDefFoundError unused2) {
                zzcVar = new zzc(bArr);
            }
        }
        th = null;
        th2 = null;
        zza = zzcVar;
        if (th != null) {
            zzua zzuaVar = zzf;
            Logger loggerZza = zzuaVar.zza();
            Level level = Level.SEVERE;
            loggerZza.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            zzuaVar.zza().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    private final void zza(zze zzeVar) {
        zzeVar.thread = null;
        while (true) {
            zze zzeVar2 = this.waitersField;
            if (zzeVar2 != zze.zza) {
                zze zzeVar3 = null;
                while (zzeVar2 != null) {
                    zze zzeVar4 = zzeVar2.next;
                    if (zzeVar2.thread != null) {
                        zzeVar3 = zzeVar2;
                    } else if (zzeVar3 != null) {
                        zzeVar3.next = zzeVar4;
                        if (zzeVar3.thread == null) {
                        }
                    } else if (!zza.zzc(this, zzeVar2, zzeVar4)) {
                    }
                    zzeVar2 = zzeVar4;
                }
                return;
            }
            return;
        }
    }

    public static boolean zzr(zzss zzssVar, Object obj, Object obj2) {
        return zza.zzg(zzssVar, obj, obj2);
    }

    public static /* synthetic */ void zzv(zze zzeVar, Thread thread) {
        zza.zza(zzeVar, thread);
    }

    public abstract /* synthetic */ void addListener(Runnable runnable, Executor executor);

    public final boolean zzp(zzsr.zzd zzdVar, zzsr.zzd zzdVar2) {
        return zza.zzd(this, zzdVar, zzdVar2);
    }

    public final zzsr.zzd zzq(zzsr.zzd zzdVar) {
        return zza.zzf(this, zzdVar);
    }

    public final void zzs() {
        for (zze zzeVarZze = zza.zze(this, zze.zza); zzeVarZze != null; zzeVarZze = zzeVarZze.next) {
            Thread thread = zzeVarZze.thread;
            if (thread != null) {
                zzeVarZze.thread = null;
                LockSupport.unpark(thread);
            }
        }
    }

    public final Object zzt(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long j2;
        int i2;
        Object obj;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            m53.f();
            return null;
        }
        Object obj2 = this.valueField;
        if ((obj2 != null) && zzsr.zzh(obj2)) {
            return zzsr.zzg(obj2);
        }
        long j3 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            zze zzeVar = this.waitersField;
            obj = null;
            if (zzeVar != zze.zza) {
                zze zzeVar2 = new zze();
                while (true) {
                    zza zzaVar = zza;
                    zzaVar.zzb(zzeVar2, zzeVar);
                    if (zzaVar.zzc(this, zzeVar, zzeVar2)) {
                        j2 = j3;
                        i2 = 1;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                zza(zzeVar2);
                                m53.f();
                                return null;
                            }
                            Object obj3 = this.valueField;
                            if ((obj3 != null) && zzsr.zzh(obj3)) {
                                return zzsr.zzg(obj3);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        zza(zzeVar2);
                        break;
                    }
                    long j4 = j3;
                    zze zzeVar3 = this.waitersField;
                    if (zzeVar3 != zze.zza) {
                        zzeVar = zzeVar3;
                        j3 = j4;
                    }
                }
            }
            Object obj4 = this.valueField;
            Objects.requireNonNull(obj4);
            return zzsr.zzg(obj4);
        }
        j2 = 0;
        i2 = 1;
        obj = null;
        while (nanos > j2) {
            Object obj5 = this.valueField;
            if (((obj5 != null ? i2 : 0) & (zzsr.zzh(obj5) ? 1 : 0)) != 0) {
                return zzsr.zzg(obj5);
            }
            if (Thread.interrupted()) {
                m53.f();
                return obj;
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String lowerCase2 = timeUnit.toString().toLowerCase(locale);
        StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 8 + String.valueOf(lowerCase2).length());
        ij6.y(sb, j, "Waited ", " ");
        sb.append(lowerCase2);
        String string3 = sb.toString();
        if (nanos + 1000 < j2) {
            String strConcat = string3.concat(" (plus ");
            long j5 = -nanos;
            long jConvert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
            long nanos2 = j5 - timeUnit.toNanos(jConvert);
            int i3 = (jConvert == j2 || nanos2 > 1000) ? i2 : 0;
            if (jConvert > j2) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(jConvert).length() + strConcat.length() + i2 + String.valueOf(lowerCase).length());
                ij6.y(sb2, jConvert, strConcat, " ");
                sb2.append(lowerCase);
                String string4 = sb2.toString();
                if (i3 != 0) {
                    string4 = string4.concat(",");
                }
                strConcat = string4.concat(" ");
            }
            if (i3 != 0) {
                strConcat = do3.l(new StringBuilder(String.valueOf(nanos2).length() + strConcat.length() + 13), nanos2, strConcat, " nanoseconds ");
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(ij6.q(new StringBuilder(string3.length() + 5 + String.valueOf(string).length()), string3, " for ", string));
    }

    public final Object zzu() throws ExecutionException, InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            m53.f();
            return null;
        }
        Object obj2 = this.valueField;
        if ((obj2 != null) && zzsr.zzh(obj2)) {
            return zzsr.zzg(obj2);
        }
        zze zzeVar = this.waitersField;
        if (zzeVar != zze.zza) {
            zze zzeVar2 = new zze();
            do {
                zza zzaVar = zza;
                zzaVar.zzb(zzeVar2, zzeVar);
                if (zzaVar.zzc(this, zzeVar, zzeVar2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            zza(zzeVar2);
                            m53.f();
                            return null;
                        }
                        obj = this.valueField;
                    } while (!((obj != null) & zzsr.zzh(obj)));
                    return zzsr.zzg(obj);
                }
                zzeVar = this.waitersField;
            } while (zzeVar != zze.zza);
        }
        Object obj3 = this.valueField;
        Objects.requireNonNull(obj3);
        return zzsr.zzg(obj3);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class zzb extends zza {
        private static final AtomicReferenceFieldUpdater<zze, Thread> zza = AtomicReferenceFieldUpdater.newUpdater(zze.class, Thread.class, "thread");
        private static final AtomicReferenceFieldUpdater<zze, zze> zzb = AtomicReferenceFieldUpdater.newUpdater(zze.class, zze.class, "next");
        private static final AtomicReferenceFieldUpdater<? super zzss<?>, zze> zzc = AtomicReferenceFieldUpdater.newUpdater(zzss.class, zze.class, "waitersField");
        private static final AtomicReferenceFieldUpdater<? super zzss<?>, zzsr.zzd> zzd = AtomicReferenceFieldUpdater.newUpdater(zzss.class, zzsr.zzd.class, "listenersField");
        private static final AtomicReferenceFieldUpdater<? super zzss<?>, Object> zze = AtomicReferenceFieldUpdater.newUpdater(zzss.class, Object.class, "valueField");

        public /* synthetic */ zzb(byte[] bArr) {
            super(null);
        }

        @Override // com.google.ads.interactivemedia.v3.internal.zzss.zza
        public final void zza(zze zzeVar, Thread thread) {
            zza.lazySet(zzeVar, thread);
        }

        @Override // com.google.ads.interactivemedia.v3.internal.zzss.zza
        public final void zzb(zze zzeVar, zze zzeVar2) {
            zzb.lazySet(zzeVar, zzeVar2);
        }

        @Override // com.google.ads.interactivemedia.v3.internal.zzss.zza
        public final boolean zzc(zzss zzssVar, zze zzeVar, zze zzeVar2) {
            AtomicReferenceFieldUpdater<? super zzss<?>, zze> atomicReferenceFieldUpdater = zzc;
            while (!atomicReferenceFieldUpdater.compareAndSet(zzssVar, zzeVar, zzeVar2)) {
                if (atomicReferenceFieldUpdater.get(zzssVar) != zzeVar) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.ads.interactivemedia.v3.internal.zzss.zza
        public final boolean zzd(zzss zzssVar, zzsr.zzd zzdVar, zzsr.zzd zzdVar2) {
            AtomicReferenceFieldUpdater<? super zzss<?>, zzsr.zzd> atomicReferenceFieldUpdater = zzd;
            while (!atomicReferenceFieldUpdater.compareAndSet(zzssVar, zzdVar, zzdVar2)) {
                if (atomicReferenceFieldUpdater.get(zzssVar) != zzdVar) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.ads.interactivemedia.v3.internal.zzss.zza
        public final zze zze(zzss zzssVar, zze zzeVar) {
            return zzc.getAndSet(zzssVar, zzeVar);
        }

        @Override // com.google.ads.interactivemedia.v3.internal.zzss.zza
        public final zzsr.zzd zzf(zzss zzssVar, zzsr.zzd zzdVar) {
            return zzd.getAndSet(zzssVar, zzdVar);
        }

        @Override // com.google.ads.interactivemedia.v3.internal.zzss.zza
        public final boolean zzg(zzss zzssVar, Object obj, Object obj2) {
            AtomicReferenceFieldUpdater<? super zzss<?>, Object> atomicReferenceFieldUpdater = zze;
            while (!atomicReferenceFieldUpdater.compareAndSet(zzssVar, obj, obj2)) {
                if (atomicReferenceFieldUpdater.get(zzssVar) != obj) {
                    return false;
                }
            }
            return true;
        }

        private zzb() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class zzc extends zza {
        public /* synthetic */ zzc(byte[] bArr) {
            super(null);
        }

        @Override // com.google.ads.interactivemedia.v3.internal.zzss.zza
        public final void zza(zze zzeVar, Thread thread) {
            zzeVar.thread = thread;
        }

        @Override // com.google.ads.interactivemedia.v3.internal.zzss.zza
        public final void zzb(zze zzeVar, zze zzeVar2) {
            zzeVar.next = zzeVar2;
        }

        @Override // com.google.ads.interactivemedia.v3.internal.zzss.zza
        public final boolean zzc(zzss zzssVar, zze zzeVar, zze zzeVar2) {
            synchronized (zzssVar) {
                try {
                    if (zzssVar.waitersField != zzeVar) {
                        return false;
                    }
                    zzssVar.waitersField = zzeVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.ads.interactivemedia.v3.internal.zzss.zza
        public final boolean zzd(zzss zzssVar, zzsr.zzd zzdVar, zzsr.zzd zzdVar2) {
            synchronized (zzssVar) {
                try {
                    if (zzssVar.listenersField != zzdVar) {
                        return false;
                    }
                    zzssVar.listenersField = zzdVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.ads.interactivemedia.v3.internal.zzss.zza
        public final zze zze(zzss zzssVar, zze zzeVar) {
            zze zzeVar2;
            synchronized (zzssVar) {
                try {
                    zzeVar2 = zzssVar.waitersField;
                    if (zzeVar2 != zzeVar) {
                        zzssVar.waitersField = zzeVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zzeVar2;
        }

        @Override // com.google.ads.interactivemedia.v3.internal.zzss.zza
        public final zzsr.zzd zzf(zzss zzssVar, zzsr.zzd zzdVar) {
            zzsr.zzd zzdVar2;
            synchronized (zzssVar) {
                try {
                    zzdVar2 = zzssVar.listenersField;
                    if (zzdVar2 != zzdVar) {
                        zzssVar.listenersField = zzdVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zzdVar2;
        }

        @Override // com.google.ads.interactivemedia.v3.internal.zzss.zza
        public final boolean zzg(zzss zzssVar, Object obj, Object obj2) {
            synchronized (zzssVar) {
                try {
                    if (zzssVar.valueField != obj) {
                        return false;
                    }
                    zzssVar.valueField = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private zzc() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class zzd extends zza {
        static final Unsafe zza;
        static final long zzb;
        static final long zzc;
        static final long zzd;
        static final long zze;
        static final long zzf;
        public static final /* synthetic */ int zzg = 0;

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (SecurityException unused) {
                    unsafe = (Unsafe) AccessController.doPrivileged(zzst.zza);
                }
                try {
                    zzc = unsafe.objectFieldOffset(zzss.class.getDeclaredField("waitersField"));
                    zzb = unsafe.objectFieldOffset(zzss.class.getDeclaredField("listenersField"));
                    zzd = unsafe.objectFieldOffset(zzss.class.getDeclaredField("valueField"));
                    zze = unsafe.objectFieldOffset(zze.class.getDeclaredField("thread"));
                    zzf = unsafe.objectFieldOffset(zze.class.getDeclaredField("next"));
                    zza = unsafe;
                } catch (NoSuchFieldException e) {
                    kd4.k(e);
                }
            } catch (PrivilegedActionException e2) {
                x7c.o("Could not initialize intrinsics", e2.getCause());
            }
        }

        public /* synthetic */ zzd(byte[] bArr) {
            super(null);
        }

        @Override // com.google.ads.interactivemedia.v3.internal.zzss.zza
        public final void zza(zze zzeVar, Thread thread) {
            zza.putObject(zzeVar, zze, thread);
        }

        @Override // com.google.ads.interactivemedia.v3.internal.zzss.zza
        public final void zzb(zze zzeVar, zze zzeVar2) {
            zza.putObject(zzeVar, zzf, zzeVar2);
        }

        @Override // com.google.ads.interactivemedia.v3.internal.zzss.zza
        public final boolean zzc(zzss zzssVar, zze zzeVar, zze zzeVar2) {
            return shc.a(zza, zzssVar, zzc, zzeVar, zzeVar2);
        }

        @Override // com.google.ads.interactivemedia.v3.internal.zzss.zza
        public final boolean zzd(zzss zzssVar, zzsr.zzd zzdVar, zzsr.zzd zzdVar2) {
            return shc.a(zza, zzssVar, zzb, zzdVar, zzdVar2);
        }

        @Override // com.google.ads.interactivemedia.v3.internal.zzss.zza
        public final zze zze(zzss zzssVar, zze zzeVar) {
            zze zzeVar2;
            do {
                zzeVar2 = zzssVar.waitersField;
                if (zzeVar == zzeVar2) {
                    break;
                }
            } while (!zzc(zzssVar, zzeVar2, zzeVar));
            return zzeVar2;
        }

        @Override // com.google.ads.interactivemedia.v3.internal.zzss.zza
        public final zzsr.zzd zzf(zzss zzssVar, zzsr.zzd zzdVar) {
            zzsr.zzd zzdVar2;
            do {
                zzdVar2 = zzssVar.listenersField;
                if (zzdVar == zzdVar2) {
                    break;
                }
            } while (!zzd(zzssVar, zzdVar2, zzdVar));
            return zzdVar2;
        }

        @Override // com.google.ads.interactivemedia.v3.internal.zzss.zza
        public final boolean zzg(zzss zzssVar, Object obj, Object obj2) {
            return shc.a(zza, zzssVar, zzd, obj, obj2);
        }

        private zzd() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class zze {
        static final zze zza = new zze(false);
        volatile zze next;
        volatile Thread thread;

        public zze() {
            zzss.zzv(this, Thread.currentThread());
        }

        public zze(boolean z) {
        }
    }
}
